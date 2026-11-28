package p455w9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$initializeIntelligencePlaylist$2", f = "MediaApiImpl.kt", l = {1454, 1451}, m = "invokeSuspend")
public final class C1 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.anthem.AnthemResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p474x9.C6791e f80638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f80639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f80640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f80641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f80642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jk.B f80643f;

    public C1(p455w9.Q r1, jk.B r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f80642e = r1
            r0.f80643f = r2
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            w9.C1 r0 = new w9.C1
            w9.Q r1 = r2.f80642e
            jk.B r2 = r2.f80643f
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.anthem.AnthemResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.C1 r0 = (p455w9.C1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            r14 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r14.f80641d
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L25
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            p020ai.r.b(r15)
            goto L66
        L11:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L19:
            java.lang.String r1 = r14.f80640c
            java.lang.Long r3 = r14.f80639b
            x9.e r5 = r14.f80638a
            p020ai.r.b(r15)
            r7 = r1
            r6 = r3
            goto L4c
        L25:
            p020ai.r.b(r15)
            w9.Q r15 = r14.f80642e
            x9.e r5 = r15.f80952p
            if (r5 == 0) goto L69
            long r6 = p455w9.Q.v0()
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r6)
            java.lang.String r6 = r15.E0()
            r14.f80638a = r5
            r14.f80639b = r1
            r14.f80640c = r6
            r14.f80641d = r3
            java.lang.Object r15 = r15.w0(r14)
            if (r15 != r0) goto L4a
            goto L65
        L4a:
            r7 = r6
            r6 = r1
        L4c:
            r8 = r15
            java.lang.String r8 = (java.lang.String) r8
            r14.f80638a = r4
            r14.f80639b = r4
            r14.f80640c = r4
            r14.f80641d = r2
            jk.B r11 = r14.f80643f
            r13 = 8080(0x1f90, float:1.1322E-41)
            java.lang.String r9 = "initialize"
            r10 = 0
            r12 = r14
            java.lang.Object r15 = y9.g.a.a(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r15 != r0) goto L66
        L65:
            return r0
        L66:
            com.apple.android.music.mediaapi.models.anthem.AnthemResponse r15 = (com.apple.android.music.mediaapi.models.anthem.AnthemResponse) r15
            return r15
        L69:
            return r4
    }
}
