package p939wk;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* JADX INFO: renamed from: wk.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24733H extends C24738b {

    /* JADX INFO: renamed from: m */
    public final Socket f84236m;

    public C24733H(Socket socket) {
        this.f84236m = socket;
    }

    @Override // p939wk.C24738b
    /* JADX INFO: renamed from: j */
    public final void mo27484j() {
        Socket socket = this.f84236m;
        try {
            socket.close();
        } catch (AssertionError e10) {
            if (!C24758v.m30836c(e10)) {
                throw e10;
            }
            C24759w.f84295a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e10);
        } catch (Exception e11) {
            C24759w.f84295a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e11);
        }
    }

    /* JADX INFO: renamed from: k */
    public final IOException m30770k(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
