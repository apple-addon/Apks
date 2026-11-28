package p198j6;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface k<T extends android.view.View> extends p198j6.h {
    static p198j6.a c(int r1, int r2, int r3) {
            r0 = -2
            if (r1 != r0) goto L6
            j6.a$b r1 = j6.a.b.f60220a
            return r1
        L6:
            int r1 = r1 - r3
            if (r1 <= 0) goto Lf
            j6.a$a r2 = new j6.a$a
            r2.<init>(r1)
            return r2
        Lf:
            int r2 = r2 - r3
            if (r2 <= 0) goto L18
            j6.a$a r1 = new j6.a$a
            r1.<init>(r2)
            return r1
        L18:
            r1 = 0
            return r1
    }

    @Override // p198j6.h
    default java.lang.Object a(X5.k r4) {
            r3 = this;
            j6.g r0 = r3.getSize()
            if (r0 == 0) goto L7
            return r0
        L7:
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.c(r4)
            r1 = 1
            r0.<init>(r1, r4)
            r0.s()
            android.view.View r4 = r3.getView()
            android.view.ViewTreeObserver r4 = r4.getViewTreeObserver()
            j6.j r1 = new j6.j
            r1.<init>(r3, r4, r0)
            r4.addOnPreDrawListener(r1)
            j6.i r2 = new j6.i
            r2.<init>(r3, r4, r1)
            r0.u(r2)
            java.lang.Object r3 = r0.r()
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            return r3
    }

    default p198j6.a e() {
            r3 = this;
            android.view.View r0 = r3.getView()
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            if (r0 == 0) goto Ld
            int r0 = r0.height
            goto Le
        Ld:
            r0 = -1
        Le:
            android.view.View r1 = r3.getView()
            int r1 = r1.getHeight()
            boolean r2 = r3.r()
            if (r2 == 0) goto L2e
            android.view.View r2 = r3.getView()
            int r2 = r2.getPaddingTop()
            android.view.View r3 = r3.getView()
            int r3 = r3.getPaddingBottom()
            int r3 = r3 + r2
            goto L2f
        L2e:
            r3 = 0
        L2f:
            j6.a r3 = c(r0, r1, r3)
            return r3
    }

    default p198j6.a g() {
            r3 = this;
            android.view.View r0 = r3.getView()
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            if (r0 == 0) goto Ld
            int r0 = r0.width
            goto Le
        Ld:
            r0 = -1
        Le:
            android.view.View r1 = r3.getView()
            int r1 = r1.getWidth()
            boolean r2 = r3.r()
            if (r2 == 0) goto L2e
            android.view.View r2 = r3.getView()
            int r2 = r2.getPaddingLeft()
            android.view.View r3 = r3.getView()
            int r3 = r3.getPaddingRight()
            int r3 = r3 + r2
            goto L2f
        L2e:
            r3 = 0
        L2f:
            j6.a r3 = c(r0, r1, r3)
            return r3
    }

    default p198j6.g getSize() {
            r2 = this;
            j6.a r0 = r2.g()
            if (r0 != 0) goto L7
            goto Ld
        L7:
            j6.a r2 = r2.e()
            if (r2 != 0) goto Lf
        Ld:
            r2 = 0
            return r2
        Lf:
            j6.g r1 = new j6.g
            r1.<init>(r0, r2)
            return r1
    }

    T getView();

    default void p(android.view.ViewTreeObserver r2, android.view.ViewTreeObserver.OnPreDrawListener r3) {
            r1 = this;
            boolean r0 = r2.isAlive()
            if (r0 == 0) goto La
            r2.removeOnPreDrawListener(r3)
            return
        La:
            android.view.View r1 = r1.getView()
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            r1.removeOnPreDrawListener(r3)
            return
    }

    default boolean r() {
            r0 = this;
            r0 = 1
            return r0
    }
}
