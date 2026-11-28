package p268mh;

import A1.g;
import E5.b;
import O.H;
import U0.c;
import V0.W;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import com.apple.android.music.R;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import p020ai.l;
import p020ai.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f65493a = l.a(m.NONE, new H(6));

    public static final RenderEffect a(RenderEffect renderEffect, RenderEffect renderEffect2, BlendMode blendMode, long j10) {
        if ((9223372034707292159L & j10) != 9205357640488583168L && !c.b(j10, 0L)) {
            renderEffect2 = RenderEffect.createOffsetEffect(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), renderEffect2);
            kotlin.jvm.internal.l.f(renderEffect2, "createOffsetEffect(...)");
        }
        RenderEffect renderEffectCreateBlendModeEffect = RenderEffect.createBlendModeEffect(renderEffect, renderEffect2, blendMode);
        kotlin.jvm.internal.l.f(renderEffectCreateBlendModeEffect, "createBlendModeEffect(...)");
        return renderEffectCreateBlendModeEffect;
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v6, types: [ai.k, java.lang.Object] */
    public static final RenderEffect b(float f10, long j10, long j11, Shader shader, boolean z10) {
        g.b();
        RuntimeShader runtimeShaderA = p212k.m.a(z10 ? (String) r.f65597a.getValue() : (String) r.f65598b.getValue());
        runtimeShaderA.setFloatUniform("blurRadius", f10);
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        runtimeShaderA.setFloatUniform("crop", Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i10), Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat(i11));
        runtimeShaderA.setInputShader("mask", shader);
        RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderA, GetTracksResponseConstants.RESPONSE_KEY_CONTENT);
        kotlin.jvm.internal.l.f(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
        return renderEffectCreateRuntimeShaderEffect;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [ai.k, java.lang.Object] */
    public static Bitmap c(float f10, Context context) {
        Object obj;
        kotlin.jvm.internal.l.g(context, "<this>");
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L);
        ?? r10 = f65493a;
        C5508e c5508e = (C5508e) ((W) r10.getValue()).f65544b.get(Long.valueOf(jFloatToRawIntBits));
        if (c5508e != null) {
            c5508e.f65553b = System.currentTimeMillis();
            obj = c5508e.f65552a;
        } else {
            obj = null;
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.haze_noise);
        kotlin.jvm.internal.l.f(bitmapDecodeResource, "decodeResource(...)");
        b bVar = C.f65476a;
        W wA = C.a(bVar);
        try {
            wA.r(f10);
            wA.h();
            wA.b(3);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (bitmapDecodeResource.getWidth() * 1.0f), (int) (bitmapDecodeResource.getHeight() * 1.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            int iSave = canvas.save();
            canvas.scale(1.0f, 1.0f, 0.0f, 0.0f);
            try {
                canvas.drawBitmap(bitmapDecodeResource, 0.0f, 0.0f, wA.d());
                canvas.restoreToCount(iSave);
                wA.d().reset();
                bVar.a(wA);
                ((W) r10.getValue()).a(Long.valueOf(jFloatToRawIntBits), bitmapCreateBitmap);
                return bitmapCreateBitmap;
            } catch (Throwable th2) {
                canvas.restoreToCount(iSave);
                throw th2;
            }
        } catch (Throwable th3) {
            wA.d().reset();
            bVar.a(wA);
            throw th3;
        }
    }
}
