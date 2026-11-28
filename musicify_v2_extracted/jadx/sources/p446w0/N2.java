package p446w0;

import C9.k;
import H0.h;
import H1.n;
import I.B0;
import I.C1231c;
import I.C1235e;
import I.C1239g;
import L0.u;
import N5.h0;
import Nj.C1699g;
import Nj.G;
import O.C1737a0;
import O.D0;
import O.n1;
import O0.c;
import O0.i;
import S.C2062f1;
import S.C2086q;
import S.y1;
import Sb.C2263p5;
import Ua.D;
import V0.C2551q;
import V0.f0;
import W.C2655n;
import W.C2660t;
import X0.e;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.J;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.settings2.fragment.z;
import com.apple.mediaservices.amskit.ageassurance.a;
import com.apple.mediaservices.amsuikit.pageview.d;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p024b0.C3053w1;
import p154h1.f;
import p173i1.E;
import p173i1.M;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p312p1.C5675o0;
import p425ui.j;
import p447w1.v;
import p466x0.C6745n;
import p466x0.C6751u;
import p466x0.C6752v;
import p486y0.A;
import p486y0.L;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.S;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f78429a = 48;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f78430b = 24;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f78431c = C2551q.a(0.5f, 0.0f);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f78432a;

        public a(p308oi.a<Unit> aVar) {
            this.f78432a = aVar;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(E e10, Continuation<? super Unit> continuation) {
            Object objE = n1.e(e10, null, null, new k(this.f78432a, 14), continuation, 7);
            return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78433a;

        static {
            int[] iArr = new int[EnumC6468o4.values().length];
            try {
                iArr[EnumC6468o4.Hidden.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6468o4.PartiallyExpanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6468o4.Expanded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f78433a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0144 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0146  */
    /* JADX WARN: Code duplicated, block: B:104:0x014f  */
    /* JADX WARN: Code duplicated, block: B:107:0x015e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0171  */
    /* JADX WARN: Code duplicated, block: B:111:0x0179  */
    /* JADX WARN: Code duplicated, block: B:113:0x017e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0181  */
    /* JADX WARN: Code duplicated, block: B:118:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:120:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:126:0x01dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:132:0x0206  */
    /* JADX WARN: Code duplicated, block: B:135:0x0214  */
    /* JADX WARN: Code duplicated, block: B:137:0x021a  */
    /* JADX WARN: Code duplicated, block: B:143:0x022e  */
    /* JADX WARN: Code duplicated, block: B:144:0x0231  */
    /* JADX WARN: Code duplicated, block: B:147:0x023c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x023e  */
    /* JADX WARN: Code duplicated, block: B:151:0x0252  */
    /* JADX WARN: Code duplicated, block: B:153:0x0258  */
    /* JADX WARN: Code duplicated, block: B:157:0x0262 A[PHI: r34
      0x0262: PHI (r34v5 oi.p) = (r34v2 oi.p), (r34v6 oi.p) binds: [B:156:0x0260, B:154:0x025b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:158:0x0265  */
    /* JADX WARN: Code duplicated, block: B:161:0x026b  */
    /* JADX WARN: Code duplicated, block: B:162:0x026e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0276 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:168:0x027c  */
    /* JADX WARN: Code duplicated, block: B:171:0x028e  */
    /* JADX WARN: Code duplicated, block: B:174:0x029e  */
    /* JADX WARN: Code duplicated, block: B:176:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:180:0x02ae A[PHI: r16
      0x02ae: PHI (r16v14 int) = (r16v11 int), (r16v16 int) binds: [B:179:0x02ac, B:177:0x02a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:181:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:184:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:185:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:188:0x02ca A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:189:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:192:0x0324  */
    /* JADX WARN: Code duplicated, block: B:194:0x0330  */
    /* JADX WARN: Code duplicated, block: B:196:0x0336  */
    /* JADX WARN: Code duplicated, block: B:202:0x0345  */
    /* JADX WARN: Code duplicated, block: B:204:0x0349  */
    /* JADX WARN: Code duplicated, block: B:206:0x035c  */
    /* JADX WARN: Code duplicated, block: B:208:0x0379  */
    /* JADX WARN: Code duplicated, block: B:211:0x0395  */
    /* JADX WARN: Code duplicated, block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:60:0x00af  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:85:0x0101  */
    /* JADX WARN: Code duplicated, block: B:87:0x0114  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final p308oi.a aVar, i iVar, C6461n4 c6461n4, float f10, boolean z10, f0 f0Var, long j10, long j11, float f11, long j12, p pVar, C6528x2 c6528x2, O2 o10, final h hVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11, final int i12) {
        int i13;
        i iVar2;
        int i14;
        f0 f0VarB;
        long jE;
        int i15;
        int i16;
        int i17;
        int i18;
        p pVar2;
        int i19;
        int i20;
        int i21;
        boolean z11;
        final float f12;
        final boolean z12;
        final O2 o11;
        final i iVar3;
        final f0 f0Var2;
        final long j13;
        final float f13;
        final long j14;
        final C6528x2 c6528x3;
        final p pVar3;
        final long j15;
        C6994q c6994q;
        S0 s0A0;
        long jB;
        int i22;
        long jB2;
        int i23;
        p pVar4;
        boolean z13;
        float f14;
        int i24;
        O2 o12;
        float f15;
        C6528x2 c6528x4;
        long j16;
        f0 f0Var3;
        Object objB;
        Object objB2;
        Object objB3;
        int i25;
        boolean z14;
        Object objA;
        Object obj;
        final C6461n4 c6461n5;
        Object objA2;
        final G g10;
        int i26;
        int i27;
        int i28;
        Object objA3;
        p pVar5;
        int i29;
        int i30;
        int i31;
        Object objA4;
        Object objA5;
        final C1231c c1231c;
        int i32;
        boolean z15;
        boolean z16;
        boolean z17;
        Object objA6;
        int i33;
        int i34;
        C6994q c6994q2;
        boolean z18;
        Object objA7;
        int i35;
        int i36;
        final C6461n4 c6461n6 = c6461n4;
        C6994q c6994qI = interfaceC6988n.i(1904798512);
        if ((i10 & 6) == 0) {
            i13 = (c6994qI.C(aVar) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i37 = i12 & 2;
        if (i37 == 0) {
            if ((i10 & 48) == 0) {
                iVar2 = iVar;
                i13 |= c6994qI.O(iVar2) ? 32 : 16;
            }
            if ((i10 & BR.showDescription) == 0) {
                if (c6994qI.O(c6461n6)) {
                    i36 = 256;
                } else {
                    i36 = 128;
                }
                i13 |= i36;
            }
            i14 = i13 | 27648;
            if ((196608 & i10) == 0) {
                if ((i12 & 32) == 0) {
                    f0VarB = f0Var;
                    if (c6994qI.O(f0VarB)) {
                        i35 = 131072;
                    }
                    i14 |= i35;
                } else {
                    f0VarB = f0Var;
                }
                i35 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                i14 |= i35;
            } else {
                f0VarB = f0Var;
            }
            if ((1572864 & i10) == 0) {
                if ((i12 & 64) == 0) {
                    jE = j10;
                    int i38 = c6994qI.f(jE) ? 1048576 : 524288;
                    i14 |= i38;
                } else {
                    jE = j10;
                }
                i14 |= i38;
            } else {
                jE = j10;
            }
            if ((i10 & 12582912) == 0) {
                i14 |= 4194304;
            }
            i15 = i14 | 100663296;
            if ((i10 & C.ENCODING_PCM_32BIT) == 0) {
                if ((i12 & 512) == 0) {
                    i16 = 1;
                    int i39 = c6994qI.f(j12) ? 536870912 : 268435456;
                    i15 |= i39;
                } else {
                    i16 = 1;
                }
                i15 |= i39;
            } else {
                i16 = 1;
            }
            i17 = i16;
            i18 = i12 & 1024;
            if (i18 != 0) {
                pVar2 = pVar;
                if ((i11 & 6) == 0) {
                    if (c6994qI.C(pVar2)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i21 = i11 | i20;
                } else {
                    i19 = i11;
                }
                int i40 = i19 | BR.sidePadding;
                if ((i15 & 306783379) == 306783378 || (i40 & 1171) != 1170) {
                    z11 = i17;
                } else {
                    z11 = 0;
                }
                if (c6994qI.s(i15 & 1, z11)) {
                    c6994qI.z0();
                    if ((i10 & 1) != 0 || c6994qI.g0()) {
                        if (i37 != 0) {
                            iVar2 = i.a.f14365a;
                        }
                        float f16 = A.f77937c;
                        if ((i12 & 32) != 0) {
                            A a10 = A.f77935a;
                            i15 &= -458753;
                            f0VarB = C6391d4.b(L.f84287b, c6994qI);
                        }
                        if ((i12 & 64) != 0) {
                            A a11 = A.f77935a;
                            jE = C6478q0.e(L.f84286a, c6994qI);
                            i15 &= -3670017;
                        }
                        jB = C6478q0.b(jE, c6994qI);
                        i22 = (-29360129) & i15;
                        float f17 = 0;
                        if ((i12 & 512) != 0) {
                            A a12 = A.f77935a;
                            jB2 = A.b(c6994qI);
                            i23 = (-1908408321) & i15;
                        } else {
                            jB2 = j12;
                            i23 = i22;
                        }
                        if (i18 != 0) {
                            pVar4 = C6484r0.f79668a;
                        } else {
                            pVar4 = pVar2;
                        }
                        C6528x2 c6528x5 = C6528x2.f79962a;
                        z13 = i17;
                        f14 = f17;
                        i24 = i23;
                        o12 = new O2(0);
                        f0 f0Var4 = f0VarB;
                        f15 = f16;
                        c6528x4 = c6528x5;
                        j16 = jE;
                        f0Var3 = f0Var4;
                    } else {
                        c6994qI.I();
                        if ((i12 & 32) != 0) {
                            i15 &= -458753;
                        }
                        if ((i12 & 64) != 0) {
                            i15 &= -3670017;
                        }
                        int i41 = i15 & (-29360129);
                        if ((i12 & 512) != 0) {
                            i41 = i15 & (-1908408321);
                        }
                        z13 = z10;
                        jB = j11;
                        f14 = f11;
                        jB2 = j12;
                        o12 = o10;
                        i24 = i41;
                        pVar4 = pVar2;
                        j16 = jE;
                        c6528x4 = c6528x2;
                        f0Var3 = f0VarB;
                        f15 = f10;
                    }
                    c6994qI.Z();
                    A a13 = A.DefaultSpatial;
                    objB = U2.b(a13, c6994qI);
                    objB2 = U2.b(a13, c6994qI);
                    C6528x2 c6528x6 = c6528x4;
                    objB3 = U2.b(A.FastEffects, c6994qI);
                    i25 = (i24 & 896) ^ BR.showDescription;
                    O2 o13 = o12;
                    z14 = (((((i25 > 256 || !c6994qI.O(c6461n6)) && (i24 & BR.showDescription) != 256) ? 0 : i17) | (c6994qI.C(objB2) ? 1 : 0)) == true ? 1 : 0) | (c6994qI.C(objB3) ? 1 : 0) | (c6994qI.C(objB) ? 1 : 0);
                    objA = c6994qI.A();
                    obj = InterfaceC6988n.a.f86081a;
                    if (!z14 || objA == obj) {
                        objA = new com.apple.android.music.mli.i(c6461n4, objB2, objB3, objB, 1);
                        c6461n5 = c6461n4;
                        c6994qI.t(objA);
                    } else {
                        c6461n5 = c6461n4;
                    }
                    S s10 = V.f85954a;
                    c6994qI.D((p308oi.a) objA);
                    objA2 = c6994qI.A();
                    if (objA2 == obj) {
                        objA2 = B0.f(c6994qI.p(), c6994qI);
                    }
                    g10 = (G) objA2;
                    int i42 = (((i25 > 256 || !c6994qI.O(c6461n5)) && (i24 & BR.showDescription) != 256) ? 0 : i17) | (c6994qI.C(g10) ? 1 : 0);
                    i26 = i24 & 14;
                    if (i26 == 4) {
                        i27 = i17;
                    } else {
                        i27 = 0;
                    }
                    i28 = i42 | i27;
                    objA3 = c6994qI.A();
                    if (i28 == 0 || objA3 == obj) {
                        objA3 = new p308oi.a() { // from class: w0.u2
                            @Override // p308oi.a
                            public final Object invoke() {
                                C6461n4 c6461n7 = c6461n5;
                                if (c6461n7.f79432d.f82712d.invoke(EnumC6468o4.Hidden).booleanValue()) {
                                    C1699g.c(g10, null, null, new D2(c6461n7, null), 3).G(new z(c6461n7, 2, aVar));
                                }
                                return Unit.f62964a;
                            }
                        };
                        c6994qI.t(objA3);
                    }
                    p308oi.a aVar2 = (p308oi.a) objA3;
                    boolean zC = c6994qI.C(g10);
                    if (i25 > 256 || !c6994qI.O(c6461n5)) {
                        pVar5 = pVar4;
                        if ((i24 & BR.showDescription) != 256) {
                            i29 = 0;
                        }
                        int i43 = (zC ? 1 : 0) | i29;
                        if (i26 == 4) {
                            i30 = i17;
                        } else {
                            i30 = 0;
                        }
                        i31 = i43 | i30;
                        objA4 = c6994qI.A();
                        if (i31 == 0 || objA4 == obj) {
                            objA4 = new C3053w1(g10, c6461n5, aVar, i17);
                            c6994qI.t(objA4);
                        }
                        l lVar = (l) objA4;
                        objA5 = c6994qI.A();
                        if (objA5 == obj) {
                            objA5 = C1235e.a(0.0f);
                            c6994qI.t(objA5);
                        }
                        c1231c = (C1231c) objA5;
                        if (i25 > 256 || !c6994qI.O(c6461n5)) {
                            i32 = i25;
                            if ((i24 & BR.showDescription) != 256) {
                                z15 = false;
                            }
                            boolean zC2 = z15 | c6994qI.C(g10) | c6994qI.C(c1231c);
                            if (i26 == 4) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            z17 = zC2 | z16;
                            objA6 = c6994qI.A();
                            if (z17 || objA6 == obj) {
                                objA6 = new p308oi.a() { // from class: w0.v2
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // p308oi.a
                                    public final Object invoke() {
                                        C6461n4 c6461n7 = c6461n5;
                                        EnumC6468o4 enumC6468o4 = (EnumC6468o4) c6461n7.f79432d.f82715g.getValue();
                                        EnumC6468o4 enumC6468o5 = EnumC6468o4.Expanded;
                                        G g11 = g10;
                                        if (enumC6468o4 == enumC6468o5 && c6461n7.f79432d.e().f(EnumC6468o4.PartiallyExpanded)) {
                                            C1699g.c(g11, null, null, new C6535y2(c1231c, null), 3);
                                            C1699g.c(g11, null, null, new C6542z2(c6461n7, null), 3);
                                        } else {
                                            C1699g.c(g11, null, null, new A2(c6461n7, null), 3).G(new a(1, aVar));
                                        }
                                        return Unit.f62964a;
                                    }
                                };
                                c6994qI.t(objA6);
                            }
                            p308oi.a aVar3 = (p308oi.a) objA6;
                            C6461n4 c6461n7 = c6461n5;
                            i33 = i24;
                            i34 = i32;
                            long j17 = jB;
                            p pVar6 = pVar5;
                            c6994q2 = c6994qI;
                            long j18 = j16;
                            long j19 = jB2;
                            B2 b10 = new B2(j19, aVar2, c6461n7, o13, c1231c, g10, lVar, iVar2, f15, z13, f0Var3, j18, j17, f14, pVar6, c6528x6, hVar);
                            c6461n6 = c6461n7;
                            S2.a(aVar3, j17, o13, c1231c, H0.i.c(1010026864, true, b10, c6994q2), c6994q2, 29056);
                            if (c6461n6.f79432d.e().f(EnumC6468o4.Expanded)) {
                                c6994q2.P(748459762);
                                z18 = (i34 <= 256 && c6994q2.O(c6461n6)) || (i33 & BR.showDescription) == 256;
                                objA7 = c6994q2.A();
                                if (z18 || objA7 == obj) {
                                    objA7 = new C2(c6461n6, null);
                                    c6994q2.t(objA7);
                                }
                                V.g(c6461n6, (p) objA7, c6994q2);
                                c6994q2.Y(false);
                            } else {
                                c6994q2.P(748521266);
                                c6994q2.Y(false);
                            }
                            o11 = o13;
                            j13 = j18;
                            iVar3 = iVar2;
                            f12 = f15;
                            z12 = z13;
                            f0Var2 = f0Var3;
                            j15 = j17;
                            f13 = f14;
                            pVar3 = pVar6;
                            c6528x3 = c6528x6;
                            j14 = j19;
                            c6994q = c6994q2;
                        } else {
                            i32 = i25;
                        }
                        z15 = true;
                        boolean zC3 = z15 | c6994qI.C(g10) | c6994qI.C(c1231c);
                        if (i26 == 4) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        z17 = zC3 | z16;
                        objA6 = c6994qI.A();
                        if (z17) {
                            objA6 = new p308oi.a() { // from class: w0.v2
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // p308oi.a
                                public final Object invoke() {
                                    C6461n4 c6461n8 = c6461n5;
                                    EnumC6468o4 enumC6468o4 = (EnumC6468o4) c6461n8.f79432d.f82715g.getValue();
                                    EnumC6468o4 enumC6468o5 = EnumC6468o4.Expanded;
                                    G g11 = g10;
                                    if (enumC6468o4 == enumC6468o5 && c6461n8.f79432d.e().f(EnumC6468o4.PartiallyExpanded)) {
                                        C1699g.c(g11, null, null, new C6535y2(c1231c, null), 3);
                                        C1699g.c(g11, null, null, new C6542z2(c6461n8, null), 3);
                                    } else {
                                        C1699g.c(g11, null, null, new A2(c6461n8, null), 3).G(new a(1, aVar));
                                    }
                                    return Unit.f62964a;
                                }
                            };
                            c6994qI.t(objA6);
                        } else {
                            objA6 = new p308oi.a() { // from class: w0.v2
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // p308oi.a
                                public final Object invoke() {
                                    C6461n4 c6461n8 = c6461n5;
                                    EnumC6468o4 enumC6468o4 = (EnumC6468o4) c6461n8.f79432d.f82715g.getValue();
                                    EnumC6468o4 enumC6468o5 = EnumC6468o4.Expanded;
                                    G g11 = g10;
                                    if (enumC6468o4 == enumC6468o5 && c6461n8.f79432d.e().f(EnumC6468o4.PartiallyExpanded)) {
                                        C1699g.c(g11, null, null, new C6535y2(c1231c, null), 3);
                                        C1699g.c(g11, null, null, new C6542z2(c6461n8, null), 3);
                                    } else {
                                        C1699g.c(g11, null, null, new A2(c6461n8, null), 3).G(new a(1, aVar));
                                    }
                                    return Unit.f62964a;
                                }
                            };
                            c6994qI.t(objA6);
                        }
                        p308oi.a aVar4 = (p308oi.a) objA6;
                        C6461n4 c6461n8 = c6461n5;
                        i33 = i24;
                        i34 = i32;
                        long j110 = jB;
                        p pVar7 = pVar5;
                        c6994q2 = c6994qI;
                        long j111 = j16;
                        long j112 = jB2;
                        B2 b11 = new B2(j112, aVar2, c6461n8, o13, c1231c, g10, lVar, iVar2, f15, z13, f0Var3, j111, j110, f14, pVar7, c6528x6, hVar);
                        c6461n6 = c6461n8;
                        S2.a(aVar4, j110, o13, c1231c, H0.i.c(1010026864, true, b11, c6994q2), c6994q2, 29056);
                        if (c6461n6.f79432d.e().f(EnumC6468o4.Expanded)) {
                            c6994q2.P(748459762);
                            if (i34 <= 256) {
                            }
                            objA7 = c6994q2.A();
                            if (z18) {
                                objA7 = new C2(c6461n6, null);
                                c6994q2.t(objA7);
                            } else {
                                objA7 = new C2(c6461n6, null);
                                c6994q2.t(objA7);
                            }
                            V.g(c6461n6, (p) objA7, c6994q2);
                            c6994q2.Y(false);
                        } else {
                            c6994q2.P(748521266);
                            c6994q2.Y(false);
                        }
                        o11 = o13;
                        j13 = j111;
                        iVar3 = iVar2;
                        f12 = f15;
                        z12 = z13;
                        f0Var2 = f0Var3;
                        j15 = j110;
                        f13 = f14;
                        pVar3 = pVar7;
                        c6528x3 = c6528x6;
                        j14 = j112;
                        c6994q = c6994q2;
                    } else {
                        pVar5 = pVar4;
                    }
                    i29 = i17;
                    int i44 = (zC ? 1 : 0) | i29;
                    if (i26 == 4) {
                        i30 = i17;
                    } else {
                        i30 = 0;
                    }
                    i31 = i44 | i30;
                    objA4 = c6994qI.A();
                    if (i31 == 0) {
                        objA4 = new C3053w1(g10, c6461n5, aVar, i17);
                        c6994qI.t(objA4);
                    } else {
                        objA4 = new C3053w1(g10, c6461n5, aVar, i17);
                        c6994qI.t(objA4);
                    }
                    l lVar2 = (l) objA4;
                    objA5 = c6994qI.A();
                    if (objA5 == obj) {
                        objA5 = C1235e.a(0.0f);
                        c6994qI.t(objA5);
                    }
                    c1231c = (C1231c) objA5;
                    if (i25 > 256) {
                        i32 = i25;
                        if ((i24 & BR.showDescription) != 256) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    } else {
                        i32 = i25;
                        if ((i24 & BR.showDescription) != 256) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    }
                    boolean zC4 = z15 | c6994qI.C(g10) | c6994qI.C(c1231c);
                    if (i26 == 4) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    z17 = zC4 | z16;
                    objA6 = c6994qI.A();
                    if (z17) {
                        objA6 = new p308oi.a() { // from class: w0.v2
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // p308oi.a
                            public final Object invoke() {
                                C6461n4 c6461n9 = c6461n5;
                                EnumC6468o4 enumC6468o4 = (EnumC6468o4) c6461n9.f79432d.f82715g.getValue();
                                EnumC6468o4 enumC6468o5 = EnumC6468o4.Expanded;
                                G g11 = g10;
                                if (enumC6468o4 == enumC6468o5 && c6461n9.f79432d.e().f(EnumC6468o4.PartiallyExpanded)) {
                                    C1699g.c(g11, null, null, new C6535y2(c1231c, null), 3);
                                    C1699g.c(g11, null, null, new C6542z2(c6461n9, null), 3);
                                } else {
                                    C1699g.c(g11, null, null, new A2(c6461n9, null), 3).G(new a(1, aVar));
                                }
                                return Unit.f62964a;
                            }
                        };
                        c6994qI.t(objA6);
                    } else {
                        objA6 = new p308oi.a() { // from class: w0.v2
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // p308oi.a
                            public final Object invoke() {
                                C6461n4 c6461n9 = c6461n5;
                                EnumC6468o4 enumC6468o4 = (EnumC6468o4) c6461n9.f79432d.f82715g.getValue();
                                EnumC6468o4 enumC6468o5 = EnumC6468o4.Expanded;
                                G g11 = g10;
                                if (enumC6468o4 == enumC6468o5 && c6461n9.f79432d.e().f(EnumC6468o4.PartiallyExpanded)) {
                                    C1699g.c(g11, null, null, new C6535y2(c1231c, null), 3);
                                    C1699g.c(g11, null, null, new C6542z2(c6461n9, null), 3);
                                } else {
                                    C1699g.c(g11, null, null, new A2(c6461n9, null), 3).G(new a(1, aVar));
                                }
                                return Unit.f62964a;
                            }
                        };
                        c6994qI.t(objA6);
                    }
                    p308oi.a aVar5 = (p308oi.a) objA6;
                    C6461n4 c6461n9 = c6461n5;
                    i33 = i24;
                    i34 = i32;
                    long j113 = jB;
                    p pVar8 = pVar5;
                    c6994q2 = c6994qI;
                    long j114 = j16;
                    long j115 = jB2;
                    B2 b12 = new B2(j115, aVar2, c6461n9, o13, c1231c, g10, lVar2, iVar2, f15, z13, f0Var3, j114, j113, f14, pVar8, c6528x6, hVar);
                    c6461n6 = c6461n9;
                    S2.a(aVar5, j113, o13, c1231c, H0.i.c(1010026864, true, b12, c6994q2), c6994q2, 29056);
                    if (c6461n6.f79432d.e().f(EnumC6468o4.Expanded)) {
                        c6994q2.P(748459762);
                        if (i34 <= 256) {
                        }
                        objA7 = c6994q2.A();
                        if (z18) {
                            objA7 = new C2(c6461n6, null);
                            c6994q2.t(objA7);
                        } else {
                            objA7 = new C2(c6461n6, null);
                            c6994q2.t(objA7);
                        }
                        V.g(c6461n6, (p) objA7, c6994q2);
                        c6994q2.Y(false);
                    } else {
                        c6994q2.P(748521266);
                        c6994q2.Y(false);
                    }
                    o11 = o13;
                    j13 = j114;
                    iVar3 = iVar2;
                    f12 = f15;
                    z12 = z13;
                    f0Var2 = f0Var3;
                    j15 = j113;
                    f13 = f14;
                    pVar3 = pVar8;
                    c6528x3 = c6528x6;
                    j14 = j115;
                    c6994q = c6994q2;
                } else {
                    C6994q c6994q3 = c6994qI;
                    c6994q3.I();
                    f12 = f10;
                    z12 = z10;
                    o11 = o10;
                    iVar3 = iVar2;
                    f0Var2 = f0VarB;
                    j13 = jE;
                    f13 = f11;
                    j14 = j12;
                    c6528x3 = c6528x2;
                    pVar3 = pVar2;
                    j15 = j11;
                    c6994q = c6994q3;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.w2
                        @Override // p308oi.p
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            int iM = o.m(i10 | 1);
                            int iM2 = o.m(i11);
                            h hVar2 = hVar;
                            int i45 = i12;
                            N2.a(aVar, iVar3, c6461n6, f12, z12, f0Var2, j13, j15, f13, j14, pVar3, c6528x3, o11, hVar2, (InterfaceC6988n) obj2, iM, iM2, i45);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i21 = 3078;
            pVar2 = pVar;
            i19 = i21;
            int i45 = i19 | BR.sidePadding;
            if ((i15 & 306783379) == 306783378) {
                z11 = i17;
            } else {
                z11 = i17;
            }
            if (c6994qI.s(i15 & 1, z11)) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i37 != 0) {
                        iVar2 = i.a.f14365a;
                    }
                    float f18 = A.f77937c;
                    if ((i12 & 32) != 0) {
                        A a14 = A.f77935a;
                        i15 &= -458753;
                        f0VarB = C6391d4.b(L.f84287b, c6994qI);
                    }
                    if ((i12 & 64) != 0) {
                        A a15 = A.f77935a;
                        jE = C6478q0.e(L.f84286a, c6994qI);
                        i15 &= -3670017;
                    }
                    jB = C6478q0.b(jE, c6994qI);
                    i22 = (-29360129) & i15;
                    float f19 = 0;
                    if ((i12 & 512) != 0) {
                        A a16 = A.f77935a;
                        jB2 = A.b(c6994qI);
                        i23 = (-1908408321) & i15;
                    } else {
                        jB2 = j12;
                        i23 = i22;
                    }
                    if (i18 != 0) {
                        pVar4 = C6484r0.f79668a;
                    } else {
                        pVar4 = pVar2;
                    }
                    C6528x2 c6528x7 = C6528x2.f79962a;
                    z13 = i17;
                    f14 = f19;
                    i24 = i23;
                    o12 = new O2(0);
                    f0 f0Var5 = f0VarB;
                    f15 = f18;
                    c6528x4 = c6528x7;
                    j16 = jE;
                    f0Var3 = f0Var5;
                } else {
                    if (i37 != 0) {
                        iVar2 = i.a.f14365a;
                    }
                    float f110 = A.f77937c;
                    if ((i12 & 32) != 0) {
                        A a17 = A.f77935a;
                        i15 &= -458753;
                        f0VarB = C6391d4.b(L.f84287b, c6994qI);
                    }
                    if ((i12 & 64) != 0) {
                        A a18 = A.f77935a;
                        jE = C6478q0.e(L.f84286a, c6994qI);
                        i15 &= -3670017;
                    }
                    jB = C6478q0.b(jE, c6994qI);
                    i22 = (-29360129) & i15;
                    float f111 = 0;
                    if ((i12 & 512) != 0) {
                        A a19 = A.f77935a;
                        jB2 = A.b(c6994qI);
                        i23 = (-1908408321) & i15;
                    } else {
                        jB2 = j12;
                        i23 = i22;
                    }
                    if (i18 != 0) {
                        pVar4 = C6484r0.f79668a;
                    } else {
                        pVar4 = pVar2;
                    }
                    C6528x2 c6528x8 = C6528x2.f79962a;
                    z13 = i17;
                    f14 = f111;
                    i24 = i23;
                    o12 = new O2(0);
                    f0 f0Var6 = f0VarB;
                    f15 = f110;
                    c6528x4 = c6528x8;
                    j16 = jE;
                    f0Var3 = f0Var6;
                }
                c6994qI.Z();
                A a110 = A.DefaultSpatial;
                objB = U2.b(a110, c6994qI);
                objB2 = U2.b(a110, c6994qI);
                C6528x2 c6528x9 = c6528x4;
                objB3 = U2.b(A.FastEffects, c6994qI);
                i25 = (i24 & 896) ^ BR.showDescription;
                O2 o14 = o12;
                z14 = (((((i25 > 256 || !c6994qI.O(c6461n6)) && (i24 & BR.showDescription) != 256) ? 0 : i17) | (c6994qI.C(objB2) ? 1 : 0)) == true ? 1 : 0) | (c6994qI.C(objB3) ? 1 : 0) | (c6994qI.C(objB) ? 1 : 0);
                objA = c6994qI.A();
                obj = InterfaceC6988n.a.f86081a;
                if (z14) {
                    objA = new com.apple.android.music.mli.i(c6461n4, objB2, objB3, objB, 1);
                    c6461n5 = c6461n4;
                    c6994qI.t(objA);
                } else {
                    objA = new com.apple.android.music.mli.i(c6461n4, objB2, objB3, objB, 1);
                    c6461n5 = c6461n4;
                    c6994qI.t(objA);
                }
                S s11 = V.f85954a;
                c6994qI.D((p308oi.a) objA);
                objA2 = c6994qI.A();
                if (objA2 == obj) {
                    objA2 = B0.f(c6994qI.p(), c6994qI);
                }
                g10 = (G) objA2;
                int i46 = (((i25 > 256 || !c6994qI.O(c6461n5)) && (i24 & BR.showDescription) != 256) ? 0 : i17) | (c6994qI.C(g10) ? 1 : 0);
                i26 = i24 & 14;
                if (i26 == 4) {
                    i27 = i17;
                } else {
                    i27 = 0;
                }
                i28 = i46 | i27;
                objA3 = c6994qI.A();
                if (i28 == 0) {
                    objA3 = new p308oi.a() { // from class: w0.u2
                        @Override // p308oi.a
                        public final Object invoke() {
                            C6461n4 c6461n10 = c6461n5;
                            if (c6461n10.f79432d.f82712d.invoke(EnumC6468o4.Hidden).booleanValue()) {
                                C1699g.c(g10, null, null, new D2(c6461n10, null), 3).G(new z(c6461n10, 2, aVar));
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA3);
                } else {
                    objA3 = new p308oi.a() { // from class: w0.u2
                        @Override // p308oi.a
                        public final Object invoke() {
                            C6461n4 c6461n10 = c6461n5;
                            if (c6461n10.f79432d.f82712d.invoke(EnumC6468o4.Hidden).booleanValue()) {
                                C1699g.c(g10, null, null, new D2(c6461n10, null), 3).G(new z(c6461n10, 2, aVar));
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA3);
                }
                p308oi.a aVar6 = (p308oi.a) objA3;
                boolean zC5 = c6994qI.C(g10);
                if (i25 > 256) {
                    pVar5 = pVar4;
                    if ((i24 & BR.showDescription) != 256) {
                        i29 = i17;
                    } else {
                        i29 = 0;
                    }
                } else {
                    pVar5 = pVar4;
                    if ((i24 & BR.showDescription) != 256) {
                        i29 = i17;
                    } else {
                        i29 = 0;
                    }
                }
                int i47 = (zC5 ? 1 : 0) | i29;
                if (i26 == 4) {
                    i30 = i17;
                } else {
                    i30 = 0;
                }
                i31 = i47 | i30;
                objA4 = c6994qI.A();
                if (i31 == 0) {
                    objA4 = new C3053w1(g10, c6461n5, aVar, i17);
                    c6994qI.t(objA4);
                } else {
                    objA4 = new C3053w1(g10, c6461n5, aVar, i17);
                    c6994qI.t(objA4);
                }
                l lVar3 = (l) objA4;
                objA5 = c6994qI.A();
                if (objA5 == obj) {
                    objA5 = C1235e.a(0.0f);
                    c6994qI.t(objA5);
                }
                c1231c = (C1231c) objA5;
                if (i25 > 256) {
                    i32 = i25;
                    if ((i24 & BR.showDescription) != 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                } else {
                    i32 = i25;
                    if ((i24 & BR.showDescription) != 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                }
                boolean zC6 = z15 | c6994qI.C(g10) | c6994qI.C(c1231c);
                if (i26 == 4) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                z17 = zC6 | z16;
                objA6 = c6994qI.A();
                if (z17) {
                    objA6 = new p308oi.a() { // from class: w0.v2
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p308oi.a
                        public final Object invoke() {
                            C6461n4 c6461n10 = c6461n5;
                            EnumC6468o4 enumC6468o4 = (EnumC6468o4) c6461n10.f79432d.f82715g.getValue();
                            EnumC6468o4 enumC6468o5 = EnumC6468o4.Expanded;
                            G g11 = g10;
                            if (enumC6468o4 == enumC6468o5 && c6461n10.f79432d.e().f(EnumC6468o4.PartiallyExpanded)) {
                                C1699g.c(g11, null, null, new C6535y2(c1231c, null), 3);
                                C1699g.c(g11, null, null, new C6542z2(c6461n10, null), 3);
                            } else {
                                C1699g.c(g11, null, null, new A2(c6461n10, null), 3).G(new a(1, aVar));
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA6);
                } else {
                    objA6 = new p308oi.a() { // from class: w0.v2
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p308oi.a
                        public final Object invoke() {
                            C6461n4 c6461n10 = c6461n5;
                            EnumC6468o4 enumC6468o4 = (EnumC6468o4) c6461n10.f79432d.f82715g.getValue();
                            EnumC6468o4 enumC6468o5 = EnumC6468o4.Expanded;
                            G g11 = g10;
                            if (enumC6468o4 == enumC6468o5 && c6461n10.f79432d.e().f(EnumC6468o4.PartiallyExpanded)) {
                                C1699g.c(g11, null, null, new C6535y2(c1231c, null), 3);
                                C1699g.c(g11, null, null, new C6542z2(c6461n10, null), 3);
                            } else {
                                C1699g.c(g11, null, null, new A2(c6461n10, null), 3).G(new a(1, aVar));
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA6);
                }
                p308oi.a aVar7 = (p308oi.a) objA6;
                C6461n4 c6461n10 = c6461n5;
                i33 = i24;
                i34 = i32;
                long j116 = jB;
                p pVar9 = pVar5;
                c6994q2 = c6994qI;
                long j117 = j16;
                long j118 = jB2;
                B2 b13 = new B2(j118, aVar6, c6461n10, o14, c1231c, g10, lVar3, iVar2, f15, z13, f0Var3, j117, j116, f14, pVar9, c6528x9, hVar);
                c6461n6 = c6461n10;
                S2.a(aVar7, j116, o14, c1231c, H0.i.c(1010026864, true, b13, c6994q2), c6994q2, 29056);
                if (c6461n6.f79432d.e().f(EnumC6468o4.Expanded)) {
                    c6994q2.P(748459762);
                    if (i34 <= 256) {
                    }
                    objA7 = c6994q2.A();
                    if (z18) {
                        objA7 = new C2(c6461n6, null);
                        c6994q2.t(objA7);
                    } else {
                        objA7 = new C2(c6461n6, null);
                        c6994q2.t(objA7);
                    }
                    V.g(c6461n6, (p) objA7, c6994q2);
                    c6994q2.Y(false);
                } else {
                    c6994q2.P(748521266);
                    c6994q2.Y(false);
                }
                o11 = o14;
                j13 = j117;
                iVar3 = iVar2;
                f12 = f15;
                z12 = z13;
                f0Var2 = f0Var3;
                j15 = j116;
                f13 = f14;
                pVar3 = pVar9;
                c6528x3 = c6528x9;
                j14 = j118;
                c6994q = c6994q2;
            } else {
                C6994q c6994q4 = c6994qI;
                c6994q4.I();
                f12 = f10;
                z12 = z10;
                o11 = o10;
                iVar3 = iVar2;
                f0Var2 = f0VarB;
                j13 = jE;
                f13 = f11;
                j14 = j12;
                c6528x3 = c6528x2;
                pVar3 = pVar2;
                j15 = j11;
                c6994q = c6994q4;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.w2
                    @Override // p308oi.p
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iM = o.m(i10 | 1);
                        int iM2 = o.m(i11);
                        h hVar2 = hVar;
                        int i48 = i12;
                        N2.a(aVar, iVar3, c6461n6, f12, z12, f0Var2, j13, j15, f13, j14, pVar3, c6528x3, o11, hVar2, (InterfaceC6988n) obj2, iM, iM2, i48);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= 48;
        iVar2 = iVar;
        if ((i10 & BR.showDescription) == 0) {
            if (c6994qI.O(c6461n6)) {
                i36 = 256;
            } else {
                i36 = 128;
            }
            i13 |= i36;
        }
        i14 = i13 | 27648;
        if ((196608 & i10) == 0) {
            if ((i12 & 32) == 0) {
                f0VarB = f0Var;
                if (c6994qI.O(f0VarB)) {
                    i35 = 131072;
                }
                i14 |= i35;
            } else {
                f0VarB = f0Var;
            }
            i35 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
            i14 |= i35;
        } else {
            f0VarB = f0Var;
        }
        if ((1572864 & i10) == 0) {
            if ((i12 & 64) == 0) {
                jE = j10;
                if (c6994qI.f(jE)) {
                }
                i14 |= i38;
            } else {
                jE = j10;
            }
            i14 |= i38;
        } else {
            jE = j10;
        }
        if ((i10 & 12582912) == 0) {
            i14 |= 4194304;
        }
        i15 = i14 | 100663296;
        if ((i10 & C.ENCODING_PCM_32BIT) == 0) {
            if ((i12 & 512) == 0) {
                i16 = 1;
                if (c6994qI.f(j12)) {
                }
                i15 |= i39;
            } else {
                i16 = 1;
            }
            i15 |= i39;
        } else {
            i16 = 1;
        }
        i17 = i16;
        i18 = i12 & 1024;
        if (i18 != 0) {
            pVar2 = pVar;
            if ((i11 & 6) == 0) {
                if (c6994qI.C(pVar2)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i21 = i11 | i20;
            } else {
                i19 = i11;
            }
            int i48 = i19 | BR.sidePadding;
            if ((i15 & 306783379) == 306783378) {
                z11 = i17;
            } else {
                z11 = i17;
            }
            if (c6994qI.s(i15 & 1, z11)) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i37 != 0) {
                        iVar2 = i.a.f14365a;
                    }
                    float f112 = A.f77937c;
                    if ((i12 & 32) != 0) {
                        A a111 = A.f77935a;
                        i15 &= -458753;
                        f0VarB = C6391d4.b(L.f84287b, c6994qI);
                    }
                    if ((i12 & 64) != 0) {
                        A a112 = A.f77935a;
                        jE = C6478q0.e(L.f84286a, c6994qI);
                        i15 &= -3670017;
                    }
                    jB = C6478q0.b(jE, c6994qI);
                    i22 = (-29360129) & i15;
                    float f113 = 0;
                    if ((i12 & 512) != 0) {
                        A a113 = A.f77935a;
                        jB2 = A.b(c6994qI);
                        i23 = (-1908408321) & i15;
                    } else {
                        jB2 = j12;
                        i23 = i22;
                    }
                    if (i18 != 0) {
                        pVar4 = C6484r0.f79668a;
                    } else {
                        pVar4 = pVar2;
                    }
                    C6528x2 c6528x10 = C6528x2.f79962a;
                    z13 = i17;
                    f14 = f113;
                    i24 = i23;
                    o12 = new O2(0);
                    f0 f0Var7 = f0VarB;
                    f15 = f112;
                    c6528x4 = c6528x10;
                    j16 = jE;
                    f0Var3 = f0Var7;
                } else {
                    if (i37 != 0) {
                        iVar2 = i.a.f14365a;
                    }
                    float f114 = A.f77937c;
                    if ((i12 & 32) != 0) {
                        A a114 = A.f77935a;
                        i15 &= -458753;
                        f0VarB = C6391d4.b(L.f84287b, c6994qI);
                    }
                    if ((i12 & 64) != 0) {
                        A a115 = A.f77935a;
                        jE = C6478q0.e(L.f84286a, c6994qI);
                        i15 &= -3670017;
                    }
                    jB = C6478q0.b(jE, c6994qI);
                    i22 = (-29360129) & i15;
                    float f115 = 0;
                    if ((i12 & 512) != 0) {
                        A a116 = A.f77935a;
                        jB2 = A.b(c6994qI);
                        i23 = (-1908408321) & i15;
                    } else {
                        jB2 = j12;
                        i23 = i22;
                    }
                    if (i18 != 0) {
                        pVar4 = C6484r0.f79668a;
                    } else {
                        pVar4 = pVar2;
                    }
                    C6528x2 c6528x11 = C6528x2.f79962a;
                    z13 = i17;
                    f14 = f115;
                    i24 = i23;
                    o12 = new O2(0);
                    f0 f0Var8 = f0VarB;
                    f15 = f114;
                    c6528x4 = c6528x11;
                    j16 = jE;
                    f0Var3 = f0Var8;
                }
                c6994qI.Z();
                A a117 = A.DefaultSpatial;
                objB = U2.b(a117, c6994qI);
                objB2 = U2.b(a117, c6994qI);
                C6528x2 c6528x12 = c6528x4;
                objB3 = U2.b(A.FastEffects, c6994qI);
                i25 = (i24 & 896) ^ BR.showDescription;
                O2 o15 = o12;
                z14 = (((((i25 > 256 || !c6994qI.O(c6461n6)) && (i24 & BR.showDescription) != 256) ? 0 : i17) | (c6994qI.C(objB2) ? 1 : 0)) == true ? 1 : 0) | (c6994qI.C(objB3) ? 1 : 0) | (c6994qI.C(objB) ? 1 : 0);
                objA = c6994qI.A();
                obj = InterfaceC6988n.a.f86081a;
                if (z14) {
                    objA = new com.apple.android.music.mli.i(c6461n4, objB2, objB3, objB, 1);
                    c6461n5 = c6461n4;
                    c6994qI.t(objA);
                } else {
                    objA = new com.apple.android.music.mli.i(c6461n4, objB2, objB3, objB, 1);
                    c6461n5 = c6461n4;
                    c6994qI.t(objA);
                }
                S s12 = V.f85954a;
                c6994qI.D((p308oi.a) objA);
                objA2 = c6994qI.A();
                if (objA2 == obj) {
                    objA2 = B0.f(c6994qI.p(), c6994qI);
                }
                g10 = (G) objA2;
                int i49 = (((i25 > 256 || !c6994qI.O(c6461n5)) && (i24 & BR.showDescription) != 256) ? 0 : i17) | (c6994qI.C(g10) ? 1 : 0);
                i26 = i24 & 14;
                if (i26 == 4) {
                    i27 = i17;
                } else {
                    i27 = 0;
                }
                i28 = i49 | i27;
                objA3 = c6994qI.A();
                if (i28 == 0) {
                    objA3 = new p308oi.a() { // from class: w0.u2
                        @Override // p308oi.a
                        public final Object invoke() {
                            C6461n4 c6461n11 = c6461n5;
                            if (c6461n11.f79432d.f82712d.invoke(EnumC6468o4.Hidden).booleanValue()) {
                                C1699g.c(g10, null, null, new D2(c6461n11, null), 3).G(new z(c6461n11, 2, aVar));
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA3);
                } else {
                    objA3 = new p308oi.a() { // from class: w0.u2
                        @Override // p308oi.a
                        public final Object invoke() {
                            C6461n4 c6461n11 = c6461n5;
                            if (c6461n11.f79432d.f82712d.invoke(EnumC6468o4.Hidden).booleanValue()) {
                                C1699g.c(g10, null, null, new D2(c6461n11, null), 3).G(new z(c6461n11, 2, aVar));
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA3);
                }
                p308oi.a aVar8 = (p308oi.a) objA3;
                boolean zC7 = c6994qI.C(g10);
                if (i25 > 256) {
                    pVar5 = pVar4;
                    if ((i24 & BR.showDescription) != 256) {
                        i29 = i17;
                    } else {
                        i29 = 0;
                    }
                } else {
                    pVar5 = pVar4;
                    if ((i24 & BR.showDescription) != 256) {
                        i29 = i17;
                    } else {
                        i29 = 0;
                    }
                }
                int i410 = (zC7 ? 1 : 0) | i29;
                if (i26 == 4) {
                    i30 = i17;
                } else {
                    i30 = 0;
                }
                i31 = i410 | i30;
                objA4 = c6994qI.A();
                if (i31 == 0) {
                    objA4 = new C3053w1(g10, c6461n5, aVar, i17);
                    c6994qI.t(objA4);
                } else {
                    objA4 = new C3053w1(g10, c6461n5, aVar, i17);
                    c6994qI.t(objA4);
                }
                l lVar4 = (l) objA4;
                objA5 = c6994qI.A();
                if (objA5 == obj) {
                    objA5 = C1235e.a(0.0f);
                    c6994qI.t(objA5);
                }
                c1231c = (C1231c) objA5;
                if (i25 > 256) {
                    i32 = i25;
                    if ((i24 & BR.showDescription) != 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                } else {
                    i32 = i25;
                    if ((i24 & BR.showDescription) != 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                }
                boolean zC8 = z15 | c6994qI.C(g10) | c6994qI.C(c1231c);
                if (i26 == 4) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                z17 = zC8 | z16;
                objA6 = c6994qI.A();
                if (z17) {
                    objA6 = new p308oi.a() { // from class: w0.v2
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p308oi.a
                        public final Object invoke() {
                            C6461n4 c6461n11 = c6461n5;
                            EnumC6468o4 enumC6468o4 = (EnumC6468o4) c6461n11.f79432d.f82715g.getValue();
                            EnumC6468o4 enumC6468o5 = EnumC6468o4.Expanded;
                            G g11 = g10;
                            if (enumC6468o4 == enumC6468o5 && c6461n11.f79432d.e().f(EnumC6468o4.PartiallyExpanded)) {
                                C1699g.c(g11, null, null, new C6535y2(c1231c, null), 3);
                                C1699g.c(g11, null, null, new C6542z2(c6461n11, null), 3);
                            } else {
                                C1699g.c(g11, null, null, new A2(c6461n11, null), 3).G(new a(1, aVar));
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA6);
                } else {
                    objA6 = new p308oi.a() { // from class: w0.v2
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p308oi.a
                        public final Object invoke() {
                            C6461n4 c6461n11 = c6461n5;
                            EnumC6468o4 enumC6468o4 = (EnumC6468o4) c6461n11.f79432d.f82715g.getValue();
                            EnumC6468o4 enumC6468o5 = EnumC6468o4.Expanded;
                            G g11 = g10;
                            if (enumC6468o4 == enumC6468o5 && c6461n11.f79432d.e().f(EnumC6468o4.PartiallyExpanded)) {
                                C1699g.c(g11, null, null, new C6535y2(c1231c, null), 3);
                                C1699g.c(g11, null, null, new C6542z2(c6461n11, null), 3);
                            } else {
                                C1699g.c(g11, null, null, new A2(c6461n11, null), 3).G(new a(1, aVar));
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA6);
                }
                p308oi.a aVar9 = (p308oi.a) objA6;
                C6461n4 c6461n11 = c6461n5;
                i33 = i24;
                i34 = i32;
                long j119 = jB;
                p pVar10 = pVar5;
                c6994q2 = c6994qI;
                long j1110 = j16;
                long j1111 = jB2;
                B2 b14 = new B2(j1111, aVar8, c6461n11, o15, c1231c, g10, lVar4, iVar2, f15, z13, f0Var3, j1110, j119, f14, pVar10, c6528x12, hVar);
                c6461n6 = c6461n11;
                S2.a(aVar9, j119, o15, c1231c, H0.i.c(1010026864, true, b14, c6994q2), c6994q2, 29056);
                if (c6461n6.f79432d.e().f(EnumC6468o4.Expanded)) {
                    c6994q2.P(748459762);
                    if (i34 <= 256) {
                    }
                    objA7 = c6994q2.A();
                    if (z18) {
                        objA7 = new C2(c6461n6, null);
                        c6994q2.t(objA7);
                    } else {
                        objA7 = new C2(c6461n6, null);
                        c6994q2.t(objA7);
                    }
                    V.g(c6461n6, (p) objA7, c6994q2);
                    c6994q2.Y(false);
                } else {
                    c6994q2.P(748521266);
                    c6994q2.Y(false);
                }
                o11 = o15;
                j13 = j1110;
                iVar3 = iVar2;
                f12 = f15;
                z12 = z13;
                f0Var2 = f0Var3;
                j15 = j119;
                f13 = f14;
                pVar3 = pVar10;
                c6528x3 = c6528x12;
                j14 = j1111;
                c6994q = c6994q2;
            } else {
                C6994q c6994q5 = c6994qI;
                c6994q5.I();
                f12 = f10;
                z12 = z10;
                o11 = o10;
                iVar3 = iVar2;
                f0Var2 = f0VarB;
                j13 = jE;
                f13 = f11;
                j14 = j12;
                c6528x3 = c6528x2;
                pVar3 = pVar2;
                j15 = j11;
                c6994q = c6994q5;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.w2
                    @Override // p308oi.p
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iM = o.m(i10 | 1);
                        int iM2 = o.m(i11);
                        h hVar2 = hVar;
                        int i411 = i12;
                        N2.a(aVar, iVar3, c6461n6, f12, z12, f0Var2, j13, j15, f13, j14, pVar3, c6528x3, o11, hVar2, (InterfaceC6988n) obj2, iM, iM2, i411);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i21 = 3078;
        pVar2 = pVar;
        i19 = i21;
        int i411 = i19 | BR.sidePadding;
        if ((i15 & 306783379) == 306783378) {
            z11 = i17;
        } else {
            z11 = i17;
        }
        if (c6994qI.s(i15 & 1, z11)) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i37 != 0) {
                    iVar2 = i.a.f14365a;
                }
                float f116 = A.f77937c;
                if ((i12 & 32) != 0) {
                    A a118 = A.f77935a;
                    i15 &= -458753;
                    f0VarB = C6391d4.b(L.f84287b, c6994qI);
                }
                if ((i12 & 64) != 0) {
                    A a119 = A.f77935a;
                    jE = C6478q0.e(L.f84286a, c6994qI);
                    i15 &= -3670017;
                }
                jB = C6478q0.b(jE, c6994qI);
                i22 = (-29360129) & i15;
                float f117 = 0;
                if ((i12 & 512) != 0) {
                    A a1110 = A.f77935a;
                    jB2 = A.b(c6994qI);
                    i23 = (-1908408321) & i15;
                } else {
                    jB2 = j12;
                    i23 = i22;
                }
                if (i18 != 0) {
                    pVar4 = C6484r0.f79668a;
                } else {
                    pVar4 = pVar2;
                }
                C6528x2 c6528x13 = C6528x2.f79962a;
                z13 = i17;
                f14 = f117;
                i24 = i23;
                o12 = new O2(0);
                f0 f0Var9 = f0VarB;
                f15 = f116;
                c6528x4 = c6528x13;
                j16 = jE;
                f0Var3 = f0Var9;
            } else {
                if (i37 != 0) {
                    iVar2 = i.a.f14365a;
                }
                float f118 = A.f77937c;
                if ((i12 & 32) != 0) {
                    A a1111 = A.f77935a;
                    i15 &= -458753;
                    f0VarB = C6391d4.b(L.f84287b, c6994qI);
                }
                if ((i12 & 64) != 0) {
                    A a1112 = A.f77935a;
                    jE = C6478q0.e(L.f84286a, c6994qI);
                    i15 &= -3670017;
                }
                jB = C6478q0.b(jE, c6994qI);
                i22 = (-29360129) & i15;
                float f119 = 0;
                if ((i12 & 512) != 0) {
                    A a1113 = A.f77935a;
                    jB2 = A.b(c6994qI);
                    i23 = (-1908408321) & i15;
                } else {
                    jB2 = j12;
                    i23 = i22;
                }
                if (i18 != 0) {
                    pVar4 = C6484r0.f79668a;
                } else {
                    pVar4 = pVar2;
                }
                C6528x2 c6528x14 = C6528x2.f79962a;
                z13 = i17;
                f14 = f119;
                i24 = i23;
                o12 = new O2(0);
                f0 f0Var10 = f0VarB;
                f15 = f118;
                c6528x4 = c6528x14;
                j16 = jE;
                f0Var3 = f0Var10;
            }
            c6994qI.Z();
            A a1114 = A.DefaultSpatial;
            objB = U2.b(a1114, c6994qI);
            objB2 = U2.b(a1114, c6994qI);
            C6528x2 c6528x15 = c6528x4;
            objB3 = U2.b(A.FastEffects, c6994qI);
            i25 = (i24 & 896) ^ BR.showDescription;
            O2 o16 = o12;
            z14 = (((((i25 > 256 || !c6994qI.O(c6461n6)) && (i24 & BR.showDescription) != 256) ? 0 : i17) | (c6994qI.C(objB2) ? 1 : 0)) == true ? 1 : 0) | (c6994qI.C(objB3) ? 1 : 0) | (c6994qI.C(objB) ? 1 : 0);
            objA = c6994qI.A();
            obj = InterfaceC6988n.a.f86081a;
            if (z14) {
                objA = new com.apple.android.music.mli.i(c6461n4, objB2, objB3, objB, 1);
                c6461n5 = c6461n4;
                c6994qI.t(objA);
            } else {
                objA = new com.apple.android.music.mli.i(c6461n4, objB2, objB3, objB, 1);
                c6461n5 = c6461n4;
                c6994qI.t(objA);
            }
            S s13 = V.f85954a;
            c6994qI.D((p308oi.a) objA);
            objA2 = c6994qI.A();
            if (objA2 == obj) {
                objA2 = B0.f(c6994qI.p(), c6994qI);
            }
            g10 = (G) objA2;
            int i412 = (((i25 > 256 || !c6994qI.O(c6461n5)) && (i24 & BR.showDescription) != 256) ? 0 : i17) | (c6994qI.C(g10) ? 1 : 0);
            i26 = i24 & 14;
            if (i26 == 4) {
                i27 = i17;
            } else {
                i27 = 0;
            }
            i28 = i412 | i27;
            objA3 = c6994qI.A();
            if (i28 == 0) {
                objA3 = new p308oi.a() { // from class: w0.u2
                    @Override // p308oi.a
                    public final Object invoke() {
                        C6461n4 c6461n12 = c6461n5;
                        if (c6461n12.f79432d.f82712d.invoke(EnumC6468o4.Hidden).booleanValue()) {
                            C1699g.c(g10, null, null, new D2(c6461n12, null), 3).G(new z(c6461n12, 2, aVar));
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA3);
            } else {
                objA3 = new p308oi.a() { // from class: w0.u2
                    @Override // p308oi.a
                    public final Object invoke() {
                        C6461n4 c6461n12 = c6461n5;
                        if (c6461n12.f79432d.f82712d.invoke(EnumC6468o4.Hidden).booleanValue()) {
                            C1699g.c(g10, null, null, new D2(c6461n12, null), 3).G(new z(c6461n12, 2, aVar));
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA3);
            }
            p308oi.a aVar10 = (p308oi.a) objA3;
            boolean zC9 = c6994qI.C(g10);
            if (i25 > 256) {
                pVar5 = pVar4;
                if ((i24 & BR.showDescription) != 256) {
                    i29 = i17;
                } else {
                    i29 = 0;
                }
            } else {
                pVar5 = pVar4;
                if ((i24 & BR.showDescription) != 256) {
                    i29 = i17;
                } else {
                    i29 = 0;
                }
            }
            int i413 = (zC9 ? 1 : 0) | i29;
            if (i26 == 4) {
                i30 = i17;
            } else {
                i30 = 0;
            }
            i31 = i413 | i30;
            objA4 = c6994qI.A();
            if (i31 == 0) {
                objA4 = new C3053w1(g10, c6461n5, aVar, i17);
                c6994qI.t(objA4);
            } else {
                objA4 = new C3053w1(g10, c6461n5, aVar, i17);
                c6994qI.t(objA4);
            }
            l lVar5 = (l) objA4;
            objA5 = c6994qI.A();
            if (objA5 == obj) {
                objA5 = C1235e.a(0.0f);
                c6994qI.t(objA5);
            }
            c1231c = (C1231c) objA5;
            if (i25 > 256) {
                i32 = i25;
                if ((i24 & BR.showDescription) != 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
            } else {
                i32 = i25;
                if ((i24 & BR.showDescription) != 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
            }
            boolean zC10 = z15 | c6994qI.C(g10) | c6994qI.C(c1231c);
            if (i26 == 4) {
                z16 = true;
            } else {
                z16 = false;
            }
            z17 = zC10 | z16;
            objA6 = c6994qI.A();
            if (z17) {
                objA6 = new p308oi.a() { // from class: w0.v2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.a
                    public final Object invoke() {
                        C6461n4 c6461n12 = c6461n5;
                        EnumC6468o4 enumC6468o4 = (EnumC6468o4) c6461n12.f79432d.f82715g.getValue();
                        EnumC6468o4 enumC6468o5 = EnumC6468o4.Expanded;
                        G g11 = g10;
                        if (enumC6468o4 == enumC6468o5 && c6461n12.f79432d.e().f(EnumC6468o4.PartiallyExpanded)) {
                            C1699g.c(g11, null, null, new C6535y2(c1231c, null), 3);
                            C1699g.c(g11, null, null, new C6542z2(c6461n12, null), 3);
                        } else {
                            C1699g.c(g11, null, null, new A2(c6461n12, null), 3).G(new a(1, aVar));
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA6);
            } else {
                objA6 = new p308oi.a() { // from class: w0.v2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.a
                    public final Object invoke() {
                        C6461n4 c6461n12 = c6461n5;
                        EnumC6468o4 enumC6468o4 = (EnumC6468o4) c6461n12.f79432d.f82715g.getValue();
                        EnumC6468o4 enumC6468o5 = EnumC6468o4.Expanded;
                        G g11 = g10;
                        if (enumC6468o4 == enumC6468o5 && c6461n12.f79432d.e().f(EnumC6468o4.PartiallyExpanded)) {
                            C1699g.c(g11, null, null, new C6535y2(c1231c, null), 3);
                            C1699g.c(g11, null, null, new C6542z2(c6461n12, null), 3);
                        } else {
                            C1699g.c(g11, null, null, new A2(c6461n12, null), 3).G(new a(1, aVar));
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA6);
            }
            p308oi.a aVar11 = (p308oi.a) objA6;
            C6461n4 c6461n12 = c6461n5;
            i33 = i24;
            i34 = i32;
            long j1112 = jB;
            p pVar11 = pVar5;
            c6994q2 = c6994qI;
            long j1113 = j16;
            long j1114 = jB2;
            B2 b15 = new B2(j1114, aVar10, c6461n12, o16, c1231c, g10, lVar5, iVar2, f15, z13, f0Var3, j1113, j1112, f14, pVar11, c6528x15, hVar);
            c6461n6 = c6461n12;
            S2.a(aVar11, j1112, o16, c1231c, H0.i.c(1010026864, true, b15, c6994q2), c6994q2, 29056);
            if (c6461n6.f79432d.e().f(EnumC6468o4.Expanded)) {
                c6994q2.P(748459762);
                if (i34 <= 256) {
                }
                objA7 = c6994q2.A();
                if (z18) {
                    objA7 = new C2(c6461n6, null);
                    c6994q2.t(objA7);
                } else {
                    objA7 = new C2(c6461n6, null);
                    c6994q2.t(objA7);
                }
                V.g(c6461n6, (p) objA7, c6994q2);
                c6994q2.Y(false);
            } else {
                c6994q2.P(748521266);
                c6994q2.Y(false);
            }
            o11 = o16;
            j13 = j1113;
            iVar3 = iVar2;
            f12 = f15;
            z12 = z13;
            f0Var2 = f0Var3;
            j15 = j1112;
            f13 = f14;
            pVar3 = pVar11;
            c6528x3 = c6528x15;
            j14 = j1114;
            c6994q = c6994q2;
        } else {
            C6994q c6994q6 = c6994qI;
            c6994q6.I();
            f12 = f10;
            z12 = z10;
            o11 = o10;
            iVar3 = iVar2;
            f0Var2 = f0VarB;
            j13 = jE;
            f13 = f11;
            j14 = j12;
            c6528x3 = c6528x2;
            pVar3 = pVar2;
            j15 = j11;
            c6994q = c6994q6;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.w2
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = o.m(i10 | 1);
                    int iM2 = o.m(i11);
                    h hVar2 = hVar;
                    int i414 = i12;
                    N2.a(aVar, iVar3, c6461n6, f12, z12, f0Var2, j13, j15, f13, j14, pVar3, c6528x3, o11, hVar2, (InterfaceC6988n) obj2, iM, iM2, i414);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final C1231c c1231c, final G g10, final p308oi.a aVar, final l lVar, final i iVar, final C6461n4 c6461n4, final float f10, final boolean z10, final f0 f0Var, final long j10, final long j11, final float f11, final p pVar, final p pVar2, final h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        C2086q c2086q = C2086q.f18836a;
        C6994q c6994qI = interfaceC6988n.i(-37400432);
        int i11 = i10 | (c6994qI.C(c1231c) ? 32 : 16) | (c6994qI.C(g10) ? 256 : 128);
        boolean zC = c6994qI.C(aVar);
        int i12 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        int i13 = i11 | (zC ? 2048 : 1024);
        boolean zC2 = c6994qI.C(lVar);
        int i14 = C.ROLE_FLAG_EASY_TO_READ;
        int i15 = i13 | (zC2 ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : 8192);
        boolean zO = c6994qI.O(iVar);
        int i16 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
        int i17 = i15 | (zO ? 131072 : 65536) | (c6994qI.O(c6461n4) ? 1048576 : 524288) | (c6994qI.d(f10) ? 8388608 : 4194304) | (c6994qI.c(z10) ? 67108864 : 33554432) | (c6994qI.O(f0Var) ? 536870912 : 268435456);
        int i18 = (c6994qI.f(j10) ? 4 : 2) | (c6994qI.f(j11) ? 32 : 16) | (c6994qI.d(f11) ? 256 : 128);
        if (!c6994qI.C(pVar)) {
            i12 = 1024;
        }
        int i19 = i18 | i12;
        if (c6994qI.C(pVar2)) {
            i14 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        }
        int i20 = i19 | i14;
        if (c6994qI.C(hVar)) {
            i16 = 131072;
        }
        int i21 = i20 | i16;
        if (c6994qI.s(i17 & 1, ((i17 & 306783379) == 306783378 && (i21 & 74899) == 74898) ? false : true)) {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            String strL = B3.h.l(c6994qI, R.string.m3c_bottom_sheet_pane_title);
            i iVarE = C2062f1.e(C2062f1.t(c2086q.a(iVar, c.a.f14340b), 0.0f, f10, 1), 1.0f);
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            i iVarA = i.a.f14365a;
            if (z10) {
                c6994qI.P(-1582035383);
                boolean z11 = (((i17 & 3670016) ^ 1572864) > 1048576 && c6994qI.O(c6461n4)) || (i17 & 1572864) == 1048576;
                Object objA = c6994qI.A();
                if (z11 || objA == c0912a) {
                    D0 d10 = D0.Vertical;
                    float f12 = C6440k4.f79331a;
                    objA = new C6419h4(c6461n4, lVar, d10);
                    c6994qI.t(objA);
                }
                iVarA = f.a(iVarA, (p154h1.a) objA, null);
                c6994qI.Y(false);
            } else {
                c6994qI.P(-1582020872);
                c6994qI.Y(false);
            }
            i iVarD1 = iVarE.d1(iVarA);
            C6752v<EnumC6468o4> c6752v = c6461n4.f79432d;
            D0 d11 = D0.Vertical;
            int i22 = (i17 & 3670016) ^ 1572864;
            boolean z12 = (i22 > 1048576 && c6994qI.O(c6461n4)) || (i17 & 1572864) == 1048576;
            Object objA2 = c6994qI.A();
            if (z12 || objA2 == c0912a) {
                objA2 = new J(c6461n4, 1);
                c6994qI.t(objA2);
            }
            i iVarB = C6745n.b(iVarD1, c6752v, d11, (p) objA2);
            C6751u c6751u = c6461n4.f79432d.f82714f;
            boolean z13 = z10 && c6461n4.d();
            boolean z14 = c6461n4.f79432d.l.getValue() != 0;
            boolean z15 = (i17 & 57344) == 16384;
            Object objA3 = c6994qI.A();
            if (z15 || objA3 == c0912a) {
                objA3 = new F2(lVar, null);
                c6994qI.t(objA3);
            }
            i iVarA2 = C1737a0.a(iVarB, c6751u, d11, z13, null, z14, (q) objA3, false, BR.hideDescription);
            boolean zO2 = c6994qI.O(strL);
            Object objA4 = c6994qI.A();
            if (zO2 || objA4 == c0912a) {
                objA4 = new C2655n(strL, 13);
                c6994qI.t(objA4);
            }
            i iVarB2 = v.b(iVarA2, false, (l) objA4);
            int iA = (int) c6461n4.f79432d.f82718j.a();
            if (iA < 0) {
                iA = 0;
            }
            i iVarA3 = y1.a(iVarB2, new S.L(iA));
            boolean z16 = ((i22 > 1048576 && c6994qI.O(c6461n4)) || (i17 & 1572864) == 1048576) | ((i17 & 112) == 32 || c6994qI.C(c1231c));
            Object objA5 = c6994qI.A();
            if (z16 || objA5 == c0912a) {
                objA5 = new C2660t(c6461n4, 5, c1231c);
                c6994qI.t(objA5);
            }
            int i23 = i21 << 6;
            int i24 = ((i17 >> 24) & 112) | 12582912 | (i23 & 896) | (i23 & 7168) | (i23 & 57344);
            c6994q = c6994qI;
            C6455m5.a(V0.L.a(V0.L.a(iVarA3, (l) objA5), new C2263p5(c6461n4, 7)), f0Var, j10, j11, f11, 0.0f, null, H0.i.c(728743275, true, new M2(pVar2, c1231c, c6461n4, pVar, hVar, aVar, g10, z10), c6994qI), c6994q, i24, 96);
        } else {
            c6994q = c6994qI;
            c6994q.I();
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(g10, aVar, lVar, iVar, c6461n4, f10, z10, f0Var, j10, j11, f11, pVar, pVar2, hVar, i10) { // from class: w0.s2

                /* JADX INFO: renamed from: H, reason: collision with root package name */
                public final /* synthetic */ p f79715H;

                /* JADX INFO: renamed from: L, reason: collision with root package name */
                public final /* synthetic */ h f79716L;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ G f79718b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f79719c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ l f79720d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ i f79721e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ C6461n4 f79722f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ float f79723g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ boolean f79724h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ f0 f79725j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ long f79726k;
                public final /* synthetic */ long l;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                public final /* synthetic */ float f79727x;

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                public final /* synthetic */ p f79728y;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(71);
                    h hVar2 = this.f79716L;
                    N2.b(this.f79717a, this.f79718b, this.f79719c, this.f79720d, this.f79721e, this.f79722f, this.f79723g, this.f79724h, this.f79725j, this.f79726k, this.l, this.f79727x, this.f79728y, this.f79715H, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final long j10, final p308oi.a<Unit> aVar, final boolean z10, final boolean z11, InterfaceC6988n interfaceC6988n, final int i10) {
        i iVarB;
        C6994q c6994qI = interfaceC6988n.i(-391613911);
        int i11 = i10 | (c6994qI.f(j10) ? 4 : 2) | (c6994qI.C(aVar) ? 32 : 16) | (c6994qI.c(z10) ? 256 : 128) | (c6994qI.c(z11) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if (!c6994qI.s(i11 & 1, (i11 & 1171) != 1170)) {
            c6994qI.I();
        } else if (j10 != 16) {
            c6994qI.P(-1438582326);
            final D1 d1B = C1239g.b(z10 ? 1.0f : 0.0f, U2.b(A.DefaultEffects, c6994qI), null, c6994qI, 0, 28);
            String strL = B3.h.l(c6994qI, R.string.close_sheet);
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            i.a aVar2 = i.a.f14365a;
            if (z11) {
                c6994qI.P(-1438283579);
                int i12 = i11 & 112;
                boolean z12 = i12 == 32;
                Object objA = c6994qI.A();
                if (z12 || objA == c0912a) {
                    objA = new a(aVar);
                    c6994qI.t(objA);
                }
                i iVarB2 = M.b(aVar2, aVar, (PointerInputEventHandler) objA);
                boolean zO = c6994qI.O(strL) | (i12 == 32);
                Object objA2 = c6994qI.A();
                if (zO || objA2 == c0912a) {
                    objA2 = new d(strL, 1, aVar);
                    c6994qI.t(objA2);
                }
                iVarB = v.b(iVarB2, true, (l) objA2);
                c6994qI.Y(false);
            } else {
                c6994qI.P(-1437857391);
                c6994qI.Y(false);
                iVarB = aVar2;
            }
            i iVarD1 = C2062f1.d(aVar2, 1.0f).d1(iVarB);
            boolean zO2 = c6994qI.O(d1B) | ((i11 & 14) == 4);
            Object objA3 = c6994qI.A();
            if (zO2 || objA3 == c0912a) {
                objA3 = new l() { // from class: w0.q2
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        e.u1((e) obj, j10, 0L, 0L, j.g(((Number) d1B.getValue()).floatValue(), 0.0f, 1.0f), 0, BR.drawableResId);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA3);
            }
            n.c(iVarD1, (l) objA3, c6994qI, 0);
            c6994qI.Y(false);
        } else {
            c6994qI.P(-1437676103);
            c6994qI.Y(false);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(j10, aVar, z10, z11, i10) { // from class: w0.r2

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ long f79673a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f79674b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f79675c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f79676d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    boolean z13 = this.f79675c;
                    boolean z14 = this.f79676d;
                    N2.c(this.f79673a, this.f79674b, z13, z14, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final float d(V0.M m10, float f10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (m10.c() >> 32));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (O1.q.m(0.0f, Math.min(m10.A1(f78429a), fIntBitsToFloat), f10) / fIntBitsToFloat);
    }

    public static final float e(V0.M m10, float f10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (m10.c() & 4294967295L));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (O1.q.m(0.0f, Math.min(m10.A1(f78430b), fIntBitsToFloat), f10) / fIntBitsToFloat);
    }

    public static final C6461n4 f(boolean z10, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        boolean z11 = true;
        final boolean z12 = (i11 & 1) != 0 ? false : z10;
        Object obj = InterfaceC6988n.a.f86081a;
        Object objA = interfaceC6988n.A();
        if (objA == obj) {
            objA = new Bc.a(10);
            interfaceC6988n.t(objA);
        }
        final l lVar = (l) objA;
        final EnumC6468o4 enumC6468o4 = EnumC6468o4.Hidden;
        int i12 = (i10 & 112) | (i10 & 14) | BR.showDescription;
        float f10 = C6440k4.f79331a;
        final float f11 = A.f77938d;
        final float f12 = A.f77939e;
        final O1.c cVar = (O1.c) interfaceC6988n.y(C5675o0.f67966h);
        boolean zO = interfaceC6988n.O(cVar) | interfaceC6988n.d(f11);
        Object objA2 = interfaceC6988n.A();
        if (zO || objA2 == obj) {
            objA2 = new p308oi.a() { // from class: w0.e4
                @Override // p308oi.a
                public final Object invoke() {
                    return Float.valueOf(cVar.A1(f11));
                }
            };
            interfaceC6988n.t(objA2);
        }
        final p308oi.a aVar = (p308oi.a) objA2;
        boolean zO2 = interfaceC6988n.O(cVar) | interfaceC6988n.d(f12);
        Object objA3 = interfaceC6988n.A();
        if (zO2 || objA3 == obj) {
            objA3 = new p308oi.a() { // from class: w0.f4
                @Override // p308oi.a
                public final Object invoke() {
                    return Float.valueOf(cVar.A1(f12));
                }
            };
            interfaceC6988n.t(objA3);
        }
        final p308oi.a aVar2 = (p308oi.a) objA3;
        Object[] objArr = {Boolean.valueOf(z12), lVar, Boolean.FALSE};
        u uVar = new u(new D(1, (byte) 0), new h0(z12, aVar, aVar2, lVar));
        boolean zO3 = ((((i12 & 14) ^ 6) > 4 && interfaceC6988n.c(z12)) || (i12 & 6) == 4) | interfaceC6988n.O(aVar) | interfaceC6988n.O(aVar2);
        if ((((i12 & 112) ^ 48) <= 32 || !interfaceC6988n.O(lVar)) && (i12 & 48) != 32) {
            z11 = false;
        }
        boolean zC = zO3 | z11 | interfaceC6988n.c(false);
        Object objA4 = interfaceC6988n.A();
        if (zC || objA4 == obj) {
            Object obj2 = new p308oi.a() { // from class: w0.g4
                @Override // p308oi.a
                public final Object invoke() {
                    return new C6461n4(z12, aVar, aVar2, enumC6468o4, lVar);
                }
            };
            interfaceC6988n.t(obj2);
            objA4 = obj2;
        }
        return (C6461n4) L0.d.b(objArr, uVar, (p308oi.a) objA4, interfaceC6988n, 0);
    }
}
