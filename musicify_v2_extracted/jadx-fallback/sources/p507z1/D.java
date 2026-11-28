package p507z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.C f86239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p507z1.B f86240b;

    public D() {
            r2 = this;
            z1.B r0 = new z1.B
            r1 = 0
            r0.<init>(r1)
            r1 = 0
            r2.<init>(r1, r0)
            return
    }

    public D(p507z1.C r1, p507z1.B r2) {
            r0 = this;
            r0.<init>()
            r0.f86239a = r1
            r0.f86240b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p507z1.D
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z1.D r5 = (p507z1.D) r5
            z1.B r1 = r5.f86240b
            z1.B r3 = r4.f86240b
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            z1.C r4 = r4.f86239a
            z1.C r5 = r5.f86239a
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            r0 = 0
            z1.C r1 = r2.f86239a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            int r1 = r1 * 31
            z1.B r2 = r2.f86240b
            if (r2 == 0) goto L15
            int r0 = r2.hashCode()
        L15:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PlatformTextStyle(spanStyle="
            r0.<init>(r1)
            z1.C r1 = r2.f86239a
            r0.append(r1)
            java.lang.String r1 = ", paragraphSyle="
            r0.append(r1)
            z1.B r2 = r2.f86240b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
