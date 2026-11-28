package S1;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.BR;
import java.util.UUID;
import p252m1.C5460n0;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: S1.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2116k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.T f19054a = new p506z0.T(b.f19057a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p506z0.T f19055b = new p506z0.T(a.f19056a);

    /* JADX INFO: renamed from: S1.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f19056a = new a(0);

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: S1.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f19057a = new b(0);

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "DEFAULT_TEST_TAG";
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0226  */
    /* JADX WARN: Code duplicated, block: B:102:0x022a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0251  */
    /* JADX WARN: Code duplicated, block: B:107:0x025b  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:54:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0110  */
    /* JADX WARN: Code duplicated, block: B:58:0x0119  */
    /* JADX WARN: Code duplicated, block: B:59:0x011b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0134  */
    /* JADX WARN: Code duplicated, block: B:68:0x0154  */
    /* JADX WARN: Code duplicated, block: B:69:0x0156  */
    /* JADX WARN: Code duplicated, block: B:72:0x015d  */
    /* JADX WARN: Code duplicated, block: B:73:0x015f  */
    /* JADX WARN: Code duplicated, block: B:79:0x017c  */
    /* JADX WARN: Code duplicated, block: B:82:0x019b  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:94:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:98:0x0200  */
    public static final void a(S s10, p308oi.a aVar, T t9, H0.h hVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        p308oi.a aVar2;
        T t10;
        int i13;
        boolean z10;
        p308oi.a aVar3;
        S0 s0A0;
        p308oi.a aVar4;
        View view;
        O1.c cVar;
        String str;
        O1.n nVar;
        C6994q.b bVarL;
        InterfaceC7000t0 interfaceC7000t0J;
        Object objA;
        InterfaceC6988n.a.C0912a c0912a;
        UUID uuid;
        boolean zBooleanValue;
        Object objA2;
        String str2;
        boolean z11;
        L l;
        int i14;
        boolean z12;
        int i15;
        boolean z13;
        boolean zO;
        Object objA3;
        boolean z14;
        boolean z15;
        boolean zO2;
        Object objA4;
        boolean z16;
        Object objA5;
        boolean zC;
        Object objA6;
        boolean zC2;
        Object objA7;
        boolean zC3;
        Object objA8;
        o1.E.a aVar5;
        int i16;
        int i17;
        S s11 = s10;
        C6994q c6994qI = interfaceC6988n.i(-1772091631);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(s11) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i18 = i11 & 2;
        if (i18 == 0) {
            if ((i10 & 48) == 0) {
                aVar2 = aVar;
                i12 |= c6994qI.C(aVar2) ? 32 : 16;
            }
            if ((i10 & BR.showDescription) == 0) {
                t10 = t9;
                if (c6994qI.O(t10)) {
                    i17 = 256;
                } else {
                    i17 = 128;
                }
                i12 |= i17;
            } else {
                t10 = t9;
            }
            if ((i10 & 3072) == 0) {
                if (c6994qI.C(hVar)) {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i16 = 1024;
                }
                i12 |= i16;
            }
            i13 = i12;
            if ((i13 & 1171) != 1170) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i13 & 1, z10)) {
                if (i18 != 0) {
                    aVar4 = null;
                } else {
                    aVar4 = aVar2;
                }
                view = (View) c6994qI.y(AndroidCompositionLocals_androidKt.f29976f);
                cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
                str = (String) c6994qI.y(f19054a);
                nVar = (O1.n) c6994qI.y(C5675o0.f67971n);
                bVarL = c6994qI.L();
                interfaceC7000t0J = C4.f.j(hVar, c6994qI);
                Object[] objArr = new Object[0];
                objA = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = C2125u.f19087a;
                    c6994qI.t(objA);
                }
                uuid = (UUID) L0.d.d(objArr, (p308oi.a) objA, c6994qI, 48);
                zBooleanValue = ((Boolean) c6994qI.y(f19055b)).booleanValue();
                objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    str2 = str;
                    z11 = false;
                    L l10 = new L(aVar4, t10, str2, view, cVar, s11, uuid, zBooleanValue);
                    s11 = s11;
                    l10.k(bVarL, new H0.h(-297523940, new y(l10, interfaceC7000t0J), true));
                    c6994qI.t(l10);
                    objA2 = l10;
                } else {
                    str2 = str;
                    z11 = false;
                }
                l = (L) objA2;
                boolean zC4 = c6994qI.C(l);
                i14 = i13 & 112;
                if (i14 == 32) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                boolean z17 = zC4 | z12;
                i15 = i13 & 896;
                if (i15 == 256) {
                    z13 = true;
                } else {
                    z13 = z11;
                }
                zO = z17 | z13 | c6994qI.O(str2) | c6994qI.e(nVar.ordinal());
                objA3 = c6994qI.A();
                if (zO || objA3 == c0912a) {
                    C2118m c2118m = new C2118m(l, aVar4, t9, str2, nVar);
                    c6994qI.t(c2118m);
                    objA3 = c2118m;
                }
                p506z0.V.c(l, (p308oi.l) objA3, c6994qI);
                boolean zC5 = c6994qI.C(l);
                if (i14 == 32) {
                    z14 = true;
                } else {
                    z14 = z11;
                }
                boolean z18 = z14 | zC5;
                if (i15 == 256) {
                    z15 = true;
                } else {
                    z15 = z11;
                }
                zO2 = z18 | z15 | c6994qI.O(str2) | c6994qI.e(nVar.ordinal());
                objA4 = c6994qI.A();
                if (zO2 || objA4 == c0912a) {
                    C2119n c2119n = new C2119n(l, aVar4, t9, str2, nVar);
                    c6994qI.t(c2119n);
                    objA4 = c2119n;
                }
                c6994qI.D((p308oi.a) objA4);
                boolean zC6 = c6994qI.C(l);
                if ((i13 & 14) == 4) {
                    z11 = true;
                }
                z16 = zC6 | z11;
                objA5 = c6994qI.A();
                if (z16 || objA5 == c0912a) {
                    objA5 = new C2121p(l, s11);
                    c6994qI.t(objA5);
                }
                p506z0.V.c(s11, (p308oi.l) objA5, c6994qI);
                zC = c6994qI.C(l);
                objA6 = c6994qI.A();
                if (zC || objA6 == c0912a) {
                    objA6 = new C2122q(l, null);
                    c6994qI.t(objA6);
                }
                p506z0.V.g(l, (p308oi.p) objA6, c6994qI);
                O0.i.a aVar6 = O0.i.a.f14365a;
                zC2 = c6994qI.C(l);
                objA7 = c6994qI.A();
                if (zC2 || objA7 == c0912a) {
                    objA7 = new r(l, 0);
                    c6994qI.t(objA7);
                }
                O0.i iVarA = C5460n0.a(aVar6, (p308oi.l) objA7);
                zC3 = c6994qI.C(l) | c6994qI.e(nVar.ordinal());
                objA8 = c6994qI.A();
                if (zC3 || objA8 == c0912a) {
                    objA8 = new C2123s(l, nVar);
                    c6994qI.t(objA8);
                }
                InterfaceC5434a0 interfaceC5434a0 = (InterfaceC5434a0) objA8;
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                J0 j0T = c6994qI.T();
                O0.i iVarC = O0.h.c(iVarA, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar5 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar5);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                c6994qI.Y(true);
                aVar3 = aVar4;
            } else {
                c6994qI.I();
                aVar3 = aVar2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new C2124t(s11, aVar3, t9, hVar, i10, i11);
            }
        }
        i12 |= 48;
        aVar2 = aVar;
        if ((i10 & BR.showDescription) == 0) {
            t10 = t9;
            if (c6994qI.O(t10)) {
                i17 = 256;
            } else {
                i17 = 128;
            }
            i12 |= i17;
        } else {
            t10 = t9;
        }
        if ((i10 & 3072) == 0) {
            if (c6994qI.C(hVar)) {
                i16 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i16 = 1024;
            }
            i12 |= i16;
        }
        i13 = i12;
        if ((i13 & 1171) != 1170) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c6994qI.s(i13 & 1, z10)) {
            if (i18 != 0) {
                aVar4 = null;
            } else {
                aVar4 = aVar2;
            }
            view = (View) c6994qI.y(AndroidCompositionLocals_androidKt.f29976f);
            cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
            str = (String) c6994qI.y(f19054a);
            nVar = (O1.n) c6994qI.y(C5675o0.f67971n);
            bVarL = c6994qI.L();
            interfaceC7000t0J = C4.f.j(hVar, c6994qI);
            Object[] objArr2 = new Object[0];
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C2125u.f19087a;
                c6994qI.t(objA);
            }
            uuid = (UUID) L0.d.d(objArr2, (p308oi.a) objA, c6994qI, 48);
            zBooleanValue = ((Boolean) c6994qI.y(f19055b)).booleanValue();
            objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                str2 = str;
                z11 = false;
                L l11 = new L(aVar4, t10, str2, view, cVar, s11, uuid, zBooleanValue);
                s11 = s11;
                l11.k(bVarL, new H0.h(-297523940, new y(l11, interfaceC7000t0J), true));
                c6994qI.t(l11);
                objA2 = l11;
            } else {
                str2 = str;
                z11 = false;
            }
            l = (L) objA2;
            boolean zC7 = c6994qI.C(l);
            i14 = i13 & 112;
            if (i14 == 32) {
                z12 = true;
            } else {
                z12 = z11;
            }
            boolean z19 = zC7 | z12;
            i15 = i13 & 896;
            if (i15 == 256) {
                z13 = true;
            } else {
                z13 = z11;
            }
            zO = z19 | z13 | c6994qI.O(str2) | c6994qI.e(nVar.ordinal());
            objA3 = c6994qI.A();
            if (zO) {
                C2118m c2118m2 = new C2118m(l, aVar4, t9, str2, nVar);
                c6994qI.t(c2118m2);
                objA3 = c2118m2;
            } else {
                C2118m c2118m3 = new C2118m(l, aVar4, t9, str2, nVar);
                c6994qI.t(c2118m3);
                objA3 = c2118m3;
            }
            p506z0.V.c(l, (p308oi.l) objA3, c6994qI);
            boolean zC8 = c6994qI.C(l);
            if (i14 == 32) {
                z14 = true;
            } else {
                z14 = z11;
            }
            boolean z110 = z14 | zC8;
            if (i15 == 256) {
                z15 = true;
            } else {
                z15 = z11;
            }
            zO2 = z110 | z15 | c6994qI.O(str2) | c6994qI.e(nVar.ordinal());
            objA4 = c6994qI.A();
            if (zO2) {
                C2119n c2119n2 = new C2119n(l, aVar4, t9, str2, nVar);
                c6994qI.t(c2119n2);
                objA4 = c2119n2;
            } else {
                C2119n c2119n3 = new C2119n(l, aVar4, t9, str2, nVar);
                c6994qI.t(c2119n3);
                objA4 = c2119n3;
            }
            c6994qI.D((p308oi.a) objA4);
            boolean zC9 = c6994qI.C(l);
            if ((i13 & 14) == 4) {
                z11 = true;
            }
            z16 = zC9 | z11;
            objA5 = c6994qI.A();
            if (z16) {
                objA5 = new C2121p(l, s11);
                c6994qI.t(objA5);
            } else {
                objA5 = new C2121p(l, s11);
                c6994qI.t(objA5);
            }
            p506z0.V.c(s11, (p308oi.l) objA5, c6994qI);
            zC = c6994qI.C(l);
            objA6 = c6994qI.A();
            if (zC) {
                objA6 = new C2122q(l, null);
                c6994qI.t(objA6);
            } else {
                objA6 = new C2122q(l, null);
                c6994qI.t(objA6);
            }
            p506z0.V.g(l, (p308oi.p) objA6, c6994qI);
            O0.i.a aVar7 = O0.i.a.f14365a;
            zC2 = c6994qI.C(l);
            objA7 = c6994qI.A();
            if (zC2) {
                objA7 = new r(l, 0);
                c6994qI.t(objA7);
            } else {
                objA7 = new r(l, 0);
                c6994qI.t(objA7);
            }
            O0.i iVarA2 = C5460n0.a(aVar7, (p308oi.l) objA7);
            zC3 = c6994qI.C(l) | c6994qI.e(nVar.ordinal());
            objA8 = c6994qI.A();
            if (zC3) {
                objA8 = new C2123s(l, nVar);
                c6994qI.t(objA8);
            } else {
                objA8 = new C2123s(l, nVar);
                c6994qI.t(objA8);
            }
            InterfaceC5434a0 interfaceC5434a1 = (InterfaceC5434a0) objA8;
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarA2, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar5 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar5);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a1, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.Y(true);
            aVar3 = aVar4;
        } else {
            c6994qI.I();
            aVar3 = aVar2;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2124t(s11, aVar3, t9, hVar, i10, i11);
        }
    }

    public static final boolean b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) == 0) ? false : true;
    }
}
