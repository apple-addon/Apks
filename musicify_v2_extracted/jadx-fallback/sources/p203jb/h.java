package p203jb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.AuthenticationCoordinator$signOut$2", f = "AuthenticationCoordinator.kt", l = {103}, m = "invokeSuspend")
public final class h extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.ErrorCode>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p203jb.a f61049b;

    public h(p203jb.a r1, kotlin.coroutines.Continuation<? super p203jb.h> r2) {
            r0 = this;
            r0.f61049b = r1
            r1 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
            r1 = this;
            jb.h r0 = new jb.h
            jb.a r1 = r1.f61049b
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.ErrorCode> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            jb.h r0 = (p203jb.h) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f61048a
            r2 = 1
            jb.a r3 = r10.f61049b
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            p020ai.r.b(r11)
            goto L2b
        Lf:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L17:
            p020ai.r.b(r11)
            java.lang.String r11 = r3.f61007a
            long r4 = J3.F.b()
            com.apple.android.music.storeapi.modelprivate.PrivateStoreApi$Companion r11 = com.apple.android.music.storeapi.modelprivate.PrivateStoreApi.Companion
            r10.f61048a = r2
            java.lang.Object r11 = Hb.x.a(r4, r10)
            if (r11 != r0) goto L2b
            return r0
        L2b:
            com.apple.android.music.storeapi.model.responses.SignOutStatus r11 = (com.apple.android.music.storeapi.model.responses.SignOutStatus) r11
            java.lang.Integer r10 = r11.getStatus()
            if (r10 != 0) goto L34
            goto L3a
        L34:
            int r10 = r10.intValue()
            if (r10 == 0) goto L57
        L3a:
            com.apple.android.music.storeapi.model.ErrorCode r4 = new com.apple.android.music.storeapi.model.ErrorCode
            com.apple.android.music.storeapi.model.Error r5 = com.apple.android.music.storeapi.model.Error.HttpRequestFailed
            java.lang.Integer r10 = r11.getStatus()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "Failed to sign out. Protocol status: "
            r11.<init>(r0)
            r11.append(r10)
            java.lang.String r6 = r11.toString()
            r9 = 0
            r7 = 0
            r8 = 4
            r4.<init>(r5, r6, r7, r8, r9)
            return r4
        L57:
            java.lang.String r10 = r3.f61007a
            lb.b r10 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r10 = r10.a()
            com.apple.android.music.storeapi.model.Account r10 = r10.activeAccount()
            if (r10 == 0) goto Lcb
            lb.b r11 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r11 = r11.i()
            long r0 = r10.getDsid()
            com.apple.android.music.storeapi.model.UserProfile r11 = r11.userProfile(r0)
            if (r11 == 0) goto L84
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r0 = r0.i()
            r0.removeProfile(r11)
        L84:
            lb.b r11 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r11 = r11.a()
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            long r0 = r0.dsid()
            r11.setSignedOutDsid(r0)
            lb.b r11 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r11 = r11.f()
            r10.clearxToken(r11)
            lb.b r11 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r11 = r11.a()
            r11.removeAccount(r10)
            lb.b r11 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r11 = r11.e()
            long r0 = r10.getDsid()
            r11.clear(r0)
            lb.b r10 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface r10 = r10.g()
            r10.clear()
        Lcb:
            lb.b r10 = D1.v.e()     // Catch: java.lang.Exception -> Lf0
            lb.b$b r10 = r10.h()     // Catch: java.lang.Exception -> Lf0
            com.apple.android.music.foothill.impl.a r10 = r10.f64312c     // Catch: java.lang.Exception -> Lf0
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r11 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a     // Catch: java.lang.Exception -> Lf0
            r11.getClass()     // Catch: java.lang.Exception -> Lf0
            long r0 = com.apple.android.music.foothill.javanative.ADIInterface.f43118f     // Catch: java.lang.Exception -> Lf0
            r10.c(r0)     // Catch: java.lang.Exception -> Lf0
            lb.b r10 = D1.v.e()     // Catch: java.lang.Exception -> Lf0
            lb.b$b r10 = r10.h()     // Catch: java.lang.Exception -> Lf0
            com.apple.android.music.foothill.impl.a r10 = r10.f64312c     // Catch: java.lang.Exception -> Lf0
            long r0 = com.apple.android.music.foothill.javanative.ADIInterface.f43119g     // Catch: java.lang.Exception -> Lf0
            r10.c(r0)     // Catch: java.lang.Exception -> Lf0
            kotlin.Unit r10 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> Lf0
        Lf0:
            lb.b r10 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r10 = r10.a()
            r10.clearActive()
            com.apple.android.music.storeapi.model.ErrorCode r0 = new com.apple.android.music.storeapi.model.ErrorCode
            com.apple.android.music.storeapi.model.Error r1 = com.apple.android.music.storeapi.model.Error.Success
            r2 = 0
            r3 = 0
            r4 = 6
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }
}
