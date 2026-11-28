package p442vf;

import Bd.c;
import F2.a;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends h<q> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f77714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f77715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f77716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f77717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f77718f;

    public final void b(Canvas canvas, Paint paint, float f10, float f11, int i10, int i11, int i12) {
        float f12;
        float fE = c.e(f10, 0.0f, 1.0f);
        float fE2 = c.e(f11, 0.0f, 1.0f);
        float fD = C5335f0.D(1.0f - this.f77718f, 1.0f, fE);
        float fD2 = C5335f0.D(1.0f - this.f77718f, 1.0f, fE2);
        int iE = (int) ((c.e(fD, 0.0f, 0.01f) * i11) / 0.01f);
        float fE3 = 1.0f - c.e(fD2, 0.99f, 1.0f);
        float f13 = this.f77714b;
        int i13 = (int) ((fD * f13) + iE);
        int i14 = (int) ((fD2 * f13) - ((int) ((fE3 * i12) / 0.01f)));
        float f14 = (-f13) / 2.0f;
        if (i13 <= i14) {
            float f15 = this.f77716d;
            float f16 = i13 + f15;
            float f17 = i14 - f15;
            float f18 = f15 * 2.0f;
            paint.setColor(i10);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(this.f77715c);
            if (f16 >= f17) {
                c(canvas, paint, new PointF(f16 + f14, 0.0f), new PointF(f17 + f14, 0.0f), f18, this.f77715c);
                return;
            }
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(this.f77717e ? Paint.Cap.ROUND : Paint.Cap.BUTT);
            float f19 = f16 + f14;
            float f20 = f17 + f14;
            canvas.drawLine(f19, 0.0f, f20, 0.0f, paint);
            if (this.f77717e || this.f77716d <= 0.0f) {
                return;
            }
            paint.setStyle(Paint.Style.FILL);
            if (f16 > 0.0f) {
                f12 = f18;
                c(canvas, paint, new PointF(f19, 0.0f), null, f12, this.f77715c);
            } else {
                f12 = f18;
            }
            if (f17 < this.f77714b) {
                c(canvas, paint, new PointF(f20, 0.0f), null, f12, this.f77715c);
            }
        }
    }

    public final void c(Canvas canvas, Paint paint, PointF pointF, PointF pointF2, float f10, float f11) {
        float fMin = Math.min(f11, this.f77715c);
        float f12 = f10 / 2.0f;
        float fMin2 = Math.min(f12, (this.f77716d * fMin) / this.f77715c);
        RectF rectF = new RectF((-f10) / 2.0f, (-fMin) / 2.0f, f12, fMin / 2.0f);
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        if (pointF2 != null) {
            canvas.translate(pointF2.x, pointF2.y);
            Path path = new Path();
            path.addRoundRect(rectF, fMin2, fMin2, Path.Direction.CCW);
            canvas.clipPath(path);
            canvas.translate(-pointF2.x, -pointF2.y);
        }
        canvas.translate(pointF.x, pointF.y);
        canvas.drawRoundRect(rectF, fMin2, fMin2, paint);
        canvas.restore();
    }

    public final void d(Canvas canvas, Paint paint, float f10, float f11, int i10, int i11, int i12) {
        b(canvas, paint, f10, f11, a.d(i10, i11), i12, i12);
    }
}
