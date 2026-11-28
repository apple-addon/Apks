package p400tb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.operations.AMOperation$executeAndBlock$1", f = "AMOperation.kt", l = {156}, m = "invokeSuspend")
public final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p400tb.c f76209b;

    public d(p400tb.c r1, kotlin.coroutines.Continuation<? super p400tb.d> r2) {
            r0 = this;
            r0.f76209b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            tb.d r1 = new tb.d
            tb.c r0 = r0.f76209b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response>> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            tb.d r0 = (p400tb.d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f76208a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L26
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            r3.f76208a = r2
            tb.c r4 = r3.f76209b
            r4.getClass()
            java.lang.Object r4 = p400tb.c.a(r4, r3)
            if (r4 != r0) goto L26
            return r0
        L26:
            tb.f r4 = (p400tb.f) r4
            H1.n.i(r4)
            return r4
    }
}
