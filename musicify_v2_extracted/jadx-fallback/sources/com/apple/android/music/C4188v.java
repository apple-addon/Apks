package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AppleMusicApplication$Companion$initializeMediaApiRepository$1", f = "AppleMusicApplication.kt", l = {1774}, m = "invokeSuspend")
public final class C4188v extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p260m9.b f51497b;

    public C4188v(p260m9.b r1, kotlin.coroutines.Continuation<? super com.apple.android.music.C4188v> r2) {
            r0 = this;
            r0.f51497b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.v r1 = new com.apple.android.music.v
            m9.b r0 = r0.f51497b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.v r0 = (com.apple.android.music.C4188v) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f51496a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L2d
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            java.lang.String r5 = "JWT_MAP_ACCESS_TOKEN_TIME_STAMP"
            java.lang.String r1 = "key_private_client_id_timestamp_day"
            java.lang.String r3 = "JWT_MAP_AUTH_TOKEN_TIME_STAMP"
            java.lang.String[] r5 = new java.lang.String[]{r1, r3, r5}
            r4.f51496a = r2
            m9.b r1 = r4.f51497b
            java.lang.Object r4 = r1.k(r5, r4)
            if (r4 != r0) goto L2d
            return r0
        L2d:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
