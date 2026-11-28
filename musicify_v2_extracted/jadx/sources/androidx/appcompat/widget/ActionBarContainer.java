package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.apple.android.music.R;
import com.google.android.exoplayer2.util.Log;
import p330q.C5723b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f29516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f29517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f29518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f29519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f29520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f29521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f29522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f29523h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f29524j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f29525k;

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    public static int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f29520e;
        if (drawable != null && drawable.isStateful()) {
            this.f29520e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f29521f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f29521f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f29522g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f29522g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f29517b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f29520e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f29521f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f29522g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f29518c = findViewById(R.id.action_bar);
        this.f29519d = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f29516a || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048 A[PHI: r0
      0x0048: PHI (r0v8 boolean) = (r0v1 boolean), (r0v1 boolean), (r0v0 boolean) binds: [B:31:0x00a5, B:33:0x00a9, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Drawable drawable;
        super.onLayout(z10, i10, i11, i12, i13);
        b bVar = this.f29517b;
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = (bVar == null || bVar.getVisibility() == 8) ? false : true;
        if (bVar != null && bVar.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bVar.getLayoutParams();
            int measuredHeight2 = measuredHeight - bVar.getMeasuredHeight();
            int i14 = layoutParams.bottomMargin;
            bVar.layout(i10, measuredHeight2 - i14, i12, measuredHeight - i14);
        }
        if (this.f29523h) {
            Drawable drawable2 = this.f29522g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z11 = z12;
            }
        } else {
            if (this.f29520e != null) {
                if (this.f29518c.getVisibility() == 0) {
                    this.f29520e.setBounds(this.f29518c.getLeft(), this.f29518c.getTop(), this.f29518c.getRight(), this.f29518c.getBottom());
                } else {
                    View view = this.f29519d;
                    if (view == null || view.getVisibility() != 0) {
                        this.f29520e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f29520e.setBounds(this.f29519d.getLeft(), this.f29519d.getTop(), this.f29519d.getRight(), this.f29519d.getBottom());
                    }
                }
                z12 = true;
            }
            this.f29524j = z13;
            if (!z13 || (drawable = this.f29521f) == null) {
                z11 = z12;
            } else {
                drawable.setBounds(bVar.getLeft(), bVar.getTop(), bVar.getRight(), bVar.getBottom());
            }
        }
        if (z11) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int iA;
        int i12;
        if (this.f29518c == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i12 = this.f29525k) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i12, View.MeasureSpec.getSize(i11)), Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        if (this.f29518c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        b bVar = this.f29517b;
        if (bVar == null || bVar.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        View view = this.f29518c;
        if (view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0) {
            View view2 = this.f29519d;
            iA = (view2 == null || view2.getVisibility() == 8 || view2.getMeasuredHeight() == 0) ? 0 : a(this.f29519d);
        } else {
            iA = a(this.f29518c);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(a(this.f29517b) + iA, mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i11) : Log.LOG_LEVEL_OFF));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f29520e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f29520e);
        }
        this.f29520e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f29518c;
            if (view != null) {
                this.f29520e.setBounds(view.getLeft(), this.f29518c.getTop(), this.f29518c.getRight(), this.f29518c.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f29523h ? !(this.f29520e != null || this.f29521f != null) : this.f29522g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f29522g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f29522g);
        }
        this.f29522g = drawable;
        boolean z10 = this.f29523h;
        boolean z11 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z10 && (drawable2 = this.f29522g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z10 ? !(this.f29520e != null || this.f29521f != null) : this.f29522g == null) {
            z11 = true;
        }
        setWillNotDraw(z11);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f29521f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f29521f);
        }
        this.f29521f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f29524j && (drawable2 = this.f29521f) != null) {
                drawable2.setBounds(this.f29517b.getLeft(), this.f29517b.getTop(), this.f29517b.getRight(), this.f29517b.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f29523h ? !(this.f29520e != null || this.f29521f != null) : this.f29522g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(b bVar) {
        b bVar2 = this.f29517b;
        if (bVar2 != null) {
            removeView(bVar2);
        }
        this.f29517b = bVar;
        if (bVar != null) {
            addView(bVar);
            ViewGroup.LayoutParams layoutParams = bVar.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            bVar.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z10) {
        this.f29516a = z10;
        setDescendantFocusability(z10 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f29520e;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.f29521f;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.f29522g;
        if (drawable3 != null) {
            drawable3.setVisible(z10, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f29520e;
        boolean z10 = this.f29523h;
        if (drawable == drawable2 && !z10) {
            return true;
        }
        if (drawable == this.f29521f && this.f29524j) {
            return true;
        }
        return (drawable == this.f29522g && z10) || super.verifyDrawable(drawable);
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C5723b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p191j.a.f59944a);
        boolean z10 = false;
        this.f29520e = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f29521f = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f29525k = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f29523h = true;
            this.f29522g = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f29523h ? !(this.f29520e != null || this.f29521f != null) : this.f29522g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }
}
