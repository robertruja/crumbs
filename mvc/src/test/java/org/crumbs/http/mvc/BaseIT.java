package org.crumbs.http.mvc;

import org.crumbs.core.annotation.CrumbsApplication;
import org.crumbs.core.context.CrumbsApp;
import org.crumbs.core.context.CrumbsContext;
import org.crumbs.http.client.rest.RestClient;
import org.crumbs.http.mvc.http.impl.sun.Server;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;

@CrumbsApplication
public abstract class BaseIT {

    protected static final String BASE_URL = "http://localhost:8008";

    protected static RestClient client;
    protected static Server server;
    protected static CrumbsContext context;

    @BeforeAll
    public static void init() {

        context = CrumbsApp.run(BaseIT.class);
        client = context.getCrumbsWithInterface(RestClient.class).get(0);
        server = context.getCrumb(Server.class);
        server.start();
    }

    @AfterAll
    // because its superclass of all ITs, afterall runs only once (theoretically)
    public static void destroy() {
        server.stop();
    }
}
