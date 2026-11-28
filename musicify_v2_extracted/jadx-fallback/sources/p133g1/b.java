package p133g1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.KeyEvent f58485a;

    public /* synthetic */ b(android.view.KeyEvent r1) {
            r0 = this;
            r0.<init>()
            r0.f58485a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p133g1.b
            if (r0 != 0) goto L5
            goto L11
        L5:
            g1.b r2 = (p133g1.b) r2
            android.view.KeyEvent r2 = r2.f58485a
            android.view.KeyEvent r1 = r1.f58485a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            android.view.KeyEvent r0 = r0.f58485a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "KeyEvent(nativeKeyEvent="
            r0.<init>(r1)
            android.view.KeyEvent r2 = r2.f58485a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
