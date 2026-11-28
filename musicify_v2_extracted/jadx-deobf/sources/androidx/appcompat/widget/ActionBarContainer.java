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
import p701j.C19253a;
import p821q.C21700b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public boolean f29944a;

    /* JADX INFO: renamed from: b */
    public C8658b f29945b;

    /* JADX INFO: renamed from: c */
    public View f29946c;

    /* JADX INFO: renamed from: d */
    public View f29947d;

    /* JADX INFO: renamed from: e */
    public Drawable f29948e;

    /* JADX INFO: renamed from: f */
    public Drawable f29949f;

    /* JADX INFO: renamed from: g */
    public Drawable f29950g;

    /* JADX INFO: renamed from: h */
    public final boolean f29951h;

    /* JADX INFO: renamed from: j */
    public boolean f29952j;

    /* JADX INFO: renamed from: k */
    public final int f29953k;

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public static int m11273a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f29948e;
        if (drawable != null && drawable.isStateful()) {
            this.f29948e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f29949f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f29949f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f29950g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f29950g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f29945b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f29948e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f29949f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f29950g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f29946c = findViewById(R.id.action_bar);
        this.f29947d = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f29944a || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048 A[PHI: r0
      0x0048: PHI (r0v8 boolean) = (r0v1 boolean), (r0v1 boolean), (r0v0 boolean) binds: [B:31:0x00a5, B:33:0x00a9, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Drawable drawable;
        super.onLayout(z10, i10, i11, i12, i13);
        C8658b c8658b = this.f29945b;
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = (c8658b == null || c8658b.getVisibility() == 8) ? false : true;
        if (c8658b != null && c8658b.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c8658b.getLayoutParams();
            int measuredHeight2 = measuredHeight - c8658b.getMeasuredHeight();
            int i14 = layoutParams.bottomMargin;
            c8658b.layout(i10, measuredHeight2 - i14, i12, measuredHeight - i14);
        }
        if (this.f29951h) {
            Drawable drawable2 = this.f29950g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z11 = z12;
            }
        } else {
            if (this.f29948e != null) {
                if (this.f29946c.getVisibility() == 0) {
                    this.f29948e.setBounds(this.f29946c.getLeft(), this.f29946c.getTop(), this.f29946c.getRight(), this.f29946c.getBottom());
                } else {
                    View view = this.f29947d;
                    if (view == null || view.getVisibility() != 0) {
                        this.f29948e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f29948e.setBounds(this.f29947d.getLeft(), this.f29947d.getTop(), this.f29947d.getRight(), this.f29947d.getBottom());
                    }
                }
                z12 = true;
            }
            this.f29952j = z13;
            if (!z13 || (drawable = this.f29949f) == null) {
                z11 = z12;
            } else {
                drawable.setBounds(c8658b.getLeft(), c8658b.getTop(), c8658b.getRight(), c8658b.getBottom());
            }
        }
        if (z11) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int iM11273a;
        int i12;
        if (this.f29946c == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i12 = this.f29953k) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i12, View.MeasureSpec.getSize(i11)), Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        if (this.f29946c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        C8658b c8658b = this.f29945b;
        if (c8658b == null || c8658b.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        View view = this.f29946c;
        if (view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0) {
            View view2 = this.f29947d;
            iM11273a = (view2 == null || view2.getVisibility() == 8 || view2.getMeasuredHeight() == 0) ? 0 : m11273a(this.f29947d);
        } else {
            iM11273a = m11273a(this.f29946c);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(m11273a(this.f29945b) + iM11273a, mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i11) : Log.LOG_LEVEL_OFF));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f29948e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f29948e);
        }
        this.f29948e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f29946c;
            if (view != null) {
                this.f29948e.setBounds(view.getLeft(), this.f29946c.getTop(), this.f29946c.getRight(), this.f29946c.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f29951h ? !(this.f29948e != null || this.f29949f != null) : this.f29950g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f29950g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f29950g);
        }
        this.f29950g = drawable;
        boolean z10 = this.f29951h;
        boolean z11 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z10 && (drawable2 = this.f29950g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z10 ? !(this.f29948e != null || this.f29949f != null) : this.f29950g == null) {
            z11 = true;
        }
        setWillNotDraw(z11);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f29949f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f29949f);
        }
        this.f29949f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f29952j && (drawable2 = this.f29949f) != null) {
                drawable2.setBounds(this.f29945b.getLeft(), this.f29945b.getTop(), this.f29945b.getRight(), this.f29945b.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f29951h ? !(this.f29948e != null || this.f29949f != null) : this.f29950g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(C8658b c8658b) {
        C8658b c8658b2 = this.f29945b;
        if (c8658b2 != null) {
            removeView(c8658b2);
        }
        this.f29945b = c8658b;
        if (c8658b != null) {
            addView(c8658b);
            ViewGroup.LayoutParams layoutParams = c8658b.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            c8658b.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z10) {
        this.f29944a = z10;
        setDescendantFocusability(z10 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f29948e;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.f29949f;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.f29950g;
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
        Drawable drawable2 = this.f29948e;
        boolean z10 = this.f29951h;
        if (drawable == drawable2 && !z10) {
            return true;
        }
        if (drawable == this.f29949f && this.f29952j) {
            return true;
        }
        return (drawable == this.f29950g && z10) || super.verifyDrawable(drawable);
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C21700b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C19253a.f61512a);
        boolean z10 = false;
        this.f29948e = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f29949f = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f29953k = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f29951h = true;
            this.f29950g = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f29951h ? !(this.f29948e != null || this.f29949f != null) : this.f29950g == null) {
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
