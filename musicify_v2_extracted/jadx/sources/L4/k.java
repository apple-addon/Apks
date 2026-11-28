package L4;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f11580A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public float f11581B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public float f11582C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public float f11583D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public float f11584E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public float f11585F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f11586G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f11587H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f11588I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f11589J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public StaticLayout f11590K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public StaticLayout f11591L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f11592M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f11593N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f11594O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public Rect f11595P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final RectF f11596Q = new RectF();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f11598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f11599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f11600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f11601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextPaint f11602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f11603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f11604h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f11605i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f11606j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Layout.Alignment f11607k;
    public Bitmap l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11608m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11609n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11610o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f11611p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11612q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f11613r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f11614s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f11615t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f11616u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f11617v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f11618x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f11619y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f11620z;

    public k(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f11601e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f11600d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f11597a = fRound;
        this.f11598b = fRound;
        this.f11599c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f11602f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f11603g = paint;
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint paint2 = new Paint();
        this.f11604h = paint2;
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.f11605i = paint3;
        paint3.setAntiAlias(true);
        paint3.setFilterBitmap(true);
    }

    public final void a(Canvas canvas, boolean z10) {
        Canvas canvas2;
        if (!z10) {
            this.f11595P.getClass();
            this.l.getClass();
            canvas.drawBitmap(this.l, (Rect) null, this.f11595P, this.f11605i);
            return;
        }
        StaticLayout staticLayout = this.f11590K;
        StaticLayout staticLayout2 = this.f11591L;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.f11592M, this.f11593N);
        if (Color.alpha(this.f11617v) > 0) {
            Paint paint = this.f11603g;
            paint.setColor(this.f11617v);
            canvas2 = canvas;
            canvas2.drawRect(-this.f11594O, 0.0f, staticLayout.getWidth() + this.f11594O, staticLayout.getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        if (Color.alpha(this.f11616u) > 0) {
            Paint paint2 = this.f11604h;
            paint2.setColor(this.f11616u);
            RectF rectF = this.f11596Q;
            float f10 = this.f11585F;
            canvas2.drawRoundRect(rectF, f10, f10, paint2);
        }
        int i10 = this.f11618x;
        TextPaint textPaint = this.f11602f;
        if (i10 == 1) {
            textPaint.setStrokeJoin(Paint.Join.ROUND);
            textPaint.setStrokeWidth(this.f11597a);
            textPaint.setColor(this.w);
            textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas2);
        } else {
            float f11 = this.f11598b;
            if (i10 == 2) {
                float f12 = this.f11599c;
                textPaint.setShadowLayer(f11, f12, f12, this.w);
            } else if (i10 == 3 || i10 == 4) {
                boolean z11 = i10 == 3;
                int i11 = z11 ? -1 : this.w;
                int i12 = z11 ? this.w : -1;
                float f13 = f11 / 2.0f;
                textPaint.setColor(this.f11615t);
                textPaint.setStyle(Paint.Style.FILL);
                float f14 = -f13;
                textPaint.setShadowLayer(f11, f14, f14, i11);
                staticLayout2.draw(canvas2);
                textPaint.setShadowLayer(f11, f13, f13, i12);
            }
        }
        textPaint.setColor(this.f11615t);
        textPaint.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        textPaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas2.restoreToCount(iSave);
    }
}
