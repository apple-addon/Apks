package com.google.android.material.sidesheet;

import Bf.g;
import Cf.h;
import Cf.i;
import J3.B;
import J3.C1358q;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.apple.android.music.R;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p089e.C4946b;
import p404tf.j;
import p468x2.E;
import p468x2.Q;
import p488y2.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.c<V> implements p404tf.b {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f54997H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f54998L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public WeakReference<V> f54999M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public WeakReference<View> f55000Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final int f55001T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public VelocityTracker f55002U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public j f55003V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f55004W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final LinkedHashSet f55005X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final a f55006Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Cf.d f55007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f55008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f55009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bf.j f55010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SideSheetBehavior<V>.d f55011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f55012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f55013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f55014h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public H2.d f55015j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f55016k;
    public final float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f55017x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f55018y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends H2.d.c {
        public a() {
        }

        @Override // H2.d.c
        public final int a(View view, int i10) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            return Bd.c.f(i10, sideSheetBehavior.f55007a.g(), sideSheetBehavior.f55007a.f());
        }

        @Override // H2.d.c
        public final int b(View view, int i10) {
            return view.getTop();
        }

        @Override // H2.d.c
        public final int c(View view) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            return sideSheetBehavior.f55017x + sideSheetBehavior.f54998L;
        }

        @Override // H2.d.c
        public final void h(int i10) {
            if (i10 == 1) {
                SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
                if (sideSheetBehavior.f55013g) {
                    sideSheetBehavior.y(1);
                }
            }
        }

        @Override // H2.d.c
        public final void i(View view, int i10, int i11) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            WeakReference<View> weakReference = sideSheetBehavior.f55000Q;
            View view2 = weakReference != null ? weakReference.get() : null;
            if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                sideSheetBehavior.f55007a.p(marginLayoutParams, view.getLeft(), view.getRight());
                view2.setLayoutParams(marginLayoutParams);
            }
            LinkedHashSet linkedHashSet = sideSheetBehavior.f55005X;
            if (linkedHashSet.isEmpty()) {
                return;
            }
            sideSheetBehavior.f55007a.b(i10);
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ((Cf.c) it.next()).b();
            }
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0053  */
        @Override // H2.d.c
        public final void j(View view, float f10, float f11) {
            int i10;
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            if (!sideSheetBehavior.f55007a.k(f10)) {
                if (!sideSheetBehavior.f55007a.n(view, f10)) {
                    if (f10 == 0.0f || Math.abs(f10) <= Math.abs(f11)) {
                        int left = view.getLeft();
                        i10 = Math.abs(left - sideSheetBehavior.f55007a.d()) < Math.abs(left - sideSheetBehavior.f55007a.e()) ? 3 : 5;
                    }
                } else if (sideSheetBehavior.f55007a.m(f10, f11) || sideSheetBehavior.f55007a.l(view)) {
                }
            }
            sideSheetBehavior.A(view, i10, true);
        }

        @Override // H2.d.c
        public final boolean k(View view, int i10) {
            WeakReference<V> weakReference;
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            return (sideSheetBehavior.f55014h == 1 || (weakReference = sideSheetBehavior.f54999M) == null || weakReference.get() != view) ? false : true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.y(5);
            WeakReference<V> weakReference = sideSheetBehavior.f54999M;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            sideSheetBehavior.f54999M.get().requestLayout();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f55023b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h f55024c = new h(this, 0);

        public d() {
        }

        public final void a(int i10) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            WeakReference<V> weakReference = sideSheetBehavior.f54999M;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f55022a = i10;
            if (this.f55023b) {
                return;
            }
            V v9 = sideSheetBehavior.f54999M.get();
            h hVar = this.f55024c;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            v9.postOnAnimation(hVar);
            this.f55023b = true;
        }
    }

    public SideSheetBehavior() {
        this.f55011e = new d();
        this.f55013g = true;
        this.f55014h = 5;
        this.l = 0.1f;
        this.f55001T = -1;
        this.f55005X = new LinkedHashSet();
        this.f55006Y = new a();
    }

    public final void A(View view, int i10, boolean z10) {
        int iD;
        if (i10 == 3) {
            iD = this.f55007a.d();
        } else {
            if (i10 != 5) {
                throw new IllegalArgumentException(F9.c.a(i10, "Invalid state to get outer edge offset: "));
            }
            iD = this.f55007a.e();
        }
        H2.d dVar = this.f55015j;
        if (dVar == null || (!z10 ? dVar.r(view, iD, view.getTop()) : dVar.p(iD, view.getTop()))) {
            y(i10);
        } else {
            y(2);
            this.f55011e.a(i10);
        }
    }

    public final void B() {
        V v9;
        WeakReference<V> weakReference = this.f54999M;
        if (weakReference == null || (v9 = weakReference.get()) == null) {
            return;
        }
        E.i(v9, 262144);
        E.f(v9, 0);
        E.i(v9, 1048576);
        E.f(v9, 0);
        final int i10 = 5;
        if (this.f55014h != 5) {
            E.j(v9, y2.j.a.f84809n, new l() { // from class: Cf.e
                @Override // p488y2.l
                public final boolean a(View view) {
                    this.f2136a.x(i10);
                    return true;
                }
            });
        }
        final int i11 = 3;
        if (this.f55014h != 3) {
            E.j(v9, y2.j.a.l, new l() { // from class: Cf.e
                @Override // p488y2.l
                public final boolean a(View view) {
                    this.f2136a.x(i11);
                    return true;
                }
            });
        }
    }

    @Override // p404tf.b
    public final void a(C4946b c4946b) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        j jVar = this.f55003V;
        if (jVar == null) {
            return;
        }
        Cf.d dVar = this.f55007a;
        int i10 = (dVar == null || dVar.j() == 0) ? 5 : 3;
        C4946b c4946b2 = jVar.f76255f;
        jVar.f76255f = c4946b;
        if (c4946b2 != null) {
            jVar.c(c4946b.f56990c, i10, c4946b.f56991d == 0);
        }
        WeakReference<V> weakReference = this.f54999M;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        V v9 = this.f54999M.get();
        WeakReference<View> weakReference2 = this.f55000Q;
        View view = weakReference2 != null ? weakReference2.get() : null;
        if (view == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) == null) {
            return;
        }
        this.f55007a.o(marginLayoutParams, (int) ((v9.getScaleX() * this.f55017x) + this.f54998L));
        view.requestLayout();
    }

    @Override // p404tf.b
    public final void b() {
        j jVar = this.f55003V;
        if (jVar == null) {
            return;
        }
        jVar.a();
    }

    @Override // p404tf.b
    public final void c(C4946b c4946b) {
        j jVar = this.f55003V;
        if (jVar == null) {
            return;
        }
        jVar.f76255f = c4946b;
    }

    @Override // p404tf.b
    public final void d() {
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        j jVar = this.f55003V;
        if (jVar == null) {
            return;
        }
        C4946b c4946b = jVar.f76255f;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
        jVar.f76255f = null;
        int i10 = 5;
        if (c4946b == null || Build.VERSION.SDK_INT < 34) {
            x(5);
            return;
        }
        Cf.d dVar = this.f55007a;
        if (dVar != null && dVar.j() != 0) {
            i10 = 3;
        }
        b bVar = new b();
        WeakReference<View> weakReference = this.f55000Q;
        final View view = weakReference != null ? weakReference.get() : null;
        if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            final int iC = this.f55007a.c(marginLayoutParams);
            animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: Cf.g
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f2140a.f55007a.o(marginLayoutParams, Xe.b.c(valueAnimator.getAnimatedFraction(), iC, 0));
                    view.requestLayout();
                }
            };
        }
        jVar.b(c4946b, i10, bVar, animatorUpdateListener);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void h(CoordinatorLayout.f fVar) {
        this.f54999M = null;
        this.f55015j = null;
        this.f55003V = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void k() {
        this.f54999M = null;
        this.f55015j = null;
        this.f55003V = null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    /* JADX WARN: Code duplicated, block: B:26:0x0042  */
    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean l(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        int actionMasked;
        H2.d dVar;
        VelocityTracker velocityTracker;
        if (!v9.isShown()) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (E.h.a(v9) != null) {
                if (this.f55013g) {
                    actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 0 && (velocityTracker = this.f55002U) != null) {
                        velocityTracker.recycle();
                        this.f55002U = null;
                    }
                    if (this.f55002U == null) {
                        this.f55002U = VelocityTracker.obtain();
                    }
                    this.f55002U.addMovement(motionEvent);
                    if (actionMasked == 0) {
                        this.f55004W = (int) motionEvent.getX();
                    } else if ((actionMasked != 1 || actionMasked == 3) && this.f55016k) {
                        this.f55016k = false;
                        return false;
                    }
                    return this.f55016k && (dVar = this.f55015j) != null && dVar.q(motionEvent);
                }
            }
        } else if (this.f55013g) {
            actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                velocityTracker.recycle();
                this.f55002U = null;
            }
            if (this.f55002U == null) {
                this.f55002U = VelocityTracker.obtain();
            }
            this.f55002U.addMovement(motionEvent);
            if (actionMasked == 0) {
                if (actionMasked != 1) {
                    this.f55016k = false;
                    return false;
                }
                this.f55016k = false;
                return false;
            }
            this.f55004W = (int) motionEvent.getX();
            if (this.f55016k) {
            }
        }
        this.f55016k = true;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean m(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        V v10;
        V v11;
        int i11;
        View viewFindViewById;
        g gVar = this.f55008b;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        if (coordinatorLayout.getFitsSystemWindows() && !v9.getFitsSystemWindows()) {
            v9.setFitsSystemWindows(true);
        }
        int iH = 0;
        if (this.f54999M == null) {
            this.f54999M = new WeakReference<>(v9);
            this.f55003V = new j(v9);
            if (gVar != null) {
                v9.setBackground(gVar);
                float fD = this.f55012f;
                if (fD == -1.0f) {
                    fD = E.d.d(v9);
                }
                gVar.l(fD);
            } else {
                ColorStateList colorStateList = this.f55009c;
                if (colorStateList != null) {
                    E.d.i(v9, colorStateList);
                }
            }
            int i12 = this.f55014h == 5 ? 4 : 0;
            if (v9.getVisibility() != i12) {
                v9.setVisibility(i12);
            }
            B();
            if (v9.getImportantForAccessibility() == 0) {
                v9.setImportantForAccessibility(1);
            }
            if (E.h.a(v9) == null) {
                E.l(v9, v9.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i13 = Gravity.getAbsoluteGravity(((CoordinatorLayout.f) v9.getLayoutParams()).f30461c, i10) == 3 ? 1 : 0;
        Cf.d dVar = this.f55007a;
        if (dVar == null || dVar.j() != i13) {
            Bf.j jVar = this.f55010d;
            CoordinatorLayout.f fVar = null;
            if (i13 == 0) {
                this.f55007a = new Cf.b(this);
                if (jVar != null) {
                    WeakReference<V> weakReference = this.f54999M;
                    if (weakReference != null && (v11 = weakReference.get()) != null && (v11.getLayoutParams() instanceof CoordinatorLayout.f)) {
                        fVar = (CoordinatorLayout.f) v11.getLayoutParams();
                    }
                    if (fVar == null || ((ViewGroup.MarginLayoutParams) fVar).rightMargin <= 0) {
                        Bf.j.a aVarG = jVar.g();
                        aVarG.g(0.0f);
                        aVarG.e(0.0f);
                        Bf.j jVarA = aVarG.a();
                        if (gVar != null) {
                            gVar.setShapeAppearanceModel(jVarA);
                        }
                    }
                }
            } else {
                if (i13 != 1) {
                    throw new IllegalArgumentException(C1358q.d(i13, "Invalid sheet edge position value: ", ". Must be 0 or 1."));
                }
                this.f55007a = new Cf.a(this);
                if (jVar != null) {
                    WeakReference<V> weakReference2 = this.f54999M;
                    if (weakReference2 != null && (v10 = weakReference2.get()) != null && (v10.getLayoutParams() instanceof CoordinatorLayout.f)) {
                        fVar = (CoordinatorLayout.f) v10.getLayoutParams();
                    }
                    if (fVar == null || ((ViewGroup.MarginLayoutParams) fVar).leftMargin <= 0) {
                        Bf.j.a aVarG2 = jVar.g();
                        aVarG2.f(0.0f);
                        aVarG2.d(0.0f);
                        Bf.j jVarA2 = aVarG2.a();
                        if (gVar != null) {
                            gVar.setShapeAppearanceModel(jVarA2);
                        }
                    }
                }
            }
        }
        if (this.f55015j == null) {
            this.f55015j = new H2.d(coordinatorLayout.getContext(), coordinatorLayout, this.f55006Y);
        }
        int iH2 = this.f55007a.h(v9);
        coordinatorLayout.q(v9, i10);
        this.f55018y = coordinatorLayout.getWidth();
        this.f54997H = this.f55007a.i(coordinatorLayout);
        this.f55017x = v9.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v9.getLayoutParams();
        this.f54998L = marginLayoutParams != null ? this.f55007a.a(marginLayoutParams) : 0;
        int i14 = this.f55014h;
        if (i14 == 1 || i14 == 2) {
            iH = iH2 - this.f55007a.h(v9);
        } else if (i14 != 3) {
            if (i14 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.f55014h);
            }
            iH = this.f55007a.e();
        }
        v9.offsetLeftAndRight(iH);
        if (this.f55000Q == null && (i11 = this.f55001T) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i11)) != null) {
            this.f55000Q = new WeakReference<>(viewFindViewById);
        }
        for (Cf.c cVar : this.f55005X) {
            if (cVar instanceof i) {
                ((i) cVar).getClass();
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean n(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void s(CoordinatorLayout coordinatorLayout, V v9, Parcelable parcelable) {
        int i10 = ((c) parcelable).f55021c;
        if (i10 == 1 || i10 == 2) {
            i10 = 5;
        }
        this.f55014h = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final Parcelable t(CoordinatorLayout coordinatorLayout, V v9) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new c(this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean w(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!v9.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f55014h == 1 && actionMasked == 0) {
            return true;
        }
        if (z()) {
            this.f55015j.j(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.f55002U) != null) {
            velocityTracker.recycle();
            this.f55002U = null;
        }
        if (this.f55002U == null) {
            this.f55002U = VelocityTracker.obtain();
        }
        this.f55002U.addMovement(motionEvent);
        if (z() && actionMasked == 2 && !this.f55016k && z()) {
            float fAbs = Math.abs(this.f55004W - motionEvent.getX());
            H2.d dVar = this.f55015j;
            if (fAbs > dVar.f6032b) {
                dVar.b(v9, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f55016k;
    }

    public final void x(final int i10) {
        if (i10 == 1 || i10 == 2) {
            throw new IllegalArgumentException(B.a(new StringBuilder("STATE_"), i10 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference<V> weakReference = this.f54999M;
        if (weakReference == null || weakReference.get() == null) {
            y(i10);
            return;
        }
        V v9 = this.f54999M.get();
        Runnable runnable = new Runnable() { // from class: Cf.f
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior sideSheetBehavior = this.f2138a;
                View view = (View) sideSheetBehavior.f54999M.get();
                if (view != null) {
                    sideSheetBehavior.A(view, i10, false);
                }
            }
        };
        ViewParent parent = v9.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (v9.isAttachedToWindow()) {
                v9.post(runnable);
                return;
            }
        }
        runnable.run();
    }

    public final void y(int i10) {
        V v9;
        if (this.f55014h == i10) {
            return;
        }
        this.f55014h = i10;
        WeakReference<V> weakReference = this.f54999M;
        if (weakReference == null || (v9 = weakReference.get()) == null) {
            return;
        }
        int i11 = this.f55014h == 5 ? 4 : 0;
        if (v9.getVisibility() != i11) {
            v9.setVisibility(i11);
        }
        Iterator it = this.f55005X.iterator();
        while (it.hasNext()) {
            ((Cf.c) it.next()).a();
        }
        B();
    }

    public final boolean z() {
        if (this.f55015j != null) {
            return this.f55013g || this.f55014h == 1;
        }
        return false;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends G2.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f55021c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<c> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new c[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f55021c = parcel.readInt();
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f55021c);
        }

        public c(SideSheetBehavior sideSheetBehavior) {
            super(AbsSavedState.EMPTY_STATE);
            this.f55021c = sideSheetBehavior.f55014h;
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f55011e = new d();
        this.f55013g = true;
        this.f55014h = 5;
        this.l = 0.1f;
        this.f55001T = -1;
        this.f55005X = new LinkedHashSet();
        this.f55006Y = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, We.a.f25024T);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f55009c = p480xf.c.a(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.f55010d = Bf.j.c(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).a();
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, -1);
            this.f55001T = resourceId;
            WeakReference<View> weakReference = this.f55000Q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f55000Q = null;
            WeakReference<V> weakReference2 = this.f54999M;
            if (weakReference2 != null) {
                V v9 = weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap<View, Q> weakHashMap = E.f82782a;
                    if (v9.isLaidOut()) {
                        v9.requestLayout();
                    }
                }
            }
        }
        Bf.j jVar = this.f55010d;
        if (jVar != null) {
            g gVar = new g(jVar);
            this.f55008b = gVar;
            gVar.k(context);
            ColorStateList colorStateList = this.f55009c;
            if (colorStateList != null) {
                this.f55008b.m(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f55008b.setTint(typedValue.data);
            }
        }
        this.f55012f = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.f55013g = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
