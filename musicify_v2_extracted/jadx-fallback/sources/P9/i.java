package P9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f15356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.storeapi.model.responses.SubscriptionStatus f15358c;

    public i(boolean r1, boolean r2, com.apple.android.music.storeapi.model.responses.SubscriptionStatus r3) {
            r0 = this;
            r0.<init>()
            r0.f15356a = r1
            r0.f15357b = r2
            r0.f15358c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof P9.i
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            P9.i r5 = (P9.i) r5
            boolean r1 = r5.f15356a
            boolean r3 = r4.f15356a
            if (r3 == r1) goto L13
            return r2
        L13:
            boolean r1 = r4.f15357b
            boolean r3 = r5.f15357b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r4 = r4.f15358c
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r5 = r5.f15358c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L25
            return r2
        L25:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f15356a
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f15357b
            int r0 = F9.j.b(r0, r1, r2)
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r3 = r3.f15358c
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SubscriptionStatusData(status="
            r0.<init>(r1)
            boolean r1 = r2.f15356a
            r0.append(r1)
            java.lang.String r1 = ", isStatusAltered="
            r0.append(r1)
            boolean r1 = r2.f15357b
            r0.append(r1)
            java.lang.String r1 = ", rawData="
            r0.append(r1)
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r2 = r2.f15358c
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
