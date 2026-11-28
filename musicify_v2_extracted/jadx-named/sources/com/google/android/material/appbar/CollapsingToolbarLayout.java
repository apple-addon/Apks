package com.google.android.material.appbar;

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
import com.apple.android.music.utils.EnumC15503K;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import p035Bd.C0354c;
import p177I6.C2282P;
import p186If.C2395a;
import p472We.C7477a;
import p491Xe.C7829b;
import p511Ye.C7985c;
import p511Ye.C7989g;
import p742l2.C20117a;
import p800of.C21209a;
import p855rf.C22963c;
import p855rf.C22964d;
import p855rf.C22984x;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;
import p943x2.InterfaceC24895q;
import p956xf.C25115b;
import p956xf.C25116c;
import tf.C23338k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CollapsingToolbarLayout extends FrameLayout {

    /* JADX INFO: renamed from: H */
    public boolean f55707H;

    /* JADX INFO: renamed from: L */
    public Drawable f55708L;

    /* JADX INFO: renamed from: M */
    public Drawable f55709M;

    /* JADX INFO: renamed from: Q */
    public int f55710Q;

    /* JADX INFO: renamed from: T */
    public boolean f55711T;

    /* JADX INFO: renamed from: U */
    public ValueAnimator f55712U;

    /* JADX INFO: renamed from: V */
    public long f55713V;

    /* JADX INFO: renamed from: W */
    public final TimeInterpolator f55714W;

    /* JADX INFO: renamed from: a */
    public boolean f55715a;

    /* JADX INFO: renamed from: a0 */
    public final TimeInterpolator f55716a0;

    /* JADX INFO: renamed from: b */
    public final int f55717b;

    /* JADX INFO: renamed from: b0 */
    public int f55718b0;

    /* JADX INFO: renamed from: c */
    public ViewGroup f55719c;

    /* JADX INFO: renamed from: c0 */
    public C17540c f55720c0;

    /* JADX INFO: renamed from: d */
    public View f55721d;

    /* JADX INFO: renamed from: d0 */
    public int f55722d0;

    /* JADX INFO: renamed from: e */
    public View f55723e;

    /* JADX INFO: renamed from: e0 */
    public int f55724e0;

    /* JADX INFO: renamed from: f */
    public int f55725f;

    /* JADX INFO: renamed from: f0 */
    public C24877V f55726f0;

    /* JADX INFO: renamed from: g */
    public int f55727g;

    /* JADX INFO: renamed from: g0 */
    public int f55728g0;

    /* JADX INFO: renamed from: h */
    public int f55729h;

    /* JADX INFO: renamed from: h0 */
    public boolean f55730h0;

    /* JADX INFO: renamed from: i0 */
    public int f55731i0;

    /* JADX INFO: renamed from: j */
    public int f55732j;

    /* JADX INFO: renamed from: j0 */
    public boolean f55733j0;

    /* JADX INFO: renamed from: k */
    public final Rect f55734k;

    /* JADX INFO: renamed from: l */
    public final C22963c f55735l;

    /* JADX INFO: renamed from: x */
    public final C21209a f55736x;

    /* JADX INFO: renamed from: y */
    public boolean f55737y;

    /* JADX INFO: renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C17538a implements InterfaceC24895q {
        public C17538a() {
        }

        @Override // p943x2.InterfaceC24895q
        /* JADX INFO: renamed from: f */
        public final C24877V mo223f(View view, C24877V c24877v) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24877V c24877v2 = collapsingToolbarLayout.getFitsSystemWindows() ? c24877v : null;
            if (!Objects.equals(collapsingToolbarLayout.f55726f0, c24877v2)) {
                collapsingToolbarLayout.f55726f0 = c24877v2;
                collapsingToolbarLayout.requestLayout();
            }
            return c24877v.f84666a.mo31012c();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17539b extends FrameLayout.LayoutParams {

        /* JADX INFO: renamed from: a */
        public int f55739a;

        /* JADX INFO: renamed from: b */
        public float f55740b;
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C17540c implements AppBarLayout.InterfaceC17537g {
        public C17540c() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.InterfaceC17532b
        /* JADX INFO: renamed from: p */
        public final void mo15477p(AppBarLayout appBarLayout, int i10) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.f55722d0 = i10;
            C24877V c24877v = collapsingToolbarLayout.f55726f0;
            int iM30982d = c24877v != null ? c24877v.m30982d() : 0;
            int childCount = collapsingToolbarLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = collapsingToolbarLayout.getChildAt(i11);
                C17539b c17539b = (C17539b) childAt.getLayoutParams();
                C7989g c7989gM22203b = CollapsingToolbarLayout.m22203b(childAt);
                int i12 = c17539b.f55739a;
                if (i12 == 1) {
                    c7989gM22203b.m10445b(C0354c.m562f(-i10, 0, ((collapsingToolbarLayout.getHeight() - CollapsingToolbarLayout.m22203b(childAt).f27338b) - childAt.getHeight()) - ((FrameLayout.LayoutParams) ((C17539b) childAt.getLayoutParams())).bottomMargin));
                } else if (i12 == 2) {
                    c7989gM22203b.m10445b(Math.round((-i10) * c17539b.f55740b));
                }
            }
            collapsingToolbarLayout.m22206d();
            if (collapsingToolbarLayout.f55709M != null && iM30982d > 0) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                collapsingToolbarLayout.postInvalidateOnAnimation();
            }
            int height = collapsingToolbarLayout.getHeight();
            WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
            int minimumHeight = (height - collapsingToolbarLayout.getMinimumHeight()) - iM30982d;
            float f10 = minimumHeight;
            float fMin = Math.min(1.0f, (height - collapsingToolbarLayout.getScrimVisibleHeightTrigger()) / f10);
            C22963c c22963c = collapsingToolbarLayout.f55735l;
            c22963c.f76717d = fMin;
            c22963c.f76719e = C2282P.m3637a(1.0f, fMin, 0.5f, fMin);
            c22963c.f76721f = collapsingToolbarLayout.f55722d0 + minimumHeight;
            c22963c.m29301p(Math.abs(i10) / f10);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC17541d {
    }

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: b */
    public static C7989g m22203b(View view) {
        C7989g c7989g = (C7989g) view.getTag(R.id.view_offset_helper);
        if (c7989g != null) {
            return c7989g;
        }
        C7989g c7989g2 = new C7989g(view);
        view.setTag(R.id.view_offset_helper, c7989g2);
        return c7989g2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    private int getDefaultContentScrimColorForTitleCollapseFadeMode() {
        ColorStateList colorStateListValueOf;
        Context context = getContext();
        TypedValue typedValueM31229a = C25115b.m31229a(context, R.attr.colorSurfaceContainer);
        if (typedValueM31229a != null) {
            int i10 = typedValueM31229a.resourceId;
            if (i10 != 0) {
                colorStateListValueOf = C20117a.m26662b(context, i10);
            } else {
                int i11 = typedValueM31229a.data;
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
        C21209a c21209a = this.f55736x;
        return c21209a.m28009a(dimension, c21209a.f69099d);
    }

    /* JADX INFO: renamed from: a */
    public final void m22204a() {
        if (this.f55715a) {
            ViewGroup viewGroup = null;
            this.f55719c = null;
            this.f55721d = null;
            int i10 = this.f55717b;
            if (i10 != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i10);
                this.f55719c = viewGroup2;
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
                    this.f55721d = view;
                }
            }
            if (this.f55719c == null) {
                int childCount = getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = getChildAt(i11);
                    if ((childAt instanceof Toolbar) || (childAt instanceof android.widget.Toolbar)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.f55719c = viewGroup;
            }
            m22205c();
            this.f55715a = false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m22205c() {
        View view;
        if (!this.f55737y && (view = this.f55723e) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f55723e);
            }
        }
        if (!this.f55737y || this.f55719c == null) {
            return;
        }
        if (this.f55723e == null) {
            this.f55723e = new View(getContext());
        }
        if (this.f55723e.getParent() == null) {
            this.f55719c.addView(this.f55723e, -1, -1);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C17539b;
    }

    /* JADX INFO: renamed from: d */
    public final void m22206d() {
        if (this.f55708L == null && this.f55709M == null) {
            return;
        }
        setScrimsShown(getHeight() + this.f55722d0 < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        m22204a();
        if (this.f55719c == null && (drawable = this.f55708L) != null && this.f55710Q > 0) {
            drawable.mutate().setAlpha(this.f55710Q);
            this.f55708L.draw(canvas);
        }
        if (this.f55737y && this.f55707H) {
            ViewGroup viewGroup = this.f55719c;
            C22963c c22963c = this.f55735l;
            if (viewGroup == null || this.f55708L == null || this.f55710Q <= 0 || this.f55724e0 != 1 || c22963c.f76713b >= c22963c.f76719e) {
                c22963c.m29290d(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.f55708L.getBounds(), Region.Op.DIFFERENCE);
                c22963c.m29290d(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.f55709M == null || this.f55710Q <= 0) {
            return;
        }
        C24877V c24877v = this.f55726f0;
        int iM30982d = c24877v != null ? c24877v.m30982d() : 0;
        if (iM30982d > 0) {
            this.f55709M.setBounds(0, -this.f55722d0, getWidth(), iM30982d - this.f55722d0);
            this.f55709M.mutate().setAlpha(this.f55710Q);
            this.f55709M.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        boolean z10;
        View view2;
        Drawable drawable = this.f55708L;
        if (drawable == null || this.f55710Q <= 0 || ((view2 = this.f55721d) == null || view2 == this ? view != this.f55719c : view != view2)) {
            z10 = false;
        } else {
            int width = getWidth();
            int height = getHeight();
            if (this.f55724e0 == 1 && view != null && this.f55737y) {
                height = view.getBottom();
            }
            drawable.setBounds(0, 0, width, height);
            this.f55708L.mutate().setAlpha(this.f55710Q);
            this.f55708L.draw(canvas);
            z10 = true;
        }
        return super.drawChild(canvas, view, j10) || z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        ColorStateList colorStateList;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f55709M;
        boolean z10 = false;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f55708L;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        C22963c c22963c = this.f55735l;
        if (c22963c != null) {
            c22963c.f76702R = drawableState;
            ColorStateList colorStateList2 = c22963c.f76739o;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = c22963c.f76737n) != null && colorStateList.isStateful())) {
                c22963c.m29294i(false);
                z10 = true;
            }
            state |= z10;
        }
        if (state) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m22207e(boolean z10, int i10, int i11, int i12, int i13) {
        View view;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        if (!this.f55737y || (view = this.f55723e) == null) {
            return;
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        int titleMarginStart = 0;
        boolean z11 = view.isAttachedToWindow() && this.f55723e.getVisibility() == 0;
        this.f55707H = z11;
        if (z11 || z10) {
            boolean z12 = getLayoutDirection() == 1;
            View view2 = this.f55721d;
            if (view2 == null) {
                view2 = this.f55719c;
            }
            int height = ((getHeight() - m22203b(view2).f27338b) - view2.getHeight()) - ((FrameLayout.LayoutParams) ((C17539b) view2.getLayoutParams())).bottomMargin;
            View view3 = this.f55723e;
            Rect rect = this.f55734k;
            C22964d.m29304a(this, view3, rect);
            ViewGroup viewGroup = this.f55719c;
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
            C22963c c22963c = this.f55735l;
            Rect rect2 = c22963c.f76725h;
            if (rect2.left != i14 || rect2.top != i15 || rect2.right != i17 || rect2.bottom != i18) {
                rect2.set(i14, i15, i17, i18);
                c22963c.f76703S = true;
            }
            int i19 = z12 ? this.f55729h : this.f55725f;
            int i20 = rect.top + this.f55727g;
            int i21 = (i12 - i10) - (z12 ? this.f55725f : this.f55729h);
            int i22 = (i13 - i11) - this.f55732j;
            Rect rect3 = c22963c.f76723g;
            if (rect3.left != i19 || rect3.top != i20 || rect3.right != i21 || rect3.bottom != i22) {
                rect3.set(i19, i20, i21, i22);
                c22963c.f76703S = true;
            }
            c22963c.m29294i(z10);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m22208f() {
        CharSequence title;
        if (this.f55719c != null && this.f55737y && TextUtils.isEmpty(this.f55735l.f76691G)) {
            ViewGroup viewGroup = this.f55719c;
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
        C17539b c17539b = new C17539b(-1, -1);
        c17539b.f55739a = 0;
        c17539b.f55740b = 0.5f;
        return c17539b;
    }

    public int getCollapsedTitleGravity() {
        return this.f55735l.f76731k;
    }

    public float getCollapsedTitleTextSize() {
        return this.f55735l.f76735m;
    }

    public Typeface getCollapsedTitleTypeface() {
        Typeface typeface = this.f55735l.f76750w;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public Drawable getContentScrim() {
        return this.f55708L;
    }

    public int getExpandedTitleGravity() {
        return this.f55735l.f76729j;
    }

    public int getExpandedTitleMarginBottom() {
        return this.f55732j;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f55729h;
    }

    public int getExpandedTitleMarginStart() {
        return this.f55725f;
    }

    public int getExpandedTitleMarginTop() {
        return this.f55727g;
    }

    public float getExpandedTitleTextSize() {
        return this.f55735l.f76733l;
    }

    public Typeface getExpandedTitleTypeface() {
        Typeface typeface = this.f55735l.f76753z;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getHyphenationFrequency() {
        return this.f55735l.f76744q0;
    }

    public int getLineCount() {
        StaticLayout staticLayout = this.f55735l.f76728i0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    public float getLineSpacingAdd() {
        return this.f55735l.f76728i0.getSpacingAdd();
    }

    public float getLineSpacingMultiplier() {
        return this.f55735l.f76728i0.getSpacingMultiplier();
    }

    public int getMaxLines() {
        return this.f55735l.f76738n0;
    }

    public int getScrimAlpha() {
        return this.f55710Q;
    }

    public long getScrimAnimationDuration() {
        return this.f55713V;
    }

    public int getScrimVisibleHeightTrigger() {
        int i10 = this.f55718b0;
        if (i10 >= 0) {
            return i10 + this.f55728g0 + this.f55731i0;
        }
        C24877V c24877v = this.f55726f0;
        int iM30982d = c24877v != null ? c24877v.m30982d() : 0;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        int minimumHeight = getMinimumHeight();
        return minimumHeight > 0 ? Math.min((minimumHeight * 2) + iM30982d, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.f55709M;
    }

    public CharSequence getTitle() {
        if (this.f55737y) {
            return this.f55735l.f76691G;
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.f55724e0;
    }

    public TimeInterpolator getTitlePositionInterpolator() {
        return this.f55735l.f76706V;
    }

    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.f55735l.f76690F;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.f55724e0 == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            setFitsSystemWindows(appBarLayout.getFitsSystemWindows());
            if (this.f55720c0 == null) {
                this.f55720c0 = new C17540c();
            }
            appBarLayout.m22187a(this.f55720c0);
            C24861E.c.m30931b(this);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f55735l.m29293h(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        ViewParent parent = getParent();
        C17540c c17540c = this.f55720c0;
        if (c17540c != null && (parent instanceof AppBarLayout) && (arrayList = ((AppBarLayout) parent).f55685h) != null) {
            arrayList.remove(c17540c);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        C24877V c24877v = this.f55726f0;
        if (c24877v != null) {
            int iM30982d = c24877v.m30982d();
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = getChildAt(i14);
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                if (!childAt.getFitsSystemWindows() && childAt.getTop() < iM30982d) {
                    childAt.offsetTopAndBottom(iM30982d);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i15 = 0; i15 < childCount2; i15++) {
            C7989g c7989gM22203b = m22203b(getChildAt(i15));
            View view = c7989gM22203b.f27337a;
            c7989gM22203b.f27338b = view.getTop();
            c7989gM22203b.f27339c = view.getLeft();
        }
        m22207e(false, i10, i11, i12, i13);
        m22208f();
        m22206d();
        int childCount3 = getChildCount();
        for (int i16 = 0; i16 < childCount3; i16++) {
            m22203b(getChildAt(i16)).m10444a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007f  */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        CollapsingToolbarLayout collapsingToolbarLayout;
        int measuredHeight;
        int measuredHeight2;
        m22204a();
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        C24877V c24877v = this.f55726f0;
        int iM30982d = c24877v != null ? c24877v.m30982d() : 0;
        if ((mode == 0 || this.f55730h0) && iM30982d > 0) {
            this.f55728g0 = iM30982d;
            super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iM30982d, C16311C.BUFFER_FLAG_ENCRYPTED));
        }
        if (this.f55733j0) {
            C22963c c22963c = this.f55735l;
            if (c22963c.f76738n0 > 1) {
                m22208f();
                collapsingToolbarLayout = this;
                collapsingToolbarLayout.m22207e(true, 0, 0, getMeasuredWidth(), getMeasuredHeight());
                int i12 = c22963c.f76741p;
                if (i12 > 1) {
                    TextPaint textPaint = c22963c.f76705U;
                    textPaint.setTextSize(c22963c.f76733l);
                    textPaint.setTypeface(c22963c.f76753z);
                    textPaint.setLetterSpacing(c22963c.f76724g0);
                    collapsingToolbarLayout.f55731i0 = (i12 - 1) * Math.round(textPaint.descent() + (-textPaint.ascent()));
                    super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(collapsingToolbarLayout.getMeasuredHeight() + collapsingToolbarLayout.f55731i0, C16311C.BUFFER_FLAG_ENCRYPTED));
                }
            } else {
                collapsingToolbarLayout = this;
            }
        } else {
            collapsingToolbarLayout = this;
        }
        ViewGroup viewGroup = collapsingToolbarLayout.f55719c;
        if (viewGroup != null) {
            View view = collapsingToolbarLayout.f55721d;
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
        Drawable drawable = this.f55708L;
        if (drawable != null) {
            ViewGroup viewGroup = this.f55719c;
            if (this.f55724e0 == 1 && viewGroup != null && this.f55737y) {
                i11 = viewGroup.getBottom();
            }
            drawable.setBounds(0, 0, i10, i11);
        }
    }

    public void setCollapsedTitleGravity(int i10) {
        this.f55735l.m29297l(i10);
    }

    public void setCollapsedTitleTextAppearance(int i10) {
        this.f55735l.m29296k(i10);
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        C22963c c22963c = this.f55735l;
        if (c22963c.f76739o != colorStateList) {
            c22963c.f76739o = colorStateList;
            c22963c.m29294i(false);
        }
    }

    public void setCollapsedTitleTextSize(float f10) {
        C22963c c22963c = this.f55735l;
        if (c22963c.f76735m != f10) {
            c22963c.f76735m = f10;
            c22963c.m29294i(false);
        }
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        C22963c c22963c = this.f55735l;
        if (c22963c.m29298m(typeface)) {
            c22963c.m29294i(false);
        }
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.f55708L;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f55708L = drawableMutate;
            if (drawableMutate != null) {
                int width = getWidth();
                int height = getHeight();
                ViewGroup viewGroup = this.f55719c;
                if (this.f55724e0 == 1 && viewGroup != null && this.f55737y) {
                    height = viewGroup.getBottom();
                }
                drawableMutate.setBounds(0, 0, width, height);
                this.f55708L.setCallback(this);
                this.f55708L.setAlpha(this.f55710Q);
            }
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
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
        C22963c c22963c = this.f55735l;
        if (c22963c.f76729j != i10) {
            c22963c.f76729j = i10;
            c22963c.m29294i(false);
        }
    }

    public void setExpandedTitleMarginBottom(int i10) {
        this.f55732j = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i10) {
        this.f55729h = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i10) {
        this.f55725f = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i10) {
        this.f55727g = i10;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i10) {
        this.f55735l.m29299n(i10);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        C22963c c22963c = this.f55735l;
        if (c22963c.f76737n != colorStateList) {
            c22963c.f76737n = colorStateList;
            c22963c.m29294i(false);
        }
    }

    public void setExpandedTitleTextSize(float f10) {
        C22963c c22963c = this.f55735l;
        if (c22963c.f76733l != f10) {
            c22963c.f76733l = f10;
            c22963c.m29294i(false);
        }
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        C22963c c22963c = this.f55735l;
        if (c22963c.m29300o(typeface)) {
            c22963c.m29294i(false);
        }
    }

    public void setExtraMultilineHeightEnabled(boolean z10) {
        this.f55733j0 = z10;
    }

    public void setForceApplySystemWindowInsetTop(boolean z10) {
        this.f55730h0 = z10;
    }

    public void setHyphenationFrequency(int i10) {
        this.f55735l.f76744q0 = i10;
    }

    public void setLineSpacingAdd(float f10) {
        this.f55735l.f76740o0 = f10;
    }

    public void setLineSpacingMultiplier(float f10) {
        this.f55735l.f76742p0 = f10;
    }

    public void setMaxLines(int i10) {
        C22963c c22963c = this.f55735l;
        if (i10 != c22963c.f76738n0) {
            c22963c.f76738n0 = i10;
            Bitmap bitmap = c22963c.f76695K;
            if (bitmap != null) {
                bitmap.recycle();
                c22963c.f76695K = null;
            }
            c22963c.m29294i(false);
        }
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z10) {
        this.f55735l.f76694J = z10;
    }

    public void setScrimAlpha(int i10) {
        ViewGroup viewGroup;
        if (i10 != this.f55710Q) {
            if (this.f55708L != null && (viewGroup = this.f55719c) != null) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                viewGroup.postInvalidateOnAnimation();
            }
            this.f55710Q = i10;
            WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
            postInvalidateOnAnimation();
        }
    }

    public void setScrimAnimationDuration(long j10) {
        this.f55713V = j10;
    }

    public void setScrimVisibleHeightTrigger(int i10) {
        if (this.f55718b0 != i10) {
            this.f55718b0 = i10;
            m22206d();
        }
    }

    public void setScrimsShown(boolean z10) {
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        boolean z11 = isLaidOut() && !isInEditMode();
        if (this.f55711T != z10) {
            if (z11) {
                int i10 = z10 ? 255 : 0;
                m22204a();
                ValueAnimator valueAnimator = this.f55712U;
                if (valueAnimator == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.f55712U = valueAnimator2;
                    valueAnimator2.setInterpolator(i10 > this.f55710Q ? this.f55714W : this.f55716a0);
                    this.f55712U.addUpdateListener(new C7985c(this));
                } else if (valueAnimator.isRunning()) {
                    this.f55712U.cancel();
                }
                this.f55712U.setDuration(this.f55713V);
                this.f55712U.setIntValues(this.f55710Q, i10);
                this.f55712U.start();
            } else {
                setScrimAlpha(z10 ? 255 : 0);
            }
            this.f55711T = z10;
        }
    }

    public void setStaticLayoutBuilderConfigurer(InterfaceC17541d interfaceC17541d) {
        C22963c c22963c = this.f55735l;
        if (interfaceC17541d != null) {
            c22963c.m29294i(true);
        } else {
            c22963c.getClass();
        }
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.f55709M;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f55709M = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f55709M.setState(getDrawableState());
                }
                Drawable drawable3 = this.f55709M;
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                drawable3.setLayoutDirection(getLayoutDirection());
                this.f55709M.setVisible(getVisibility() == 0, false);
                this.f55709M.setCallback(this);
                this.f55709M.setAlpha(this.f55710Q);
            }
            WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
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
        C22963c c22963c = this.f55735l;
        if (charSequence == null || !TextUtils.equals(c22963c.f76691G, charSequence)) {
            c22963c.f76691G = charSequence;
            c22963c.f76692H = null;
            Bitmap bitmap = c22963c.f76695K;
            if (bitmap != null) {
                bitmap.recycle();
                c22963c.f76695K = null;
            }
            c22963c.m29294i(false);
        }
        setContentDescription(getTitle());
    }

    public void setTitleCollapseMode(int i10) {
        this.f55724e0 = i10;
        boolean z10 = i10 == 1;
        this.f55735l.f76715c = z10;
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.f55724e0 == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
        }
        if (z10 && this.f55708L == null) {
            setContentScrimColor(getDefaultContentScrimColorForTitleCollapseFadeMode());
        }
    }

    public void setTitleEllipsize(TextUtils.TruncateAt truncateAt) {
        C22963c c22963c = this.f55735l;
        c22963c.f76690F = truncateAt;
        c22963c.m29294i(false);
    }

    public void setTitleEnabled(boolean z10) {
        if (z10 != this.f55737y) {
            this.f55737y = z10;
            setContentDescription(getTitle());
            m22205c();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(TimeInterpolator timeInterpolator) {
        C22963c c22963c = this.f55735l;
        c22963c.f76706V = timeInterpolator;
        c22963c.m29294i(false);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f55709M;
        if (drawable != null && drawable.isVisible() != z10) {
            this.f55709M.setVisible(z10, false);
        }
        Drawable drawable2 = this.f55708L;
        if (drawable2 == null || drawable2.isVisible() == z10) {
            return;
        }
        this.f55708L.setVisible(z10, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f55708L || drawable == this.f55709M;
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.collapsingToolbarLayoutStyle);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C17539b c17539b = new C17539b(context, attributeSet);
        c17539b.f55739a = 0;
        c17539b.f55740b = 0.5f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7477a.f25381o);
        c17539b.f55739a = typedArrayObtainStyledAttributes.getInt(0, 0);
        c17539b.f55740b = typedArrayObtainStyledAttributes.getFloat(1, 0.5f);
        typedArrayObtainStyledAttributes.recycle();
        return c17539b;
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i10) {
        int i11;
        ColorStateList colorStateListM31232a;
        ColorStateList colorStateListM31232a2;
        TextUtils.TruncateAt truncateAt;
        super(C2395a.m3770a(context, attributeSet, i10, R.style.Widget_Design_CollapsingToolbar), attributeSet, i10);
        this.f55715a = true;
        this.f55734k = new Rect();
        this.f55718b0 = -1;
        this.f55728g0 = 0;
        this.f55731i0 = 0;
        Context context2 = getContext();
        C22963c c22963c = new C22963c(this);
        this.f55735l = c22963c;
        c22963c.f76707W = C7829b.f26712e;
        c22963c.m29294i(false);
        c22963c.f76694J = false;
        this.f55736x = new C21209a(context2);
        int[] iArr = C7477a.f25380n;
        C22984x.m29315a(context2, attributeSet, i10, R.style.Widget_Design_CollapsingToolbar);
        C22984x.m29316b(context2, attributeSet, iArr, i10, R.style.Widget_Design_CollapsingToolbar, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i10, R.style.Widget_Design_CollapsingToolbar);
        int i12 = typedArrayObtainStyledAttributes.getInt(4, 8388691);
        if (c22963c.f76729j != i12) {
            c22963c.f76729j = i12;
            c22963c.m29294i(false);
        }
        c22963c.m29297l(typedArrayObtainStyledAttributes.getInt(0, 8388627));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        this.f55732j = dimensionPixelSize;
        this.f55729h = dimensionPixelSize;
        this.f55727g = dimensionPixelSize;
        this.f55725f = dimensionPixelSize;
        if (typedArrayObtainStyledAttributes.hasValue(8)) {
            this.f55725f = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            this.f55729h = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(9)) {
            this.f55727g = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.f55732j = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        }
        this.f55737y = typedArrayObtainStyledAttributes.getBoolean(20, true);
        setTitle(typedArrayObtainStyledAttributes.getText(18));
        c22963c.m29299n(R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
        c22963c.m29296k(R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (typedArrayObtainStyledAttributes.hasValue(10)) {
            c22963c.m29299n(typedArrayObtainStyledAttributes.getResourceId(10, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            c22963c.m29296k(typedArrayObtainStyledAttributes.getResourceId(1, 0));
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
        if (typedArrayObtainStyledAttributes.hasValue(11) && c22963c.f76737n != (colorStateListM31232a2 = C25116c.m31232a(context2, typedArrayObtainStyledAttributes, 11))) {
            c22963c.f76737n = colorStateListM31232a2;
            c22963c.m29294i(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2) && c22963c.f76739o != (colorStateListM31232a = C25116c.m31232a(context2, typedArrayObtainStyledAttributes, 2))) {
            c22963c.f76739o = colorStateListM31232a;
            c22963c.m29294i(false);
        }
        this.f55718b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, -1);
        if (typedArrayObtainStyledAttributes.hasValue(14) && (i11 = typedArrayObtainStyledAttributes.getInt(14, 1)) != c22963c.f76738n0) {
            c22963c.f76738n0 = i11;
            Bitmap bitmap = c22963c.f76695K;
            if (bitmap != null) {
                bitmap.recycle();
                c22963c.f76695K = null;
            }
            c22963c.m29294i(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            c22963c.f76706V = AnimationUtils.loadInterpolator(context2, typedArrayObtainStyledAttributes.getResourceId(21, 0));
            c22963c.m29294i(false);
        }
        this.f55713V = typedArrayObtainStyledAttributes.getInt(15, EnumC15503K.SMALLEST_WIDTH_TABLET);
        this.f55714W = C23338k.m29647d(context2, R.attr.motionEasingStandardInterpolator, C7829b.f26710c);
        this.f55716a0 = C23338k.m29647d(context2, R.attr.motionEasingStandardInterpolator, C7829b.f26711d);
        setContentScrim(typedArrayObtainStyledAttributes.getDrawable(3));
        setStatusBarScrim(typedArrayObtainStyledAttributes.getDrawable(17));
        setTitleCollapseMode(typedArrayObtainStyledAttributes.getInt(19, 0));
        this.f55717b = typedArrayObtainStyledAttributes.getResourceId(23, -1);
        this.f55730h0 = typedArrayObtainStyledAttributes.getBoolean(13, false);
        this.f55733j0 = typedArrayObtainStyledAttributes.getBoolean(12, false);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
        C17538a c17538a = new C17538a();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.d.m30944m(this, c17538a);
    }

    public void setCollapsedTitleTextColor(int i10) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i10));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        C17539b c17539b = new C17539b(-1, -1);
        c17539b.f55739a = 0;
        c17539b.f55740b = 0.5f;
        return c17539b;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C17539b c17539b = new C17539b(layoutParams);
        c17539b.f55739a = 0;
        c17539b.f55740b = 0.5f;
        return c17539b;
    }
}
