package p506z0;

/* JADX INFO: renamed from: z0.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6963d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Comparable f86005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f86006b;

    public C6963d0(java.lang.Comparable r1, java.lang.Object r2) {
            r0 = this;
            r0.<init>()
            r0.f86005a = r1
            r0.f86006b = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L21
        L3:
            boolean r0 = r3 instanceof p506z0.C6963d0
            if (r0 != 0) goto L8
            goto L1f
        L8:
            z0.d0 r3 = (p506z0.C6963d0) r3
            java.lang.Comparable r0 = r3.f86005a
            java.lang.Comparable r1 = r2.f86005a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L15
            goto L1f
        L15:
            java.lang.Object r2 = r2.f86006b
            java.lang.Object r3 = r3.f86006b
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L21
        L1f:
            r2 = 0
            return r2
        L21:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r2 = this;
            java.lang.Comparable r0 = r2.f86005a
            boolean r1 = r0 instanceof java.lang.Enum
            if (r1 == 0) goto Ld
            java.lang.Enum r0 = (java.lang.Enum) r0
            int r0 = r0.ordinal()
            goto L11
        Ld:
            int r0 = r0.hashCode()
        L11:
            int r0 = r0 * 31
            java.lang.Object r2 = r2.f86006b
            boolean r1 = r2 instanceof java.lang.Enum
            if (r1 == 0) goto L20
            java.lang.Enum r2 = (java.lang.Enum) r2
            int r2 = r2.ordinal()
            goto L28
        L20:
            if (r2 == 0) goto L27
            int r2 = r2.hashCode()
            goto L28
        L27:
            r2 = 0
        L28:
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "JoinedKey(left="
            r0.<init>(r1)
            java.lang.Comparable r1 = r2.f86005a
            r0.append(r1)
            java.lang.String r1 = ", right="
            r0.append(r1)
            java.lang.Object r2 = r2.f86006b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
