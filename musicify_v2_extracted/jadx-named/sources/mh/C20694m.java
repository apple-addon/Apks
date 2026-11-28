package mh;

import ai.C8535l;
import ai.C8537n;
import ai.EnumC8536m;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import android.os.Trace;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10085x;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1118N;
import p112F3.C1255m;
import p118F9.C1364j;
import p234L0.C3420m;
import p295O1.C4292f;
import p295O1.InterfaceC4289c;
import p419U0.C6543c;
import p419U0.C6546f;
import p438V0.AbstractC6983b0;
import p438V0.AbstractC6987d0;
import p438V0.AbstractC7014v;
import p438V0.C7006n;
import p438V0.C7008p;
import p438V0.C7017y;
import p786o1.C21004i;
import p808p1.C21471o0;
import p837qi.C22829a;
import p892u5.C23421a;

/* JADX INFO: renamed from: mh.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20694m {

    /* JADX INFO: renamed from: a */
    public static final Object f67248a = C8535l.m11030a(EnumC8536m.NONE, new C3420m(6));

    /* JADX INFO: renamed from: a */
    public static float m27255a(C20692k calculateInputScaleFactor) {
        float fM27260f = m27260f(calculateInputScaleFactor);
        C19981l.m26525g(calculateInputScaleFactor, "$this$calculateInputScaleFactor");
        InterfaceC20697p interfaceC20697p = calculateInputScaleFactor.f67223T;
        if (C19981l.m26521c(interfaceC20697p, InterfaceC20697p.c.f67251a)) {
            return 1.0f;
        }
        if (interfaceC20697p instanceof InterfaceC20697p.b) {
            return ((InterfaceC20697p.b) interfaceC20697p).f67250a;
        }
        if (!C19981l.m26521c(interfaceC20697p, InterfaceC20697p.a.f67249a)) {
            throw new C8537n();
        }
        if (C4292f.m6471a(fM27260f, 7) < 0) {
            return 1.0f;
        }
        return calculateInputScaleFactor.f67238i0 != null ? 0.5f : 0.3334f;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [ai.k, java.lang.Object] */
    /* JADX INFO: renamed from: b */
    public static final AbstractC6983b0 m27256b(C20692k c20692k, C20666G c20666g) {
        Object obj;
        long j10;
        RenderEffect renderEffectCreateBlurEffect;
        AbstractC6983b0 abstractC6983b0;
        C7006n c7006n;
        RenderEffect renderEffectCreateShaderEffect;
        AbstractC7014v abstractC7014vM27236a;
        C19981l.m26525g(c20692k, "<this>");
        ?? r10 = f67248a;
        C20686e c20686e = (C20686e) ((C20681W) r10.getValue()).f67200b.get(c20666g);
        if (c20686e != null) {
            c20686e.f67209b = System.currentTimeMillis();
            obj = c20686e.f67208a;
        } else {
            obj = null;
        }
        AbstractC6983b0 abstractC6983b1 = (AbstractC6983b0) obj;
        if (abstractC6983b1 != null) {
            return abstractC6983b1;
        }
        Object obj2 = C20669J.f67149a;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 31) {
            c7006n = null;
            abstractC6983b0 = null;
        } else {
            float f10 = c20666g.f67139a;
            float f11 = c20666g.f67141c;
            float f12 = f10 * f11;
            float f13 = 0;
            if (C4292f.m6471a(f12, f13) < 0) {
                throw new IllegalArgumentException("blurRadius needs to be equal or greater than 0.dp");
            }
            long jM8837f = C6546f.m8837f(c20666g.f67142d, f11);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((float) Math.ceil(Float.intBitsToFloat((int) (jM8837f & 4294967295L))))) & 4294967295L) | (((long) Float.floatToRawIntBits((float) Math.ceil(Float.intBitsToFloat((int) (jM8837f >> 32))))) << 32);
            long jM8817g = C6543c.m8817g(c20666g.f67143e, f11);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(C22829a.m29134b(Float.intBitsToFloat((int) (jM8817g >> 32))))) << 32) | (((long) Float.floatToRawIntBits(C22829a.m29134b(Float.intBitsToFloat((int) (jM8817g & 4294967295L))))) & 4294967295L);
            InterfaceC20698q interfaceC20698q = c20666g.f67147i;
            Shader shaderMo8653b = (interfaceC20698q == null || (abstractC7014vM27236a = C20687f.m27236a(interfaceC20698q)) == null) ? null : abstractC7014vM27236a instanceof AbstractC6987d0 ? ((AbstractC6987d0) abstractC7014vM27236a).mo8653b(jFloatToRawIntBits) : null;
            if (C4292f.m6471a(f12, f13) <= 0) {
                renderEffectCreateBlurEffect = RenderEffect.createOffsetEffect(0.0f, 0.0f);
                j10 = jFloatToRawIntBits;
            } else if (i10 < 33 || shaderMo8653b == null) {
                j10 = jFloatToRawIntBits;
                try {
                    float fMo6312A1 = ((InterfaceC4289c) C21004i.m27763a(c20692k, C21471o0.f69651h)).mo6312A1(f12);
                    renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fMo6312A1, fMo6312A1, C7008p.m9455a(c20666g.f67148j));
                } catch (IllegalArgumentException e10) {
                    throw new IllegalArgumentException(C1364j.m2297c("Error whilst calling RenderEffect.createBlurEffect. This is likely because this device does not support a blur radius of ", C4292f.m6473g(f12), "dp"), e10);
                }
            } else {
                float fMo6312A2 = ((InterfaceC4289c) C21004i.m27763a(c20692k, C21471o0.f69651h)).mo6312A1(f12);
                j10 = jFloatToRawIntBits;
                renderEffectCreateBlurEffect = RenderEffect.createChainEffect(C20669J.m27228b(fMo6312A2, jFloatToRawIntBits2, jFloatToRawIntBits, shaderMo8653b, true), C20669J.m27228b(fMo6312A2, jFloatToRawIntBits2, jFloatToRawIntBits, shaderMo8653b, false));
                C19981l.m26524f(renderEffectCreateBlurEffect, "createChainEffect(...)");
            }
            C19981l.m26522d(renderEffectCreateBlurEffect);
            Context context = (Context) C21004i.m27763a(c20692k, AndroidCompositionLocals_androidKt.f30409b);
            float f14 = c20666g.f67140b;
            float f15 = 0.005f;
            if (f14 >= 0.005f) {
                Bitmap bitmapM27229c = C20669J.m27229c(f14, context);
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                BitmapShader bitmapShader = new BitmapShader(bitmapM27229c, tileMode, tileMode);
                if (shaderMo8653b != null) {
                    RenderEffect renderEffectCreateShaderEffect2 = RenderEffect.createShaderEffect(shaderMo8653b);
                    RenderEffect renderEffectCreateShaderEffect3 = RenderEffect.createShaderEffect(bitmapShader);
                    BlendMode blendMode = BlendMode.SRC_IN;
                    renderEffectCreateShaderEffect = RenderEffect.createBlendModeEffect(renderEffectCreateShaderEffect2, renderEffectCreateShaderEffect3, BlendMode.SRC_IN);
                } else {
                    renderEffectCreateShaderEffect = RenderEffect.createShaderEffect(bitmapShader);
                }
                C19981l.m26522d(renderEffectCreateShaderEffect);
                BlendMode blendMode2 = BlendMode.DST_ATOP;
                renderEffectCreateBlurEffect = RenderEffect.createBlendModeEffect(renderEffectCreateShaderEffect, renderEffectCreateBlurEffect, BlendMode.DST_ATOP);
                C19981l.m26522d(renderEffectCreateBlurEffect);
            }
            for (C20707z c20707z : c20666g.f67144f) {
                if (c20707z.m27266a()) {
                    AbstractC7014v abstractC7014v = c20707z.f67279c;
                    Shader shaderMo8653b2 = (abstractC7014v == null || !(abstractC7014v instanceof AbstractC6987d0)) ? null : ((AbstractC6987d0) abstractC7014v).mo8653b(j10);
                    float f16 = c20666g.f67145g;
                    int i11 = c20707z.f67278b;
                    if (shaderMo8653b2 != null) {
                        RenderEffect renderEffectCreateShaderEffect4 = f16 >= 1.0f ? RenderEffect.createShaderEffect(shaderMo8653b2) : RenderEffect.createColorFilterEffect(new BlendModeColorFilter(C1255m.m2187L(C7017y.m9469b(C7017y.f23610g, f16)), BlendMode.SRC_IN), RenderEffect.createShaderEffect(shaderMo8653b2));
                        C19981l.m26522d(renderEffectCreateShaderEffect4);
                        if (shaderMo8653b != null) {
                            RenderEffect renderEffectCreateShaderEffect5 = RenderEffect.createShaderEffect(shaderMo8653b);
                            BlendMode blendMode3 = BlendMode.SRC_IN;
                            RenderEffect renderEffectCreateBlendModeEffect = RenderEffect.createBlendModeEffect(renderEffectCreateShaderEffect5, renderEffectCreateShaderEffect4, BlendMode.SRC_IN);
                            C19981l.m26524f(renderEffectCreateBlendModeEffect, "createBlendModeEffect(...)");
                            renderEffectCreateBlurEffect = C20669J.m27227a(renderEffectCreateBlurEffect, renderEffectCreateBlendModeEffect, C1118N.m1836i(i11), jFloatToRawIntBits2);
                        } else {
                            renderEffectCreateBlurEffect = C20669J.m27227a(renderEffectCreateBlurEffect, renderEffectCreateShaderEffect4, C1118N.m1836i(i11), jFloatToRawIntBits2);
                        }
                    } else {
                        f15 = f15;
                        long jM9469b = c20707z.f67277a;
                        if (f16 < 1.0f) {
                            jM9469b = C7017y.m9469b(jM9469b, C7017y.m9471d(jM9469b) * f16);
                        }
                        if (C7017y.m9471d(jM9469b) >= f15) {
                            if (shaderMo8653b != null) {
                                RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(C1255m.m2187L(jM9469b), BlendMode.SRC_IN), RenderEffect.createShaderEffect(shaderMo8653b));
                                C19981l.m26524f(renderEffectCreateColorFilterEffect, "createColorFilterEffect(...)");
                                renderEffectCreateBlurEffect = C20669J.m27227a(renderEffectCreateBlurEffect, renderEffectCreateColorFilterEffect, C1118N.m1836i(i11), jFloatToRawIntBits2);
                            } else {
                                renderEffectCreateBlurEffect = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(C1255m.m2187L(jM9469b), C1118N.m1836i(i11)), renderEffectCreateBlurEffect);
                                C19981l.m26522d(renderEffectCreateBlurEffect);
                            }
                        }
                    }
                    f15 = f15;
                } else {
                    f15 = f15;
                }
                f15 = f15;
            }
            abstractC6983b0 = null;
            BlendMode blendMode4 = BlendMode.DST_IN;
            AbstractC7014v abstractC7014v2 = c20666g.f67146h;
            if (abstractC7014v2 != null) {
                Shader shaderMo8653b3 = abstractC7014v2 instanceof AbstractC6987d0 ? ((AbstractC6987d0) abstractC7014v2).mo8653b(j10) : null;
                if (shaderMo8653b3 != null) {
                    RenderEffect renderEffectCreateShaderEffect6 = RenderEffect.createShaderEffect(shaderMo8653b3);
                    C19981l.m26524f(renderEffectCreateShaderEffect6, "createShaderEffect(...)");
                    renderEffectCreateBlurEffect = C20669J.m27227a(renderEffectCreateBlurEffect, renderEffectCreateShaderEffect6, blendMode4, jFloatToRawIntBits2);
                }
            }
            c7006n = new C7006n(renderEffectCreateBlurEffect);
        }
        if (c7006n == null) {
            return abstractC6983b0;
        }
        ((C20681W) r10.getValue()).m27232a(c20666g, c7006n);
        return c7006n;
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC6983b0 m27257c(C20692k getOrCreateRenderEffect, float f10, AbstractC7014v abstractC7014v, InterfaceC20698q.a aVar, int i10) {
        float fM27260f;
        AbstractC7014v abstractC7014v2;
        float fM27255a = m27255a(getOrCreateRenderEffect);
        if ((i10 & 2) != 0) {
            fM27260f = m27260f(getOrCreateRenderEffect);
            if (Float.isNaN(fM27260f)) {
                fM27260f = 0;
            }
        } else {
            fM27260f = f10;
        }
        float fM27261g = (i10 & 4) != 0 ? m27261g(getOrCreateRenderEffect) : 0.0f;
        List<C20707z> tints = (i10 & 8) != 0 ? m27262h(getOrCreateRenderEffect) : null;
        int i11 = 0;
        float f11 = fM27261g;
        float f12 = (i10 & 16) != 0 ? 1.0f : 0.0f;
        long j10 = getOrCreateRenderEffect.f67229Z;
        long j11 = getOrCreateRenderEffect.f67231b0;
        if ((i10 & 128) != 0) {
            getOrCreateRenderEffect.getClass();
            abstractC7014v2 = null;
        } else {
            abstractC7014v2 = abstractC7014v;
        }
        InterfaceC20698q.a aVar2 = (i10 & 256) != 0 ? null : aVar;
        if (C19981l.m26521c(getOrCreateRenderEffect.f67243n0, null)) {
            i11 = 3;
        }
        C19981l.m26525g(getOrCreateRenderEffect, "$this$getOrCreateRenderEffect");
        C19981l.m26525g(tints, "tints");
        C23421a.m29714b("HazeEffectNode-getOrCreateRenderEffect");
        try {
            return m27256b(getOrCreateRenderEffect, new C20666G(fM27260f, f11, fM27255a, j10, j11, tints, f12, abstractC7014v2, aVar2, i11));
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final long m27258d(C20692k c20692k) {
        C19981l.m26525g(c20692k, "<this>");
        long j10 = c20692k.f67234e0;
        if (j10 == 16) {
            j10 = c20692k.f67225V.f67269a;
        }
        return j10 != 16 ? j10 : c20692k.f67224U.f67269a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static final boolean m27259e(C20692k c20692k) {
        C19981l.m26525g(c20692k, "<this>");
        C20704w c20704w = c20692k.f67220L;
        if (c20704w != null) {
            return ((Boolean) c20704w.f67267b.getValue()).booleanValue();
        }
        float f10 = C20690i.f67217a;
        return Build.VERSION.SDK_INT >= 31;
    }

    /* JADX INFO: renamed from: f */
    public static final float m27260f(C20692k c20692k) {
        C19981l.m26525g(c20692k, "<this>");
        float f10 = c20692k.f67232c0;
        if (Float.isNaN(f10)) {
            f10 = c20692k.f67225V.f67271c;
        }
        return !Float.isNaN(f10) ? f10 : c20692k.f67224U.f67271c;
    }

    /* JADX INFO: renamed from: g */
    public static final float m27261g(C20692k c20692k) {
        C19981l.m26525g(c20692k, "<this>");
        float f10 = c20692k.f67233d0;
        if (0.0f > f10 || f10 > 1.0f) {
            f10 = c20692k.f67225V.f67272d;
        }
        return (0.0f > f10 || f10 > 1.0f) ? c20692k.f67224U.f67272d : f10;
    }

    /* JADX INFO: renamed from: h */
    public static final List<C20707z> m27262h(C20692k c20692k) {
        C19981l.m26525g(c20692k, "<this>");
        List<C20707z> list = c20692k.f67235f0;
        if (list.isEmpty()) {
            list = null;
        }
        if (list == null) {
            list = c20692k.f67225V.f67270b;
            if (list.isEmpty()) {
                list = null;
            }
            if (list == null) {
                List<C20707z> list2 = c20692k.f67224U.f67270b;
                List<C20707z> list3 = list2.isEmpty() ? null : list2;
                return list3 == null ? C10085x.f36819a : list3;
            }
        }
        return list;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m27263i(C20692k c20692k) {
        C19981l.m26525g(c20692k, "<this>");
        return c20692k.f67243n0 != null;
    }
}
