package p743l3;

import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p118F9.C1365k;
import p212K.C3036o1;
import p234L0.C3410c;
import p292Nj.C4060K;
import p355Qj.C4888s;
import p457W.C7353t0;
import p480X2.C7599b;
import p480X2.C7617t;
import p480X2.InterfaceC7616s;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import vi.InterfaceC23818g;

/* JADX INFO: renamed from: l3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20124e {

    /* JADX INFO: renamed from: l3.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a extends C19980k implements InterfaceC21222a<C20120a> {

        /* JADX INFO: renamed from: a */
        public static final a f65040a = new a(0, C20120a.class, "<init>", "<init>()V", 0);

        @Override // p803oi.InterfaceC21222a
        public final C20120a invoke() {
            return new C20120a();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m26664a(final String str, InterfaceC7616s interfaceC7616s, final C20125f c20125f, int i10, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-192911377);
        int i13 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i11;
        int i14 = i12 & 2;
        if (i14 != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31809O(interfaceC7616s) ? 32 : 16;
        }
        int i15 = i13 | (c25613qMo31819i.mo31809O(c20125f) ? 256 : 128);
        int i16 = i12 & 8;
        if (i16 != 0) {
            i15 |= 3072;
        } else if ((i11 & 3072) == 0) {
            i15 |= c25613qMo31819i.mo31815e(i10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i15 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.m31941z0();
            if ((i11 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                if (i14 != 0) {
                    interfaceC7616s = InterfaceC7616s.a.f25880a;
                }
                if (i16 != 0) {
                    i10 = Log.LOG_LEVEL_OFF;
                }
            } else {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            c25613qMo31819i.mo31836z(1849434622);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = a.f65040a;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) ((InterfaceC23818g) objMo31795A);
            c25613qMo31819i.mo31836z(-1115894518);
            c25613qMo31819i.mo31836z(1886828752);
            if (!(c25613qMo31819i.f88055a instanceof C7599b)) {
                C4060K.m6155g();
                throw null;
            }
            c25613qMo31819i.mo31822l();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(new C7617t(interfaceC21222a));
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(str, new C4888s(2), c25613qMo31819i);
            C25528H1.m31692c(interfaceC7616s, new C3410c(1), c25613qMo31819i);
            C25528H1.m31692c(c20125f, new C7353t0(1), c25613qMo31819i);
            C3036o1 c3036o1 = new C3036o1(1);
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(i10))) {
                c25613qMo31819i.mo31830t(Integer.valueOf(i10));
                c25613qMo31819i.mo31811a(Integer.valueOf(i10), c3036o1);
            }
            C1365k.m2303g(c25613qMo31819i, true, false, false);
        }
        final InterfaceC7616s interfaceC7616s2 = interfaceC7616s;
        final int i17 = i10;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: l3.d
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    int i18 = i17;
                    C20124e.m26664a(str, interfaceC7616s2, c20125f, i18, (InterfaceC25604n) obj, iM16738m, i12);
                    return Unit.f64582a;
                }
            };
        }
    }
}
