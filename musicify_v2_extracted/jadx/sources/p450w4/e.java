package p450w4;

import A.b;
import C4.d;
import F4.g;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;
import java.util.Objects;
import p490y4.a;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements n.a {
    @Override // w4.n.a
    public final boolean a(r rVar) {
        String str = rVar.f86915o;
        return Objects.equals(str, MimeTypes.TEXT_SSA) || Objects.equals(str, MimeTypes.TEXT_VTT) || Objects.equals(str, MimeTypes.APPLICATION_MP4VTT) || Objects.equals(str, MimeTypes.APPLICATION_SUBRIP) || Objects.equals(str, MimeTypes.APPLICATION_TX3G) || Objects.equals(str, MimeTypes.APPLICATION_PGS) || Objects.equals(str, MimeTypes.APPLICATION_VOBSUB) || Objects.equals(str, MimeTypes.APPLICATION_DVBSUBS) || Objects.equals(str, MimeTypes.APPLICATION_TTML);
    }

    @Override // w4.n.a
    public final int b(r rVar) {
        String str = rVar.f86915o;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        throw new IllegalArgumentException(b.e("Unsupported MIME type: ", str));
    }

    @Override // w4.n.a
    public final n c(r rVar) {
        String str = rVar.f86915o;
        if (str != null) {
            List<byte[]> list = rVar.f86918r;
            switch (str) {
                case "application/dvbsubs":
                    return new a(list);
                case "application/pgs":
                    return new p510z4.a();
                case "application/x-mp4-vtt":
                    return new F4.a();
                case "text/vtt":
                    return new g();
                case "application/x-quicktime-tx3g":
                    return new D4.a(list);
                case "text/x-ssa":
                    return new A4.b(list);
                case "application/vobsub":
                    return new E4.a(list);
                case "application/x-subrip":
                    return new B4.a();
                case "application/ttml+xml":
                    return new d();
            }
        }
        throw new IllegalArgumentException(b.e("Unsupported MIME type: ", str));
    }
}
