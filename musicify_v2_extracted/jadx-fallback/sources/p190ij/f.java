package p190ij;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p087dj.b f59903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f59904b;

    public f(p087dj.b r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f59903a = r1
            r0.f59904b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p190ij.f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            ij.f r5 = (p190ij.f) r5
            dj.b r1 = r5.f59903a
            dj.b r3 = r4.f59903a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r4 = r4.f59904b
            int r5 = r5.f59904b
            if (r4 == r5) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            dj.b r0 = r1.f59903a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r1 = r1.f59904b
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            r2 = r1
        L7:
            int r3 = r4.f59904b
            if (r2 >= r3) goto L13
            java.lang.String r3 = "kotlin/Array<"
            r0.append(r3)
            int r2 = r2 + 1
            goto L7
        L13:
            dj.b r4 = r4.f59903a
            r0.append(r4)
        L18:
            if (r1 >= r3) goto L22
            java.lang.String r4 = ">"
            r0.append(r4)
            int r1 = r1 + 1
            goto L18
        L22:
            java.lang.String r4 = r0.toString()
            return r4
    }
}
