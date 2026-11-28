package p455w9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getPlaylistIdeas$2", f = "MediaApiImpl.kt", l = {1441, 1438}, m = "invokeSuspend")
public final class D0 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.anthem.AnthemResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p474x9.C6791e f80651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f80652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f80653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f80654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f80655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> f80656f;

    public D0(p455w9.Q r1, java.util.Map<java.lang.String, java.lang.String> r2, kotlin.coroutines.Continuation<? super p455w9.D0> r3) {
            r0 = this;
            r0.f80655e = r1
            r0.f80656f = r2
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            w9.D0 r0 = new w9.D0
            w9.Q r1 = r2.f80655e
            java.util.Map<java.lang.String, java.lang.String> r2 = r2.f80656f
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.anthem.AnthemResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.D0 r0 = (p455w9.D0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r12.f80654d
            r1 = 2
            r2 = 1
            r3 = 0
            w9.Q r4 = r12.f80655e
            if (r0 == 0) goto L2a
            if (r0 == r2) goto L1d
            if (r0 != r1) goto L15
            p020ai.r.b(r13)
            r0 = r13
            goto L7b
        L15:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1d:
            java.lang.String r0 = r12.f80653c
            java.lang.Long r2 = r12.f80652b
            x9.e r5 = r12.f80651a
            p020ai.r.b(r13)
            r6 = r5
            r5 = r2
            r2 = r13
            goto L51
        L2a:
            p020ai.r.b(r13)
            x9.e r5 = r4.f80952p
            if (r5 == 0) goto L7e
            long r6 = p455w9.Q.v0()
            java.lang.Long r0 = new java.lang.Long
            r0.<init>(r6)
            java.lang.String r6 = r4.E0()
            r12.f80651a = r5
            r12.f80652b = r0
            r12.f80653c = r6
            r12.f80654d = r2
            java.lang.Object r2 = r4.w0(r12)
            if (r2 != r9) goto L4d
            goto L7a
        L4d:
            r11 = r5
            r5 = r0
            r0 = r6
            r6 = r11
        L51:
            java.lang.String r2 = (java.lang.String) r2
            r7 = r4
            java.lang.String r4 = C9.G.f()
            gk.r r10 = p455w9.Q.f80937x
            r7.getClass()
            java.util.Map<java.lang.String, java.lang.String> r7 = r12.f80656f
            java.util.LinkedHashMap r7 = p455w9.Q.q0(r7)
            r12.f80651a = r3
            r12.f80652b = r3
            r12.f80653c = r3
            r12.f80654d = r1
            r1 = r5
            java.lang.String r5 = "android"
            r3 = r2
            r2 = r0
            r0 = r6
            java.lang.String r6 = "10"
            r8 = r12
            java.lang.Object r0 = r0.a(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r0 != r9) goto L7b
        L7a:
            return r9
        L7b:
            com.apple.android.music.mediaapi.models.anthem.AnthemResponse r0 = (com.apple.android.music.mediaapi.models.anthem.AnthemResponse) r0
            return r0
        L7e:
            return r3
    }
}
