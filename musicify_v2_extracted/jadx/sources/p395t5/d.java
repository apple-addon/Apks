package p395t5;

import I6.P;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import p293o3.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends Drawable implements Animatable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final LinearInterpolator f76069g = new LinearInterpolator();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f76070h = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f76071j = {-16777216};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f76072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f76073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Resources f76074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ValueAnimator f76075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f76076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f76077f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RectF f76078a = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Paint f76079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Paint f76080c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Paint f76081d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f76082e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f76083f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f76084g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f76085h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int[] f76086i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f76087j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f76088k;
        public float l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f76089m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f76090n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Path f76091o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f76092p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public float f76093q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f76094r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f76095s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f76096t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f76097u;

        public a() {
            Paint paint = new Paint();
            this.f76079b = paint;
            Paint paint2 = new Paint();
            this.f76080c = paint2;
            Paint paint3 = new Paint();
            this.f76081d = paint3;
            this.f76082e = 0.0f;
            this.f76083f = 0.0f;
            this.f76084g = 0.0f;
            this.f76085h = 5.0f;
            this.f76092p = 1.0f;
            this.f76096t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        public final void a(int i10) {
            this.f76087j = i10;
            this.f76097u = this.f76086i[i10];
        }
    }

    public d(Context context) {
        context.getClass();
        this.f76074c = context.getResources();
        a aVar = new a();
        this.f76072a = aVar;
        aVar.f76086i = f76071j;
        aVar.a(0);
        aVar.f76085h = 2.5f;
        aVar.f76079b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new b(this, aVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f76069g);
        valueAnimatorOfFloat.addListener(new c(this, aVar));
        this.f76075d = valueAnimatorOfFloat;
    }

    public static void d(float f10, a aVar) {
        if (f10 <= 0.75f) {
            aVar.f76097u = aVar.f76086i[aVar.f76087j];
            return;
        }
        float f11 = (f10 - 0.75f) / 0.25f;
        int[] iArr = aVar.f76086i;
        int i10 = aVar.f76087j;
        int i11 = iArr[i10];
        int i12 = iArr[(i10 + 1) % iArr.length];
        int i13 = (i11 >> 24) & 255;
        int i14 = (i11 >> 16) & 255;
        int i15 = (i11 >> 8) & 255;
        int i16 = i11 & 255;
        aVar.f76097u = ((i13 + ((int) ((((i12 >> 24) & 255) - i13) * f11))) << 24) | ((i14 + ((int) ((((i12 >> 16) & 255) - i14) * f11))) << 16) | ((i15 + ((int) ((((i12 >> 8) & 255) - i15) * f11))) << 8) | (i16 + ((int) (f11 * ((i12 & 255) - i16))));
    }

    public final void a(float f10, a aVar, boolean z10) {
        float interpolation;
        float interpolation2;
        if (this.f76077f) {
            d(f10, aVar);
            float fFloor = (float) (Math.floor(aVar.f76089m / 0.8f) + 1.0d);
            float f11 = aVar.f76088k;
            float f12 = aVar.l;
            aVar.f76082e = (((f12 - 0.01f) - f11) * f10) + f11;
            aVar.f76083f = f12;
            float f13 = aVar.f76089m;
            aVar.f76084g = P.a(fFloor, f13, f10, f13);
            return;
        }
        if (f10 != 1.0f || z10) {
            float f14 = aVar.f76089m;
            b bVar = f76070h;
            if (f10 < 0.5f) {
                interpolation = aVar.f76088k;
                interpolation2 = (bVar.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float f15 = aVar.f76088k + 0.79f;
                interpolation = f15 - (((1.0f - bVar.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = f15;
            }
            float f16 = (0.20999998f * f10) + f14;
            float f17 = (f10 + this.f76076e) * 216.0f;
            aVar.f76082e = interpolation;
            aVar.f76083f = interpolation2;
            aVar.f76084g = f16;
            this.f76073b = f17;
        }
    }

    public final void b(float f10, float f11, float f12, float f13) {
        float f14 = this.f76074c.getDisplayMetrics().density;
        float f15 = f11 * f14;
        a aVar = this.f76072a;
        aVar.f76085h = f15;
        aVar.f76079b.setStrokeWidth(f15);
        aVar.f76093q = f10 * f14;
        aVar.a(0);
        aVar.f76094r = (int) (f12 * f14);
        aVar.f76095s = (int) (f13 * f14);
    }

    public final void c(int i10) {
        if (i10 == 0) {
            b(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            b(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f76073b, bounds.exactCenterX(), bounds.exactCenterY());
        a aVar = this.f76072a;
        RectF rectF = aVar.f76078a;
        float f10 = aVar.f76093q;
        float fMin = (aVar.f76085h / 2.0f) + f10;
        if (f10 <= 0.0f) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((aVar.f76094r * aVar.f76092p) / 2.0f, aVar.f76085h / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f11 = aVar.f76082e;
        float f12 = aVar.f76084g;
        float f13 = (f11 + f12) * 360.0f;
        float f14 = ((aVar.f76083f + f12) * 360.0f) - f13;
        Paint paint = aVar.f76079b;
        paint.setColor(aVar.f76097u);
        paint.setAlpha(aVar.f76096t);
        float f15 = aVar.f76085h / 2.0f;
        rectF.inset(f15, f15);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, aVar.f76081d);
        float f16 = -f15;
        rectF.inset(f16, f16);
        canvas.drawArc(rectF, f13, f14, false, paint);
        if (aVar.f76090n) {
            Path path = aVar.f76091o;
            if (path == null) {
                Path path2 = new Path();
                aVar.f76091o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f17 = (aVar.f76094r * aVar.f76092p) / 2.0f;
            aVar.f76091o.moveTo(0.0f, 0.0f);
            aVar.f76091o.lineTo(aVar.f76094r * aVar.f76092p, 0.0f);
            Path path3 = aVar.f76091o;
            float f18 = aVar.f76094r;
            float f19 = aVar.f76092p;
            path3.lineTo((f18 * f19) / 2.0f, aVar.f76095s * f19);
            aVar.f76091o.offset((rectF.centerX() + fMin2) - f17, (aVar.f76085h / 2.0f) + rectF.centerY());
            aVar.f76091o.close();
            Paint paint2 = aVar.f76080c;
            paint2.setColor(aVar.f76097u);
            paint2.setAlpha(aVar.f76096t);
            canvas.save();
            canvas.rotate(f13 + f14, rectF.centerX(), rectF.centerY());
            canvas.drawPath(aVar.f76091o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f76072a.f76096t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f76075d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f76072a.f76096t = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f76072a.f76079b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f76075d.cancel();
        a aVar = this.f76072a;
        float f10 = aVar.f76082e;
        aVar.f76088k = f10;
        float f11 = aVar.f76083f;
        aVar.l = f11;
        aVar.f76089m = aVar.f76084g;
        if (f11 != f10) {
            this.f76077f = true;
            this.f76075d.setDuration(666L);
            this.f76075d.start();
            return;
        }
        aVar.a(0);
        aVar.f76088k = 0.0f;
        aVar.l = 0.0f;
        aVar.f76089m = 0.0f;
        aVar.f76082e = 0.0f;
        aVar.f76083f = 0.0f;
        aVar.f76084g = 0.0f;
        this.f76075d.setDuration(1332L);
        this.f76075d.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f76075d.cancel();
        this.f76073b = 0.0f;
        a aVar = this.f76072a;
        if (aVar.f76090n) {
            aVar.f76090n = false;
        }
        aVar.a(0);
        aVar.f76088k = 0.0f;
        aVar.l = 0.0f;
        aVar.f76089m = 0.0f;
        aVar.f76082e = 0.0f;
        aVar.f76083f = 0.0f;
        aVar.f76084g = 0.0f;
        invalidateSelf();
    }
}
