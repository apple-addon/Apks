package Ta;

import H.C1151a;
import S.C2062f1;
import S.C2076l;
import Sb.C2216j0;
import V0.C2548n;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import com.apple.android.music.playback.BR;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a0 {
    public static final void a(p308oi.a alphaValue, final AbstractC2383h abstractC2383h, final int i10, InterfaceC6988n interfaceC6988n, int i11) {
        kotlin.jvm.internal.l.g(alphaValue, "alphaValue");
        C6994q c6994qI = interfaceC6988n.i(-942279111);
        int i12 = (c6994qI.O(abstractC2383h) ? 32 : 16) | i11 | (c6994qI.e(i10) ? 256 : 128);
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.z0();
            if ((i11 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            O0.i iVarD = C2062f1.d(O0.i.a.f14365a, 1.0f);
            c6994qI.P(178020096);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new C2216j0(alphaValue, 1);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarA = V0.L.a(iVarD, (p308oi.l) objA);
            c6994qI.P(178024523);
            boolean z10 = true;
            boolean z11 = (i12 & 112) == 32;
            if ((((i12 & 896) ^ BR.showDescription) <= 256 || !c6994qI.e(i10)) && (i12 & BR.showDescription) != 256) {
                z10 = false;
            }
            boolean z12 = z11 | z10;
            Object objA2 = c6994qI.A();
            if (z12 || objA2 == c0912a) {
                objA2 = new p308oi.l() { // from class: Ta.U
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        S0.f drawWithCache = (S0.f) obj;
                        kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                        return drawWithCache.d(new W(i10, 0, abstractC2383h));
                    }
                };
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            C2076l.a(S0.l.b(iVarA, (p308oi.l) objA2), c6994qI, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new V(alphaValue, abstractC2383h, i10, i11);
        }
    }

    public static void b(X0.c colorBlob, long j10, float f10, long j11, boolean z10, X0.f fVar, p308oi.l lVar, U0.f fVar2, int i10) throws Throwable {
        long j12;
        float f11 = (i10 & 4) != 0 ? 360.0f : f10;
        long j13 = (i10 & 8) != 0 ? 0L : j11;
        X0.f style = (i10 & 32) != 0 ? X0.i.f25382a : fVar;
        U0.f fVar3 = (i10 & 256) != 0 ? null : fVar2;
        kotlin.jvm.internal.l.g(colorBlob, "$this$colorBlob");
        kotlin.jvm.internal.l.g(style, "style");
        X0.a.b bVarE1 = colorBlob.E1();
        long jD = bVarE1.d();
        bVarE1.a().save();
        try {
            lVar.invoke(bVarE1.f25374a);
            try {
                if (fVar3 != null) {
                    try {
                        X0.e.w1(colorBlob, j10, 0.0f, f11, z10, j13, fVar3.f21757a, 0.0f, style, 3, 64);
                    } catch (Throwable th2) {
                        th = th2;
                        jD = jD;
                        j12 = jD;
                        C1151a.i(bVarE1, j12);
                        throw th;
                    }
                } else {
                    X0.e.w1(colorBlob, j10, 0.0f, f11, z10, j13, 0L, 0.0f, style, 3, 96);
                }
                C1151a.i(bVarE1, jD);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            j12 = jD;
        }
    }

    public static final C2548n c(float f10, Shader.TileMode edgeTreatment) {
        kotlin.jvm.internal.l.g(edgeTreatment, "edgeTreatment");
        RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(Math.max(1.0f, f10), Math.max(1.0f, f10), edgeTreatment);
        kotlin.jvm.internal.l.f(renderEffectCreateBlurEffect, "createBlurEffect(...)");
        return new C2548n(renderEffectCreateBlurEffect);
    }

    public static final boolean d(com.apple.android.music.collection.mediaapi.viewmodel.j jVar) {
        kotlin.jvm.internal.l.g(jVar, "<this>");
        return jVar == com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATING || jVar == com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATED_TRACKS_LOADED || jVar == com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING;
    }

    public static final boolean e(com.apple.android.music.collection.mediaapi.viewmodel.j jVar) {
        kotlin.jvm.internal.l.g(jVar, "<this>");
        return jVar == com.apple.android.music.collection.mediaapi.viewmodel.j.IDLE || jVar == com.apple.android.music.collection.mediaapi.viewmodel.j.PRE_INPUT || jVar == com.apple.android.music.collection.mediaapi.viewmodel.j.LOADED || jVar == com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING || jVar == com.apple.android.music.collection.mediaapi.viewmodel.j.ERROR;
    }

    public static final V0.b0 f(p308oi.a blurDp, O1.c density, InterfaceC6988n interfaceC6988n) {
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        kotlin.jvm.internal.l.g(blurDp, "blurDp");
        kotlin.jvm.internal.l.g(density, "density");
        interfaceC6988n.P(1880133564);
        InterfaceC7000t0 interfaceC7000t0J = C4.f.j(blurDp, interfaceC6988n);
        interfaceC6988n.P(1520051212);
        boolean zO = interfaceC6988n.O(density) | interfaceC6988n.d(5.0f);
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (zO || objA == c0912a) {
            objA = C4.f.f(new Y(density, 0, interfaceC7000t0J));
            interfaceC6988n.t(objA);
        }
        D1 d10 = (D1) objA;
        interfaceC6988n.J();
        float fFloatValue = ((Number) d10.getValue()).floatValue();
        interfaceC6988n.P(1520059389);
        boolean zD = interfaceC6988n.d(fFloatValue);
        Object objA2 = interfaceC6988n.A();
        if (zD || objA2 == c0912a) {
            objA2 = c(((Number) d10.getValue()).floatValue(), tileMode);
            interfaceC6988n.t(objA2);
        }
        V0.b0 b0Var = (V0.b0) objA2;
        interfaceC6988n.J();
        interfaceC6988n.J();
        return b0Var;
    }
}
