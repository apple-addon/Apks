package com.airbnb.epoxy;

/* JADX INFO: renamed from: com.airbnb.epoxy.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3237n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.airbnb.epoxy.AbstractC3245w<?> f37504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.C1112u<com.airbnb.epoxy.AbstractC3245w<?>> f37505b;

    public C3237n() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C3237n(com.airbnb.epoxy.AbstractC3245w<?> r5) {
            r4 = this;
            java.util.List r5 = java.util.Collections.singletonList(r5)
            r4.<init>()
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L43
            int r0 = r5.size()
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L21
            r0 = 0
            java.lang.Object r5 = r5.get(r0)
            com.airbnb.epoxy.w r5 = (com.airbnb.epoxy.AbstractC3245w) r5
            r4.f37504a = r5
            r4.f37505b = r2
            return
        L21:
            r4.f37504a = r2
            F.u r1 = new F.u
            r1.<init>(r0)
            r4.f37505b = r1
            java.util.Iterator r5 = r5.iterator()
        L2e:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r0 = r5.next()
            com.airbnb.epoxy.w r0 = (com.airbnb.epoxy.AbstractC3245w) r0
            F.u<com.airbnb.epoxy.w<?>> r1 = r4.f37505b
            long r2 = r0.f37592a
            r1.i(r2, r0)
            goto L2e
        L42:
            return
        L43:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Models must not be empty"
            r4.<init>(r5)
            throw r4
    }
}
