package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f2742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f2744c;

    public s(java.lang.String r2, int r3) {
            r1 = this;
            r1.<init>()
            r1.f2742a = r2
            r1.f2743b = r3
            if (r3 != 0) goto La
            goto L1e
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            java.lang.String r2 = "#"
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = r0.toString()
        L1e:
            r1.f2744c = r2
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof D7.s
            if (r0 == 0) goto L12
            D7.s r2 = (D7.s) r2
            java.lang.String r2 = r2.f2744c
            java.lang.String r1 = r1.f2744c
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f2744c
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f2744c
            return r0
    }
}
