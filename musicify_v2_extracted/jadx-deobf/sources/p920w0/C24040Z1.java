package p920w0;

import ai.C8535l;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p151H0.C1852h;
import p151H0.C1853i;
import p212K.C2950E0;
import p388Sa.C5807l;
import p388Sa.C5808m;
import p438V0.C7017y;
import p469Wb.C7459v;
import p803oi.InterfaceC21237p;
import p807p0.C21296A0;
import p807p0.C21298B0;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25545P0;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.Z1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24040Z1 {

    /* JADX INFO: renamed from: a */
    public static final C25519E1 f80620a;

    static {
        C8535l.m11031b(new C5807l(6));
        f80620a = new C25519E1(new C5808m(3));
    }

    /* JADX INFO: renamed from: a */
    public static final void m30359a(final C24158o0 c24158o0, final InterfaceC23999T2 interfaceC23999T2, final C24066c4 c24066c4, final C24156n6 c24156n6, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(904511636);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c24158o0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC23999T2) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c24066c4) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c24156n6) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 9363) != 9362)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            C23889D3 c23889d3M30275a = C23882C3.m30275a(0.0f, 7, 0L, false);
            long j10 = c24158o0.f81318a;
            boolean zMo31816f = c25613qMo31819i.mo31816f(j10);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31816f || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C21296A0(j10, C7017y.m9469b(j10, 0.4f));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C25520F.m31682b(new C25545P0[]{C24173q0.f81449a.mo31680b(c24158o0), f80620a.mo31680b(interfaceC23999T2), C2950E0.f9550a.mo31680b(c23889d3M30275a), C24074d4.f80856a.mo31680b(c24066c4), C21298B0.f69175a.mo31680b((C21296A0) objMo31795A), C24164o6.f81381a.mo31680b(c24156n6)}, C1853i.m3073c(-1750539308, true, new C24033Y1(c24156n6, 0, c1852h), c25613qMo31819i), c25613qMo31819i, 56);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.X1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    C24040Z1.m30359a(c24158o0, interfaceC23999T2, c24066c4, c24156n6, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30360b(C24158o0 c24158o0, C24066c4 c24066c4, C24156n6 c24156n6, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        C24158o0 c24158o1;
        C1852h c1852h2;
        C24156n6 c24156n7;
        C24066c4 c24066c5;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-449719819);
        int i11 = (c25613qMo31819i.mo31809O(c24158o0) ? 4 : 2) | i10 | 144;
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 1171) != 1170)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                c24066c4 = (C24066c4) c25613qMo31819i.mo31835y(C24074d4.f80856a);
                c24156n6 = (C24156n6) c25613qMo31819i.mo31835y(C24164o6.f81381a);
            } else {
                c25613qMo31819i.mo31803I();
            }
            int i12 = i11 & (-1009);
            C24066c4 c24066c6 = c24066c4;
            C24156n6 c24156n8 = c24156n6;
            c25613qMo31819i.m31918Z();
            c24158o1 = c24158o0;
            m30359a(c24158o1, (InterfaceC23999T2) c25613qMo31819i.mo31835y(f80620a), c24066c6, c24156n8, c1852h, c25613qMo31819i, (i12 & 14) | 24576);
            c1852h2 = c1852h;
            c24066c5 = c24066c6;
            c24156n7 = c24156n8;
        } else {
            c24158o1 = c24158o0;
            c1852h2 = c1852h;
            c25613qMo31819i.mo31803I();
            c24156n7 = c24156n6;
            c24066c5 = c24066c4;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C7459v(c24158o1, c24066c5, c24156n7, c1852h2, i10);
        }
    }
}
