package E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.C7015c f3104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E1.B f3105b;

    public Y(p507z1.C7015c r1, E1.B r2) {
            r0 = this;
            r0.<init>()
            r0.f3104a = r1
            r0.f3105b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof E1.Y
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            E1.Y r5 = (E1.Y) r5
            z1.c r1 = r5.f3104a
            z1.c r3 = r4.f3104a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            E1.B r4 = r4.f3105b
            E1.B r5 = r5.f3105b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            z1.c r0 = r1.f3104a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            E1.B r1 = r1.f3105b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TransformedText(text="
            r0.<init>(r1)
            z1.c r1 = r2.f3104a
            r0.append(r1)
            java.lang.String r1 = ", offsetMapping="
            r0.append(r1)
            E1.B r2 = r2.f3105b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
