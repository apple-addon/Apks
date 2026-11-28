package wk;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H extends C6712b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Socket f82392m;

    public H(Socket socket) {
        this.f82392m = socket;
    }

    @Override // wk.C6712b
    public final void j() {
        Socket socket = this.f82392m;
        try {
            socket.close();
        } catch (AssertionError e10) {
            if (!v.c(e10)) {
                throw e10;
            }
            w.f82450a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e10);
        } catch (Exception e11) {
            w.f82450a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e11);
        }
    }

    public final IOException k(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
