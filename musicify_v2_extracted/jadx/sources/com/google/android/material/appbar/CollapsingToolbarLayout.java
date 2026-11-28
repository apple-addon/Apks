package com.google.android.material.appbar;

import I6.P;
import Ye.g;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import com.apple.android.music.R;
import com.apple.android.music.utils.K;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import p365rf.C6255c;
import p365rf.C6256d;
import p365rf.x;
import p404tf.k;
import p468x2.E;
import p468x2.InterfaceC6773q;
import p468x2.Q;
import p468x2.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CollapsingToolbarLayout extends FrameLayout {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f54260H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Drawable f54261L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Drawable f54262M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f54263Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f54264T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public ValueAnimator f54265U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public long f54266V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final TimeInterpolator f54267W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f54268a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final TimeInterpolator f54269a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f54270b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f54271b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewGroup f54272c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public c f54273c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f54274d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f54275d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f54276e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f54277e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f54278f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public V f54279f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f54280g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f54281g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f54282h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f54283h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f54284i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f54285j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f54286j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Rect f54287k;
    public final C6255c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p305of.a f54288x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f54289y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC6773q {
        public a() {
        }

        @Override // p468x2.InterfaceC6773q
        public final V f(View view, V v9) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            V v10 = collapsingToolbarLayout.getFitsSystemWindows() ? v9 : null;
            if (!Objects.equals(collapsingToolbarLayout.f54279f0, v10)) {
                collapsingToolbarLayout.f54279f0 = v10;
                collapsingToolbarLayout.requestLayout();
            }
            return v9.f82818a.c();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends FrameLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f54291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f54292b;
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements AppBarLayout.g {
        public c() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.b
        public final void p(AppBarLayout appBarLayout, int i10) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.f54275d0 = i10;
            V v9 = collapsingToolbarLayout.f54279f0;
            int iD = v9 != null ? v9.d() : 0;
            int childCount = collapsingToolbarLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = collapsingToolbarLayout.getChildAt(i11);
                b bVar = (b) childAt.getLayoutParams();
                g gVarB = CollapsingToolbarLayout.b(childAt);
                int i12 = bVar.f54291a;
                if (i12 == 1) {
                    gVarB.b(Bd.c.f(-i10, 0, ((collapsingToolbarLayout.getHeight() - CollapsingToolbarLayout.b(childAt).f26971b) - childAt.getHeight()) - ((FrameLayout.LayoutParams) ((b) childAt.getLayoutParams())).bottomMargin));
                } else if (i12 == 2) {
                    gVarB.b(Math.round((-i10) * bVar.f54292b));
                }
            }
            collapsingToolbarLayout.d();
            if (collapsingToolbarLayout.f54262M != null && iD > 0) {
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                collapsingToolbarLayout.postInvalidateOnAnimation();
            }
            int height = collapsingToolbarLayout.getHeight();
            WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
            int minimumHeight = (height - collapsingToolbarLayout.getMinimumHeight()) - iD;
            float f10 = minimumHeight;
            float fMin = Math.min(1.0f, (height - collapsingToolbarLayout.getScrimVisibleHeightTrigger()) / f10);
            C6255c c6255c = collapsingToolbarLayout.l;
            c6255c.f74995d = fMin;
            c6255c.f74997e = P.a(1.0f, fMin, 0.5f, fMin);
            c6255c.f74999f = collapsingToolbarLayout.f54275d0 + minimumHeight;
            c6255c.p(Math.abs(i10) / f10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
    }

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    public static g b(View view) {
        g gVar = (g) view.getTag(R.id.view_offset_helper);
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(view);
        view.setTag(R.id.view_offset_helper, gVar2);
        return gVar2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    private int getDefaultContentScrimColorForTitleCollapseFadeMode() {
        ColorStateList colorStateListValueOf;
        Context context = getContext();
        TypedValue typedValueA = p480xf.b.a(context, R.attr.colorSurfaceContainer);
        if (typedValueA != null) {
            int i10 = typedValueA.resourceId;
            if (i10 != 0) {
                colorStateListValueOf = p235l2.a.b(context, i10);
            } else {
                int i11 = typedValueA.data;
                if (i11 != 0) {
                    colorStateListValueOf = ColorStateList.valueOf(i11);
                } else {
                    colorStateListValueOf = null;
                }
            }
        } else {
            colorStateListValueOf = null;
        }
        if (colorStateListValueOf != null) {
            return colorStateListValueOf.getDefaultColor();
        }
        float dimension = getResources().getDimension(R.dimen.design_appbar_elevation);
        p305of.a aVar = this.f54288x;
        return aVar.a(dimension, aVar.f67421d);
    }

    public final void a() {
        if (this.f54268a) {
            ViewGroup viewGroup = null;
            this.f54272c = null;
            this.f54274d = null;
            int i10 = this.f54270b;
            if (i10 != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i10);
                this.f54272c = viewGroup2;
                if (viewGroup2 != null) {
                    ViewParent parent = viewGroup2.getParent();
                    View view = viewGroup2;
                    while (parent != this && parent != null) {
                        if (parent instanceof View) {
                            view = (View) parent;
                        }
                        parent = parent.getParent();
                        view = view;
                    }
                    this.f54274d = view;
                }
            }
            if (this.f54272c == null) {
                int childCount = getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = getChildAt(i11);
                    if ((childAt instanceof Toolbar) || (childAt instanceof android.widget.Toolbar)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.f54272c = viewGroup;
            }
            c();
            this.f54268a = false;
        }
    }

    public final void c() {
        View view;
        if (!this.f54289y && (view = this.f54276e) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f54276e);
            }
        }
        if (!this.f54289y || this.f54272c == null) {
            return;
        }
        if (this.f54276e == null) {
            this.f54276e = new View(getContext());
        }
        if (this.f54276e.getParent() == null) {
            this.f54272c.addView(this.f54276e, -1, -1);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    public final void d() {
        if (this.f54261L == null && this.f54262M == null) {
            return;
        }
        setScrimsShown(getHeight() + this.f54275d0 < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        a();
        if (this.f54272c == null && (drawable = this.f54261L) != null && this.f54263Q > 0) {
            drawable.mutate().setAlpha(this.f54263Q);
            this.f54261L.draw(canvas);
        }
        if (this.f54289y && this.f54260H) {
            ViewGroup viewGroup = this.f54272c;
            C6255c c6255c = this.l;
            if (viewGroup == null || this.f54261L == null || this.f54263Q <= 0 || this.f54277e0 != 1 || c6255c.f74991b >= c6255c.f74997e) {
                c6255c.d(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.f54261L.getBounds(), Region.Op.DIFFERENCE);
                c6255c.d(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.f54262M == null || this.f54263Q <= 0) {
            return;
        }
        V v9 = this.f54279f0;
        int iD = v9 != null ? v9.d() : 0;
        if (iD > 0) {
            this.f54262M.setBounds(0, -this.f54275d0, getWidth(), iD - this.f54275d0);
            this.f54262M.mutate().setAlpha(this.f54263Q);
            this.f54262M.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        boolean z10;
        View view2;
        Drawable drawable = this.f54261L;
        if (drawable == null || this.f54263Q <= 0 || ((view2 = this.f54274d) == null || view2 == this ? view != this.f54272c : view != view2)) {
            z10 = false;
        } else {
            int width = getWidth();
            int height = getHeight();
            if (this.f54277e0 == 1 && view != null && this.f54289y) {
                height = view.getBottom();
            }
            drawable.setBounds(0, 0, width, height);
            this.f54261L.mutate().setAlpha(this.f54263Q);
            this.f54261L.draw(canvas);
            z10 = true;
        }
        return super.drawChild(canvas, view, j10) || z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        ColorStateList colorStateList;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f54262M;
        boolean z10 = false;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f54261L;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        C6255c c6255c = this.l;
        if (c6255c != null) {
            c6255c.f74980R = drawableState;
            ColorStateList colorStateList2 = c6255c.f75016o;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = c6255c.f75014n) != null && colorStateList.isStateful())) {
                c6255c.i(false);
                z10 = true;
            }
            state |= z10;
        }
        if (state) {
            invalidate();
        }
    }

    public final void e(boolean z10, int i10, int i11, int i12, int i13) {
        View view;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        if (!this.f54289y || (view = this.f54276e) == null) {
            return;
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        int titleMarginStart = 0;
        boolean z11 = view.isAttachedToWindow() && this.f54276e.getVisibility() == 0;
        this.f54260H = z11;
        if (z11 || z10) {
            boolean z12 = getLayoutDirection() == 1;
            View view2 = this.f54274d;
            if (view2 == null) {
                view2 = this.f54272c;
            }
            int height = ((getHeight() - b(view2).f26971b) - view2.getHeight()) - ((FrameLayout.LayoutParams) ((b) view2.getLayoutParams())).bottomMargin;
            View view3 = this.f54276e;
            Rect rect = this.f54287k;
            C6256d.a(this, view3, rect);
            ViewGroup viewGroup = this.f54272c;
            if (viewGroup instanceof Toolbar) {
                Toolbar toolbar = (Toolbar) viewGroup;
                titleMarginStart = toolbar.getTitleMarginStart();
                titleMarginEnd = toolbar.getTitleMarginEnd();
                titleMarginTop = toolbar.getTitleMarginTop();
                titleMarginBottom = toolbar.getTitleMarginBottom();
            } else if (viewGroup instanceof android.widget.Toolbar) {
                android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
                titleMarginStart = toolbar2.getTitleMarginStart();
                titleMarginEnd = toolbar2.getTitleMarginEnd();
                titleMarginTop = toolbar2.getTitleMarginTop();
                titleMarginBottom = toolbar2.getTitleMarginBottom();
            } else {
                titleMarginBottom = 0;
                titleMarginEnd = 0;
                titleMarginTop = 0;
            }
            int i14 = rect.left + (z12 ? titleMarginEnd : titleMarginStart);
            int i15 = rect.top + height + titleMarginTop;
            int i16 = rect.right;
            if (!z12) {
                titleMarginStart = titleMarginEnd;
            }
            int i17 = i16 - titleMarginStart;
            int i18 = (rect.bottom + height) - titleMarginBottom;
            C6255c c6255c = this.l;
            Rect rect2 = c6255c.f75003h;
            if (rect2.left != i14 || rect2.top != i15 || rect2.right != i17 || rect2.bottom != i18) {
                rect2.set(i14, i15, i17, i18);
                c6255c.f74981S = true;
            }
            int i19 = z12 ? this.f54282h : this.f54278f;
            int i20 = rect.top + this.f54280g;
            int i21 = (i12 - i10) - (z12 ? this.f54278f : this.f54282h);
            int i22 = (i13 - i11) - this.f54285j;
            Rect rect3 = c6255c.f75001g;
            if (rect3.left != i19 || rect3.top != i20 || rect3.right != i21 || rect3.bottom != i22) {
                rect3.set(i19, i20, i21, i22);
                c6255c.f74981S = true;
            }
            c6255c.i(z10);
        }
    }

    public final void f() {
        CharSequence title;
        if (this.f54272c != null && this.f54289y && TextUtils.isEmpty(this.l.f74969G)) {
            ViewGroup viewGroup = this.f54272c;
            if (viewGroup instanceof Toolbar) {
                title = ((Toolbar) viewGroup).getTitle();
            } else {
                title = viewGroup instanceof android.widget.Toolbar ? ((android.widget.Toolbar) viewGroup).getTitle() : null;
            }
            setTitle(title);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        b bVar = new b(-1, -1);
        bVar.f54291a = 0;
        bVar.f54292b = 0.5f;
        return bVar;
    }

    public int getCollapsedTitleGravity() {
        return this.l.f75009k;
    }

    public float getCollapsedTitleTextSize() {
        return this.l.f75012m;
    }

    public Typeface getCollapsedTitleTypeface() {
        Typeface typeface = this.l.w;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public Drawable getContentScrim() {
        return this.f54261L;
    }

    public int getExpandedTitleGravity() {
        return this.l.f75007j;
    }

    public int getExpandedTitleMarginBottom() {
        return this.f54285j;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f54282h;
    }

    public int getExpandedTitleMarginStart() {
        return this.f54278f;
    }

    public int getExpandedTitleMarginTop() {
        return this.f54280g;
    }

    public float getExpandedTitleTextSize() {
        return this.l.l;
    }

    public Typeface getExpandedTitleTypeface() {
        Typeface typeface = this.l.f75029z;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getHyphenationFrequency() {
        return this.l.f75021q0;
    }

    public int getLineCount() {
        StaticLayout staticLayout = this.l.f75006i0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    public float getLineSpacingAdd() {
        return this.l.f75006i0.getSpacingAdd();
    }

    public float getLineSpacingMultiplier() {
        return this.l.f75006i0.getSpacingMultiplier();
    }

    public int getMaxLines() {
        return this.l.f75015n0;
    }

    public int getScrimAlpha() {
        return this.f54263Q;
    }

    public long getScrimAnimationDuration() {
        return this.f54266V;
    }

    public int getScrimVisibleHeightTrigger() {
        int i10 = this.f54271b0;
        if (i10 >= 0) {
            return i10 + this.f54281g0 + this.f54284i0;
        }
        V v9 = this.f54279f0;
        int iD = v9 != null ? v9.d() : 0;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        int minimumHeight = getMinimumHeight();
        return minimumHeight > 0 ? Math.min((minimumHeight * 2) + iD, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.f54262M;
    }

    public CharSequence getTitle() {
        if (this.f54289y) {
            return this.l.f74969G;
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.f54277e0;
    }

    public TimeInterpolator getTitlePositionInterpolator() {
        return this.l.f74984V;
    }

    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.l.f74968F;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.f54277e0 == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            setFitsSystemWindows(appBarLayout.getFitsSystemWindows());
            if (this.f54273c0 == null) {
                this.f54273c0 = new c();
            }
            appBarLayout.a(this.f54273c0);
            E.c.b(this);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.l.h(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        ViewParent parent = getParent();
        c cVar = this.f54273c0;
        if (cVar != null && (parent instanceof AppBarLayout) && (arrayList = ((AppBarLayout) parent).f54240h) != null) {
            arrayList.remove(cVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        V v9 = this.f54279f0;
        if (v9 != null) {
            int iD = v9.d();
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = getChildAt(i14);
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                if (!childAt.getFitsSystemWindows() && childAt.getTop() < iD) {
                    childAt.offsetTopAndBottom(iD);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i15 = 0; i15 < childCount2; i15++) {
            g gVarB = b(getChildAt(i15));
            View view = gVarB.f26970a;
            gVarB.f26971b = view.getTop();
            gVarB.f26972c = view.getLeft();
        }
        e(false, i10, i11, i12, i13);
        f();
        d();
        int childCount3 = getChildCount();
        for (int i16 = 0; i16 < childCount3; i16++) {
            b(getChildAt(i16)).a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007f  */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        CollapsingToolbarLayout collapsingToolbarLayout;
        int measuredHeight;
        int measuredHeight2;
        a();
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        V v9 = this.f54279f0;
        int iD = v9 != null ? v9.d() : 0;
        if ((mode == 0 || this.f54283h0) && iD > 0) {
            this.f54281g0 = iD;
            super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iD, C.BUFFER_FLAG_ENCRYPTED));
        }
        if (this.f54286j0) {
            C6255c c6255c = this.l;
            if (c6255c.f75015n0 > 1) {
                f();
                collapsingToolbarLayout = this;
                collapsingToolbarLayout.e(true, 0, 0, getMeasuredWidth(), getMeasuredHeight());
                int i12 = c6255c.f75018p;
                if (i12 > 1) {
                    TextPaint textPaint = c6255c.f74983U;
                    textPaint.setTextSize(c6255c.l);
                    textPaint.setTypeface(c6255c.f75029z);
                    textPaint.setLetterSpacing(c6255c.f75002g0);
                    collapsingToolbarLayout.f54284i0 = (i12 - 1) * Math.round(textPaint.descent() + (-textPaint.ascent()));
                    super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(collapsingToolbarLayout.getMeasuredHeight() + collapsingToolbarLayout.f54284i0, C.BUFFER_FLAG_ENCRYPTED));
                }
            } else {
                collapsingToolbarLayout = this;
            }
        } else {
            collapsingToolbarLayout = this;
        }
        ViewGroup viewGroup = collapsingToolbarLayout.f54272c;
        if (viewGroup != null) {
            View view = collapsingToolbarLayout.f54274d;
            if (view == null || view == collapsingToolbarLayout) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    measuredHeight = viewGroup.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                } else {
                    measuredHeight = viewGroup.getMeasuredHeight();
                }
                collapsingToolbarLayout.setMinimumHeight(measuredHeight);
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                measuredHeight2 = view.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
            } else {
                measuredHeight2 = view.getMeasuredHeight();
            }
            collapsingToolbarLayout.setMinimumHeight(measuredHeight2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        Drawable drawable = this.f54261L;
        if (drawable != null) {
            ViewGroup viewGroup = this.f54272c;
            if (this.f54277e0 == 1 && viewGroup != null && this.f54289y) {
                i11 = viewGroup.getBottom();
            }
            drawable.setBounds(0, 0, i10, i11);
        }
    }

    public void setCollapsedTitleGravity(int i10) {
        this.l.l(i10);
    }

    public void setCollapsedTitleTextAppearance(int i10) {
        this.l.k(i10);
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        C6255c c6255c = this.l;
        if (c6255c.f75016o != colorStateList) {
            c6255c.f75016o = colorStateList;
            c6255c.i(false);
        }
    }

    public void setCollapsedTitleTextSize(float f10) {
        C6255c c6255c = this.l;
        if (c6255c.f75012m != f10) {
            c6255c.f75012m = f10;
            c6255c.i(false);
        }
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        C6255c c6255c = this.l;
        if (c6255c.m(typeface)) {
            c6255c.i(false);
        }
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.f54261L;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f54261L = drawableMutate;
            if (drawableMutate != null) {
                int width = getWidth();
                int height = getHeight();
                ViewGroup viewGroup = this.f54272c;
                if (this.f54277e0 == 1 && viewGroup != null && this.f54289y) {
                    height = viewGroup.getBottom();
                }
                drawableMutate.setBounds(0, 0, width, height);
                this.f54261L.setCallback(this);
                this.f54261L.setAlpha(this.f54263Q);
            }
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            postInvalidateOnAnimation();
        }
    }

    public void setContentScrimColor(int i10) {
        setContentScrim(new ColorDrawable(i10));
    }

    public void setContentScrimResource(int i10) {
        setContentScrim(getContext().getDrawable(i10));
    }

    public void setExpandedTitleColor(int i10) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setExpandedTitleGravity(int i10) {
        C6255c c6255c = this.l;
        if (c6255c.f75007j != i10) {
            c6255c.f75007j = i10;
            c6255c.i(false);
        }
    }

    public void setExpandedTitleMarginBottom(int i10) {
        this.f54285j = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i10) {
        this.f54282h = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i10) {
        this.f54278f = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i10) {
        this.f54280g = i10;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i10) {
        this.l.n(i10);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        C6255c c6255c = this.l;
        if (c6255c.f75014n != colorStateList) {
            c6255c.f75014n = colorStateList;
            c6255c.i(false);
        }
    }

    public void setExpandedTitleTextSize(float f10) {
        C6255c c6255c = this.l;
        if (c6255c.l != f10) {
            c6255c.l = f10;
            c6255c.i(false);
        }
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        C6255c c6255c = this.l;
        if (c6255c.o(typeface)) {
            c6255c.i(false);
        }
    }

    public void setExtraMultilineHeightEnabled(boolean z10) {
        this.f54286j0 = z10;
    }

    public void setForceApplySystemWindowInsetTop(boolean z10) {
        this.f54283h0 = z10;
    }

    public void setHyphenationFrequency(int i10) {
        this.l.f75021q0 = i10;
    }

    public void setLineSpacingAdd(float f10) {
        this.l.f75017o0 = f10;
    }

    public void setLineSpacingMultiplier(float f10) {
        this.l.f75019p0 = f10;
    }

    public void setMaxLines(int i10) {
        C6255c c6255c = this.l;
        if (i10 != c6255c.f75015n0) {
            c6255c.f75015n0 = i10;
            Bitmap bitmap = c6255c.f74973K;
            if (bitmap != null) {
                bitmap.recycle();
                c6255c.f74973K = null;
            }
            c6255c.i(false);
        }
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z10) {
        this.l.f74972J = z10;
    }

    public void setScrimAlpha(int i10) {
        ViewGroup viewGroup;
        if (i10 != this.f54263Q) {
            if (this.f54261L != null && (viewGroup = this.f54272c) != null) {
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                viewGroup.postInvalidateOnAnimation();
            }
            this.f54263Q = i10;
            WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
            postInvalidateOnAnimation();
        }
    }

    public void setScrimAnimationDuration(long j10) {
        this.f54266V = j10;
    }

    public void setScrimVisibleHeightTrigger(int i10) {
        if (this.f54271b0 != i10) {
            this.f54271b0 = i10;
            d();
        }
    }

    public void setScrimsShown(boolean z10) {
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        boolean z11 = isLaidOut() && !isInEditMode();
        if (this.f54264T != z10) {
            if (z11) {
                int i10 = z10 ? 255 : 0;
                a();
                ValueAnimator valueAnimator = this.f54265U;
                if (valueAnimator == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.f54265U = valueAnimator2;
                    valueAnimator2.setInterpolator(i10 > this.f54263Q ? this.f54267W : this.f54269a0);
                    this.f54265U.addUpdateListener(new Ye.c(this));
                } else if (valueAnimator.isRunning()) {
                    this.f54265U.cancel();
                }
                this.f54265U.setDuration(this.f54266V);
                this.f54265U.setIntValues(this.f54263Q, i10);
                this.f54265U.start();
            } else {
                setScrimAlpha(z10 ? 255 : 0);
            }
            this.f54264T = z10;
        }
    }

    public void setStaticLayoutBuilderConfigurer(d dVar) {
        C6255c c6255c = this.l;
        if (dVar != null) {
            c6255c.i(true);
        } else {
            c6255c.getClass();
        }
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.f54262M;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f54262M = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f54262M.setState(getDrawableState());
                }
                Drawable drawable3 = this.f54262M;
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                drawable3.setLayoutDirection(getLayoutDirection());
                this.f54262M.setVisible(getVisibility() == 0, false);
                this.f54262M.setCallback(this);
                this.f54262M.setAlpha(this.f54263Q);
            }
            WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarScrimColor(int i10) {
        setStatusBarScrim(new ColorDrawable(i10));
    }

    public void setStatusBarScrimResource(int i10) {
        setStatusBarScrim(getContext().getDrawable(i10));
    }

    public void setTitle(CharSequence charSequence) {
        C6255c c6255c = this.l;
        if (charSequence == null || !TextUtils.equals(c6255c.f74969G, charSequence)) {
            c6255c.f74969G = charSequence;
            c6255c.f74970H = null;
            Bitmap bitmap = c6255c.f74973K;
            if (bitmap != null) {
                bitmap.recycle();
                c6255c.f74973K = null;
            }
            c6255c.i(false);
        }
        setContentDescription(getTitle());
    }

    public void setTitleCollapseMode(int i10) {
        this.f54277e0 = i10;
        boolean z10 = i10 == 1;
        this.l.f74993c = z10;
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.f54277e0 == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
        }
        if (z10 && this.f54261L == null) {
            setContentScrimColor(getDefaultContentScrimColorForTitleCollapseFadeMode());
        }
    }

    public void setTitleEllipsize(TextUtils.TruncateAt truncateAt) {
        C6255c c6255c = this.l;
        c6255c.f74968F = truncateAt;
        c6255c.i(false);
    }

    public void setTitleEnabled(boolean z10) {
        if (z10 != this.f54289y) {
            this.f54289y = z10;
            setContentDescription(getTitle());
            c();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(TimeInterpolator timeInterpolator) {
        C6255c c6255c = this.l;
        c6255c.f74984V = timeInterpolator;
        c6255c.i(false);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f54262M;
        if (drawable != null && drawable.isVisible() != z10) {
            this.f54262M.setVisible(z10, false);
        }
        Drawable drawable2 = this.f54261L;
        if (drawable2 == null || drawable2.isVisible() == z10) {
            return;
        }
        this.f54261L.setVisible(z10, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f54261L || drawable == this.f54262M;
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.collapsingToolbarLayoutStyle);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        b bVar = new b(context, attributeSet);
        bVar.f54291a = 0;
        bVar.f54292b = 0.5f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, We.a.f25045o);
        bVar.f54291a = typedArrayObtainStyledAttributes.getInt(0, 0);
        bVar.f54292b = typedArrayObtainStyledAttributes.getFloat(1, 0.5f);
        typedArrayObtainStyledAttributes.recycle();
        return bVar;
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i10) {
        int i11;
        ColorStateList colorStateListA;
        ColorStateList colorStateListA2;
        TextUtils.TruncateAt truncateAt;
        super(If.a.a(context, attributeSet, i10, R.style.Widget_Design_CollapsingToolbar), attributeSet, i10);
        this.f54268a = true;
        this.f54287k = new Rect();
        this.f54271b0 = -1;
        this.f54281g0 = 0;
        this.f54284i0 = 0;
        Context context2 = getContext();
        C6255c c6255c = new C6255c(this);
        this.l = c6255c;
        c6255c.f74985W = Xe.b.f26359e;
        c6255c.i(false);
        c6255c.f74972J = false;
        this.f54288x = new p305of.a(context2);
        int[] iArr = We.a.f25044n;
        x.a(context2, attributeSet, i10, R.style.Widget_Design_CollapsingToolbar);
        x.b(context2, attributeSet, iArr, i10, R.style.Widget_Design_CollapsingToolbar, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i10, R.style.Widget_Design_CollapsingToolbar);
        int i12 = typedArrayObtainStyledAttributes.getInt(4, 8388691);
        if (c6255c.f75007j != i12) {
            c6255c.f75007j = i12;
            c6255c.i(false);
        }
        c6255c.l(typedArrayObtainStyledAttributes.getInt(0, 8388627));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        this.f54285j = dimensionPixelSize;
        this.f54282h = dimensionPixelSize;
        this.f54280g = dimensionPixelSize;
        this.f54278f = dimensionPixelSize;
        if (typedArrayObtainStyledAttributes.hasValue(8)) {
            this.f54278f = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            this.f54282h = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(9)) {
            this.f54280g = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.f54285j = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        }
        this.f54289y = typedArrayObtainStyledAttributes.getBoolean(20, true);
        setTitle(typedArrayObtainStyledAttributes.getText(18));
        c6255c.n(R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
        c6255c.k(R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (typedArrayObtainStyledAttributes.hasValue(10)) {
            c6255c.n(typedArrayObtainStyledAttributes.getResourceId(10, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            c6255c.k(typedArrayObtainStyledAttributes.getResourceId(1, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(22)) {
            int i13 = typedArrayObtainStyledAttributes.getInt(22, -1);
            if (i13 == 0) {
                truncateAt = TextUtils.TruncateAt.START;
            } else if (i13 == 1) {
                truncateAt = TextUtils.TruncateAt.MIDDLE;
            } else if (i13 != 3) {
                truncateAt = TextUtils.TruncateAt.END;
            } else {
                truncateAt = TextUtils.TruncateAt.MARQUEE;
            }
            setTitleEllipsize(truncateAt);
        }
        if (typedArrayObtainStyledAttributes.hasValue(11) && c6255c.f75014n != (colorStateListA2 = p480xf.c.a(context2, typedArrayObtainStyledAttributes, 11))) {
            c6255c.f75014n = colorStateListA2;
            c6255c.i(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2) && c6255c.f75016o != (colorStateListA = p480xf.c.a(context2, typedArrayObtainStyledAttributes, 2))) {
            c6255c.f75016o = colorStateListA;
            c6255c.i(false);
        }
        this.f54271b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, -1);
        if (typedArrayObtainStyledAttributes.hasValue(14) && (i11 = typedArrayObtainStyledAttributes.getInt(14, 1)) != c6255c.f75015n0) {
            c6255c.f75015n0 = i11;
            Bitmap bitmap = c6255c.f74973K;
            if (bitmap != null) {
                bitmap.recycle();
                c6255c.f74973K = null;
            }
            c6255c.i(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            c6255c.f74984V = AnimationUtils.loadInterpolator(context2, typedArrayObtainStyledAttributes.getResourceId(21, 0));
            c6255c.i(false);
        }
        this.f54266V = typedArrayObtainStyledAttributes.getInt(15, K.SMALLEST_WIDTH_TABLET);
        this.f54267W = k.d(context2, R.attr.motionEasingStandardInterpolator, Xe.b.f26357c);
        this.f54269a0 = k.d(context2, R.attr.motionEasingStandardInterpolator, Xe.b.f26358d);
        setContentScrim(typedArrayObtainStyledAttributes.getDrawable(3));
        setStatusBarScrim(typedArrayObtainStyledAttributes.getDrawable(17));
        setTitleCollapseMode(typedArrayObtainStyledAttributes.getInt(19, 0));
        this.f54270b = typedArrayObtainStyledAttributes.getResourceId(23, -1);
        this.f54283h0 = typedArrayObtainStyledAttributes.getBoolean(13, false);
        this.f54286j0 = typedArrayObtainStyledAttributes.getBoolean(12, false);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
        a aVar = new a();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        E.d.m(this, aVar);
    }

    public void setCollapsedTitleTextColor(int i10) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i10));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        b bVar = new b(-1, -1);
        bVar.f54291a = 0;
        bVar.f54292b = 0.5f;
        return bVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        b bVar = new b(layoutParams);
        bVar.f54291a = 0;
        bVar.f54292b = 0.5f;
        return bVar;
    }
}
