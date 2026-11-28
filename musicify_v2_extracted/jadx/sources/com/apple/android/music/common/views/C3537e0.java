package com.apple.android.music.common.views;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: renamed from: com.apple.android.music.common.views.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3537e0 extends H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bitmap f42578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap f42579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Paint f42580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f42581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f42582f;

    @Override // com.apple.android.music.common.views.H, com.apple.android.music.common.views.InterfaceC3539f0
    public final void a(Canvas canvas) {
        Bitmap bitmap = this.f42578b;
        if (bitmap != null && !bitmap.isRecycled()) {
            canvas.drawBitmap(this.f42578b, 0.0f, 0.0f, this.f42580d);
        }
        Bitmap bitmap2 = this.f42579c;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        canvas.drawBitmap(this.f42579c, 0.0f, 0.0f, this.f42581e);
    }

    @Override // com.apple.android.music.common.views.H, com.apple.android.music.common.views.InterfaceC3539f0
    public final void d(int i10, int i11) {
        if (this.f42578b == null || this.f42579c == null) {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            this.f42578b = Bitmap.createBitmap(i10, i11, config);
            this.f42579c = Bitmap.createBitmap(i10, i11, config);
            int iE = com.apple.android.music.utils.F.e(0.32f, -16777216);
            float f10 = i10 / 2;
            float f11 = this.f42582f;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            LinearGradient linearGradient = new LinearGradient(f10, 0.0f, f10, f11, iE, 0, tileMode);
            float f12 = i11;
            LinearGradient linearGradient2 = new LinearGradient(f10, f12, f10, i11 - this.f42582f, iE, 0, tileMode);
            Paint paint = new Paint();
            this.f42580d = paint;
            paint.setShader(linearGradient);
            Paint paint2 = new Paint();
            this.f42581e = paint2;
            paint2.setShader(linearGradient2);
            Canvas canvas = new Canvas(this.f42578b);
            float f13 = i10;
            canvas.drawRect(0.0f, 0.0f, f13, f12, this.f42580d);
            canvas.setBitmap(this.f42579c);
            canvas.drawRect(0.0f, 0.0f, f13, f12, this.f42581e);
        }
    }
}
