package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f19288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f19289c;

    public f0() {
            r3 = this;
            r0 = 0
            r1 = 0
            r2 = 7
            r3.<init>(r2, r1, r0)
            return
    }

    public /* synthetic */ f0(int r2, java.lang.String r3, boolean r4) {
            r1 = this;
            r0 = r2 & 1
            if (r0 == 0) goto L5
            r4 = 1
        L5:
            r2 = r2 & 2
            r0 = 0
            if (r2 == 0) goto Lb
            r3 = r0
        Lb:
            r1.<init>(r3, r0, r4)
            return
    }

    public f0(java.lang.String r1, java.lang.String r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f19287a = r3
            r0.f19288b = r1
            r0.f19289c = r2
            return
    }

    public static Sa.f0 a(Sa.f0 r2, java.lang.String r3, java.lang.String r4, int r5) {
            boolean r0 = r2.f19287a
            r1 = r5 & 2
            if (r1 == 0) goto L8
            java.lang.String r3 = r2.f19288b
        L8:
            r5 = r5 & 4
            if (r5 == 0) goto Le
            java.lang.String r4 = r2.f19289c
        Le:
            r2.getClass()
            Sa.f0 r2 = new Sa.f0
            r2.<init>(r3, r4, r0)
            return r2
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Sa.f0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Sa.f0 r5 = (Sa.f0) r5
            boolean r1 = r5.f19287a
            boolean r3 = r4.f19287a
            if (r3 == r1) goto L13
            return r2
        L13:
            java.lang.String r1 = r4.f19288b
            java.lang.String r3 = r5.f19288b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            java.lang.String r4 = r4.f19289c
            java.lang.String r5 = r5.f19289c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L29
            return r2
        L29:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f19287a
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            r1 = 0
            java.lang.String r2 = r3.f19288b
            if (r2 != 0) goto Lf
            r2 = r1
            goto L13
        Lf:
            int r2 = r2.hashCode()
        L13:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r3 = r3.f19289c
            if (r3 != 0) goto L1b
            goto L1f
        L1b:
            int r1 = r3.hashCode()
        L1f:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SubscriptionOfferState(hideOrganicOffers="
            r0.<init>(r1)
            boolean r1 = r2.f19287a
            r0.append(r1)
            java.lang.String r1 = ", purchaseTitle="
            r0.append(r1)
            java.lang.String r1 = r2.f19288b
            r0.append(r1)
            java.lang.String r1 = ", upgradeSummary="
            r0.append(r1)
            java.lang.String r2 = r2.f19289c
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
