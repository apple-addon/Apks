package p455w9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getAccessToken$2", f = "MediaApiImpl.kt", l = {1523}, m = "invokeSuspend")
public final class B extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super p222k9.a>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f80598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f80599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> f80600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f80601d;

    public B(java.lang.String r1, java.util.Map r2, kotlin.coroutines.Continuation r3, p455w9.Q r4) {
            r0 = this;
            r0.f80599b = r4
            r0.f80600c = r2
            r0.f80601d = r1
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            w9.B r0 = new w9.B
            java.util.Map<java.lang.String, java.lang.String> r1 = r3.f80600c
            java.lang.String r2 = r3.f80601d
            w9.Q r3 = r3.f80599b
            r0.<init>(r2, r1, r4, r3)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super p222k9.a> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.B r0 = (p455w9.B) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f80598a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L2b
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            w9.Q r4 = r3.f80599b
            I.k1 r4 = r4.f80951o
            if (r4 == 0) goto L2e
            r3.f80598a = r2
            java.util.Map<java.lang.String, java.lang.String> r1 = r3.f80600c
            java.lang.String r2 = r3.f80601d
            java.lang.Object r4 = r4.a(r3, r2, r1)
            if (r4 != r0) goto L2b
            return r0
        L2b:
            k9.a r4 = (p222k9.a) r4
            return r4
        L2e:
            r3 = 0
            return r3
    }
}
