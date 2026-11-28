package Ye;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class f<V extends android.view.View> extends androidx.coordinatorlayout.widget.CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ye.g f26968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26969b;

    public f() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f26969b = r0
            return
    }

    public f(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r1 = 0
            r0.f26969b = r1
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2, int r3) {
            r0 = this;
            r0.z(r1, r2, r3)
            Ye.g r1 = r0.f26968a
            if (r1 != 0) goto Le
            Ye.g r1 = new Ye.g
            r1.<init>(r2)
            r0.f26968a = r1
        Le:
            Ye.g r1 = r0.f26968a
            android.view.View r2 = r1.f26970a
            int r3 = r2.getTop()
            r1.f26971b = r3
            int r2 = r2.getLeft()
            r1.f26972c = r2
            Ye.g r1 = r0.f26968a
            r1.a()
            int r1 = r0.f26969b
            if (r1 == 0) goto L2f
            Ye.g r2 = r0.f26968a
            r2.b(r1)
            r1 = 0
            r0.f26969b = r1
        L2f:
            r0 = 1
            return r0
    }

    public final int x() {
            r0 = this;
            Ye.g r0 = r0.f26968a
            if (r0 == 0) goto L7
            int r0 = r0.f26973d
            return r0
        L7:
            r0 = 0
            return r0
    }

    public int y() {
            r0 = this;
            int r0 = r0.x()
            return r0
    }

    public void z(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2, int r3) {
            r0 = this;
            r1.q(r2, r3)
            return
    }
}
