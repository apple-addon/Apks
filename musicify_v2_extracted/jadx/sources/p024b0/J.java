package p024b0;

import Ba.N;
import Ba.P;
import E1.C1058q;
import E1.L;
import E1.Z;
import Ei.k0;
import H0.h;
import I.B0;
import J3.C1344j;
import K.p1;
import Nj.G;
import Nj.H;
import Nj.K;
import O.D0;
import O.R0;
import O0.i;
import O1.f;
import O1.n;
import Q.k;
import Qj.q0;
import S.C2062f1;
import S.C2076l;
import Ua.C2457h;
import V0.C2558y;
import V0.i0;
import Vb.A0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p132g0.z;
import p173i1.E;
import p173i1.InterfaceC5062t;
import p173i1.M;
import p173i1.v;
import p213k0.c;
import p213k0.d;
import p233l0.H0;
import p233l0.InterfaceC5296o;
import p233l0.L0;
import p233l0.T0;
import p233l0.j1;
import p233l0.l1;
import p233l0.m1;
import p251m0.A;
import p251m0.C5425e;
import p251m0.q;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p311p0.C5627j;
import p311p0.C5642z;
import p311p0.InterfaceC5635s;
import p311p0.r;
import p312p1.C5675o0;
import p312p1.G0;
import p312p1.InterfaceC5669l0;
import p312p1.e1;
import p312p1.r1;
import p446w0.A5;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S;
import p506z0.S0;
import p506z0.V;
import p507z1.C7015c;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f34258a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p213k0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f34259a = new a();

        @Override // p213k0.c
        public final void a(h hVar, InterfaceC6988n interfaceC6988n, int i10) {
            C6994q c6994qI = interfaceC6988n.i(-2101003086);
            int i11 = (c6994qI.O(this) ? 32 : 16) | i10;
            if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
                hVar.invoke(c6994qI, 6);
            } else {
                c6994qI.I();
            }
            S0 s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new C2457h(i10, 1, this, hVar);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ q f34260a;

        public b(q qVar) {
            this.f34260a = qVar;
        }

        @Override // p311p0.r
        public final long a() {
            return this.f34260a.j(true).f64696b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ q f34261a;

        public c(q qVar) {
            this.f34261a = qVar;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(E e10, Continuation<? super Unit> continuation) {
            q qVar = this.f34261a;
            qVar.getClass();
            Object objE = H.e(new p251m0.r(e10, null, qVar), continuation);
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            if (objE != aVar) {
                objE = Unit.f62964a;
            }
            return objE == aVar ? objE : Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ q f34262a;

        public d(q qVar) {
            this.f34262a = qVar;
        }

        @Override // p311p0.r
        public final long a() {
            return this.f34262a.p(true, true).f64696b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ q f34263a;

        public e(q qVar) {
            this.f34263a = qVar;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(E e10, Continuation<? super Unit> continuation) {
            q qVar = this.f34263a;
            qVar.getClass();
            Object objE = H.e(new A(e10, null, qVar, true), continuation);
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            if (objE != aVar) {
                objE = Unit.f62964a;
            }
            return objE == aVar ? objE : Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ q f34264a;

        public f(q qVar) {
            this.f34264a = qVar;
        }

        @Override // p311p0.r
        public final long a() {
            return this.f34264a.p(false, true).f64696b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ q f34265a;

        public g(q qVar) {
            this.f34265a = qVar;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(E e10, Continuation<? super Unit> continuation) {
            q qVar = this.f34265a;
            qVar.getClass();
            Object objE = H.e(new A(e10, null, qVar, false), continuation);
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            if (objE != aVar) {
                objE = Unit.f62964a;
            }
            return objE == aVar ? objE : Unit.f62964a;
        }
    }

    static {
        float f10 = 40;
        f34258a = k0.b(f10, f10);
    }

    public static final void a(final L l, final l lVar, final i iVar, final boolean z10, final X x10, final T0 t9, final S0 s10, final boolean z11, final int i10, final int i11, final Z z12, l lVar2, final k kVar, final i0 i0Var, final h hVar, InterfaceC6988n interfaceC6988n, final int i12) {
        final l lVar3;
        l lVar4;
        C6994q c6994qI = interfaceC6988n.i(-971111025);
        int i13 = i12 | (c6994qI.O(l) ? 4 : 2) | (c6994qI.C(lVar) ? 32 : 16) | (c6994qI.O(iVar) ? 256 : 128) | (c6994qI.c(z10) ? 2048 : 1024);
        boolean zC = c6994qI.c(false);
        int i14 = C.ROLE_FLAG_EASY_TO_READ;
        int i15 = i10;
        int i16 = i13 | (zC ? 16384 : 8192) | (c6994qI.O(x10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.O(t9) ? 1048576 : 524288) | (c6994qI.O(s10) ? 8388608 : 4194304) | (c6994qI.c(z11) ? 67108864 : 33554432) | (c6994qI.e(i15) ? 536870912 : 268435456);
        int i17 = 196608 | (c6994qI.e(i11) ? 4 : 2) | (c6994qI.O(z12) ? 32 : 16) | BR.showDescription | (c6994qI.O(kVar) ? 2048 : 1024);
        if (c6994qI.O(i0Var)) {
            i14 = 16384;
        }
        int i18 = i17 | i14;
        if (c6994qI.s(i16 & 1, ((i16 & 306783379) == 306783378 && (74899 & i18) == 74898) ? false : true)) {
            c6994qI.z0();
            int i19 = i12 & 1;
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (i19 == 0 || c6994qI.g0()) {
                Object objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = new A(0);
                    c6994qI.t(objA);
                }
                lVar4 = (l) objA;
            } else {
                c6994qI.I();
                lVar4 = lVar2;
            }
            c6994qI.Z();
            C1058q c1058qC = t9.c(z11);
            boolean z13 = !z11;
            int i20 = z11 ? 1 : i11;
            if (z11) {
                i15 = 1;
            }
            boolean z14 = ((i16 & 14) == 4) | ((i16 & 112) == 32);
            Object objA2 = c6994qI.A();
            if (z14 || objA2 == c0912a) {
                objA2 = new P.e(l, 4, lVar);
                c6994qI.t(objA2);
            }
            int i21 = i18 << 9;
            B0.a(l, (l) objA2, iVar, x10, z12, lVar4, kVar, i0Var, z13, i15, i20, c1058qC, s10, z10, hVar, c6994qI, (i16 & 910) | ((i16 >> 6) & 7168) | (i21 & 57344) | 196608 | (i21 & 3670016) | (i21 & 29360128), ((i16 >> 15) & 896) | (i16 & 7168) | (i16 & 57344) | 196608);
            lVar3 = lVar4;
        } else {
            c6994qI.I();
            lVar3 = lVar2;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(lVar, iVar, z10, x10, t9, s10, z11, i10, i11, z12, lVar3, kVar, i0Var, hVar, i12) { // from class: b0.B

                /* JADX INFO: renamed from: H, reason: collision with root package name */
                public final /* synthetic */ i0 f34143H;

                /* JADX INFO: renamed from: L, reason: collision with root package name */
                public final /* synthetic */ h f34144L;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ l f34146b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ i f34147c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f34148d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ X f34149e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ T0 f34150f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ S0 f34151g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ boolean f34152h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ int f34153j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ int f34154k;
                public final /* synthetic */ Z l;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                public final /* synthetic */ l f34155x;

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                public final /* synthetic */ k f34156y;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    T0 t10 = this.f34150f;
                    Z z15 = this.l;
                    i0 i0Var2 = this.f34143H;
                    h hVar2 = this.f34144L;
                    J.a(this.f34145a, this.f34146b, this.f34147c, this.f34148d, this.f34149e, t10, this.f34151g, this.f34152h, this.f34153j, this.f34154k, z15, this.f34155x, this.f34156y, i0Var2, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0136  */
    /* JADX WARN: Code duplicated, block: B:103:0x013d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0145  */
    /* JADX WARN: Code duplicated, block: B:109:0x014e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0155  */
    /* JADX WARN: Code duplicated, block: B:113:0x015d  */
    /* JADX WARN: Code duplicated, block: B:117:0x016c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0172  */
    /* JADX WARN: Code duplicated, block: B:121:0x0176  */
    /* JADX WARN: Code duplicated, block: B:123:0x017e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0181  */
    /* JADX WARN: Code duplicated, block: B:127:0x0188  */
    /* JADX WARN: Code duplicated, block: B:130:0x018f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0195  */
    /* JADX WARN: Code duplicated, block: B:133:0x019d  */
    /* JADX WARN: Code duplicated, block: B:134:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:143:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:154:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:163:0x021b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x021d  */
    /* JADX WARN: Code duplicated, block: B:166:0x0221  */
    /* JADX WARN: Code duplicated, block: B:167:0x0224  */
    /* JADX WARN: Code duplicated, block: B:169:0x0228  */
    /* JADX WARN: Code duplicated, block: B:170:0x022b  */
    /* JADX WARN: Code duplicated, block: B:172:0x022f  */
    /* JADX WARN: Code duplicated, block: B:174:0x0233  */
    /* JADX WARN: Code duplicated, block: B:177:0x0238 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x023a  */
    /* JADX WARN: Code duplicated, block: B:179:0x023d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0243  */
    /* JADX WARN: Code duplicated, block: B:183:0x0247  */
    /* JADX WARN: Code duplicated, block: B:184:0x024a  */
    /* JADX WARN: Code duplicated, block: B:186:0x024e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0253  */
    /* JADX WARN: Code duplicated, block: B:191:0x025c  */
    /* JADX WARN: Code duplicated, block: B:194:0x0269  */
    /* JADX WARN: Code duplicated, block: B:195:0x026b  */
    /* JADX WARN: Code duplicated, block: B:197:0x026f  */
    /* JADX WARN: Code duplicated, block: B:198:0x027b  */
    /* JADX WARN: Code duplicated, block: B:200:0x0283  */
    /* JADX WARN: Code duplicated, block: B:202:0x029f  */
    /* JADX WARN: Code duplicated, block: B:205:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:206:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:212:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:215:0x0304  */
    /* JADX WARN: Code duplicated, block: B:216:0x0307  */
    /* JADX WARN: Code duplicated, block: B:220:0x0310  */
    /* JADX WARN: Code duplicated, block: B:223:0x0321  */
    /* JADX WARN: Code duplicated, block: B:224:0x0324  */
    /* JADX WARN: Code duplicated, block: B:226:0x0328  */
    /* JADX WARN: Code duplicated, block: B:227:0x032b  */
    /* JADX WARN: Code duplicated, block: B:230:0x0339  */
    /* JADX WARN: Code duplicated, block: B:231:0x033c  */
    /* JADX WARN: Code duplicated, block: B:235:0x0348  */
    /* JADX WARN: Code duplicated, block: B:238:0x039a  */
    /* JADX WARN: Code duplicated, block: B:241:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:243:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:40:0x0087  */
    /* JADX WARN: Code duplicated, block: B:42:0x008b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0091  */
    /* JADX WARN: Code duplicated, block: B:45:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:82:0x0104  */
    /* JADX WARN: Code duplicated, block: B:84:0x010a  */
    /* JADX WARN: Code duplicated, block: B:85:0x010d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0117  */
    /* JADX WARN: Code duplicated, block: B:98:0x012f  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(final String str, final l lVar, final i iVar, boolean z10, X x10, T0 t9, S0 s10, boolean z11, int i10, int i11, Z z12, l lVar2, k kVar, i0 i0Var, h hVar, InterfaceC6988n interfaceC6988n, final int i12, final int i13, final int i14) {
        int i15;
        i iVar2;
        boolean z13;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        S0 s11;
        int i23;
        int i24;
        boolean z14;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        boolean z15;
        C6994q c6994q;
        final X x11;
        final Z z16;
        final l lVar3;
        final k kVar2;
        final i0 i0Var2;
        final boolean z17;
        final S0 s12;
        final boolean z18;
        final int i39;
        final int i40;
        final h hVar2;
        final T0 t10;
        S0 s0A0;
        int i41;
        InterfaceC6988n.a.C0912a c0912a;
        X x12;
        T0 t11;
        int i42;
        int i43;
        Z z19;
        Object objA;
        l lVar4;
        k kVar3;
        i0 i0Var3;
        h hVar3;
        S0 s13;
        boolean z20;
        Z z21;
        X x13;
        T0 t12;
        k kVar4;
        Object objA2;
        final InterfaceC7000t0 interfaceC7000t0;
        L l;
        boolean zO;
        Object objA3;
        boolean z22;
        boolean z23;
        Object objA4;
        final InterfaceC7000t0 interfaceC7000t1;
        int i44;
        int i45;
        boolean z24;
        boolean z25;
        Object objA5;
        C6994q c6994qI = interfaceC6988n.i(2026950908);
        if ((i12 & 6) == 0) {
            i15 = i12 | (c6994qI.O(str) ? 4 : 2);
        } else {
            i15 = i12;
        }
        if ((i12 & 48) == 0) {
            i15 |= c6994qI.C(lVar) ? 32 : 16;
        }
        if ((i12 & BR.showDescription) == 0) {
            iVar2 = iVar;
            i15 |= c6994qI.O(iVar2) ? 256 : 128;
        } else {
            iVar2 = iVar;
        }
        int i46 = i15;
        int i47 = i14 & 8;
        if (i47 == 0) {
            if ((i12 & 3072) == 0) {
                z13 = z10;
                i46 |= c6994qI.c(z13) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i14 & 16) != 0) {
                i46 |= 24576;
            } else if ((i12 & 24576) == 0) {
                if (c6994qI.c(false)) {
                    i16 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i16 = C.ROLE_FLAG_EASY_TO_READ;
                }
                i46 |= i16;
            }
            i17 = i14 & 32;
            i18 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
            if (i17 != 0) {
                i46 |= 196608;
            } else if ((i12 & 196608) == 0) {
                if (c6994qI.O(x10)) {
                    i19 = 131072;
                } else {
                    i19 = 65536;
                }
                i46 |= i19;
            }
            i20 = i14 & 64;
            if (i20 != 0) {
                i46 |= 1572864;
            } else if ((i12 & 1572864) == 0) {
                if (c6994qI.O(t9)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i46 |= i21;
            }
            i22 = 128 & i14;
            if (i22 != 0) {
                i46 |= 12582912;
                s11 = s10;
            } else {
                s11 = s10;
                if ((i12 & 12582912) == 0) {
                    if (c6994qI.O(s11)) {
                        i23 = 8388608;
                    } else {
                        i23 = 4194304;
                    }
                    i46 |= i23;
                }
            }
            i24 = 256 & i14;
            if (i24 != 0) {
                i46 |= 100663296;
                z14 = z11;
            } else {
                z14 = z11;
                if ((i12 & 100663296) == 0) {
                    if (c6994qI.c(z14)) {
                        i25 = 67108864;
                    } else {
                        i25 = 33554432;
                    }
                    i46 |= i25;
                }
            }
            if ((i12 & C.ENCODING_PCM_32BIT) != 0) {
                i46 |= ((i14 & 512) == 0 || !c6994qI.e(i10)) ? 268435456 : 536870912;
            }
            i26 = i14 & 1024;
            if (i26 != 0) {
                i27 = i13 | 6;
            } else {
                i27 = i13 | (c6994qI.e(i11) ? 4 : 2);
            }
            i28 = i14 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            if (i28 != 0) {
                i29 = i27 | 48;
            } else {
                i29 = i27 | (c6994qI.O(z12) ? 32 : 16);
            }
            i30 = i29;
            i31 = i30 | BR.showDescription;
            i32 = i14 & C.ROLE_FLAG_EASY_TO_READ;
            if (i32 != 0) {
                i33 = i30 | 3456;
            } else {
                if ((i13 & 3072) != 0) {
                    if (c6994qI.O(kVar)) {
                        i34 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i34 = 1024;
                    }
                    i31 |= i34;
                }
                i33 = i31;
            }
            i35 = i14 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            if (i35 != 0) {
                i37 = i33 | 24576;
            } else {
                if (c6994qI.O(i0Var)) {
                    i36 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i36 = C.ROLE_FLAG_EASY_TO_READ;
                }
                i37 = i33 | i36;
            }
            i38 = i14 & 32768;
            if (i38 != 0) {
                i37 |= 196608;
            } else if ((i13 & 196608) == 0) {
                if (c6994qI.C(hVar)) {
                    i18 = 131072;
                }
                i37 |= i18;
            }
            if ((i46 & 306783379) == 306783378 || (74899 & i37) != 74898) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (c6994qI.s(i46 & 1, z15)) {
                c6994qI.z0();
                i41 = i12 & 1;
                c0912a = InterfaceC6988n.a.f86081a;
                if (i41 != 0 || c6994qI.g0()) {
                    if (i47 != 0) {
                        z13 = true;
                    }
                    if (i17 != 0) {
                        x12 = X.f86330d;
                    } else {
                        x12 = x10;
                    }
                    if (i20 != 0) {
                        t11 = T0.f34369g;
                    } else {
                        t11 = t9;
                    }
                    if (i22 != 0) {
                        s11 = S0.f34355f;
                    }
                    if (i24 != 0) {
                        z14 = false;
                    }
                    if ((i14 & 512) != 0) {
                        if (z14) {
                            i42 = 1;
                        } else {
                            i42 = Log.LOG_LEVEL_OFF;
                        }
                        i46 &= -1879048193;
                    } else {
                        i42 = i10;
                    }
                    if (i26 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i11;
                    }
                    if (i28 != 0) {
                        z19 = Z.a.f3106a;
                    } else {
                        z19 = z12;
                    }
                    X x14 = x12;
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = new Q7.b(4);
                        c6994qI.t(objA);
                    }
                    lVar4 = (l) objA;
                    if (i32 != 0) {
                        kVar3 = null;
                    } else {
                        kVar3 = kVar;
                    }
                    if (i35 != 0) {
                        i0Var3 = new i0(C2558y.f23304b);
                    } else {
                        i0Var3 = i0Var;
                    }
                    if (i38 != 0) {
                        hVar3 = C2993c0.f34480a;
                    } else {
                        hVar3 = hVar;
                    }
                    s13 = s11;
                    z20 = z13;
                    z21 = z19;
                    x13 = x14;
                    t12 = t11;
                    kVar4 = kVar3;
                } else {
                    c6994qI.I();
                    if ((i14 & 512) != 0) {
                        i46 &= -1879048193;
                    }
                    t12 = t9;
                    i42 = i10;
                    i43 = i11;
                    z21 = z12;
                    lVar4 = lVar2;
                    i0Var3 = i0Var;
                    hVar3 = hVar;
                    s13 = s11;
                    z20 = z13;
                    x13 = x10;
                    kVar4 = kVar;
                }
                c6994qI.Z();
                objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    objA2 = C4.f.h(new L(6, 0L, str));
                    c6994qI.t(objA2);
                }
                interfaceC7000t0 = (InterfaceC7000t0) objA2;
                L l10 = (L) interfaceC7000t0.getValue();
                l = new L(new C7015c(str), l10.f3072b, l10.f3073c);
                zO = c6994qI.O(l);
                objA3 = c6994qI.A();
                if (!zO || objA3 == c0912a) {
                    z22 = false;
                    objA3 = new D(l, 0, interfaceC7000t0);
                    c6994qI.t(objA3);
                } else {
                    z22 = false;
                }
                S s14 = V.f85954a;
                c6994qI.D((p308oi.a) objA3);
                if ((i46 & 14) == 4) {
                    z23 = true;
                } else {
                    z23 = z22;
                }
                objA4 = c6994qI.A();
                if (z23 || objA4 == c0912a) {
                    objA4 = C4.f.h(str);
                    c6994qI.t(objA4);
                }
                interfaceC7000t1 = (InterfaceC7000t0) objA4;
                C1058q c1058qC = t12.c(z14);
                boolean z26 = !z14;
                if (z14) {
                    i44 = 1;
                } else {
                    i44 = i43;
                }
                if (z14) {
                    i45 = 1;
                } else {
                    i45 = i42;
                }
                boolean zO2 = c6994qI.O(interfaceC7000t1);
                t9 = t12;
                if ((i46 & 112) == 32) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                z25 = zO2 | z24;
                objA5 = c6994qI.A();
                if (z25 || objA5 == c0912a) {
                    objA5 = new l() { // from class: b0.E
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            L l11 = (L) obj;
                            interfaceC7000t0.setValue(l11);
                            InterfaceC7000t0 interfaceC7000t2 = interfaceC7000t1;
                            boolean zC = kotlin.jvm.internal.l.c((String) interfaceC7000t2.getValue(), l11.f3071a.f86347b);
                            C7015c c7015c = l11.f3071a;
                            interfaceC7000t2.setValue(c7015c.f86347b);
                            if (!zC) {
                                lVar.invoke(c7015c.f86347b);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA5);
                }
                int i48 = i37 << 9;
                c6994q = c6994qI;
                B0.a(l, (l) objA5, iVar2, x13, z21, lVar4, kVar4, i0Var3, z26, i45, i44, c1058qC, s13, z20, hVar3, c6994q, (i46 & 896) | ((i46 >> 6) & 7168) | (i48 & 57344) | 196608 | (3670016 & i48) | (i48 & 29360128), ((i46 >> 15) & 896) | (i46 & 7168) | (i46 & 57344) | (458752 & i37));
                z17 = z14;
                i39 = i42;
                i40 = i43;
                x11 = x13;
                z16 = z21;
                lVar3 = lVar4;
                kVar2 = kVar4;
                i0Var2 = i0Var3;
                s12 = s13;
                z18 = z20;
                hVar2 = hVar3;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                x11 = x10;
                z16 = z12;
                lVar3 = lVar2;
                kVar2 = kVar;
                i0Var2 = i0Var;
                z17 = z14;
                s12 = s11;
                z18 = z13;
                i39 = i10;
                i40 = i11;
                hVar2 = hVar;
            }
            t10 = t9;
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: b0.F
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i12 | 1);
                        int iM2 = o.m(i13);
                        h hVar4 = hVar2;
                        int i49 = i14;
                        J.b(str, lVar, iVar, z18, x11, t10, s12, z17, i39, i40, z16, lVar3, kVar2, i0Var2, hVar4, (InterfaceC6988n) obj, iM, iM2, i49);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i46 |= 3072;
        z13 = z10;
        if ((i14 & 16) != 0) {
            i46 |= 24576;
        } else if ((i12 & 24576) == 0) {
            if (c6994qI.c(false)) {
                i16 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i16 = C.ROLE_FLAG_EASY_TO_READ;
            }
            i46 |= i16;
        }
        i17 = i14 & 32;
        i18 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
        if (i17 != 0) {
            i46 |= 196608;
        } else if ((i12 & 196608) == 0) {
            if (c6994qI.O(x10)) {
                i19 = 131072;
            } else {
                i19 = 65536;
            }
            i46 |= i19;
        }
        i20 = i14 & 64;
        if (i20 != 0) {
            i46 |= 1572864;
        } else if ((i12 & 1572864) == 0) {
            if (c6994qI.O(t9)) {
                i21 = 1048576;
            } else {
                i21 = 524288;
            }
            i46 |= i21;
        }
        i22 = 128 & i14;
        if (i22 != 0) {
            i46 |= 12582912;
            s11 = s10;
        } else {
            s11 = s10;
            if ((i12 & 12582912) == 0) {
                if (c6994qI.O(s11)) {
                    i23 = 8388608;
                } else {
                    i23 = 4194304;
                }
                i46 |= i23;
            }
        }
        i24 = 256 & i14;
        if (i24 != 0) {
            i46 |= 100663296;
            z14 = z11;
        } else {
            z14 = z11;
            if ((i12 & 100663296) == 0) {
                if (c6994qI.c(z14)) {
                    i25 = 67108864;
                } else {
                    i25 = 33554432;
                }
                i46 |= i25;
            }
        }
        if ((i12 & C.ENCODING_PCM_32BIT) != 0) {
            i46 |= ((i14 & 512) == 0 || !c6994qI.e(i10)) ? 268435456 : 536870912;
        }
        i26 = i14 & 1024;
        if (i26 != 0) {
            i27 = i13 | 6;
        } else {
            i27 = i13 | (c6994qI.e(i11) ? 4 : 2);
        }
        i28 = i14 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        if (i28 != 0) {
            i29 = i27 | 48;
        } else {
            i29 = i27 | (c6994qI.O(z12) ? 32 : 16);
        }
        i30 = i29;
        i31 = i30 | BR.showDescription;
        i32 = i14 & C.ROLE_FLAG_EASY_TO_READ;
        if (i32 != 0) {
            i33 = i30 | 3456;
        } else {
            if ((i13 & 3072) != 0) {
                if (c6994qI.O(kVar)) {
                    i34 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i34 = 1024;
                }
                i31 |= i34;
            }
            i33 = i31;
        }
        i35 = i14 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        if (i35 != 0) {
            i37 = i33 | 24576;
        } else {
            if (c6994qI.O(i0Var)) {
                i36 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i36 = C.ROLE_FLAG_EASY_TO_READ;
            }
            i37 = i33 | i36;
        }
        i38 = i14 & 32768;
        if (i38 != 0) {
            i37 |= 196608;
        } else if ((i13 & 196608) == 0) {
            if (c6994qI.C(hVar)) {
                i18 = 131072;
            }
            i37 |= i18;
        }
        if ((i46 & 306783379) == 306783378) {
            z15 = true;
        } else {
            z15 = true;
        }
        if (c6994qI.s(i46 & 1, z15)) {
            c6994qI.z0();
            i41 = i12 & 1;
            c0912a = InterfaceC6988n.a.f86081a;
            if (i41 != 0) {
                if (i47 != 0) {
                    z13 = true;
                }
                if (i17 != 0) {
                    x12 = X.f86330d;
                } else {
                    x12 = x10;
                }
                if (i20 != 0) {
                    t11 = T0.f34369g;
                } else {
                    t11 = t9;
                }
                if (i22 != 0) {
                    s11 = S0.f34355f;
                }
                if (i24 != 0) {
                    z14 = false;
                }
                if ((i14 & 512) != 0) {
                    if (z14) {
                        i42 = 1;
                    } else {
                        i42 = Log.LOG_LEVEL_OFF;
                    }
                    i46 &= -1879048193;
                } else {
                    i42 = i10;
                }
                if (i26 != 0) {
                    i43 = 1;
                } else {
                    i43 = i11;
                }
                if (i28 != 0) {
                    z19 = Z.a.f3106a;
                } else {
                    z19 = z12;
                }
                X x15 = x12;
                objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = new Q7.b(4);
                    c6994qI.t(objA);
                }
                lVar4 = (l) objA;
                if (i32 != 0) {
                    kVar3 = null;
                } else {
                    kVar3 = kVar;
                }
                if (i35 != 0) {
                    i0Var3 = new i0(C2558y.f23304b);
                } else {
                    i0Var3 = i0Var;
                }
                if (i38 != 0) {
                    hVar3 = C2993c0.f34480a;
                } else {
                    hVar3 = hVar;
                }
                s13 = s11;
                z20 = z13;
                z21 = z19;
                x13 = x15;
                t12 = t11;
                kVar4 = kVar3;
            } else {
                if (i47 != 0) {
                    z13 = true;
                }
                if (i17 != 0) {
                    x12 = X.f86330d;
                } else {
                    x12 = x10;
                }
                if (i20 != 0) {
                    t11 = T0.f34369g;
                } else {
                    t11 = t9;
                }
                if (i22 != 0) {
                    s11 = S0.f34355f;
                }
                if (i24 != 0) {
                    z14 = false;
                }
                if ((i14 & 512) != 0) {
                    if (z14) {
                        i42 = 1;
                    } else {
                        i42 = Log.LOG_LEVEL_OFF;
                    }
                    i46 &= -1879048193;
                } else {
                    i42 = i10;
                }
                if (i26 != 0) {
                    i43 = 1;
                } else {
                    i43 = i11;
                }
                if (i28 != 0) {
                    z19 = Z.a.f3106a;
                } else {
                    z19 = z12;
                }
                X x16 = x12;
                objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = new Q7.b(4);
                    c6994qI.t(objA);
                }
                lVar4 = (l) objA;
                if (i32 != 0) {
                    kVar3 = null;
                } else {
                    kVar3 = kVar;
                }
                if (i35 != 0) {
                    i0Var3 = new i0(C2558y.f23304b);
                } else {
                    i0Var3 = i0Var;
                }
                if (i38 != 0) {
                    hVar3 = C2993c0.f34480a;
                } else {
                    hVar3 = hVar;
                }
                s13 = s11;
                z20 = z13;
                z21 = z19;
                x13 = x16;
                t12 = t11;
                kVar4 = kVar3;
            }
            c6994qI.Z();
            objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = C4.f.h(new L(6, 0L, str));
                c6994qI.t(objA2);
            }
            interfaceC7000t0 = (InterfaceC7000t0) objA2;
            L l11 = (L) interfaceC7000t0.getValue();
            l = new L(new C7015c(str), l11.f3072b, l11.f3073c);
            zO = c6994qI.O(l);
            objA3 = c6994qI.A();
            if (zO) {
                z22 = false;
                objA3 = new D(l, 0, interfaceC7000t0);
                c6994qI.t(objA3);
            } else {
                z22 = false;
                objA3 = new D(l, 0, interfaceC7000t0);
                c6994qI.t(objA3);
            }
            S s15 = V.f85954a;
            c6994qI.D((p308oi.a) objA3);
            if ((i46 & 14) == 4) {
                z23 = true;
            } else {
                z23 = z22;
            }
            objA4 = c6994qI.A();
            if (z23) {
                objA4 = C4.f.h(str);
                c6994qI.t(objA4);
            } else {
                objA4 = C4.f.h(str);
                c6994qI.t(objA4);
            }
            interfaceC7000t1 = (InterfaceC7000t0) objA4;
            C1058q c1058qC2 = t12.c(z14);
            boolean z27 = !z14;
            if (z14) {
                i44 = 1;
            } else {
                i44 = i43;
            }
            if (z14) {
                i45 = 1;
            } else {
                i45 = i42;
            }
            boolean zO3 = c6994qI.O(interfaceC7000t1);
            t9 = t12;
            if ((i46 & 112) == 32) {
                z24 = true;
            } else {
                z24 = false;
            }
            z25 = zO3 | z24;
            objA5 = c6994qI.A();
            if (z25) {
                objA5 = new l() { // from class: b0.E
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        L l12 = (L) obj;
                        interfaceC7000t0.setValue(l12);
                        InterfaceC7000t0 interfaceC7000t2 = interfaceC7000t1;
                        boolean zC = kotlin.jvm.internal.l.c((String) interfaceC7000t2.getValue(), l12.f3071a.f86347b);
                        C7015c c7015c = l12.f3071a;
                        interfaceC7000t2.setValue(c7015c.f86347b);
                        if (!zC) {
                            lVar.invoke(c7015c.f86347b);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA5);
            } else {
                objA5 = new l() { // from class: b0.E
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        L l12 = (L) obj;
                        interfaceC7000t0.setValue(l12);
                        InterfaceC7000t0 interfaceC7000t2 = interfaceC7000t1;
                        boolean zC = kotlin.jvm.internal.l.c((String) interfaceC7000t2.getValue(), l12.f3071a.f86347b);
                        C7015c c7015c = l12.f3071a;
                        interfaceC7000t2.setValue(c7015c.f86347b);
                        if (!zC) {
                            lVar.invoke(c7015c.f86347b);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA5);
            }
            int i49 = i37 << 9;
            c6994q = c6994qI;
            B0.a(l, (l) objA5, iVar2, x13, z21, lVar4, kVar4, i0Var3, z27, i45, i44, c1058qC2, s13, z20, hVar3, c6994q, (i46 & 896) | ((i46 >> 6) & 7168) | (i49 & 57344) | 196608 | (3670016 & i49) | (i49 & 29360128), ((i46 >> 15) & 896) | (i46 & 7168) | (i46 & 57344) | (458752 & i37));
            z17 = z14;
            i39 = i42;
            i40 = i43;
            x11 = x13;
            z16 = z21;
            lVar3 = lVar4;
            kVar2 = kVar4;
            i0Var2 = i0Var3;
            s12 = s13;
            z18 = z20;
            hVar2 = hVar3;
        } else {
            c6994q = c6994qI;
            c6994q.I();
            x11 = x10;
            z16 = z12;
            lVar3 = lVar2;
            kVar2 = kVar;
            i0Var2 = i0Var;
            z17 = z14;
            s12 = s11;
            z18 = z13;
            i39 = i10;
            i40 = i11;
            hVar2 = hVar;
        }
        t10 = t9;
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: b0.F
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i12 | 1);
                    int iM2 = o.m(i13);
                    h hVar4 = hVar2;
                    int i410 = i14;
                    J.b(str, lVar, iVar, z18, x11, t10, s12, z17, i39, i40, z16, lVar3, kVar2, i0Var2, hVar4, (InterfaceC6988n) obj, iM, iM2, i410);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:148:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:152:0x01df  */
    /* JADX WARN: Code duplicated, block: B:154:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:156:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:159:0x020b  */
    /* JADX WARN: Code duplicated, block: B:165:0x0227  */
    /* JADX WARN: Code duplicated, block: B:168:0x0243  */
    /* JADX WARN: Code duplicated, block: B:169:0x025b  */
    /* JADX WARN: Code duplicated, block: B:172:0x026c  */
    /* JADX WARN: Code duplicated, block: B:173:0x027b  */
    /* JADX WARN: Code duplicated, block: B:176:0x0287  */
    /* JADX WARN: Code duplicated, block: B:177:0x0289  */
    /* JADX WARN: Code duplicated, block: B:180:0x0290  */
    /* JADX WARN: Code duplicated, block: B:181:0x0292  */
    /* JADX WARN: Code duplicated, block: B:184:0x029a  */
    /* JADX WARN: Code duplicated, block: B:185:0x029c  */
    /* JADX WARN: Code duplicated, block: B:189:0x02a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:190:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:193:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:194:0x02af  */
    /* JADX WARN: Code duplicated, block: B:199:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:202:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:205:0x02df  */
    /* JADX WARN: Code duplicated, block: B:208:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:211:0x030d  */
    /* JADX WARN: Code duplicated, block: B:215:0x032f  */
    /* JADX WARN: Code duplicated, block: B:221:0x039b  */
    /* JADX WARN: Code duplicated, block: B:224:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:225:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:228:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:229:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:232:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:233:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:236:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:237:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:241:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:247:0x042a  */
    /* JADX WARN: Code duplicated, block: B:250:0x043a  */
    /* JADX WARN: Code duplicated, block: B:252:0x0441  */
    /* JADX WARN: Code duplicated, block: B:253:0x0443  */
    /* JADX WARN: Code duplicated, block: B:255:0x0446  */
    /* JADX WARN: Code duplicated, block: B:257:0x044a  */
    /* JADX WARN: Code duplicated, block: B:258:0x044c  */
    /* JADX WARN: Code duplicated, block: B:260:0x044f  */
    /* JADX WARN: Code duplicated, block: B:261:0x0451  */
    /* JADX WARN: Code duplicated, block: B:265:0x0463 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:266:0x0465  */
    /* JADX WARN: Code duplicated, block: B:269:0x0492  */
    /* JADX WARN: Code duplicated, block: B:272:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:275:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:280:0x04b7 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:283:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:284:0x04fc  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(final p213k0.e eVar, i iVar, final boolean z10, final C2991b1 c2991b1, final X x10, final T0 t9, final p213k0.d dVar, final k kVar, final i0 i0Var, final InterfaceC5296o interfaceC5296o, final A5 a10, final p1 p1Var, boolean z11, InterfaceC6988n interfaceC6988n, final int i10, final int i11, final int i12) {
        int i13;
        int i14;
        i iVar2;
        final boolean z12;
        C6994q c6994q;
        final boolean z13;
        final boolean z14;
        O1.c cVar;
        n nVar;
        final boolean zC;
        InterfaceC6988n.a.C0912a c0912a;
        int i15;
        k kVar2;
        D0 d10;
        D0 d11;
        boolean zBooleanValue;
        Object objA;
        InterfaceC7000t0 interfaceC7000t0;
        boolean zO;
        Object objA2;
        int i16;
        boolean z15;
        Object objA3;
        final Qj.i0 i0Var2;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        Object objA4;
        InterfaceC5296o interfaceC5296o2;
        m1 m1Var;
        boolean zO2;
        Object objA5;
        l1 l1Var;
        Object objA6;
        G g10;
        G1.c cVarA;
        InterfaceC5635s interfaceC5635sB;
        Object objA7;
        p153h0.q qVar;
        InterfaceC5669l0 interfaceC5669l0;
        boolean zO3;
        Object qVar2;
        m1 m1Var2;
        O1.c cVar2;
        final InterfaceC5669l0 interfaceC5669l1;
        int i17;
        l1 l1Var2;
        final p153h0.q qVar3;
        G g11;
        final InterfaceC5635s interfaceC5635s;
        q qVar4;
        final p069d1.a aVar;
        e1 e1Var;
        boolean zO4;
        int i18;
        Object objA8;
        final I i19;
        m1 m1Var3;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        Object obj;
        final q qVar5;
        final m1 m1Var4;
        boolean z25;
        boolean zC2;
        Object objA9;
        T0 t10;
        final boolean z26;
        boolean zC3;
        Object objA10;
        boolean z27;
        D0 d12;
        boolean z28;
        o1.E.a aVar2;
        int i20;
        boolean z29;
        boolean z30;
        Object objA11;
        C6994q c6994qI = interfaceC6988n.i(965149429);
        if ((i10 & 6) == 0) {
            i13 = (c6994qI.O(eVar) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i10 & 48) == 0) {
            i13 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i13 |= c6994qI.c(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i13 |= c6994qI.c(false) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i13 |= c6994qI.O(c2991b1) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i10 & 196608) == 0) {
            i13 |= c6994qI.O(x10) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i13 |= c6994qI.O(t9) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i13 |= c6994qI.O(null) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i13 |= c6994qI.O(dVar) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            i13 |= c6994qI.C(null) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i14 = (c6994qI.O(kVar) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= c6994qI.O(i0Var) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i14 |= c6994qI.O(interfaceC5296o) ? 256 : 128;
        }
        int i21 = C.ROLE_FLAG_EASY_TO_READ;
        if ((i12 & C.ROLE_FLAG_EASY_TO_READ) != 0) {
            i14 |= 3072;
        } else if ((i11 & 3072) == 0) {
            i14 |= c6994qI.O(null) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            if ((32768 & i11) == 0 ? c6994qI.O(a10) : c6994qI.C(a10)) {
                i21 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            i14 |= i21;
        }
        if ((i11 & 196608) == 0) {
            i14 |= c6994qI.O(p1Var) ? 131072 : 65536;
        }
        int i22 = i12 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
        if (i22 != 0) {
            i14 |= 1572864;
        } else if ((i11 & 1572864) == 0) {
            i14 |= c6994qI.c(z11) ? 1048576 : 524288;
        }
        if (c6994qI.s(i13 & 1, ((i13 & 306783379) == 306783378 && (599187 & i14) == 599186) ? false : true)) {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                if (i22 != 0) {
                    z14 = false;
                }
                c6994qI.Z();
                cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
                nVar = (n) c6994qI.y(C5675o0.f67971n);
                zC = kotlin.jvm.internal.l.c(dVar, k0.d.c.f61747b);
                c0912a = InterfaceC6988n.a.f86081a;
                if (kVar == null) {
                    c6994qI.P(-2038132442);
                    objA11 = c6994qI.A();
                    if (objA11 == c0912a) {
                        objA11 = C1344j.c(c6994qI);
                    }
                    k kVar3 = (k) objA11;
                    i15 = 0;
                    c6994qI.Y(false);
                    kVar2 = kVar3;
                } else {
                    c6994qI.P(-204294191);
                    i15 = 0;
                    c6994qI.Y(false);
                    kVar2 = kVar;
                }
                if (zC) {
                    d10 = D0.Horizontal;
                } else {
                    d10 = D0.Vertical;
                }
                d11 = d10;
                zBooleanValue = ((Boolean) G4.L.c(kVar2, c6994qI, i15).getValue()).booleanValue();
                objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = C4.f.h(Boolean.FALSE);
                    c6994qI.t(objA);
                }
                interfaceC7000t0 = (InterfaceC7000t0) objA;
                zO = c6994qI.O(kVar2);
                objA2 = c6994qI.A();
                if (zO || objA2 == c0912a) {
                    objA2 = new Q.i(kVar2, interfaceC7000t0, null);
                    c6994qI.t(objA2);
                }
                V.g(kVar2, (p) objA2, c6994qI);
                final boolean zBooleanValue2 = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
                if (zBooleanValue) {
                    c6994qI.P(-204276540);
                    boolean zB = ((r1) c6994qI.y(C5675o0.f67977t)).b();
                    i16 = 0;
                    c6994qI.Y(false);
                    z15 = zB;
                } else {
                    i16 = 0;
                    c6994qI.P(-2037604207);
                    c6994qI.Y(false);
                    z15 = false;
                }
                objA3 = c6994qI.A();
                if (objA3 == c0912a) {
                    objA3 = q0.b(1, i16, Pj.a.DROP_LATEST, 2);
                    c6994qI.t(objA3);
                }
                i0Var2 = (Qj.i0) objA3;
                if ((i13 & 14) == 4) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if ((i14 & 896) == 256) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean z31 = z16 | z17;
                if ((i14 & 7168) == 2048) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                z19 = z31 | z18;
                objA4 = c6994qI.A();
                if (z19 || objA4 == c0912a) {
                    if (interfaceC5296o == null) {
                        interfaceC5296o2 = H0.f63052a;
                        if (!zC) {
                            interfaceC5296o2 = null;
                        }
                    } else {
                        interfaceC5296o2 = interfaceC5296o;
                    }
                    objA4 = new m1(eVar, c2991b1, interfaceC5296o2);
                    c6994qI.t(objA4);
                }
                m1Var = (m1) objA4;
                zO2 = c6994qI.O(m1Var);
                objA5 = c6994qI.A();
                if (zO2 || objA5 == c0912a) {
                    objA5 = new l1();
                    c6994qI.t(objA5);
                }
                l1Var = (l1) objA5;
                if (c2991b1 != null) {
                    c2991b1.getClass();
                }
                t9.getClass();
                objA6 = c6994qI.A();
                if (objA6 == c0912a) {
                    objA6 = B0.f(c6994qI.p(), c6994qI);
                }
                g10 = (G) objA6;
                c6994qI.P(-2035832304);
                cVarA = x10.f86331a.f86291k;
                if (cVarA == null) {
                    G1.c cVar3 = G1.c.f4537c;
                    cVarA = G1.d.f4540a.a();
                }
                interfaceC5635sB = C5642z.b(p311p0.C.EditableText, cVarA, c6994qI);
                c6994qI.Y(false);
                objA7 = c6994qI.A();
                if (objA7 == c0912a) {
                    objA7 = new p153h0.q();
                    c6994qI.t(objA7);
                }
                qVar = (p153h0.q) objA7;
                interfaceC5669l0 = (InterfaceC5669l0) c6994qI.y(C5675o0.f67964f);
                zO3 = c6994qI.O(m1Var);
                Object objA12 = c6994qI.A();
                if (!zO3 || objA12 == c0912a) {
                    int i23 = i14;
                    m1Var2 = m1Var;
                    c6994q = c6994qI;
                    cVar2 = cVar;
                    qVar2 = new q(m1Var2, l1Var, cVar2, z10, z15, z14, qVar, g10, interfaceC5635sB, interfaceC5669l0);
                    interfaceC5669l1 = interfaceC5669l0;
                    i17 = i23;
                    l1Var2 = l1Var;
                    qVar3 = qVar;
                    g11 = g10;
                    interfaceC5635s = interfaceC5635sB;
                    c6994q.t(qVar2);
                } else {
                    qVar3 = qVar;
                    i17 = i14;
                    m1Var2 = m1Var;
                    interfaceC5669l1 = interfaceC5669l0;
                    qVar2 = objA12;
                    g11 = g10;
                    l1Var2 = l1Var;
                    c6994q = c6994qI;
                    cVar2 = cVar;
                    interfaceC5635s = interfaceC5635sB;
                }
                qVar4 = (q) qVar2;
                aVar = (p069d1.a) c6994q.y(C5675o0.l);
                e1Var = (e1) c6994q.y(C5675o0.f67974q);
                zO4 = c6994q.O(g11) | c6994q.O(e1Var);
                i18 = i17;
                objA8 = c6994q.A();
                if (zO4 || objA8 == c0912a) {
                    objA8 = new I(e1Var, g11);
                    c6994q.t(objA8);
                }
                i19 = (I) objA8;
                boolean zO5 = c6994q.O(m1Var2);
                m1Var3 = m1Var2;
                if ((57344 & i13) == 16384) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                boolean zC4 = z20 | zO5 | c6994q.C(qVar4) | c6994q.C(aVar) | c6994q.C(interfaceC5669l1) | c6994q.O(i19) | c6994q.O(cVar2);
                if ((i13 & 896) == 256) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                boolean z32 = zC4 | z21;
                if ((i13 & 7168) == 2048) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                boolean z33 = z32 | z22;
                if ((i18 & 3670016) == 1048576) {
                    z23 = true;
                } else {
                    z23 = false;
                }
                z24 = z33 | z23;
                Object objA13 = c6994q.A();
                if (!z24 || objA13 == c0912a) {
                    final O1.c cVar4 = cVar2;
                    qVar5 = qVar4;
                    m1Var4 = m1Var3;
                    obj = new p308oi.a() { // from class: b0.G
                        @Override // p308oi.a
                        public final Object invoke() {
                            m1Var4.f63326b = c2991b1;
                            q qVar6 = qVar5;
                            boolean z34 = z10;
                            if (!z34) {
                                qVar6.f64745f.a();
                            }
                            qVar6.f64750k = aVar;
                            qVar6.f64748i = interfaceC5669l1;
                            qVar6.f64742c = cVar4;
                            qVar6.f64749j = z34;
                            qVar6.f64744e = z14;
                            return Unit.f62964a;
                        }
                    };
                    z25 = z10;
                    c6994q.t(obj);
                } else {
                    obj = objA13;
                    qVar5 = qVar4;
                    m1Var4 = m1Var3;
                    z25 = z10;
                }
                c6994q.D((p308oi.a) obj);
                zC2 = c6994q.C(qVar5);
                objA9 = c6994q.A();
                if (zC2 || objA9 == c0912a) {
                    objA9 = new A0(qVar5, 2);
                    c6994q.t(objA9);
                }
                V.c(qVar5, (l) objA9, c6994q);
                if (z14 == 0) {
                    t10 = t9;
                    i20 = t10.f34372c;
                    if (i20 == 7) {
                        z29 = true;
                    } else {
                        z29 = false;
                    }
                    if (z29) {
                        if (i20 == 8) {
                            z30 = true;
                        } else {
                            z30 = false;
                        }
                        z26 = z30 ? false : true;
                    }
                    zC3 = c6994q.c(z26) | c6994q.C(i0Var2);
                    objA10 = c6994q.A();
                    if (zC3 || objA10 == c0912a) {
                        objA10 = new p308oi.a() { // from class: b0.v
                            @Override // p308oi.a
                            public final Object invoke() {
                                if (z26) {
                                    i0Var2.a(Unit.f62964a);
                                }
                                return Unit.f62964a;
                            }
                        };
                        c6994q.t(objA10);
                    }
                    iVar2 = iVar;
                    i iVarA = p192j0.b.a(iVar2, z25, z26, (p308oi.a) objA10);
                    final l1 l1Var3 = l1Var2;
                    k kVar4 = kVar2;
                    T0 t11 = new T0(m1Var4, l1Var3, qVar5, c2991b1, z25, t10, zC, kVar4, z14, i0Var2);
                    final m1 m1Var5 = m1Var4;
                    boolean z34 = z14;
                    final q qVar6 = qVar5;
                    i iVarD1 = iVarA.d1(t11);
                    if (z10 || ((q.a) qVar6.f64756r.getValue()) != q.a.None) {
                        z27 = false;
                    } else {
                        z27 = true;
                    }
                    if (nVar == n.Rtl || d11 == D0.Vertical) {
                        d12 = d11;
                        z28 = true;
                    } else {
                        p1Var = p1Var;
                        d12 = d11;
                        z28 = false;
                    }
                    i iVarB = R0.b(iVarD1, p1Var, d12, z27, z28, kVar4);
                    final D0 d13 = d12;
                    InterfaceC5062t.f59526a.getClass();
                    i iVarA2 = p153h0.k.a(Qd.b.h(iVarB, v.f59529b), new z(qVar6, g11));
                    InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, true);
                    int iHashCode = Long.hashCode(c6994q.f86140T);
                    J0 j0T = c6994q.T();
                    i iVarC = O0.h.c(iVarA2, c6994q);
                    InterfaceC5563g.f66765I.getClass();
                    aVar2 = InterfaceC5563g.a.f66767b;
                    c6994q.G();
                    if (c6994q.f86139S) {
                        c6994q.H(aVar2);
                    } else {
                        c6994q.r();
                    }
                    H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994q);
                    H1.c(j0T, InterfaceC5563g.a.f66770e, c6994q);
                    H1.a(c6994q, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    H1.b(c6994q, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994q);
                    final boolean z35 = z15;
                    z12 = z10;
                    Bh.b.b(qVar6, z12, H0.i.c(-673241599, true, new p() { // from class: b0.w
                        @Override // p308oi.p
                        public final Object invoke(Object obj2, Object obj3) {
                            InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                                c cVar5 = a10;
                                if (cVar5 == null) {
                                    cVar5 = J.a.f34259a;
                                }
                                final T0 t12 = t9;
                                final d dVar2 = dVar;
                                final l1 l1Var4 = l1Var3;
                                final X x11 = x10;
                                final boolean z36 = z35;
                                final boolean z37 = zBooleanValue2;
                                final m1 m1Var6 = m1Var5;
                                final q qVar7 = qVar6;
                                final i0 i0Var3 = i0Var;
                                final boolean z38 = z10;
                                final p1 p1Var2 = p1Var;
                                final D0 d14 = d13;
                                final p153h0.q qVar8 = qVar3;
                                final InterfaceC5635s interfaceC5635s2 = interfaceC5635s;
                                final boolean z39 = zC;
                                cVar5.a(H0.i.c(1969169726, true, new p() { // from class: b0.y
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // p308oi.p
                                    public final Object invoke(Object obj4, Object obj5) {
                                        int i24;
                                        int i25;
                                        InterfaceC6988n interfaceC6988n3 = (InterfaceC6988n) obj4;
                                        int iIntValue2 = ((Integer) obj5).intValue();
                                        if (interfaceC6988n3.s(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                            d dVar3 = dVar2;
                                            if (dVar3 instanceof d.b) {
                                                d.b bVar = (d.b) dVar3;
                                                i25 = bVar.f61745b;
                                                i24 = bVar.f61746c;
                                            } else {
                                                i24 = 1;
                                                i25 = 1;
                                            }
                                            i.a aVar3 = i.a.f14365a;
                                            l1 l1Var5 = l1Var4;
                                            i iVarH = C2062f1.h(aVar3, ((f) l1Var5.f63321f.getValue()).f14397a, 0.0f, 2);
                                            G0.a aVar4 = G0.f67799a;
                                            X x12 = x11;
                                            i iVarG = Kf.f.g(O0.h.a(O0.h.a(iVarH, aVar4, new H0(i25, i24, x12)), aVar4, new L1(x12)));
                                            p153h0.q qVar9 = qVar8;
                                            InterfaceC5635s interfaceC5635s3 = interfaceC5635s2;
                                            boolean z40 = z36;
                                            boolean z41 = z37;
                                            m1 m1Var7 = m1Var6;
                                            q qVar10 = qVar7;
                                            i0 i0Var4 = i0Var3;
                                            boolean z42 = z38;
                                            i iVarD2 = iVarG.d1(new L0(z40, z41, l1Var5, m1Var7, qVar10, i0Var4, z42, p1Var2, d14, qVar9, interfaceC5635s3));
                                            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14339a, true);
                                            int iHashCode2 = Long.hashCode(interfaceC6988n3.m());
                                            J0 j0Q = interfaceC6988n3.q();
                                            i iVarC2 = O0.h.c(iVarD2, interfaceC6988n3);
                                            InterfaceC5563g.f66765I.getClass();
                                            o1.E.a aVar5 = InterfaceC5563g.a.f66767b;
                                            if (interfaceC6988n3.k() == null) {
                                                K.g();
                                                throw null;
                                            }
                                            interfaceC6988n3.G();
                                            if (interfaceC6988n3.g()) {
                                                interfaceC6988n3.H(aVar5);
                                            } else {
                                                interfaceC6988n3.r();
                                            }
                                            H1.c(interfaceC5434a0D2, InterfaceC5563g.a.f66771f, interfaceC6988n3);
                                            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n3);
                                            H1.a(interfaceC6988n3, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
                                            H1.b(interfaceC6988n3, InterfaceC5563g.a.f66773h);
                                            H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n3);
                                            C2076l.a(new j1(l1Var5, m1Var7, x12, z39, t12), interfaceC6988n3, 0);
                                            if (z42 && z40 && ((Boolean) qVar10.l.getValue()).booleanValue()) {
                                                interfaceC6988n3.P(-810654004);
                                                J.f(qVar10, interfaceC6988n3, 0);
                                                interfaceC6988n3.P(-810526873);
                                                J.e(qVar10, interfaceC6988n3, 0);
                                                interfaceC6988n3.J();
                                            } else {
                                                interfaceC6988n3.P(-837871074);
                                            }
                                            interfaceC6988n3.J();
                                            interfaceC6988n3.u();
                                        } else {
                                            interfaceC6988n3.I();
                                        }
                                        return Unit.f62964a;
                                    }
                                }, interfaceC6988n2), interfaceC6988n2, 6);
                            } else {
                                interfaceC6988n2.I();
                            }
                            return Unit.f62964a;
                        }
                    }, c6994q), c6994q, ((i13 >> 3) & 112) | BR.showDescription);
                    c6994q.Y(true);
                    z13 = z34;
                } else {
                    t10 = t9;
                }
                zC3 = c6994q.c(z26) | c6994q.C(i0Var2);
                objA10 = c6994q.A();
                if (zC3) {
                    objA10 = new p308oi.a() { // from class: b0.v
                        @Override // p308oi.a
                        public final Object invoke() {
                            if (z26) {
                                i0Var2.a(Unit.f62964a);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994q.t(objA10);
                } else {
                    objA10 = new p308oi.a() { // from class: b0.v
                        @Override // p308oi.a
                        public final Object invoke() {
                            if (z26) {
                                i0Var2.a(Unit.f62964a);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994q.t(objA10);
                }
                iVar2 = iVar;
                i iVarA3 = p192j0.b.a(iVar2, z25, z26, (p308oi.a) objA10);
                final l1 l1Var4 = l1Var2;
                k kVar5 = kVar2;
                T0 t12 = new T0(m1Var4, l1Var4, qVar5, c2991b1, z25, t10, zC, kVar5, z14, i0Var2);
                final m1 m1Var6 = m1Var4;
                boolean z36 = z14;
                final q qVar7 = qVar5;
                i iVarD2 = iVarA3.d1(t12);
                if (z10) {
                    z27 = false;
                } else {
                    z27 = false;
                }
                if (nVar == n.Rtl) {
                    d12 = d11;
                } else {
                    d12 = d11;
                }
                z28 = true;
                i iVarB2 = R0.b(iVarD2, p1Var, d12, z27, z28, kVar5);
                final D0 d14 = d12;
                InterfaceC5062t.f59526a.getClass();
                i iVarA4 = p153h0.k.a(Qd.b.h(iVarB2, v.f59529b), new z(qVar7, g11));
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14339a, true);
                int iHashCode2 = Long.hashCode(c6994q.f86140T);
                J0 j0T2 = c6994q.T();
                i iVarC2 = O0.h.c(iVarA4, c6994q);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar2);
                } else {
                    c6994q.r();
                }
                H1.c(interfaceC5434a0D2, InterfaceC5563g.a.f66771f, c6994q);
                H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994q);
                H1.a(c6994q, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
                H1.b(c6994q, InterfaceC5563g.a.f66773h);
                H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994q);
                final boolean z37 = z15;
                z12 = z10;
                Bh.b.b(qVar7, z12, H0.i.c(-673241599, true, new p() { // from class: b0.w
                    @Override // p308oi.p
                    public final Object invoke(Object obj2, Object obj3) {
                        InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                            c cVar5 = a10;
                            if (cVar5 == null) {
                                cVar5 = J.a.f34259a;
                            }
                            final T0 t13 = t9;
                            final d dVar2 = dVar;
                            final l1 l1Var5 = l1Var4;
                            final X x11 = x10;
                            final boolean z38 = z37;
                            final boolean z39 = zBooleanValue2;
                            final m1 m1Var7 = m1Var6;
                            final q qVar8 = qVar7;
                            final i0 i0Var3 = i0Var;
                            final boolean z310 = z10;
                            final p1 p1Var2 = p1Var;
                            final D0 d15 = d14;
                            final p153h0.q qVar9 = qVar3;
                            final InterfaceC5635s interfaceC5635s2 = interfaceC5635s;
                            final boolean z311 = zC;
                            cVar5.a(H0.i.c(1969169726, true, new p() { // from class: b0.y
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // p308oi.p
                                public final Object invoke(Object obj4, Object obj5) {
                                    int i24;
                                    int i25;
                                    InterfaceC6988n interfaceC6988n3 = (InterfaceC6988n) obj4;
                                    int iIntValue2 = ((Integer) obj5).intValue();
                                    if (interfaceC6988n3.s(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        d dVar3 = dVar2;
                                        if (dVar3 instanceof d.b) {
                                            d.b bVar = (d.b) dVar3;
                                            i25 = bVar.f61745b;
                                            i24 = bVar.f61746c;
                                        } else {
                                            i24 = 1;
                                            i25 = 1;
                                        }
                                        i.a aVar3 = i.a.f14365a;
                                        l1 l1Var6 = l1Var5;
                                        i iVarH = C2062f1.h(aVar3, ((f) l1Var6.f63321f.getValue()).f14397a, 0.0f, 2);
                                        G0.a aVar4 = G0.f67799a;
                                        X x12 = x11;
                                        i iVarG = Kf.f.g(O0.h.a(O0.h.a(iVarH, aVar4, new H0(i25, i24, x12)), aVar4, new L1(x12)));
                                        p153h0.q qVar10 = qVar9;
                                        InterfaceC5635s interfaceC5635s3 = interfaceC5635s2;
                                        boolean z40 = z38;
                                        boolean z41 = z39;
                                        m1 m1Var8 = m1Var7;
                                        q qVar11 = qVar8;
                                        i0 i0Var4 = i0Var3;
                                        boolean z42 = z310;
                                        i iVarD3 = iVarG.d1(new L0(z40, z41, l1Var6, m1Var8, qVar11, i0Var4, z42, p1Var2, d15, qVar10, interfaceC5635s3));
                                        InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(O0.c.a.f14339a, true);
                                        int iHashCode3 = Long.hashCode(interfaceC6988n3.m());
                                        J0 j0Q = interfaceC6988n3.q();
                                        i iVarC3 = O0.h.c(iVarD3, interfaceC6988n3);
                                        InterfaceC5563g.f66765I.getClass();
                                        o1.E.a aVar5 = InterfaceC5563g.a.f66767b;
                                        if (interfaceC6988n3.k() == null) {
                                            K.g();
                                            throw null;
                                        }
                                        interfaceC6988n3.G();
                                        if (interfaceC6988n3.g()) {
                                            interfaceC6988n3.H(aVar5);
                                        } else {
                                            interfaceC6988n3.r();
                                        }
                                        H1.c(interfaceC5434a0D3, InterfaceC5563g.a.f66771f, interfaceC6988n3);
                                        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n3);
                                        H1.a(interfaceC6988n3, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
                                        H1.b(interfaceC6988n3, InterfaceC5563g.a.f66773h);
                                        H1.c(iVarC3, InterfaceC5563g.a.f66769d, interfaceC6988n3);
                                        C2076l.a(new j1(l1Var6, m1Var8, x12, z311, t13), interfaceC6988n3, 0);
                                        if (z42 && z40 && ((Boolean) qVar11.l.getValue()).booleanValue()) {
                                            interfaceC6988n3.P(-810654004);
                                            J.f(qVar11, interfaceC6988n3, 0);
                                            interfaceC6988n3.P(-810526873);
                                            J.e(qVar11, interfaceC6988n3, 0);
                                            interfaceC6988n3.J();
                                        } else {
                                            interfaceC6988n3.P(-837871074);
                                        }
                                        interfaceC6988n3.J();
                                        interfaceC6988n3.u();
                                    } else {
                                        interfaceC6988n3.I();
                                    }
                                    return Unit.f62964a;
                                }
                            }, interfaceC6988n2), interfaceC6988n2, 6);
                        } else {
                            interfaceC6988n2.I();
                        }
                        return Unit.f62964a;
                    }
                }, c6994q), c6994q, ((i13 >> 3) & 112) | BR.showDescription);
                c6994q.Y(true);
                z13 = z36;
            } else {
                c6994qI.I();
            }
            z14 = z11;
            c6994qI.Z();
            cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
            nVar = (n) c6994qI.y(C5675o0.f67971n);
            zC = kotlin.jvm.internal.l.c(dVar, k0.d.c.f61747b);
            c0912a = InterfaceC6988n.a.f86081a;
            if (kVar == null) {
                c6994qI.P(-2038132442);
                objA11 = c6994qI.A();
                if (objA11 == c0912a) {
                    objA11 = C1344j.c(c6994qI);
                }
                k kVar6 = (k) objA11;
                i15 = 0;
                c6994qI.Y(false);
                kVar2 = kVar6;
            } else {
                c6994qI.P(-204294191);
                i15 = 0;
                c6994qI.Y(false);
                kVar2 = kVar;
            }
            if (zC) {
                d10 = D0.Horizontal;
            } else {
                d10 = D0.Vertical;
            }
            d11 = d10;
            zBooleanValue = ((Boolean) G4.L.c(kVar2, c6994qI, i15).getValue()).booleanValue();
            objA = c6994qI.A();
            if (objA == c0912a) {
                objA = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA);
            }
            interfaceC7000t0 = (InterfaceC7000t0) objA;
            zO = c6994qI.O(kVar2);
            objA2 = c6994qI.A();
            if (zO) {
                objA2 = new Q.i(kVar2, interfaceC7000t0, null);
                c6994qI.t(objA2);
            } else {
                objA2 = new Q.i(kVar2, interfaceC7000t0, null);
                c6994qI.t(objA2);
            }
            V.g(kVar2, (p) objA2, c6994qI);
            final boolean zBooleanValue3 = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
            if (zBooleanValue) {
                c6994qI.P(-204276540);
                boolean zB2 = ((r1) c6994qI.y(C5675o0.f67977t)).b();
                i16 = 0;
                c6994qI.Y(false);
                z15 = zB2;
            } else {
                i16 = 0;
                c6994qI.P(-2037604207);
                c6994qI.Y(false);
                z15 = false;
            }
            objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = q0.b(1, i16, Pj.a.DROP_LATEST, 2);
                c6994qI.t(objA3);
            }
            i0Var2 = (Qj.i0) objA3;
            if ((i13 & 14) == 4) {
                z16 = true;
            } else {
                z16 = false;
            }
            if ((i14 & 896) == 256) {
                z17 = true;
            } else {
                z17 = false;
            }
            boolean z38 = z16 | z17;
            if ((i14 & 7168) == 2048) {
                z18 = true;
            } else {
                z18 = false;
            }
            z19 = z38 | z18;
            objA4 = c6994qI.A();
            if (z19) {
                if (interfaceC5296o == null) {
                    interfaceC5296o2 = H0.f63052a;
                    if (!zC) {
                        interfaceC5296o2 = null;
                    }
                } else {
                    interfaceC5296o2 = interfaceC5296o;
                }
                objA4 = new m1(eVar, c2991b1, interfaceC5296o2);
                c6994qI.t(objA4);
            } else {
                if (interfaceC5296o == null) {
                    interfaceC5296o2 = H0.f63052a;
                    if (!zC) {
                        interfaceC5296o2 = null;
                    }
                } else {
                    interfaceC5296o2 = interfaceC5296o;
                }
                objA4 = new m1(eVar, c2991b1, interfaceC5296o2);
                c6994qI.t(objA4);
            }
            m1Var = (m1) objA4;
            zO2 = c6994qI.O(m1Var);
            objA5 = c6994qI.A();
            if (zO2) {
                objA5 = new l1();
                c6994qI.t(objA5);
            } else {
                objA5 = new l1();
                c6994qI.t(objA5);
            }
            l1Var = (l1) objA5;
            if (c2991b1 != null) {
                c2991b1.getClass();
            }
            t9.getClass();
            objA6 = c6994qI.A();
            if (objA6 == c0912a) {
                objA6 = B0.f(c6994qI.p(), c6994qI);
            }
            g10 = (G) objA6;
            c6994qI.P(-2035832304);
            cVarA = x10.f86331a.f86291k;
            if (cVarA == null) {
                G1.c cVar5 = G1.c.f4537c;
                cVarA = G1.d.f4540a.a();
            }
            interfaceC5635sB = C5642z.b(p311p0.C.EditableText, cVarA, c6994qI);
            c6994qI.Y(false);
            objA7 = c6994qI.A();
            if (objA7 == c0912a) {
                objA7 = new p153h0.q();
                c6994qI.t(objA7);
            }
            qVar = (p153h0.q) objA7;
            interfaceC5669l0 = (InterfaceC5669l0) c6994qI.y(C5675o0.f67964f);
            zO3 = c6994qI.O(m1Var);
            Object objA14 = c6994qI.A();
            if (zO3) {
                int i24 = i14;
                m1Var2 = m1Var;
                c6994q = c6994qI;
                cVar2 = cVar;
                qVar2 = new q(m1Var2, l1Var, cVar2, z10, z15, z14, qVar, g10, interfaceC5635sB, interfaceC5669l0);
                interfaceC5669l1 = interfaceC5669l0;
                i17 = i24;
                l1Var2 = l1Var;
                qVar3 = qVar;
                g11 = g10;
                interfaceC5635s = interfaceC5635sB;
                c6994q.t(qVar2);
            } else {
                int i25 = i14;
                m1Var2 = m1Var;
                c6994q = c6994qI;
                cVar2 = cVar;
                qVar2 = new q(m1Var2, l1Var, cVar2, z10, z15, z14, qVar, g10, interfaceC5635sB, interfaceC5669l0);
                interfaceC5669l1 = interfaceC5669l0;
                i17 = i25;
                l1Var2 = l1Var;
                qVar3 = qVar;
                g11 = g10;
                interfaceC5635s = interfaceC5635sB;
                c6994q.t(qVar2);
            }
            qVar4 = (q) qVar2;
            aVar = (p069d1.a) c6994q.y(C5675o0.l);
            e1Var = (e1) c6994q.y(C5675o0.f67974q);
            zO4 = c6994q.O(g11) | c6994q.O(e1Var);
            i18 = i17;
            objA8 = c6994q.A();
            if (zO4) {
                objA8 = new I(e1Var, g11);
                c6994q.t(objA8);
            } else {
                objA8 = new I(e1Var, g11);
                c6994q.t(objA8);
            }
            i19 = (I) objA8;
            boolean zO6 = c6994q.O(m1Var2);
            m1Var3 = m1Var2;
            if ((57344 & i13) == 16384) {
                z20 = true;
            } else {
                z20 = false;
            }
            boolean zC5 = z20 | zO6 | c6994q.C(qVar4) | c6994q.C(aVar) | c6994q.C(interfaceC5669l1) | c6994q.O(i19) | c6994q.O(cVar2);
            if ((i13 & 896) == 256) {
                z21 = true;
            } else {
                z21 = false;
            }
            boolean z39 = zC5 | z21;
            if ((i13 & 7168) == 2048) {
                z22 = true;
            } else {
                z22 = false;
            }
            boolean z310 = z39 | z22;
            if ((i18 & 3670016) == 1048576) {
                z23 = true;
            } else {
                z23 = false;
            }
            z24 = z310 | z23;
            Object objA15 = c6994q.A();
            if (z24) {
                final O1.c cVar6 = cVar2;
                qVar5 = qVar4;
                m1Var4 = m1Var3;
                obj = new p308oi.a() { // from class: b0.G
                    @Override // p308oi.a
                    public final Object invoke() {
                        m1Var4.f63326b = c2991b1;
                        q qVar8 = qVar5;
                        boolean z311 = z10;
                        if (!z311) {
                            qVar8.f64745f.a();
                        }
                        qVar8.f64750k = aVar;
                        qVar8.f64748i = interfaceC5669l1;
                        qVar8.f64742c = cVar6;
                        qVar8.f64749j = z311;
                        qVar8.f64744e = z14;
                        return Unit.f62964a;
                    }
                };
                z25 = z10;
                c6994q.t(obj);
            } else {
                final O1.c cVar7 = cVar2;
                qVar5 = qVar4;
                m1Var4 = m1Var3;
                obj = new p308oi.a() { // from class: b0.G
                    @Override // p308oi.a
                    public final Object invoke() {
                        m1Var4.f63326b = c2991b1;
                        q qVar8 = qVar5;
                        boolean z311 = z10;
                        if (!z311) {
                            qVar8.f64745f.a();
                        }
                        qVar8.f64750k = aVar;
                        qVar8.f64748i = interfaceC5669l1;
                        qVar8.f64742c = cVar7;
                        qVar8.f64749j = z311;
                        qVar8.f64744e = z14;
                        return Unit.f62964a;
                    }
                };
                z25 = z10;
                c6994q.t(obj);
            }
            c6994q.D((p308oi.a) obj);
            zC2 = c6994q.C(qVar5);
            objA9 = c6994q.A();
            if (zC2) {
                objA9 = new A0(qVar5, 2);
                c6994q.t(objA9);
            } else {
                objA9 = new A0(qVar5, 2);
                c6994q.t(objA9);
            }
            V.c(qVar5, (l) objA9, c6994q);
            if (z14 == 0) {
                t10 = t9;
                i20 = t10.f34372c;
                if (i20 == 7) {
                    z29 = true;
                } else {
                    z29 = false;
                }
                if (z29) {
                    if (i20 == 8) {
                        z30 = true;
                    } else {
                        z30 = false;
                    }
                    if (z30) {
                    }
                }
                zC3 = c6994q.c(z26) | c6994q.C(i0Var2);
                objA10 = c6994q.A();
                if (zC3) {
                    objA10 = new p308oi.a() { // from class: b0.v
                        @Override // p308oi.a
                        public final Object invoke() {
                            if (z26) {
                                i0Var2.a(Unit.f62964a);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994q.t(objA10);
                } else {
                    objA10 = new p308oi.a() { // from class: b0.v
                        @Override // p308oi.a
                        public final Object invoke() {
                            if (z26) {
                                i0Var2.a(Unit.f62964a);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994q.t(objA10);
                }
                iVar2 = iVar;
                i iVarA5 = p192j0.b.a(iVar2, z25, z26, (p308oi.a) objA10);
                final l1 l1Var5 = l1Var2;
                k kVar7 = kVar2;
                T0 t13 = new T0(m1Var4, l1Var5, qVar5, c2991b1, z25, t10, zC, kVar7, z14, i0Var2);
                final m1 m1Var7 = m1Var4;
                boolean z311 = z14;
                final q qVar8 = qVar5;
                i iVarD3 = iVarA5.d1(t13);
                if (z10) {
                    z27 = false;
                } else {
                    z27 = false;
                }
                if (nVar == n.Rtl) {
                    d12 = d11;
                } else {
                    d12 = d11;
                }
                z28 = true;
                i iVarB3 = R0.b(iVarD3, p1Var, d12, z27, z28, kVar7);
                final D0 d15 = d12;
                InterfaceC5062t.f59526a.getClass();
                i iVarA6 = p153h0.k.a(Qd.b.h(iVarB3, v.f59529b), new z(qVar8, g11));
                InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(O0.c.a.f14339a, true);
                int iHashCode3 = Long.hashCode(c6994q.f86140T);
                J0 j0T3 = c6994q.T();
                i iVarC3 = O0.h.c(iVarA6, c6994q);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar2);
                } else {
                    c6994q.r();
                }
                H1.c(interfaceC5434a0D3, InterfaceC5563g.a.f66771f, c6994q);
                H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994q);
                H1.a(c6994q, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
                H1.b(c6994q, InterfaceC5563g.a.f66773h);
                H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994q);
                final boolean z312 = z15;
                z12 = z10;
                Bh.b.b(qVar8, z12, H0.i.c(-673241599, true, new p() { // from class: b0.w
                    @Override // p308oi.p
                    public final Object invoke(Object obj2, Object obj3) {
                        InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                            c cVar8 = a10;
                            if (cVar8 == null) {
                                cVar8 = J.a.f34259a;
                            }
                            final T0 t14 = t9;
                            final d dVar2 = dVar;
                            final l1 l1Var6 = l1Var5;
                            final X x11 = x10;
                            final boolean z313 = z312;
                            final boolean z314 = zBooleanValue3;
                            final m1 m1Var8 = m1Var7;
                            final q qVar9 = qVar8;
                            final i0 i0Var3 = i0Var;
                            final boolean z315 = z10;
                            final p1 p1Var2 = p1Var;
                            final D0 d16 = d15;
                            final p153h0.q qVar10 = qVar3;
                            final InterfaceC5635s interfaceC5635s2 = interfaceC5635s;
                            final boolean z316 = zC;
                            cVar8.a(H0.i.c(1969169726, true, new p() { // from class: b0.y
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // p308oi.p
                                public final Object invoke(Object obj4, Object obj5) {
                                    int i26;
                                    int i27;
                                    InterfaceC6988n interfaceC6988n3 = (InterfaceC6988n) obj4;
                                    int iIntValue2 = ((Integer) obj5).intValue();
                                    if (interfaceC6988n3.s(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        d dVar3 = dVar2;
                                        if (dVar3 instanceof d.b) {
                                            d.b bVar = (d.b) dVar3;
                                            i27 = bVar.f61745b;
                                            i26 = bVar.f61746c;
                                        } else {
                                            i26 = 1;
                                            i27 = 1;
                                        }
                                        i.a aVar3 = i.a.f14365a;
                                        l1 l1Var7 = l1Var6;
                                        i iVarH = C2062f1.h(aVar3, ((f) l1Var7.f63321f.getValue()).f14397a, 0.0f, 2);
                                        G0.a aVar4 = G0.f67799a;
                                        X x12 = x11;
                                        i iVarG = Kf.f.g(O0.h.a(O0.h.a(iVarH, aVar4, new H0(i27, i26, x12)), aVar4, new L1(x12)));
                                        p153h0.q qVar11 = qVar10;
                                        InterfaceC5635s interfaceC5635s3 = interfaceC5635s2;
                                        boolean z40 = z313;
                                        boolean z41 = z314;
                                        m1 m1Var9 = m1Var8;
                                        q qVar12 = qVar9;
                                        i0 i0Var4 = i0Var3;
                                        boolean z42 = z315;
                                        i iVarD4 = iVarG.d1(new L0(z40, z41, l1Var7, m1Var9, qVar12, i0Var4, z42, p1Var2, d16, qVar11, interfaceC5635s3));
                                        InterfaceC5434a0 interfaceC5434a0D4 = C2076l.d(O0.c.a.f14339a, true);
                                        int iHashCode4 = Long.hashCode(interfaceC6988n3.m());
                                        J0 j0Q = interfaceC6988n3.q();
                                        i iVarC4 = O0.h.c(iVarD4, interfaceC6988n3);
                                        InterfaceC5563g.f66765I.getClass();
                                        o1.E.a aVar5 = InterfaceC5563g.a.f66767b;
                                        if (interfaceC6988n3.k() == null) {
                                            K.g();
                                            throw null;
                                        }
                                        interfaceC6988n3.G();
                                        if (interfaceC6988n3.g()) {
                                            interfaceC6988n3.H(aVar5);
                                        } else {
                                            interfaceC6988n3.r();
                                        }
                                        H1.c(interfaceC5434a0D4, InterfaceC5563g.a.f66771f, interfaceC6988n3);
                                        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n3);
                                        H1.a(interfaceC6988n3, Integer.valueOf(iHashCode4), InterfaceC5563g.a.f66772g);
                                        H1.b(interfaceC6988n3, InterfaceC5563g.a.f66773h);
                                        H1.c(iVarC4, InterfaceC5563g.a.f66769d, interfaceC6988n3);
                                        C2076l.a(new j1(l1Var7, m1Var9, x12, z316, t14), interfaceC6988n3, 0);
                                        if (z42 && z40 && ((Boolean) qVar12.l.getValue()).booleanValue()) {
                                            interfaceC6988n3.P(-810654004);
                                            J.f(qVar12, interfaceC6988n3, 0);
                                            interfaceC6988n3.P(-810526873);
                                            J.e(qVar12, interfaceC6988n3, 0);
                                            interfaceC6988n3.J();
                                        } else {
                                            interfaceC6988n3.P(-837871074);
                                        }
                                        interfaceC6988n3.J();
                                        interfaceC6988n3.u();
                                    } else {
                                        interfaceC6988n3.I();
                                    }
                                    return Unit.f62964a;
                                }
                            }, interfaceC6988n2), interfaceC6988n2, 6);
                        } else {
                            interfaceC6988n2.I();
                        }
                        return Unit.f62964a;
                    }
                }, c6994q), c6994q, ((i13 >> 3) & 112) | BR.showDescription);
                c6994q.Y(true);
                z13 = z311;
            } else {
                t10 = t9;
            }
            zC3 = c6994q.c(z26) | c6994q.C(i0Var2);
            objA10 = c6994q.A();
            if (zC3) {
                objA10 = new p308oi.a() { // from class: b0.v
                    @Override // p308oi.a
                    public final Object invoke() {
                        if (z26) {
                            i0Var2.a(Unit.f62964a);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994q.t(objA10);
            } else {
                objA10 = new p308oi.a() { // from class: b0.v
                    @Override // p308oi.a
                    public final Object invoke() {
                        if (z26) {
                            i0Var2.a(Unit.f62964a);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994q.t(objA10);
            }
            iVar2 = iVar;
            i iVarA7 = p192j0.b.a(iVar2, z25, z26, (p308oi.a) objA10);
            final l1 l1Var6 = l1Var2;
            k kVar8 = kVar2;
            T0 t14 = new T0(m1Var4, l1Var6, qVar5, c2991b1, z25, t10, zC, kVar8, z14, i0Var2);
            final m1 m1Var8 = m1Var4;
            boolean z313 = z14;
            final q qVar9 = qVar5;
            i iVarD4 = iVarA7.d1(t14);
            if (z10) {
                z27 = false;
            } else {
                z27 = false;
            }
            if (nVar == n.Rtl) {
                d12 = d11;
            } else {
                d12 = d11;
            }
            z28 = true;
            i iVarB4 = R0.b(iVarD4, p1Var, d12, z27, z28, kVar8);
            final D0 d16 = d12;
            InterfaceC5062t.f59526a.getClass();
            i iVarA8 = p153h0.k.a(Qd.b.h(iVarB4, v.f59529b), new z(qVar9, g11));
            InterfaceC5434a0 interfaceC5434a0D4 = C2076l.d(O0.c.a.f14339a, true);
            int iHashCode4 = Long.hashCode(c6994q.f86140T);
            J0 j0T4 = c6994q.T();
            i iVarC4 = O0.h.c(iVarA8, c6994q);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994q.G();
            if (c6994q.f86139S) {
                c6994q.H(aVar2);
            } else {
                c6994q.r();
            }
            H1.c(interfaceC5434a0D4, InterfaceC5563g.a.f66771f, c6994q);
            H1.c(j0T4, InterfaceC5563g.a.f66770e, c6994q);
            H1.a(c6994q, Integer.valueOf(iHashCode4), InterfaceC5563g.a.f66772g);
            H1.b(c6994q, InterfaceC5563g.a.f66773h);
            H1.c(iVarC4, InterfaceC5563g.a.f66769d, c6994q);
            final boolean z314 = z15;
            z12 = z10;
            Bh.b.b(qVar9, z12, H0.i.c(-673241599, true, new p() { // from class: b0.w
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        c cVar8 = a10;
                        if (cVar8 == null) {
                            cVar8 = J.a.f34259a;
                        }
                        final T0 t15 = t9;
                        final d dVar2 = dVar;
                        final l1 l1Var7 = l1Var6;
                        final X x11 = x10;
                        final boolean z315 = z314;
                        final boolean z316 = zBooleanValue3;
                        final m1 m1Var9 = m1Var8;
                        final q qVar10 = qVar9;
                        final i0 i0Var3 = i0Var;
                        final boolean z317 = z10;
                        final p1 p1Var2 = p1Var;
                        final D0 d17 = d16;
                        final p153h0.q qVar11 = qVar3;
                        final InterfaceC5635s interfaceC5635s2 = interfaceC5635s;
                        final boolean z318 = zC;
                        cVar8.a(H0.i.c(1969169726, true, new p() { // from class: b0.y
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // p308oi.p
                            public final Object invoke(Object obj4, Object obj5) {
                                int i26;
                                int i27;
                                InterfaceC6988n interfaceC6988n3 = (InterfaceC6988n) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                if (interfaceC6988n3.s(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    d dVar3 = dVar2;
                                    if (dVar3 instanceof d.b) {
                                        d.b bVar = (d.b) dVar3;
                                        i27 = bVar.f61745b;
                                        i26 = bVar.f61746c;
                                    } else {
                                        i26 = 1;
                                        i27 = 1;
                                    }
                                    i.a aVar3 = i.a.f14365a;
                                    l1 l1Var8 = l1Var7;
                                    i iVarH = C2062f1.h(aVar3, ((f) l1Var8.f63321f.getValue()).f14397a, 0.0f, 2);
                                    G0.a aVar4 = G0.f67799a;
                                    X x12 = x11;
                                    i iVarG = Kf.f.g(O0.h.a(O0.h.a(iVarH, aVar4, new H0(i27, i26, x12)), aVar4, new L1(x12)));
                                    p153h0.q qVar12 = qVar11;
                                    InterfaceC5635s interfaceC5635s3 = interfaceC5635s2;
                                    boolean z40 = z315;
                                    boolean z41 = z316;
                                    m1 m1Var10 = m1Var9;
                                    q qVar13 = qVar10;
                                    i0 i0Var4 = i0Var3;
                                    boolean z42 = z317;
                                    i iVarD5 = iVarG.d1(new L0(z40, z41, l1Var8, m1Var10, qVar13, i0Var4, z42, p1Var2, d17, qVar12, interfaceC5635s3));
                                    InterfaceC5434a0 interfaceC5434a0D5 = C2076l.d(O0.c.a.f14339a, true);
                                    int iHashCode5 = Long.hashCode(interfaceC6988n3.m());
                                    J0 j0Q = interfaceC6988n3.q();
                                    i iVarC5 = O0.h.c(iVarD5, interfaceC6988n3);
                                    InterfaceC5563g.f66765I.getClass();
                                    o1.E.a aVar5 = InterfaceC5563g.a.f66767b;
                                    if (interfaceC6988n3.k() == null) {
                                        K.g();
                                        throw null;
                                    }
                                    interfaceC6988n3.G();
                                    if (interfaceC6988n3.g()) {
                                        interfaceC6988n3.H(aVar5);
                                    } else {
                                        interfaceC6988n3.r();
                                    }
                                    H1.c(interfaceC5434a0D5, InterfaceC5563g.a.f66771f, interfaceC6988n3);
                                    H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n3);
                                    H1.a(interfaceC6988n3, Integer.valueOf(iHashCode5), InterfaceC5563g.a.f66772g);
                                    H1.b(interfaceC6988n3, InterfaceC5563g.a.f66773h);
                                    H1.c(iVarC5, InterfaceC5563g.a.f66769d, interfaceC6988n3);
                                    C2076l.a(new j1(l1Var8, m1Var10, x12, z318, t15), interfaceC6988n3, 0);
                                    if (z42 && z40 && ((Boolean) qVar13.l.getValue()).booleanValue()) {
                                        interfaceC6988n3.P(-810654004);
                                        J.f(qVar13, interfaceC6988n3, 0);
                                        interfaceC6988n3.P(-810526873);
                                        J.e(qVar13, interfaceC6988n3, 0);
                                        interfaceC6988n3.J();
                                    } else {
                                        interfaceC6988n3.P(-837871074);
                                    }
                                    interfaceC6988n3.J();
                                    interfaceC6988n3.u();
                                } else {
                                    interfaceC6988n3.I();
                                }
                                return Unit.f62964a;
                            }
                        }, interfaceC6988n2), interfaceC6988n2, 6);
                    } else {
                        interfaceC6988n2.I();
                    }
                    return Unit.f62964a;
                }
            }, c6994q), c6994q, ((i13 >> 3) & 112) | BR.showDescription);
            c6994q.Y(true);
            z13 = z313;
        } else {
            iVar2 = iVar;
            z12 = z10;
            c6994q = c6994qI;
            c6994q.I();
            z13 = z11;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            final i iVar3 = iVar2;
            s0A0.f85921d = new p() { // from class: b0.x
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = o.m(i10 | 1);
                    int iM2 = o.m(i11);
                    boolean z40 = z13;
                    int i26 = i12;
                    J.c(eVar, iVar3, z12, c2991b1, x10, t9, dVar, kVar, i0Var, interfaceC5296o, a10, p1Var, z40, (InterfaceC6988n) obj2, iM, iM2, i26);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(final p213k0.e eVar, final i iVar, final boolean z10, final X x10, final T0 t9, final k0.d.b bVar, final k kVar, final i0 i0Var, final A5 a10, final p1 p1Var, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(469439921);
        int i11 = i10 | (c6994qI.O(eVar) ? 4 : 2) | (c6994qI.O(iVar) ? 32 : 16) | (c6994qI.c(z10) ? 256 : 128) | (c6994qI.c(false) ? 2048 : 1024);
        boolean zO = c6994qI.O(null);
        int i12 = C.ROLE_FLAG_EASY_TO_READ;
        int i13 = i11 | (zO ? 16384 : 8192) | (c6994qI.O(x10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.O(t9) ? 1048576 : 524288) | (c6994qI.O(null) ? 8388608 : 4194304) | (c6994qI.O(bVar) ? 67108864 : 33554432) | (c6994qI.C(null) ? 536870912 : 268435456);
        int i14 = 128;
        int i15 = (c6994qI.O(kVar) ? 4 : 2) | (c6994qI.O(i0Var) ? 32 : 16);
        if (c6994qI.O(null)) {
            i14 = 256;
        }
        int i16 = i15 | i14 | (c6994qI.O(a10) ? 2048 : 1024);
        if (c6994qI.O(p1Var)) {
            i12 = 16384;
        }
        int i17 = i16 | i12;
        if (c6994qI.s(i13 & 1, ((306783379 & i13) == 306783378 && (i17 & 9363) == 9362) ? false : true)) {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            int i18 = (i17 & 14) | BR.showDescription | (i17 & 112);
            int i19 = i17 << 3;
            c(eVar, iVar, z10, null, x10, t9, bVar, kVar, i0Var, null, a10, p1Var, false, c6994qI, i13 & 2147483646, i18 | (i19 & 7168) | (57344 & i19) | (i19 & 458752), C.DEFAULT_BUFFER_SEGMENT_SIZE);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(iVar, z10, x10, t9, bVar, kVar, i0Var, a10, p1Var, i10) { // from class: b0.C

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i f34173b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f34174c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ X f34175d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ T0 f34176e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ d.b f34177f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ k f34178g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ i0 f34179h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ A5 f34180j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ p1 f34181k;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    T0 t10 = this.f34176e;
                    A5 a11 = this.f34180j;
                    p1 p1Var2 = this.f34181k;
                    J.d(this.f34172a, this.f34173b, this.f34174c, this.f34175d, t10, this.f34177f, this.f34178g, this.f34179h, a11, p1Var2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void e(final q qVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(1991581797);
        int i11 = (c6994qI.C(qVar) ? 4 : 2) | i10;
        if (c6994qI.s(i11 & 1, (i11 & 3) != 2)) {
            boolean zO = c6994qI.O(qVar);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = C4.f.f(new P(qVar, 2));
                c6994qI.t(objA);
            }
            if (((C5425e) ((D1) objA).getValue()).f64695a) {
                c6994qI.P(535433166);
                boolean zC = c6994qI.C(qVar);
                Object objA2 = c6994qI.A();
                if (zC || objA2 == c0912a) {
                    objA2 = new b(qVar);
                    c6994qI.t(objA2);
                }
                r rVar = (r) objA2;
                i.a aVar = i.a.f14365a;
                boolean zC2 = c6994qI.C(qVar);
                Object objA3 = c6994qI.A();
                if (zC2 || objA3 == c0912a) {
                    objA3 = new c(qVar);
                    c6994qI.t(objA3);
                }
                C3004g.a(rVar, M.b(aVar, qVar, (PointerInputEventHandler) objA3), f34258a, c6994qI, BR.showDescription, 0);
            } else {
                c6994qI.P(507182525);
            }
            c6994qI.Y(false);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(i10) { // from class: b0.z
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    J.e(this.f34784a, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void f(q qVar, InterfaceC6988n interfaceC6988n, int i10) {
        i.a aVar;
        int i11;
        C6994q c6994qI = interfaceC6988n.i(2025287684);
        int i12 = (c6994qI.C(qVar) ? 4 : 2) | i10;
        if (c6994qI.s(i12 & 1, (i12 & 3) != 2)) {
            boolean zO = c6994qI.O(qVar);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = C4.f.f(new Ba.M(qVar, 2));
                c6994qI.t(objA);
            }
            D1 d10 = (D1) objA;
            boolean z10 = ((C5425e) d10.getValue()).f64695a;
            i.a aVar2 = i.a.f14365a;
            if (z10) {
                c6994qI.P(-354703320);
                boolean zC = c6994qI.C(qVar);
                Object objA2 = c6994qI.A();
                if (zC || objA2 == c0912a) {
                    objA2 = new d(qVar);
                    c6994qI.t(objA2);
                }
                r rVar = (r) objA2;
                K1.g gVar = ((C5425e) d10.getValue()).f64698d;
                boolean z11 = ((C5425e) d10.getValue()).f64699e;
                boolean zC2 = c6994qI.C(qVar);
                Object objA3 = c6994qI.A();
                if (zC2 || objA3 == c0912a) {
                    objA3 = new e(qVar);
                    c6994qI.t(objA3);
                }
                aVar = aVar2;
                C5627j.b(rVar, true, gVar, z11, f34258a, ((C5425e) d10.getValue()).f64697c, M.b(aVar2, qVar, (PointerInputEventHandler) objA3), c6994qI, 24624, 0);
                c6994qI.Y(false);
                i11 = -383839042;
            } else {
                aVar = aVar2;
                i11 = -383839042;
                c6994qI.P(-383839042);
                c6994qI.Y(false);
            }
            boolean zO2 = c6994qI.O(qVar);
            Object objA4 = c6994qI.A();
            if (zO2 || objA4 == c0912a) {
                objA4 = C4.f.f(new N(qVar, 3));
                c6994qI.t(objA4);
            }
            D1 d11 = (D1) objA4;
            if (((C5425e) d11.getValue()).f64695a) {
                c6994qI.P(-353657845);
                boolean zC3 = c6994qI.C(qVar);
                Object objA5 = c6994qI.A();
                if (zC3 || objA5 == c0912a) {
                    objA5 = new f(qVar);
                    c6994qI.t(objA5);
                }
                r rVar2 = (r) objA5;
                K1.g gVar2 = ((C5425e) d11.getValue()).f64698d;
                boolean z12 = ((C5425e) d11.getValue()).f64699e;
                boolean zC4 = c6994qI.C(qVar);
                Object objA6 = c6994qI.A();
                if (zC4 || objA6 == c0912a) {
                    objA6 = new g(qVar);
                    c6994qI.t(objA6);
                }
                C5627j.b(rVar2, false, gVar2, z12, f34258a, ((C5425e) d11.getValue()).f64697c, M.b(aVar, qVar, (PointerInputEventHandler) objA6), c6994qI, 24624, 0);
            } else {
                c6994qI.P(i11);
            }
            c6994qI.Y(false);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new Aa.o(qVar, i10);
        }
    }
}
