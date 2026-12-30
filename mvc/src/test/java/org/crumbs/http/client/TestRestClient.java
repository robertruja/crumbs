package org.crumbs.http.client;

import org.crumbs.core.annotation.Crumb;
import org.crumbs.core.annotation.CrumbRef;
import org.crumbs.core.annotation.CrumbsApplication;
import org.crumbs.core.context.CrumbsApp;
import org.crumbs.core.context.CrumbsContext;
import org.crumbs.http.client.http.model.HttpMethod;
import org.crumbs.http.client.http.model.HttpStatus;
import org.crumbs.http.client.rest.RestClient;
import org.crumbs.http.client.rest.model.RequestEntity;
import org.crumbs.http.client.rest.model.ResponseEntity;
import org.crumbs.http.common.model.Mime;
import org.crumbs.http.mvc.BaseIT;
import org.crumbs.http.mvc.http.impl.sun.Server;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class TestRestClient extends BaseIT {

    @Test
    public void shouldReceiveSuccessfulResponse() {

        RestClient client = context.getCrumbsWithInterface(RestClient.class).get(0);

        ResponseEntity<TestResponseBody> response =
                client.doRequest(RequestEntity.builder().method(HttpMethod.POST)
                                .url(BASE_URL + "/test/handle")
                                .body(TestRequestBody.builder()
                                        .age(10)
                                        .name("gigi")
                                )
                                .build(),
                        TestResponseBody.class);

        TestResponseBody responseBody = response.getBody();

        assertEquals(HttpStatus.MULTI_STATUS, response.getStatus());
        assertEquals(11, responseBody.getAge());
        assertEquals("gigi updated", responseBody.getName());
        assertNotNull(response.getResponse());
        assertEquals(121233L, responseBody.getId());
    }
}
