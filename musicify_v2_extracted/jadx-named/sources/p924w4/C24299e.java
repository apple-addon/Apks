package p924w4;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;
import java.util.Objects;
import p000A.C0001b;
import p004A4.C0063b;
import p026B4.C0239a;
import p048C4.C0556d;
import p070D4.C0783a;
import p092E4.C0998a;
import p113F4.C1269a;
import p113F4.C1275g;
import p967y4.C25285a;
import p987z3.C25739r;
import p988z4.C25748a;

/* JADX INFO: renamed from: w4.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24299e implements InterfaceC24308n.a {
    @Override // p924w4.InterfaceC24308n.a
    /* JADX INFO: renamed from: a */
    public final boolean mo30516a(C25739r c25739r) {
        String str = c25739r.f88847o;
        return Objects.equals(str, MimeTypes.TEXT_SSA) || Objects.equals(str, MimeTypes.TEXT_VTT) || Objects.equals(str, MimeTypes.APPLICATION_MP4VTT) || Objects.equals(str, MimeTypes.APPLICATION_SUBRIP) || Objects.equals(str, MimeTypes.APPLICATION_TX3G) || Objects.equals(str, MimeTypes.APPLICATION_PGS) || Objects.equals(str, MimeTypes.APPLICATION_VOBSUB) || Objects.equals(str, MimeTypes.APPLICATION_DVBSUBS) || Objects.equals(str, MimeTypes.APPLICATION_TTML);
    }

    @Override // p924w4.InterfaceC24308n.a
    /* JADX INFO: renamed from: b */
    public final int mo30517b(C25739r c25739r) {
        String str = c25739r.f88847o;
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
        throw new IllegalArgumentException(C0001b.m5e("Unsupported MIME type: ", str));
    }

    @Override // p924w4.InterfaceC24308n.a
    /* JADX INFO: renamed from: c */
    public final InterfaceC24308n mo30518c(C25739r c25739r) {
        String str = c25739r.f88847o;
        if (str != null) {
            List<byte[]> list = c25739r.f88850r;
            switch (str) {
                case "application/dvbsubs":
                    return new C25285a(list);
                case "application/pgs":
                    return new C25748a();
                case "application/x-mp4-vtt":
                    return new C1269a();
                case "text/vtt":
                    return new C1275g();
                case "application/x-quicktime-tx3g":
                    return new C0783a(list);
                case "text/x-ssa":
                    return new C0063b(list);
                case "application/vobsub":
                    return new C0998a(list);
                case "application/x-subrip":
                    return new C0239a();
                case "application/ttml+xml":
                    return new C0556d();
            }
        }
        throw new IllegalArgumentException(C0001b.m5e("Unsupported MIME type: ", str));
    }
}
