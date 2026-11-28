package p446w0;

import F9.b;
import H0.h;
import I.C1270w;
import K.C1525b0;
import O0.c;
import O0.e;
import O0.i;
import O1.f;
import Qa.a;
import Rb.m;
import S.B1;
import S.C2057e;
import S.C2076l;
import S.C2104z0;
import S.O0;
import S.k1;
import S.w1;
import V0.C2558y;
import V0.L;
import android.view.View;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p252m1.D;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p308oi.q;
import p466x0.InterfaceC6723a0;
import p486y0.C6885e;
import p506z0.C6978i0;
import p506z0.C6994q;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p506z0.T;
import p507z1.X;

/* JADX INFO: renamed from: w0.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6511v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T f79860a = new T(new m(5));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f79861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f79862c;

    static {
        new C6978i0(new a(6));
        new C1270w(0.8f, 0.0f, 0.8f, 0.15f);
        float f10 = 4;
        f79861b = f10;
        f79862c = 16 - f10;
    }

    public static final void a(final i iVar, final h hVar, final X x10, final X x11, final h hVar2, final q qVar, final float f10, final C2104z0 c2104z0, final j6 j6Var, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        q qVar2;
        float f11;
        int i13;
        e.a aVar = c.a.f14350m;
        C6994q c6994qI = interfaceC6988n.i(-2033800111);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(hVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(x10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c6994qI.C(null) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c6994qI.O(x11) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i12 |= c6994qI.O(aVar) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i12 |= c6994qI.C(hVar2) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            qVar2 = qVar;
            i12 |= c6994qI.C(qVar2) ? 8388608 : 4194304;
        } else {
            qVar2 = qVar;
        }
        if ((100663296 & i10) == 0) {
            f11 = f10;
            i12 |= c6994qI.d(f11) ? 67108864 : 33554432;
        } else {
            f11 = f10;
        }
        if ((805306368 & i10) == 0) {
            i12 |= c6994qI.O(c2104z0) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (c6994qI.O(j6Var) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c6994qI.O(null) ? 32 : 16;
        }
        if (c6994qI.s(i12 & 1, ((306783379 & i12) == 306783378 && (i13 & 19) == 18) ? false : true)) {
            ((InterfaceC6475p4) c6994qI.y(f79860a)).a(new C6482q4(iVar, hVar, x10, x11, hVar2, qVar2, f11, c2104z0, j6Var), c6994qI, 0);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.t
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    int iM2 = o.m(i11);
                    h hVar3 = hVar;
                    h hVar4 = hVar2;
                    j6 j6Var2 = j6Var;
                    C6511v.a(iVar, hVar3, x10, x11, hVar4, qVar, f10, c2104z0, j6Var2, (InterfaceC6988n) obj, iM, iM2);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:81:0x010f  */
    /* JADX WARN: Code duplicated, block: B:83:0x013f  */
    /* JADX WARN: Code duplicated, block: B:86:0x014e  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    public static final void b(final h hVar, i iVar, final h hVar2, final q qVar, float f10, C2104z0 c2104z0, final j6 j6Var, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        i iVar2;
        int i13;
        C2104z0 c2104z1;
        j6 j6Var2;
        int i14;
        boolean z10;
        C6994q c6994q;
        final float f11;
        final i iVar3;
        final C2104z0 c2104z2;
        S0 s0A0;
        float f12;
        float f13;
        int i15;
        int i16;
        int i17;
        int i18;
        C6994q c6994qI = interfaceC6988n.i(1784421840);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(hVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 == 0) {
            if ((i10 & 48) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 32 : 16;
            }
            if ((i10 & BR.showDescription) == 0) {
                if (c6994qI.C(hVar2)) {
                    i18 = 256;
                } else {
                    i18 = 128;
                }
                i12 |= i18;
            }
            if ((i10 & 3072) == 0) {
                if (c6994qI.C(qVar)) {
                    i17 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i17 = 1024;
                }
                i12 |= i17;
            }
            i13 = i12 | 24576;
            if ((196608 & i10) == 0) {
                if ((i11 & 32) == 0) {
                    c2104z1 = c2104z0;
                    if (c6994qI.O(c2104z1)) {
                        i16 = 131072;
                    }
                    i13 |= i16;
                } else {
                    c2104z1 = c2104z0;
                }
                i16 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                i13 |= i16;
            } else {
                c2104z1 = c2104z0;
            }
            if ((1572864 & i10) == 0) {
                j6Var2 = j6Var;
                if (c6994qI.O(j6Var2)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i13 |= i15;
            } else {
                j6Var2 = j6Var;
            }
            i14 = i13 | 12582912;
            if ((4793491 & i14) != 4793490) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i14 & 1, z10)) {
                c6994qI.z0();
                if ((1 & i10) != 0 || c6994qI.g0()) {
                    if (i19 != 0) {
                        iVar2 = i.a.f14365a;
                    }
                    f12 = k6.f79333a;
                    if ((i11 & 32) != 0) {
                        WeakHashMap<View, w1> weakHashMap = w1.f18866x;
                        i14 &= -458753;
                        c2104z1 = new C2104z0(new k1(w1.a.c(c6994qI).f18873g, w1.a.c(c6994qI).f18868b), B1.f18556e | 16);
                    }
                } else {
                    c6994qI.I();
                    if ((i11 & 32) != 0) {
                        i14 &= -458753;
                    }
                    f12 = f10;
                }
                C2104z0 c2104z3 = c2104z1;
                c6994qI.Z();
                X xA = o6.a(C6885e.f84536b, c6994qI);
                X x10 = X.f86330d;
                if (!f.e(f12, Float.NaN) || f.e(f12, Float.POSITIVE_INFINITY)) {
                    f13 = k6.f79333a;
                } else {
                    f13 = f12;
                }
                int i20 = i14 << 12;
                c6994q = c6994qI;
                j6 j6Var3 = j6Var2;
                i iVar4 = iVar2;
                a(iVar4, hVar, xA, x10, hVar2, qVar, f13, c2104z3, j6Var3, c6994q, ((i14 >> 3) & 14) | 224256 | ((i14 << 3) & 112) | (3670016 & i20) | (29360128 & i20) | (i20 & 1879048192), (i14 >> 18) & 126);
                f11 = f12;
                iVar3 = iVar4;
                c2104z2 = c2104z3;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                f11 = f10;
                iVar3 = iVar2;
                c2104z2 = c2104z1;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.s
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        h hVar3 = hVar;
                        h hVar4 = hVar2;
                        j6 j6Var4 = j6Var;
                        C6511v.b(hVar3, iVar3, hVar4, qVar, f11, c2104z2, j6Var4, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 48;
        iVar2 = iVar;
        if ((i10 & BR.showDescription) == 0) {
            if (c6994qI.C(hVar2)) {
                i18 = 256;
            } else {
                i18 = 128;
            }
            i12 |= i18;
        }
        if ((i10 & 3072) == 0) {
            if (c6994qI.C(qVar)) {
                i17 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i17 = 1024;
            }
            i12 |= i17;
        }
        i13 = i12 | 24576;
        if ((196608 & i10) == 0) {
            if ((i11 & 32) == 0) {
                c2104z1 = c2104z0;
                if (c6994qI.O(c2104z1)) {
                    i16 = 131072;
                }
                i13 |= i16;
            } else {
                c2104z1 = c2104z0;
            }
            i16 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
            i13 |= i16;
        } else {
            c2104z1 = c2104z0;
        }
        if ((1572864 & i10) == 0) {
            j6Var2 = j6Var;
            if (c6994qI.O(j6Var2)) {
                i15 = 1048576;
            } else {
                i15 = 524288;
            }
            i13 |= i15;
        } else {
            j6Var2 = j6Var;
        }
        i14 = i13 | 12582912;
        if ((4793491 & i14) != 4793490) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c6994qI.s(i14 & 1, z10)) {
            c6994qI.z0();
            if ((1 & i10) != 0) {
                if (i19 != 0) {
                    iVar2 = i.a.f14365a;
                }
                f12 = k6.f79333a;
                if ((i11 & 32) != 0) {
                    WeakHashMap<View, w1> weakHashMap2 = w1.f18866x;
                    i14 &= -458753;
                    c2104z1 = new C2104z0(new k1(w1.a.c(c6994qI).f18873g, w1.a.c(c6994qI).f18868b), B1.f18556e | 16);
                }
            } else {
                if (i19 != 0) {
                    iVar2 = i.a.f14365a;
                }
                f12 = k6.f79333a;
                if ((i11 & 32) != 0) {
                    WeakHashMap<View, w1> weakHashMap3 = w1.f18866x;
                    i14 &= -458753;
                    c2104z1 = new C2104z0(new k1(w1.a.c(c6994qI).f18873g, w1.a.c(c6994qI).f18868b), B1.f18556e | 16);
                }
            }
            C2104z0 c2104z4 = c2104z1;
            c6994qI.Z();
            X xA2 = o6.a(C6885e.f84536b, c6994qI);
            X x11 = X.f86330d;
            if (f.e(f12, Float.NaN)) {
                f13 = k6.f79333a;
            } else {
                f13 = k6.f79333a;
            }
            int i21 = i14 << 12;
            c6994q = c6994qI;
            j6 j6Var4 = j6Var2;
            i iVar5 = iVar2;
            a(iVar5, hVar, xA2, x11, hVar2, qVar, f13, c2104z4, j6Var4, c6994q, ((i14 >> 3) & 14) | 224256 | ((i14 << 3) & 112) | (3670016 & i21) | (29360128 & i21) | (i21 & 1879048192), (i14 >> 18) & 126);
            f11 = f12;
            iVar3 = iVar5;
            c2104z2 = c2104z4;
        } else {
            c6994q = c6994qI;
            c6994q.I();
            f11 = f10;
            iVar3 = iVar2;
            c2104z2 = c2104z1;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.s
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar3 = hVar;
                    h hVar4 = hVar2;
                    j6 j6Var5 = j6Var;
                    C6511v.b(hVar3, iVar3, hVar4, qVar, f11, c2104z2, j6Var5, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final i iVar, final InterfaceC6723a0 interfaceC6723a0, final long j10, final long j11, final long j12, long j13, final h hVar, final X x10, final X x11, final p308oi.a aVar, final C2057e.f fVar, final e.a aVar2, final h hVar2, h hVar3, final float f10, InterfaceC6988n interfaceC6988n, final int i10) {
        final long j14;
        h hVar4;
        C6994q c6994qI = interfaceC6988n.i(126395868);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(interfaceC6723a0) ? 32 : 16) | (c6994qI.f(j10) ? 256 : 128) | (c6994qI.f(j11) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.f(j12) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ);
        boolean zF = c6994qI.f(j13);
        int i12 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
        int i13 = i11 | (zF ? 131072 : 65536) | (c6994qI.C(hVar) ? 1048576 : 524288) | (c6994qI.O(x10) ? 8388608 : 4194304) | (c6994qI.C(null) ? 67108864 : 33554432) | (c6994qI.O(x11) ? 536870912 : 268435456);
        int i14 = 1600566 | (c6994qI.O(aVar2) ? 256 : 128);
        if (c6994qI.C(hVar2)) {
            i12 = 131072;
        }
        int i15 = i14 | i12 | (c6994qI.d(f10) ? 8388608 : 4194304);
        if (c6994qI.s(i13 & 1, ((i13 & 306783379) == 306783378 && (4793491 & i15) == 4793490) ? false : true)) {
            boolean z10 = ((i13 & 112) == 32) | ((i15 & 896) == 256) | ((29360128 & i15) == 8388608);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z10 || objA == c0912a) {
                objA = new m6(interfaceC6723a0, fVar, aVar2, f10);
                c6994qI.t(objA);
            }
            m6 m6Var = (m6) objA;
            int iK = c6994qI.K();
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(m6Var, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK))) {
                b.b(iK, c6994qI, iK, bVar);
            }
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            i.a aVar4 = i.a.f14365a;
            i iVarB = D.b(aVar4, "navigationIcon");
            float f11 = f79861b;
            i iVarJ = O0.j(iVarB, f11, 0.0f, 0.0f, 0.0f, 14);
            e eVar2 = c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar2, false);
            int iK2 = c6994qI.K();
            J0 j0T2 = c6994qI.T();
            i iVarC2 = O0.h.c(iVarJ, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK2))) {
                b.b(iK2, c6994qI, iK2, bVar);
            }
            H1.c(iVarC2, dVar, c6994qI);
            T t9 = C6519w0.f79895a;
            F.a(t9.b(new C2558y(j10)), hVar2, c6994qI, ((i15 >> 12) & 112) | 8);
            c6994qI.Y(true);
            c6994qI.P(-1359701523);
            i iVarH = O0.h(D.b(aVar4, "title"), f11, 0.0f, 2);
            c6994qI.P(510340109);
            c6994qI.Y(false);
            i iVarD1 = iVarH.d1(aVar4);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new C1525b0(aVar, 10);
                c6994qI.t(objA2);
            }
            i iVarA = L.a(iVarD1, (p308oi.l) objA2);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar2, false);
            int iK3 = c6994qI.K();
            J0 j0T3 = c6994qI.T();
            i iVarC3 = O0.h.c(iVarA, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D2, cVar, c6994qI);
            H1.c(j0T3, eVar, c6994qI);
            if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK3))) {
                b.b(iK3, c6994qI, iK3, bVar);
            }
            H1.c(iVarC3, dVar, c6994qI);
            Qd.b.d(j11, x10, hVar, c6994qI, ((i13 >> 9) & 14) | ((i13 >> 18) & 112) | ((i13 >> 12) & 896));
            c6994qI.Y(true);
            c6994qI.Y(false);
            i iVarJ2 = O0.j(D.b(aVar4, "actionIcons"), 0.0f, 0.0f, f11, 0.0f, 11);
            InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(eVar2, false);
            int iK4 = c6994qI.K();
            J0 j0T4 = c6994qI.T();
            i iVarC4 = O0.h.c(iVarJ2, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D3, cVar, c6994qI);
            H1.c(j0T4, eVar, c6994qI);
            if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK4))) {
                b.b(iK4, c6994qI, iK4, bVar);
            }
            H1.c(iVarC4, dVar, c6994qI);
            j14 = j13;
            hVar4 = hVar3;
            F.a(t9.b(new C2558y(j14)), hVar4, c6994qI, 56);
            c6994qI.Y(true);
            c6994qI.Y(true);
        } else {
            j14 = j13;
            hVar4 = hVar3;
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final h hVar5 = hVar4;
            s0A0.f85921d = new p(interfaceC6723a0, j10, j11, j12, j14, hVar, x10, x11, aVar, fVar, aVar2, hVar2, hVar5, f10, i10) { // from class: w0.u

                /* JADX INFO: renamed from: H, reason: collision with root package name */
                public final /* synthetic */ h f79778H;

                /* JADX INFO: renamed from: L, reason: collision with root package name */
                public final /* synthetic */ float f79779L;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ InterfaceC6723a0 f79781b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f79782c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f79783d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f79784e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ long f79785f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ h f79786g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ X f79787h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ X f79788j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f79789k;
                public final /* synthetic */ C2057e.f l;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                public final /* synthetic */ e.a f79790x;

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                public final /* synthetic */ h f79791y;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    h hVar6 = this.f79778H;
                    float f12 = this.f79779L;
                    C6511v.c(this.f79780a, this.f79781b, this.f79782c, this.f79783d, this.f79784e, this.f79785f, this.f79786g, this.f79787h, this.f79788j, this.f79789k, this.l, this.f79790x, this.f79791y, hVar6, f12, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
