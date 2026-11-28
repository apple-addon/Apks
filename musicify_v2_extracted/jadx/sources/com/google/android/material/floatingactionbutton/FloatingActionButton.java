package com.google.android.material.floatingactionbutton;

import Bf.g;
import Bf.j;
import Bf.n;
import N5.b0;
import Xe.h;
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
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import p330q.C5731j;
import p330q.C5735n;
import p344qf.f;
import p365rf.A;
import p365rf.C;
import p365rf.C6256d;
import p365rf.x;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FloatingActionButton extends C implements p325pf.a, n, CoordinatorLayout.b {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final C5735n f54785H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final p325pf.b f54786L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public f f54787M;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f54788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f54789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f54790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f54791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f54792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f54793g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f54794h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f54795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f54796k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Rect f54797x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Rect f54798y;

    /* JADX INFO: compiled from: MusicApp */
    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b {
        public b() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c<T extends FloatingActionButton> implements e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BottomAppBar.b f54802a;

        public c(BottomAppBar.b bVar) {
            this.f54802a = bVar;
        }

        @Override // com.google.android.material.floatingactionbutton.e.f
        public final void a() {
            BottomAppBar.b bVar = this.f54802a;
            bVar.getClass();
            BottomAppBar bottomAppBar = BottomAppBar.this;
            if (bottomAppBar.f54336F0 != 1) {
                return;
            }
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            float translationX = floatingActionButton.getTranslationX();
            float f10 = bottomAppBar.getTopEdgeTreatment().f36118e;
            g gVar = bottomAppBar.f54331A0;
            if (f10 != translationX) {
                bottomAppBar.getTopEdgeTreatment().f36118e = translationX;
                gVar.invalidateSelf();
            }
            float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
            if (bottomAppBar.getTopEdgeTreatment().f36117d != fMax) {
                bottomAppBar.getTopEdgeTreatment().b(fMax);
                gVar.invalidateSelf();
            }
            gVar.n(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }

        @Override // com.google.android.material.floatingactionbutton.e.f
        public final void b() {
            BottomAppBar.b bVar = this.f54802a;
            bVar.getClass();
            BottomAppBar bottomAppBar = BottomAppBar.this;
            g gVar = bottomAppBar.f54331A0;
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            gVar.n((floatingActionButton.getVisibility() == 0 && bottomAppBar.f54336F0 == 1) ? floatingActionButton.getScaleY() : 0.0f);
        }

        public final boolean equals(Object obj) {
            return (obj instanceof c) && ((c) obj).f54802a.equals(this.f54802a);
        }

        public final int hashCode() {
            return this.f54802a.hashCode();
        }
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    private e getImpl() {
        if (this.f54787M == null) {
            this.f54787M = new f(this, new b());
        }
        return this.f54787M;
    }

    @Override // p325pf.a
    public final boolean a() {
        return this.f54786L.f68553b;
    }

    public final void d(AnimatorListenerAdapter animatorListenerAdapter) {
        e impl = getImpl();
        if (impl.f54843t == null) {
            impl.f54843t = new ArrayList<>();
        }
        impl.f54843t.add(animatorListenerAdapter);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().j(getDrawableState());
    }

    public final void e(p039bf.d dVar) {
        e impl = getImpl();
        if (impl.f54842s == null) {
            impl.f54842s = new ArrayList<>();
        }
        impl.f54842s.add(dVar);
    }

    public final void f(BottomAppBar.b bVar) {
        e impl = getImpl();
        c cVar = new c(bVar);
        if (impl.f54844u == null) {
            impl.f54844u = new ArrayList<>();
        }
        impl.f54844u.add(cVar);
    }

    public final int g(int i10) {
        int i11 = this.f54794h;
        if (i11 != 0) {
            return i11;
        }
        Resources resources = getResources();
        if (i10 != -1) {
            return i10 != 1 ? resources.getDimensionPixelSize(R.dimen.design_fab_size_normal) : resources.getDimensionPixelSize(R.dimen.design_fab_size_mini);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? g(1) : g(0);
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f54788b;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f54789c;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().e();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f54833i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().f54834j;
    }

    public Drawable getContentBackground() {
        return getImpl().f54829e;
    }

    public int getCustomSize() {
        return this.f54794h;
    }

    public int getExpandedComponentIdHint() {
        return this.f54786L.f68554c;
    }

    public h getHideMotionSpec() {
        return getImpl().f54837n;
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f54792f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f54792f;
    }

    @Override // Bf.n
    public j getShapeAppearanceModel() {
        j jVar = getImpl().f54825a;
        jVar.getClass();
        return jVar;
    }

    public h getShowMotionSpec() {
        return getImpl().f54836m;
    }

    public int getSize() {
        return this.f54793g;
    }

    public int getSizeDimension() {
        return g(this.f54793g);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f54790d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f54791e;
    }

    public boolean getUseCompatPadding() {
        return this.l;
    }

    public final void h(p039bf.b bVar, boolean z10) {
        e impl = getImpl();
        d dVar = bVar == null ? null : new d(this, bVar);
        if (impl.f54845v.getVisibility() == 0) {
            if (impl.f54841r == 1) {
                return;
            }
        } else if (impl.f54841r != 2) {
            return;
        }
        Animator animator = impl.l;
        if (animator != null) {
            animator.cancel();
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        FloatingActionButton floatingActionButton = impl.f54845v;
        if (!floatingActionButton.isLaidOut() || floatingActionButton.isInEditMode()) {
            floatingActionButton.b(z10 ? 8 : 4, z10);
            if (dVar != null) {
                dVar.f54810a.a(dVar.f54811b);
                return;
            }
            return;
        }
        h hVar = impl.f54837n;
        AnimatorSet animatorSetB = hVar != null ? impl.b(hVar, 0.0f, 0.0f, 0.0f) : impl.c(0.0f, 0.4f, 0.4f, e.f54815F, e.f54816G);
        animatorSetB.addListener(new p344qf.c(impl, z10, dVar));
        ArrayList<Animator.AnimatorListener> arrayList = impl.f54843t;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetB.addListener(it.next());
            }
        }
        animatorSetB.start();
    }

    public final boolean i() {
        e impl = getImpl();
        if (impl.f54845v.getVisibility() == 0) {
            if (impl.f54841r != 1) {
                return false;
            }
        } else if (impl.f54841r == 2) {
            return false;
        }
        return true;
    }

    public final boolean j() {
        e impl = getImpl();
        if (impl.f54845v.getVisibility() != 0) {
            if (impl.f54841r != 2) {
                return false;
            }
        } else if (impl.f54841r == 1) {
            return false;
        }
        return true;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().h();
    }

    public final void k(Rect rect) {
        int i10 = rect.left;
        Rect rect2 = this.f54797x;
        rect.left = i10 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    public final void l() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f54790d;
        if (colorStateList == null) {
            drawable.clearColorFilter();
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f54791e;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(C5731j.c(colorForState, mode));
    }

    public final void m(bf.b.a aVar, boolean z10) {
        e impl = getImpl();
        d dVar = aVar == null ? null : new d(this, aVar);
        if (impl.f54845v.getVisibility() != 0) {
            if (impl.f54841r == 2) {
                return;
            }
        } else if (impl.f54841r != 1) {
            return;
        }
        Animator animator = impl.l;
        if (animator != null) {
            animator.cancel();
        }
        boolean z11 = impl.f54836m == null;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        FloatingActionButton floatingActionButton = impl.f54845v;
        boolean z12 = floatingActionButton.isLaidOut() && !floatingActionButton.isInEditMode();
        Matrix matrix = impl.f54823A;
        if (!z12) {
            floatingActionButton.b(0, z10);
            floatingActionButton.setAlpha(1.0f);
            floatingActionButton.setScaleY(1.0f);
            floatingActionButton.setScaleX(1.0f);
            impl.f54839p = 1.0f;
            impl.a(1.0f, matrix);
            floatingActionButton.setImageMatrix(matrix);
            if (dVar != null) {
                dVar.f54810a.b();
                return;
            }
            return;
        }
        if (floatingActionButton.getVisibility() != 0) {
            floatingActionButton.setAlpha(0.0f);
            floatingActionButton.setScaleY(z11 ? 0.4f : 0.0f);
            floatingActionButton.setScaleX(z11 ? 0.4f : 0.0f);
            float f10 = z11 ? 0.4f : 0.0f;
            impl.f54839p = f10;
            impl.a(f10, matrix);
            floatingActionButton.setImageMatrix(matrix);
        }
        h hVar = impl.f54836m;
        AnimatorSet animatorSetB = hVar != null ? impl.b(hVar, 1.0f, 1.0f, 1.0f) : impl.c(1.0f, 1.0f, 1.0f, e.f54813D, e.f54814E);
        animatorSetB.addListener(new p344qf.d(impl, z10, dVar));
        ArrayList<Animator.AnimatorListener> arrayList = impl.f54842s;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetB.addListener(it.next());
            }
        }
        animatorSetB.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e impl = getImpl();
        g gVar = impl.f54826b;
        FloatingActionButton floatingActionButton = impl.f54845v;
        if (gVar != null) {
            b0.k(floatingActionButton, gVar);
        }
        if (impl instanceof f) {
            return;
        }
        ViewTreeObserver viewTreeObserver = floatingActionButton.getViewTreeObserver();
        if (impl.f54824B == null) {
            impl.f54824B = new p344qf.e(impl);
        }
        viewTreeObserver.addOnPreDrawListener(impl.f54824B);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e impl = getImpl();
        ViewTreeObserver viewTreeObserver = impl.f54845v.getViewTreeObserver();
        p344qf.e eVar = impl.f54824B;
        if (eVar != null) {
            viewTreeObserver.removeOnPreDrawListener(eVar);
            impl.f54824B = null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int sizeDimension = getSizeDimension();
        this.f54795j = (sizeDimension - this.f54796k) / 2;
        getImpl().q();
        int iMin = Math.min(View.resolveSize(sizeDimension, i10), View.resolveSize(sizeDimension, i11));
        Rect rect = this.f54797x;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Ef.a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Ef.a aVar = (Ef.a) parcelable;
        super.onRestoreInstanceState(aVar.f4542a);
        Bundle bundle = aVar.f3387c.get("expandableWidgetHelper");
        bundle.getClass();
        p325pf.b bVar = this.f54786L;
        bVar.getClass();
        bVar.f68553b = bundle.getBoolean(EditorialElement.DisplayStyle.EXPANDED, false);
        bVar.f68554c = bundle.getInt("expandedComponentIdHint", 0);
        if (bVar.f68553b) {
            View view = bVar.f68552a;
            ViewParent parent = view.getParent();
            if (parent instanceof CoordinatorLayout) {
                ((CoordinatorLayout) parent).c(view);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        Ef.a aVar = new Ef.a(parcelableOnSaveInstanceState);
        F.b0<String, Bundle> b0Var = aVar.f3387c;
        p325pf.b bVar = this.f54786L;
        bVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean(EditorialElement.DisplayStyle.EXPANDED, bVar.f68553b);
        bundle.putInt("expandedComponentIdHint", bVar.f68554c);
        b0Var.put("expandableWidgetHelper", bundle);
        return aVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            Rect rect = this.f54798y;
            rect.set(0, 0, measuredWidth, measuredHeight);
            k(rect);
            f fVar = this.f54787M;
            int i10 = -(fVar.f54830f ? Math.max((fVar.f54835k - fVar.f54845v.getSizeDimension()) / 2, 0) : 0);
            rect.inset(i10, i10);
            if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f54788b != colorStateList) {
            this.f54788b = colorStateList;
            e impl = getImpl();
            g gVar = impl.f54826b;
            if (gVar != null) {
                gVar.setTintList(colorStateList);
            }
            p344qf.b bVar = impl.f54828d;
            if (bVar != null) {
                if (colorStateList != null) {
                    bVar.f74313m = colorStateList.getColorForState(bVar.getState(), bVar.f74313m);
                }
                bVar.f74316p = colorStateList;
                bVar.f74314n = true;
                bVar.invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f54789c != mode) {
            this.f54789c = mode;
            g gVar = getImpl().f54826b;
            if (gVar != null) {
                gVar.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f10) {
        e impl = getImpl();
        if (impl.f54832h != f10) {
            impl.f54832h = f10;
            impl.k(f10, impl.f54833i, impl.f54834j);
        }
    }

    public void setCompatElevationResource(int i10) {
        setCompatElevation(getResources().getDimension(i10));
    }

    public void setCompatHoveredFocusedTranslationZ(float f10) {
        e impl = getImpl();
        if (impl.f54833i != f10) {
            impl.f54833i = f10;
            impl.k(impl.f54832h, f10, impl.f54834j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i10) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i10));
    }

    public void setCompatPressedTranslationZ(float f10) {
        e impl = getImpl();
        if (impl.f54834j != f10) {
            impl.f54834j = f10;
            impl.k(impl.f54832h, impl.f54833i, f10);
        }
    }

    public void setCompatPressedTranslationZResource(int i10) {
        setCompatPressedTranslationZ(getResources().getDimension(i10));
    }

    public void setCustomSize(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i10 != this.f54794h) {
            this.f54794h = i10;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        g gVar = getImpl().f54826b;
        if (gVar != null) {
            gVar.l(f10);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        if (z10 != getImpl().f54830f) {
            getImpl().f54830f = z10;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i10) {
        this.f54786L.f68554c = i10;
    }

    public void setHideMotionSpec(h hVar) {
        getImpl().f54837n = hVar;
    }

    public void setHideMotionSpecResource(int i10) {
        setHideMotionSpec(h.b(getContext(), i10));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            e impl = getImpl();
            float f10 = impl.f54839p;
            impl.f54839p = f10;
            Matrix matrix = impl.f54823A;
            impl.a(f10, matrix);
            impl.f54845v.setImageMatrix(matrix);
            if (this.f54790d != null) {
                l();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        this.f54785H.c(i10);
        l();
    }

    public void setMaxImageSize(int i10) {
        this.f54796k = i10;
        e impl = getImpl();
        if (impl.f54840q != i10) {
            impl.f54840q = i10;
            float f10 = impl.f54839p;
            impl.f54839p = f10;
            Matrix matrix = impl.f54823A;
            impl.a(f10, matrix);
            impl.f54845v.setImageMatrix(matrix);
        }
    }

    public void setRippleColor(int i10) {
        setRippleColor(ColorStateList.valueOf(i10));
    }

    @Override // android.view.View
    public void setScaleX(float f10) {
        super.setScaleX(f10);
        ArrayList<e.f> arrayList = getImpl().f54844u;
        if (arrayList != null) {
            Iterator<e.f> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    @Override // android.view.View
    public void setScaleY(float f10) {
        super.setScaleY(f10);
        ArrayList<e.f> arrayList = getImpl().f54844u;
        if (arrayList != null) {
            Iterator<e.f> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    public void setShadowPaddingEnabled(boolean z10) {
        e impl = getImpl();
        impl.f54831g = z10;
        impl.q();
    }

    @Override // Bf.n
    public void setShapeAppearanceModel(j jVar) {
        getImpl().n(jVar);
    }

    public void setShowMotionSpec(h hVar) {
        getImpl().f54836m = hVar;
    }

    public void setShowMotionSpecResource(int i10) {
        setShowMotionSpec(h.b(getContext(), i10));
    }

    public void setSize(int i10) {
        this.f54794h = 0;
        if (i10 != this.f54793g) {
            this.f54793g = i10;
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
        if (this.f54790d != colorStateList) {
            this.f54790d = colorStateList;
            l();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f54791e != mode) {
            this.f54791e = mode;
            l();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f10) {
        super.setTranslationX(f10);
        getImpl().l();
    }

    @Override // android.view.View
    public void setTranslationY(float f10) {
        super.setTranslationY(f10);
        getImpl().l();
    }

    @Override // android.view.View
    public void setTranslationZ(float f10) {
        super.setTranslationZ(f10);
        getImpl().l();
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.l != z10) {
            this.l = z10;
            getImpl().i();
        }
    }

    @Override // p365rf.C, android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f54799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f54800b;

        public BaseBehavior() {
            this.f54800b = true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean e(Rect rect, View view) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            int left = floatingActionButton.getLeft();
            Rect rect2 = floatingActionButton.f54797x;
            rect.set(left + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void h(CoordinatorLayout.f fVar) {
            if (fVar.f30466h == 0) {
                fVar.f30466h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                x(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.f ? ((CoordinatorLayout.f) layoutParams).f30459a instanceof BottomSheetBehavior : false) {
                    y(view2, floatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i10) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            List<View> listE = coordinatorLayout.e(floatingActionButton);
            int size = listE.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                View view2 = listE.get(i12);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof CoordinatorLayout.f ? ((CoordinatorLayout.f) layoutParams).f30459a instanceof BottomSheetBehavior : false) && y(view2, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (x(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.q(floatingActionButton, i10);
            Rect rect = floatingActionButton.f54797x;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                CoordinatorLayout.f fVar = (CoordinatorLayout.f) floatingActionButton.getLayoutParams();
                int i13 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) fVar).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) fVar).leftMargin ? -rect.left : 0;
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) {
                    i11 = rect.bottom;
                } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) fVar).topMargin) {
                    i11 = -rect.top;
                }
                if (i11 != 0) {
                    WeakHashMap<View, Q> weakHashMap = E.f82782a;
                    floatingActionButton.offsetTopAndBottom(i11);
                }
                if (i13 != 0) {
                    WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
                    floatingActionButton.offsetLeftAndRight(i13);
                }
            }
            return true;
        }

        public final boolean x(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!(this.f54800b && ((CoordinatorLayout.f) floatingActionButton.getLayoutParams()).f30464f == appBarLayout.getId() && floatingActionButton.getUserSetVisibility() == 0)) {
                return false;
            }
            if (this.f54799a == null) {
                this.f54799a = new Rect();
            }
            Rect rect = this.f54799a;
            C6256d.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.h(null, false);
            } else {
                floatingActionButton.m(null, false);
            }
            return true;
        }

        public final boolean y(View view, FloatingActionButton floatingActionButton) {
            if (!(this.f54800b && ((CoordinatorLayout.f) floatingActionButton.getLayoutParams()).f30464f == view.getId() && floatingActionButton.getUserSetVisibility() == 0)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.h(null, false);
            } else {
                floatingActionButton.m(null, false);
            }
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, We.a.f25049s);
            this.f54800b = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.floatingActionButtonStyle);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f54792f != colorStateList) {
            this.f54792f = colorStateList;
            getImpl().m(this.f54792f);
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet, int i10) {
        super(If.a.a(context, attributeSet, i10, R.style.Widget_Design_FloatingActionButton), attributeSet, i10);
        this.f54797x = new Rect();
        this.f54798y = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayD = x.d(context2, attributeSet, We.a.f25048r, i10, R.style.Widget_Design_FloatingActionButton, new int[0]);
        this.f54788b = p480xf.c.a(context2, typedArrayD, 1);
        this.f54789c = A.e(typedArrayD.getInt(2, -1), null);
        this.f54792f = p480xf.c.a(context2, typedArrayD, 12);
        this.f54793g = typedArrayD.getInt(7, -1);
        this.f54794h = typedArrayD.getDimensionPixelSize(6, 0);
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(3, 0);
        float dimension = typedArrayD.getDimension(4, 0.0f);
        float dimension2 = typedArrayD.getDimension(9, 0.0f);
        float dimension3 = typedArrayD.getDimension(11, 0.0f);
        this.l = typedArrayD.getBoolean(16, false);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.mtrl_fab_min_touch_target);
        setMaxImageSize(typedArrayD.getDimensionPixelSize(10, 0));
        h hVarA = h.a(context2, typedArrayD, 15);
        h hVarA2 = h.a(context2, typedArrayD, 8);
        j jVarA = j.d(context2, attributeSet, i10, R.style.Widget_Design_FloatingActionButton, j.f1347m).a();
        boolean z10 = typedArrayD.getBoolean(5, false);
        setEnabled(typedArrayD.getBoolean(0, true));
        typedArrayD.recycle();
        C5735n c5735n = new C5735n(this);
        this.f54785H = c5735n;
        c5735n.b(attributeSet, i10);
        this.f54786L = new p325pf.b(this);
        getImpl().n(jVarA);
        getImpl().g(this.f54788b, this.f54789c, this.f54792f, dimensionPixelSize);
        getImpl().f54835k = dimensionPixelSize2;
        e impl = getImpl();
        if (impl.f54832h != dimension) {
            impl.f54832h = dimension;
            impl.k(dimension, impl.f54833i, impl.f54834j);
        }
        e impl2 = getImpl();
        if (impl2.f54833i != dimension2) {
            impl2.f54833i = dimension2;
            impl2.k(impl2.f54832h, dimension2, impl2.f54834j);
        }
        e impl3 = getImpl();
        if (impl3.f54834j != dimension3) {
            impl3.f54834j = dimension3;
            impl3.k(impl3.f54832h, impl3.f54833i, dimension3);
        }
        getImpl().f54836m = hVarA;
        getImpl().f54837n = hVarA2;
        getImpl().f54830f = z10;
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
        public void b() {
        }

        public void a(FloatingActionButton floatingActionButton) {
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
