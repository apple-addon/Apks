package p268mh;

import Ei.N;
import F9.j;
import O1.f;
import U0.c;
import V0.AbstractC2555v;
import V0.C2548n;
import V0.C2550p;
import V0.C2558y;
import V0.b0;
import V0.d0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import android.os.Trace;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.List;
import p020ai.l;
import p020ai.m;
import p020ai.n;
import p042bi.x;
import p291o1.C5567i;
import p312p1.C5675o0;
import p347qi.a;

/* JADX INFO: renamed from: mh.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5516m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f65592a = l.a(m.NONE, new L0.m(6));

    public static float a(C5514k calculateInputScaleFactor) {
        float f10 = f(calculateInputScaleFactor);
        kotlin.jvm.internal.l.g(calculateInputScaleFactor, "$this$calculateInputScaleFactor");
        InterfaceC5519p interfaceC5519p = calculateInputScaleFactor.f65567T;
        if (kotlin.jvm.internal.l.c(interfaceC5519p, InterfaceC5519p.c.f65595a)) {
            return 1.0f;
        }
        if (interfaceC5519p instanceof InterfaceC5519p.b) {
            return ((InterfaceC5519p.b) interfaceC5519p).f65594a;
        }
        if (!kotlin.jvm.internal.l.c(interfaceC5519p, InterfaceC5519p.a.f65593a)) {
            throw new n();
        }
        if (f.a(f10, 7) < 0) {
            return 1.0f;
        }
        return calculateInputScaleFactor.f65582i0 != null ? 0.5f : 0.3334f;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [ai.k, java.lang.Object] */
    public static final b0 b(C5514k c5514k, G g10) {
        Object obj;
        long j10;
        RenderEffect renderEffectCreateBlurEffect;
        b0 b0Var;
        C2548n c2548n;
        RenderEffect renderEffectCreateShaderEffect;
        AbstractC2555v abstractC2555vA;
        kotlin.jvm.internal.l.g(c5514k, "<this>");
        ?? r10 = f65592a;
        C5508e c5508e = (C5508e) ((W) r10.getValue()).f65544b.get(g10);
        if (c5508e != null) {
            c5508e.f65553b = System.currentTimeMillis();
            obj = c5508e.f65552a;
        } else {
            obj = null;
        }
        b0 b0Var2 = (b0) obj;
        if (b0Var2 != null) {
            return b0Var2;
        }
        Object obj2 = J.f65493a;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 31) {
            c2548n = null;
            b0Var = null;
        } else {
            float f10 = g10.f65483a;
            float f11 = g10.f65485c;
            float f12 = f10 * f11;
            float f13 = 0;
            if (f.a(f12, f13) < 0) {
                throw new IllegalArgumentException("blurRadius needs to be equal or greater than 0.dp");
            }
            long jF = U0.f.f(g10.f65486d, f11);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((float) Math.ceil(Float.intBitsToFloat((int) (jF & 4294967295L))))) & 4294967295L) | (((long) Float.floatToRawIntBits((float) Math.ceil(Float.intBitsToFloat((int) (jF >> 32))))) << 32);
            long jG = c.g(g10.f65487e, f11);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(a.b(Float.intBitsToFloat((int) (jG >> 32))))) << 32) | (((long) Float.floatToRawIntBits(a.b(Float.intBitsToFloat((int) (jG & 4294967295L))))) & 4294967295L);
            InterfaceC5520q interfaceC5520q = g10.f65491i;
            Shader shaderB = (interfaceC5520q == null || (abstractC2555vA = C5509f.a(interfaceC5520q)) == null) ? null : abstractC2555vA instanceof d0 ? ((d0) abstractC2555vA).b(jFloatToRawIntBits) : null;
            if (f.a(f12, f13) <= 0) {
                renderEffectCreateBlurEffect = RenderEffect.createOffsetEffect(0.0f, 0.0f);
                j10 = jFloatToRawIntBits;
            } else if (i10 < 33 || shaderB == null) {
                j10 = jFloatToRawIntBits;
                try {
                    float fA1 = ((O1.c) C5567i.a(c5514k, C5675o0.f67966h)).A1(f12);
                    renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fA1, fA1, C2550p.a(g10.f65492j));
                } catch (IllegalArgumentException e10) {
                    throw new IllegalArgumentException(j.c("Error whilst calling RenderEffect.createBlurEffect. This is likely because this device does not support a blur radius of ", f.g(f12), "dp"), e10);
                }
            } else {
                float fA2 = ((O1.c) C5567i.a(c5514k, C5675o0.f67966h)).A1(f12);
                j10 = jFloatToRawIntBits;
                renderEffectCreateBlurEffect = RenderEffect.createChainEffect(J.b(fA2, jFloatToRawIntBits2, jFloatToRawIntBits, shaderB, true), J.b(fA2, jFloatToRawIntBits2, jFloatToRawIntBits, shaderB, false));
                kotlin.jvm.internal.l.f(renderEffectCreateBlurEffect, "createChainEffect(...)");
            }
            kotlin.jvm.internal.l.d(renderEffectCreateBlurEffect);
            Context context = (Context) C5567i.a(c5514k, AndroidCompositionLocals_androidKt.f29972b);
            float f14 = g10.f65484b;
            float f15 = 0.005f;
            if (f14 >= 0.005f) {
                Bitmap bitmapC = J.c(f14, context);
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                BitmapShader bitmapShader = new BitmapShader(bitmapC, tileMode, tileMode);
                if (shaderB != null) {
                    RenderEffect renderEffectCreateShaderEffect2 = RenderEffect.createShaderEffect(shaderB);
                    RenderEffect renderEffectCreateShaderEffect3 = RenderEffect.createShaderEffect(bitmapShader);
                    BlendMode blendMode = BlendMode.SRC_IN;
                    renderEffectCreateShaderEffect = RenderEffect.createBlendModeEffect(renderEffectCreateShaderEffect2, renderEffectCreateShaderEffect3, BlendMode.SRC_IN);
                } else {
                    renderEffectCreateShaderEffect = RenderEffect.createShaderEffect(bitmapShader);
                }
                kotlin.jvm.internal.l.d(renderEffectCreateShaderEffect);
                BlendMode blendMode2 = BlendMode.DST_ATOP;
                renderEffectCreateBlurEffect = RenderEffect.createBlendModeEffect(renderEffectCreateShaderEffect, renderEffectCreateBlurEffect, BlendMode.DST_ATOP);
                kotlin.jvm.internal.l.d(renderEffectCreateBlurEffect);
            }
            for (z zVar : g10.f65488f) {
                if (zVar.a()) {
                    AbstractC2555v abstractC2555v = zVar.f65623c;
                    Shader shaderB2 = (abstractC2555v == null || !(abstractC2555v instanceof d0)) ? null : ((d0) abstractC2555v).b(j10);
                    float f16 = g10.f65489g;
                    int i11 = zVar.f65622b;
                    if (shaderB2 != null) {
                        RenderEffect renderEffectCreateShaderEffect4 = f16 >= 1.0f ? RenderEffect.createShaderEffect(shaderB2) : RenderEffect.createColorFilterEffect(new BlendModeColorFilter(F3.m.L(C2558y.b(C2558y.f23309g, f16)), BlendMode.SRC_IN), RenderEffect.createShaderEffect(shaderB2));
                        kotlin.jvm.internal.l.d(renderEffectCreateShaderEffect4);
                        if (shaderB != null) {
                            RenderEffect renderEffectCreateShaderEffect5 = RenderEffect.createShaderEffect(shaderB);
                            BlendMode blendMode3 = BlendMode.SRC_IN;
                            RenderEffect renderEffectCreateBlendModeEffect = RenderEffect.createBlendModeEffect(renderEffectCreateShaderEffect5, renderEffectCreateShaderEffect4, BlendMode.SRC_IN);
                            kotlin.jvm.internal.l.f(renderEffectCreateBlendModeEffect, "createBlendModeEffect(...)");
                            renderEffectCreateBlurEffect = J.a(renderEffectCreateBlurEffect, renderEffectCreateBlendModeEffect, N.i(i11), jFloatToRawIntBits2);
                        } else {
                            renderEffectCreateBlurEffect = J.a(renderEffectCreateBlurEffect, renderEffectCreateShaderEffect4, N.i(i11), jFloatToRawIntBits2);
                        }
                    } else {
                        f15 = f15;
                        long jB = zVar.f65621a;
                        if (f16 < 1.0f) {
                            jB = C2558y.b(jB, C2558y.d(jB) * f16);
                        }
                        if (C2558y.d(jB) >= f15) {
                            if (shaderB != null) {
                                RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(F3.m.L(jB), BlendMode.SRC_IN), RenderEffect.createShaderEffect(shaderB));
                                kotlin.jvm.internal.l.f(renderEffectCreateColorFilterEffect, "createColorFilterEffect(...)");
                                renderEffectCreateBlurEffect = J.a(renderEffectCreateBlurEffect, renderEffectCreateColorFilterEffect, N.i(i11), jFloatToRawIntBits2);
                            } else {
                                renderEffectCreateBlurEffect = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(F3.m.L(jB), N.i(i11)), renderEffectCreateBlurEffect);
                                kotlin.jvm.internal.l.d(renderEffectCreateBlurEffect);
                            }
                        }
                    }
                    f15 = f15;
                } else {
                    f15 = f15;
                }
                f15 = f15;
            }
            b0Var = null;
            BlendMode blendMode4 = BlendMode.DST_IN;
            AbstractC2555v abstractC2555v2 = g10.f65490h;
            if (abstractC2555v2 != null) {
                Shader shaderB3 = abstractC2555v2 instanceof d0 ? ((d0) abstractC2555v2).b(j10) : null;
                if (shaderB3 != null) {
                    RenderEffect renderEffectCreateShaderEffect6 = RenderEffect.createShaderEffect(shaderB3);
                    kotlin.jvm.internal.l.f(renderEffectCreateShaderEffect6, "createShaderEffect(...)");
                    renderEffectCreateBlurEffect = J.a(renderEffectCreateBlurEffect, renderEffectCreateShaderEffect6, blendMode4, jFloatToRawIntBits2);
                }
            }
            c2548n = new C2548n(renderEffectCreateBlurEffect);
        }
        if (c2548n == null) {
            return b0Var;
        }
        ((W) r10.getValue()).a(g10, c2548n);
        return c2548n;
    }

    public static b0 c(C5514k getOrCreateRenderEffect, float f10, AbstractC2555v abstractC2555v, InterfaceC5520q.a aVar, int i10) {
        float f11;
        AbstractC2555v abstractC2555v2;
        float fA = a(getOrCreateRenderEffect);
        if ((i10 & 2) != 0) {
            f11 = f(getOrCreateRenderEffect);
            if (Float.isNaN(f11)) {
                f11 = 0;
            }
        } else {
            f11 = f10;
        }
        float fG = (i10 & 4) != 0 ? g(getOrCreateRenderEffect) : 0.0f;
        List<z> tints = (i10 & 8) != 0 ? h(getOrCreateRenderEffect) : null;
        int i11 = 0;
        float f12 = fG;
        float f13 = (i10 & 16) != 0 ? 1.0f : 0.0f;
        long j10 = getOrCreateRenderEffect.f65573Z;
        long j11 = getOrCreateRenderEffect.f65575b0;
        if ((i10 & 128) != 0) {
            getOrCreateRenderEffect.getClass();
            abstractC2555v2 = null;
        } else {
            abstractC2555v2 = abstractC2555v;
        }
        InterfaceC5520q.a aVar2 = (i10 & 256) != 0 ? null : aVar;
        if (kotlin.jvm.internal.l.c(getOrCreateRenderEffect.f65587n0, null)) {
            i11 = 3;
        }
        kotlin.jvm.internal.l.g(getOrCreateRenderEffect, "$this$getOrCreateRenderEffect");
        kotlin.jvm.internal.l.g(tints, "tints");
        p415u5.a.b("HazeEffectNode-getOrCreateRenderEffect");
        try {
            return b(getOrCreateRenderEffect, new G(f11, f12, fA, j10, j11, tints, f13, abstractC2555v2, aVar2, i11));
        } finally {
            Trace.endSection();
        }
    }

    public static final long d(C5514k c5514k) {
        kotlin.jvm.internal.l.g(c5514k, "<this>");
        long j10 = c5514k.f65578e0;
        if (j10 == 16) {
            j10 = c5514k.f65569V.f65613a;
        }
        return j10 != 16 ? j10 : c5514k.f65568U.f65613a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean e(C5514k c5514k) {
        kotlin.jvm.internal.l.g(c5514k, "<this>");
        C5525w c5525w = c5514k.f65564L;
        if (c5525w != null) {
            return ((Boolean) c5525w.f65611b.getValue()).booleanValue();
        }
        float f10 = C5512i.f65561a;
        return Build.VERSION.SDK_INT >= 31;
    }

    public static final float f(C5514k c5514k) {
        kotlin.jvm.internal.l.g(c5514k, "<this>");
        float f10 = c5514k.f65576c0;
        if (Float.isNaN(f10)) {
            f10 = c5514k.f65569V.f65615c;
        }
        return !Float.isNaN(f10) ? f10 : c5514k.f65568U.f65615c;
    }

    public static final float g(C5514k c5514k) {
        kotlin.jvm.internal.l.g(c5514k, "<this>");
        float f10 = c5514k.f65577d0;
        if (0.0f > f10 || f10 > 1.0f) {
            f10 = c5514k.f65569V.f65616d;
        }
        return (0.0f > f10 || f10 > 1.0f) ? c5514k.f65568U.f65616d : f10;
    }

    public static final List<z> h(C5514k c5514k) {
        kotlin.jvm.internal.l.g(c5514k, "<this>");
        List<z> list = c5514k.f65579f0;
        if (list.isEmpty()) {
            list = null;
        }
        if (list == null) {
            list = c5514k.f65569V.f65614b;
            if (list.isEmpty()) {
                list = null;
            }
            if (list == null) {
                List<z> list2 = c5514k.f65568U.f65614b;
                List<z> list3 = list2.isEmpty() ? null : list2;
                return list3 == null ? x.f36258a : list3;
            }
        }
        return list;
    }

    public static final boolean i(C5514k c5514k) {
        kotlin.jvm.internal.l.g(c5514k, "<this>");
        return c5514k.f65587n0 != null;
    }
}
