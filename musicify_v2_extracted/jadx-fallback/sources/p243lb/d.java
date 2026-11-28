package p243lb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.api.StoreApi$getBagNoThrow$2", f = "StoreApi.kt", l = {143}, m = "invokeSuspend")
public final class d extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.Bag>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p243lb.b f64319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ lb.b.a f64320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jb.j.a f64321d;

    public d(p243lb.b r1, lb.b.a r2, jb.j.a r3, kotlin.coroutines.Continuation<? super p243lb.d> r4) {
            r0 = this;
            r0.f64319b = r1
            r0.f64320c = r2
            r0.f64321d = r3
            r1 = 1
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            lb.d r0 = new lb.d
            lb.b$a r1 = r3.f64320c
            jb.j$a r2 = r3.f64321d
            lb.b r3 = r3.f64319b
            r0.<init>(r3, r1, r2, r4)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.Bag> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            lb.d r0 = (p243lb.d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f64318a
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
            r3.f64318a = r2
            lb.b r4 = r3.f64319b
            jb.j r4 = r4.f64294a
            lb.b$a r1 = r3.f64320c
            jb.j$a r2 = r3.f64321d
            java.lang.Object r3 = r4.a(r1, r2, r3)
            if (r3 != r0) goto L29
            return r0
        L29:
            return r3
    }
}
