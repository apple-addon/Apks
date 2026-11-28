package p243lb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.api.StoreApi$signIn$errorCode$1", f = "StoreApi.kt", l = {200}, m = "invokeSuspend")
public final class f extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.ErrorCode>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p243lb.b f64328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f64329c;

    public f(p243lb.b r1, boolean r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f64328b = r1
            r0.f64329c = r2
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            lb.f r0 = new lb.f
            boolean r1 = r2.f64329c
            lb.b r2 = r2.f64328b
            r0.<init>(r2, r1, r3)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.ErrorCode> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            lb.f r0 = (p243lb.f) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f64327a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            return r4
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            lb.b r4 = r3.f64328b
            jb.a r4 = r4.f64295b
            r3.f64327a = r2
            boolean r1 = r3.f64329c
            java.lang.Object r3 = r4.b(r1, r3)
            if (r3 != r0) goto L27
            return r0
        L27:
            return r3
    }
}
