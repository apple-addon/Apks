package p331q0;

import H0.h;
import K.C1565w;
import K.U;
import Nj.K;
import O.C1744d;
import O0.c;
import O0.i;
import O1.f;
import Q.k;
import S.C2076l;
import S0.w;
import V0.C2558y;
import V0.a0;
import V0.f0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p173i1.M;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p447w1.v;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.P0;
import p506z0.S0;
import p506z0.T;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c1 {
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x010b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0116  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    public static final void a(final i iVar, f0 f0Var, final long j10, final long j11, float f10, final h hVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        f0 f0Var2;
        int i13;
        int i14;
        float f11;
        int i15;
        h hVar2;
        boolean z10;
        final float f12;
        final f0 f0Var3;
        S0 s0A0;
        f0 f0Var4;
        final float f13;
        final f0 f0Var5;
        int i16;
        int i17;
        int i18;
        C6994q c6994qI = interfaceC6988n.i(174096871);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 == 0) {
            if ((i10 & 48) == 0) {
                f0Var2 = f0Var;
                i12 |= c6994qI.O(f0Var2) ? 32 : 16;
            }
            if ((i10 & BR.showDescription) == 0) {
                if (c6994qI.f(j10)) {
                    i18 = 256;
                } else {
                    i18 = 128;
                }
                i12 |= i18;
            }
            if ((i10 & 3072) == 0) {
                if (c6994qI.f(j11)) {
                    i17 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i17 = 1024;
                }
                i12 |= i17;
            }
            i13 = i12 | 24576;
            i14 = i11 & 32;
            if (i14 != 0) {
                if ((196608 & i10) == 0) {
                    f11 = f10;
                    if (c6994qI.d(f11)) {
                        i15 = 131072;
                    } else {
                        i15 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i13 |= i15;
                }
                if ((1572864 & i10) == 0) {
                    hVar2 = hVar;
                    if (c6994qI.C(hVar2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i13 |= i16;
                } else {
                    hVar2 = hVar;
                }
                if ((599187 & i13) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i13 & 1, z10)) {
                    c6994qI.z0();
                    if ((i10 & 1) != 0 || c6994qI.g0()) {
                        if (i19 != 0) {
                            f0Var4 = a0.f23213a;
                        } else {
                            f0Var4 = f0Var2;
                        }
                        if (i14 != 0) {
                            f11 = 0;
                        }
                        f13 = f11;
                        f0Var5 = f0Var4;
                    } else {
                        c6994qI.I();
                        f13 = f11;
                        f0Var5 = f0Var2;
                    }
                    c6994qI.Z();
                    T t9 = Q.f68999b;
                    final float f14 = ((f) c6994qI.y(t9)).f14397a + f13;
                    final h hVar3 = hVar2;
                    F.b(new P0[]{C5792x.f69329a.b(new C2558y(j11)), t9.b(new f(f14))}, H0.i.c(-2004281689, true, new p() { // from class: q0.X0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                                i iVarC = c1.c(f13, c1.d(j10, (P) interfaceC6988n2.y(Q.f68998a), f14, interfaceC6988n2), iVar, f0Var5);
                                Object objA = interfaceC6988n2.A();
                                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                                if (objA == c0912a) {
                                    objA = new C1744d(8);
                                    interfaceC6988n2.t(objA);
                                }
                                i iVarB = v.b(iVarC, false, (l) objA);
                                Unit unit = Unit.f62964a;
                                Object objA2 = interfaceC6988n2.A();
                                if (objA2 == c0912a) {
                                    objA2 = b1.f69103a;
                                    interfaceC6988n2.t(objA2);
                                }
                                i iVarB2 = M.b(iVarB, unit, (PointerInputEventHandler) objA2);
                                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, true);
                                int iK = interfaceC6988n2.K();
                                J0 j0Q = interfaceC6988n2.q();
                                i iVarC2 = O0.h.c(iVarB2, interfaceC6988n2);
                                InterfaceC5563g.f66765I.getClass();
                                E.a aVar = InterfaceC5563g.a.f66767b;
                                if (interfaceC6988n2.k() == null) {
                                    K.g();
                                    throw null;
                                }
                                interfaceC6988n2.G();
                                if (interfaceC6988n2.g()) {
                                    interfaceC6988n2.H(aVar);
                                } else {
                                    interfaceC6988n2.r();
                                }
                                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                                InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                                if (interfaceC6988n2.g() || !kotlin.jvm.internal.l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                                    F9.f.d(iK, interfaceC6988n2, iK, bVar);
                                }
                                H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                                hVar3.invoke(interfaceC6988n2, 0);
                                interfaceC6988n2.u();
                            } else {
                                interfaceC6988n2.I();
                            }
                            return Unit.f62964a;
                        }
                    }, c6994qI), c6994qI, 56);
                    f0Var3 = f0Var5;
                    f12 = f13;
                } else {
                    c6994qI.I();
                    f12 = f11;
                    f0Var3 = f0Var2;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: q0.Y0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i10 | 1);
                            h hVar4 = hVar;
                            c1.a(iVar, f0Var3, j10, j11, f12, hVar4, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i13 = 221184 | i12;
            f11 = f10;
            if ((1572864 & i10) == 0) {
                hVar2 = hVar;
                if (c6994qI.C(hVar2)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i13 |= i16;
            } else {
                hVar2 = hVar;
            }
            if ((599187 & i13) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i13 & 1, z10)) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        f0Var4 = a0.f23213a;
                    } else {
                        f0Var4 = f0Var2;
                    }
                    if (i14 != 0) {
                        f11 = 0;
                    }
                    f13 = f11;
                    f0Var5 = f0Var4;
                } else {
                    if (i19 != 0) {
                        f0Var4 = a0.f23213a;
                    } else {
                        f0Var4 = f0Var2;
                    }
                    if (i14 != 0) {
                        f11 = 0;
                    }
                    f13 = f11;
                    f0Var5 = f0Var4;
                }
                c6994qI.Z();
                T t10 = Q.f68999b;
                final float f15 = ((f) c6994qI.y(t10)).f14397a + f13;
                final h hVar4 = hVar2;
                F.b(new P0[]{C5792x.f69329a.b(new C2558y(j11)), t10.b(new f(f15))}, H0.i.c(-2004281689, true, new p() { // from class: q0.X0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                            i iVarC = c1.c(f13, c1.d(j10, (P) interfaceC6988n2.y(Q.f68998a), f15, interfaceC6988n2), iVar, f0Var5);
                            Object objA = interfaceC6988n2.A();
                            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                            if (objA == c0912a) {
                                objA = new C1744d(8);
                                interfaceC6988n2.t(objA);
                            }
                            i iVarB = v.b(iVarC, false, (l) objA);
                            Unit unit = Unit.f62964a;
                            Object objA2 = interfaceC6988n2.A();
                            if (objA2 == c0912a) {
                                objA2 = b1.f69103a;
                                interfaceC6988n2.t(objA2);
                            }
                            i iVarB2 = M.b(iVarB, unit, (PointerInputEventHandler) objA2);
                            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, true);
                            int iK = interfaceC6988n2.K();
                            J0 j0Q = interfaceC6988n2.q();
                            i iVarC2 = O0.h.c(iVarB2, interfaceC6988n2);
                            InterfaceC5563g.f66765I.getClass();
                            E.a aVar = InterfaceC5563g.a.f66767b;
                            if (interfaceC6988n2.k() == null) {
                                K.g();
                                throw null;
                            }
                            interfaceC6988n2.G();
                            if (interfaceC6988n2.g()) {
                                interfaceC6988n2.H(aVar);
                            } else {
                                interfaceC6988n2.r();
                            }
                            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                            if (interfaceC6988n2.g() || !kotlin.jvm.internal.l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                                F9.f.d(iK, interfaceC6988n2, iK, bVar);
                            }
                            H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                            hVar4.invoke(interfaceC6988n2, 0);
                            interfaceC6988n2.u();
                        } else {
                            interfaceC6988n2.I();
                        }
                        return Unit.f62964a;
                    }
                }, c6994qI), c6994qI, 56);
                f0Var3 = f0Var5;
                f12 = f13;
            } else {
                c6994qI.I();
                f12 = f11;
                f0Var3 = f0Var2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: q0.Y0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        h hVar5 = hVar;
                        c1.a(iVar, f0Var3, j10, j11, f12, hVar5, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 48;
        f0Var2 = f0Var;
        if ((i10 & BR.showDescription) == 0) {
            if (c6994qI.f(j10)) {
                i18 = 256;
            } else {
                i18 = 128;
            }
            i12 |= i18;
        }
        if ((i10 & 3072) == 0) {
            if (c6994qI.f(j11)) {
                i17 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i17 = 1024;
            }
            i12 |= i17;
        }
        i13 = i12 | 24576;
        i14 = i11 & 32;
        if (i14 != 0) {
            if ((196608 & i10) == 0) {
                f11 = f10;
                if (c6994qI.d(f11)) {
                    i15 = 131072;
                } else {
                    i15 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i13 |= i15;
            }
            if ((1572864 & i10) == 0) {
                hVar2 = hVar;
                if (c6994qI.C(hVar2)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i13 |= i16;
            } else {
                hVar2 = hVar;
            }
            if ((599187 & i13) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i13 & 1, z10)) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        f0Var4 = a0.f23213a;
                    } else {
                        f0Var4 = f0Var2;
                    }
                    if (i14 != 0) {
                        f11 = 0;
                    }
                    f13 = f11;
                    f0Var5 = f0Var4;
                } else {
                    if (i19 != 0) {
                        f0Var4 = a0.f23213a;
                    } else {
                        f0Var4 = f0Var2;
                    }
                    if (i14 != 0) {
                        f11 = 0;
                    }
                    f13 = f11;
                    f0Var5 = f0Var4;
                }
                c6994qI.Z();
                T t11 = Q.f68999b;
                final float f16 = ((f) c6994qI.y(t11)).f14397a + f13;
                final h hVar5 = hVar2;
                F.b(new P0[]{C5792x.f69329a.b(new C2558y(j11)), t11.b(new f(f16))}, H0.i.c(-2004281689, true, new p() { // from class: q0.X0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                            i iVarC = c1.c(f13, c1.d(j10, (P) interfaceC6988n2.y(Q.f68998a), f16, interfaceC6988n2), iVar, f0Var5);
                            Object objA = interfaceC6988n2.A();
                            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                            if (objA == c0912a) {
                                objA = new C1744d(8);
                                interfaceC6988n2.t(objA);
                            }
                            i iVarB = v.b(iVarC, false, (l) objA);
                            Unit unit = Unit.f62964a;
                            Object objA2 = interfaceC6988n2.A();
                            if (objA2 == c0912a) {
                                objA2 = b1.f69103a;
                                interfaceC6988n2.t(objA2);
                            }
                            i iVarB2 = M.b(iVarB, unit, (PointerInputEventHandler) objA2);
                            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, true);
                            int iK = interfaceC6988n2.K();
                            J0 j0Q = interfaceC6988n2.q();
                            i iVarC2 = O0.h.c(iVarB2, interfaceC6988n2);
                            InterfaceC5563g.f66765I.getClass();
                            E.a aVar = InterfaceC5563g.a.f66767b;
                            if (interfaceC6988n2.k() == null) {
                                K.g();
                                throw null;
                            }
                            interfaceC6988n2.G();
                            if (interfaceC6988n2.g()) {
                                interfaceC6988n2.H(aVar);
                            } else {
                                interfaceC6988n2.r();
                            }
                            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                            if (interfaceC6988n2.g() || !kotlin.jvm.internal.l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                                F9.f.d(iK, interfaceC6988n2, iK, bVar);
                            }
                            H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                            hVar5.invoke(interfaceC6988n2, 0);
                            interfaceC6988n2.u();
                        } else {
                            interfaceC6988n2.I();
                        }
                        return Unit.f62964a;
                    }
                }, c6994qI), c6994qI, 56);
                f0Var3 = f0Var5;
                f12 = f13;
            } else {
                c6994qI.I();
                f12 = f11;
                f0Var3 = f0Var2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: q0.Y0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        h hVar6 = hVar;
                        c1.a(iVar, f0Var3, j10, j11, f12, hVar6, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 = 221184 | i12;
        f11 = f10;
        if ((1572864 & i10) == 0) {
            hVar2 = hVar;
            if (c6994qI.C(hVar2)) {
                i16 = 1048576;
            } else {
                i16 = 524288;
            }
            i13 |= i16;
        } else {
            hVar2 = hVar;
        }
        if ((599187 & i13) != 599186) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c6994qI.s(i13 & 1, z10)) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i19 != 0) {
                    f0Var4 = a0.f23213a;
                } else {
                    f0Var4 = f0Var2;
                }
                if (i14 != 0) {
                    f11 = 0;
                }
                f13 = f11;
                f0Var5 = f0Var4;
            } else {
                if (i19 != 0) {
                    f0Var4 = a0.f23213a;
                } else {
                    f0Var4 = f0Var2;
                }
                if (i14 != 0) {
                    f11 = 0;
                }
                f13 = f11;
                f0Var5 = f0Var4;
            }
            c6994qI.Z();
            T t12 = Q.f68999b;
            final float f17 = ((f) c6994qI.y(t12)).f14397a + f13;
            final h hVar6 = hVar2;
            F.b(new P0[]{C5792x.f69329a.b(new C2558y(j11)), t12.b(new f(f17))}, H0.i.c(-2004281689, true, new p() { // from class: q0.X0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        i iVarC = c1.c(f13, c1.d(j10, (P) interfaceC6988n2.y(Q.f68998a), f17, interfaceC6988n2), iVar, f0Var5);
                        Object objA = interfaceC6988n2.A();
                        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                        if (objA == c0912a) {
                            objA = new C1744d(8);
                            interfaceC6988n2.t(objA);
                        }
                        i iVarB = v.b(iVarC, false, (l) objA);
                        Unit unit = Unit.f62964a;
                        Object objA2 = interfaceC6988n2.A();
                        if (objA2 == c0912a) {
                            objA2 = b1.f69103a;
                            interfaceC6988n2.t(objA2);
                        }
                        i iVarB2 = M.b(iVarB, unit, (PointerInputEventHandler) objA2);
                        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, true);
                        int iK = interfaceC6988n2.K();
                        J0 j0Q = interfaceC6988n2.q();
                        i iVarC2 = O0.h.c(iVarB2, interfaceC6988n2);
                        InterfaceC5563g.f66765I.getClass();
                        E.a aVar = InterfaceC5563g.a.f66767b;
                        if (interfaceC6988n2.k() == null) {
                            K.g();
                            throw null;
                        }
                        interfaceC6988n2.G();
                        if (interfaceC6988n2.g()) {
                            interfaceC6988n2.H(aVar);
                        } else {
                            interfaceC6988n2.r();
                        }
                        H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                        InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                        if (interfaceC6988n2.g() || !kotlin.jvm.internal.l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                            F9.f.d(iK, interfaceC6988n2, iK, bVar);
                        }
                        H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                        hVar6.invoke(interfaceC6988n2, 0);
                        interfaceC6988n2.u();
                    } else {
                        interfaceC6988n2.I();
                    }
                    return Unit.f62964a;
                }
            }, c6994qI), c6994qI, 56);
            f0Var3 = f0Var5;
            f12 = f13;
        } else {
            c6994qI.I();
            f12 = f11;
            f0Var3 = f0Var2;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: q0.Y0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar7 = hVar;
                    c1.a(iVar, f0Var3, j10, j11, f12, hVar7, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x015a  */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:95:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0108  */
    /* JADX WARN: Code duplicated, block: B:98:0x0150  */
    public static final void b(final a aVar, final i iVar, boolean z10, final f0 f0Var, final long j10, final long j11, final float f10, final k kVar, final h hVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        a aVar2;
        int i12;
        boolean z11;
        int i13;
        k kVar2;
        h hVar2;
        boolean z12;
        final boolean z13;
        S0 s0A0;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        C6994q c6994qI = interfaceC6988n.i(2141308794);
        if ((i10 & 6) == 0) {
            aVar2 = aVar;
            i12 = (c6994qI.C(aVar2) ? 4 : 2) | i10;
        } else {
            aVar2 = aVar;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(iVar) ? 32 : 16;
        }
        int i20 = i11 & 4;
        if (i20 == 0) {
            if ((i10 & BR.showDescription) == 0) {
                z11 = z10;
                i12 |= c6994qI.c(z11) ? 256 : 128;
            }
            if ((i10 & 3072) == 0) {
                if (c6994qI.O(f0Var)) {
                    i19 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i19 = 1024;
                }
                i12 |= i19;
            }
            if ((i10 & 24576) == 0) {
                if (c6994qI.f(j10)) {
                    i18 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i18 = C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i18;
            }
            if ((196608 & i10) == 0) {
                if (c6994qI.f(j11)) {
                    i17 = 131072;
                } else {
                    i17 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i17;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c6994qI.O(null)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i12 |= i13;
            }
            if ((12582912 & i10) == 0) {
                if (c6994qI.d(f10)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i12 |= i16;
            }
            if ((100663296 & i10) == 0) {
                kVar2 = kVar;
                if (c6994qI.O(kVar2)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i12 |= i15;
            } else {
                kVar2 = kVar;
            }
            if ((805306368 & i10) == 0) {
                hVar2 = hVar;
                if (c6994qI.C(hVar2)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i12 |= i14;
            } else {
                hVar2 = hVar;
            }
            if ((306783379 & i12) != 306783378) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (c6994qI.s(i12 & 1, z12)) {
                c6994qI.z0();
                if ((i10 & 1) == 0 && !c6994qI.g0()) {
                    c6994qI.I();
                } else if (i20 != 0) {
                    z11 = true;
                }
                final boolean z14 = z11;
                c6994qI.Z();
                T t9 = Q.f68999b;
                final float f11 = ((f) c6994qI.y(t9)).f14397a + f10;
                final a aVar3 = aVar2;
                final k kVar3 = kVar2;
                final h hVar3 = hVar2;
                F.b(new P0[]{C5792x.f69329a.b(new C2558y(j11)), t9.b(new f(f11))}, H0.i.c(-1766606150, true, new p() { // from class: q0.Z0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                            E1 e10 = C5754d0.f69125a;
                            i iVarB = U.b(c1.c(f10, c1.d(j10, (P) interfaceC6988n2.y(Q.f68998a), f11, interfaceC6988n2), iVar.d1(C5762h0.f69180a), f0Var), kVar3, C5780q0.a(), z14, null, aVar3, 24);
                            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, true);
                            int iK = interfaceC6988n2.K();
                            J0 j0Q = interfaceC6988n2.q();
                            i iVarC = O0.h.c(iVarB, interfaceC6988n2);
                            InterfaceC5563g.f66765I.getClass();
                            E.a aVar4 = InterfaceC5563g.a.f66767b;
                            if (interfaceC6988n2.k() == null) {
                                K.g();
                                throw null;
                            }
                            interfaceC6988n2.G();
                            if (interfaceC6988n2.g()) {
                                interfaceC6988n2.H(aVar4);
                            } else {
                                interfaceC6988n2.r();
                            }
                            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                            if (interfaceC6988n2.g() || !kotlin.jvm.internal.l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                                F9.f.d(iK, interfaceC6988n2, iK, bVar);
                            }
                            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                            hVar3.invoke(interfaceC6988n2, 0);
                            interfaceC6988n2.u();
                        } else {
                            interfaceC6988n2.I();
                        }
                        return Unit.f62964a;
                    }
                }, c6994qI), c6994qI, 56);
                z13 = z14;
            } else {
                c6994qI.I();
                z13 = z11;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: q0.a1
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        h hVar4 = hVar;
                        int i21 = i11;
                        c1.b(aVar, iVar, z13, f0Var, j10, j11, f10, kVar, hVar4, (InterfaceC6988n) obj, iM, i21);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        z11 = z10;
        if ((i10 & 3072) == 0) {
            if (c6994qI.O(f0Var)) {
                i19 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i19 = 1024;
            }
            i12 |= i19;
        }
        if ((i10 & 24576) == 0) {
            if (c6994qI.f(j10)) {
                i18 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i18 = C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 |= i18;
        }
        if ((196608 & i10) == 0) {
            if (c6994qI.f(j11)) {
                i17 = 131072;
            } else {
                i17 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i12 |= i17;
        }
        if ((i11 & 64) != 0) {
            i12 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            if (c6994qI.O(null)) {
                i13 = 1048576;
            } else {
                i13 = 524288;
            }
            i12 |= i13;
        }
        if ((12582912 & i10) == 0) {
            if (c6994qI.d(f10)) {
                i16 = 8388608;
            } else {
                i16 = 4194304;
            }
            i12 |= i16;
        }
        if ((100663296 & i10) == 0) {
            kVar2 = kVar;
            if (c6994qI.O(kVar2)) {
                i15 = 67108864;
            } else {
                i15 = 33554432;
            }
            i12 |= i15;
        } else {
            kVar2 = kVar;
        }
        if ((805306368 & i10) == 0) {
            hVar2 = hVar;
            if (c6994qI.C(hVar2)) {
                i14 = 536870912;
            } else {
                i14 = 268435456;
            }
            i12 |= i14;
        } else {
            hVar2 = hVar;
        }
        if ((306783379 & i12) != 306783378) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (c6994qI.s(i12 & 1, z12)) {
            c6994qI.z0();
            if ((i10 & 1) == 0) {
                if (i20 != 0) {
                    z11 = true;
                }
            } else if (i20 != 0) {
                z11 = true;
            }
            final boolean z15 = z11;
            c6994qI.Z();
            T t10 = Q.f68999b;
            final float f12 = ((f) c6994qI.y(t10)).f14397a + f10;
            final a aVar4 = aVar2;
            final k kVar4 = kVar2;
            final h hVar4 = hVar2;
            F.b(new P0[]{C5792x.f69329a.b(new C2558y(j11)), t10.b(new f(f12))}, H0.i.c(-1766606150, true, new p() { // from class: q0.Z0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        E1 e10 = C5754d0.f69125a;
                        i iVarB = U.b(c1.c(f10, c1.d(j10, (P) interfaceC6988n2.y(Q.f68998a), f12, interfaceC6988n2), iVar.d1(C5762h0.f69180a), f0Var), kVar4, C5780q0.a(), z15, null, aVar4, 24);
                        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, true);
                        int iK = interfaceC6988n2.K();
                        J0 j0Q = interfaceC6988n2.q();
                        i iVarC = O0.h.c(iVarB, interfaceC6988n2);
                        InterfaceC5563g.f66765I.getClass();
                        E.a aVar5 = InterfaceC5563g.a.f66767b;
                        if (interfaceC6988n2.k() == null) {
                            K.g();
                            throw null;
                        }
                        interfaceC6988n2.G();
                        if (interfaceC6988n2.g()) {
                            interfaceC6988n2.H(aVar5);
                        } else {
                            interfaceC6988n2.r();
                        }
                        H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                        InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                        if (interfaceC6988n2.g() || !kotlin.jvm.internal.l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                            F9.f.d(iK, interfaceC6988n2, iK, bVar);
                        }
                        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                        hVar4.invoke(interfaceC6988n2, 0);
                        interfaceC6988n2.u();
                    } else {
                        interfaceC6988n2.I();
                    }
                    return Unit.f62964a;
                }
            }, c6994qI), c6994qI, 56);
            z13 = z15;
        } else {
            c6994qI.I();
            z13 = z11;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: q0.a1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar5 = hVar;
                    int i21 = i11;
                    c1.b(aVar, iVar, z13, f0Var, j10, j11, f10, kVar, hVar5, (InterfaceC6988n) obj, iM, i21);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final i c(float f10, long j10, i iVar, f0 f0Var) {
        return Kf.f.f(C1565w.b(w.a(iVar, f10, f0Var, false, 0L, 24).d1(i.a.f14365a), j10, f0Var), f0Var);
    }

    public static final long d(long j10, P p8, float f10, InterfaceC6988n interfaceC6988n) {
        if (!C2558y.c(j10, ((C5775o) interfaceC6988n.y(C5777p.f69253a)).c()) || p8 == null) {
            interfaceC6988n.P(-1124546347);
            interfaceC6988n.J();
            return j10;
        }
        interfaceC6988n.P(-1124614454);
        long jA = p8.a(j10, f10, interfaceC6988n, 0);
        interfaceC6988n.J();
        return jA;
    }
}
