package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C implements ke.h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.common.api.internal.BasePendingResult f65899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ve.l f65900b;

    public C(com.google.android.gms.common.api.internal.BasePendingResult r1, Ve.l r2, p221k8.V r3) {
            r0 = this;
            r0.<init>()
            r0.f65899a = r1
            r0.f65900b = r2
            return
    }

    @Override // ke.h.a
    public final void a(com.google.android.gms.common.api.Status r5) {
            r4 = this;
            boolean r0 = r5.a0()
            if (r0 == 0) goto L3b
            com.google.android.gms.common.api.internal.BasePendingResult r5 = r4.f65899a
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            boolean r1 = r5.f52840i
            r1 = r1 ^ 1
            java.lang.String r2 = "Result has already been consumed."
            p283ne.C5538m.j(r2, r1)
            java.util.concurrent.CountDownLatch r1 = r5.f52834c     // Catch: java.lang.InterruptedException -> L23
            r2 = 0
            boolean r0 = r1.await(r2, r0)     // Catch: java.lang.InterruptedException -> L23
            if (r0 != 0) goto L28
            com.google.android.gms.common.api.Status r0 = com.google.android.gms.common.api.Status.f52825h     // Catch: java.lang.InterruptedException -> L23
            r5.e(r0)     // Catch: java.lang.InterruptedException -> L23
            goto L28
        L23:
            com.google.android.gms.common.api.Status r0 = com.google.android.gms.common.api.Status.f52823f
            r5.e(r0)
        L28:
            boolean r0 = r5.f()
            java.lang.String r1 = "Result is not ready."
            p283ne.C5538m.j(r1, r0)
            r5.i()
            Ve.l r4 = r4.f65900b
            r5 = 0
            r4.b(r5)
            return
        L3b:
            Ve.l r4 = r4.f65900b
            ke.b r5 = O2.j.g(r5)
            r4.a(r5)
            return
    }
}
