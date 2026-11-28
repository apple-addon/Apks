package K;

import H.C1151a;
import V0.C2536b;
import V0.C2541g;
import V0.C2545k;
import V0.C2547m;
import V0.C2558y;
import V0.InterfaceC2557x;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.profiles2.ArtistFragment;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9440b;

    public /* synthetic */ F(Object obj, int i10) {
        this.f9439a = i10;
        this.f9440b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0248  */
    /* JADX WARN: Code duplicated, block: B:84:0x0299  */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, gk.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r46v3, types: [T, V0.g] */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        float fCeil;
        int i10;
        int i11;
        V0.r rVar;
        boolean z10;
        long j10;
        X0.a aVar;
        float f10;
        float f11;
        X0.a.b bVar;
        long jD;
        int i12 = 0;
        Object obj2 = this.f9440b;
        switch (this.f9439a) {
            case 0:
                S0.f fVar = (S0.f) obj;
                K k10 = (K) obj2;
                if (fVar.getDensity() * k10.f9473T < 0.0f || U0.f.c(fVar.f18920a.c()) <= 0.0f) {
                    return fVar.d(new D(0));
                }
                if (O1.f.e(k10.f9473T, 0.0f)) {
                    fCeil = 1.0f;
                } else {
                    fCeil = (float) Math.ceil(fVar.getDensity() * k10.f9473T);
                }
                float f12 = 2;
                final float fMin = Math.min(fCeil, (float) Math.ceil(U0.f.c(fVar.f18920a.c()) / f12));
                final float f13 = fMin / f12;
                final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L);
                final long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.f18920a.c() >> 32)) - fMin)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.f18920a.c() & 4294967295L)) - fMin)) & 4294967295L);
                float f14 = fMin * f12;
                boolean z11 = f14 > U0.f.c(fVar.f18920a.c());
                V0.U uA = k10.f9475V.a(fVar.f18920a.c(), fVar.f18920a.getLayoutDirection(), fVar);
                if (!(uA instanceof V0.U.a)) {
                    if (!(uA instanceof V0.U.c)) {
                        boolean z12 = z11;
                        if (!(uA instanceof V0.U.b)) {
                            throw new p020ai.n();
                        }
                        final V0.i0 i0Var = k10.f9474U;
                        final long j11 = z12 ? 0L : jFloatToRawIntBits;
                        final long jC = z12 ? fVar.f18920a.c() : jFloatToRawIntBits2;
                        final X0.f jVar = z12 ? X0.i.f25382a : new X0.j(0, 0, fMin, 0.0f, 30);
                        return fVar.d(new p308oi.l() { // from class: K.C
                            @Override // p308oi.l
                            public final Object invoke(Object obj3) {
                                X0.c cVar = (X0.c) obj3;
                                cVar.Z1();
                                X0.e.J1(cVar, i0Var, j11, jC, 0.0f, jVar, null, 0, 104);
                                return Unit.f62964a;
                            }
                        });
                    }
                    final V0.i0 i0Var2 = k10.f9474U;
                    V0.U.c cVar = (V0.U.c) uA;
                    boolean zF = Ei.N.f(cVar.f23207a);
                    U0.e eVar = cVar.f23207a;
                    if (zF) {
                        final long j12 = eVar.f21753e;
                        final X0.j jVar2 = new X0.j(0, 0, fMin, 0.0f, 30);
                        final boolean z13 = z11;
                        return fVar.d(new p308oi.l() { // from class: K.G
                            @Override // p308oi.l
                            public final Object invoke(Object obj3) throws Throwable {
                                long j13;
                                X0.c cVar2 = (X0.c) obj3;
                                cVar2.Z1();
                                boolean z14 = z13;
                                V0.i0 i0Var3 = i0Var2;
                                long j14 = j12;
                                if (z14) {
                                    X0.e.O1(cVar2, i0Var3, 0L, 0L, j14, 0.0f, null, null, 0, BR.isPointerOnTop);
                                } else {
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j14 >> 32));
                                    float f15 = f13;
                                    if (fIntBitsToFloat < f15) {
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cVar2.c() >> 32));
                                        float f16 = fMin;
                                        float f17 = fIntBitsToFloat2 - f16;
                                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (cVar2.c() & 4294967295L)) - f16;
                                        X0.a.b bVarE1 = cVar2.E1();
                                        long jD2 = bVarE1.d();
                                        bVarE1.a().save();
                                        try {
                                            bVarE1.f25374a.g(f16, f16, f17, fIntBitsToFloat3, 0);
                                            try {
                                                X0.e.O1(cVar2, i0Var3, 0L, 0L, j14, 0.0f, null, null, 0, BR.isPointerOnTop);
                                                C1151a.i(bVarE1, jD2);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                j13 = jD2;
                                                C1151a.i(bVarE1, j13);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            j13 = jD2;
                                        }
                                    } else {
                                        X0.e.O1(cVar2, i0Var3, jFloatToRawIntBits, jFloatToRawIntBits2, E.b(j14, f15), 0.0f, jVar2, null, 0, BR.isButtonEnabled);
                                    }
                                }
                                return Unit.f62964a;
                            }
                        });
                    }
                    boolean z14 = z11;
                    if (k10.f9472Q == null) {
                        k10.f9472Q = new B(0);
                    }
                    B b10 = k10.f9472Q;
                    kotlin.jvm.internal.l.d(b10);
                    C2545k c2545k = b10.f9429d;
                    C2545k c2545k2 = c2545k;
                    if (c2545k == null) {
                        C2545k c2545kA = C2547m.a();
                        b10.f9429d = c2545kA;
                        c2545k2 = c2545kA;
                    }
                    c2545k2.reset();
                    c2545k2.A(eVar, V0.X.a.CounterClockwise);
                    if (z14) {
                        i10 = 0;
                    } else {
                        V0.X xA = C2547m.a();
                        xA.A(new U0.e(fMin, fMin, eVar.b() - fMin, eVar.a() - fMin, E.b(eVar.f21753e, fMin), E.b(eVar.f21754f, fMin), E.b(eVar.f21755g, fMin), E.b(eVar.f21756h, fMin)), V0.X.a.CounterClockwise);
                        i10 = 0;
                        c2545k2.b(c2545k2, xA, 0);
                    }
                    return fVar.d(new H(c2545k2, i10, i0Var2));
                }
                V0.i0 i0Var3 = k10.f9474U;
                V0.U.a aVar2 = (V0.U.a) uA;
                if (z11) {
                    return fVar.d(new I(aVar2, i12, i0Var3));
                }
                if (i0Var3 != null) {
                    rVar = new V0.r(C2558y.b(i0Var3.f23277a, 1.0f), 5);
                    i11 = 1;
                } else {
                    i11 = 0;
                    rVar = null;
                }
                final U0.d dVarA = aVar2.f23205a.a();
                if (k10.f9472Q == null) {
                    k10.f9472Q = new B(0);
                }
                B b11 = k10.f9472Q;
                kotlin.jvm.internal.l.d(b11);
                C2545k c2545k3 = b11.f9429d;
                C2545k c2545k4 = c2545k3;
                if (c2545k3 == null) {
                    C2545k c2545kA2 = C2547m.a();
                    b11.f9429d = c2545kA2;
                    c2545k4 = c2545kA2;
                }
                c2545k4.reset();
                c2545k4.E(dVarA, V0.X.a.CounterClockwise);
                c2545k4.b(c2545k4, aVar2.f23205a, 0);
                final kotlin.jvm.internal.F f15 = new kotlin.jvm.internal.F();
                float f16 = dVarA.f21747c;
                float f17 = dVarA.f21745a;
                int iCeil = (int) Math.ceil(f16 - f17);
                float f18 = dVarA.f21748d;
                float f19 = dVarA.f21746b;
                long jCeil = (((long) ((int) Math.ceil(f18 - f19))) & 4294967295L) | (((long) iCeil) << 32);
                B b12 = k10.f9472Q;
                kotlin.jvm.internal.l.d(b12);
                C2541g c2541gB = b12.f9426a;
                C2536b c2536bB = b12.f9427b;
                V0.P p8 = c2541gB != null ? new V0.P(c2541gB.a()) : null;
                if (p8 != null && p8.f23198a == 0) {
                    z10 = true;
                } else {
                    V0.P p10 = c2541gB != null ? new V0.P(c2541gB.a()) : null;
                    if (p10 != null && i11 == p10.f23198a) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                try {
                    try {
                        if (c2541gB != null && c2536bB != null) {
                            j10 = jCeil;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.f18920a.c() >> 32));
                            Bitmap bitmap = c2541gB.f23254a;
                            if (fIntBitsToFloat > bitmap.getWidth() || Float.intBitsToFloat((int) (fVar.f18920a.c() & 4294967295L)) > bitmap.getHeight() || !z10) {
                            }
                            aVar = b12.f9428c;
                            if (aVar == null) {
                                aVar = new X0.a();
                                b12.f9428c = aVar;
                            }
                            long jC2 = O1.m.c(j10);
                            O1.n layoutDirection = fVar.f18920a.getLayoutDirection();
                            X0.a.C0267a c0267a = aVar.f25366a;
                            O1.c cVar2 = c0267a.f25370a;
                            X0.a aVar3 = aVar;
                            O1.n nVar = c0267a.f25371b;
                            final V0.r rVar2 = rVar;
                            InterfaceC2557x interfaceC2557x = c0267a.f25372c;
                            long j13 = c0267a.f25373d;
                            c0267a.f25370a = fVar;
                            c0267a.f25371b = layoutDirection;
                            c0267a.f25372c = c2536bB;
                            c0267a.f25373d = jC2;
                            c2536bB.save();
                            X0.e.u1(aVar3, C2558y.f23304b, 0L, jC2, 0.0f, 0, 58);
                            f10 = -f17;
                            f11 = -f19;
                            bVar = aVar3.f25367b;
                            bVar.f25374a.a(f10, f11);
                            X0.e.A(aVar3, aVar2.f23205a, i0Var3, 0.0f, new X0.j(0, 0, f14, 0.0f, 30), null, 0, 52);
                            C2536b c2536b = c2536bB;
                            float f20 = 1;
                            float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (aVar3.c() >> 32)) + f20) / Float.intBitsToFloat((int) (aVar3.c() >> 32));
                            float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (aVar3.c() & 4294967295L)) + f20) / Float.intBitsToFloat((int) (aVar3.c() & 4294967295L));
                            C2545k c2545k5 = c2545k4;
                            ?? r46 = c2541gB;
                            long jT = aVar3.t();
                            jD = bVar.d();
                            bVar.a().save();
                            bVar.f25374a.b(fIntBitsToFloat2, fIntBitsToFloat3, jT);
                            X0.e.A(aVar3, c2545k5, i0Var3, 0.0f, null, null, 0, 28);
                            bVar.a().g();
                            bVar.h(jD);
                            bVar.f25374a.a(-f10, -f11);
                            c2536b.g();
                            c0267a.f25370a = cVar2;
                            c0267a.f25371b = nVar;
                            c0267a.f25372c = interfaceC2557x;
                            c0267a.f25373d = j13;
                            r46.b();
                            f15.f62969a = r46;
                            final long j14 = j10;
                            return fVar.d(new p308oi.l() { // from class: K.J
                                @Override // p308oi.l
                                public final Object invoke(Object obj3) throws Throwable {
                                    float f21;
                                    float f22;
                                    kotlin.jvm.internal.F f23 = f15;
                                    long j15 = j14;
                                    V0.r rVar3 = rVar2;
                                    X0.c cVar3 = (X0.c) obj3;
                                    cVar3.Z1();
                                    U0.d dVar = dVarA;
                                    X0.b bVar2 = cVar3.E1().f25374a;
                                    float f24 = dVar.f21745a;
                                    float f25 = dVar.f21746b;
                                    bVar2.a(f24, f25);
                                    try {
                                        V0.O o10 = (V0.O) f23.f62969a;
                                        f21 = f24;
                                        try {
                                            X0.e.b1(cVar3, o10, 0L, j15, 0L, 0L, 0.0f, null, rVar3, 0, 0, 890);
                                            cVar3.E1().f25374a.a(-f21, -f25);
                                            return Unit.f62964a;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            f22 = f25;
                                            cVar3.E1().f25374a.a(-f21, -f22);
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        f21 = f24;
                                        f22 = f25;
                                    }
                                }
                            });
                        }
                        j10 = jCeil;
                        bVar.f25374a.b(fIntBitsToFloat2, fIntBitsToFloat3, jT);
                        X0.e.A(aVar3, c2545k5, i0Var3, 0.0f, null, null, 0, 28);
                        bVar.a().g();
                        bVar.h(jD);
                        bVar.f25374a.a(-f10, -f11);
                        c2536b.g();
                        c0267a.f25370a = cVar2;
                        c0267a.f25371b = nVar;
                        c0267a.f25372c = interfaceC2557x;
                        c0267a.f25373d = j13;
                        r46.b();
                        f15.f62969a = r46;
                        final long j15 = j10;
                        return fVar.d(new p308oi.l() { // from class: K.J
                            @Override // p308oi.l
                            public final Object invoke(Object obj3) throws Throwable {
                                float f21;
                                float f22;
                                kotlin.jvm.internal.F f23 = f15;
                                long j16 = j15;
                                V0.r rVar3 = rVar2;
                                X0.c cVar3 = (X0.c) obj3;
                                cVar3.Z1();
                                U0.d dVar = dVarA;
                                X0.b bVar2 = cVar3.E1().f25374a;
                                float f24 = dVar.f21745a;
                                float f25 = dVar.f21746b;
                                bVar2.a(f24, f25);
                                try {
                                    V0.O o10 = (V0.O) f23.f62969a;
                                    f21 = f24;
                                    try {
                                        X0.e.b1(cVar3, o10, 0L, j16, 0L, 0L, 0.0f, null, rVar3, 0, 0, 890);
                                        cVar3.E1().f25374a.a(-f21, -f25);
                                        return Unit.f62964a;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        f22 = f25;
                                        cVar3.E1().f25374a.a(-f21, -f22);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    f21 = f24;
                                    f22 = f25;
                                }
                            }
                        });
                    } catch (Throwable th2) {
                        bVar.a().g();
                        bVar.h(jD);
                        throw th2;
                    }
                    X0.e.A(aVar3, aVar2.f23205a, i0Var3, 0.0f, new X0.j(0, 0, f14, 0.0f, 30), null, 0, 52);
                    C2536b c2536b2 = c2536bB;
                    float f21 = 1;
                    float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (aVar3.c() >> 32)) + f21) / Float.intBitsToFloat((int) (aVar3.c() >> 32));
                    float fIntBitsToFloat5 = (Float.intBitsToFloat((int) (aVar3.c() & 4294967295L)) + f21) / Float.intBitsToFloat((int) (aVar3.c() & 4294967295L));
                    C2545k c2545k6 = c2545k4;
                    ?? r47 = c2541gB;
                    long jT2 = aVar3.t();
                    jD = bVar.d();
                    bVar.a().save();
                } catch (Throwable th3) {
                    bVar.f25374a.a(-f10, -f11);
                    throw th3;
                }
                c2541gB = com.apple.android.music.library3.librarypin.o.b((int) (j10 >> 32), (int) (j10 & 4294967295L), i11);
                b12.f9426a = c2541gB;
                c2536bB = C5335f0.b(c2541gB);
                b12.f9427b = c2536bB;
                aVar = b12.f9428c;
                if (aVar == null) {
                    aVar = new X0.a();
                    b12.f9428c = aVar;
                }
                long jC3 = O1.m.c(j10);
                O1.n layoutDirection2 = fVar.f18920a.getLayoutDirection();
                X0.a.C0267a c0267a2 = aVar.f25366a;
                O1.c cVar3 = c0267a2.f25370a;
                X0.a aVar4 = aVar;
                O1.n nVar2 = c0267a2.f25371b;
                final V0.r rVar3 = rVar;
                InterfaceC2557x interfaceC2557x2 = c0267a2.f25372c;
                long j16 = c0267a2.f25373d;
                c0267a2.f25370a = fVar;
                c0267a2.f25371b = layoutDirection2;
                c0267a2.f25372c = c2536bB;
                c0267a2.f25373d = jC3;
                c2536bB.save();
                X0.e.u1(aVar4, C2558y.f23304b, 0L, jC3, 0.0f, 0, 58);
                f10 = -f17;
                f11 = -f19;
                bVar = aVar4.f25367b;
                bVar.f25374a.a(f10, f11);
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((p308oi.l) obj2).invoke(bool);
                return Unit.f62964a;
            case 2:
                int i13 = VocalAttenuationControl.f42483T;
                Objects.toString((Throwable) obj);
                VocalAttenuationControl vocalAttenuationControl = (VocalAttenuationControl) obj2;
                vocalAttenuationControl.f42506e.f72273a0.setActivated(true);
                vocalAttenuationControl.f42506e.f72272Z.setActivated(true);
                VocalAttenuationControl.b bVar2 = vocalAttenuationControl.onStateTransitionListener;
                if (bVar2 != null) {
                    ((com.apple.android.music.player.fragment.V) bVar2).a(VocalAttenuationControl.d.OFF);
                }
                return Unit.f62964a;
            case 3:
                return Integer.valueOf(((MediaPlayerTrackInfo) ((List) obj2).get(((Integer) obj).intValue())).getId());
            case 4:
                return Unit.f62964a;
            case 5:
                ((p308oi.l) obj).invoke((p068d0.a) obj2);
                return Unit.f62964a;
            case 6:
                ?? it = (gk.l) obj;
                kotlin.jvm.internal.l.g(it, "it");
                ((kotlin.jvm.internal.F) obj2).f62969a = it;
                return Unit.f62964a;
            case 7:
                kotlin.jvm.internal.l.g((LibrarySections) obj, "it");
                p202ja.Y.f60604a.getClass();
                return (Boolean) p202ja.Y.j().d(p202ja.Y.c((LibrarySections) obj2), Boolean.FALSE);
            case 8:
                MediaEntity entity = (MediaEntity) obj;
                int i14 = ArtistFragment.f47871f;
                kotlin.jvm.internal.l.g(entity, "entity");
                ArtistFragment artistFragment = (ArtistFragment) obj2;
                if (artistFragment.isFragmentFinishing()) {
                    return Unit.f62964a;
                }
                artistFragment.x1().t(artistFragment.v1(), entity.toCollectionItemView(new Bundle()));
                return Unit.f62964a;
            default:
                X0.c drawWithContent = (X0.c) obj;
                kotlin.jvm.internal.l.g(drawWithContent, "$this$drawWithContent");
                Y0.e eVar2 = (Y0.e) obj2;
                drawWithContent.h1(O1.m.b(drawWithContent.c()), eVar2, new M0.s(drawWithContent, 12));
                Y0.g.a(drawWithContent, eVar2);
                return Unit.f62964a;
        }
    }
}
