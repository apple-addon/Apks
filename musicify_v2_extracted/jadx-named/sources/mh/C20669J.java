package mh;

import ai.C8535l;
import ai.EnumC8536m;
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
import kotlin.jvm.internal.C19981l;
import p002A1.C0026g;
import p093E5.C1000b;
import p293O.C4157H;
import p419U0.C6543c;
import p438V0.InterfaceC6976W;
import p722k.C19618m;

/* JADX INFO: renamed from: mh.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20669J {

    /* JADX INFO: renamed from: a */
    public static final Object f67149a = C8535l.m11030a(EnumC8536m.NONE, new C4157H(6));

    /* JADX INFO: renamed from: a */
    public static final RenderEffect m27227a(RenderEffect renderEffect, RenderEffect renderEffect2, BlendMode blendMode, long j10) {
        if ((9223372034707292159L & j10) != 9205357640488583168L && !C6543c.m8812b(j10, 0L)) {
            renderEffect2 = RenderEffect.createOffsetEffect(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), renderEffect2);
            C19981l.m26524f(renderEffect2, "createOffsetEffect(...)");
        }
        RenderEffect renderEffectCreateBlendModeEffect = RenderEffect.createBlendModeEffect(renderEffect, renderEffect2, blendMode);
        C19981l.m26524f(renderEffectCreateBlendModeEffect, "createBlendModeEffect(...)");
        return renderEffectCreateBlendModeEffect;
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v6, types: [ai.k, java.lang.Object] */
    /* JADX INFO: renamed from: b */
    public static final RenderEffect m27228b(float f10, long j10, long j11, Shader shader, boolean z10) {
        C0026g.m88b();
        RuntimeShader runtimeShaderM26162a = C19618m.m26162a(z10 ? (String) C20699r.f67253a.getValue() : (String) C20699r.f67254b.getValue());
        runtimeShaderM26162a.setFloatUniform("blurRadius", f10);
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        runtimeShaderM26162a.setFloatUniform("crop", Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i10), Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat(i11));
        runtimeShaderM26162a.setInputShader("mask", shader);
        RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShaderM26162a, GetTracksResponseConstants.RESPONSE_KEY_CONTENT);
        C19981l.m26524f(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
        return renderEffectCreateRuntimeShaderEffect;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [ai.k, java.lang.Object] */
    /* JADX INFO: renamed from: c */
    public static Bitmap m27229c(float f10, Context context) {
        Object obj;
        C19981l.m26525g(context, "<this>");
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L);
        ?? r10 = f67149a;
        C20686e c20686e = (C20686e) ((C20681W) r10.getValue()).f67200b.get(Long.valueOf(jFloatToRawIntBits));
        if (c20686e != null) {
            c20686e.f67209b = System.currentTimeMillis();
            obj = c20686e.f67208a;
        } else {
            obj = null;
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.haze_noise);
        C19981l.m26524f(bitmapDecodeResource, "decodeResource(...)");
        C1000b c1000b = C20662C.f67132a;
        InterfaceC6976W interfaceC6976WM27222a = C20662C.m27222a(c1000b);
        try {
            interfaceC6976WM27222a.mo9382r(f10);
            interfaceC6976WM27222a.mo9380h();
            interfaceC6976WM27222a.mo9374b(3);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (bitmapDecodeResource.getWidth() * 1.0f), (int) (bitmapDecodeResource.getHeight() * 1.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            int iSave = canvas.save();
            canvas.scale(1.0f, 1.0f, 0.0f, 0.0f);
            try {
                canvas.drawBitmap(bitmapDecodeResource, 0.0f, 0.0f, interfaceC6976WM27222a.mo9376d());
                canvas.restoreToCount(iSave);
                interfaceC6976WM27222a.mo9376d().reset();
                c1000b.m1720a(interfaceC6976WM27222a);
                ((C20681W) r10.getValue()).m27232a(Long.valueOf(jFloatToRawIntBits), bitmapCreateBitmap);
                return bitmapCreateBitmap;
            } catch (Throwable th2) {
                canvas.restoreToCount(iSave);
                throw th2;
            }
        } catch (Throwable th3) {
            interfaceC6976WM27222a.mo9376d().reset();
            c1000b.m1720a(interfaceC6976WM27222a);
            throw th3;
        }
    }
}
