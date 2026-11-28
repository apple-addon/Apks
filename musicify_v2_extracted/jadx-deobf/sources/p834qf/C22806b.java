package p834qf;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import nf.C20870a;
import p037Bf.C0388j;
import p037Bf.C0389k;
import p037Bf.InterfaceC0381c;
import p771n2.C20727a;

/* JADX INFO: renamed from: qf.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22806b extends Drawable {

    /* JADX INFO: renamed from: b */
    public final Paint f76016b;

    /* JADX INFO: renamed from: h */
    public float f76022h;

    /* JADX INFO: renamed from: i */
    public int f76023i;

    /* JADX INFO: renamed from: j */
    public int f76024j;

    /* JADX INFO: renamed from: k */
    public int f76025k;

    /* JADX INFO: renamed from: l */
    public int f76026l;

    /* JADX INFO: renamed from: m */
    public int f76027m;

    /* JADX INFO: renamed from: o */
    public C0388j f76029o;

    /* JADX INFO: renamed from: p */
    public ColorStateList f76030p;

    /* JADX INFO: renamed from: a */
    public final C0389k f76015a = C0389k.a.f1369a;

    /* JADX INFO: renamed from: c */
    public final Path f76017c = new Path();

    /* JADX INFO: renamed from: d */
    public final Rect f76018d = new Rect();

    /* JADX INFO: renamed from: e */
    public final RectF f76019e = new RectF();

    /* JADX INFO: renamed from: f */
    public final RectF f76020f = new RectF();

    /* JADX INFO: renamed from: g */
    public final a f76021g = new a();

    /* JADX INFO: renamed from: n */
    public boolean f76028n = true;

    /* JADX INFO: renamed from: qf.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Drawable.ConstantState {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return C22806b.this;
        }
    }

    public C22806b(C0388j c0388j) {
        this.f76029o = c0388j;
        Paint paint = new Paint(1);
        this.f76016b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z10 = this.f76028n;
        Paint paint = this.f76016b;
        Rect rect = this.f76018d;
        if (z10) {
            copyBounds(rect);
            float fHeight = this.f76022h / rect.height();
            paint.setShader(new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{C20727a.m27291g(this.f76023i, this.f76027m), C20727a.m27291g(this.f76024j, this.f76027m), C20727a.m27291g(C20727a.m27293i(this.f76024j, 0), this.f76027m), C20727a.m27291g(C20727a.m27293i(this.f76026l, 0), this.f76027m), C20727a.m27291g(this.f76026l, this.f76027m), C20727a.m27291g(this.f76025k, this.f76027m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP));
            this.f76028n = false;
        }
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        copyBounds(rect);
        RectF rectF = this.f76019e;
        rectF.set(rect);
        InterfaceC0381c interfaceC0381c = this.f76029o.f1337e;
        RectF rectF2 = this.f76020f;
        rectF2.set(getBounds());
        float fMin = Math.min(interfaceC0381c.mo650a(rectF2), rectF.width() / 2.0f);
        C0388j c0388j = this.f76029o;
        rectF2.set(getBounds());
        if (c0388j.m681f(rectF2)) {
            rectF.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(rectF, fMin, fMin, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f76021g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f76022h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public final void getOutline(Outline outline) {
        C0388j c0388j = this.f76029o;
        RectF rectF = this.f76020f;
        rectF.set(getBounds());
        if (c0388j.m681f(rectF)) {
            InterfaceC0381c interfaceC0381c = this.f76029o.f1337e;
            rectF.set(getBounds());
            outline.setRoundRect(getBounds(), interfaceC0381c.mo650a(rectF));
            return;
        }
        Rect rect = this.f76018d;
        copyBounds(rect);
        RectF rectF2 = this.f76019e;
        rectF2.set(rect);
        C0388j c0388j2 = this.f76029o;
        Path path = this.f76017c;
        this.f76015a.m690a(c0388j2, 1.0f, rectF2, null, path);
        C20870a.a.m27438a(outline, path);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        C0388j c0388j = this.f76029o;
        RectF rectF = this.f76020f;
        rectF.set(getBounds());
        if (!c0388j.m681f(rectF)) {
            return true;
        }
        int iRound = Math.round(this.f76022h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f76030p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f76028n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f76030p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f76027m)) != this.f76027m) {
            this.f76028n = true;
            this.f76027m = colorForState;
        }
        if (this.f76028n) {
            invalidateSelf();
        }
        return this.f76028n;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f76016b.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f76016b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
