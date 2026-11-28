package com.google.android.material.behavior;

import af.C8513b;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.C17666f;
import com.google.android.material.snackbar.C17668h;
import java.util.WeakHashMap;
import p153H2.C1884d;
import p943x2.C24861E;
import p943x2.C24873Q;
import p965y2.C25281j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.AbstractC8844c<V> {

    /* JADX INFO: renamed from: a */
    public C1884d f55763a;

    /* JADX INFO: renamed from: b */
    public C17666f f55764b;

    /* JADX INFO: renamed from: c */
    public boolean f55765c;

    /* JADX INFO: renamed from: d */
    public boolean f55766d;

    /* JADX INFO: renamed from: e */
    public int f55767e = 2;

    /* JADX INFO: renamed from: f */
    public final float f55768f = 0.5f;

    /* JADX INFO: renamed from: g */
    public float f55769g = 0.0f;

    /* JADX INFO: renamed from: h */
    public float f55770h = 0.5f;

    /* JADX INFO: renamed from: j */
    public final C17545a f55771j = new C17545a();

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C17545a extends C1884d.c {

        /* JADX INFO: renamed from: a */
        public int f55772a;

        /* JADX INFO: renamed from: b */
        public int f55773b = -1;

        public C17545a() {
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: a */
        public final int mo3165a(View view, int i10) {
            int width;
            int width2;
            int width3;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            boolean z10 = view.getLayoutDirection() == 1;
            int i11 = SwipeDismissBehavior.this.f55767e;
            if (i11 == 0) {
                if (z10) {
                    width = this.f55772a - view.getWidth();
                    width2 = this.f55772a;
                } else {
                    width = this.f55772a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i11 != 1) {
                width = this.f55772a - view.getWidth();
                width2 = this.f55772a + view.getWidth();
            } else if (z10) {
                width = this.f55772a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f55772a - view.getWidth();
                width2 = this.f55772a;
            }
            return Math.min(Math.max(width, i10), width2);
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: b */
        public final int mo3166b(View view, int i10) {
            return view.getTop();
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: c */
        public final int mo3167c(View view) {
            return view.getWidth();
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: g */
        public final void mo3171g(View view, int i10) {
            this.f55773b = i10;
            this.f55772a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
                swipeDismissBehavior.f55766d = true;
                parent.requestDisallowInterceptTouchEvent(true);
                swipeDismissBehavior.f55766d = false;
            }
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: h */
        public final void mo3172h(int i10) {
            C17666f c17666f = SwipeDismissBehavior.this.f55764b;
            if (c17666f != null) {
                BaseTransientBottomBar baseTransientBottomBar = c17666f.f56549a;
                if (i10 == 0) {
                    C17668h.m22498b().m22502e(baseTransientBottomBar.f56518w);
                } else if (i10 == 1 || i10 == 2) {
                    C17668h.m22498b().m22501d(baseTransientBottomBar.f56518w);
                }
            }
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: i */
        public final void mo3173i(View view, int i10, int i11) {
            float width = view.getWidth();
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            float f10 = width * swipeDismissBehavior.f55769g;
            float width2 = view.getWidth() * swipeDismissBehavior.f55770h;
            float fAbs = Math.abs(i10 - this.f55772a);
            if (fAbs <= f10) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((fAbs - f10) / (width2 - f10))), 1.0f));
            }
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0052  */
        /* JADX WARN: Code duplicated, block: B:29:0x0056  */
        /* JADX WARN: Code duplicated, block: B:32:0x005f  */
        /* JADX WARN: Code duplicated, block: B:33:0x0061  */
        /* JADX WARN: Code duplicated, block: B:34:0x0066  */
        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: j */
        public final void mo3174j(View view, float f10, float f11) {
            int i10;
            int left;
            int i11;
            C17666f c17666f;
            this.f55773b = -1;
            int width = view.getWidth();
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            boolean z10 = true;
            if (f10 != 0.0f) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                boolean z11 = view.getLayoutDirection() == 1;
                int i12 = swipeDismissBehavior.f55767e;
                if (i12 != 2 && (i12 != 0 ? i12 != 1 || (!z11 ? f10 < 0.0f : f10 > 0.0f) : !z11 ? f10 > 0.0f : f10 < 0.0f)) {
                    i10 = this.f55772a;
                    z10 = false;
                } else if (f10 >= 0.0f) {
                    left = view.getLeft();
                    i11 = this.f55772a;
                    if (left < i11) {
                        i10 = this.f55772a - width;
                    } else {
                        i10 = i11 + width;
                    }
                } else {
                    i10 = this.f55772a - width;
                }
            } else {
                if (Math.abs(view.getLeft() - this.f55772a) < Math.round(view.getWidth() * swipeDismissBehavior.f55768f)) {
                    i10 = this.f55772a;
                    z10 = false;
                } else if (f10 >= 0.0f) {
                    left = view.getLeft();
                    i11 = this.f55772a;
                    if (left < i11) {
                        i10 = this.f55772a - width;
                    } else {
                        i10 = i11 + width;
                    }
                } else {
                    i10 = this.f55772a - width;
                }
            }
            if (swipeDismissBehavior.f55763a.m3161p(i10, view.getTop())) {
                RunnableC17546b runnableC17546b = new RunnableC17546b(view, z10);
                WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                view.postOnAnimation(runnableC17546b);
            } else {
                if (!z10 || (c17666f = swipeDismissBehavior.f55764b) == null) {
                    return;
                }
                c17666f.m22497a(view);
            }
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: k */
        public final boolean mo3175k(View view, int i10) {
            int i11 = this.f55773b;
            return (i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.mo22211x(view);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$b */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC17546b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final View f55775a;

        /* JADX INFO: renamed from: b */
        public final boolean f55776b;

        public RunnableC17546b(View view, boolean z10) {
            this.f55775a = view;
            this.f55776b = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C17666f c17666f;
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            C1884d c1884d = swipeDismissBehavior.f55763a;
            View view = this.f55775a;
            if (c1884d != null && c1884d.m3152g()) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                view.postOnAnimation(this);
            } else {
                if (!this.f55776b || (c17666f = swipeDismissBehavior.f55764b) == null) {
                    return;
                }
                c17666f.m22497a(view);
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: l */
    public boolean mo10434l(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        boolean zM11603l = this.f55765c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zM11603l = coordinatorLayout.m11603l(v9, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f55765c = zM11603l;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f55765c = false;
        }
        if (zM11603l) {
            if (this.f55763a == null) {
                this.f55763a = new C1884d(coordinatorLayout.getContext(), coordinatorLayout, this.f55771j);
            }
            if (!this.f55766d && this.f55763a.m3162q(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: m */
    public final boolean mo10441m(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        if (v9.getImportantForAccessibility() == 0) {
            v9.setImportantForAccessibility(1);
            C24861E.m30924i(v9, 1048576);
            C24861E.m30921f(v9, 0);
            if (mo22211x(v9)) {
                C24861E.m30925j(v9, C25281j.a.f86695n, new C8513b(this));
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: w */
    public final boolean mo10435w(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        if (this.f55763a == null) {
            return false;
        }
        if (this.f55766d && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f55763a.m3155j(motionEvent);
        return true;
    }

    /* JADX INFO: renamed from: x */
    public boolean mo22211x(View view) {
        return true;
    }
}
