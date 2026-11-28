package p410u0;

import C4.f;
import F9.b;
import H.C1151a;
import H.C1174l0;
import H1.n;
import I.C1239g;
import I.C1251m;
import I.D;
import I.R0;
import I.U0;
import I.X0;
import K.C1565w;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import O4.A;
import S.C2062f1;
import S.C2076l;
import S0.w;
import U0.d;
import U5.N;
import V0.C2545k;
import V0.C2547m;
import V0.C2558y;
import V0.L;
import V0.X;
import X0.a;
import X0.e;
import X0.j;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p003a0.g;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p331q0.C5775o;
import p331q0.C5776o0;
import p331q0.C5777p;
import p331q0.P;
import p331q0.Q;
import p447w1.v;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f76358a = 40;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f76359b = p003a0.h.f28635a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f76360c = (float) 7.5d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f76361d = (float) 2.5d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f76362e = 10;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f76363f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f76364g = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final R0<Float> f76365h = C1251m.f(BR.negativeOptionDrawable, 0, D.f6597d, 2);

    public static final void a(final m mVar, final long j10, i iVar, InterfaceC6988n interfaceC6988n, final int i10) {
        i iVar2;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-486016981);
        int i11 = i10 | (c6994qI.C(mVar) ? 4 : 2) | (c6994qI.f(j10) ? 32 : 16);
        if (c6994qI.s(i11 & 1, (i11 & BR.forceLyricsButtonEnabled) != 146)) {
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            Object obj = objA;
            if (objA == c0912a) {
                C2545k c2545kA = C2547m.a();
                c2545kA.y(1);
                c6994qI.t(c2545kA);
                obj = c2545kA;
            }
            final X x10 = (X) obj;
            boolean zO = c6994qI.O(mVar);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                objA2 = f.f(new A(mVar, 8));
                c6994qI.t(objA2);
            }
            final D1 d1B = C1239g.b(((Number) ((D1) objA2).getValue()).floatValue(), f76365h, null, c6994qI, 48, 28);
            C6994q c6994q2 = c6994qI;
            Object objA3 = c6994q2.A();
            if (objA3 == c0912a) {
                objA3 = new U0(8);
                c6994q2.t(objA3);
            }
            iVar2 = iVar;
            i iVarB = v.b(iVar2, false, (l) objA3);
            boolean zC = c6994q2.C(mVar) | c6994q2.O(d1B) | ((i11 & 112) == 32) | c6994q2.C(x10);
            Object objA4 = c6994q2.A();
            if (zC || objA4 == c0912a) {
                l lVar = new l() { // from class: u0.f
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) throws Throwable {
                        a.b bVar;
                        long j11;
                        long j12 = j10;
                        X x11 = x10;
                        e eVar = (e) obj2;
                        m mVar2 = mVar;
                        float fA = mVar2.a() / mVar2.f76384g.a();
                        float fMax = (Math.max(Math.min(1.0f, fA) - 0.4f, 0.0f) * 5) / 3;
                        float fAbs = Math.abs(fA) - 1.0f;
                        float f10 = fAbs >= 0.0f ? fAbs : 0.0f;
                        if (f10 > 2.0f) {
                            f10 = 2.0f;
                        }
                        float fPow = (((0.4f * fMax) - 0.25f) + (f10 - (((float) Math.pow(f10, 2)) / 4))) * 0.5f;
                        float f11 = BR.repeatActionAllowed;
                        float f12 = fPow * f11;
                        float f13 = ((0.8f * fMax) + fPow) * f11;
                        a aVar = new a(fPow, f12, f13, Math.min(1.0f, fMax));
                        float fFloatValue = ((Number) d1B.getValue()).floatValue();
                        long jT = eVar.t();
                        a.b bVarE1 = eVar.E1();
                        long jD = bVarE1.d();
                        bVarE1.a().save();
                        try {
                            bVarE1.f25374a.d(jT, fPow);
                            float fA1 = eVar.A1(h.f76360c);
                            float f14 = h.f76361d;
                            float fA2 = (eVar.A1(f14) / 2.0f) + fA1;
                            try {
                                d dVar = new d(Float.intBitsToFloat((int) (J2.a.g(eVar.c()) >> 32)) - fA2, Float.intBitsToFloat((int) (J2.a.g(eVar.c()) & 4294967295L)) - fA2, Float.intBitsToFloat((int) (J2.a.g(eVar.c()) >> 32)) + fA2, Float.intBitsToFloat((int) (J2.a.g(eVar.c()) & 4294967295L)) + fA2);
                                bVar = bVarE1;
                                try {
                                    e.w1(eVar, j12, f12, f13 - f12, false, dVar.f(), dVar.e(), fFloatValue, new j(2, 0, eVar.A1(f14), 0.0f, 26), 0, 768);
                                    h.c(eVar, x11, dVar, j12, fFloatValue, aVar);
                                    C1151a.i(bVar, jD);
                                    return Unit.f62964a;
                                } catch (Throwable th2) {
                                    th = th2;
                                    j11 = jD;
                                    C1151a.i(bVar, j11);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                bVar = bVarE1;
                                j11 = jD;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            bVar = bVarE1;
                            j11 = jD;
                        }
                    }
                };
                c6994q2.t(lVar);
                objA4 = lVar;
            }
            n.c(iVarB, (l) objA4, c6994q2, 0);
            c6994q = c6994q2;
        } else {
            iVar2 = iVar;
            C6994q c6994q3 = c6994qI;
            c6994q3.I();
            c6994q = c6994q3;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            final i iVar3 = iVar2;
            s0A0.f85921d = new p(j10, iVar3, i10) { // from class: u0.g

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f76356b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ i f76357c;

                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = o.m(385);
                    long j11 = this.f76356b;
                    i iVar4 = this.f76357c;
                    h.a(this.f76355a, j11, iVar4, (InterfaceC6988n) obj2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final boolean z10, final m mVar, final i iVar, long j10, long j11, InterfaceC6988n interfaceC6988n, final int i10) {
        final long j12;
        final long j13;
        int i11;
        long j14;
        long jA;
        C2558y c2558y;
        C6994q c6994qI = interfaceC6988n.i(308716636);
        int i12 = i10 | (c6994qI.c(z10) ? 4 : 2) | (c6994qI.C(mVar) ? 32 : 16) | (c6994qI.O(iVar) ? 256 : 128) | 205824;
        if (c6994qI.s(i12 & 1, (74899 & i12) != 74898)) {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                long jC = ((C5775o) c6994qI.y(C5777p.f69253a)).c();
                i11 = i12 & (-64513);
                j14 = jC;
                jA = C5777p.a(jC, c6994qI);
            } else {
                c6994qI.I();
                i11 = i12 & (-64513);
                j14 = j10;
                jA = j11;
            }
            c6994qI.Z();
            int i13 = i11 & 14;
            boolean zO = (i13 == 4) | c6994qI.O(mVar);
            Object objA = c6994qI.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = f.f(new p308oi.a() { // from class: u0.c
                    @Override // p308oi.a
                    public final Object invoke() {
                        return Boolean.valueOf(z10 || mVar.f76382e.a() > 0.5f);
                    }
                });
                c6994qI.t(objA);
            }
            D1 d10 = (D1) objA;
            P p8 = (P) c6994qI.y(Q.f68998a);
            if (p8 == null) {
                c6994qI.P(1453038224);
                c6994qI.Y(false);
                c2558y = null;
            } else {
                c6994qI.P(323966865);
                long jA2 = p8.a(j14, f76364g, c6994qI, 48);
                c6994qI.Y(false);
                c2558y = new C2558y(jA2);
            }
            long j15 = c2558y != null ? c2558y.f23313a : j14;
            i iVarA = L.a(S0.l.c(C2062f1.n(iVar, f76358a), new X0(5)), new N(mVar, 7));
            float f10 = ((Boolean) d10.getValue()).booleanValue() ? f76364g : 0;
            g gVar = f76359b;
            i iVarB = C1565w.b(w.a(iVarA, f10, gVar, true, 0L, 24), j15, gVar);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iK = c6994qI.K();
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !kotlin.jvm.internal.l.c(c6994qI.A(), Integer.valueOf(iK))) {
                b.b(iK, c6994qI, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            final long j16 = jA;
            C1174l0.b(Boolean.valueOf(z10), null, C1251m.f(100, 0, null, 6), null, H0.i.c(1853731063, true, new q() { // from class: u0.d
                @Override // p308oi.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    InterfaceC6988n interfaceC6988n2;
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    InterfaceC6988n interfaceC6988n3 = (InterfaceC6988n) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= interfaceC6988n3.c(zBooleanValue) ? 4 : 2;
                    }
                    if (interfaceC6988n3.s(iIntValue & 1, (iIntValue & 19) != 18)) {
                        i.a aVar2 = i.a.f14365a;
                        i iVarD = C2062f1.d(aVar2, 1.0f);
                        InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(c.a.f14343e, false);
                        int iK2 = interfaceC6988n3.K();
                        J0 j0Q = interfaceC6988n3.q();
                        i iVarC2 = h.c(iVarD, interfaceC6988n3);
                        InterfaceC5563g.f66765I.getClass();
                        E.a aVar3 = InterfaceC5563g.a.f66767b;
                        if (interfaceC6988n3.k() == null) {
                            K.g();
                            throw null;
                        }
                        interfaceC6988n3.G();
                        if (interfaceC6988n3.g()) {
                            interfaceC6988n3.H(aVar3);
                        } else {
                            interfaceC6988n3.r();
                        }
                        H1.c(interfaceC5434a0D2, InterfaceC5563g.a.f66771f, interfaceC6988n3);
                        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n3);
                        InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
                        if (interfaceC6988n3.g() || !kotlin.jvm.internal.l.c(interfaceC6988n3.A(), Integer.valueOf(iK2))) {
                            F9.f.d(iK2, interfaceC6988n3, iK2, bVar2);
                        }
                        H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n3);
                        float f11 = h.f76360c;
                        float f12 = h.f76361d;
                        float f13 = (f11 + f12) * 2;
                        long j17 = j16;
                        if (zBooleanValue) {
                            interfaceC6988n3.P(-1916589279);
                            interfaceC6988n2 = interfaceC6988n3;
                            C5776o0.a(C2062f1.n(aVar2, f13), j17, f12, 0L, 0, interfaceC6988n2, BR.showMoreOptionsButton);
                            interfaceC6988n2.J();
                        } else {
                            interfaceC6988n2 = interfaceC6988n3;
                            interfaceC6988n2.P(-1916362142);
                            h.a(mVar, j17, C2062f1.n(aVar2, f13), interfaceC6988n3, BR.showDescription);
                            interfaceC6988n2.J();
                        }
                        interfaceC6988n2.u();
                    } else {
                        interfaceC6988n3.I();
                    }
                    return Unit.f62964a;
                }
            }, c6994qI), c6994qI, i13 | 24960, 10);
            c6994qI = c6994qI;
            c6994qI.Y(true);
            j13 = j16;
            j12 = j14;
        } else {
            c6994qI.I();
            j12 = j10;
            j13 = j11;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(z10, mVar, iVar, j12, j13, i10) { // from class: u0.e

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f76346a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ m f76347b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ i f76348c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f76349d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f76350e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(65);
                    long j17 = this.f76349d;
                    long j18 = this.f76350e;
                    h.b(this.f76346a, this.f76347b, this.f76348c, j17, j18, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(e eVar, X x10, d dVar, long j10, float f10, a aVar) {
        x10.reset();
        x10.J(0.0f, 0.0f);
        float f11 = f76362e;
        float fA1 = eVar.A1(f11);
        float f12 = aVar.f76339b;
        x10.M(fA1 * f12, 0.0f);
        x10.M((eVar.A1(f11) * f12) / 2, eVar.A1(f76363f) * f12);
        x10.C((((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (dVar.d() >> 32)) + (Math.min(dVar.f21747c - dVar.f21745a, dVar.f21748d - dVar.f21746b) / 2.0f)) - ((eVar.A1(f11) * f12) / 2.0f))) << 32) | (((long) Float.floatToRawIntBits((eVar.A1(f76361d) / 2.0f) + Float.intBitsToFloat((int) (dVar.d() & 4294967295L)))) & 4294967295L));
        x10.close();
        float f13 = aVar.f76338a;
        long jT = eVar.t();
        a.b bVarE1 = eVar.E1();
        long jD = bVarE1.d();
        bVarE1.a().save();
        try {
            bVarE1.f25374a.d(jT, f13);
            e.g0(eVar, x10, j10, f10, null, 56);
        } finally {
            C1151a.i(bVarE1, jD);
        }
    }
}
