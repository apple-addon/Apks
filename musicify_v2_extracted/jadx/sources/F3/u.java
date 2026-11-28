package F3;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class u extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3810b;

    public u() {
        super(2008);
        this.f3810b = 1;
    }

    public static u a(int i10, IOException iOException) {
        int i11;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i11 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i11 = 1004;
        } else {
            i11 = (message == null || !Fi.i.l(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i11 == 2007 ? new t(2007, iOException, "Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted") : new u(i11, i10, iOException);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u(int i10, int i11, IOException iOException) {
        if (i10 == 2000 && i11 == 1) {
            i10 = 2001;
        }
        super(i10, iOException);
        this.f3810b = i11;
    }

    public u(int i10, IOException iOException, String str) {
        super(str, iOException, i10 == 2000 ? 2001 : i10);
        this.f3810b = 1;
    }
}
