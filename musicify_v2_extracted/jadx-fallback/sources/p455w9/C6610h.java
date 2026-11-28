package p455w9;

/* JADX INFO: renamed from: w9.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$canUserJoinPlaylist$2", f = "MediaApiImpl.kt", l = {529, 530, 526}, m = "invokeSuspend")
public final class C6610h extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.Map f81401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p495y9.i f81402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Long f81403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f81404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f81405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f81406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81407g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f81408h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81409j;

    public C6610h(java.lang.String r1, p455w9.Q r2, java.lang.String r3, kotlin.coroutines.Continuation<? super p455w9.C6610h> r4) {
            r0 = this;
            r0.f81407g = r1
            r0.f81408h = r2
            r0.f81409j = r3
            r1 = 1
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            w9.h r0 = new w9.h
            w9.Q r1 = r3.f81408h
            java.lang.String r2 = r3.f81409j
            java.lang.String r3 = r3.f81407g
            r0.<init>(r3, r1, r2, r4)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.h r0 = (p455w9.C6610h) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r13.f81406f
            r1 = 3
            r2 = 2
            r3 = 1
            w9.Q r4 = r13.f81408h
            r5 = 0
            if (r0 == 0) goto L44
            if (r0 == r3) goto L34
            if (r0 == r2) goto L20
            if (r0 != r1) goto L18
            p020ai.r.b(r14)
            r0 = r14
            goto Lb6
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            java.lang.String r0 = r13.f81405e
            java.lang.String r2 = r13.f81404d
            java.lang.Long r3 = r13.f81403c
            y9.i r4 = r13.f81402b
            java.util.Map r6 = r13.f81401a
            java.util.Map r6 = (java.util.Map) r6
            p020ai.r.b(r14)
            r11 = r3
            r3 = r0
            r0 = r2
            r2 = r14
            goto L99
        L34:
            java.lang.String r0 = r13.f81404d
            java.lang.Long r3 = r13.f81403c
            y9.i r6 = r13.f81402b
            java.util.Map r9 = r13.f81401a
            java.util.Map r9 = (java.util.Map) r9
            p020ai.r.b(r14)
            r11 = r3
            r3 = r14
            goto L7f
        L44:
            p020ai.r.b(r14)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.lang.String r6 = "extend"
            java.lang.String r9 = "joinedStatus"
            r0.put(r6, r9)
            java.lang.String r6 = "url"
            java.lang.String r9 = r13.f81407g
            r0.put(r6, r9)
            x9.P0 r6 = r4.f80942e
            if (r6 == 0) goto Lb9
            long r9 = p455w9.Q.v0()
            java.lang.Long r11 = new java.lang.Long
            r11.<init>(r9)
            java.lang.String r9 = r4.E0()
            r13.f81401a = r0
            r13.f81402b = r6
            r13.f81403c = r11
            r13.f81404d = r9
            r13.f81406f = r3
            java.lang.Object r3 = r4.w0(r13)
            if (r3 != r8) goto L7c
            goto Lb5
        L7c:
            r12 = r9
            r9 = r0
            r0 = r12
        L7f:
            java.lang.String r3 = (java.lang.String) r3
            r10 = r9
            java.util.Map r10 = (java.util.Map) r10
            r13.f81401a = r10
            r13.f81402b = r6
            r13.f81403c = r11
            r13.f81404d = r0
            r13.f81405e = r3
            r13.f81406f = r2
            java.lang.Object r2 = r4.f0(r13)
            if (r2 != r8) goto L97
            goto Lb5
        L97:
            r4 = r6
            r6 = r9
        L99:
            java.lang.String r2 = (java.lang.String) r2
            r13.f81401a = r5
            r13.f81402b = r5
            r13.f81403c = r5
            r13.f81404d = r5
            r13.f81405e = r5
            r13.f81406f = r1
            java.lang.String r5 = r13.f81409j
            r1 = r2
            r2 = r0
            r0 = r4
            r4 = r1
            r7 = r13
            r1 = r11
            java.lang.Object r0 = r0.p(r1, r2, r3, r4, r5, r6, r7)
            if (r0 != r8) goto Lb6
        Lb5:
            return r8
        Lb6:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            return r0
        Lb9:
            return r5
    }
}
