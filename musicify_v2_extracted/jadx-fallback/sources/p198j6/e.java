package p198j6;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e<T extends android.view.View> implements p198j6.k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f60223a;

    public e(android.view.View r1) {
            r0 = this;
            r0.<init>()
            r0.f60223a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r2 != r3) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof p198j6.e
            if (r1 == 0) goto L15
            j6.e r3 = (p198j6.e) r3
            T extends android.view.View r3 = r3.f60223a
            T extends android.view.View r2 = r2.f60223a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L15
            return r0
        L15:
            r2 = 0
            return r2
    }

    @Override // p198j6.k
    public final T getView() {
            r0 = this;
            T extends android.view.View r0 = r0.f60223a
            return r0
    }

    public final int hashCode() {
            r1 = this;
            T extends android.view.View r1 = r1.f60223a
            int r1 = r1.hashCode()
            int r1 = r1 * 31
            r0 = 1
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 + r1
            return r0
    }

    @Override // p198j6.k
    public final boolean r() {
            r0 = this;
            r0 = 1
            return r0
    }
}
