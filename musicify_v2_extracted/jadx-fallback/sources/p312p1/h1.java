package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f67927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f67928b;

    public h1(java.lang.Object r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f67927a = r2
            r0.f67928b = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p312p1.h1
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            p1.h1 r5 = (p312p1.h1) r5
            java.lang.String r1 = r5.f67927a
            java.lang.String r3 = r4.f67927a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Object r4 = r4.f67928b
            java.lang.Object r5 = r5.f67928b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f67927a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.Object r1 = r1.f67928b
            if (r1 != 0) goto Le
            r1 = 0
            goto L12
        Le:
            int r1 = r1.hashCode()
        L12:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ValueElement(name="
            r0.<init>(r1)
            java.lang.String r1 = r2.f67927a
            r0.append(r1)
            java.lang.String r1 = ", value="
            r0.append(r1)
            java.lang.Object r2 = r2.f67928b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
