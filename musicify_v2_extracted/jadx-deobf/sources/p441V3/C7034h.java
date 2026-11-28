package p441V3;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import p112F3.C1253k;
import p112F3.C1262t;
import p112F3.C1265w;
import p987z3.C25701B;

/* JADX INFO: renamed from: V3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7034h implements InterfaceC7035i {

    /* JADX INFO: renamed from: a */
    public final int f23712a;

    public C7034h(int i10) {
        this.f23712a = i10;
    }

    @Override // p441V3.InterfaceC7035i
    /* JADX INFO: renamed from: a */
    public final long mo9534a(InterfaceC7035i.c cVar) {
        for (Throwable cause = cVar.f23719a; cause != null; cause = cause.getCause()) {
            if ((cause instanceof C25701B) || (cause instanceof FileNotFoundException) || (cause instanceof C1262t) || (cause instanceof C7036j.g)) {
                return C16311C.TIME_UNSET;
            }
            if ((cause instanceof C1253k) && ((C1253k) cause).f3762a == 2008) {
                return C16311C.TIME_UNSET;
            }
        }
        return Math.min((cVar.f23720b - 1) * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 5000);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC7035i.b m9535b(InterfaceC7035i.a aVar, InterfaceC7035i.c cVar) {
        int i10;
        IOException iOException = cVar.f23719a;
        Throwable cause = iOException;
        while (true) {
            if (cause == null || cause == cause.getCause()) {
                if (!(iOException instanceof C1265w) || ((i10 = ((C1265w) iOException).f3823c) != 400 && i10 != 403 && i10 != 404 && i10 != 410 && i10 != 416 && i10 != 500 && i10 != 503)) {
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
        if (aVar.f23713a - aVar.f23714b > 1) {
            return new InterfaceC7035i.b(1, 300000L);
        }
        if (aVar.f23715c - aVar.f23716d > 1) {
            return new InterfaceC7035i.b(2, 180000L);
        }
        return null;
    }

    @Override // p441V3.InterfaceC7035i
    public final int getMinimumLoadableRetryCount(int i10) {
        int i11 = this.f23712a;
        if (i11 == -1) {
            return i10 == 7 ? 6 : 3;
        }
        return i11;
    }
}
