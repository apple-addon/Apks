package p878t5;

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
import p177I6.C2282P;
import p788o3.C21044b;

/* JADX INFO: renamed from: t5.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23285d extends Drawable implements Animatable {

    /* JADX INFO: renamed from: g */
    public static final LinearInterpolator f77813g = new LinearInterpolator();

    /* JADX INFO: renamed from: h */
    public static final C21044b f77814h = new C21044b();

    /* JADX INFO: renamed from: j */
    public static final int[] f77815j = {-16777216};

    /* JADX INFO: renamed from: a */
    public final a f77816a;

    /* JADX INFO: renamed from: b */
    public float f77817b;

    /* JADX INFO: renamed from: c */
    public final Resources f77818c;

    /* JADX INFO: renamed from: d */
    public final ValueAnimator f77819d;

    /* JADX INFO: renamed from: e */
    public float f77820e;

    /* JADX INFO: renamed from: f */
    public boolean f77821f;

    /* JADX INFO: renamed from: t5.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final RectF f77822a = new RectF();

        /* JADX INFO: renamed from: b */
        public final Paint f77823b;

        /* JADX INFO: renamed from: c */
        public final Paint f77824c;

        /* JADX INFO: renamed from: d */
        public final Paint f77825d;

        /* JADX INFO: renamed from: e */
        public float f77826e;

        /* JADX INFO: renamed from: f */
        public float f77827f;

        /* JADX INFO: renamed from: g */
        public float f77828g;

        /* JADX INFO: renamed from: h */
        public float f77829h;

        /* JADX INFO: renamed from: i */
        public int[] f77830i;

        /* JADX INFO: renamed from: j */
        public int f77831j;

        /* JADX INFO: renamed from: k */
        public float f77832k;

        /* JADX INFO: renamed from: l */
        public float f77833l;

        /* JADX INFO: renamed from: m */
        public float f77834m;

        /* JADX INFO: renamed from: n */
        public boolean f77835n;

        /* JADX INFO: renamed from: o */
        public Path f77836o;

        /* JADX INFO: renamed from: p */
        public float f77837p;

        /* JADX INFO: renamed from: q */
        public float f77838q;

        /* JADX INFO: renamed from: r */
        public int f77839r;

        /* JADX INFO: renamed from: s */
        public int f77840s;

        /* JADX INFO: renamed from: t */
        public int f77841t;

        /* JADX INFO: renamed from: u */
        public int f77842u;

        public a() {
            Paint paint = new Paint();
            this.f77823b = paint;
            Paint paint2 = new Paint();
            this.f77824c = paint2;
            Paint paint3 = new Paint();
            this.f77825d = paint3;
            this.f77826e = 0.0f;
            this.f77827f = 0.0f;
            this.f77828g = 0.0f;
            this.f77829h = 5.0f;
            this.f77837p = 1.0f;
            this.f77841t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        /* JADX INFO: renamed from: a */
        public final void m29600a(int i10) {
            this.f77831j = i10;
            this.f77842u = this.f77830i[i10];
        }
    }

    public C23285d(Context context) {
        context.getClass();
        this.f77818c = context.getResources();
        a aVar = new a();
        this.f77816a = aVar;
        aVar.f77830i = f77815j;
        aVar.m29600a(0);
        aVar.f77829h = 2.5f;
        aVar.f77823b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new C23283b(this, aVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f77813g);
        valueAnimatorOfFloat.addListener(new C23284c(this, aVar));
        this.f77819d = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: d */
    public static void m29596d(float f10, a aVar) {
        if (f10 <= 0.75f) {
            aVar.f77842u = aVar.f77830i[aVar.f77831j];
            return;
        }
        float f11 = (f10 - 0.75f) / 0.25f;
        int[] iArr = aVar.f77830i;
        int i10 = aVar.f77831j;
        int i11 = iArr[i10];
        int i12 = iArr[(i10 + 1) % iArr.length];
        int i13 = (i11 >> 24) & 255;
        int i14 = (i11 >> 16) & 255;
        int i15 = (i11 >> 8) & 255;
        int i16 = i11 & 255;
        aVar.f77842u = ((i13 + ((int) ((((i12 >> 24) & 255) - i13) * f11))) << 24) | ((i14 + ((int) ((((i12 >> 16) & 255) - i14) * f11))) << 16) | ((i15 + ((int) ((((i12 >> 8) & 255) - i15) * f11))) << 8) | (i16 + ((int) (f11 * ((i12 & 255) - i16))));
    }

    /* JADX INFO: renamed from: a */
    public final void m29597a(float f10, a aVar, boolean z10) {
        float interpolation;
        float interpolation2;
        if (this.f77821f) {
            m29596d(f10, aVar);
            float fFloor = (float) (Math.floor(aVar.f77834m / 0.8f) + 1.0d);
            float f11 = aVar.f77832k;
            float f12 = aVar.f77833l;
            aVar.f77826e = (((f12 - 0.01f) - f11) * f10) + f11;
            aVar.f77827f = f12;
            float f13 = aVar.f77834m;
            aVar.f77828g = C2282P.m3637a(fFloor, f13, f10, f13);
            return;
        }
        if (f10 != 1.0f || z10) {
            float f14 = aVar.f77834m;
            C21044b c21044b = f77814h;
            if (f10 < 0.5f) {
                interpolation = aVar.f77832k;
                interpolation2 = (c21044b.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float f15 = aVar.f77832k + 0.79f;
                interpolation = f15 - (((1.0f - c21044b.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = f15;
            }
            float f16 = (0.20999998f * f10) + f14;
            float f17 = (f10 + this.f77820e) * 216.0f;
            aVar.f77826e = interpolation;
            aVar.f77827f = interpolation2;
            aVar.f77828g = f16;
            this.f77817b = f17;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m29598b(float f10, float f11, float f12, float f13) {
        float f14 = this.f77818c.getDisplayMetrics().density;
        float f15 = f11 * f14;
        a aVar = this.f77816a;
        aVar.f77829h = f15;
        aVar.f77823b.setStrokeWidth(f15);
        aVar.f77838q = f10 * f14;
        aVar.m29600a(0);
        aVar.f77839r = (int) (f12 * f14);
        aVar.f77840s = (int) (f13 * f14);
    }

    /* JADX INFO: renamed from: c */
    public final void m29599c(int i10) {
        if (i10 == 0) {
            m29598b(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            m29598b(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f77817b, bounds.exactCenterX(), bounds.exactCenterY());
        a aVar = this.f77816a;
        RectF rectF = aVar.f77822a;
        float f10 = aVar.f77838q;
        float fMin = (aVar.f77829h / 2.0f) + f10;
        if (f10 <= 0.0f) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((aVar.f77839r * aVar.f77837p) / 2.0f, aVar.f77829h / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f11 = aVar.f77826e;
        float f12 = aVar.f77828g;
        float f13 = (f11 + f12) * 360.0f;
        float f14 = ((aVar.f77827f + f12) * 360.0f) - f13;
        Paint paint = aVar.f77823b;
        paint.setColor(aVar.f77842u);
        paint.setAlpha(aVar.f77841t);
        float f15 = aVar.f77829h / 2.0f;
        rectF.inset(f15, f15);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, aVar.f77825d);
        float f16 = -f15;
        rectF.inset(f16, f16);
        canvas.drawArc(rectF, f13, f14, false, paint);
        if (aVar.f77835n) {
            Path path = aVar.f77836o;
            if (path == null) {
                Path path2 = new Path();
                aVar.f77836o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f17 = (aVar.f77839r * aVar.f77837p) / 2.0f;
            aVar.f77836o.moveTo(0.0f, 0.0f);
            aVar.f77836o.lineTo(aVar.f77839r * aVar.f77837p, 0.0f);
            Path path3 = aVar.f77836o;
            float f18 = aVar.f77839r;
            float f19 = aVar.f77837p;
            path3.lineTo((f18 * f19) / 2.0f, aVar.f77840s * f19);
            aVar.f77836o.offset((rectF.centerX() + fMin2) - f17, (aVar.f77829h / 2.0f) + rectF.centerY());
            aVar.f77836o.close();
            Paint paint2 = aVar.f77824c;
            paint2.setColor(aVar.f77842u);
            paint2.setAlpha(aVar.f77841t);
            canvas.save();
            canvas.rotate(f13 + f14, rectF.centerX(), rectF.centerY());
            canvas.drawPath(aVar.f77836o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f77816a.f77841t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f77819d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f77816a.f77841t = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f77816a.f77823b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f77819d.cancel();
        a aVar = this.f77816a;
        float f10 = aVar.f77826e;
        aVar.f77832k = f10;
        float f11 = aVar.f77827f;
        aVar.f77833l = f11;
        aVar.f77834m = aVar.f77828g;
        if (f11 != f10) {
            this.f77821f = true;
            this.f77819d.setDuration(666L);
            this.f77819d.start();
            return;
        }
        aVar.m29600a(0);
        aVar.f77832k = 0.0f;
        aVar.f77833l = 0.0f;
        aVar.f77834m = 0.0f;
        aVar.f77826e = 0.0f;
        aVar.f77827f = 0.0f;
        aVar.f77828g = 0.0f;
        this.f77819d.setDuration(1332L);
        this.f77819d.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f77819d.cancel();
        this.f77817b = 0.0f;
        a aVar = this.f77816a;
        if (aVar.f77835n) {
            aVar.f77835n = false;
        }
        aVar.m29600a(0);
        aVar.f77832k = 0.0f;
        aVar.f77833l = 0.0f;
        aVar.f77834m = 0.0f;
        aVar.f77826e = 0.0f;
        aVar.f77827f = 0.0f;
        aVar.f77828g = 0.0f;
        invalidateSelf();
    }
}
