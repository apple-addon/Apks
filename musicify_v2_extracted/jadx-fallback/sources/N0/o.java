package N0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Integer f12658b;

    public o(int r1, java.lang.Integer r2) {
            r0 = this;
            r0.<init>()
            r0.f12657a = r1
            r0.f12658b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof N0.o
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            N0.o r5 = (N0.o) r5
            int r1 = r5.f12657a
            int r3 = r4.f12657a
            if (r3 == r1) goto L13
            return r2
        L13:
            java.lang.Integer r4 = r4.f12658b
            java.lang.Integer r5 = r5.f12658b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f12657a
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            java.lang.Integer r1 = r1.f12658b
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
            java.lang.String r1 = "ObjectLocation(group="
            r0.<init>(r1)
            int r1 = r2.f12657a
            r0.append(r1)
            java.lang.String r1 = ", dataOffset="
            r0.append(r1)
            java.lang.Integer r2 = r2.f12658b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
