package com.google.android.material.imageview;

import Bf.g;
import Bf.j;
import Bf.k;
import Bf.n;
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
import p330q.C5736o;
import p480xf.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ShapeableImageView extends C5736o implements n {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Path f54866H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final int f54867L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final int f54868M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int f54869Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final int f54870T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final int f54871U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f54872V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f54873W;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f54874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f54875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f54876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f54877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f54878h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f54879j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f54880k;
    public g l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public j f54881x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f54882y;

    /* JADX INFO: compiled from: MusicApp */
    @TargetApi(21)
    public class a extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f54883a = new Rect();

        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            ShapeableImageView shapeableImageView = ShapeableImageView.this;
            if (shapeableImageView.f54881x == null) {
                return;
            }
            if (shapeableImageView.l == null) {
                shapeableImageView.l = new g(shapeableImageView.f54881x);
            }
            RectF rectF = shapeableImageView.f54875e;
            Rect rect = this.f54883a;
            rectF.round(rect);
            shapeableImageView.l.setBounds(rect);
            shapeableImageView.l.getOutline(outline);
        }
    }

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    public int getContentPaddingBottom() {
        return this.f54870T;
    }

    public final int getContentPaddingEnd() {
        int i10 = this.f54872V;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        return i() ? this.f54867L : this.f54869Q;
    }

    public int getContentPaddingLeft() {
        int i10;
        int i11;
        if (this.f54871U != Integer.MIN_VALUE || this.f54872V != Integer.MIN_VALUE) {
            if (i() && (i11 = this.f54872V) != Integer.MIN_VALUE) {
                return i11;
            }
            if (!i() && (i10 = this.f54871U) != Integer.MIN_VALUE) {
                return i10;
            }
        }
        return this.f54867L;
    }

    public int getContentPaddingRight() {
        int i10;
        int i11;
        if (this.f54871U != Integer.MIN_VALUE || this.f54872V != Integer.MIN_VALUE) {
            if (i() && (i11 = this.f54871U) != Integer.MIN_VALUE) {
                return i11;
            }
            if (!i() && (i10 = this.f54872V) != Integer.MIN_VALUE) {
                return i10;
            }
        }
        return this.f54869Q;
    }

    public final int getContentPaddingStart() {
        int i10 = this.f54871U;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        return i() ? this.f54869Q : this.f54867L;
    }

    public int getContentPaddingTop() {
        return this.f54868M;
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

    @Override // Bf.n
    public j getShapeAppearanceModel() {
        return this.f54881x;
    }

    public ColorStateList getStrokeColor() {
        return this.f54880k;
    }

    public float getStrokeWidth() {
        return this.f54882y;
    }

    public final boolean i() {
        return getLayoutDirection() == 1;
    }

    public final void j(int i10, int i11) {
        RectF rectF = this.f54875e;
        rectF.set(getPaddingLeft(), getPaddingTop(), i10 - getPaddingRight(), i11 - getPaddingBottom());
        j jVar = this.f54881x;
        Path path = this.f54879j;
        this.f54874d.a(jVar, 1.0f, rectF, null, path);
        Path path2 = this.f54866H;
        path2.rewind();
        path2.addPath(path);
        RectF rectF2 = this.f54876f;
        rectF2.set(0.0f, 0.0f, i10, i11);
        path2.addRect(rectF2, Path.Direction.CCW);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f54866H, this.f54878h);
        if (this.f54880k == null) {
            return;
        }
        Paint paint = this.f54877g;
        paint.setStrokeWidth(this.f54882y);
        int colorForState = this.f54880k.getColorForState(getDrawableState(), this.f54880k.getDefaultColor());
        if (this.f54882y <= 0.0f || colorForState == 0) {
            return;
        }
        paint.setColor(colorForState);
        canvas.drawPath(this.f54879j, paint);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (!this.f54873W && isLayoutDirectionResolved()) {
            this.f54873W = true;
            if (!isPaddingRelative() && this.f54871U == Integer.MIN_VALUE && this.f54872V == Integer.MIN_VALUE) {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            } else {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        j(i10, i11);
    }

    @Override // android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(getContentPaddingLeft() + i10, getContentPaddingTop() + i11, getContentPaddingRight() + i12, getContentPaddingBottom() + i13);
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(getContentPaddingStart() + i10, getContentPaddingTop() + i11, getContentPaddingEnd() + i12, getContentPaddingBottom() + i13);
    }

    @Override // Bf.n
    public void setShapeAppearanceModel(j jVar) {
        this.f54881x = jVar;
        g gVar = this.l;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(jVar);
        }
        j(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f54880k = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i10) {
        setStrokeColor(p235l2.a.b(getContext(), i10));
    }

    public void setStrokeWidth(float f10) {
        if (this.f54882y != f10) {
            this.f54882y = f10;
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
        super(If.a.a(context, attributeSet, i10, R.style.Widget_MaterialComponents_ShapeableImageView), attributeSet, i10);
        this.f54874d = k.a.f1381a;
        this.f54879j = new Path();
        this.f54873W = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f54878h = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f54875e = new RectF();
        this.f54876f = new RectF();
        this.f54866H = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, We.a.f25023S, i10, R.style.Widget_MaterialComponents_ShapeableImageView);
        setLayerType(2, null);
        this.f54880k = c.a(context2, typedArrayObtainStyledAttributes, 9);
        this.f54882y = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f54867L = dimensionPixelSize;
        this.f54868M = dimensionPixelSize;
        this.f54869Q = dimensionPixelSize;
        this.f54870T = dimensionPixelSize;
        this.f54867L = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
        this.f54868M = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, dimensionPixelSize);
        this.f54869Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
        this.f54870T = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, dimensionPixelSize);
        this.f54871U = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, Integer.MIN_VALUE);
        this.f54872V = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f54877g = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f54881x = j.c(context2, attributeSet, i10, R.style.Widget_MaterialComponents_ShapeableImageView).a();
        setOutlineProvider(new a());
    }
}
