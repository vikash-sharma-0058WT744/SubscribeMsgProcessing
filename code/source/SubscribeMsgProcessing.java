

// -----( IS Java Code Template v1.2

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
import java.net.InetAddress;
// --- <<IS-END-IMPORTS>> ---

public final class SubscribeMsgProcessing

{
	// ---( internal utility methods )---

	final static SubscribeMsgProcessing _instance = new SubscribeMsgProcessing();

	static SubscribeMsgProcessing _newInstance() { return new SubscribeMsgProcessing(); }

	static SubscribeMsgProcessing _cast(Object o) { return (SubscribeMsgProcessing)o; }

	// ---( server methods )---




	public static final void GetHostNameJAVAsvc (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(GetHostNameJAVAsvc)>> ---
		// @sigtype java 3.5
		// [i] field:0:required hostName
		try {
		        String hostname = InetAddress.getLocalHost().getHostName();
		        IDataCursor cursor = pipeline.getCursor();
		        cursor.insertAfter("hostName", hostname);
		        cursor.destroy();
		    } catch (Exception e) {
		        throw new ServiceException("Unable to get hostname: " + e.getMessage());
		    }
		// --- <<IS-END>> ---

                
	}
}

