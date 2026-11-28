package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f47647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f47648c;

    public /* synthetic */ J(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f47646a = r2
            r0.f47647b = r1
            r0.f47648c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f47646a
            switch(r0) {
                case 0: goto L3f;
                case 1: goto L2c;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f47648c
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            if (r0 == 0) goto L10
            java.lang.Integer r0 = r0.getHttpStatusCode()
            goto L11
        L10:
            r0 = 0
        L11:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "approveFollowRequests rejected for "
            r1.<init>(r2)
            java.lang.Object r3 = r3.f47647b
            java.lang.String r3 = (java.lang.String) r3
            r1.append(r3)
            java.lang.String r3 = " httpStatusCode="
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = r1.toString()
            return r3
        L2c:
            java.lang.Object r0 = r3.f47647b
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            java.lang.Object r3 = r3.f47648c
            com.apple.android.music.ui.modal.V$b r3 = (com.apple.android.music.ui.modal.V.b) r3
            oi.a<kotlin.Unit> r3 = r3.f50802c
            r3.invoke()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L3f:
            java.lang.Object r0 = r3.f47647b
            com.apple.android.music.profiles.W$d r0 = (com.apple.android.music.profiles.W.d) r0
            com.apple.android.music.profiles.d0 r0 = r0.f47682c
            java.lang.String r0 = r0.f47714c
            if (r0 == 0) goto L52
            java.lang.Object r3 = r3.f47648c
            com.apple.android.music.profiles.D r3 = (com.apple.android.music.profiles.D) r3
            oi.l<java.lang.String, kotlin.Unit> r3 = r3.f47590d
            r3.invoke(r0)
        L52:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
