package S7;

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
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f19147A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public float f19148B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f19149C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f19150D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f19151E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f19152F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public StaticLayout f19153G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f19154H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f19155I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f19156J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public Rect f19157K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f19158a = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f19159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f19160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f19161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f19162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f19163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f19164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextPaint f19165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f19166i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f19167j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Layout.Alignment f19168k;
    public Bitmap l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f19169m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f19170n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f19171o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f19172p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f19173q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f19174r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f19175s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f19176t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f19177u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f19178v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f19179x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f19180y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f19181z;

    public a(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f19164g = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f19163f = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f19159b = fRound;
        this.f19160c = fRound;
        this.f19161d = fRound;
        this.f19162e = fRound;
        TextPaint textPaint = new TextPaint();
        this.f19165h = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f19166i = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
    }

    public final void a(Canvas canvas, boolean z10) {
        Canvas canvas2;
        if (!z10) {
            canvas.drawBitmap(this.l, (Rect) null, this.f19157K, (Paint) null);
            return;
        }
        StaticLayout staticLayout = this.f19153G;
        if (staticLayout == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.f19154H, this.f19155I);
        int iAlpha = Color.alpha(this.f19179x);
        Paint paint = this.f19166i;
        if (iAlpha > 0) {
            paint.setColor(this.f19179x);
            canvas2 = canvas;
            canvas2.drawRect(-this.f19156J, 0.0f, staticLayout.getWidth() + this.f19156J, staticLayout.getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        if (Color.alpha(this.w) > 0) {
            paint.setColor(this.w);
            float lineTop = staticLayout.getLineTop(0);
            int lineCount = staticLayout.getLineCount();
            for (int i10 = 0; i10 < lineCount; i10++) {
                RectF rectF = this.f19158a;
                rectF.left = staticLayout.getLineLeft(i10) - this.f19156J;
                rectF.right = staticLayout.getLineRight(i10) + this.f19156J;
                rectF.top = lineTop;
                lineTop = staticLayout.getLineBottom(i10);
                rectF.bottom = lineTop;
                float f10 = this.f19159b;
                canvas2.drawRoundRect(rectF, f10, f10, paint);
            }
        }
        int i11 = this.f19181z;
        TextPaint textPaint = this.f19165h;
        if (i11 == 1) {
            textPaint.setStrokeJoin(Paint.Join.ROUND);
            textPaint.setStrokeWidth(this.f19160c);
            textPaint.setColor(this.f19180y);
            textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout.draw(canvas2);
        } else {
            float f11 = this.f19161d;
            if (i11 == 2) {
                float f12 = this.f19162e;
                textPaint.setShadowLayer(f11, f12, f12, this.f19180y);
            } else if (i11 == 3 || i11 == 4) {
                boolean z11 = i11 == 3;
                int i12 = z11 ? -1 : this.f19180y;
                int i13 = z11 ? this.f19180y : -1;
                float f13 = f11 / 2.0f;
                textPaint.setColor(this.f19178v);
                textPaint.setStyle(Paint.Style.FILL);
                float f14 = -f13;
                textPaint.setShadowLayer(f11, f14, f14, i12);
                staticLayout.draw(canvas2);
                textPaint.setShadowLayer(f11, f13, f13, i13);
            }
        }
        textPaint.setColor(this.f19178v);
        textPaint.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        textPaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas2.restoreToCount(iSave);
    }
}
