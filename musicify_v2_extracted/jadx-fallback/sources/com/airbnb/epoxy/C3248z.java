package com.airbnb.epoxy;

/* JADX INFO: renamed from: com.airbnb.epoxy.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3248z implements com.airbnb.epoxy.A.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.epoxy.A f37601a;

    public C3248z(com.airbnb.epoxy.A r1) {
            r0 = this;
            r0.<init>()
            r0.f37601a = r1
            return
    }

    @Override // com.airbnb.epoxy.A.b
    public final void a(com.airbnb.epoxy.AbstractC3245w r5, com.airbnb.epoxy.J r6, int r7) {
            r4 = this;
            com.airbnb.epoxy.A.J(r6, r5)
            com.airbnb.epoxy.A r4 = r4.f37601a
            java.util.ArrayList r4 = r4.f37362k
            int r0 = r4.size()
            if (r7 >= r0) goto L21
            java.lang.Object r4 = r4.get(r7)
            com.airbnb.epoxy.w r4 = (com.airbnb.epoxy.AbstractC3245w) r4
            long r0 = r4.f37592a
            long r2 = r5.f37592a
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L21
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r6.t(r5, r4, r0, r7)
            return
        L21:
            r4 = 0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r6.t(r5, r4, r0, r7)
            return
    }
}
