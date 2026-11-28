package Vi;

/* JADX INFO: renamed from: Vi.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2615l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vi.EnumC2614k f24321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24322b;

    public C2615l(Vi.EnumC2614k r2, boolean r3) {
            r1 = this;
            java.lang.String r0 = "qualifier"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f24321a = r2
            r1.f24322b = r3
            return
    }

    public static Vi.C2615l a(Vi.C2615l r1, Vi.EnumC2614k r2, boolean r3, int r4) {
            r0 = r4 & 1
            if (r0 == 0) goto L6
            Vi.k r2 = r1.f24321a
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lc
            boolean r3 = r1.f24322b
        Lc:
            r1.getClass()
            java.lang.String r1 = "qualifier"
            kotlin.jvm.internal.l.g(r2, r1)
            Vi.l r1 = new Vi.l
            r1.<init>(r2, r3)
            return r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Vi.C2615l
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Vi.l r5 = (Vi.C2615l) r5
            Vi.k r1 = r5.f24321a
            Vi.k r3 = r4.f24321a
            if (r3 == r1) goto L13
            return r2
        L13:
            boolean r4 = r4.f24322b
            boolean r5 = r5.f24322b
            if (r4 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            Vi.k r0 = r1.f24321a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r1.f24322b
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "NullabilityQualifierWithMigrationStatus(qualifier="
            r0.<init>(r1)
            Vi.k r1 = r2.f24321a
            r0.append(r1)
            java.lang.String r1 = ", isForWarningOnly="
            r0.append(r1)
            boolean r2 = r2.f24322b
            r1 = 41
            java.lang.String r2 = I8.a.a(r0, r2, r1)
            return r2
    }
}
