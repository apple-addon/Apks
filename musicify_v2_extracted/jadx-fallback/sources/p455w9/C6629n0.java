package p455w9;

/* JADX INFO: renamed from: w9.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getMusicSDKAuthorizations$2", f = "MediaApiImpl.kt", l = {1431}, m = "invokeSuspend")
public final class C6629n0 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super S9.d>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f81555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f81556b;

    public C6629n0(p455w9.Q r1, kotlin.coroutines.Continuation<? super p455w9.C6629n0> r2) {
            r0 = this;
            r0.f81556b = r1
            r1 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
            r1 = this;
            w9.n0 r0 = new w9.n0
            w9.Q r1 = r1.f81556b
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super S9.d> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.n0 r0 = (p455w9.C6629n0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f81555a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)
            goto L34
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            w9.Q r7 = r6.f81556b
            x9.P0 r1 = r7.f80942e
            if (r1 == 0) goto L37
            long r3 = p455w9.Q.v0()
            java.lang.Long r5 = new java.lang.Long
            r5.<init>(r3)
            java.lang.String r7 = r7.E0()
            r6.f81555a = r2
            java.lang.Object r7 = r1.E(r5, r7, r6)
            if (r7 != r0) goto L34
            return r0
        L34:
            S9.d r7 = (S9.d) r7
            return r7
        L37:
            r6 = 0
            return r6
    }
}
