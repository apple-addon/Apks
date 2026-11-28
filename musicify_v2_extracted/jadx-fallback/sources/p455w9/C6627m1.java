package p455w9;

/* JADX INFO: renamed from: w9.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getSocialProfile$apiCall$1", f = "MediaApiImpl.kt", l = {866, 866}, m = "invokeSuspend")
public final class C6627m1 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p474x9.Z1 f81540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f81541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f81542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f81543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f81544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f81547h;

    public C6627m1(p455w9.Q r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, kotlin.coroutines.Continuation<? super p455w9.C6627m1> r5) {
            r0 = this;
            r0.f81544e = r1
            r0.f81545f = r2
            r0.f81546g = r3
            r0.f81547h = r4
            r1 = 1
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r7) {
            r6 = this;
            w9.m1 r0 = new w9.m1
            java.lang.String r3 = r6.f81546g
            java.lang.String r4 = r6.f81547h
            w9.Q r1 = r6.f81544e
            java.lang.String r2 = r6.f81545f
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.m1 r0 = (p455w9.C6627m1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r13.f81543d
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L25
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            p020ai.r.b(r14)
            goto L65
        L11:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L19:
            java.lang.String r1 = r13.f81542c
            java.lang.Long r3 = r13.f81541b
            x9.Z1 r5 = r13.f81540a
            p020ai.r.b(r14)
            r7 = r1
            r6 = r3
            goto L4c
        L25:
            p020ai.r.b(r14)
            w9.Q r14 = r13.f81544e
            x9.Z1 r5 = r14.l
            if (r5 == 0) goto L68
            long r6 = p455w9.Q.v0()
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r6)
            java.lang.String r6 = r14.E0()
            r13.f81540a = r5
            r13.f81541b = r1
            r13.f81542c = r6
            r13.f81543d = r3
            java.lang.Object r14 = r14.w0(r13)
            if (r14 != r0) goto L4a
            goto L64
        L4a:
            r7 = r6
            r6 = r1
        L4c:
            r8 = r14
            java.lang.String r8 = (java.lang.String) r8
            r13.f81540a = r4
            r13.f81541b = r4
            r13.f81542c = r4
            r13.f81543d = r2
            java.lang.String r9 = r13.f81545f
            java.lang.String r10 = r13.f81546g
            java.lang.String r11 = r13.f81547h
            r12 = r13
            java.lang.Object r14 = r5.l(r6, r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto L65
        L64:
            return r0
        L65:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r14 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r14
            return r14
        L68:
            return r4
    }
}
