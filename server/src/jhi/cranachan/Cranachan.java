package jhi.cranachan;

import jakarta.servlet.ServletContext;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;

import java.util.logging.Logger;

import org.glassfish.jersey.server.ResourceConfig;

@ApplicationPath("/api/")
public class Cranachan extends ResourceConfig
{
	public static final Logger LOG = java.util.logging.Logger.getLogger(Cranachan.class.getName());
	public Cranachan()
	{
		packages("jhi.cranachan");
	}

	@GET
	public String getInformation(@Context ServletContext context)
		throws Exception {
			LOG.info("getInformation");
		return "Cranachan API - " + new java.util.Date();
	}
}