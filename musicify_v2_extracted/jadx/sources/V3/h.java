package V3;

import F3.t;
import F3.w;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import p509z3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23408a;

    public h(int i10) {
        this.f23408a = i10;
    }

    @Override // V3.i
    public final long a(i.c cVar) {
        for (Throwable cause = cVar.f23415a; cause != null; cause = cause.getCause()) {
            if ((cause instanceof B) || (cause instanceof FileNotFoundException) || (cause instanceof t) || (cause instanceof j.g)) {
                return C.TIME_UNSET;
            }
            if ((cause instanceof F3.k) && ((F3.k) cause).f3751a == 2008) {
                return C.TIME_UNSET;
            }
        }
        return Math.min((cVar.f23416b - 1) * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 5000);
    }

    public final i.b b(i.a aVar, i.c cVar) {
        int i10;
        IOException iOException = cVar.f23415a;
        Throwable cause = iOException;
        while (true) {
            if (cause == null || cause == cause.getCause()) {
                if (!(iOException instanceof w) || ((i10 = ((w) iOException).f3811c) != 400 && i10 != 403 && i10 != 404 && i10 != 410 && i10 != 416 && i10 != 500 && i10 != 503)) {
                    return null;
                }
                break;
                break;
                break;
                break;
                break;
                break;
                break;
            }
            if ((cause instanceof SSLException) || (cause instanceof SocketException) || (cause instanceof UnknownHostException)) {
                break;
            }
            cause = cause.getCause();
        }
        if (aVar.f23409a - aVar.f23410b > 1) {
            return new i.b(1, 300000L);
        }
        if (aVar.f23411c - aVar.f23412d > 1) {
            return new i.b(2, 180000L);
        }
        return null;
    }

    @Override // V3.i
    public final int getMinimumLoadableRetryCount(int i10) {
        int i11 = this.f23408a;
        if (i11 == -1) {
            return i10 == 7 ? 6 : 3;
        }
        return i11;
    }
}
