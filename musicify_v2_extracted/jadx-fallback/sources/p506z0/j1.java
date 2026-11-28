package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class j1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.InterfaceC6988n f86041a;

    public /* synthetic */ j1(p506z0.InterfaceC6988n r1) {
            r0 = this;
            r0.<init>()
            r0.f86041a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p506z0.j1
            if (r0 != 0) goto L5
            goto L11
        L5:
            z0.j1 r2 = (p506z0.j1) r2
            z0.n r2 = r2.f86041a
            z0.n r1 = r1.f86041a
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
            z0.n r0 = r0.f86041a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SkippableUpdater(composer="
            r0.<init>(r1)
            z0.n r2 = r2.f86041a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
