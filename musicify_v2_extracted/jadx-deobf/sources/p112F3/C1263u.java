package p112F3;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import p127Fi.C1443i;

/* JADX INFO: renamed from: F3.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1263u extends C1253k {

    /* JADX INFO: renamed from: b */
    public final int f3822b;

    public C1263u() {
        super(2008);
        this.f3822b = 1;
    }

    /* JADX INFO: renamed from: a */
    public static C1263u m2222a(int i10, IOException iOException) {
        int i11;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i11 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i11 = 1004;
        } else {
            i11 = (message == null || !C1443i.m2492l(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i11 == 2007 ? new C1262t(2007, iOException, "Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted") : new C1263u(i11, i10, iOException);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1263u(int i10, int i11, IOException iOException) {
        if (i10 == 2000 && i11 == 1) {
            i10 = 2001;
        }
        super(i10, iOException);
        this.f3822b = i11;
    }

    public C1263u(int i10, IOException iOException, String str) {
        super(str, iOException, i10 == 2000 ? 2001 : i10);
        this.f3822b = 1;
    }
}
