package com.google.android.material.behavior;

import H2.d;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.f;
import com.google.android.material.snackbar.h;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;
import p488y2.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f54315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f54316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f54317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f54318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f54319e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f54320f = 0.5f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f54321g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f54322h = 0.5f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f54323j = new a();

    /* JADX INFO: compiled from: MusicApp */
    public class a extends d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f54324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f54325b = -1;

        public a() {
        }

        @Override // H2.d.c
        public final int a(View view, int i10) {
            int width;
            int width2;
            int width3;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            boolean z10 = view.getLayoutDirection() == 1;
            int i11 = SwipeDismissBehavior.this.f54319e;
            if (i11 == 0) {
                if (z10) {
                    width = this.f54324a - view.getWidth();
                    width2 = this.f54324a;
                } else {
                    width = this.f54324a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i11 != 1) {
                width = this.f54324a - view.getWidth();
                width2 = this.f54324a + view.getWidth();
            } else if (z10) {
                width = this.f54324a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f54324a - view.getWidth();
                width2 = this.f54324a;
            }
            return Math.min(Math.max(width, i10), width2);
        }

        @Override // H2.d.c
        public final int b(View view, int i10) {
            return view.getTop();
        }

        @Override // H2.d.c
        public final int c(View view) {
            return view.getWidth();
        }

        @Override // H2.d.c
        public final void g(View view, int i10) {
            this.f54325b = i10;
            this.f54324a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
                swipeDismissBehavior.f54318d = true;
                parent.requestDisallowInterceptTouchEvent(true);
                swipeDismissBehavior.f54318d = false;
            }
        }

        @Override // H2.d.c
        public final void h(int i10) {
            f fVar = SwipeDismissBehavior.this.f54316b;
            if (fVar != null) {
                BaseTransientBottomBar baseTransientBottomBar = fVar.f55081a;
                if (i10 == 0) {
                    h.b().e(baseTransientBottomBar.w);
                } else if (i10 == 1 || i10 == 2) {
                    h.b().d(baseTransientBottomBar.w);
                }
            }
        }

        @Override // H2.d.c
        public final void i(View view, int i10, int i11) {
            float width = view.getWidth();
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            float f10 = width * swipeDismissBehavior.f54321g;
            float width2 = view.getWidth() * swipeDismissBehavior.f54322h;
            float fAbs = Math.abs(i10 - this.f54324a);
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
        @Override // H2.d.c
        public final void j(View view, float f10, float f11) {
            int i10;
            int left;
            int i11;
            f fVar;
            this.f54325b = -1;
            int width = view.getWidth();
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            boolean z10 = true;
            if (f10 != 0.0f) {
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                boolean z11 = view.getLayoutDirection() == 1;
                int i12 = swipeDismissBehavior.f54319e;
                if (i12 != 2 && (i12 != 0 ? i12 != 1 || (!z11 ? f10 < 0.0f : f10 > 0.0f) : !z11 ? f10 > 0.0f : f10 < 0.0f)) {
                    i10 = this.f54324a;
                    z10 = false;
                } else if (f10 >= 0.0f) {
                    left = view.getLeft();
                    i11 = this.f54324a;
                    if (left < i11) {
                        i10 = this.f54324a - width;
                    } else {
                        i10 = i11 + width;
                    }
                } else {
                    i10 = this.f54324a - width;
                }
            } else {
                if (Math.abs(view.getLeft() - this.f54324a) < Math.round(view.getWidth() * swipeDismissBehavior.f54320f)) {
                    i10 = this.f54324a;
                    z10 = false;
                } else if (f10 >= 0.0f) {
                    left = view.getLeft();
                    i11 = this.f54324a;
                    if (left < i11) {
                        i10 = this.f54324a - width;
                    } else {
                        i10 = i11 + width;
                    }
                } else {
                    i10 = this.f54324a - width;
                }
            }
            if (swipeDismissBehavior.f54315a.p(i10, view.getTop())) {
                b bVar = new b(view, z10);
                WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
                view.postOnAnimation(bVar);
            } else {
                if (!z10 || (fVar = swipeDismissBehavior.f54316b) == null) {
                    return;
                }
                fVar.a(view);
            }
        }

        @Override // H2.d.c
        public final boolean k(View view, int i10) {
            int i11 = this.f54325b;
            return (i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.x(view);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f54327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f54328b;

        public b(View view, boolean z10) {
            this.f54327a = view;
            this.f54328b = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f fVar;
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            d dVar = swipeDismissBehavior.f54315a;
            View view = this.f54327a;
            if (dVar != null && dVar.g()) {
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                view.postOnAnimation(this);
            } else {
                if (!this.f54328b || (fVar = swipeDismissBehavior.f54316b) == null) {
                    return;
                }
                fVar.a(view);
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        boolean zL = this.f54317c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zL = coordinatorLayout.l(v9, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f54317c = zL;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f54317c = false;
        }
        if (zL) {
            if (this.f54315a == null) {
                this.f54315a = new d(coordinatorLayout.getContext(), coordinatorLayout, this.f54323j);
            }
            if (!this.f54318d && this.f54315a.q(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean m(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        if (v9.getImportantForAccessibility() == 0) {
            v9.setImportantForAccessibility(1);
            E.i(v9, 1048576);
            E.f(v9, 0);
            if (x(v9)) {
                E.j(v9, j.a.f84809n, new p017af.b(this));
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean w(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        if (this.f54315a == null) {
            return false;
        }
        if (this.f54318d && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f54315a.j(motionEvent);
        return true;
    }

    public boolean x(View view) {
        return true;
    }
}
