package p024b0;

import C4.f;
import Ck.C1030o;
import F7.w;
import H0.h;
import I.U0;
import K.i1;
import K.p1;
import O.z1;
import O0.i;
import Q.k;
import V0.i0;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p020ai.InterfaceC2824d;
import p213k0.d;
import p213k0.e;
import p233l0.InterfaceC5296o;
import p308oi.l;
import p308oi.p;
import p312p1.C5675o0;
import p312p1.e1;
import p446w0.A5;
import p447w1.v;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;
import p506z0.V;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    @InterfaceC2824d
    public static final void a(final e eVar, final i iVar, final boolean z10, final X x10, final T0 t9, final k kVar, final i0 i0Var, final A5 a10, final int i10, final char c10, InterfaceC6988n interfaceC6988n, final int i11) {
        C6994q c6994qI = interfaceC6988n.i(-817513499);
        int i12 = i11 | (c6994qI.O(eVar) ? 4 : 2) | (c6994qI.O(iVar) ? 32 : 16) | (c6994qI.c(z10) ? 256 : 128) | (c6994qI.O(null) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.O(x10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.O(t9) ? 1048576 : 524288) | (c6994qI.O(null) ? 8388608 : 4194304) | (c6994qI.C(null) ? 67108864 : 33554432) | (c6994qI.O(kVar) ? 536870912 : 268435456);
        int i13 = (c6994qI.O(i0Var) ? 4 : 2) | (c6994qI.O(a10) ? 32 : 16) | (c6994qI.e(i10) ? 256 : 128) | (c6994qI.R(c10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if (c6994qI.s(i12 & 1, ((306782355 & i12) == 306782354 && (i13 & 1171) == 1170) ? false : true)) {
            b(eVar, iVar, z10, x10, t9, kVar, i0Var, a10, i10, c10, i1.b(c6994qI), c6994qI, (i12 & 1879048192) | (i12 & 14) | 3072 | (i12 & 112) | (i12 & 896) | (57344 & i12) | (458752 & i12) | (3670016 & i12) | (29360128 & i12) | (234881024 & i12), i13 & 8190);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(iVar, z10, x10, t9, kVar, i0Var, a10, i10, c10, i11) { // from class: b0.j

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i f34537b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f34538c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ X f34539d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ T0 f34540e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ k f34541f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ i0 f34542g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ A5 f34543h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ int f34544j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ char f34545k;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    i0 i0Var2 = this.f34542g;
                    int i14 = this.f34544j;
                    char c11 = this.f34545k;
                    r.a(this.f34536a, this.f34537b, this.f34538c, this.f34539d, this.f34540e, this.f34541f, i0Var2, this.f34543h, i14, c11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(final e eVar, final i iVar, final boolean z10, final X x10, final T0 t9, final k kVar, final i0 i0Var, final A5 a10, final int i10, final char c10, final p1 p1Var, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        int i13;
        boolean z11;
        X x11;
        int i14;
        char c11;
        C6994q c6994q;
        boolean zBooleanValue;
        Object obj;
        boolean z12;
        Object obj2;
        C6994q c6994qI = interfaceC6988n.i(1568790509);
        if ((i11 & 6) == 0) {
            i13 = (c6994qI.O(eVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            z11 = z10;
            i13 |= c6994qI.c(z11) ? 256 : 128;
        } else {
            z11 = z10;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c6994qI.c(false) ? 2048 : 1024;
        }
        int i15 = i11 & 24576;
        int i16 = C.ROLE_FLAG_EASY_TO_READ;
        if (i15 == 0) {
            i13 |= c6994qI.O(null) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            x11 = x10;
            i13 |= c6994qI.O(x11) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            x11 = x10;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= c6994qI.O(t9) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= c6994qI.O(null) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= c6994qI.C(null) ? 67108864 : 33554432;
        }
        if ((i11 & C.ENCODING_PCM_32BIT) == 0) {
            i13 |= c6994qI.O(kVar) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i14 = i12 | (c6994qI.O(i0Var) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= (i12 & 64) == 0 ? c6994qI.O(a10) : c6994qI.C(a10) ? 32 : 16;
        }
        if ((i12 & BR.showDescription) == 0) {
            i14 |= c6994qI.e(i10) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            c11 = c10;
            i14 |= c6994qI.R(c11) ? 2048 : 1024;
        } else {
            c11 = c10;
        }
        if ((i12 & 24576) == 0) {
            if (c6994qI.O(p1Var)) {
                i16 = 16384;
            }
            i14 |= i16;
        }
        int i17 = i14;
        if (c6994qI.s(i13 & 1, ((i13 & 306783379) == 306783378 && (i17 & 9363) == 9362) ? false : true)) {
            c6994qI.z0();
            if ((i11 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            final InterfaceC7000t0 interfaceC7000t0J = f.j(Character.valueOf(c11), c6994qI);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new C3003f1(interfaceC7000t0J);
                c6994qI.t(objA);
            }
            final C3003f1 c3003f1 = (C3003f1) objA;
            boolean zC = c6994qI.C(c3003f1);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                objA2 = new C3025n(c3003f1, null);
                c6994qI.t(objA2);
            }
            V.g(c3003f1, (p) objA2, c6994qI);
            if (i10 == 1) {
                c6994qI.P(74207180);
                Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
                C1030o c1030o = C3039s.f34660a;
                boolean zO = c6994qI.O(context) | c6994qI.O(c1030o);
                Object objA3 = c6994qI.A();
                if (zO || objA3 == c0912a) {
                    objA3 = (InterfaceC2996d0) c1030o.invoke(context);
                    c6994qI.t(objA3);
                }
                InterfaceC2996d0 interfaceC2996d0 = (InterfaceC2996d0) objA3;
                boolean zO2 = c6994qI.O(interfaceC2996d0);
                Object objA4 = c6994qI.A();
                if (zO2 || objA4 == c0912a) {
                    objA4 = f.h(Boolean.valueOf(interfaceC2996d0.a()));
                    c6994qI.t(objA4);
                }
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA4;
                boolean zO3 = c6994qI.O(interfaceC2996d0);
                Object objA5 = c6994qI.A();
                if (zO3 || objA5 == c0912a) {
                    C3045u c3045u = new C3045u(interfaceC2996d0, interfaceC7000t0, Handler.createAsync(Looper.getMainLooper()));
                    c6994qI.t(c3045u);
                    objA5 = c3045u;
                }
                C3045u c3045u2 = (C3045u) objA5;
                boolean zC2 = c6994qI.C(interfaceC2996d0) | c6994qI.C(c3045u2);
                Object objA6 = c6994qI.A();
                if (zC2 || objA6 == c0912a) {
                    objA6 = new z1(interfaceC2996d0, 4, c3045u2);
                    c6994qI.t(objA6);
                }
                V.a(interfaceC2996d0, c3045u2, (l) objA6, c6994qI);
                zBooleanValue = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
                c6994qI.Y(false);
            } else {
                c6994qI.P(-1994543479);
                c6994qI.Y(false);
                zBooleanValue = false;
            }
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            boolean zC3 = c6994qI.c(zBooleanValue) | c6994qI.C(c3003f1);
            Object objA7 = c6994qI.A();
            if (zC3 || objA7 == c0912a) {
                obj = null;
                objA7 = new C3028o(zBooleanValue, c3003f1, null);
                c6994qI.t(objA7);
            } else {
                obj = null;
            }
            V.g(boolValueOf, (p) objA7, c6994qI);
            boolean z13 = (((i17 & 896) ^ BR.showDescription) > 256 && c6994qI.e(i10)) || (i17 & BR.showDescription) == 256;
            Object objA8 = c6994qI.A();
            if (z13 || objA8 == c0912a) {
                z12 = true;
                if (i10 == 1) {
                    obj2 = c3003f1.f34505c;
                } else {
                    obj2 = i10 == 2 ? new InterfaceC5296o() { // from class: b0.k
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p233l0.InterfaceC5296o
                        public final int a(int i18, int i19) {
                            return ((Character) interfaceC7000t0J.getValue()).charValue();
                        }
                    } : obj;
                }
                c6994qI.t(obj2);
                objA8 = obj2;
            } else {
                z12 = true;
            }
            final InterfaceC5296o interfaceC5296o = (InterfaceC5296o) objA8;
            Object objA9 = c6994qI.A();
            if (objA9 == c0912a) {
                objA9 = new U0(2);
                c6994qI.t(objA9);
            }
            i iVarB = v.b(iVar, false, (l) objA9);
            Object objA10 = c6994qI.A();
            if (objA10 == c0912a) {
                objA10 = C3031p.f34628a;
                c6994qI.t(objA10);
            }
            final i iVarD1 = p133g1.e.b(iVarB, (l) objA10).d1(zBooleanValue ? c3003f1.f34506d : i.a.f14365a);
            c6994q = c6994qI;
            final boolean z14 = zBooleanValue;
            final X x12 = x11;
            final boolean z15 = z11;
            c(H0.i.c(135148049, z12, new p() { // from class: b0.l
                @Override // p308oi.p
                public final Object invoke(Object obj3, Object obj4) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        J.c(eVar, iVarD1, z15, z14 ? c3003f1.f34504b : null, x12, t9, d.c.f61747b, kVar, i0Var, interfaceC5296o, a10, p1Var, true, interfaceC6988n2, 100663296, 1572864, C.ROLE_FLAG_EASY_TO_READ);
                    } else {
                        interfaceC6988n2.I();
                    }
                    return Unit.f62964a;
                }
            }, c6994q), c6994q, 6);
        } else {
            c6994q = c6994qI;
            c6994q.I();
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: b0.m
                @Override // p308oi.p
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iM = o.m(i11 | 1);
                    int iM2 = o.m(i12);
                    i0 i0Var2 = i0Var;
                    char c12 = c10;
                    p1 p1Var2 = p1Var;
                    r.b(eVar, iVar, z10, x10, t9, kVar, i0Var2, a10, i10, c12, p1Var2, (InterfaceC6988n) obj3, iM, iM2);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1141174275);
        if (c6994qI.s(i10 & 1, (i10 & 3) != 2)) {
            E1 e10 = C5675o0.f67974q;
            e1 e1Var = (e1) c6994qI.y(e10);
            boolean zO = c6994qI.O(e1Var);
            Object objA = c6994qI.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new C3034q(e1Var);
                c6994qI.t(objA);
            }
            F.a(e10.b((C3034q) objA), hVar, c6994qI, 56);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new w(i10, 3, hVar);
        }
    }
}
