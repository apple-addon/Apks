package p446w0;

import Ei.N;
import I6.P;
import K.C1558s0;
import K.C1565w;
import M0.q;
import Nj.G;
import O.D0;
import O1.f;
import O1.h;
import O1.n;
import Q.c;
import Q.j;
import Q.k;
import Q.m;
import Qj.InterfaceC1833h;
import Qj.o0;
import S.C2062f1;
import V0.C2545k;
import V0.C2547m;
import V0.C2558y;
import V0.X;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p252m1.O;
import p308oi.l;
import p308oi.p;
import p486y0.EnumC6893m;
import p486y0.M;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: renamed from: w0.y4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6537y4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C6537y4 f79999a = new C6537y4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f80000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f80001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2545k f80002d;

    /* JADX INFO: renamed from: w0.y4$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.material3.SliderDefaults$Thumb$1$1", f = "Slider.kt", l = {1216}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f80003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ k f80004b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ q<j> f80005c;

        /* JADX INFO: renamed from: w0.y4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0860a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ q<j> f80006a;

            public C0860a(q<j> qVar) {
                this.f80006a = qVar;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                j jVar = (j) obj;
                boolean z10 = jVar instanceof m.b;
                q<j> qVar = this.f80006a;
                if (z10) {
                    qVar.add(jVar);
                } else if (jVar instanceof m.c) {
                    qVar.remove(((m.c) jVar).f15578a);
                } else if (jVar instanceof m.a) {
                    qVar.remove(((m.a) jVar).f15576a);
                } else if (jVar instanceof Q.b) {
                    qVar.add(jVar);
                } else if (jVar instanceof c) {
                    qVar.remove(((c) jVar).f15562a);
                } else if (jVar instanceof Q.a) {
                    qVar.remove(((Q.a) jVar).f15561a);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(k kVar, q<j> qVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f80004b = kVar;
            this.f80005c = qVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f80004b, this.f80005c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f80003a;
            if (i10 == 0) {
                r.b(obj);
                o0 o0VarC = this.f80004b.c();
                C0860a c0860a = new C0860a(this.f80005c);
                this.f80003a = 1;
                o0VarC.getClass();
                if (o0.l(o0VarC, c0860a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: w0.y4$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<X0.e, U0.c, C2558y, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f80007a = new b();

        @Override // p308oi.q
        public final Unit invoke(X0.e eVar, U0.c cVar, C2558y c2558y) {
            X0.e eVar2 = eVar;
            long j10 = cVar.f21743a;
            long j11 = c2558y.f23313a;
            C6537y4 c6537y4 = C6537y4.f79999a;
            X0.e.k1(eVar2, j11, eVar2.A1(C6537y4.f80001c) / 2.0f, j10, null, null, 0, 120);
            return Unit.f62964a;
        }
    }

    static {
        float f10 = M.f84305o;
        f80000b = f10;
        f80001c = f10;
        f80002d = C2547m.a();
    }

    public static C6488r4 d(InterfaceC6988n interfaceC6988n) {
        return g((C6464o0) interfaceC6988n.y(C6478q0.f79637a));
    }

    public static C6488r4 e(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, InterfaceC6988n interfaceC6988n, int i10) {
        long j20 = (i10 & 4) != 0 ? C2558y.f23311i : j12;
        long j21 = (i10 & 16) != 0 ? C2558y.f23311i : j14;
        long j22 = (i10 & 128) != 0 ? C2558y.f23311i : j17;
        long j23 = (i10 & 512) != 0 ? C2558y.f23311i : j19;
        C6488r4 c6488r4G = g((C6464o0) interfaceC6988n.y(C6478q0.f79637a));
        long j24 = j10 != 16 ? j10 : c6488r4G.f79685a;
        long j25 = j11 != 16 ? j11 : c6488r4G.f79686b;
        if (j20 == 16) {
            j20 = c6488r4G.f79687c;
        }
        long j26 = j13 != 16 ? j13 : c6488r4G.f79688d;
        if (j21 == r9) {
            j21 = c6488r4G.f79689e;
        }
        long j27 = j15 != r9 ? j15 : c6488r4G.f79690f;
        long j28 = j16 != r9 ? j16 : c6488r4G.f79691g;
        if (j22 == r9) {
            j22 = c6488r4G.f79692h;
        }
        long j29 = j18 != r9 ? j18 : c6488r4G.f79693i;
        if (j23 == 16) {
            j23 = c6488r4G.f79694j;
        }
        return new C6488r4(j24, j25, j20, j26, j21, j27, j28, j22, j29, j23);
    }

    public static void f(X0.e eVar, D0 d10, long j10, long j11, long j12, float f10, float f11) {
        U0.e eVarA;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L);
        if (d10 == D0.Vertical) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32));
            eVarA = N.a(L0.a.e(j10, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits2);
        } else {
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 >> 32));
            eVarA = N.a(L0.a.e(j10, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32)), jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits2, jFloatToRawIntBits);
        }
        C2545k c2545k = f80002d;
        c2545k.A(eVarA, X.a.CounterClockwise);
        X0.e.g0(eVar, c2545k, j12, 0.0f, null, 60);
        c2545k.t();
    }

    public static C6488r4 g(C6464o0 c6464o0) {
        C6488r4 c6488r4 = c6464o0.f79528i0;
        if (c6488r4 != null) {
            return c6488r4;
        }
        long jD = C6478q0.d(c6464o0, M.f84300i);
        EnumC6893m enumC6893m = M.f84293b;
        long jD2 = C6478q0.d(c6464o0, enumC6893m);
        EnumC6893m enumC6893m2 = M.f84303m;
        long jD3 = C6478q0.d(c6464o0, enumC6893m2);
        long jD4 = C6478q0.d(c6464o0, enumC6893m2);
        long jD5 = C6478q0.d(c6464o0, enumC6893m);
        long jA = F3.m.A(C2558y.b(C6478q0.d(c6464o0, M.f84296e), M.f84297f), c6464o0.f79537p);
        EnumC6893m enumC6893m3 = M.f84294c;
        long jD6 = C6478q0.d(c6464o0, enumC6893m3);
        float f10 = M.f84295d;
        long jB = C2558y.b(jD6, f10);
        EnumC6893m enumC6893m4 = M.f84298g;
        long jD7 = C6478q0.d(c6464o0, enumC6893m4);
        float f11 = M.f84299h;
        C6488r4 c6488r5 = new C6488r4(jD, jD2, jD3, jD4, jD5, jA, jB, C2558y.b(jD7, f11), C2558y.b(C6478q0.d(c6464o0, enumC6893m4), f11), C2558y.b(C6478q0.d(c6464o0, enumC6893m3), f10));
        c6464o0.f79528i0 = c6488r5;
        return c6488r5;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x0100  */
    /* JADX WARN: Code duplicated, block: B:84:0x010c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0117  */
    /* JADX WARN: Code duplicated, block: B:88:0x011a  */
    /* JADX WARN: Code duplicated, block: B:91:0x012e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0138  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    public final void a(final k kVar, O0.i iVar, C6488r4 c6488r4, boolean z10, long j10, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        O0.i iVar2;
        C6488r4 c6488r4D;
        int i13;
        int i14;
        boolean z11;
        int i15;
        int i16;
        int i17;
        long j11;
        int i18;
        boolean z12;
        final O0.i iVar3;
        final C6488r4 c6488r5;
        final boolean z13;
        final long j12;
        S0 s0A0;
        Object objA;
        InterfaceC6988n.a.C0912a c0912a;
        q qVar;
        boolean z14;
        Object objA2;
        long jA;
        long j13;
        C6994q c6994qI = interfaceC6988n.i(-290277409);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(kVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 == 0) {
            if ((i10 & 48) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 32 : 16;
            }
            if ((i11 & 4) == 0) {
                c6488r4D = c6488r4;
                int i20 = c6994qI.O(c6488r4D) ? 256 : 128;
                i13 = i12 | i20;
                i14 = i11 & 8;
                if (i14 != 0) {
                    i16 = i13 | 3072;
                    z11 = z10;
                } else {
                    z11 = z10;
                    if (c6994qI.c(z11)) {
                        i15 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i15 = 1024;
                    }
                    i16 = i13 | i15;
                }
                i17 = i11 & 16;
                if (i17 != 0) {
                    if ((i10 & 24576) == 0) {
                        j11 = j10;
                        if (c6994qI.f(j11)) {
                            i18 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i18 = C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i16 |= i18;
                    }
                    if ((74899 & i16) != 74898) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (c6994qI.s(i16 & 1, z12)) {
                        c6994qI.z0();
                        if ((i10 & 1) != 0 || c6994qI.g0()) {
                            if (i19 != 0) {
                                iVar2 = O0.i.a.f14365a;
                            }
                            if ((i11 & 4) != 0) {
                                i16 &= -897;
                                c6488r4D = d(c6994qI);
                            }
                            if (i14 != 0) {
                                z11 = true;
                            }
                            if (i17 != 0) {
                                j11 = D4.f78058c;
                            }
                        } else {
                            c6994qI.I();
                            if ((i11 & 4) != 0) {
                                i16 &= -897;
                            }
                        }
                        c6994qI.Z();
                        objA = c6994qI.A();
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (objA == c0912a) {
                            objA = new q();
                            c6994qI.t(objA);
                        }
                        qVar = (q) objA;
                        if ((i16 & 14) == 4) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        objA2 = c6994qI.A();
                        if (z14 || objA2 == c0912a) {
                            objA2 = new a(kVar, qVar, null);
                            c6994qI.t(objA2);
                        }
                        V.g(kVar, (p) objA2, c6994qI);
                        if (qVar.isEmpty()) {
                            jA = j11;
                        } else {
                            jA = h.a(h.c(j11) / 2, 0.0f, 2, j11);
                        }
                        O0.i iVarA = C1558s0.a(C2062f1.o(jA, iVar2), kVar);
                        if (z11) {
                            j13 = c6488r4D.f79685a;
                        } else {
                            j13 = c6488r4D.f79690f;
                        }
                        E1.M.c(C1565w.b(iVarA, j13, C6391d4.b(M.f84302k, c6994qI)), c6994qI);
                    } else {
                        c6994qI.I();
                    }
                    iVar3 = iVar2;
                    c6488r5 = c6488r4D;
                    z13 = z11;
                    j12 = j11;
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: w0.v4
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i10 | 1);
                                long j14 = j12;
                                this.f79877a.a(kVar, iVar3, c6488r5, z13, j14, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i16 |= 24576;
                j11 = j10;
                if ((74899 & i16) != 74898) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (c6994qI.s(i16 & 1, z12)) {
                    c6994qI.z0();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            iVar2 = O0.i.a.f14365a;
                        }
                        if ((i11 & 4) != 0) {
                            i16 &= -897;
                            c6488r4D = d(c6994qI);
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            j11 = D4.f78058c;
                        }
                    } else {
                        if (i19 != 0) {
                            iVar2 = O0.i.a.f14365a;
                        }
                        if ((i11 & 4) != 0) {
                            i16 &= -897;
                            c6488r4D = d(c6994qI);
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            j11 = D4.f78058c;
                        }
                    }
                    c6994qI.Z();
                    objA = c6994qI.A();
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (objA == c0912a) {
                        objA = new q();
                        c6994qI.t(objA);
                    }
                    qVar = (q) objA;
                    if ((i16 & 14) == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objA2 = c6994qI.A();
                    if (z14) {
                        objA2 = new a(kVar, qVar, null);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new a(kVar, qVar, null);
                        c6994qI.t(objA2);
                    }
                    V.g(kVar, (p) objA2, c6994qI);
                    if (qVar.isEmpty()) {
                        jA = h.a(h.c(j11) / 2, 0.0f, 2, j11);
                    } else {
                        jA = j11;
                    }
                    O0.i iVarA2 = C1558s0.a(C2062f1.o(jA, iVar2), kVar);
                    if (z11) {
                        j13 = c6488r4D.f79685a;
                    } else {
                        j13 = c6488r4D.f79690f;
                    }
                    E1.M.c(C1565w.b(iVarA2, j13, C6391d4.b(M.f84302k, c6994qI)), c6994qI);
                } else {
                    c6994qI.I();
                }
                iVar3 = iVar2;
                c6488r5 = c6488r4D;
                z13 = z11;
                j12 = j11;
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.v4
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i10 | 1);
                            long j14 = j12;
                            this.f79877a.a(kVar, iVar3, c6488r5, z13, j14, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            c6488r4D = c6488r4;
            i13 = i12 | i20;
            i14 = i11 & 8;
            if (i14 != 0) {
                i16 = i13 | 3072;
                z11 = z10;
            } else {
                z11 = z10;
                if (c6994qI.c(z11)) {
                    i15 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i15 = 1024;
                }
                i16 = i13 | i15;
            }
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    j11 = j10;
                    if (c6994qI.f(j11)) {
                        i18 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i16 |= i18;
                }
                if ((74899 & i16) != 74898) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (c6994qI.s(i16 & 1, z12)) {
                    c6994qI.z0();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            iVar2 = O0.i.a.f14365a;
                        }
                        if ((i11 & 4) != 0) {
                            i16 &= -897;
                            c6488r4D = d(c6994qI);
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            j11 = D4.f78058c;
                        }
                    } else {
                        if (i19 != 0) {
                            iVar2 = O0.i.a.f14365a;
                        }
                        if ((i11 & 4) != 0) {
                            i16 &= -897;
                            c6488r4D = d(c6994qI);
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            j11 = D4.f78058c;
                        }
                    }
                    c6994qI.Z();
                    objA = c6994qI.A();
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (objA == c0912a) {
                        objA = new q();
                        c6994qI.t(objA);
                    }
                    qVar = (q) objA;
                    if ((i16 & 14) == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objA2 = c6994qI.A();
                    if (z14) {
                        objA2 = new a(kVar, qVar, null);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new a(kVar, qVar, null);
                        c6994qI.t(objA2);
                    }
                    V.g(kVar, (p) objA2, c6994qI);
                    if (qVar.isEmpty()) {
                        jA = h.a(h.c(j11) / 2, 0.0f, 2, j11);
                    } else {
                        jA = j11;
                    }
                    O0.i iVarA3 = C1558s0.a(C2062f1.o(jA, iVar2), kVar);
                    if (z11) {
                        j13 = c6488r4D.f79685a;
                    } else {
                        j13 = c6488r4D.f79690f;
                    }
                    E1.M.c(C1565w.b(iVarA3, j13, C6391d4.b(M.f84302k, c6994qI)), c6994qI);
                } else {
                    c6994qI.I();
                }
                iVar3 = iVar2;
                c6488r5 = c6488r4D;
                z13 = z11;
                j12 = j11;
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.v4
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i10 | 1);
                            long j14 = j12;
                            this.f79877a.a(kVar, iVar3, c6488r5, z13, j14, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i16 |= 24576;
            j11 = j10;
            if ((74899 & i16) != 74898) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (c6994qI.s(i16 & 1, z12)) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    }
                    if ((i11 & 4) != 0) {
                        i16 &= -897;
                        c6488r4D = d(c6994qI);
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        j11 = D4.f78058c;
                    }
                } else {
                    if (i19 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    }
                    if ((i11 & 4) != 0) {
                        i16 &= -897;
                        c6488r4D = d(c6994qI);
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        j11 = D4.f78058c;
                    }
                }
                c6994qI.Z();
                objA = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = new q();
                    c6994qI.t(objA);
                }
                qVar = (q) objA;
                if ((i16 & 14) == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objA2 = c6994qI.A();
                if (z14) {
                    objA2 = new a(kVar, qVar, null);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new a(kVar, qVar, null);
                    c6994qI.t(objA2);
                }
                V.g(kVar, (p) objA2, c6994qI);
                if (qVar.isEmpty()) {
                    jA = h.a(h.c(j11) / 2, 0.0f, 2, j11);
                } else {
                    jA = j11;
                }
                O0.i iVarA4 = C1558s0.a(C2062f1.o(jA, iVar2), kVar);
                if (z11) {
                    j13 = c6488r4D.f79685a;
                } else {
                    j13 = c6488r4D.f79690f;
                }
                E1.M.c(C1565w.b(iVarA4, j13, C6391d4.b(M.f84302k, c6994qI)), c6994qI);
            } else {
                c6994qI.I();
            }
            iVar3 = iVar2;
            c6488r5 = c6488r4D;
            z13 = z11;
            j12 = j11;
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.v4
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        long j14 = j12;
                        this.f79877a.a(kVar, iVar3, c6488r5, z13, j14, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 48;
        iVar2 = iVar;
        if ((i11 & 4) == 0) {
            c6488r4D = c6488r4;
            if (c6994qI.O(c6488r4D)) {
            }
            i13 = i12 | i20;
            i14 = i11 & 8;
            if (i14 != 0) {
                i16 = i13 | 3072;
                z11 = z10;
            } else {
                z11 = z10;
                if (c6994qI.c(z11)) {
                    i15 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i15 = 1024;
                }
                i16 = i13 | i15;
            }
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    j11 = j10;
                    if (c6994qI.f(j11)) {
                        i18 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i16 |= i18;
                }
                if ((74899 & i16) != 74898) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (c6994qI.s(i16 & 1, z12)) {
                    c6994qI.z0();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            iVar2 = O0.i.a.f14365a;
                        }
                        if ((i11 & 4) != 0) {
                            i16 &= -897;
                            c6488r4D = d(c6994qI);
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            j11 = D4.f78058c;
                        }
                    } else {
                        if (i19 != 0) {
                            iVar2 = O0.i.a.f14365a;
                        }
                        if ((i11 & 4) != 0) {
                            i16 &= -897;
                            c6488r4D = d(c6994qI);
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            j11 = D4.f78058c;
                        }
                    }
                    c6994qI.Z();
                    objA = c6994qI.A();
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (objA == c0912a) {
                        objA = new q();
                        c6994qI.t(objA);
                    }
                    qVar = (q) objA;
                    if ((i16 & 14) == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objA2 = c6994qI.A();
                    if (z14) {
                        objA2 = new a(kVar, qVar, null);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new a(kVar, qVar, null);
                        c6994qI.t(objA2);
                    }
                    V.g(kVar, (p) objA2, c6994qI);
                    if (qVar.isEmpty()) {
                        jA = h.a(h.c(j11) / 2, 0.0f, 2, j11);
                    } else {
                        jA = j11;
                    }
                    O0.i iVarA5 = C1558s0.a(C2062f1.o(jA, iVar2), kVar);
                    if (z11) {
                        j13 = c6488r4D.f79685a;
                    } else {
                        j13 = c6488r4D.f79690f;
                    }
                    E1.M.c(C1565w.b(iVarA5, j13, C6391d4.b(M.f84302k, c6994qI)), c6994qI);
                } else {
                    c6994qI.I();
                }
                iVar3 = iVar2;
                c6488r5 = c6488r4D;
                z13 = z11;
                j12 = j11;
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.v4
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i10 | 1);
                            long j14 = j12;
                            this.f79877a.a(kVar, iVar3, c6488r5, z13, j14, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i16 |= 24576;
            j11 = j10;
            if ((74899 & i16) != 74898) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (c6994qI.s(i16 & 1, z12)) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    }
                    if ((i11 & 4) != 0) {
                        i16 &= -897;
                        c6488r4D = d(c6994qI);
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        j11 = D4.f78058c;
                    }
                } else {
                    if (i19 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    }
                    if ((i11 & 4) != 0) {
                        i16 &= -897;
                        c6488r4D = d(c6994qI);
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        j11 = D4.f78058c;
                    }
                }
                c6994qI.Z();
                objA = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = new q();
                    c6994qI.t(objA);
                }
                qVar = (q) objA;
                if ((i16 & 14) == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objA2 = c6994qI.A();
                if (z14) {
                    objA2 = new a(kVar, qVar, null);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new a(kVar, qVar, null);
                    c6994qI.t(objA2);
                }
                V.g(kVar, (p) objA2, c6994qI);
                if (qVar.isEmpty()) {
                    jA = h.a(h.c(j11) / 2, 0.0f, 2, j11);
                } else {
                    jA = j11;
                }
                O0.i iVarA6 = C1558s0.a(C2062f1.o(jA, iVar2), kVar);
                if (z11) {
                    j13 = c6488r4D.f79685a;
                } else {
                    j13 = c6488r4D.f79690f;
                }
                E1.M.c(C1565w.b(iVarA6, j13, C6391d4.b(M.f84302k, c6994qI)), c6994qI);
            } else {
                c6994qI.I();
            }
            iVar3 = iVar2;
            c6488r5 = c6488r4D;
            z13 = z11;
            j12 = j11;
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.v4
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        long j14 = j12;
                        this.f79877a.a(kVar, iVar3, c6488r5, z13, j14, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        c6488r4D = c6488r4;
        i13 = i12 | i20;
        i14 = i11 & 8;
        if (i14 != 0) {
            i16 = i13 | 3072;
            z11 = z10;
        } else {
            z11 = z10;
            if (c6994qI.c(z11)) {
                i15 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i15 = 1024;
            }
            i16 = i13 | i15;
        }
        i17 = i11 & 16;
        if (i17 != 0) {
            if ((i10 & 24576) == 0) {
                j11 = j10;
                if (c6994qI.f(j11)) {
                    i18 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i18 = C.ROLE_FLAG_EASY_TO_READ;
                }
                i16 |= i18;
            }
            if ((74899 & i16) != 74898) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (c6994qI.s(i16 & 1, z12)) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    }
                    if ((i11 & 4) != 0) {
                        i16 &= -897;
                        c6488r4D = d(c6994qI);
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        j11 = D4.f78058c;
                    }
                } else {
                    if (i19 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    }
                    if ((i11 & 4) != 0) {
                        i16 &= -897;
                        c6488r4D = d(c6994qI);
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        j11 = D4.f78058c;
                    }
                }
                c6994qI.Z();
                objA = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = new q();
                    c6994qI.t(objA);
                }
                qVar = (q) objA;
                if ((i16 & 14) == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objA2 = c6994qI.A();
                if (z14) {
                    objA2 = new a(kVar, qVar, null);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new a(kVar, qVar, null);
                    c6994qI.t(objA2);
                }
                V.g(kVar, (p) objA2, c6994qI);
                if (qVar.isEmpty()) {
                    jA = h.a(h.c(j11) / 2, 0.0f, 2, j11);
                } else {
                    jA = j11;
                }
                O0.i iVarA7 = C1558s0.a(C2062f1.o(jA, iVar2), kVar);
                if (z11) {
                    j13 = c6488r4D.f79685a;
                } else {
                    j13 = c6488r4D.f79690f;
                }
                E1.M.c(C1565w.b(iVarA7, j13, C6391d4.b(M.f84302k, c6994qI)), c6994qI);
            } else {
                c6994qI.I();
            }
            iVar3 = iVar2;
            c6488r5 = c6488r4D;
            z13 = z11;
            j12 = j11;
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.v4
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        long j14 = j12;
                        this.f79877a.a(kVar, iVar3, c6488r5, z13, j14, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i16 |= 24576;
        j11 = j10;
        if ((74899 & i16) != 74898) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (c6994qI.s(i16 & 1, z12)) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i19 != 0) {
                    iVar2 = O0.i.a.f14365a;
                }
                if ((i11 & 4) != 0) {
                    i16 &= -897;
                    c6488r4D = d(c6994qI);
                }
                if (i14 != 0) {
                    z11 = true;
                }
                if (i17 != 0) {
                    j11 = D4.f78058c;
                }
            } else {
                if (i19 != 0) {
                    iVar2 = O0.i.a.f14365a;
                }
                if ((i11 & 4) != 0) {
                    i16 &= -897;
                    c6488r4D = d(c6994qI);
                }
                if (i14 != 0) {
                    z11 = true;
                }
                if (i17 != 0) {
                    j11 = D4.f78058c;
                }
            }
            c6994qI.Z();
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new q();
                c6994qI.t(objA);
            }
            qVar = (q) objA;
            if ((i16 & 14) == 4) {
                z14 = true;
            } else {
                z14 = false;
            }
            objA2 = c6994qI.A();
            if (z14) {
                objA2 = new a(kVar, qVar, null);
                c6994qI.t(objA2);
            } else {
                objA2 = new a(kVar, qVar, null);
                c6994qI.t(objA2);
            }
            V.g(kVar, (p) objA2, c6994qI);
            if (qVar.isEmpty()) {
                jA = h.a(h.c(j11) / 2, 0.0f, 2, j11);
            } else {
                jA = j11;
            }
            O0.i iVarA8 = C1558s0.a(C2062f1.o(jA, iVar2), kVar);
            if (z11) {
                j13 = c6488r4D.f79685a;
            } else {
                j13 = c6488r4D.f79690f;
            }
            E1.M.c(C1565w.b(iVarA8, j13, C6391d4.b(M.f84302k, c6994qI)), c6994qI);
        } else {
            c6994qI.I();
        }
        iVar3 = iVar2;
        c6488r5 = c6488r4D;
        z13 = z11;
        j12 = j11;
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.v4
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    long j14 = j12;
                    this.f79877a.a(kVar, iVar3, c6488r5, z13, j14, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x012d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0136  */
    /* JADX WARN: Code duplicated, block: B:109:0x0179  */
    /* JADX WARN: Code duplicated, block: B:112:0x0188  */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:89:0x0102  */
    /* JADX WARN: Code duplicated, block: B:95:0x010e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0118 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x011a  */
    public final void b(final M4 m10, O0.i iVar, final boolean z10, final C6488r4 c6488r4, p<? super X0.e, ? super U0.c, Unit> pVar, p308oi.q<? super X0.e, ? super U0.c, ? super C2558y, Unit> qVar, float f10, float f11, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        final O0.i iVar2;
        final p<? super X0.e, ? super U0.c, Unit> pVar2;
        int i13;
        int i14;
        float f12;
        int i15;
        int i16;
        C6537y4 c6537y4;
        boolean z11;
        final p308oi.q<? super X0.e, ? super U0.c, ? super C2558y, Unit> qVar2;
        final float f13;
        final float f14;
        S0 s0A0;
        O0.i iVar3;
        int i17;
        InterfaceC6988n.a.C0912a c0912a;
        Object objA;
        p<? super X0.e, ? super U0.c, Unit> pVar3;
        float f15;
        float f16;
        p308oi.q<? super X0.e, ? super U0.c, ? super C2558y, Unit> qVar3;
        boolean z12;
        Object objA2;
        int i18;
        int i19;
        int i20;
        int i21;
        C6994q c6994qI = interfaceC6988n.i(49984771);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(m10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i22 = i11 & 2;
        if (i22 == 0) {
            if ((i10 & 48) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 32 : 16;
            }
            if ((i10 & BR.showDescription) == 0) {
                if (c6994qI.c(z10)) {
                    i21 = 256;
                } else {
                    i21 = 128;
                }
                i12 |= i21;
            }
            if ((i10 & 3072) == 0) {
                if (c6994qI.O(c6488r4)) {
                    i20 = 2048;
                } else {
                    i20 = 1024;
                }
                i12 |= i20;
            }
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    pVar2 = pVar;
                    if (c6994qI.C(pVar2)) {
                        i19 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    }
                    i12 |= i19;
                } else {
                    pVar2 = pVar;
                }
                i19 = C.ROLE_FLAG_EASY_TO_READ;
                i12 |= i19;
            } else {
                pVar2 = pVar;
            }
            i13 = 196608 | i12;
            i14 = i11 & 64;
            if (i14 != 0) {
                if ((1572864 & i10) == 0) {
                    f12 = f10;
                    if (c6994qI.d(f12)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i13 |= i15;
                }
                i16 = i13 | 12582912;
                if ((100663296 & i10) == 0) {
                    c6537y4 = this;
                    if (c6994qI.O(c6537y4)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i16 |= i18;
                } else {
                    c6537y4 = this;
                }
                if ((38347923 & i16) != 38347922) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c6994qI.s(i16 & 1, z11)) {
                    c6994qI.z0();
                    if ((i10 & 1) != 0 || c6994qI.g0()) {
                        if (i22 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        i17 = i11 & 16;
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (i17 != 0) {
                            z12 = ((((i16 & 7168) ^ 3072) <= 2048 && c6994qI.O(c6488r4)) || (i16 & 3072) == 2048) | ((i16 & 896) == 256);
                            objA2 = c6994qI.A();
                            if (z12 || objA2 == c0912a) {
                                objA2 = new p() { // from class: w0.t4
                                    @Override // p308oi.p
                                    public final Object invoke(Object obj, Object obj2) {
                                        X0.e eVar = (X0.e) obj;
                                        C6537y4 c6537y5 = C6537y4.f79999a;
                                        X0.e.k1(eVar, c6488r4.a(z10, true), eVar.A1(C6537y4.f80000b) / 2.0f, ((U0.c) obj2).f21743a, null, null, 0, 120);
                                        return Unit.f62964a;
                                    }
                                };
                                c6994qI.t(objA2);
                            }
                            i16 &= -57345;
                            pVar2 = (p) objA2;
                        }
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = b.f80007a;
                            c6994qI.t(objA);
                        }
                        p308oi.q<? super X0.e, ? super U0.c, ? super C2558y, Unit> qVar4 = (p308oi.q) objA;
                        if (i14 != 0) {
                            f12 = D4.f78059d;
                        }
                        pVar3 = pVar2;
                        f15 = D4.f78060e;
                        f16 = f12;
                        qVar3 = qVar4;
                    } else {
                        c6994qI.I();
                        if ((i11 & 16) != 0) {
                            i16 &= -57345;
                        }
                        f15 = f11;
                        f16 = f12;
                        iVar3 = iVar2;
                        pVar3 = pVar2;
                        qVar3 = qVar;
                    }
                    c6994qI.Z();
                    int i23 = i16 << 3;
                    c6537y4.c(m10, iVar3, z10, c6488r4, pVar3, qVar3, f16, f15, c6994qI, (i16 & 14) | 805306416 | (i23 & 896) | (i23 & 7168) | (57344 & i23) | (458752 & i23) | (3670016 & i23) | (29360128 & i23) | (i23 & 234881024), ((i16 >> 21) & 112) | 6);
                    iVar2 = iVar3;
                    f14 = f15;
                    f13 = f16;
                    qVar2 = qVar3;
                    pVar2 = pVar3;
                } else {
                    c6994qI.I();
                    qVar2 = qVar;
                    f13 = f12;
                    f14 = f11;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.u4
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i10 | 1);
                            float f17 = f14;
                            this.f79809a.b(m10, iVar2, z10, c6488r4, pVar2, qVar2, f13, f17, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i13 = 1769472 | i12;
            f12 = f10;
            i16 = i13 | 12582912;
            if ((100663296 & i10) == 0) {
                c6537y4 = this;
                if (c6994qI.O(c6537y4)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i16 |= i18;
            } else {
                c6537y4 = this;
            }
            if ((38347923 & i16) != 38347922) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c6994qI.s(i16 & 1, z11)) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i22 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    i17 = i11 & 16;
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (i17 != 0) {
                        z12 = ((((i16 & 7168) ^ 3072) <= 2048 && c6994qI.O(c6488r4)) || (i16 & 3072) == 2048) | ((i16 & 896) == 256);
                        objA2 = c6994qI.A();
                        if (z12) {
                            objA2 = new p() { // from class: w0.t4
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    X0.e eVar = (X0.e) obj;
                                    C6537y4 c6537y5 = C6537y4.f79999a;
                                    X0.e.k1(eVar, c6488r4.a(z10, true), eVar.A1(C6537y4.f80000b) / 2.0f, ((U0.c) obj2).f21743a, null, null, 0, 120);
                                    return Unit.f62964a;
                                }
                            };
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new p() { // from class: w0.t4
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    X0.e eVar = (X0.e) obj;
                                    C6537y4 c6537y5 = C6537y4.f79999a;
                                    X0.e.k1(eVar, c6488r4.a(z10, true), eVar.A1(C6537y4.f80000b) / 2.0f, ((U0.c) obj2).f21743a, null, null, 0, 120);
                                    return Unit.f62964a;
                                }
                            };
                            c6994qI.t(objA2);
                        }
                        i16 &= -57345;
                        pVar2 = (p) objA2;
                    }
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = b.f80007a;
                        c6994qI.t(objA);
                    }
                    p308oi.q<? super X0.e, ? super U0.c, ? super C2558y, Unit> qVar5 = (p308oi.q) objA;
                    if (i14 != 0) {
                        f12 = D4.f78059d;
                    }
                    pVar3 = pVar2;
                    f15 = D4.f78060e;
                    f16 = f12;
                    qVar3 = qVar5;
                } else {
                    if (i22 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    i17 = i11 & 16;
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (i17 != 0) {
                        z12 = ((((i16 & 7168) ^ 3072) <= 2048 && c6994qI.O(c6488r4)) || (i16 & 3072) == 2048) | ((i16 & 896) == 256);
                        objA2 = c6994qI.A();
                        if (z12) {
                            objA2 = new p() { // from class: w0.t4
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    X0.e eVar = (X0.e) obj;
                                    C6537y4 c6537y5 = C6537y4.f79999a;
                                    X0.e.k1(eVar, c6488r4.a(z10, true), eVar.A1(C6537y4.f80000b) / 2.0f, ((U0.c) obj2).f21743a, null, null, 0, 120);
                                    return Unit.f62964a;
                                }
                            };
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new p() { // from class: w0.t4
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    X0.e eVar = (X0.e) obj;
                                    C6537y4 c6537y5 = C6537y4.f79999a;
                                    X0.e.k1(eVar, c6488r4.a(z10, true), eVar.A1(C6537y4.f80000b) / 2.0f, ((U0.c) obj2).f21743a, null, null, 0, 120);
                                    return Unit.f62964a;
                                }
                            };
                            c6994qI.t(objA2);
                        }
                        i16 &= -57345;
                        pVar2 = (p) objA2;
                    }
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = b.f80007a;
                        c6994qI.t(objA);
                    }
                    p308oi.q<? super X0.e, ? super U0.c, ? super C2558y, Unit> qVar6 = (p308oi.q) objA;
                    if (i14 != 0) {
                        f12 = D4.f78059d;
                    }
                    pVar3 = pVar2;
                    f15 = D4.f78060e;
                    f16 = f12;
                    qVar3 = qVar6;
                }
                c6994qI.Z();
                int i24 = i16 << 3;
                c6537y4.c(m10, iVar3, z10, c6488r4, pVar3, qVar3, f16, f15, c6994qI, (i16 & 14) | 805306416 | (i24 & 896) | (i24 & 7168) | (57344 & i24) | (458752 & i24) | (3670016 & i24) | (29360128 & i24) | (i24 & 234881024), ((i16 >> 21) & 112) | 6);
                iVar2 = iVar3;
                f14 = f15;
                f13 = f16;
                qVar2 = qVar3;
                pVar2 = pVar3;
            } else {
                c6994qI.I();
                qVar2 = qVar;
                f13 = f12;
                f14 = f11;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.u4
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        float f17 = f14;
                        this.f79809a.b(m10, iVar2, z10, c6488r4, pVar2, qVar2, f13, f17, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 48;
        iVar2 = iVar;
        if ((i10 & BR.showDescription) == 0) {
            if (c6994qI.c(z10)) {
                i21 = 256;
            } else {
                i21 = 128;
            }
            i12 |= i21;
        }
        if ((i10 & 3072) == 0) {
            if (c6994qI.O(c6488r4)) {
                i20 = 2048;
            } else {
                i20 = 1024;
            }
            i12 |= i20;
        }
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                pVar2 = pVar;
                if (c6994qI.C(pVar2)) {
                    i19 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                }
                i12 |= i19;
            } else {
                pVar2 = pVar;
            }
            i19 = C.ROLE_FLAG_EASY_TO_READ;
            i12 |= i19;
        } else {
            pVar2 = pVar;
        }
        i13 = 196608 | i12;
        i14 = i11 & 64;
        if (i14 != 0) {
            if ((1572864 & i10) == 0) {
                f12 = f10;
                if (c6994qI.d(f12)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i13 |= i15;
            }
            i16 = i13 | 12582912;
            if ((100663296 & i10) == 0) {
                c6537y4 = this;
                if (c6994qI.O(c6537y4)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i16 |= i18;
            } else {
                c6537y4 = this;
            }
            if ((38347923 & i16) != 38347922) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c6994qI.s(i16 & 1, z11)) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i22 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    i17 = i11 & 16;
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (i17 != 0) {
                        z12 = ((((i16 & 7168) ^ 3072) <= 2048 && c6994qI.O(c6488r4)) || (i16 & 3072) == 2048) | ((i16 & 896) == 256);
                        objA2 = c6994qI.A();
                        if (z12) {
                            objA2 = new p() { // from class: w0.t4
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    X0.e eVar = (X0.e) obj;
                                    C6537y4 c6537y5 = C6537y4.f79999a;
                                    X0.e.k1(eVar, c6488r4.a(z10, true), eVar.A1(C6537y4.f80000b) / 2.0f, ((U0.c) obj2).f21743a, null, null, 0, 120);
                                    return Unit.f62964a;
                                }
                            };
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new p() { // from class: w0.t4
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    X0.e eVar = (X0.e) obj;
                                    C6537y4 c6537y5 = C6537y4.f79999a;
                                    X0.e.k1(eVar, c6488r4.a(z10, true), eVar.A1(C6537y4.f80000b) / 2.0f, ((U0.c) obj2).f21743a, null, null, 0, 120);
                                    return Unit.f62964a;
                                }
                            };
                            c6994qI.t(objA2);
                        }
                        i16 &= -57345;
                        pVar2 = (p) objA2;
                    }
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = b.f80007a;
                        c6994qI.t(objA);
                    }
                    p308oi.q<? super X0.e, ? super U0.c, ? super C2558y, Unit> qVar7 = (p308oi.q) objA;
                    if (i14 != 0) {
                        f12 = D4.f78059d;
                    }
                    pVar3 = pVar2;
                    f15 = D4.f78060e;
                    f16 = f12;
                    qVar3 = qVar7;
                } else {
                    if (i22 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    i17 = i11 & 16;
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (i17 != 0) {
                        z12 = ((((i16 & 7168) ^ 3072) <= 2048 && c6994qI.O(c6488r4)) || (i16 & 3072) == 2048) | ((i16 & 896) == 256);
                        objA2 = c6994qI.A();
                        if (z12) {
                            objA2 = new p() { // from class: w0.t4
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    X0.e eVar = (X0.e) obj;
                                    C6537y4 c6537y5 = C6537y4.f79999a;
                                    X0.e.k1(eVar, c6488r4.a(z10, true), eVar.A1(C6537y4.f80000b) / 2.0f, ((U0.c) obj2).f21743a, null, null, 0, 120);
                                    return Unit.f62964a;
                                }
                            };
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new p() { // from class: w0.t4
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    X0.e eVar = (X0.e) obj;
                                    C6537y4 c6537y5 = C6537y4.f79999a;
                                    X0.e.k1(eVar, c6488r4.a(z10, true), eVar.A1(C6537y4.f80000b) / 2.0f, ((U0.c) obj2).f21743a, null, null, 0, 120);
                                    return Unit.f62964a;
                                }
                            };
                            c6994qI.t(objA2);
                        }
                        i16 &= -57345;
                        pVar2 = (p) objA2;
                    }
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = b.f80007a;
                        c6994qI.t(objA);
                    }
                    p308oi.q<? super X0.e, ? super U0.c, ? super C2558y, Unit> qVar8 = (p308oi.q) objA;
                    if (i14 != 0) {
                        f12 = D4.f78059d;
                    }
                    pVar3 = pVar2;
                    f15 = D4.f78060e;
                    f16 = f12;
                    qVar3 = qVar8;
                }
                c6994qI.Z();
                int i25 = i16 << 3;
                c6537y4.c(m10, iVar3, z10, c6488r4, pVar3, qVar3, f16, f15, c6994qI, (i16 & 14) | 805306416 | (i25 & 896) | (i25 & 7168) | (57344 & i25) | (458752 & i25) | (3670016 & i25) | (29360128 & i25) | (i25 & 234881024), ((i16 >> 21) & 112) | 6);
                iVar2 = iVar3;
                f14 = f15;
                f13 = f16;
                qVar2 = qVar3;
                pVar2 = pVar3;
            } else {
                c6994qI.I();
                qVar2 = qVar;
                f13 = f12;
                f14 = f11;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.u4
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        float f17 = f14;
                        this.f79809a.b(m10, iVar2, z10, c6488r4, pVar2, qVar2, f13, f17, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 = 1769472 | i12;
        f12 = f10;
        i16 = i13 | 12582912;
        if ((100663296 & i10) == 0) {
            c6537y4 = this;
            if (c6994qI.O(c6537y4)) {
                i18 = 67108864;
            } else {
                i18 = 33554432;
            }
            i16 |= i18;
        } else {
            c6537y4 = this;
        }
        if ((38347923 & i16) != 38347922) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (c6994qI.s(i16 & 1, z11)) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i22 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                i17 = i11 & 16;
                c0912a = InterfaceC6988n.a.f86081a;
                if (i17 != 0) {
                    z12 = ((((i16 & 7168) ^ 3072) <= 2048 && c6994qI.O(c6488r4)) || (i16 & 3072) == 2048) | ((i16 & 896) == 256);
                    objA2 = c6994qI.A();
                    if (z12) {
                        objA2 = new p() { // from class: w0.t4
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                X0.e eVar = (X0.e) obj;
                                C6537y4 c6537y5 = C6537y4.f79999a;
                                X0.e.k1(eVar, c6488r4.a(z10, true), eVar.A1(C6537y4.f80000b) / 2.0f, ((U0.c) obj2).f21743a, null, null, 0, 120);
                                return Unit.f62964a;
                            }
                        };
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new p() { // from class: w0.t4
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                X0.e eVar = (X0.e) obj;
                                C6537y4 c6537y5 = C6537y4.f79999a;
                                X0.e.k1(eVar, c6488r4.a(z10, true), eVar.A1(C6537y4.f80000b) / 2.0f, ((U0.c) obj2).f21743a, null, null, 0, 120);
                                return Unit.f62964a;
                            }
                        };
                        c6994qI.t(objA2);
                    }
                    i16 &= -57345;
                    pVar2 = (p) objA2;
                }
                objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = b.f80007a;
                    c6994qI.t(objA);
                }
                p308oi.q<? super X0.e, ? super U0.c, ? super C2558y, Unit> qVar9 = (p308oi.q) objA;
                if (i14 != 0) {
                    f12 = D4.f78059d;
                }
                pVar3 = pVar2;
                f15 = D4.f78060e;
                f16 = f12;
                qVar3 = qVar9;
            } else {
                if (i22 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                i17 = i11 & 16;
                c0912a = InterfaceC6988n.a.f86081a;
                if (i17 != 0) {
                    z12 = ((((i16 & 7168) ^ 3072) <= 2048 && c6994qI.O(c6488r4)) || (i16 & 3072) == 2048) | ((i16 & 896) == 256);
                    objA2 = c6994qI.A();
                    if (z12) {
                        objA2 = new p() { // from class: w0.t4
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                X0.e eVar = (X0.e) obj;
                                C6537y4 c6537y5 = C6537y4.f79999a;
                                X0.e.k1(eVar, c6488r4.a(z10, true), eVar.A1(C6537y4.f80000b) / 2.0f, ((U0.c) obj2).f21743a, null, null, 0, 120);
                                return Unit.f62964a;
                            }
                        };
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new p() { // from class: w0.t4
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                X0.e eVar = (X0.e) obj;
                                C6537y4 c6537y5 = C6537y4.f79999a;
                                X0.e.k1(eVar, c6488r4.a(z10, true), eVar.A1(C6537y4.f80000b) / 2.0f, ((U0.c) obj2).f21743a, null, null, 0, 120);
                                return Unit.f62964a;
                            }
                        };
                        c6994qI.t(objA2);
                    }
                    i16 &= -57345;
                    pVar2 = (p) objA2;
                }
                objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = b.f80007a;
                    c6994qI.t(objA);
                }
                p308oi.q<? super X0.e, ? super U0.c, ? super C2558y, Unit> qVar10 = (p308oi.q) objA;
                if (i14 != 0) {
                    f12 = D4.f78059d;
                }
                pVar3 = pVar2;
                f15 = D4.f78060e;
                f16 = f12;
                qVar3 = qVar10;
            }
            c6994qI.Z();
            int i26 = i16 << 3;
            c6537y4.c(m10, iVar3, z10, c6488r4, pVar3, qVar3, f16, f15, c6994qI, (i16 & 14) | 805306416 | (i26 & 896) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26) | (29360128 & i26) | (i26 & 234881024), ((i16 >> 21) & 112) | 6);
            iVar2 = iVar3;
            f14 = f15;
            f13 = f16;
            qVar2 = qVar3;
            pVar2 = pVar3;
        } else {
            c6994qI.I();
            qVar2 = qVar;
            f13 = f12;
            f14 = f11;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.u4
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    float f17 = f14;
                    this.f79809a.b(m10, iVar2, z10, c6488r4, pVar2, qVar2, f13, f17, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public final void c(final M4 m10, final O0.i iVar, final boolean z10, final C6488r4 c6488r4, final p pVar, final p308oi.q qVar, final float f10, final float f11, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        int i13;
        C6994q c6994q;
        int i14;
        C6994q c6994qI = interfaceC6988n.i(133396521);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(m10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.d(Float.NaN) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(iVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c6994qI.c(z10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c6994qI.O(c6488r4) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i12 |= c6994qI.C(pVar) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i12 |= c6994qI.C(qVar) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i12 |= c6994qI.d(f10) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= c6994qI.d(f11) ? 67108864 : 33554432;
        }
        if ((i10 & C.ENCODING_PCM_32BIT) == 0) {
            i12 |= c6994qI.c(false) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (c6994qI.c(false) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if (c6994qI.s(i12 & 1, ((i12 & 306783379) == 306783378 && (i13 & 3) == 2) ? false : true)) {
            final long jA = c6488r4.a(z10, false);
            final long jA2 = c6488r4.a(z10, true);
            long j10 = z10 ? c6488r4.f79689e : c6488r4.f79694j;
            long j11 = z10 ? c6488r4.f79687c : c6488r4.f79692h;
            O0.i iVarC = m10.f78395m == D0.Vertical ? C2062f1.c(C2062f1.s(iVar, D4.f78056a), 1.0f) : C2062f1.f(C2062f1.e(iVar, 1.0f), D4.f78056a);
            O0.i.a aVar = O0.i.a.f14365a;
            int i15 = i12;
            int i16 = i15 & 112;
            boolean zC = (i16 == 32) | c6994qI.C(m10);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new U.C(m10, 1);
                c6994qI.t(objA);
            }
            O0.i iVarD1 = iVarC.d1(O.a(aVar, (p308oi.q) objA));
            boolean zC2 = (i16 == 32) | c6994qI.C(m10) | c6994qI.f(jA) | c6994qI.f(jA2) | c6994qI.f(j10) | c6994qI.f(j11) | ((i15 & 29360128) == 8388608) | ((i15 & 234881024) == 67108864) | ((i15 & 458752) == 131072) | ((i15 & 3670016) == 1048576) | ((i15 & 1879048192) == 536870912) | ((i13 & 14) == 4);
            Object objA2 = c6994qI.A();
            if (zC2 || objA2 == c0912a) {
                final long j12 = j11;
                c6994q = c6994qI;
                final long j13 = j10;
                i14 = 0;
                l lVar = new l() { // from class: w0.w4
                    /* JADX WARN: Code duplicated, block: B:128:0x0339  */
                    /* JADX WARN: Code duplicated, block: B:87:0x020f  */
                    /* JADX WARN: Code duplicated, block: B:89:0x022c A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:90:0x022e  */
                    /* JADX WARN: Code duplicated, block: B:92:0x0248  */
                    /* JADX WARN: Code duplicated, block: B:94:0x0261  */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        float fA1;
                        float f12;
                        int i17;
                        D0 d10;
                        p pVar2;
                        float f13;
                        float f14;
                        float f15;
                        float f16;
                        float f17;
                        long jFloatToRawIntBits;
                        int iFloatToRawIntBits;
                        long jFloatToRawIntBits2;
                        int iFloatToRawIntBits2;
                        long jFloatToRawIntBits3;
                        long j14;
                        long jFloatToRawIntBits4;
                        int iFloatToRawIntBits3;
                        long jFloatToRawIntBits5;
                        int iFloatToRawIntBits4;
                        long jFloatToRawIntBits6;
                        long jFloatToRawIntBits7;
                        long j15;
                        long jFloatToRawIntBits8;
                        long jFloatToRawIntBits9;
                        int iFloatToRawIntBits5;
                        long jFloatToRawIntBits10;
                        long jFloatToRawIntBits11;
                        long j16;
                        float fA2;
                        float fA3;
                        X0.e eVar = (X0.e) obj;
                        boolean zE = f.e(Float.NaN, Float.NaN);
                        M4 m11 = m10;
                        if (zE) {
                            fA1 = (m11.f78395m == D0.Vertical ? Float.intBitsToFloat((int) (eVar.c() >> 32)) : Float.intBitsToFloat((int) (eVar.c() & 4294967295L))) / 2;
                        } else {
                            fA1 = eVar.A1(Float.NaN);
                        }
                        C6537y4 c6537y4 = C6537y4.f79999a;
                        float[] fArr = m11.f78390g;
                        float fC = m11.c();
                        float fQ1 = eVar.q1(0);
                        float fQ2 = eVar.q1(0);
                        float fQ3 = eVar.q1(m11.f78394k.p());
                        float fQ4 = eVar.q1(m11.l.p());
                        float fR1 = eVar.r1(fA1);
                        D0 d11 = D0.Vertical;
                        D0 d12 = m11.f78395m;
                        boolean z11 = d12 == d11;
                        boolean z12 = eVar.getLayoutDirection() == n.Rtl;
                        boolean z13 = z12 && !z11;
                        float fA4 = eVar.A1(fR1);
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (z11 ? eVar.c() & 4294967295L : eVar.c() >> 32));
                        if (kotlin.jvm.internal.l.a(0.0f, p042bi.n.R(fArr)) || kotlin.jvm.internal.l.a(0.0f, p042bi.n.d0(fArr))) {
                        }
                        float fA = (fArr.length == 0 || (kotlin.jvm.internal.l.a(fC, p042bi.n.R(fArr)) || kotlin.jvm.internal.l.a(fC, p042bi.n.d0(fArr)))) ? P.a(fIntBitsToFloat, 0.0f, fC, 0.0f) : (((fIntBitsToFloat - 0.0f) - (2 * fA4)) * fC) + 0.0f + fA4;
                        int length = fArr.length;
                        float fA5 = eVar.A1(f11);
                        float f18 = f10;
                        if (f.a(f18, 0) > 0) {
                            if (z11) {
                                eVar.A1(fQ2);
                                eVar.A1(f18);
                                fA2 = eVar.A1(fQ4) / 2;
                                fA3 = eVar.A1(f18);
                            } else {
                                eVar.A1(fQ1);
                                eVar.A1(f18);
                                fA2 = eVar.A1(fQ3) / 2;
                                fA3 = eVar.A1(f18);
                            }
                            f12 = fA3 + fA2;
                        } else {
                            f12 = 0.0f;
                        }
                        long jT = eVar.t();
                        Float.intBitsToFloat((int) (z11 != 0 ? jT & 4294967295L : jT >> 32));
                        float f19 = (fIntBitsToFloat - f12) - fA4;
                        p pVar3 = pVar;
                        if (fA < f19) {
                            float f20 = z13 ? fA4 : fA5;
                            float f21 = z13 ? fA5 : fA4;
                            float f22 = fA + f12;
                            float f23 = fIntBitsToFloat - f22;
                            if (z11 != 0) {
                                jFloatToRawIntBits6 = (((long) Float.floatToRawIntBits(f22)) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32);
                            } else {
                                if (z12) {
                                    jFloatToRawIntBits5 = Float.floatToRawIntBits(0.0f);
                                    iFloatToRawIntBits4 = Float.floatToRawIntBits(0.0f);
                                } else {
                                    jFloatToRawIntBits5 = Float.floatToRawIntBits(f22);
                                    iFloatToRawIntBits4 = Float.floatToRawIntBits(0.0f);
                                }
                                jFloatToRawIntBits6 = (jFloatToRawIntBits5 << 32) | (((long) iFloatToRawIntBits4) & 4294967295L);
                            }
                            long j17 = jFloatToRawIntBits6;
                            if (z11 != 0) {
                                long jFloatToRawIntBits12 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (eVar.c() >> 32)));
                                jFloatToRawIntBits7 = Float.floatToRawIntBits(f23);
                                j15 = jFloatToRawIntBits12 << 32;
                            } else {
                                if (z12) {
                                    jFloatToRawIntBits8 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (eVar.c() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (eVar.c() >> 32)) - f22)) << 32);
                                } else {
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (eVar.c() & 4294967295L));
                                    long jFloatToRawIntBits13 = Float.floatToRawIntBits(f23);
                                    jFloatToRawIntBits7 = Float.floatToRawIntBits(fIntBitsToFloat2);
                                    j15 = jFloatToRawIntBits13 << 32;
                                }
                                d10 = d12;
                                f13 = fIntBitsToFloat;
                                i17 = 0;
                                long j18 = jFloatToRawIntBits8;
                                pVar2 = pVar3;
                                eVar = eVar;
                                C6537y4.f(eVar, d10, j17, j18, jA, f20, f21);
                                if (z11 != 0) {
                                    jFloatToRawIntBits10 = ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (eVar.t() >> 32)))) << 32;
                                    jFloatToRawIntBits11 = ((long) Float.floatToRawIntBits(f13 - fA4)) & 4294967295L;
                                } else {
                                    if (z12) {
                                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (eVar.t() & 4294967295L));
                                        jFloatToRawIntBits9 = Float.floatToRawIntBits(fA4);
                                        iFloatToRawIntBits5 = Float.floatToRawIntBits(fIntBitsToFloat3);
                                    } else {
                                        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (eVar.t() & 4294967295L));
                                        jFloatToRawIntBits9 = Float.floatToRawIntBits(f13 - fA4);
                                        iFloatToRawIntBits5 = Float.floatToRawIntBits(fIntBitsToFloat4);
                                    }
                                    long j19 = iFloatToRawIntBits5;
                                    jFloatToRawIntBits10 = jFloatToRawIntBits9 << 32;
                                    jFloatToRawIntBits11 = j19 & 4294967295L;
                                }
                                j16 = jFloatToRawIntBits10 | jFloatToRawIntBits11;
                                if (pVar2 != null) {
                                    pVar2.invoke(eVar, new U0.c(j16));
                                    Unit unit = Unit.f62964a;
                                }
                            }
                            jFloatToRawIntBits8 = j15 | (jFloatToRawIntBits7 & 4294967295L);
                            d10 = d12;
                            f13 = fIntBitsToFloat;
                            i17 = 0;
                            long j110 = jFloatToRawIntBits8;
                            pVar2 = pVar3;
                            eVar = eVar;
                            C6537y4.f(eVar, d10, j17, j110, jA, f20, f21);
                            if (z11 != 0) {
                                jFloatToRawIntBits10 = ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (eVar.t() >> 32)))) << 32;
                                jFloatToRawIntBits11 = ((long) Float.floatToRawIntBits(f13 - fA4)) & 4294967295L;
                            } else {
                                if (z12) {
                                    float fIntBitsToFloat5 = Float.intBitsToFloat((int) (eVar.t() & 4294967295L));
                                    jFloatToRawIntBits9 = Float.floatToRawIntBits(fA4);
                                    iFloatToRawIntBits5 = Float.floatToRawIntBits(fIntBitsToFloat5);
                                } else {
                                    float fIntBitsToFloat6 = Float.intBitsToFloat((int) (eVar.t() & 4294967295L));
                                    jFloatToRawIntBits9 = Float.floatToRawIntBits(f13 - fA4);
                                    iFloatToRawIntBits5 = Float.floatToRawIntBits(fIntBitsToFloat6);
                                }
                                long j111 = iFloatToRawIntBits5;
                                jFloatToRawIntBits10 = jFloatToRawIntBits9 << 32;
                                jFloatToRawIntBits11 = j111 & 4294967295L;
                            }
                            j16 = jFloatToRawIntBits10 | jFloatToRawIntBits11;
                            if (pVar2 != null) {
                                pVar2.invoke(eVar, new U0.c(j16));
                                Unit unit2 = Unit.f62964a;
                            }
                        } else {
                            fA = fA;
                            i17 = 0;
                            d10 = d12;
                            pVar2 = pVar3;
                            f13 = fIntBitsToFloat;
                        }
                        float f24 = fA - f12;
                        float f25 = !z13 ? fA4 : fA5;
                        float f26 = z13 ? fA4 : fA5;
                        if (z13) {
                            f15 = f24;
                            f14 = 0.0f;
                        } else {
                            f14 = 0.0f;
                            f15 = f24 - 0.0f;
                        }
                        if (f15 > f25) {
                            if (z11 != 0) {
                                jFloatToRawIntBits2 = Float.floatToRawIntBits(f14);
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f14);
                            } else if (z12) {
                                jFloatToRawIntBits2 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (eVar.c() >> 32)) - f24);
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(0.0f);
                            } else {
                                jFloatToRawIntBits2 = Float.floatToRawIntBits(0.0f);
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(0.0f);
                            }
                            long j20 = (jFloatToRawIntBits2 << 32) | (((long) iFloatToRawIntBits2) & 4294967295L);
                            if (z11 != 0) {
                                jFloatToRawIntBits4 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (eVar.c() >> 32)));
                                iFloatToRawIntBits3 = Float.floatToRawIntBits(f15);
                            } else {
                                if (z12) {
                                    float fIntBitsToFloat7 = Float.intBitsToFloat((int) (eVar.c() & 4294967295L));
                                    jFloatToRawIntBits4 = Float.floatToRawIntBits(f24);
                                    iFloatToRawIntBits3 = Float.floatToRawIntBits(fIntBitsToFloat7);
                                } else {
                                    float fIntBitsToFloat8 = Float.intBitsToFloat((int) (eVar.c() & 4294967295L));
                                    long jFloatToRawIntBits14 = Float.floatToRawIntBits(f15);
                                    jFloatToRawIntBits3 = Float.floatToRawIntBits(fIntBitsToFloat8);
                                    j14 = jFloatToRawIntBits14 << 32;
                                }
                                C6537y4.f(eVar, d10, j20, j14 | (jFloatToRawIntBits3 & 4294967295L), jA2, f25, f26);
                            }
                            jFloatToRawIntBits3 = iFloatToRawIntBits3;
                            j14 = jFloatToRawIntBits4 << 32;
                            C6537y4.f(eVar, d10, j20, j14 | (jFloatToRawIntBits3 & 4294967295L), jA2, f25, f26);
                        }
                        float f27 = 0.0f + fA4;
                        float f28 = f13 - fA4;
                        float f29 = fA - f12;
                        float f30 = fA + f12;
                        int length2 = fArr.length;
                        int i18 = i17;
                        int i19 = i18;
                        while (i18 < length2) {
                            float f31 = fArr[i18];
                            int i20 = i19 + 1;
                            if (pVar2 == null || i19 != fArr.length - 1) {
                                float fM = O1.q.m(f27, f28, f31);
                                if (fM < f29 || fM > f30) {
                                    if (z11 != 0) {
                                        f16 = f29;
                                        f17 = f30;
                                        jFloatToRawIntBits = Float.floatToRawIntBits(Float.intBitsToFloat((int) (eVar.t() >> 32)));
                                        iFloatToRawIntBits = Float.floatToRawIntBits(fM);
                                    } else {
                                        f16 = f29;
                                        f17 = f30;
                                        if (z12) {
                                            float fIntBitsToFloat9 = Float.intBitsToFloat((int) (eVar.c() >> 32)) - fM;
                                            float fIntBitsToFloat10 = Float.intBitsToFloat((int) (eVar.t() & 4294967295L));
                                            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat9);
                                            iFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat10);
                                        } else {
                                            float fIntBitsToFloat11 = Float.intBitsToFloat((int) (eVar.t() & 4294967295L));
                                            jFloatToRawIntBits = Float.floatToRawIntBits(fM);
                                            iFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat11);
                                        }
                                    }
                                    qVar.invoke(eVar, new U0.c((jFloatToRawIntBits << 32) | (((long) iFloatToRawIntBits) & 4294967295L)), new C2558y((fM < 0.0f || fM > f24) ? j13 : j12));
                                } else {
                                    f16 = f29;
                                    f17 = f30;
                                }
                            } else {
                                f16 = f29;
                                f17 = f30;
                            }
                            i18++;
                            f29 = f16;
                            f30 = f17;
                            i19 = i20;
                        }
                        return Unit.f62964a;
                    }
                };
                c6994q.t(lVar);
                objA2 = lVar;
            } else {
                c6994q = c6994qI;
                i14 = 0;
            }
            H1.n.c(iVarD1, (l) objA2, c6994q, i14);
        } else {
            c6994q = c6994qI;
            c6994q.I();
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.x4
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    int iM2 = o.m(i11);
                    float f12 = f10;
                    float f13 = f11;
                    this.f79967a.c(m10, iVar, z10, c6488r4, pVar, qVar, f12, f13, (InterfaceC6988n) obj, iM, iM2);
                    return Unit.f62964a;
                }
            };
        }
    }
}
