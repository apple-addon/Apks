package p243lb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.api.StoreApi$signOut$2", f = "StoreApi.kt", l = {226}, m = "invokeSuspend")
public final class g extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.ErrorCode>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f64330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f64331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p243lb.b f64332c;

    public g(p243lb.b r1, kotlin.coroutines.Continuation<? super p243lb.g> r2) {
            r0 = this;
            r0.f64332c = r1
            r1 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
            r1 = this;
            lb.g r0 = new lb.g
            lb.b r1 = r1.f64332c
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.ErrorCode> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            lb.g r0 = (p243lb.g) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f64331b
            lb.b r2 = r6.f64332c
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 != r3) goto L11
            long r0 = r6.f64330a
            p020ai.r.b(r7)
            goto L3b
        L11:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L19:
            p020ai.r.b(r7)
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r7 = r2.a()
            long r4 = r7.dsid()
            jb.a r7 = r2.f64295b
            r6.f64330a = r4
            r6.f64331b = r3
            r7.getClass()
            jb.h r1 = new jb.h
            r3 = 0
            r1.<init>(r7, r3)
            java.lang.Object r7 = Pb.e.a(r1, r6)
            if (r7 != r0) goto L3a
            return r0
        L3a:
            r0 = r4
        L3b:
            r6 = r7
            com.apple.android.music.storeapi.model.ErrorCode r6 = (com.apple.android.music.storeapi.model.ErrorCode) r6
            com.apple.android.music.storeapi.model.Error r6 = r6.getValue()
            com.apple.android.music.storeapi.model.Error r3 = com.apple.android.music.storeapi.model.Error.Success
            if (r6 != r3) goto L5f
            r3 = 0
            int r6 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r6 == 0) goto L5f
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r6 = r2.i()     // Catch: java.lang.Exception -> L5f
            com.apple.android.music.storeapi.model.UserProfile r6 = r6.userProfile(r0)     // Catch: java.lang.Exception -> L5f
            if (r6 == 0) goto L5f
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r0 = r2.i()     // Catch: java.lang.Exception -> L5f
            r0.removeProfile(r6)     // Catch: java.lang.Exception -> L5f
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L5f
        L5f:
            return r7
    }
}
