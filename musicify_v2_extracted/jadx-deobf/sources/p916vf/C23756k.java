package p916vf;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import la.C20236f0;
import p035Bd.C0354c;
import p111F2.C1236a;

/* JADX INFO: renamed from: vf.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23756k extends AbstractC23753h<C23762q> {

    /* JADX INFO: renamed from: b */
    public float f79475b;

    /* JADX INFO: renamed from: c */
    public float f79476c;

    /* JADX INFO: renamed from: d */
    public float f79477d;

    /* JADX INFO: renamed from: e */
    public boolean f79478e;

    /* JADX INFO: renamed from: f */
    public float f79479f;

    /* JADX INFO: renamed from: b */
    public final void m30113b(Canvas canvas, Paint paint, float f10, float f11, int i10, int i11, int i12) {
        float f12;
        float fM561e = C0354c.m561e(f10, 0.0f, 1.0f);
        float fM561e2 = C0354c.m561e(f11, 0.0f, 1.0f);
        float fM26713D = C20236f0.m26713D(1.0f - this.f79479f, 1.0f, fM561e);
        float fM26713D2 = C20236f0.m26713D(1.0f - this.f79479f, 1.0f, fM561e2);
        int iM561e = (int) ((C0354c.m561e(fM26713D, 0.0f, 0.01f) * i11) / 0.01f);
        float fM561e3 = 1.0f - C0354c.m561e(fM26713D2, 0.99f, 1.0f);
        float f13 = this.f79475b;
        int i13 = (int) ((fM26713D * f13) + iM561e);
        int i14 = (int) ((fM26713D2 * f13) - ((int) ((fM561e3 * i12) / 0.01f)));
        float f14 = (-f13) / 2.0f;
        if (i13 <= i14) {
            float f15 = this.f79477d;
            float f16 = i13 + f15;
            float f17 = i14 - f15;
            float f18 = f15 * 2.0f;
            paint.setColor(i10);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(this.f79476c);
            if (f16 >= f17) {
                m30114c(canvas, paint, new PointF(f16 + f14, 0.0f), new PointF(f17 + f14, 0.0f), f18, this.f79476c);
                return;
            }
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(this.f79478e ? Paint.Cap.ROUND : Paint.Cap.BUTT);
            float f19 = f16 + f14;
            float f20 = f17 + f14;
            canvas.drawLine(f19, 0.0f, f20, 0.0f, paint);
            if (this.f79478e || this.f79477d <= 0.0f) {
                return;
            }
            paint.setStyle(Paint.Style.FILL);
            if (f16 > 0.0f) {
                f12 = f18;
                m30114c(canvas, paint, new PointF(f19, 0.0f), null, f12, this.f79476c);
            } else {
                f12 = f18;
            }
            if (f17 < this.f79475b) {
                m30114c(canvas, paint, new PointF(f20, 0.0f), null, f12, this.f79476c);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m30114c(Canvas canvas, Paint paint, PointF pointF, PointF pointF2, float f10, float f11) {
        float fMin = Math.min(f11, this.f79476c);
        float f12 = f10 / 2.0f;
        float fMin2 = Math.min(f12, (this.f79477d * fMin) / this.f79476c);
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

    /* JADX INFO: renamed from: d */
    public final void m30115d(Canvas canvas, Paint paint, float f10, float f11, int i10, int i11, int i12) {
        m30113b(canvas, paint, f10, f11, C1236a.m2152d(i10, i11), i12, i12);
    }
}
