package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f19283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f19284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f19285c;

    public e0(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f19283a = r1
            r0.f19284b = r2
            r0.f19285c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Sa.e0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Sa.e0 r5 = (Sa.e0) r5
            java.lang.String r1 = r5.f19283a
            java.lang.String r3 = r4.f19283a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f19284b
            java.lang.String r3 = r5.f19284b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r4 = r4.f19285c
            java.lang.String r5 = r5.f19285c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            r0 = 0
            java.lang.String r1 = r4.f19283a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 31
            int r1 = r1 * r2
            java.lang.String r3 = r4.f19284b
            int r1 = J3.C.a(r1, r2, r3)
            java.lang.String r4 = r4.f19285c
            if (r4 != 0) goto L19
            goto L1d
        L19:
            int r0 = r4.hashCode()
        L1d:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SubscriptionListItem(subscriptionId="
            r0.<init>(r1)
            java.lang.String r1 = r2.f19283a
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f19284b
            r0.append(r1)
            java.lang.String r1 = ", subtitle="
            r0.append(r1)
            java.lang.String r2 = r2.f19285c
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
