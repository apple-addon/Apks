package com.google.android.material.sidesheet;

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
import p035Bd.C0354c;
import p037Bf.C0385g;
import p037Bf.C0388j;
import p059Cf.AbstractC0632d;
import p059Cf.AbstractC0637i;
import p059Cf.C0629a;
import p059Cf.C0630b;
import p059Cf.InterfaceC0631c;
import p059Cf.RunnableC0636h;
import p118F9.C1357c;
import p132G2.AbstractC1485a;
import p153H2.C1884d;
import p195J3.C2446B;
import p195J3.C2519q;
import p472We.C7477a;
import p491Xe.C7829b;
import p609e.C18191b;
import p943x2.C24861E;
import p943x2.C24873Q;
import p956xf.C25116c;
import p965y2.C25281j;
import p965y2.InterfaceC25283l;
import tf.C23337j;
import tf.InterfaceC23329b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC8844c<V> implements InterfaceC23329b {

    /* JADX INFO: renamed from: H */
    public int f56461H;

    /* JADX INFO: renamed from: L */
    public int f56462L;

    /* JADX INFO: renamed from: M */
    public WeakReference<V> f56463M;

    /* JADX INFO: renamed from: Q */
    public WeakReference<View> f56464Q;

    /* JADX INFO: renamed from: T */
    public final int f56465T;

    /* JADX INFO: renamed from: U */
    public VelocityTracker f56466U;

    /* JADX INFO: renamed from: V */
    public C23337j f56467V;

    /* JADX INFO: renamed from: W */
    public int f56468W;

    /* JADX INFO: renamed from: X */
    public final LinkedHashSet f56469X;

    /* JADX INFO: renamed from: Y */
    public final C17649a f56470Y;

    /* JADX INFO: renamed from: a */
    public AbstractC0632d f56471a;

    /* JADX INFO: renamed from: b */
    public final C0385g f56472b;

    /* JADX INFO: renamed from: c */
    public final ColorStateList f56473c;

    /* JADX INFO: renamed from: d */
    public final C0388j f56474d;

    /* JADX INFO: renamed from: e */
    public final SideSheetBehavior<V>.C17652d f56475e;

    /* JADX INFO: renamed from: f */
    public final float f56476f;

    /* JADX INFO: renamed from: g */
    public final boolean f56477g;

    /* JADX INFO: renamed from: h */
    public int f56478h;

    /* JADX INFO: renamed from: j */
    public C1884d f56479j;

    /* JADX INFO: renamed from: k */
    public boolean f56480k;

    /* JADX INFO: renamed from: l */
    public final float f56481l;

    /* JADX INFO: renamed from: x */
    public int f56482x;

    /* JADX INFO: renamed from: y */
    public int f56483y;

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C17649a extends C1884d.c {
        public C17649a() {
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: a */
        public final int mo3165a(View view, int i10) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            return C0354c.m562f(i10, sideSheetBehavior.f56471a.mo1196g(), sideSheetBehavior.f56471a.mo1195f());
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: b */
        public final int mo3166b(View view, int i10) {
            return view.getTop();
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: c */
        public final int mo3167c(View view) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            return sideSheetBehavior.f56482x + sideSheetBehavior.f56462L;
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: h */
        public final void mo3172h(int i10) {
            if (i10 == 1) {
                SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
                if (sideSheetBehavior.f56477g) {
                    sideSheetBehavior.m22477y(1);
                }
            }
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: i */
        public final void mo3173i(View view, int i10, int i11) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            WeakReference<View> weakReference = sideSheetBehavior.f56464Q;
            View view2 = weakReference != null ? weakReference.get() : null;
            if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                sideSheetBehavior.f56471a.mo1205p(marginLayoutParams, view.getLeft(), view.getRight());
                view2.setLayoutParams(marginLayoutParams);
            }
            LinkedHashSet linkedHashSet = sideSheetBehavior.f56469X;
            if (linkedHashSet.isEmpty()) {
                return;
            }
            sideSheetBehavior.f56471a.mo1191b(i10);
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ((InterfaceC0631c) it.next()).m1207b();
            }
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0053  */
        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: j */
        public final void mo3174j(View view, float f10, float f11) {
            int i10;
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            if (!sideSheetBehavior.f56471a.mo1200k(f10)) {
                if (!sideSheetBehavior.f56471a.mo1203n(view, f10)) {
                    if (f10 == 0.0f || Math.abs(f10) <= Math.abs(f11)) {
                        int left = view.getLeft();
                        i10 = Math.abs(left - sideSheetBehavior.f56471a.mo1193d()) < Math.abs(left - sideSheetBehavior.f56471a.mo1194e()) ? 3 : 5;
                    }
                } else if (sideSheetBehavior.f56471a.mo1202m(f10, f11) || sideSheetBehavior.f56471a.mo1201l(view)) {
                }
            }
            sideSheetBehavior.m22474A(view, i10, true);
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: k */
        public final boolean mo3175k(View view, int i10) {
            WeakReference<V> weakReference;
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            return (sideSheetBehavior.f56478h == 1 || (weakReference = sideSheetBehavior.f56463M) == null || weakReference.get() != view) ? false : true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C17650b extends AnimatorListenerAdapter {
        public C17650b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.m22477y(5);
            WeakReference<V> weakReference = sideSheetBehavior.f56463M;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            sideSheetBehavior.f56463M.get().requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$d */
    /* JADX INFO: compiled from: MusicApp */
    public class C17652d {

        /* JADX INFO: renamed from: a */
        public int f56487a;

        /* JADX INFO: renamed from: b */
        public boolean f56488b;

        /* JADX INFO: renamed from: c */
        public final RunnableC0636h f56489c = new RunnableC0636h(this, 0);

        public C17652d() {
        }

        /* JADX INFO: renamed from: a */
        public final void m22479a(int i10) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            WeakReference<V> weakReference = sideSheetBehavior.f56463M;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f56487a = i10;
            if (this.f56488b) {
                return;
            }
            V v9 = sideSheetBehavior.f56463M.get();
            RunnableC0636h runnableC0636h = this.f56489c;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            v9.postOnAnimation(runnableC0636h);
            this.f56488b = true;
        }
    }

    public SideSheetBehavior() {
        this.f56475e = new C17652d();
        this.f56477g = true;
        this.f56478h = 5;
        this.f56481l = 0.1f;
        this.f56465T = -1;
        this.f56469X = new LinkedHashSet();
        this.f56470Y = new C17649a();
    }

    /* JADX INFO: renamed from: A */
    public final void m22474A(View view, int i10, boolean z10) {
        int iMo1193d;
        if (i10 == 3) {
            iMo1193d = this.f56471a.mo1193d();
        } else {
            if (i10 != 5) {
                throw new IllegalArgumentException(C1357c.m2282a(i10, "Invalid state to get outer edge offset: "));
            }
            iMo1193d = this.f56471a.mo1194e();
        }
        C1884d c1884d = this.f56479j;
        if (c1884d == null || (!z10 ? c1884d.m3163r(view, iMo1193d, view.getTop()) : c1884d.m3161p(iMo1193d, view.getTop()))) {
            m22477y(i10);
        } else {
            m22477y(2);
            this.f56475e.m22479a(i10);
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m22475B() {
        V v9;
        WeakReference<V> weakReference = this.f56463M;
        if (weakReference == null || (v9 = weakReference.get()) == null) {
            return;
        }
        C24861E.m30924i(v9, 262144);
        C24861E.m30921f(v9, 0);
        C24861E.m30924i(v9, 1048576);
        C24861E.m30921f(v9, 0);
        final int i10 = 5;
        if (this.f56478h != 5) {
            C24861E.m30925j(v9, C25281j.a.f86695n, new InterfaceC25283l() { // from class: Cf.e
                @Override // p965y2.InterfaceC25283l
                /* JADX INFO: renamed from: a */
                public final boolean mo1208a(View view) {
                    this.f2133a.m22476x(i10);
                    return true;
                }
            });
        }
        final int i11 = 3;
        if (this.f56478h != 3) {
            C24861E.m30925j(v9, C25281j.a.f86693l, new InterfaceC25283l() { // from class: Cf.e
                @Override // p965y2.InterfaceC25283l
                /* JADX INFO: renamed from: a */
                public final boolean mo1208a(View view) {
                    this.f2133a.m22476x(i11);
                    return true;
                }
            });
        }
    }

    @Override // tf.InterfaceC23329b
    /* JADX INFO: renamed from: a */
    public final void mo22247a(C18191b c18191b) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C23337j c23337j = this.f56467V;
        if (c23337j == null) {
            return;
        }
        AbstractC0632d abstractC0632d = this.f56471a;
        int i10 = (abstractC0632d == null || abstractC0632d.mo1199j() == 0) ? 5 : 3;
        C18191b c18191b2 = c23337j.f78000f;
        c23337j.f78000f = c18191b;
        if (c18191b2 != null) {
            c23337j.m29643c(c18191b.f58502c, i10, c18191b.f58503d == 0);
        }
        WeakReference<V> weakReference = this.f56463M;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        V v9 = this.f56463M.get();
        WeakReference<View> weakReference2 = this.f56464Q;
        View view = weakReference2 != null ? weakReference2.get() : null;
        if (view == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) == null) {
            return;
        }
        this.f56471a.mo1204o(marginLayoutParams, (int) ((v9.getScaleX() * this.f56482x) + this.f56462L));
        view.requestLayout();
    }

    @Override // tf.InterfaceC23329b
    /* JADX INFO: renamed from: b */
    public final void mo22248b() {
        C23337j c23337j = this.f56467V;
        if (c23337j == null) {
            return;
        }
        c23337j.m29641a();
    }

    @Override // tf.InterfaceC23329b
    /* JADX INFO: renamed from: c */
    public final void mo22249c(C18191b c18191b) {
        C23337j c23337j = this.f56467V;
        if (c23337j == null) {
            return;
        }
        c23337j.f78000f = c18191b;
    }

    @Override // tf.InterfaceC23329b
    /* JADX INFO: renamed from: d */
    public final void mo22250d() {
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        C23337j c23337j = this.f56467V;
        if (c23337j == null) {
            return;
        }
        C18191b c18191b = c23337j.f78000f;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
        c23337j.f78000f = null;
        int i10 = 5;
        if (c18191b == null || Build.VERSION.SDK_INT < 34) {
            m22476x(5);
            return;
        }
        AbstractC0632d abstractC0632d = this.f56471a;
        if (abstractC0632d != null && abstractC0632d.mo1199j() != 0) {
            i10 = 3;
        }
        C17650b c17650b = new C17650b();
        WeakReference<View> weakReference = this.f56464Q;
        final View view = weakReference != null ? weakReference.get() : null;
        if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            final int iMo1192c = this.f56471a.mo1192c(marginLayoutParams);
            animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: Cf.g
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f2137a.f56471a.mo1204o(marginLayoutParams, C7829b.m10267c(valueAnimator.getAnimatedFraction(), iMo1192c, 0));
                    view.requestLayout();
                }
            };
        }
        c23337j.m29642b(c18191b, i10, c17650b, animatorUpdateListener);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: h */
    public final void mo11615h(CoordinatorLayout.C8847f c8847f) {
        this.f56463M = null;
        this.f56479j = null;
        this.f56467V = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: k */
    public final void mo11618k() {
        this.f56463M = null;
        this.f56479j = null;
        this.f56467V = null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    /* JADX WARN: Code duplicated, block: B:26:0x0042  */
    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: l */
    public final boolean mo10434l(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        int actionMasked;
        C1884d c1884d;
        VelocityTracker velocityTracker;
        if (!v9.isShown()) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (C24861E.h.m30953a(v9) != null) {
                if (this.f56477g) {
                    actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 0 && (velocityTracker = this.f56466U) != null) {
                        velocityTracker.recycle();
                        this.f56466U = null;
                    }
                    if (this.f56466U == null) {
                        this.f56466U = VelocityTracker.obtain();
                    }
                    this.f56466U.addMovement(motionEvent);
                    if (actionMasked == 0) {
                        this.f56468W = (int) motionEvent.getX();
                    } else if ((actionMasked != 1 || actionMasked == 3) && this.f56480k) {
                        this.f56480k = false;
                        return false;
                    }
                    return this.f56480k && (c1884d = this.f56479j) != null && c1884d.m3162q(motionEvent);
                }
            }
        } else if (this.f56477g) {
            actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                velocityTracker.recycle();
                this.f56466U = null;
            }
            if (this.f56466U == null) {
                this.f56466U = VelocityTracker.obtain();
            }
            this.f56466U.addMovement(motionEvent);
            if (actionMasked == 0) {
                if (actionMasked != 1) {
                    this.f56480k = false;
                    return false;
                }
                this.f56480k = false;
                return false;
            }
            this.f56468W = (int) motionEvent.getX();
            if (this.f56480k) {
            }
        }
        this.f56480k = true;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: m */
    public final boolean mo10441m(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        V v10;
        V v11;
        int i11;
        View viewFindViewById;
        C0385g c0385g = this.f56472b;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        if (coordinatorLayout.getFitsSystemWindows() && !v9.getFitsSystemWindows()) {
            v9.setFitsSystemWindows(true);
        }
        int iMo1197h = 0;
        if (this.f56463M == null) {
            this.f56463M = new WeakReference<>(v9);
            this.f56467V = new C23337j(v9);
            if (c0385g != null) {
                v9.setBackground(c0385g);
                float fM30935d = this.f56476f;
                if (fM30935d == -1.0f) {
                    fM30935d = C24861E.d.m30935d(v9);
                }
                c0385g.m666l(fM30935d);
            } else {
                ColorStateList colorStateList = this.f56473c;
                if (colorStateList != null) {
                    C24861E.d.m30940i(v9, colorStateList);
                }
            }
            int i12 = this.f56478h == 5 ? 4 : 0;
            if (v9.getVisibility() != i12) {
                v9.setVisibility(i12);
            }
            m22475B();
            if (v9.getImportantForAccessibility() == 0) {
                v9.setImportantForAccessibility(1);
            }
            if (C24861E.h.m30953a(v9) == null) {
                C24861E.m30927l(v9, v9.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i13 = Gravity.getAbsoluteGravity(((CoordinatorLayout.C8847f) v9.getLayoutParams()).f30912c, i10) == 3 ? 1 : 0;
        AbstractC0632d abstractC0632d = this.f56471a;
        if (abstractC0632d == null || abstractC0632d.mo1199j() != i13) {
            C0388j c0388j = this.f56474d;
            CoordinatorLayout.C8847f c8847f = null;
            if (i13 == 0) {
                this.f56471a = new C0630b(this);
                if (c0388j != null) {
                    WeakReference<V> weakReference = this.f56463M;
                    if (weakReference != null && (v11 = weakReference.get()) != null && (v11.getLayoutParams() instanceof CoordinatorLayout.C8847f)) {
                        c8847f = (CoordinatorLayout.C8847f) v11.getLayoutParams();
                    }
                    if (c8847f == null || ((ViewGroup.MarginLayoutParams) c8847f).rightMargin <= 0) {
                        C0388j.a aVarM682g = c0388j.m682g();
                        aVarM682g.m689g(0.0f);
                        aVarM682g.m687e(0.0f);
                        C0388j c0388jM684a = aVarM682g.m684a();
                        if (c0385g != null) {
                            c0385g.setShapeAppearanceModel(c0388jM684a);
                        }
                    }
                }
            } else {
                if (i13 != 1) {
                    throw new IllegalArgumentException(C2519q.m4021d(i13, "Invalid sheet edge position value: ", ". Must be 0 or 1."));
                }
                this.f56471a = new C0629a(this);
                if (c0388j != null) {
                    WeakReference<V> weakReference2 = this.f56463M;
                    if (weakReference2 != null && (v10 = weakReference2.get()) != null && (v10.getLayoutParams() instanceof CoordinatorLayout.C8847f)) {
                        c8847f = (CoordinatorLayout.C8847f) v10.getLayoutParams();
                    }
                    if (c8847f == null || ((ViewGroup.MarginLayoutParams) c8847f).leftMargin <= 0) {
                        C0388j.a aVarM682g2 = c0388j.m682g();
                        aVarM682g2.m688f(0.0f);
                        aVarM682g2.m686d(0.0f);
                        C0388j c0388jM684a2 = aVarM682g2.m684a();
                        if (c0385g != null) {
                            c0385g.setShapeAppearanceModel(c0388jM684a2);
                        }
                    }
                }
            }
        }
        if (this.f56479j == null) {
            this.f56479j = new C1884d(coordinatorLayout.getContext(), coordinatorLayout, this.f56470Y);
        }
        int iMo1197h2 = this.f56471a.mo1197h(v9);
        coordinatorLayout.m11605q(v9, i10);
        this.f56483y = coordinatorLayout.getWidth();
        this.f56461H = this.f56471a.mo1198i(coordinatorLayout);
        this.f56482x = v9.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v9.getLayoutParams();
        this.f56462L = marginLayoutParams != null ? this.f56471a.mo1190a(marginLayoutParams) : 0;
        int i14 = this.f56478h;
        if (i14 == 1 || i14 == 2) {
            iMo1197h = iMo1197h2 - this.f56471a.mo1197h(v9);
        } else if (i14 != 3) {
            if (i14 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.f56478h);
            }
            iMo1197h = this.f56471a.mo1194e();
        }
        v9.offsetLeftAndRight(iMo1197h);
        if (this.f56464Q == null && (i11 = this.f56465T) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i11)) != null) {
            this.f56464Q = new WeakReference<>(viewFindViewById);
        }
        for (InterfaceC0631c interfaceC0631c : this.f56469X) {
            if (interfaceC0631c instanceof AbstractC0637i) {
                ((AbstractC0637i) interfaceC0631c).getClass();
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: n */
    public final boolean mo10439n(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: s */
    public final void mo11623s(CoordinatorLayout coordinatorLayout, V v9, Parcelable parcelable) {
        int i10 = ((C17651c) parcelable).f56486c;
        if (i10 == 1 || i10 == 2) {
            i10 = 5;
        }
        this.f56478h = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: t */
    public final Parcelable mo11624t(CoordinatorLayout coordinatorLayout, V v9) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new C17651c(this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: w */
    public final boolean mo10435w(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!v9.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f56478h == 1 && actionMasked == 0) {
            return true;
        }
        if (m22478z()) {
            this.f56479j.m3155j(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.f56466U) != null) {
            velocityTracker.recycle();
            this.f56466U = null;
        }
        if (this.f56466U == null) {
            this.f56466U = VelocityTracker.obtain();
        }
        this.f56466U.addMovement(motionEvent);
        if (m22478z() && actionMasked == 2 && !this.f56480k && m22478z()) {
            float fAbs = Math.abs(this.f56468W - motionEvent.getX());
            C1884d c1884d = this.f56479j;
            if (fAbs > c1884d.f6080b) {
                c1884d.m3147b(v9, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f56480k;
    }

    /* JADX INFO: renamed from: x */
    public final void m22476x(final int i10) {
        if (i10 == 1 || i10 == 2) {
            throw new IllegalArgumentException(C2446B.m3847a(new StringBuilder("STATE_"), i10 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference<V> weakReference = this.f56463M;
        if (weakReference == null || weakReference.get() == null) {
            m22477y(i10);
            return;
        }
        V v9 = this.f56463M.get();
        Runnable runnable = new Runnable() { // from class: Cf.f
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior sideSheetBehavior = this.f2135a;
                View view = (View) sideSheetBehavior.f56463M.get();
                if (view != null) {
                    sideSheetBehavior.m22474A(view, i10, false);
                }
            }
        };
        ViewParent parent = v9.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (v9.isAttachedToWindow()) {
                v9.post(runnable);
                return;
            }
        }
        runnable.run();
    }

    /* JADX INFO: renamed from: y */
    public final void m22477y(int i10) {
        V v9;
        if (this.f56478h == i10) {
            return;
        }
        this.f56478h = i10;
        WeakReference<V> weakReference = this.f56463M;
        if (weakReference == null || (v9 = weakReference.get()) == null) {
            return;
        }
        int i11 = this.f56478h == 5 ? 4 : 0;
        if (v9.getVisibility() != i11) {
            v9.setVisibility(i11);
        }
        Iterator it = this.f56469X.iterator();
        while (it.hasNext()) {
            ((InterfaceC0631c) it.next()).m1206a();
        }
        m22475B();
    }

    /* JADX INFO: renamed from: z */
    public final boolean m22478z() {
        if (this.f56479j != null) {
            return this.f56477g || this.f56478h == 1;
        }
        return false;
    }

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17651c extends AbstractC1485a {
        public static final Parcelable.Creator<C17651c> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public final int f56486c;

        /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<C17651c> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final C17651c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C17651c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new C17651c[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new C17651c(parcel, null);
            }
        }

        public C17651c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f56486c = parcel.readInt();
        }

        @Override // p132G2.AbstractC1485a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f56486c);
        }

        public C17651c(SideSheetBehavior sideSheetBehavior) {
            super(AbsSavedState.EMPTY_STATE);
            this.f56486c = sideSheetBehavior.f56478h;
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f56475e = new C17652d();
        this.f56477g = true;
        this.f56478h = 5;
        this.f56481l = 0.1f;
        this.f56465T = -1;
        this.f56469X = new LinkedHashSet();
        this.f56470Y = new C17649a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7477a.f25359T);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f56473c = C25116c.m31232a(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.f56474d = C0388j.m678c(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).m684a();
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, -1);
            this.f56465T = resourceId;
            WeakReference<View> weakReference = this.f56464Q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f56464Q = null;
            WeakReference<V> weakReference2 = this.f56463M;
            if (weakReference2 != null) {
                V v9 = weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    if (v9.isLaidOut()) {
                        v9.requestLayout();
                    }
                }
            }
        }
        C0388j c0388j = this.f56474d;
        if (c0388j != null) {
            C0385g c0385g = new C0385g(c0388j);
            this.f56472b = c0385g;
            c0385g.m665k(context);
            ColorStateList colorStateList = this.f56473c;
            if (colorStateList != null) {
                this.f56472b.m667m(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f56472b.setTint(typedValue.data);
            }
        }
        this.f56476f = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.f56477g = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
