package p238L4;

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

/* JADX INFO: renamed from: L4.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3469k {

    /* JADX INFO: renamed from: A */
    public float f11712A;

    /* JADX INFO: renamed from: B */
    public float f11713B;

    /* JADX INFO: renamed from: C */
    public float f11714C;

    /* JADX INFO: renamed from: D */
    public float f11715D;

    /* JADX INFO: renamed from: E */
    public float f11716E;

    /* JADX INFO: renamed from: F */
    public float f11717F;

    /* JADX INFO: renamed from: G */
    public int f11718G;

    /* JADX INFO: renamed from: H */
    public int f11719H;

    /* JADX INFO: renamed from: I */
    public int f11720I;

    /* JADX INFO: renamed from: J */
    public int f11721J;

    /* JADX INFO: renamed from: K */
    public StaticLayout f11722K;

    /* JADX INFO: renamed from: L */
    public StaticLayout f11723L;

    /* JADX INFO: renamed from: M */
    public int f11724M;

    /* JADX INFO: renamed from: N */
    public int f11725N;

    /* JADX INFO: renamed from: O */
    public int f11726O;

    /* JADX INFO: renamed from: P */
    public Rect f11727P;

    /* JADX INFO: renamed from: Q */
    public final RectF f11728Q = new RectF();

    /* JADX INFO: renamed from: a */
    public final float f11729a;

    /* JADX INFO: renamed from: b */
    public final float f11730b;

    /* JADX INFO: renamed from: c */
    public final float f11731c;

    /* JADX INFO: renamed from: d */
    public final float f11732d;

    /* JADX INFO: renamed from: e */
    public final float f11733e;

    /* JADX INFO: renamed from: f */
    public final TextPaint f11734f;

    /* JADX INFO: renamed from: g */
    public final Paint f11735g;

    /* JADX INFO: renamed from: h */
    public final Paint f11736h;

    /* JADX INFO: renamed from: i */
    public final Paint f11737i;

    /* JADX INFO: renamed from: j */
    public CharSequence f11738j;

    /* JADX INFO: renamed from: k */
    public Layout.Alignment f11739k;

    /* JADX INFO: renamed from: l */
    public Bitmap f11740l;

    /* JADX INFO: renamed from: m */
    public float f11741m;

    /* JADX INFO: renamed from: n */
    public int f11742n;

    /* JADX INFO: renamed from: o */
    public int f11743o;

    /* JADX INFO: renamed from: p */
    public float f11744p;

    /* JADX INFO: renamed from: q */
    public int f11745q;

    /* JADX INFO: renamed from: r */
    public float f11746r;

    /* JADX INFO: renamed from: s */
    public float f11747s;

    /* JADX INFO: renamed from: t */
    public int f11748t;

    /* JADX INFO: renamed from: u */
    public int f11749u;

    /* JADX INFO: renamed from: v */
    public int f11750v;

    /* JADX INFO: renamed from: w */
    public int f11751w;

    /* JADX INFO: renamed from: x */
    public int f11752x;

    /* JADX INFO: renamed from: y */
    public float f11753y;

    /* JADX INFO: renamed from: z */
    public float f11754z;

    public C3469k(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f11733e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f11732d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f11729a = fRound;
        this.f11730b = fRound;
        this.f11731c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f11734f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f11735g = paint;
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint paint2 = new Paint();
        this.f11736h = paint2;
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.f11737i = paint3;
        paint3.setAntiAlias(true);
        paint3.setFilterBitmap(true);
    }

    /* JADX INFO: renamed from: a */
    public final void m5396a(Canvas canvas, boolean z10) {
        Canvas canvas2;
        if (!z10) {
            this.f11727P.getClass();
            this.f11740l.getClass();
            canvas.drawBitmap(this.f11740l, (Rect) null, this.f11727P, this.f11737i);
            return;
        }
        StaticLayout staticLayout = this.f11722K;
        StaticLayout staticLayout2 = this.f11723L;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.f11724M, this.f11725N);
        if (Color.alpha(this.f11750v) > 0) {
            Paint paint = this.f11735g;
            paint.setColor(this.f11750v);
            canvas2 = canvas;
            canvas2.drawRect(-this.f11726O, 0.0f, staticLayout.getWidth() + this.f11726O, staticLayout.getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        if (Color.alpha(this.f11749u) > 0) {
            Paint paint2 = this.f11736h;
            paint2.setColor(this.f11749u);
            RectF rectF = this.f11728Q;
            float f10 = this.f11717F;
            canvas2.drawRoundRect(rectF, f10, f10, paint2);
        }
        int i10 = this.f11752x;
        TextPaint textPaint = this.f11734f;
        if (i10 == 1) {
            textPaint.setStrokeJoin(Paint.Join.ROUND);
            textPaint.setStrokeWidth(this.f11729a);
            textPaint.setColor(this.f11751w);
            textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas2);
        } else {
            float f11 = this.f11730b;
            if (i10 == 2) {
                float f12 = this.f11731c;
                textPaint.setShadowLayer(f11, f12, f12, this.f11751w);
            } else if (i10 == 3 || i10 == 4) {
                boolean z11 = i10 == 3;
                int i11 = z11 ? -1 : this.f11751w;
                int i12 = z11 ? this.f11751w : -1;
                float f13 = f11 / 2.0f;
                textPaint.setColor(this.f11748t);
                textPaint.setStyle(Paint.Style.FILL);
                float f14 = -f13;
                textPaint.setShadowLayer(f11, f14, f14, i11);
                staticLayout2.draw(canvas2);
                textPaint.setShadowLayer(f11, f13, f13, i12);
            }
        }
        textPaint.setColor(this.f11748t);
        textPaint.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        textPaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas2.restoreToCount(iSave);
    }
}
