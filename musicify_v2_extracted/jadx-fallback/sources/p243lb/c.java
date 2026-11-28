package p243lb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.api.StoreApi$getBagDeferred$1", f = "StoreApi.kt", l = {270}, m = "invokeSuspend")
public final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.Bag>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p243lb.b f64316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ lb.b.a f64317c;

    public c(p243lb.b r1, lb.b.a r2, kotlin.coroutines.Continuation<? super p243lb.c> r3) {
            r0 = this;
            r0.f64316b = r1
            r0.f64317c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            lb.c r2 = new lb.c
            lb.b r0 = r1.f64316b
            lb.b$a r1 = r1.f64317c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.Bag> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            lb.c r0 = (p243lb.c) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f64315a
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
            r3.f64315a = r2
            lb.b r4 = r3.f64316b
            lb.b$a r1 = r3.f64317c
            r2 = 2
            java.lang.Object r3 = p243lb.b.b(r4, r1, r3, r2)
            if (r3 != r0) goto L26
            return r0
        L26:
            return r3
    }
}
