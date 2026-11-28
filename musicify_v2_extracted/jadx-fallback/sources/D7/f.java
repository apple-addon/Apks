package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final D7.f f2686c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2688b;

    static {
            D7.f r0 = new D7.f
            r1 = 0
            r0.<init>(r1, r1)
            D7.f.f2686c = r0
            return
    }

    public f(boolean r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f2687a = r1
            r0.f2688b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof D7.f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            D7.f r5 = (D7.f) r5
            boolean r1 = r5.f2687a
            boolean r3 = r4.f2687a
            if (r3 == r1) goto L13
            return r2
        L13:
            boolean r4 = r4.f2688b
            boolean r5 = r5.f2688b
            if (r4 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            boolean r0 = r1.f2687a
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            boolean r1 = r1.f2688b
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "QueueCapabilityState(canPrependToQueue="
            r0.<init>(r1)
            boolean r1 = r2.f2687a
            r0.append(r1)
            java.lang.String r1 = ", canAddToQueueSection="
            r0.append(r1)
            boolean r2 = r2.f2688b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
