package p927w7;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p116F7.C1332o;
import p151H0.C1852h;
import p151H0.C1853i;
import p293O.C4187W0;
import p295O1.C4303q;
import p298O4.C4393z;
import p368Rb.C5068n;
import p389Sb.C6066i;
import p438V0.C7017y;
import p558b0.C9705o0;
import p568bc.C9916a;
import p568bc.C9923h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p888u1.C23401f;
import p920w0.C23984R1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w7.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24329I {

    /* JADX INFO: renamed from: a */
    public static final long f82200a;

    /* JADX INFO: renamed from: b */
    public static final long f82201b;

    /* JADX INFO: renamed from: w7.I$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f82202a;

        public a(boolean z10) {
            this.f82202a = z10;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23984R1.m30322c(C23401f.m29694b(R.drawable.playlistedit_redo, interfaceC25604n2, 54), C4303q.m6520s(interfaceC25604n2, R.string.redo), null, this.f82202a ? C24329I.f82200a : C24329I.f82201b, interfaceC25604n2, 0, 4);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: w7.I$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f82203a;

        public b(boolean z10) {
            this.f82203a = z10;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23984R1.m30322c(C23401f.m29694b(R.drawable.playlistedit_undo, interfaceC25604n2, 54), C4303q.m6520s(interfaceC25604n2, R.string.undo), null, this.f82203a ? C24329I.f82200a : C24329I.f82201b, interfaceC25604n2, 0, 4);
            }
            return Unit.f64582a;
        }
    }

    static {
        int i10 = C7017y.f23613j;
        f82200a = C7017y.f23608e;
        f82201b = C9923h.f36322i;
    }

    /* JADX INFO: renamed from: a */
    public static final void m30536a(InterfaceC21222a<Unit> onClick, InterfaceC25604n interfaceC25604n, final int i10) {
        final InterfaceC21222a<Unit> interfaceC21222a;
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1608144775);
        int i11 = (c25613qMo31819i.mo31797C(onClick) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a = onClick;
        } else {
            interfaceC21222a = onClick;
            C6066i.m8408a(C24348b.f82286a, interfaceC21222a, false, 0L, c25613qMo31819i, ((i11 << 3) & 112) | 6, 12);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, interfaceC21222a) { // from class: w7.G

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC21222a f82198a;

                {
                    this.f82198a = interfaceC21222a;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C24329I.m30536a(this.f82198a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30537b(InterfaceC21222a<Unit> onClick, InterfaceC25604n interfaceC25604n, int i10) {
        InterfaceC21222a<Unit> interfaceC21222a;
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1003398763);
        int i11 = (c25613qMo31819i.mo31797C(onClick) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a = onClick;
        } else {
            interfaceC21222a = onClick;
            C6066i.m8408a(C24348b.f82287b, interfaceC21222a, false, 0L, c25613qMo31819i, ((i11 << 3) & 112) | 6, 12);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C4187W0(interfaceC21222a, i10, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static final void m30538c(boolean z10, InterfaceC21222a onClick, InterfaceC25604n interfaceC25604n, final int i10) {
        final boolean z11;
        final InterfaceC21222a interfaceC21222a;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1388124871);
        int i11 = (c25613qMo31819i.mo31813c(false) ? 4 : 2) | i10 | (c25613qMo31819i.mo31813c(z10) ? 32 : 16) | (c25613qMo31819i.mo31797C(onClick) ? 256 : 128);
        if ((i11 & C13449BR.forceLyricsButtonEnabled) != 146 || !c25613qMo31819i.mo31820j()) {
            if (z10) {
                z11 = z10;
                interfaceC21222a = onClick;
                C6066i.m8408a(C1853i.m3073c(-1264219180, true, new C24328H(z10), c25613qMo31819i), interfaceC21222a, z11, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36202l, c25613qMo31819i, ((i11 >> 3) & 112) | 6 | ((i11 << 3) & 896), 0);
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p(z11, interfaceC21222a, i10) { // from class: w7.E

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ boolean f82194a;

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ InterfaceC21222a f82195b;

                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(1);
                        C24329I.m30538c(this.f82194a, this.f82195b, (InterfaceC25604n) obj, iM16738m);
                        return Unit.f64582a;
                    }
                };
            }
        }
        c25613qMo31819i.mo31803I();
        z11 = z10;
        interfaceC21222a = onClick;
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z11, interfaceC21222a, i10) { // from class: w7.E

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ boolean f82194a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21222a f82195b;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C24329I.m30538c(this.f82194a, this.f82195b, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m30539d(boolean z10, InterfaceC21222a<Unit> redo, InterfaceC25604n interfaceC25604n, int i10) {
        boolean z11;
        C19981l.m26525g(redo, "redo");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1301875222);
        int i11 = (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(redo) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            z11 = z10;
        } else {
            C1852h c1852hM3073c = C1853i.m3073c(-883519040, true, new a(z10), c25613qMo31819i);
            c25613qMo31819i.mo31810P(-2006619118);
            boolean z12 = (i11 & 112) == 32;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z12 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C1332o(redo, 7);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            z11 = z10;
            C6066i.m8408a(c1852hM3073c, (InterfaceC21222a) objMo31795A, z11, 0L, c25613qMo31819i, ((i11 << 6) & 896) | 6, 8);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C9705o0(z11, redo, i10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m30540e(boolean z10, final InterfaceC21222a<Unit> undo, InterfaceC25604n interfaceC25604n, final int i10) {
        final boolean z11;
        C19981l.m26525g(undo, "undo");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1060458300);
        int i11 = (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(undo) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            z11 = z10;
        } else {
            C1852h c1852hM3073c = C1853i.m3073c(-642102118, true, new b(z10), c25613qMo31819i);
            c25613qMo31819i.mo31810P(-612083976);
            boolean z12 = (i11 & 112) == 32;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z12 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C4393z(undo, 8);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            z11 = z10;
            C6066i.m8408a(c1852hM3073c, (InterfaceC21222a) objMo31795A, z11, 0L, c25613qMo31819i, ((i11 << 6) & 896) | 6, 8);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z11, undo, i10) { // from class: w7.F

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ boolean f82196a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21222a f82197b;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C24329I.m30540e(this.f82196a, this.f82197b, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
