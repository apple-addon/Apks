package p242la;

import Ba.C0960c;
import E1.M;
import F7.C1126e;
import K.A0;
import K.U;
import Kf.f;
import O0.i;
import R6.b;
import Rb.C1872a;
import Rb.I;
import Rb.n;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.InterfaceC2050b1;
import S.T0;
import U5.B;
import V0.C2558y;
import V0.r;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p003a0.h;
import p036bc.g;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p268mh.C5511h;
import p268mh.C5525w;
import p268mh.x;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p308oi.q;
import p411u1.c;
import p446w0.L;
import p446w0.S5;
import p447w1.C6557l;
import p447w1.v;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: renamed from: la.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5376t0 {

    /* JADX INFO: renamed from: la.t0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f64178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f64179b;

        public a(int i10, long j10) {
            this.f64178a = i10;
            this.f64179b = j10;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2050b1 Button = interfaceC2050b1;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(Button, "$this$Button");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                A0.a(c.a(this.f64178a, interfaceC6988n2, 0), null, null, null, InterfaceC5453k.a.f64980b, 0.0f, new r(this.f64179b, 5), interfaceC6988n2, 24632, 44);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x0157  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public static final void a(final p308oi.a<Unit> onClick, final int i10, final String label, final long j10, final long j11, final float f10, i iVar, boolean z10, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        int i13;
        boolean z11;
        boolean z12;
        float f11;
        boolean z13;
        Object objA;
        i iVar2;
        final boolean z14;
        S0 s0A0;
        l.g(onClick, "onClick");
        l.g(label, "label");
        C6994q c6994qI = interfaceC6988n.i(-463224102);
        if ((i11 & 6) == 0) {
            i13 = (c6994qI.C(onClick) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c6994qI.e(i10) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i13 |= c6994qI.O(label) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c6994qI.f(j10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= c6994qI.f(j11) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            i13 |= c6994qI.d(f10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i14 = 1572864 | i13;
        int i15 = i12 & 128;
        if (i15 == 0) {
            if ((12582912 & i11) == 0) {
                z11 = z10;
                i14 |= c6994qI.c(z11) ? 8388608 : 4194304;
            }
            if ((4793491 & i14) == 4793490 || !c6994qI.j()) {
                i.a aVar = i.a.f14365a;
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                i iVarN = C2062f1.n(aVar, f10);
                if (z12) {
                    f11 = 1.0f;
                } else {
                    f11 = 0.35f;
                }
                i iVarD = b.d(iVarN, f11);
                c6994qI.P(89586067);
                if ((i14 & 896) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objA = c6994qI.A();
                if (z13 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new B(label, 2);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                iVar2 = aVar;
                int i16 = i14;
                float f12 = 0;
                boolean z15 = z12;
                L.a(onClick, v.b(iVarD, false, (p308oi.l) objA), z15, h.f28635a, p446w0.C.a(j11, j10, j11, j10, c6994qI, 0), p446w0.C.b(f12, 30), null, new T0(f12, f12, f12, f12), null, H0.i.c(-241548598, true, new a(i10, j10), c6994qI), c6994qI, (i16 & 14) | 817889280 | ((i16 >> 15) & 896), 320);
                c6994qI = c6994qI;
                z14 = z15;
            } else {
                c6994qI.I();
                iVar2 = iVar;
                z14 = z11;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                final i iVar3 = iVar2;
                s0A0.f85921d = new p() { // from class: la.s0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i11 | 1);
                        boolean z16 = z14;
                        C5376t0.a(onClick, i10, label, j10, j11, f10, iVar3, z16, (InterfaceC6988n) obj, iM, i12);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i14 = 14155776 | i13;
        z11 = z10;
        if ((4793491 & i14) == 4793490) {
            i.a aVar2 = i.a.f14365a;
            if (i15 != 0) {
                z12 = true;
            } else {
                z12 = z11;
            }
            i iVarN2 = C2062f1.n(aVar2, f10);
            if (z12) {
                f11 = 1.0f;
            } else {
                f11 = 0.35f;
            }
            i iVarD2 = b.d(iVarN2, f11);
            c6994qI.P(89586067);
            if ((i14 & 896) == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            objA = c6994qI.A();
            if (z13) {
                objA = new B(label, 2);
                c6994qI.t(objA);
            } else {
                objA = new B(label, 2);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            iVar2 = aVar2;
            int i17 = i14;
            float f13 = 0;
            boolean z16 = z12;
            L.a(onClick, v.b(iVarD2, false, (p308oi.l) objA), z16, h.f28635a, p446w0.C.a(j11, j10, j11, j10, c6994qI, 0), p446w0.C.b(f13, 30), null, new T0(f13, f13, f13, f13), null, H0.i.c(-241548598, true, new a(i10, j10), c6994qI), c6994qI, (i17 & 14) | 817889280 | ((i17 >> 15) & 896), 320);
            c6994qI = c6994qI;
            z14 = z16;
        } else {
            i.a aVar3 = i.a.f14365a;
            if (i15 != 0) {
                z12 = true;
            } else {
                z12 = z11;
            }
            i iVarN3 = C2062f1.n(aVar3, f10);
            if (z12) {
                f11 = 1.0f;
            } else {
                f11 = 0.35f;
            }
            i iVarD3 = b.d(iVarN3, f11);
            c6994qI.P(89586067);
            if ((i14 & 896) == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            objA = c6994qI.A();
            if (z13) {
                objA = new B(label, 2);
                c6994qI.t(objA);
            } else {
                objA = new B(label, 2);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            iVar2 = aVar3;
            int i18 = i14;
            float f14 = 0;
            boolean z17 = z12;
            L.a(onClick, v.b(iVarD3, false, (p308oi.l) objA), z17, h.f28635a, p446w0.C.a(j11, j10, j11, j10, c6994qI, 0), p446w0.C.b(f14, 30), null, new T0(f14, f14, f14, f14), null, H0.i.c(-241548598, true, new a(i10, j10), c6994qI), c6994qI, (i18 & 14) | 817889280 | ((i18 >> 15) & 896), 320);
            c6994qI = c6994qI;
            z14 = z17;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final i iVar4 = iVar2;
            s0A0.f85921d = new p() { // from class: la.s0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    boolean z18 = z14;
                    C5376t0.a(onClick, i10, label, j10, j11, f10, iVar4, z18, (InterfaceC6988n) obj, iM, i12);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(int i10, i.a aVar, String title, InterfaceC6988n interfaceC6988n) {
        C6994q c6994q;
        i.a aVar2;
        l.g(title, "title");
        C6994q c6994qI = interfaceC6988n.i(1124777993);
        int i11 = (c6994qI.O(title) ? 4 : 2) | i10 | 48;
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
            aVar2 = aVar;
        } else {
            i.a aVar3 = i.a.f14365a;
            X xD = ((g) c6994qI.y(n.f17010e)).f35699b.d(c6994qI);
            c6994q = c6994qI;
            aVar2 = aVar3;
            S5.b(title, aVar2, C1872a.f(c6994q), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 2, false, 2, 1, null, xD, c6994q, i11 & 126, 221568, 76792);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new com.apple.android.music.commerce.activities.h(title, aVar2, i10);
        }
    }

    public static final void c(i.a aVar, String text, C5525w c5525w, p308oi.a aVar2, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        i.a aVar3;
        l.g(text, "text");
        C6994q c6994qI = interfaceC6988n.i(1858623110);
        int i11 = i10 | 6;
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(text) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(c5525w) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(aVar2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
            aVar3 = aVar;
        } else {
            i.a aVar4 = i.a.f14365a;
            long jF = C1872a.f(c6994qI);
            C5370r0 c5370r0 = new C5370r0(C2558y.f23307e);
            p003a0.g gVarA = h.a(F1.f63544c);
            String strS = O1.q.s(c6994qI, R.string.show_concerts);
            i iVarF = f.f(aVar4, gVarA);
            c6994qI.P(2145161160);
            boolean z10 = (i11 & 112) == 32;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new C1126e(text, 6);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            i iVarD1 = v.b(iVarF, true, (p308oi.l) objA).d1(aVar2 != null ? U.c(aVar4, false, strS, new C6557l(0), aVar2, 9) : aVar4);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarD1, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar5 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar5);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            C2086q c2086q = C2086q.f18836a;
            c6994qI.P(-373234573);
            if (I.e(c6994qI)) {
                M.c(C5511h.b(c2086q.b(), c5525w, new x(20, 24, C2558y.f23310h, p042bi.x.f36258a), null, 4), c6994qI);
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            Ub.r.a(null, c5370r0, null, H0.i.c(-41464357, true, new C5379u0(jF, text), c6994qI), c6994q, 1600896, 33);
            c6994q.Y(true);
            aVar3 = aVar4;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C0960c(aVar3, text, c5525w, aVar2, i10, 1);
        }
    }
}
