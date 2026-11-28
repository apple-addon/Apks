package Y5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f26748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y5.m f26749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X5.g f26750c;

    public g(java.lang.Object r1, Y5.m r2, X5.g r3) {
            r0 = this;
            r0.<init>()
            r0.f26748a = r1
            r0.f26749b = r2
            r0.f26750c = r3
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r3 != r4) goto L3
            goto L1f
        L3:
            boolean r0 = r4 instanceof Y5.g
            if (r0 == 0) goto L21
            Y5.g r4 = (Y5.g) r4
            java.lang.Object r0 = r4.f26748a
            Y5.m r1 = r3.f26749b
            java.lang.Object r2 = r3.f26748a
            boolean r0 = r1.b(r2, r0)
            if (r0 == 0) goto L21
            X5.g r3 = r3.f26750c
            X5.g r4 = r4.f26750c
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L21
        L1f:
            r3 = 1
            return r3
        L21:
            r3 = 0
            return r3
    }

    public final int hashCode() {
            r2 = this;
            Y5.m r0 = r2.f26749b
            java.lang.Object r1 = r2.f26748a
            int r0 = r0.a(r1)
            int r0 = r0 * 31
            X5.g r2 = r2.f26750c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
    }
}
