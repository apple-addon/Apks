package p198j6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p198j6.g f60224c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p198j6.a f60225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p198j6.a f60226b;

    static {
            j6.g r0 = new j6.g
            j6.a$b r1 = j6.a.b.f60220a
            r0.<init>(r1, r1)
            p198j6.g.f60224c = r0
            return
    }

    public g(p198j6.a r1, p198j6.a r2) {
            r0 = this;
            r0.<init>()
            r0.f60225a = r1
            r0.f60226b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p198j6.g
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            j6.g r5 = (p198j6.g) r5
            j6.a r1 = r5.f60225a
            j6.a r3 = r4.f60225a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            j6.a r4 = r4.f60226b
            j6.a r5 = r5.f60226b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            j6.a r0 = r1.f60225a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            j6.a r1 = r1.f60226b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Size(width="
            r0.<init>(r1)
            j6.a r1 = r2.f60225a
            r0.append(r1)
            java.lang.String r1 = ", height="
            r0.append(r1)
            j6.a r2 = r2.f60226b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
