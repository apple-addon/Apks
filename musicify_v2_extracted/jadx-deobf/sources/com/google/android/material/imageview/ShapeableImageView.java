package com.google.android.material.imageview;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.apple.android.music.R;
import p037Bf.C0385g;
import p037Bf.C0388j;
import p037Bf.C0389k;
import p037Bf.InterfaceC0392n;
import p186If.C2395a;
import p472We.C7477a;
import p742l2.C20117a;
import p821q.C21717o;
import p956xf.C25116c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ShapeableImageView extends C21717o implements InterfaceC0392n {

    /* JADX INFO: renamed from: H */
    public final Path f56326H;

    /* JADX INFO: renamed from: L */
    public final int f56327L;

    /* JADX INFO: renamed from: M */
    public final int f56328M;

    /* JADX INFO: renamed from: Q */
    public final int f56329Q;

    /* JADX INFO: renamed from: T */
    public final int f56330T;

    /* JADX INFO: renamed from: U */
    public final int f56331U;

    /* JADX INFO: renamed from: V */
    public final int f56332V;

    /* JADX INFO: renamed from: W */
    public boolean f56333W;

    /* JADX INFO: renamed from: d */
    public final C0389k f56334d;

    /* JADX INFO: renamed from: e */
    public final RectF f56335e;

    /* JADX INFO: renamed from: f */
    public final RectF f56336f;

    /* JADX INFO: renamed from: g */
    public final Paint f56337g;

    /* JADX INFO: renamed from: h */
    public final Paint f56338h;

    /* JADX INFO: renamed from: j */
    public final Path f56339j;

    /* JADX INFO: renamed from: k */
    public ColorStateList f56340k;

    /* JADX INFO: renamed from: l */
    public C0385g f56341l;

    /* JADX INFO: renamed from: x */
    public C0388j f56342x;

    /* JADX INFO: renamed from: y */
    public float f56343y;

    /* JADX INFO: renamed from: com.google.android.material.imageview.ShapeableImageView$a */
    /* JADX INFO: compiled from: MusicApp */
    @TargetApi(21)
    public class C17632a extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a */
        public final Rect f56344a = new Rect();

        public C17632a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            ShapeableImageView shapeableImageView = ShapeableImageView.this;
            if (shapeableImageView.f56342x == null) {
                return;
            }
            if (shapeableImageView.f56341l == null) {
                shapeableImageView.f56341l = new C0385g(shapeableImageView.f56342x);
            }
            RectF rectF = shapeableImageView.f56335e;
            Rect rect = this.f56344a;
            rectF.round(rect);
            shapeableImageView.f56341l.setBounds(rect);
            shapeableImageView.f56341l.getOutline(outline);
        }
    }

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    public int getContentPaddingBottom() {
        return this.f56330T;
    }

    public final int getContentPaddingEnd() {
        int i10 = this.f56332V;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        return m22442i() ? this.f56327L : this.f56329Q;
    }

    public int getContentPaddingLeft() {
        int i10;
        int i11;
        if (this.f56331U != Integer.MIN_VALUE || this.f56332V != Integer.MIN_VALUE) {
            if (m22442i() && (i11 = this.f56332V) != Integer.MIN_VALUE) {
                return i11;
            }
            if (!m22442i() && (i10 = this.f56331U) != Integer.MIN_VALUE) {
                return i10;
            }
        }
        return this.f56327L;
    }

    public int getContentPaddingRight() {
        int i10;
        int i11;
        if (this.f56331U != Integer.MIN_VALUE || this.f56332V != Integer.MIN_VALUE) {
            if (m22442i() && (i11 = this.f56331U) != Integer.MIN_VALUE) {
                return i11;
            }
            if (!m22442i() && (i10 = this.f56332V) != Integer.MIN_VALUE) {
                return i10;
            }
        }
        return this.f56329Q;
    }

    public final int getContentPaddingStart() {
        int i10 = this.f56331U;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        return m22442i() ? this.f56329Q : this.f56327L;
    }

    public int getContentPaddingTop() {
        return this.f56328M;
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    @Override // p037Bf.InterfaceC0392n
    public C0388j getShapeAppearanceModel() {
        return this.f56342x;
    }

    public ColorStateList getStrokeColor() {
        return this.f56340k;
    }

    public float getStrokeWidth() {
        return this.f56343y;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m22442i() {
        return getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: j */
    public final void m22443j(int i10, int i11) {
        RectF rectF = this.f56335e;
        rectF.set(getPaddingLeft(), getPaddingTop(), i10 - getPaddingRight(), i11 - getPaddingBottom());
        C0388j c0388j = this.f56342x;
        Path path = this.f56339j;
        this.f56334d.m690a(c0388j, 1.0f, rectF, null, path);
        Path path2 = this.f56326H;
        path2.rewind();
        path2.addPath(path);
        RectF rectF2 = this.f56336f;
        rectF2.set(0.0f, 0.0f, i10, i11);
        path2.addRect(rectF2, Path.Direction.CCW);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f56326H, this.f56338h);
        if (this.f56340k == null) {
            return;
        }
        Paint paint = this.f56337g;
        paint.setStrokeWidth(this.f56343y);
        int colorForState = this.f56340k.getColorForState(getDrawableState(), this.f56340k.getDefaultColor());
        if (this.f56343y <= 0.0f || colorForState == 0) {
            return;
        }
        paint.setColor(colorForState);
        canvas.drawPath(this.f56339j, paint);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (!this.f56333W && isLayoutDirectionResolved()) {
            this.f56333W = true;
            if (!isPaddingRelative() && this.f56331U == Integer.MIN_VALUE && this.f56332V == Integer.MIN_VALUE) {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            } else {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        m22443j(i10, i11);
    }

    @Override // android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(getContentPaddingLeft() + i10, getContentPaddingTop() + i11, getContentPaddingRight() + i12, getContentPaddingBottom() + i13);
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(getContentPaddingStart() + i10, getContentPaddingTop() + i11, getContentPaddingEnd() + i12, getContentPaddingBottom() + i13);
    }

    @Override // p037Bf.InterfaceC0392n
    public void setShapeAppearanceModel(C0388j c0388j) {
        this.f56342x = c0388j;
        C0385g c0385g = this.f56341l;
        if (c0385g != null) {
            c0385g.setShapeAppearanceModel(c0388j);
        }
        m22443j(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f56340k = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i10) {
        setStrokeColor(C20117a.m26662b(getContext(), i10));
    }

    public void setStrokeWidth(float f10) {
        if (this.f56343y != f10) {
            this.f56343y = f10;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i10) {
        setStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet, int i10) {
        super(C2395a.m3770a(context, attributeSet, i10, R.style.Widget_MaterialComponents_ShapeableImageView), attributeSet, i10);
        this.f56334d = C0389k.a.f1369a;
        this.f56339j = new Path();
        this.f56333W = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f56338h = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f56335e = new RectF();
        this.f56336f = new RectF();
        this.f56326H = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C7477a.f25358S, i10, R.style.Widget_MaterialComponents_ShapeableImageView);
        setLayerType(2, null);
        this.f56340k = C25116c.m31232a(context2, typedArrayObtainStyledAttributes, 9);
        this.f56343y = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f56327L = dimensionPixelSize;
        this.f56328M = dimensionPixelSize;
        this.f56329Q = dimensionPixelSize;
        this.f56330T = dimensionPixelSize;
        this.f56327L = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
        this.f56328M = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, dimensionPixelSize);
        this.f56329Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
        this.f56330T = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, dimensionPixelSize);
        this.f56331U = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, Integer.MIN_VALUE);
        this.f56332V = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f56337g = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f56342x = C0388j.m678c(context2, attributeSet, i10, R.style.Widget_MaterialComponents_ShapeableImageView).m684a();
        setOutlineProvider(new C17632a());
    }
}
