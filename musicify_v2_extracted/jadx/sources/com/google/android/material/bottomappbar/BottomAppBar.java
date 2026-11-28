package com.google.android.material.bottomappbar;

import Bf.g;
import Bf.i;
import Bf.j;
import F.b0;
import J4.RunnableC1496z2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import p365rf.A;
import p365rf.x;
import p365rf.z;
import p404tf.k;
import p468x2.E;
import p468x2.Q;
import p468x2.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public static final /* synthetic */ int f54330W0 = 0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final g f54331A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public AnimatorSet f54332B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public AnimatorSet f54333C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public int f54334D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public int f54335E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public int f54336F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public final int f54337G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public int f54338H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public int f54339I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public final boolean f54340J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public boolean f54341K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public final boolean f54342L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public final boolean f54343M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public final boolean f54344N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public boolean f54345O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public boolean f54346P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public Behavior f54347Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public int f54348R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public int f54349S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public int f54350T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public final a f54351U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public final b f54352V0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public Integer f54353z0;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            BottomAppBar bottomAppBar = BottomAppBar.this;
            if (bottomAppBar.f54345O0) {
                return;
            }
            bottomAppBar.H(bottomAppBar.f54334D0, bottomAppBar.f54346P0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b {
        public b() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements A.b {
        public c() {
        }

        @Override // rf.A.b
        public final V b(View view, V v9, A.c cVar) {
            boolean z10;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            if (bottomAppBar.f54342L0) {
                bottomAppBar.f54348R0 = v9.a();
            }
            boolean z11 = false;
            if (bottomAppBar.f54343M0) {
                z10 = bottomAppBar.f54350T0 != v9.b();
                bottomAppBar.f54350T0 = v9.b();
            } else {
                z10 = false;
            }
            if (bottomAppBar.f54344N0) {
                boolean z12 = bottomAppBar.f54349S0 != v9.c();
                bottomAppBar.f54349S0 = v9.c();
                z11 = z12;
            }
            if (!z10 && !z11) {
                return v9;
            }
            AnimatorSet animatorSet = bottomAppBar.f54333C0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = bottomAppBar.f54332B0;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            bottomAppBar.J();
            bottomAppBar.I();
            return v9;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i10 = BottomAppBar.f54330W0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.getClass();
            bottomAppBar.f54345O0 = false;
            bottomAppBar.f54333C0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            int i10 = BottomAppBar.f54330W0;
            BottomAppBar.this.getClass();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ActionMenuView f54362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f54363b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f54364c;

        public e(ActionMenuView actionMenuView, int i10, boolean z10) {
            this.f54362a = actionMenuView;
            this.f54363b = i10;
            this.f54364c = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10 = this.f54363b;
            boolean z10 = this.f54364c;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            ActionMenuView actionMenuView = this.f54362a;
            actionMenuView.setTranslationX(bottomAppBar.E(actionMenuView, i10, z10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends G2.a {
        public static final Parcelable.Creator<f> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f54366c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f54367d;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<f> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final f createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new f(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new f[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new f(parcel, null);
            }
        }

        public f(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f54366c = parcel.readInt();
            this.f54367d = parcel.readInt() != 0;
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f54366c);
            parcel.writeInt(this.f54367d ? 1 : 0);
        }
    }

    public BottomAppBar(Context context) {
        this(context, null);
    }

    public static void M(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
        fVar.f30462d = 17;
        int i10 = bottomAppBar.f54336F0;
        if (i10 == 1) {
            fVar.f30462d = 49;
        }
        if (i10 == 0) {
            fVar.f30462d |= 80;
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f54348R0;
    }

    private int getFabAlignmentAnimationDuration() {
        return k.c(getContext(), R.attr.motionDurationLong2, BR.negativeOptionDrawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return F(this.f54334D0);
    }

    private float getFabTranslationY() {
        if (this.f54336F0 == 1) {
            return -getTopEdgeTreatment().f36117d;
        }
        View viewD = D();
        return viewD != null ? (-((getMeasuredHeight() + getBottomInset()) - viewD.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f54350T0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f54349S0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public p039bf.e getTopEdgeTreatment() {
        return (p039bf.e) this.f54331A0.f1316a.f1329a.f1356i;
    }

    public final View D() {
        if (getParent() instanceof CoordinatorLayout) {
            ArrayList arrayList = (ArrayList) ((b0) ((CoordinatorLayout) getParent()).f30446b.f59552b).get(this);
            List<View> arrayList2 = arrayList == null ? null : new ArrayList(arrayList);
            if (arrayList2 == null) {
                arrayList2 = Collections.EMPTY_LIST;
            }
            for (View view : arrayList2) {
                if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                    return view;
                }
            }
        }
        return null;
    }

    public final int E(ActionMenuView actionMenuView, int i10, boolean z10) {
        int i11 = 0;
        if (this.f54339I0 != 1 && (i10 != 1 || !z10)) {
            return 0;
        }
        boolean zD = A.d(this);
        int measuredWidth = zD ? getMeasuredWidth() : 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if ((childAt.getLayoutParams() instanceof Toolbar.g) && (((Toolbar.g) childAt.getLayoutParams()).f61547a & 8388615) == 8388611) {
                measuredWidth = zD ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = zD ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i13 = zD ? this.f54349S0 : -this.f54350T0;
        if (getNavigationIcon() == null) {
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.m3_bottomappbar_horizontal_padding);
            if (!zD) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
            i11 = dimensionPixelOffset;
        }
        return measuredWidth - ((right + i13) + i11);
    }

    public final float F(int i10) {
        boolean zD = A.d(this);
        if (i10 != 1) {
            return 0.0f;
        }
        View viewD = D();
        int i11 = zD ? this.f54350T0 : this.f54349S0;
        return ((getMeasuredWidth() / 2) - ((this.f54338H0 == -1 || viewD == null) ? this.f54337G0 + i11 : ((viewD.getMeasuredWidth() / 2) + this.f54338H0) + i11)) * (zD ? -1 : 1);
    }

    public final boolean G() {
        View viewD = D();
        FloatingActionButton floatingActionButton = viewD instanceof FloatingActionButton ? (FloatingActionButton) viewD : null;
        return floatingActionButton != null && floatingActionButton.j();
    }

    public final void H(int i10, boolean z10) {
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        if (!isLaidOut()) {
            this.f54345O0 = false;
            return;
        }
        AnimatorSet animatorSet = this.f54333C0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!G()) {
            i10 = 0;
            z10 = false;
        }
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
            objectAnimatorOfFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
            if (Math.abs(actionMenuView.getTranslationX() - E(actionMenuView, i10, z10)) > 1.0f) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                objectAnimatorOfFloat2.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
                objectAnimatorOfFloat2.addListener(new p039bf.c(this, actionMenuView, i10, z10));
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat);
                arrayList.add(animatorSet2);
            } else if (actionMenuView.getAlpha() < 1.0f) {
                arrayList.add(objectAnimatorOfFloat);
            }
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(arrayList);
        this.f54333C0 = animatorSet3;
        animatorSet3.addListener(new d());
        this.f54333C0.start();
    }

    public final void I() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f54333C0 != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (G()) {
            L(actionMenuView, this.f54334D0, this.f54346P0, false);
        } else {
            L(actionMenuView, 0, false, false);
        }
    }

    public final void J() {
        getTopEdgeTreatment().f36118e = getFabTranslationX();
        this.f54331A0.n((this.f54346P0 && G() && this.f54336F0 == 1) ? 1.0f : 0.0f);
        View viewD = D();
        if (viewD != null) {
            viewD.setTranslationY(getFabTranslationY());
            viewD.setTranslationX(getFabTranslationX());
        }
    }

    public final void K(int i10) {
        float f10 = i10;
        if (f10 != getTopEdgeTreatment().f36116c) {
            getTopEdgeTreatment().f36116c = f10;
            this.f54331A0.invalidateSelf();
        }
    }

    public final void L(ActionMenuView actionMenuView, int i10, boolean z10, boolean z11) {
        e eVar = new e(actionMenuView, i10, z10);
        if (z11) {
            actionMenuView.post(eVar);
        } else {
            eVar.run();
        }
    }

    public ColorStateList getBackgroundTint() {
        return this.f54331A0.f1316a.f1333e;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().f36117d;
    }

    public int getFabAlignmentMode() {
        return this.f54334D0;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.f54338H0;
    }

    public int getFabAnchorMode() {
        return this.f54336F0;
    }

    public int getFabAnimationMode() {
        return this.f54335E0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().f36115b;
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().f36114a;
    }

    public boolean getHideOnScroll() {
        return this.f54341K0;
    }

    public int getMenuAlignmentMode() {
        return this.f54339I0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        N5.b0.k(this, this.f54331A0);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            AnimatorSet animatorSet = this.f54333C0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.f54332B0;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            J();
            View viewD = D();
            if (viewD != null) {
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                if (viewD.isLaidOut()) {
                    viewD.post(new RunnableC1496z2(viewD, 1));
                }
            }
        }
        I();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        f fVar = (f) parcelable;
        super.onRestoreInstanceState(fVar.f4542a);
        this.f54334D0 = fVar.f54366c;
        this.f54346P0 = fVar.f54367d;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final Parcelable onSaveInstanceState() {
        f fVar = new f(super.onSaveInstanceState());
        fVar.f54366c = this.f54334D0;
        fVar.f54367d = this.f54346P0;
        return fVar;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        this.f54331A0.setTintList(colorStateList);
    }

    public void setCradleVerticalOffset(float f10) {
        if (f10 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().b(f10);
            this.f54331A0.invalidateSelf();
            J();
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        g gVar = this.f54331A0;
        gVar.l(f10);
        int iH = gVar.f1316a.f1342o - gVar.h();
        Behavior behavior = getBehavior();
        behavior.f54313h = iH;
        if (behavior.f54312g == 1) {
            setTranslationY(behavior.f54311f + iH);
        }
    }

    public void setFabAlignmentMode(int i10) {
        this.f54345O0 = true;
        H(i10, this.f54346P0);
        if (this.f54334D0 != i10) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (isLaidOut()) {
                AnimatorSet animatorSet = this.f54332B0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                if (this.f54335E0 == 1) {
                    View viewD = D();
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewD instanceof FloatingActionButton ? (FloatingActionButton) viewD : null, "translationX", F(i10));
                    objectAnimatorOfFloat.setDuration(getFabAlignmentAnimationDuration());
                    arrayList.add(objectAnimatorOfFloat);
                } else {
                    View viewD2 = D();
                    FloatingActionButton floatingActionButton = viewD2 instanceof FloatingActionButton ? (FloatingActionButton) viewD2 : null;
                    if (floatingActionButton != null && !floatingActionButton.i()) {
                        floatingActionButton.h(new p039bf.b(this, i10), true);
                    }
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(arrayList);
                animatorSet2.setInterpolator(k.d(getContext(), R.attr.motionEasingEmphasizedInterpolator, Xe.b.f26355a));
                this.f54332B0 = animatorSet2;
                animatorSet2.addListener(new p039bf.a(this));
                this.f54332B0.start();
            }
        }
        this.f54334D0 = i10;
    }

    public void setFabAlignmentModeEndMargin(int i10) {
        if (this.f54338H0 != i10) {
            this.f54338H0 = i10;
            J();
        }
    }

    public void setFabAnchorMode(int i10) {
        this.f54336F0 = i10;
        J();
        View viewD = D();
        if (viewD != null) {
            M(this, viewD);
            viewD.requestLayout();
            this.f54331A0.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i10) {
        this.f54335E0 = i10;
    }

    public void setFabCornerSize(float f10) {
        if (f10 != getTopEdgeTreatment().f36119f) {
            getTopEdgeTreatment().f36119f = f10;
            this.f54331A0.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f10) {
        if (f10 != getFabCradleMargin()) {
            getTopEdgeTreatment().f36115b = f10;
            this.f54331A0.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f10) {
        if (f10 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().f36114a = f10;
            this.f54331A0.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z10) {
        this.f54341K0 = z10;
    }

    public void setMenuAlignmentMode(int i10) {
        if (this.f54339I0 != i10) {
            this.f54339I0 = i10;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                L(actionMenuView, this.f54334D0, G(), false);
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.f54353z0 != null) {
            drawable = drawable.mutate();
            drawable.setTint(this.f54353z0.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i10) {
        this.f54353z0 = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public BottomAppBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomAppBarStyle);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public Behavior getBehavior() {
        if (this.f54347Q0 == null) {
            this.f54347Q0 = new Behavior();
        }
        return this.f54347Q0;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final Rect f54354k;
        public WeakReference<BottomAppBar> l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f54355x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final a f54356y;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements View.OnLayoutChangeListener {
            public a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                Behavior behavior = Behavior.this;
                BottomAppBar bottomAppBar = behavior.l.get();
                if (bottomAppBar == null || !((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    int measuredWidth = floatingActionButton.getMeasuredWidth();
                    int measuredHeight = floatingActionButton.getMeasuredHeight();
                    Rect rect = behavior.f54354k;
                    rect.set(0, 0, measuredWidth, measuredHeight);
                    floatingActionButton.k(rect);
                    int iHeight = rect.height();
                    bottomAppBar.K(iHeight);
                    bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().f1352e.a(new RectF(rect)));
                    height = iHeight;
                }
                CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
                if (behavior.f54355x == 0) {
                    if (bottomAppBar.f54336F0 == 1) {
                        ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fab_bottom_margin) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    ((ViewGroup.MarginLayoutParams) fVar).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) fVar).rightMargin = bottomAppBar.getRightInset();
                    boolean zD = A.d(view);
                    int i18 = bottomAppBar.f54337G0;
                    if (zD) {
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin += i18;
                    } else {
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin += i18;
                    }
                }
                int i19 = BottomAppBar.f54330W0;
                bottomAppBar.J();
            }
        }

        public Behavior() {
            this.f54356y = new a();
            this.f54354k = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i10) {
            int i11 = 0;
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            this.l = new WeakReference<>(bottomAppBar);
            int i12 = BottomAppBar.f54330W0;
            View viewD = bottomAppBar.D();
            if (viewD != null) {
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                if (!viewD.isLaidOut()) {
                    BottomAppBar.M(bottomAppBar, viewD);
                    this.f54355x = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) viewD.getLayoutParams())).bottomMargin;
                    if (viewD instanceof FloatingActionButton) {
                        FloatingActionButton floatingActionButton = (FloatingActionButton) viewD;
                        if (bottomAppBar.f54336F0 == 0 && bottomAppBar.f54340J0) {
                            E.d.k(floatingActionButton, 0.0f);
                            floatingActionButton.setCompatElevation(0.0f);
                        }
                        if (floatingActionButton.getShowMotionSpec() == null) {
                            floatingActionButton.setShowMotionSpecResource(R.animator.mtrl_fab_show_motion_spec);
                        }
                        if (floatingActionButton.getHideMotionSpec() == null) {
                            floatingActionButton.setHideMotionSpecResource(R.animator.mtrl_fab_hide_motion_spec);
                        }
                        floatingActionButton.d(bottomAppBar.f54351U0);
                        floatingActionButton.e(new p039bf.d(bottomAppBar, i11));
                        floatingActionButton.f(bottomAppBar.f54352V0);
                    }
                    viewD.addOnLayoutChangeListener(this.f54356y);
                    bottomAppBar.J();
                }
            }
            coordinatorLayout.q(bottomAppBar, i10);
            super.m(coordinatorLayout, bottomAppBar, i10);
            return false;
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean u(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            return bottomAppBar.getHideOnScroll() && super.u(coordinatorLayout, bottomAppBar, view2, view3, i10, i11);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f54356y = new a();
            this.f54354k = new Rect();
        }
    }

    public BottomAppBar(Context context, AttributeSet attributeSet, int i10) {
        super(If.a.a(context, attributeSet, i10, R.style.Widget_MaterialComponents_BottomAppBar), attributeSet, i10);
        g gVar = new g();
        this.f54331A0 = gVar;
        this.f54345O0 = false;
        this.f54346P0 = true;
        this.f54351U0 = new a();
        this.f54352V0 = new b();
        Context context2 = getContext();
        TypedArray typedArrayD = x.d(context2, attributeSet, We.a.f25036e, i10, R.style.Widget_MaterialComponents_BottomAppBar, new int[0]);
        ColorStateList colorStateListA = p480xf.c.a(context2, typedArrayD, 1);
        if (typedArrayD.hasValue(12)) {
            setNavigationIconTint(typedArrayD.getColor(12, -1));
        }
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(2, 0);
        float dimensionPixelOffset = typedArrayD.getDimensionPixelOffset(7, 0);
        float dimensionPixelOffset2 = typedArrayD.getDimensionPixelOffset(8, 0);
        float dimensionPixelOffset3 = typedArrayD.getDimensionPixelOffset(9, 0);
        this.f54334D0 = typedArrayD.getInt(3, 0);
        this.f54335E0 = typedArrayD.getInt(6, 0);
        this.f54336F0 = typedArrayD.getInt(5, 1);
        this.f54340J0 = typedArrayD.getBoolean(16, true);
        this.f54339I0 = typedArrayD.getInt(11, 0);
        this.f54341K0 = typedArrayD.getBoolean(10, false);
        this.f54342L0 = typedArrayD.getBoolean(13, false);
        this.f54343M0 = typedArrayD.getBoolean(14, false);
        this.f54344N0 = typedArrayD.getBoolean(15, false);
        this.f54338H0 = typedArrayD.getDimensionPixelOffset(4, -1);
        boolean z10 = typedArrayD.getBoolean(0, true);
        typedArrayD.recycle();
        this.f54337G0 = getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fabOffsetEndMode);
        p039bf.e eVar = new p039bf.e();
        eVar.f36119f = -1.0f;
        eVar.f36115b = dimensionPixelOffset;
        eVar.f36114a = dimensionPixelOffset2;
        eVar.b(dimensionPixelOffset3);
        eVar.f36118e = 0.0f;
        i iVar = new i();
        i iVar2 = new i();
        i iVar3 = new i();
        i iVar4 = new i();
        Bf.a aVar = new Bf.a(0.0f);
        Bf.a aVar2 = new Bf.a(0.0f);
        Bf.a aVar3 = new Bf.a(0.0f);
        Bf.a aVar4 = new Bf.a(0.0f);
        new Bf.f();
        Bf.f fVar = new Bf.f();
        Bf.f fVar2 = new Bf.f();
        Bf.f fVar3 = new Bf.f();
        j jVar = new j();
        jVar.f1348a = iVar;
        jVar.f1349b = iVar2;
        jVar.f1350c = iVar3;
        jVar.f1351d = iVar4;
        jVar.f1352e = aVar;
        jVar.f1353f = aVar2;
        jVar.f1354g = aVar3;
        jVar.f1355h = aVar4;
        jVar.f1356i = eVar;
        jVar.f1357j = fVar;
        jVar.f1358k = fVar2;
        jVar.l = fVar3;
        gVar.setShapeAppearanceModel(jVar);
        if (z10) {
            gVar.q(2);
        } else {
            gVar.q(1);
            setOutlineAmbientShadowColor(0);
            setOutlineSpotShadowColor(0);
        }
        Paint.Style style = Paint.Style.FILL;
        gVar.o();
        gVar.k(context2);
        setElevation(dimensionPixelSize);
        gVar.setTintList(colorStateListA);
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        setBackground(gVar);
        c cVar = new c();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, We.a.f25052v, i10, R.style.Widget_MaterialComponents_BottomAppBar);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(3, false);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(4, false);
        boolean z13 = typedArrayObtainStyledAttributes.getBoolean(5, false);
        typedArrayObtainStyledAttributes.recycle();
        A.b(this, new z(z11, z12, z13, cVar));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}
