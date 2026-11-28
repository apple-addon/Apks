package com.google.android.material.bottomappbar;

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
import bf.C10017a;
import bf.C10018b;
import bf.C10019c;
import bf.C10020d;
import bf.C10021e;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import p037Bf.C0379a;
import p037Bf.C0384f;
import p037Bf.C0385g;
import p037Bf.C0387i;
import p037Bf.C0388j;
import p108F.C1202b0;
import p132G2.AbstractC1485a;
import p186If.C2395a;
import p196J4.RunnableC2821z2;
import p279N5.C3874b0;
import p472We.C7477a;
import p491Xe.C7829b;
import p855rf.C22957A;
import p855rf.C22984x;
import p855rf.C22986z;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;
import p956xf.C25116c;
import tf.C23338k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.InterfaceC8843b {

    /* JADX INFO: renamed from: W0 */
    public static final /* synthetic */ int f55778W0 = 0;

    /* JADX INFO: renamed from: A0 */
    public final C0385g f55779A0;

    /* JADX INFO: renamed from: B0 */
    public AnimatorSet f55780B0;

    /* JADX INFO: renamed from: C0 */
    public AnimatorSet f55781C0;

    /* JADX INFO: renamed from: D0 */
    public int f55782D0;

    /* JADX INFO: renamed from: E0 */
    public int f55783E0;

    /* JADX INFO: renamed from: F0 */
    public int f55784F0;

    /* JADX INFO: renamed from: G0 */
    public final int f55785G0;

    /* JADX INFO: renamed from: H0 */
    public int f55786H0;

    /* JADX INFO: renamed from: I0 */
    public int f55787I0;

    /* JADX INFO: renamed from: J0 */
    public final boolean f55788J0;

    /* JADX INFO: renamed from: K0 */
    public boolean f55789K0;

    /* JADX INFO: renamed from: L0 */
    public final boolean f55790L0;

    /* JADX INFO: renamed from: M0 */
    public final boolean f55791M0;

    /* JADX INFO: renamed from: N0 */
    public final boolean f55792N0;

    /* JADX INFO: renamed from: O0 */
    public boolean f55793O0;

    /* JADX INFO: renamed from: P0 */
    public boolean f55794P0;

    /* JADX INFO: renamed from: Q0 */
    public Behavior f55795Q0;

    /* JADX INFO: renamed from: R0 */
    public int f55796R0;

    /* JADX INFO: renamed from: S0 */
    public int f55797S0;

    /* JADX INFO: renamed from: T0 */
    public int f55798T0;

    /* JADX INFO: renamed from: U0 */
    public final C17548a f55799U0;

    /* JADX INFO: renamed from: V0 */
    public final C17549b f55800V0;

    /* JADX INFO: renamed from: z0 */
    public Integer f55801z0;

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C17548a extends AnimatorListenerAdapter {
        public C17548a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            BottomAppBar bottomAppBar = BottomAppBar.this;
            if (bottomAppBar.f55793O0) {
                return;
            }
            bottomAppBar.m22222H(bottomAppBar.f55782D0, bottomAppBar.f55794P0);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C17549b {
        public C17549b() {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C17550c implements C22957A.b {
        public C17550c() {
        }

        @Override // p855rf.C22957A.b
        /* JADX INFO: renamed from: b */
        public final C24877V mo224b(View view, C24877V c24877v, C22957A.c cVar) {
            boolean z10;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            if (bottomAppBar.f55790L0) {
                bottomAppBar.f55796R0 = c24877v.m30979a();
            }
            boolean z11 = false;
            if (bottomAppBar.f55791M0) {
                z10 = bottomAppBar.f55798T0 != c24877v.m30980b();
                bottomAppBar.f55798T0 = c24877v.m30980b();
            } else {
                z10 = false;
            }
            if (bottomAppBar.f55792N0) {
                boolean z12 = bottomAppBar.f55797S0 != c24877v.m30981c();
                bottomAppBar.f55797S0 = c24877v.m30981c();
                z11 = z12;
            }
            if (!z10 && !z11) {
                return c24877v;
            }
            AnimatorSet animatorSet = bottomAppBar.f55781C0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = bottomAppBar.f55780B0;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            bottomAppBar.m22224J();
            bottomAppBar.m22223I();
            return c24877v;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$d */
    /* JADX INFO: compiled from: MusicApp */
    public class C17551d extends AnimatorListenerAdapter {
        public C17551d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i10 = BottomAppBar.f55778W0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.getClass();
            bottomAppBar.f55793O0 = false;
            bottomAppBar.f55781C0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            int i10 = BottomAppBar.f55778W0;
            BottomAppBar.this.getClass();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$e */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC17552e implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActionMenuView f55811a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f55812b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f55813c;

        public RunnableC17552e(ActionMenuView actionMenuView, int i10, boolean z10) {
            this.f55811a = actionMenuView;
            this.f55812b = i10;
            this.f55813c = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10 = this.f55812b;
            boolean z10 = this.f55813c;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            ActionMenuView actionMenuView = this.f55811a;
            actionMenuView.setTranslationX(bottomAppBar.m22219E(actionMenuView, i10, z10));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17553f extends AbstractC1485a {
        public static final Parcelable.Creator<C17553f> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public int f55815c;

        /* JADX INFO: renamed from: d */
        public boolean f55816d;

        /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<C17553f> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final C17553f createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C17553f(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new C17553f[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new C17553f(parcel, null);
            }
        }

        public C17553f(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f55815c = parcel.readInt();
            this.f55816d = parcel.readInt() != 0;
        }

        @Override // p132G2.AbstractC1485a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f55815c);
            parcel.writeInt(this.f55816d ? 1 : 0);
        }
    }

    public BottomAppBar(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: M */
    public static void m22215M(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.C8847f c8847f = (CoordinatorLayout.C8847f) view.getLayoutParams();
        c8847f.f30913d = 17;
        int i10 = bottomAppBar.f55784F0;
        if (i10 == 1) {
            c8847f.f30913d = 49;
        }
        if (i10 == 0) {
            c8847f.f30913d |= 80;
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
        return this.f55796R0;
    }

    private int getFabAlignmentAnimationDuration() {
        return C23338k.m29646c(getContext(), R.attr.motionDurationLong2, C13449BR.negativeOptionDrawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return m22220F(this.f55782D0);
    }

    private float getFabTranslationY() {
        if (this.f55784F0 == 1) {
            return -getTopEdgeTreatment().f36678d;
        }
        View viewM22218D = m22218D();
        return viewM22218D != null ? (-((getMeasuredHeight() + getBottomInset()) - viewM22218D.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f55798T0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f55797S0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C10021e getTopEdgeTreatment() {
        return (C10021e) this.f55779A0.f1299a.f1313a.f1341i;
    }

    /* JADX INFO: renamed from: D */
    public final View m22218D() {
        if (getParent() instanceof CoordinatorLayout) {
            ArrayList arrayList = (ArrayList) ((C1202b0) ((CoordinatorLayout) getParent()).f30896b.f61115b).get(this);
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

    /* JADX INFO: renamed from: E */
    public final int m22219E(ActionMenuView actionMenuView, int i10, boolean z10) {
        int i11 = 0;
        if (this.f55787I0 != 1 && (i10 != 1 || !z10)) {
            return 0;
        }
        boolean zM29278d = C22957A.m29278d(this);
        int measuredWidth = zM29278d ? getMeasuredWidth() : 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if ((childAt.getLayoutParams() instanceof Toolbar.C8653g) && (((Toolbar.C8653g) childAt.getLayoutParams()).f63145a & 8388615) == 8388611) {
                measuredWidth = zM29278d ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = zM29278d ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i13 = zM29278d ? this.f55797S0 : -this.f55798T0;
        if (getNavigationIcon() == null) {
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.m3_bottomappbar_horizontal_padding);
            if (!zM29278d) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
            i11 = dimensionPixelOffset;
        }
        return measuredWidth - ((right + i13) + i11);
    }

    /* JADX INFO: renamed from: F */
    public final float m22220F(int i10) {
        boolean zM29278d = C22957A.m29278d(this);
        if (i10 != 1) {
            return 0.0f;
        }
        View viewM22218D = m22218D();
        int i11 = zM29278d ? this.f55798T0 : this.f55797S0;
        return ((getMeasuredWidth() / 2) - ((this.f55786H0 == -1 || viewM22218D == null) ? this.f55785G0 + i11 : ((viewM22218D.getMeasuredWidth() / 2) + this.f55786H0) + i11)) * (zM29278d ? -1 : 1);
    }

    /* JADX INFO: renamed from: G */
    public final boolean m22221G() {
        View viewM22218D = m22218D();
        FloatingActionButton floatingActionButton = viewM22218D instanceof FloatingActionButton ? (FloatingActionButton) viewM22218D : null;
        return floatingActionButton != null && floatingActionButton.m22416j();
    }

    /* JADX INFO: renamed from: H */
    public final void m22222H(int i10, boolean z10) {
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        if (!isLaidOut()) {
            this.f55793O0 = false;
            return;
        }
        AnimatorSet animatorSet = this.f55781C0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!m22221G()) {
            i10 = 0;
            z10 = false;
        }
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
            objectAnimatorOfFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
            if (Math.abs(actionMenuView.getTranslationX() - m22219E(actionMenuView, i10, z10)) > 1.0f) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                objectAnimatorOfFloat2.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
                objectAnimatorOfFloat2.addListener(new C10019c(this, actionMenuView, i10, z10));
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat);
                arrayList.add(animatorSet2);
            } else if (actionMenuView.getAlpha() < 1.0f) {
                arrayList.add(objectAnimatorOfFloat);
            }
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(arrayList);
        this.f55781C0 = animatorSet3;
        animatorSet3.addListener(new C17551d());
        this.f55781C0.start();
    }

    /* JADX INFO: renamed from: I */
    public final void m22223I() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f55781C0 != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (m22221G()) {
            m22226L(actionMenuView, this.f55782D0, this.f55794P0, false);
        } else {
            m22226L(actionMenuView, 0, false, false);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m22224J() {
        getTopEdgeTreatment().f36679e = getFabTranslationX();
        this.f55779A0.m668n((this.f55794P0 && m22221G() && this.f55784F0 == 1) ? 1.0f : 0.0f);
        View viewM22218D = m22218D();
        if (viewM22218D != null) {
            viewM22218D.setTranslationY(getFabTranslationY());
            viewM22218D.setTranslationX(getFabTranslationX());
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m22225K(int i10) {
        float f10 = i10;
        if (f10 != getTopEdgeTreatment().f36677c) {
            getTopEdgeTreatment().f36677c = f10;
            this.f55779A0.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m22226L(ActionMenuView actionMenuView, int i10, boolean z10, boolean z11) {
        RunnableC17552e runnableC17552e = new RunnableC17552e(actionMenuView, i10, z10);
        if (z11) {
            actionMenuView.post(runnableC17552e);
        } else {
            runnableC17552e.run();
        }
    }

    public ColorStateList getBackgroundTint() {
        return this.f55779A0.f1299a.f1317e;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().f36678d;
    }

    public int getFabAlignmentMode() {
        return this.f55782D0;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.f55786H0;
    }

    public int getFabAnchorMode() {
        return this.f55784F0;
    }

    public int getFabAnimationMode() {
        return this.f55783E0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().f36676b;
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().f36675a;
    }

    public boolean getHideOnScroll() {
        return this.f55789K0;
    }

    public int getMenuAlignmentMode() {
        return this.f55787I0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C3874b0.m5966k(this, this.f55779A0);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            AnimatorSet animatorSet = this.f55781C0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.f55780B0;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            m22224J();
            View viewM22218D = m22218D();
            if (viewM22218D != null) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                if (viewM22218D.isLaidOut()) {
                    viewM22218D.post(new RunnableC2821z2(viewM22218D, 1));
                }
            }
        }
        m22223I();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C17553f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C17553f c17553f = (C17553f) parcelable;
        super.onRestoreInstanceState(c17553f.f4562a);
        this.f55782D0 = c17553f.f55815c;
        this.f55794P0 = c17553f.f55816d;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final Parcelable onSaveInstanceState() {
        C17553f c17553f = new C17553f(super.onSaveInstanceState());
        c17553f.f55815c = this.f55782D0;
        c17553f.f55816d = this.f55794P0;
        return c17553f;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        this.f55779A0.setTintList(colorStateList);
    }

    public void setCradleVerticalOffset(float f10) {
        if (f10 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().m14260b(f10);
            this.f55779A0.invalidateSelf();
            m22224J();
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        C0385g c0385g = this.f55779A0;
        c0385g.m666l(f10);
        int iM662h = c0385g.f1299a.f1327o - c0385g.m662h();
        Behavior behavior = getBehavior();
        behavior.f55761h = iM662h;
        if (behavior.f55760g == 1) {
            setTranslationY(behavior.f55759f + iM662h);
        }
    }

    public void setFabAlignmentMode(int i10) {
        this.f55793O0 = true;
        m22222H(i10, this.f55794P0);
        if (this.f55782D0 != i10) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (isLaidOut()) {
                AnimatorSet animatorSet = this.f55780B0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                if (this.f55783E0 == 1) {
                    View viewM22218D = m22218D();
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewM22218D instanceof FloatingActionButton ? (FloatingActionButton) viewM22218D : null, "translationX", m22220F(i10));
                    objectAnimatorOfFloat.setDuration(getFabAlignmentAnimationDuration());
                    arrayList.add(objectAnimatorOfFloat);
                } else {
                    View viewM22218D2 = m22218D();
                    FloatingActionButton floatingActionButton = viewM22218D2 instanceof FloatingActionButton ? (FloatingActionButton) viewM22218D2 : null;
                    if (floatingActionButton != null && !floatingActionButton.m22415i()) {
                        floatingActionButton.m22414h(new C10018b(this, i10), true);
                    }
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(arrayList);
                animatorSet2.setInterpolator(C23338k.m29647d(getContext(), R.attr.motionEasingEmphasizedInterpolator, C7829b.f26708a));
                this.f55780B0 = animatorSet2;
                animatorSet2.addListener(new C10017a(this));
                this.f55780B0.start();
            }
        }
        this.f55782D0 = i10;
    }

    public void setFabAlignmentModeEndMargin(int i10) {
        if (this.f55786H0 != i10) {
            this.f55786H0 = i10;
            m22224J();
        }
    }

    public void setFabAnchorMode(int i10) {
        this.f55784F0 = i10;
        m22224J();
        View viewM22218D = m22218D();
        if (viewM22218D != null) {
            m22215M(this, viewM22218D);
            viewM22218D.requestLayout();
            this.f55779A0.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i10) {
        this.f55783E0 = i10;
    }

    public void setFabCornerSize(float f10) {
        if (f10 != getTopEdgeTreatment().f36680f) {
            getTopEdgeTreatment().f36680f = f10;
            this.f55779A0.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f10) {
        if (f10 != getFabCradleMargin()) {
            getTopEdgeTreatment().f36676b = f10;
            this.f55779A0.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f10) {
        if (f10 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().f36675a = f10;
            this.f55779A0.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z10) {
        this.f55789K0 = z10;
    }

    public void setMenuAlignmentMode(int i10) {
        if (this.f55787I0 != i10) {
            this.f55787I0 = i10;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                m22226L(actionMenuView, this.f55782D0, m22221G(), false);
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.f55801z0 != null) {
            drawable = drawable.mutate();
            drawable.setTint(this.f55801z0.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i10) {
        this.f55801z0 = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public BottomAppBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomAppBarStyle);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC8843b
    public Behavior getBehavior() {
        if (this.f55795Q0 == null) {
            this.f55795Q0 = new Behavior();
        }
        return this.f55795Q0;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: k */
        public final Rect f55802k;

        /* JADX INFO: renamed from: l */
        public WeakReference<BottomAppBar> f55803l;

        /* JADX INFO: renamed from: x */
        public int f55804x;

        /* JADX INFO: renamed from: y */
        public final ViewOnLayoutChangeListenerC17547a f55805y;

        /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$Behavior$a */
        /* JADX INFO: compiled from: MusicApp */
        public class ViewOnLayoutChangeListenerC17547a implements View.OnLayoutChangeListener {
            public ViewOnLayoutChangeListenerC17547a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                Behavior behavior = Behavior.this;
                BottomAppBar bottomAppBar = behavior.f55803l.get();
                if (bottomAppBar == null || !((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    int measuredWidth = floatingActionButton.getMeasuredWidth();
                    int measuredHeight = floatingActionButton.getMeasuredHeight();
                    Rect rect = behavior.f55802k;
                    rect.set(0, 0, measuredWidth, measuredHeight);
                    floatingActionButton.m22417k(rect);
                    int iHeight = rect.height();
                    bottomAppBar.m22225K(iHeight);
                    bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().f1337e.mo650a(new RectF(rect)));
                    height = iHeight;
                }
                CoordinatorLayout.C8847f c8847f = (CoordinatorLayout.C8847f) view.getLayoutParams();
                if (behavior.f55804x == 0) {
                    if (bottomAppBar.f55784F0 == 1) {
                        ((ViewGroup.MarginLayoutParams) c8847f).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fab_bottom_margin) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    ((ViewGroup.MarginLayoutParams) c8847f).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) c8847f).rightMargin = bottomAppBar.getRightInset();
                    boolean zM29278d = C22957A.m29278d(view);
                    int i18 = bottomAppBar.f55785G0;
                    if (zM29278d) {
                        ((ViewGroup.MarginLayoutParams) c8847f).leftMargin += i18;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c8847f).rightMargin += i18;
                    }
                }
                int i19 = BottomAppBar.f55778W0;
                bottomAppBar.m22224J();
            }
        }

        public Behavior() {
            this.f55805y = new ViewOnLayoutChangeListenerC17547a();
            this.f55802k = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: m */
        public final boolean mo10441m(CoordinatorLayout coordinatorLayout, View view, int i10) {
            int i11 = 0;
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            this.f55803l = new WeakReference<>(bottomAppBar);
            int i12 = BottomAppBar.f55778W0;
            View viewM22218D = bottomAppBar.m22218D();
            if (viewM22218D != null) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                if (!viewM22218D.isLaidOut()) {
                    BottomAppBar.m22215M(bottomAppBar, viewM22218D);
                    this.f55804x = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C8847f) viewM22218D.getLayoutParams())).bottomMargin;
                    if (viewM22218D instanceof FloatingActionButton) {
                        FloatingActionButton floatingActionButton = (FloatingActionButton) viewM22218D;
                        if (bottomAppBar.f55784F0 == 0 && bottomAppBar.f55788J0) {
                            C24861E.d.m30942k(floatingActionButton, 0.0f);
                            floatingActionButton.setCompatElevation(0.0f);
                        }
                        if (floatingActionButton.getShowMotionSpec() == null) {
                            floatingActionButton.setShowMotionSpecResource(R.animator.mtrl_fab_show_motion_spec);
                        }
                        if (floatingActionButton.getHideMotionSpec() == null) {
                            floatingActionButton.setHideMotionSpecResource(R.animator.mtrl_fab_hide_motion_spec);
                        }
                        floatingActionButton.m22410d(bottomAppBar.f55799U0);
                        floatingActionButton.m22411e(new C10020d(bottomAppBar, i11));
                        floatingActionButton.m22412f(bottomAppBar.f55800V0);
                    }
                    viewM22218D.addOnLayoutChangeListener(this.f55805y);
                    bottomAppBar.m22224J();
                }
            }
            coordinatorLayout.m11605q(bottomAppBar, i10);
            super.mo10441m(coordinatorLayout, bottomAppBar, i10);
            return false;
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: u */
        public final boolean mo11625u(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            return bottomAppBar.getHideOnScroll() && super.mo11625u(coordinatorLayout, bottomAppBar, view2, view3, i10, i11);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f55805y = new ViewOnLayoutChangeListenerC17547a();
            this.f55802k = new Rect();
        }
    }

    public BottomAppBar(Context context, AttributeSet attributeSet, int i10) {
        super(C2395a.m3770a(context, attributeSet, i10, R.style.Widget_MaterialComponents_BottomAppBar), attributeSet, i10);
        C0385g c0385g = new C0385g();
        this.f55779A0 = c0385g;
        this.f55793O0 = false;
        this.f55794P0 = true;
        this.f55799U0 = new C17548a();
        this.f55800V0 = new C17549b();
        Context context2 = getContext();
        TypedArray typedArrayM29318d = C22984x.m29318d(context2, attributeSet, C7477a.f25371e, i10, R.style.Widget_MaterialComponents_BottomAppBar, new int[0]);
        ColorStateList colorStateListM31232a = C25116c.m31232a(context2, typedArrayM29318d, 1);
        if (typedArrayM29318d.hasValue(12)) {
            setNavigationIconTint(typedArrayM29318d.getColor(12, -1));
        }
        int dimensionPixelSize = typedArrayM29318d.getDimensionPixelSize(2, 0);
        float dimensionPixelOffset = typedArrayM29318d.getDimensionPixelOffset(7, 0);
        float dimensionPixelOffset2 = typedArrayM29318d.getDimensionPixelOffset(8, 0);
        float dimensionPixelOffset3 = typedArrayM29318d.getDimensionPixelOffset(9, 0);
        this.f55782D0 = typedArrayM29318d.getInt(3, 0);
        this.f55783E0 = typedArrayM29318d.getInt(6, 0);
        this.f55784F0 = typedArrayM29318d.getInt(5, 1);
        this.f55788J0 = typedArrayM29318d.getBoolean(16, true);
        this.f55787I0 = typedArrayM29318d.getInt(11, 0);
        this.f55789K0 = typedArrayM29318d.getBoolean(10, false);
        this.f55790L0 = typedArrayM29318d.getBoolean(13, false);
        this.f55791M0 = typedArrayM29318d.getBoolean(14, false);
        this.f55792N0 = typedArrayM29318d.getBoolean(15, false);
        this.f55786H0 = typedArrayM29318d.getDimensionPixelOffset(4, -1);
        boolean z10 = typedArrayM29318d.getBoolean(0, true);
        typedArrayM29318d.recycle();
        this.f55785G0 = getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fabOffsetEndMode);
        C10021e c10021e = new C10021e();
        c10021e.f36680f = -1.0f;
        c10021e.f36676b = dimensionPixelOffset;
        c10021e.f36675a = dimensionPixelOffset2;
        c10021e.m14260b(dimensionPixelOffset3);
        c10021e.f36679e = 0.0f;
        C0387i c0387i = new C0387i();
        C0387i c0387i2 = new C0387i();
        C0387i c0387i3 = new C0387i();
        C0387i c0387i4 = new C0387i();
        C0379a c0379a = new C0379a(0.0f);
        C0379a c0379a2 = new C0379a(0.0f);
        C0379a c0379a3 = new C0379a(0.0f);
        C0379a c0379a4 = new C0379a(0.0f);
        new C0384f();
        C0384f c0384f = new C0384f();
        C0384f c0384f2 = new C0384f();
        C0384f c0384f3 = new C0384f();
        C0388j c0388j = new C0388j();
        c0388j.f1333a = c0387i;
        c0388j.f1334b = c0387i2;
        c0388j.f1335c = c0387i3;
        c0388j.f1336d = c0387i4;
        c0388j.f1337e = c0379a;
        c0388j.f1338f = c0379a2;
        c0388j.f1339g = c0379a3;
        c0388j.f1340h = c0379a4;
        c0388j.f1341i = c10021e;
        c0388j.f1342j = c0384f;
        c0388j.f1343k = c0384f2;
        c0388j.f1344l = c0384f3;
        c0385g.setShapeAppearanceModel(c0388j);
        if (z10) {
            c0385g.m671q(2);
        } else {
            c0385g.m671q(1);
            setOutlineAmbientShadowColor(0);
            setOutlineSpotShadowColor(0);
        }
        Paint.Style style = Paint.Style.FILL;
        c0385g.m669o();
        c0385g.m665k(context2);
        setElevation(dimensionPixelSize);
        c0385g.setTintList(colorStateListM31232a);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        setBackground(c0385g);
        C17550c c17550c = new C17550c();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C7477a.f25388v, i10, R.style.Widget_MaterialComponents_BottomAppBar);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(3, false);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(4, false);
        boolean z13 = typedArrayObtainStyledAttributes.getBoolean(5, false);
        typedArrayObtainStyledAttributes.recycle();
        C22957A.m29276b(this, new C22986z(z11, z12, z13, c17550c));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}
