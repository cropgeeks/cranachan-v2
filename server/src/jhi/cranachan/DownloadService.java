package jhi.cranachan;

import java.io.File;
import java.io.FileInputStream;
import java.util.Collection;
import java.util.Iterator;

import org.apache.commons.io.FileUtils;

import jakarta.servlet.ServletContext;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;


@Path("/download/{folder}/{filename}")
public class DownloadService {
	private File tmp = new File(System.getProperty("java.io.tmpdir"));
	@GET
	@Produces(MediaType.APPLICATION_OCTET_STREAM)
	public Response downloadFile(@Context ServletContext context, @PathParam("folder") String folder, @PathParam("filename") String filename) {
	File file = null;
	FileInputStream fileInputStream = null;
	String path = "";

		try {
			boolean recursive = true;
			File location = new File(tmp, folder);

			Collection files = FileUtils.listFiles(location, null, recursive);

			for (Iterator iterator = files.iterator(); iterator.hasNext();) {
				file = (File) iterator.next();
				if (file.getName().equals(filename))
					path = file.getAbsolutePath();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			file = new File(path); 
			fileInputStream = new FileInputStream(file);			
		} 
		catch (Exception e) {
		}

		Response.ResponseBuilder responseBuilder = Response.ok(fileInputStream);
		//add length?
		responseBuilder.header("Content-Disposition","attachment; filename = " + file.getName());

		return responseBuilder.build();
	}
}
