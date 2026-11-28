package p446w0;

import F9.b;
import H0.h;
import I.C0;
import I.C1230b0;
import I.E;
import I.P0;
import I.T0;
import I.i1;
import K.M;
import K.U;
import K.p1;
import O0.c;
import O0.i;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.O0;
import S.Y0;
import V0.L;
import V0.f0;
import V0.l0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p312p1.H0;
import p486y0.A;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: w0.j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6431j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f79280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f79281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f79282c = 12;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f79283d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f79284e = 112;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f79285f = BR.margin;

    static {
        float f10 = 48;
        f79280a = f10;
        f79281b = f10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final i iVar, final C1230b0 c1230b0, final InterfaceC7000t0 interfaceC7000t0, final p1 p1Var, final f0 f0Var, final long j10, final float f10, final float f11, final h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        Object obj;
        M m10;
        C6994q c6994qI = interfaceC6988n.i(848986741);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(c1230b0) ? 32 : 16) | (c6994qI.O(p1Var) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(f0Var) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.f(j10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.d(f10) ? 1048576 : 524288) | (c6994qI.d(f11) ? 8388608 : 4194304) | (c6994qI.O(null) ? 67108864 : 33554432) | (c6994qI.C(hVar) ? 536870912 : 268435456);
        if (c6994qI.s(i11 & 1, (i11 & 306783379) != 306783378)) {
            C0 c0D = P0.d(c1230b0, "DropDownMenu", c6994qI, (((i11 >> 3) & 14) | 48) & 126);
            E eB = U2.b(A.FastSpatial, c6994qI);
            E eB2 = U2.b(A.FastEffects, c6994qI);
            T0 t9 = i1.f6768a;
            C1230b0 c1230b1 = c0D.f6558a;
            boolean zBooleanValue = ((Boolean) c1230b1.f6712b.getValue()).booleanValue();
            c6994qI.P(143964305);
            float f12 = zBooleanValue ? 1.0f : 0.8f;
            c6994qI.Y(false);
            Float fValueOf = Float.valueOf(f12);
            p506z0.C0 c10 = c0D.f6561d;
            boolean zBooleanValue2 = ((Boolean) c10.getValue()).booleanValue();
            c6994qI.P(143964305);
            float f13 = zBooleanValue2 ? 1.0f : 0.8f;
            c6994qI.Y(false);
            Float fValueOf2 = Float.valueOf(f13);
            c0D.e();
            c6994qI.P(-745957716);
            c6994qI.Y(false);
            final C0.d dVarC = P0.c(c0D, fValueOf, fValueOf2, eB, t9, c6994qI, 0);
            boolean zBooleanValue3 = ((Boolean) c1230b1.f6712b.getValue()).booleanValue();
            c6994qI.P(892761509);
            float f14 = zBooleanValue3 ? 1.0f : 0.0f;
            c6994qI.Y(false);
            Float fValueOf3 = Float.valueOf(f14);
            boolean zBooleanValue4 = ((Boolean) c10.getValue()).booleanValue();
            c6994qI.P(892761509);
            float f15 = zBooleanValue4 ? 1.0f : 0.0f;
            c6994qI.Y(false);
            Float fValueOf4 = Float.valueOf(f15);
            c0D.e();
            c6994qI.P(2839488);
            c6994qI.Y(false);
            final C0.d dVarC2 = P0.c(c0D, fValueOf3, fValueOf4, eB2, t9, c6994qI, 0);
            final boolean zBooleanValue5 = ((Boolean) c6994qI.y(H0.f67803a)).booleanValue();
            i.a aVar = i.a.f14365a;
            boolean zC = c6994qI.c(zBooleanValue5) | c6994qI.O(dVarC) | ((i11 & 112) == 32) | c6994qI.O(dVarC2);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                m10 = null;
                obj = new l() { // from class: w0.d2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        float fFloatValue;
                        V0.M m11 = (V0.M) obj2;
                        C1230b0 c1230b2 = c1230b0;
                        boolean z10 = zBooleanValue5;
                        p506z0.C0 c11 = c1230b2.f6713c;
                        C0.d dVar = dVarC;
                        float fFloatValue2 = 0.8f;
                        float fFloatValue3 = 1.0f;
                        if (z10) {
                            fFloatValue = ((Boolean) c11.getValue()).booleanValue() ? 1.0f : 0.8f;
                        } else {
                            fFloatValue = ((Number) dVar.f6585h.getValue()).floatValue();
                        }
                        m11.r0(fFloatValue);
                        if (!z10) {
                            fFloatValue2 = ((Number) dVar.f6585h.getValue()).floatValue();
                        } else if (((Boolean) c11.getValue()).booleanValue()) {
                            fFloatValue2 = 1.0f;
                        }
                        m11.f1(fFloatValue2);
                        if (!z10) {
                            fFloatValue3 = ((Number) dVarC2.f6585h.getValue()).floatValue();
                        } else if (!((Boolean) c11.getValue()).booleanValue()) {
                            fFloatValue3 = 0.0f;
                        }
                        m11.r(fFloatValue3);
                        m11.y0(((l0) interfaceC7000t0.getValue()).f23290a);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(obj);
            } else {
                obj = objA;
                m10 = null;
            }
            int i12 = i11 >> 9;
            int i13 = i11 >> 6;
            C6455m5.a(L.a(aVar, (l) obj), f0Var, j10, 0L, f10, f11, m10, H0.i.c(-1463404422, true, new C6403f2(iVar, p1Var, hVar), c6994qI), c6994qI, (i12 & 896) | (i12 & 112) | 12582912 | (57344 & i13) | (458752 & i13) | (i13 & 3670016), 8);
            c6994q = c6994qI;
        } else {
            c6994q = c6994qI;
            c6994q.I();
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(c1230b0, interfaceC7000t0, p1Var, f0Var, j10, f10, f11, hVar, i10) { // from class: w0.e2

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1230b0 f79092b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ InterfaceC7000t0 f79093c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p1 f79094d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ f0 f79095e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ long f79096f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ float f79097g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ float f79098h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ h f79099j;

                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = o.m(385);
                    C1230b0 c1230b2 = this.f79092b;
                    h hVar2 = this.f79099j;
                    C6431j2.a(this.f79091a, c1230b2, this.f79093c, this.f79094d, this.f79095e, this.f79096f, this.f79097g, this.f79098h, hVar2, (InterfaceC6988n) obj2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final h hVar, final a aVar, final i.a aVar2, final h hVar2, final boolean z10, final C6375b2 c6375b2, final S.T0 t9, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-1325192924);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(hVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(aVar2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(hVar2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(null) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.c(z10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.O(c6375b2) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.O(t9) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c6994qI.O(null) ? 67108864 : 33554432;
        }
        if (c6994qI.s(i11 & 1, (38347923 & i11) != 38347922)) {
            i iVarE = O0.e(C2062f1.r(C2062f1.e(U.b(aVar2, null, C3.a(0.0f, 6, 0L, true), z10, null, aVar, 24), 1.0f), f79284e, f79281b, f79285f, 8), t9);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14349k, c6994qI, 48);
            int iK = c6994qI.K();
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !kotlin.jvm.internal.l.c(c6994qI.A(), Integer.valueOf(iK))) {
                b.b(iK, c6994qI, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            S5.a(((n6) c6994qI.y(o6.f79570a)).f79460m, H0.i.c(865999929, true, new C6424i2(hVar2, c6375b2, z10, hVar), c6994qI), c6994qI, 48);
            c6994qI.Y(true);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.c2
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar3 = hVar;
                    C6375b2 c6375b3 = c6375b2;
                    S.T0 t10 = t9;
                    C6431j2.b(hVar3, aVar, aVar2, hVar2, z10, c6375b3, t10, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
