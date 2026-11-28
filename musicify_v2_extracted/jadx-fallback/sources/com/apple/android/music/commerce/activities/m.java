package com.apple.android.music.commerce.activities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements Dh.e, Ve.InterfaceC2602e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.ContextWrapper f40010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40011b;

    public /* synthetic */ m(android.content.ContextWrapper r1, java.lang.Object r2) {
            r0 = this;
            r0.f40010a = r1
            r0.f40011b = r2
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r4) {
            r3 = this;
            com.apple.android.music.storeapi.modelprivate.Response r4 = (com.apple.android.music.storeapi.modelprivate.Response) r4
            int r0 = com.apple.android.music.commerce.activities.StoreBaseActivity.f39972n0
            android.content.ContextWrapper r0 = r3.f40010a
            com.apple.android.music.commerce.activities.StoreBaseActivity r0 = (com.apple.android.music.commerce.activities.StoreBaseActivity) r0
            r0.getClass()
            com.apple.android.music.storeapi.modelprivate.Headers r1 = r4.getHeaders()
            java.lang.String r2 = "content-type"
            java.lang.String r1 = r1.get(r2)
            if (r1 != 0) goto L21
            com.apple.android.music.storeapi.modelprivate.Headers r1 = r4.getHeaders()
            java.lang.String r2 = "Content-Type"
            java.lang.String r1 = r1.get(r2)
        L21:
            if (r1 == 0) goto L24
            goto L26
        L24:
            java.lang.String r1 = ""
        L26:
            java.lang.String r2 = "text/html"
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L4c
            com.apple.android.music.utils.J0 r1 = r0.f39973j0
            r1.getClass()
            java.util.HashMap r1 = com.apple.android.music.utils.J0.a(r4)
            r1.toString()
            com.apple.android.music.utils.J0 r1 = r0.f39973j0
            r1.getClass()
            java.util.HashMap r4 = com.apple.android.music.utils.J0.a(r4)
            r1 = 1
            java.lang.Object r3 = r3.f40011b
            java.lang.String r3 = (java.lang.String) r3
            r0.r0(r3, r1, r4)
            return
        L4c:
            java.lang.String r3 = r4.bodyAsString()
            if (r3 == 0) goto L69
            boolean r4 = r3.isEmpty()
            if (r4 != 0) goto L69
            lb.b r4 = D1.v.e()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r2 = 0
            p476xb.c.b(r4, r1, r3, r2)
            r3 = 0
            r0.o0(r3)
        L69:
            return
    }

    @Override // Ve.InterfaceC2602e
    public void b(Ve.k r2) {
            r1 = this;
            android.content.ContextWrapper r0 = r1.f40010a
            com.google.firebase.messaging.EnhancedIntentService r0 = (com.google.firebase.messaging.EnhancedIntentService) r0
            java.lang.Object r1 = r1.f40011b
            android.content.Intent r1 = (android.content.Intent) r1
            com.google.firebase.messaging.EnhancedIntentService.b(r0, r1, r2)
            return
    }
}
