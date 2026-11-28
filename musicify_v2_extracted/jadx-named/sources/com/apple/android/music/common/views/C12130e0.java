package com.apple.android.music.common.views;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import com.apple.android.music.utils.C15493F;

/* JADX INFO: renamed from: com.apple.android.music.common.views.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12130e0 extends C12081H {

    /* JADX INFO: renamed from: b */
    public Bitmap f43784b;

    /* JADX INFO: renamed from: c */
    public Bitmap f43785c;

    /* JADX INFO: renamed from: d */
    public Paint f43786d;

    /* JADX INFO: renamed from: e */
    public Paint f43787e;

    /* JADX INFO: renamed from: f */
    public int f43788f;

    @Override // com.apple.android.music.common.views.C12081H, com.apple.android.music.common.views.InterfaceC12132f0
    /* JADX INFO: renamed from: a */
    public final void mo16150a(Canvas canvas) {
        Bitmap bitmap = this.f43784b;
        if (bitmap != null && !bitmap.isRecycled()) {
            canvas.drawBitmap(this.f43784b, 0.0f, 0.0f, this.f43786d);
        }
        Bitmap bitmap2 = this.f43785c;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        canvas.drawBitmap(this.f43785c, 0.0f, 0.0f, this.f43787e);
    }

    @Override // com.apple.android.music.common.views.C12081H, com.apple.android.music.common.views.InterfaceC12132f0
    /* JADX INFO: renamed from: d */
    public final void mo16153d(int i10, int i11) {
        if (this.f43784b == null || this.f43785c == null) {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            this.f43784b = Bitmap.createBitmap(i10, i11, config);
            this.f43785c = Bitmap.createBitmap(i10, i11, config);
            int iM19325e = C15493F.m19325e(0.32f, -16777216);
            float f10 = i10 / 2;
            float f11 = this.f43788f;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            LinearGradient linearGradient = new LinearGradient(f10, 0.0f, f10, f11, iM19325e, 0, tileMode);
            float f12 = i11;
            LinearGradient linearGradient2 = new LinearGradient(f10, f12, f10, i11 - this.f43788f, iM19325e, 0, tileMode);
            Paint paint = new Paint();
            this.f43786d = paint;
            paint.setShader(linearGradient);
            Paint paint2 = new Paint();
            this.f43787e = paint2;
            paint2.setShader(linearGradient2);
            Canvas canvas = new Canvas(this.f43784b);
            float f13 = i10;
            canvas.drawRect(0.0f, 0.0f, f13, f12, this.f43786d);
            canvas.setBitmap(this.f43785c);
            canvas.drawRect(0.0f, 0.0f, f13, f12, this.f43787e);
        }
    }
}
