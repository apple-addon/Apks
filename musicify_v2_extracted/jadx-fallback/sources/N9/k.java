package N9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.handlers.SongDeepLinkHandler$handleSongUri$1", f = "SongDeepLinkHandler.kt", l = {53}, m = "invokeSuspend")
public final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f13350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ActivityC2871t f13351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.net.Uri f13352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f13353e;

    public k(java.lang.String r1, androidx.fragment.app.ActivityC2871t r2, android.net.Uri r3, android.os.Bundle r4, kotlin.coroutines.Continuation<? super N9.k> r5) {
            r0 = this;
            r0.f13350b = r1
            r0.f13351c = r2
            r0.f13352d = r3
            r0.f13353e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            N9.k r0 = new N9.k
            android.net.Uri r3 = r6.f13352d
            android.os.Bundle r4 = r6.f13353e
            java.lang.String r1 = r6.f13350b
            androidx.fragment.app.t r2 = r6.f13351c
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            N9.k r0 = (N9.k) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f13349a
            java.lang.String r2 = r7.f13350b
            androidx.fragment.app.t r3 = r7.f13351c
            r4 = 1
            if (r1 == 0) goto L19
            if (r1 != r4) goto L11
            p020ai.r.b(r8)
            goto L27
        L11:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L19:
            p020ai.r.b(r8)
            com.apple.android.music.navigation.deeplink.E r8 = com.apple.android.music.navigation.deeplink.E.f45573a
            r7.f13349a = r4
            java.lang.Object r8 = r8.a(r2, r3, r7)
            if (r8 != r0) goto L27
            return r0
        L27:
            com.apple.android.music.navigation.deeplink.E$a r8 = (com.apple.android.music.navigation.deeplink.E.a) r8
            androidx.lifecycle.D r0 = r3.f61764a
            androidx.lifecycle.u$b r0 = r0.f31431d
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.STARTED
            boolean r0 = r0.a(r1)
            if (r0 != 0) goto L3f
            N9.l r8 = N9.l.f13354a
            android.net.Uri r7 = r7.f13352d
            java.util.Objects.toString(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L3f:
            android.os.Bundle r7 = r7.f13353e
            if (r8 != 0) goto L60
            java.lang.String r8 = N9.l.f13355b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "handleSongUri: failed to resolve parent album for song "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = ", navigating without it"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            int r8 = android.util.Log.w(r8, r0)
            Nj.K.c(r8)
            goto L6e
        L60:
            java.lang.String r0 = r8.f45574a
            java.lang.String r1 = "adamId"
            r7.putString(r1, r0)
            java.lang.String r8 = r8.f45575b
            java.lang.String r0 = "url"
            r7.putString(r0, r8)
        L6e:
            com.apple.android.music.navigation.deeplink.b r0 = new com.apple.android.music.navigation.deeplink.b
            N9.l r8 = N9.l.f13354a
            r8.getClass()
            com.apple.android.music.navigation.deeplink.j r8 = N9.l.f13356c
            int r1 = r8.f45628c
            r4 = 0
            r5 = 0
            com.apple.android.music.common.z r3 = r8.f45629d
            r6 = 24
            r2 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            Pj.c r7 = M9.p.f12363f
            r7.e(r0)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
