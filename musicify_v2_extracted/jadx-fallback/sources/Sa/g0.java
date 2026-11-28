package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<Sa.e0> f19292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Sa.d0 f19293c;

    public g0() {
            r2 = this;
            r0 = 7
            r1 = 0
            r2.<init>(r1, r1, r0)
            return
    }

    public /* synthetic */ g0(java.util.ArrayList r3, Sa.d0 r4, int r5) {
            r2 = this;
            r0 = r5 & 1
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            r1 = r5 & 2
            if (r1 == 0) goto Ld
            bi.x r3 = p042bi.x.f36258a
        Ld:
            r5 = r5 & 4
            if (r5 == 0) goto L12
            r4 = 0
        L12:
            r2.<init>(r0, r3, r4)
            return
    }

    public g0(boolean r2, java.util.List<Sa.e0> r3, Sa.d0 r4) {
            r1 = this;
            java.lang.String r0 = "subscriptions"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f19291a = r2
            r1.f19292b = r3
            r1.f19293c = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Sa.g0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Sa.g0 r5 = (Sa.g0) r5
            boolean r1 = r5.f19291a
            boolean r3 = r4.f19291a
            if (r3 == r1) goto L13
            return r2
        L13:
            java.util.List<Sa.e0> r1 = r4.f19292b
            java.util.List<Sa.e0> r3 = r5.f19292b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            Sa.d0 r4 = r4.f19293c
            Sa.d0 r5 = r5.f19293c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L29
            return r2
        L29:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f19291a
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            java.util.List<Sa.e0> r2 = r3.f19292b
            int r0 = F9.i.d(r0, r1, r2)
            Sa.d0 r3 = r3.f19293c
            if (r3 != 0) goto L15
            r3 = 0
            goto L19
        L15:
            int r3 = r3.hashCode()
        L19:
            int r0 = r0 + r3
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SubscriptionScreenState(isLoading="
            r0.<init>(r1)
            boolean r1 = r2.f19291a
            r0.append(r1)
            java.lang.String r1 = ", subscriptions="
            r0.append(r1)
            java.util.List<Sa.e0> r1 = r2.f19292b
            r0.append(r1)
            java.lang.String r1 = ", details="
            r0.append(r1)
            Sa.d0 r2 = r2.f19293c
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
