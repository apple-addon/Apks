package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import bf.C10018b;
import bf.C10020d;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import p037Bf.C0385g;
import p037Bf.C0388j;
import p037Bf.InterfaceC0392n;
import p103Ef.C1095a;
import p108F.C1202b0;
import p186If.C2395a;
import p279N5.C3874b0;
import p472We.C7477a;
import p491Xe.C7835h;
import p821q.C21712j;
import p821q.C21716n;
import p834qf.C22806b;
import p834qf.C22807c;
import p834qf.C22808d;
import p834qf.C22810f;
import p834qf.ViewTreeObserverOnPreDrawListenerC22809e;
import p855rf.C22957A;
import p855rf.C22959C;
import p855rf.C22964d;
import p855rf.C22984x;
import p943x2.C24861E;
import p943x2.C24873Q;
import p956xf.C25116c;
import pf.C21638b;
import pf.InterfaceC21637a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FloatingActionButton extends C22959C implements InterfaceC21637a, InterfaceC0392n, CoordinatorLayout.InterfaceC8843b {

    /* JADX INFO: renamed from: H */
    public final C21716n f56242H;

    /* JADX INFO: renamed from: L */
    public final C21638b f56243L;

    /* JADX INFO: renamed from: M */
    public C22810f f56244M;

    /* JADX INFO: renamed from: b */
    public ColorStateList f56245b;

    /* JADX INFO: renamed from: c */
    public PorterDuff.Mode f56246c;

    /* JADX INFO: renamed from: d */
    public ColorStateList f56247d;

    /* JADX INFO: renamed from: e */
    public PorterDuff.Mode f56248e;

    /* JADX INFO: renamed from: f */
    public ColorStateList f56249f;

    /* JADX INFO: renamed from: g */
    public int f56250g;

    /* JADX INFO: renamed from: h */
    public int f56251h;

    /* JADX INFO: renamed from: j */
    public int f56252j;

    /* JADX INFO: renamed from: k */
    public int f56253k;

    /* JADX INFO: renamed from: l */
    public boolean f56254l;

    /* JADX INFO: renamed from: x */
    public final Rect f56255x;

    /* JADX INFO: renamed from: y */
    public final Rect f56256y;

    /* JADX INFO: compiled from: MusicApp */
    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C17625b {
        public C17625b() {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C17626c<T extends FloatingActionButton> implements C17631e.f {

        /* JADX INFO: renamed from: a */
        public final BottomAppBar.C17549b f56260a;

        public C17626c(BottomAppBar.C17549b c17549b) {
            this.f56260a = c17549b;
        }

        @Override // com.google.android.material.floatingactionbutton.C17631e.f
        /* JADX INFO: renamed from: a */
        public final void mo22422a() {
            BottomAppBar.C17549b c17549b = this.f56260a;
            c17549b.getClass();
            BottomAppBar bottomAppBar = BottomAppBar.this;
            if (bottomAppBar.f55784F0 != 1) {
                return;
            }
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            float translationX = floatingActionButton.getTranslationX();
            float f10 = bottomAppBar.getTopEdgeTreatment().f36679e;
            C0385g c0385g = bottomAppBar.f55779A0;
            if (f10 != translationX) {
                bottomAppBar.getTopEdgeTreatment().f36679e = translationX;
                c0385g.invalidateSelf();
            }
            float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
            if (bottomAppBar.getTopEdgeTreatment().f36678d != fMax) {
                bottomAppBar.getTopEdgeTreatment().m14260b(fMax);
                c0385g.invalidateSelf();
            }
            c0385g.m668n(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }

        @Override // com.google.android.material.floatingactionbutton.C17631e.f
        /* JADX INFO: renamed from: b */
        public final void mo22423b() {
            BottomAppBar.C17549b c17549b = this.f56260a;
            c17549b.getClass();
            BottomAppBar bottomAppBar = BottomAppBar.this;
            C0385g c0385g = bottomAppBar.f55779A0;
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            c0385g.m668n((floatingActionButton.getVisibility() == 0 && bottomAppBar.f55784F0 == 1) ? floatingActionButton.getScaleY() : 0.0f);
        }

        public final boolean equals(Object obj) {
            return (obj instanceof C17626c) && ((C17626c) obj).f56260a.equals(this.f56260a);
        }

        public final int hashCode() {
            return this.f56260a.hashCode();
        }
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    private C17631e getImpl() {
        if (this.f56244M == null) {
            this.f56244M = new C22810f(this, new C17625b());
        }
        return this.f56244M;
    }

    @Override // pf.InterfaceC21637a
    /* JADX INFO: renamed from: a */
    public final boolean mo22409a() {
        return this.f56243L.f70244b;
    }

    /* JADX INFO: renamed from: d */
    public final void m22410d(AnimatorListenerAdapter animatorListenerAdapter) {
        C17631e impl = getImpl();
        if (impl.f56302t == null) {
            impl.f56302t = new ArrayList<>();
        }
        impl.f56302t.add(animatorListenerAdapter);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().mo22433j(getDrawableState());
    }

    /* JADX INFO: renamed from: e */
    public final void m22411e(C10020d c10020d) {
        C17631e impl = getImpl();
        if (impl.f56301s == null) {
            impl.f56301s = new ArrayList<>();
        }
        impl.f56301s.add(c10020d);
    }

    /* JADX INFO: renamed from: f */
    public final void m22412f(BottomAppBar.C17549b c17549b) {
        C17631e impl = getImpl();
        C17626c c17626c = new C17626c(c17549b);
        if (impl.f56303u == null) {
            impl.f56303u = new ArrayList<>();
        }
        impl.f56303u.add(c17626c);
    }

    /* JADX INFO: renamed from: g */
    public final int m22413g(int i10) {
        int i11 = this.f56251h;
        if (i11 != 0) {
            return i11;
        }
        Resources resources = getResources();
        if (i10 != -1) {
            return i10 != 1 ? resources.getDimensionPixelSize(R.dimen.design_fab_size_normal) : resources.getDimensionPixelSize(R.dimen.design_fab_size_mini);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? m22413g(1) : m22413g(0);
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f56245b;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f56246c;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC8843b
    public CoordinatorLayout.AbstractC8844c<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().mo22428e();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f56291i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().f56292j;
    }

    public Drawable getContentBackground() {
        return getImpl().f56287e;
    }

    public int getCustomSize() {
        return this.f56251h;
    }

    public int getExpandedComponentIdHint() {
        return this.f56243L.f70245c;
    }

    public C7835h getHideMotionSpec() {
        return getImpl().f56296n;
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f56249f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f56249f;
    }

    @Override // p037Bf.InterfaceC0392n
    public C0388j getShapeAppearanceModel() {
        C0388j c0388j = getImpl().f56283a;
        c0388j.getClass();
        return c0388j;
    }

    public C7835h getShowMotionSpec() {
        return getImpl().f56295m;
    }

    public int getSize() {
        return this.f56250g;
    }

    public int getSizeDimension() {
        return m22413g(this.f56250g);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f56247d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f56248e;
    }

    public boolean getUseCompatPadding() {
        return this.f56254l;
    }

    /* JADX INFO: renamed from: h */
    public final void m22414h(C10018b c10018b, boolean z10) {
        C17631e impl = getImpl();
        C17630d c17630d = c10018b == null ? null : new C17630d(this, c10018b);
        if (impl.f56304v.getVisibility() == 0) {
            if (impl.f56300r == 1) {
                return;
            }
        } else if (impl.f56300r != 2) {
            return;
        }
        Animator animator = impl.f56294l;
        if (animator != null) {
            animator.cancel();
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        FloatingActionButton floatingActionButton = impl.f56304v;
        if (!floatingActionButton.isLaidOut() || floatingActionButton.isInEditMode()) {
            floatingActionButton.m29280b(z10 ? 8 : 4, z10);
            if (c17630d != null) {
                c17630d.f56268a.mo14258a(c17630d.f56269b);
                return;
            }
            return;
        }
        C7835h c7835h = impl.f56296n;
        AnimatorSet animatorSetM22426b = c7835h != null ? impl.m22426b(c7835h, 0.0f, 0.0f, 0.0f) : impl.m22427c(0.0f, 0.4f, 0.4f, C17631e.f56273F, C17631e.f56274G);
        animatorSetM22426b.addListener(new C22807c(impl, z10, c17630d));
        ArrayList<Animator.AnimatorListener> arrayList = impl.f56302t;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetM22426b.addListener(it.next());
            }
        }
        animatorSetM22426b.start();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m22415i() {
        C17631e impl = getImpl();
        if (impl.f56304v.getVisibility() == 0) {
            if (impl.f56300r != 1) {
                return false;
            }
        } else if (impl.f56300r == 2) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m22416j() {
        C17631e impl = getImpl();
        if (impl.f56304v.getVisibility() != 0) {
            if (impl.f56300r != 2) {
                return false;
            }
        } else if (impl.f56300r == 1) {
            return false;
        }
        return true;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().mo22431h();
    }

    /* JADX INFO: renamed from: k */
    public final void m22417k(Rect rect) {
        int i10 = rect.left;
        Rect rect2 = this.f56255x;
        rect.left = i10 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    /* JADX INFO: renamed from: l */
    public final void m22418l() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f56247d;
        if (colorStateList == null) {
            drawable.clearColorFilter();
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f56248e;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(C21712j.m28407c(colorForState, mode));
    }

    /* JADX INFO: renamed from: m */
    public final void m22419m(C10018b.a aVar, boolean z10) {
        C17631e impl = getImpl();
        C17630d c17630d = aVar == null ? null : new C17630d(this, aVar);
        if (impl.f56304v.getVisibility() != 0) {
            if (impl.f56300r == 2) {
                return;
            }
        } else if (impl.f56300r != 1) {
            return;
        }
        Animator animator = impl.f56294l;
        if (animator != null) {
            animator.cancel();
        }
        boolean z11 = impl.f56295m == null;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        FloatingActionButton floatingActionButton = impl.f56304v;
        boolean z12 = floatingActionButton.isLaidOut() && !floatingActionButton.isInEditMode();
        Matrix matrix = impl.f56281A;
        if (!z12) {
            floatingActionButton.m29280b(0, z10);
            floatingActionButton.setAlpha(1.0f);
            floatingActionButton.setScaleY(1.0f);
            floatingActionButton.setScaleX(1.0f);
            impl.f56298p = 1.0f;
            impl.m22425a(1.0f, matrix);
            floatingActionButton.setImageMatrix(matrix);
            if (c17630d != null) {
                c17630d.f56268a.mo14259b();
                return;
            }
            return;
        }
        if (floatingActionButton.getVisibility() != 0) {
            floatingActionButton.setAlpha(0.0f);
            floatingActionButton.setScaleY(z11 ? 0.4f : 0.0f);
            floatingActionButton.setScaleX(z11 ? 0.4f : 0.0f);
            float f10 = z11 ? 0.4f : 0.0f;
            impl.f56298p = f10;
            impl.m22425a(f10, matrix);
            floatingActionButton.setImageMatrix(matrix);
        }
        C7835h c7835h = impl.f56295m;
        AnimatorSet animatorSetM22426b = c7835h != null ? impl.m22426b(c7835h, 1.0f, 1.0f, 1.0f) : impl.m22427c(1.0f, 1.0f, 1.0f, C17631e.f56271D, C17631e.f56272E);
        animatorSetM22426b.addListener(new C22808d(impl, z10, c17630d));
        ArrayList<Animator.AnimatorListener> arrayList = impl.f56301s;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetM22426b.addListener(it.next());
            }
        }
        animatorSetM22426b.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C17631e impl = getImpl();
        C0385g c0385g = impl.f56284b;
        FloatingActionButton floatingActionButton = impl.f56304v;
        if (c0385g != null) {
            C3874b0.m5966k(floatingActionButton, c0385g);
        }
        if (impl instanceof C22810f) {
            return;
        }
        ViewTreeObserver viewTreeObserver = floatingActionButton.getViewTreeObserver();
        if (impl.f56282B == null) {
            impl.f56282B = new ViewTreeObserverOnPreDrawListenerC22809e(impl);
        }
        viewTreeObserver.addOnPreDrawListener(impl.f56282B);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C17631e impl = getImpl();
        ViewTreeObserver viewTreeObserver = impl.f56304v.getViewTreeObserver();
        ViewTreeObserverOnPreDrawListenerC22809e viewTreeObserverOnPreDrawListenerC22809e = impl.f56282B;
        if (viewTreeObserverOnPreDrawListenerC22809e != null) {
            viewTreeObserver.removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC22809e);
            impl.f56282B = null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int sizeDimension = getSizeDimension();
        this.f56252j = (sizeDimension - this.f56253k) / 2;
        getImpl().m22440q();
        int iMin = Math.min(View.resolveSize(sizeDimension, i10), View.resolveSize(sizeDimension, i11));
        Rect rect = this.f56255x;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C1095a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1095a c1095a = (C1095a) parcelable;
        super.onRestoreInstanceState(c1095a.f4562a);
        Bundle bundle = c1095a.f3395c.get("expandableWidgetHelper");
        bundle.getClass();
        C21638b c21638b = this.f56243L;
        c21638b.getClass();
        c21638b.f70244b = bundle.getBoolean(EditorialElement.DisplayStyle.EXPANDED, false);
        c21638b.f70245c = bundle.getInt("expandedComponentIdHint", 0);
        if (c21638b.f70244b) {
            View view = c21638b.f70243a;
            ViewParent parent = view.getParent();
            if (parent instanceof CoordinatorLayout) {
                ((CoordinatorLayout) parent).m11599c(view);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        C1095a c1095a = new C1095a(parcelableOnSaveInstanceState);
        C1202b0<String, Bundle> c1202b0 = c1095a.f3395c;
        C21638b c21638b = this.f56243L;
        c21638b.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean(EditorialElement.DisplayStyle.EXPANDED, c21638b.f70244b);
        bundle.putInt("expandedComponentIdHint", c21638b.f70245c);
        c1202b0.put("expandableWidgetHelper", bundle);
        return c1095a;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            Rect rect = this.f56256y;
            rect.set(0, 0, measuredWidth, measuredHeight);
            m22417k(rect);
            C22810f c22810f = this.f56244M;
            int i10 = -(c22810f.f56288f ? Math.max((c22810f.f56293k - c22810f.f56304v.getSizeDimension()) / 2, 0) : 0);
            rect.inset(i10, i10);
            if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f56245b != colorStateList) {
            this.f56245b = colorStateList;
            C17631e impl = getImpl();
            C0385g c0385g = impl.f56284b;
            if (c0385g != null) {
                c0385g.setTintList(colorStateList);
            }
            C22806b c22806b = impl.f56286d;
            if (c22806b != null) {
                if (colorStateList != null) {
                    c22806b.f76027m = colorStateList.getColorForState(c22806b.getState(), c22806b.f76027m);
                }
                c22806b.f76030p = colorStateList;
                c22806b.f76028n = true;
                c22806b.invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f56246c != mode) {
            this.f56246c = mode;
            C0385g c0385g = getImpl().f56284b;
            if (c0385g != null) {
                c0385g.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f10) {
        C17631e impl = getImpl();
        if (impl.f56290h != f10) {
            impl.f56290h = f10;
            impl.mo22434k(f10, impl.f56291i, impl.f56292j);
        }
    }

    public void setCompatElevationResource(int i10) {
        setCompatElevation(getResources().getDimension(i10));
    }

    public void setCompatHoveredFocusedTranslationZ(float f10) {
        C17631e impl = getImpl();
        if (impl.f56291i != f10) {
            impl.f56291i = f10;
            impl.mo22434k(impl.f56290h, f10, impl.f56292j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i10) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i10));
    }

    public void setCompatPressedTranslationZ(float f10) {
        C17631e impl = getImpl();
        if (impl.f56292j != f10) {
            impl.f56292j = f10;
            impl.mo22434k(impl.f56290h, impl.f56291i, f10);
        }
    }

    public void setCompatPressedTranslationZResource(int i10) {
        setCompatPressedTranslationZ(getResources().getDimension(i10));
    }

    public void setCustomSize(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i10 != this.f56251h) {
            this.f56251h = i10;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        C0385g c0385g = getImpl().f56284b;
        if (c0385g != null) {
            c0385g.m666l(f10);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        if (z10 != getImpl().f56288f) {
            getImpl().f56288f = z10;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i10) {
        this.f56243L.f70245c = i10;
    }

    public void setHideMotionSpec(C7835h c7835h) {
        getImpl().f56296n = c7835h;
    }

    public void setHideMotionSpecResource(int i10) {
        setHideMotionSpec(C7835h.m10269b(getContext(), i10));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            C17631e impl = getImpl();
            float f10 = impl.f56298p;
            impl.f56298p = f10;
            Matrix matrix = impl.f56281A;
            impl.m22425a(f10, matrix);
            impl.f56304v.setImageMatrix(matrix);
            if (this.f56247d != null) {
                m22418l();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        this.f56242H.m28423c(i10);
        m22418l();
    }

    public void setMaxImageSize(int i10) {
        this.f56253k = i10;
        C17631e impl = getImpl();
        if (impl.f56299q != i10) {
            impl.f56299q = i10;
            float f10 = impl.f56298p;
            impl.f56298p = f10;
            Matrix matrix = impl.f56281A;
            impl.m22425a(f10, matrix);
            impl.f56304v.setImageMatrix(matrix);
        }
    }

    public void setRippleColor(int i10) {
        setRippleColor(ColorStateList.valueOf(i10));
    }

    @Override // android.view.View
    public void setScaleX(float f10) {
        super.setScaleX(f10);
        ArrayList<C17631e.f> arrayList = getImpl().f56303u;
        if (arrayList != null) {
            Iterator<C17631e.f> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo22423b();
            }
        }
    }

    @Override // android.view.View
    public void setScaleY(float f10) {
        super.setScaleY(f10);
        ArrayList<C17631e.f> arrayList = getImpl().f56303u;
        if (arrayList != null) {
            Iterator<C17631e.f> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo22423b();
            }
        }
    }

    public void setShadowPaddingEnabled(boolean z10) {
        C17631e impl = getImpl();
        impl.f56289g = z10;
        impl.m22440q();
    }

    @Override // p037Bf.InterfaceC0392n
    public void setShapeAppearanceModel(C0388j c0388j) {
        getImpl().m22437n(c0388j);
    }

    public void setShowMotionSpec(C7835h c7835h) {
        getImpl().f56295m = c7835h;
    }

    public void setShowMotionSpecResource(int i10) {
        setShowMotionSpec(C7835h.m10269b(getContext(), i10));
    }

    public void setSize(int i10) {
        this.f56251h = 0;
        if (i10 != this.f56250g) {
            this.f56250g = i10;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f56247d != colorStateList) {
            this.f56247d = colorStateList;
            m22418l();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f56248e != mode) {
            this.f56248e = mode;
            m22418l();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f10) {
        super.setTranslationX(f10);
        getImpl().m22435l();
    }

    @Override // android.view.View
    public void setTranslationY(float f10) {
        super.setTranslationY(f10);
        getImpl().m22435l();
    }

    @Override // android.view.View
    public void setTranslationZ(float f10) {
        super.setTranslationZ(f10);
        getImpl().m22435l();
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f56254l != z10) {
            this.f56254l = z10;
            getImpl().mo22432i();
        }
    }

    @Override // p855rf.C22959C, android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.AbstractC8844c<T> {

        /* JADX INFO: renamed from: a */
        public Rect f56257a;

        /* JADX INFO: renamed from: b */
        public final boolean f56258b;

        public BaseBehavior() {
            this.f56258b = true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: e */
        public final boolean mo11612e(Rect rect, View view) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            int left = floatingActionButton.getLeft();
            Rect rect2 = floatingActionButton.f56255x;
            rect.set(left + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: h */
        public final void mo11615h(CoordinatorLayout.C8847f c8847f) {
            if (c8847f.f30917h == 0) {
                c8847f.f30917h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: i */
        public final boolean mo11616i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                m22420x(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.C8847f ? ((CoordinatorLayout.C8847f) layoutParams).f30910a instanceof BottomSheetBehavior : false) {
                    m22421y(view2, floatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: m */
        public final boolean mo10441m(CoordinatorLayout coordinatorLayout, View view, int i10) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            List<View> listM11601e = coordinatorLayout.m11601e(floatingActionButton);
            int size = listM11601e.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                View view2 = listM11601e.get(i12);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof CoordinatorLayout.C8847f ? ((CoordinatorLayout.C8847f) layoutParams).f30910a instanceof BottomSheetBehavior : false) && m22421y(view2, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (m22420x(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.m11605q(floatingActionButton, i10);
            Rect rect = floatingActionButton.f56255x;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                CoordinatorLayout.C8847f c8847f = (CoordinatorLayout.C8847f) floatingActionButton.getLayoutParams();
                int i13 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) c8847f).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) c8847f).leftMargin ? -rect.left : 0;
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) c8847f).bottomMargin) {
                    i11 = rect.bottom;
                } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) c8847f).topMargin) {
                    i11 = -rect.top;
                }
                if (i11 != 0) {
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    floatingActionButton.offsetTopAndBottom(i11);
                }
                if (i13 != 0) {
                    WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                    floatingActionButton.offsetLeftAndRight(i13);
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: x */
        public final boolean m22420x(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!(this.f56258b && ((CoordinatorLayout.C8847f) floatingActionButton.getLayoutParams()).f30915f == appBarLayout.getId() && floatingActionButton.getUserSetVisibility() == 0)) {
                return false;
            }
            if (this.f56257a == null) {
                this.f56257a = new Rect();
            }
            Rect rect = this.f56257a;
            C22964d.m29304a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.m22414h(null, false);
            } else {
                floatingActionButton.m22419m(null, false);
            }
            return true;
        }

        /* JADX INFO: renamed from: y */
        public final boolean m22421y(View view, FloatingActionButton floatingActionButton) {
            if (!(this.f56258b && ((CoordinatorLayout.C8847f) floatingActionButton.getLayoutParams()).f30915f == view.getId() && floatingActionButton.getUserSetVisibility() == 0)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C8847f) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.m22414h(null, false);
            } else {
                floatingActionButton.m22419m(null, false);
            }
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7477a.f25385s);
            this.f56258b = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.floatingActionButtonStyle);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f56249f != colorStateList) {
            this.f56249f = colorStateList;
            getImpl().mo22436m(this.f56249f);
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet, int i10) {
        super(C2395a.m3770a(context, attributeSet, i10, R.style.Widget_Design_FloatingActionButton), attributeSet, i10);
        this.f56255x = new Rect();
        this.f56256y = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayM29318d = C22984x.m29318d(context2, attributeSet, C7477a.f25384r, i10, R.style.Widget_Design_FloatingActionButton, new int[0]);
        this.f56245b = C25116c.m31232a(context2, typedArrayM29318d, 1);
        this.f56246c = C22957A.m29279e(typedArrayM29318d.getInt(2, -1), null);
        this.f56249f = C25116c.m31232a(context2, typedArrayM29318d, 12);
        this.f56250g = typedArrayM29318d.getInt(7, -1);
        this.f56251h = typedArrayM29318d.getDimensionPixelSize(6, 0);
        int dimensionPixelSize = typedArrayM29318d.getDimensionPixelSize(3, 0);
        float dimension = typedArrayM29318d.getDimension(4, 0.0f);
        float dimension2 = typedArrayM29318d.getDimension(9, 0.0f);
        float dimension3 = typedArrayM29318d.getDimension(11, 0.0f);
        this.f56254l = typedArrayM29318d.getBoolean(16, false);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.mtrl_fab_min_touch_target);
        setMaxImageSize(typedArrayM29318d.getDimensionPixelSize(10, 0));
        C7835h c7835hM10268a = C7835h.m10268a(context2, typedArrayM29318d, 15);
        C7835h c7835hM10268a2 = C7835h.m10268a(context2, typedArrayM29318d, 8);
        C0388j c0388jM684a = C0388j.m679d(context2, attributeSet, i10, R.style.Widget_Design_FloatingActionButton, C0388j.f1332m).m684a();
        boolean z10 = typedArrayM29318d.getBoolean(5, false);
        setEnabled(typedArrayM29318d.getBoolean(0, true));
        typedArrayM29318d.recycle();
        C21716n c21716n = new C21716n(this);
        this.f56242H = c21716n;
        c21716n.m28422b(attributeSet, i10);
        this.f56243L = new C21638b(this);
        getImpl().m22437n(c0388jM684a);
        getImpl().mo22430g(this.f56245b, this.f56246c, this.f56249f, dimensionPixelSize);
        getImpl().f56293k = dimensionPixelSize2;
        C17631e impl = getImpl();
        if (impl.f56290h != dimension) {
            impl.f56290h = dimension;
            impl.mo22434k(dimension, impl.f56291i, impl.f56292j);
        }
        C17631e impl2 = getImpl();
        if (impl2.f56291i != dimension2) {
            impl2.f56291i = dimension2;
            impl2.mo22434k(impl2.f56290h, dimension2, impl2.f56292j);
        }
        C17631e impl3 = getImpl();
        if (impl3.f56292j != dimension3) {
            impl3.f56292j = dimension3;
            impl3.mo22434k(impl3.f56290h, impl3.f56291i, dimension3);
        }
        getImpl().f56295m = c7835hM10268a;
        getImpl().f56296n = c7835hM10268a2;
        getImpl().f56288f = z10;
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC17624a {
        /* JADX INFO: renamed from: b */
        public void mo14259b() {
        }

        /* JADX INFO: renamed from: a */
        public void mo14258a(FloatingActionButton floatingActionButton) {
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
    }
}
