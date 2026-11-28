package p385S7;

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

/* JADX INFO: renamed from: S7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5751a {

    /* JADX INFO: renamed from: A */
    public float f19392A;

    /* JADX INFO: renamed from: B */
    public float f19393B;

    /* JADX INFO: renamed from: C */
    public int f19394C;

    /* JADX INFO: renamed from: D */
    public int f19395D;

    /* JADX INFO: renamed from: E */
    public int f19396E;

    /* JADX INFO: renamed from: F */
    public int f19397F;

    /* JADX INFO: renamed from: G */
    public StaticLayout f19398G;

    /* JADX INFO: renamed from: H */
    public int f19399H;

    /* JADX INFO: renamed from: I */
    public int f19400I;

    /* JADX INFO: renamed from: J */
    public int f19401J;

    /* JADX INFO: renamed from: K */
    public Rect f19402K;

    /* JADX INFO: renamed from: a */
    public final RectF f19403a = new RectF();

    /* JADX INFO: renamed from: b */
    public final float f19404b;

    /* JADX INFO: renamed from: c */
    public final float f19405c;

    /* JADX INFO: renamed from: d */
    public final float f19406d;

    /* JADX INFO: renamed from: e */
    public final float f19407e;

    /* JADX INFO: renamed from: f */
    public final float f19408f;

    /* JADX INFO: renamed from: g */
    public final float f19409g;

    /* JADX INFO: renamed from: h */
    public final TextPaint f19410h;

    /* JADX INFO: renamed from: i */
    public final Paint f19411i;

    /* JADX INFO: renamed from: j */
    public CharSequence f19412j;

    /* JADX INFO: renamed from: k */
    public Layout.Alignment f19413k;

    /* JADX INFO: renamed from: l */
    public Bitmap f19414l;

    /* JADX INFO: renamed from: m */
    public float f19415m;

    /* JADX INFO: renamed from: n */
    public int f19416n;

    /* JADX INFO: renamed from: o */
    public int f19417o;

    /* JADX INFO: renamed from: p */
    public float f19418p;

    /* JADX INFO: renamed from: q */
    public int f19419q;

    /* JADX INFO: renamed from: r */
    public float f19420r;

    /* JADX INFO: renamed from: s */
    public float f19421s;

    /* JADX INFO: renamed from: t */
    public boolean f19422t;

    /* JADX INFO: renamed from: u */
    public boolean f19423u;

    /* JADX INFO: renamed from: v */
    public int f19424v;

    /* JADX INFO: renamed from: w */
    public int f19425w;

    /* JADX INFO: renamed from: x */
    public int f19426x;

    /* JADX INFO: renamed from: y */
    public int f19427y;

    /* JADX INFO: renamed from: z */
    public int f19428z;

    public C5751a(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f19409g = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f19408f = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f19404b = fRound;
        this.f19405c = fRound;
        this.f19406d = fRound;
        this.f19407e = fRound;
        TextPaint textPaint = new TextPaint();
        this.f19410h = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f19411i = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
    }

    /* JADX INFO: renamed from: a */
    public final void m8301a(Canvas canvas, boolean z10) {
        Canvas canvas2;
        if (!z10) {
            canvas.drawBitmap(this.f19414l, (Rect) null, this.f19402K, (Paint) null);
            return;
        }
        StaticLayout staticLayout = this.f19398G;
        if (staticLayout == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.f19399H, this.f19400I);
        int iAlpha = Color.alpha(this.f19426x);
        Paint paint = this.f19411i;
        if (iAlpha > 0) {
            paint.setColor(this.f19426x);
            canvas2 = canvas;
            canvas2.drawRect(-this.f19401J, 0.0f, staticLayout.getWidth() + this.f19401J, staticLayout.getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        if (Color.alpha(this.f19425w) > 0) {
            paint.setColor(this.f19425w);
            float lineTop = staticLayout.getLineTop(0);
            int lineCount = staticLayout.getLineCount();
            for (int i10 = 0; i10 < lineCount; i10++) {
                RectF rectF = this.f19403a;
                rectF.left = staticLayout.getLineLeft(i10) - this.f19401J;
                rectF.right = staticLayout.getLineRight(i10) + this.f19401J;
                rectF.top = lineTop;
                lineTop = staticLayout.getLineBottom(i10);
                rectF.bottom = lineTop;
                float f10 = this.f19404b;
                canvas2.drawRoundRect(rectF, f10, f10, paint);
            }
        }
        int i11 = this.f19428z;
        TextPaint textPaint = this.f19410h;
        if (i11 == 1) {
            textPaint.setStrokeJoin(Paint.Join.ROUND);
            textPaint.setStrokeWidth(this.f19405c);
            textPaint.setColor(this.f19427y);
            textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout.draw(canvas2);
        } else {
            float f11 = this.f19406d;
            if (i11 == 2) {
                float f12 = this.f19407e;
                textPaint.setShadowLayer(f11, f12, f12, this.f19427y);
            } else if (i11 == 3 || i11 == 4) {
                boolean z11 = i11 == 3;
                int i12 = z11 ? -1 : this.f19427y;
                int i13 = z11 ? this.f19427y : -1;
                float f13 = f11 / 2.0f;
                textPaint.setColor(this.f19424v);
                textPaint.setStyle(Paint.Style.FILL);
                float f14 = -f13;
                textPaint.setShadowLayer(f11, f14, f14, i12);
                staticLayout.draw(canvas2);
                textPaint.setShadowLayer(f11, f13, f13, i13);
            }
        }
        textPaint.setColor(this.f19424v);
        textPaint.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        textPaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas2.restoreToCount(iSave);
    }
}
