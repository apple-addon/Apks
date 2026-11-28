package p455w9;

/* JADX INFO: renamed from: w9.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getUnsubscribedUpsellMarketingItems$apiCall$1", f = "MediaApiImpl.kt", l = {1315, 1328, 1326, 1336, 1333}, m = "invokeSuspend")
public final class C6662y1 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f81826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p474x9.P0 f81827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object f81828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f81829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f81830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f81831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.util.LinkedHashMap f81832g;

    public C6662y1(p455w9.Q r1, java.util.LinkedHashMap r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f81831f = r1
            r0.f81832g = r2
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            w9.y1 r0 = new w9.y1
            java.util.LinkedHashMap r1 = r2.f81832g
            w9.Q r2 = r2.f81831f
            r0.<init>(r2, r1, r3)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.y1 r0 = (p455w9.C6662y1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            r14 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r14.f81830e
            java.util.LinkedHashMap r6 = r14.f81832g
            r2 = 0
            r3 = 5
            r4 = 4
            r5 = 3
            r7 = 1
            r8 = 2
            w9.Q r9 = r14.f81831f
            r10 = 0
            if (r1 == 0) goto L57
            if (r1 == r7) goto L50
            if (r1 == r8) goto L3f
            if (r1 == r5) goto L3a
            if (r1 == r4) goto L28
            if (r1 != r3) goto L20
            p020ai.r.b(r15)
            goto L16a
        L20:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L28:
            java.lang.String r1 = r14.f81829d
            java.lang.Object r2 = r14.f81828c
            java.lang.Long r2 = (java.lang.Long) r2
            x9.P0 r4 = r14.f81827b
            java.lang.String r5 = r14.f81826a
            p020ai.r.b(r15)
            r7 = r14
            r14 = r4
        L37:
            r4 = r1
            goto L151
        L3a:
            p020ai.r.b(r15)
            goto L125
        L3f:
            java.lang.Object r1 = r14.f81828c
            java.lang.String r1 = (java.lang.String) r1
            x9.P0 r2 = r14.f81827b
            java.lang.String r3 = r14.f81826a
            p020ai.r.b(r15)
            r13 = r3
            r3 = r1
            r1 = r5
            r5 = r13
            goto L112
        L50:
            java.lang.String r1 = r14.f81826a
            p020ai.r.b(r15)
            goto Lcc
        L57:
            p020ai.r.b(r15)
            lb.b r15 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r15 = r15.d()
            com.apple.android.music.storeapi.model.BagConfig r15 = r15.lastBagConfig()
            if (r15 == 0) goto L6e
            java.lang.String r15 = r15.getUnsubscribedUpsellMarketingBaseUrl()
            if (r15 != 0) goto L70
        L6e:
            java.lang.String r15 = "amp-api.music.apple.com"
        L70:
            android.net.Uri$Builder r1 = new android.net.Uri$Builder
            r1.<init>()
            java.lang.String r11 = "https"
            android.net.Uri$Builder r1 = r1.scheme(r11)
            android.net.Uri$Builder r15 = r1.authority(r15)
            android.net.Uri r15 = r15.build()
            java.lang.String r15 = r15.toString()
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.l.f(r15, r1)
            android.net.Uri r15 = android.net.Uri.parse(r15)
            android.net.Uri$Builder r15 = r15.buildUpon()
            java.lang.String r11 = "buildUpon(...)"
            kotlin.jvm.internal.l.f(r15, r11)
            com.apple.android.music.storeapi.model.BagConfig r11 = H.C1151a.b()
            if (r11 == 0) goto La4
            java.lang.String r11 = r11.getUnsubscribedUpsellMarketingUrl()
            goto La5
        La4:
            r11 = r10
        La5:
            if (r11 == 0) goto Lb6
            java.lang.String r12 = "/"
            boolean r12 = Gj.w.E(r11, r12, r2)
            if (r12 == 0) goto Lb3
            java.lang.String r11 = Gj.B.m0(r7, r11)
        Lb3:
            r15.appendEncodedPath(r11)
        Lb6:
            java.lang.String r15 = r15.toString()
            kotlin.jvm.internal.l.f(r15, r1)
            r14.f81826a = r15
            r14.f81830e = r7
            java.lang.Object r1 = r9.f0(r14)
            if (r1 != r0) goto Lc9
            goto L169
        Lc9:
            r13 = r1
            r1 = r15
            r15 = r13
        Lcc:
            java.lang.String r15 = (java.lang.String) r15
            if (r15 == 0) goto Ldd
            java.lang.String r7 = "{cc}"
            boolean r2 = Gj.A.F(r1, r7, r2)
            if (r2 == 0) goto Ldd
            java.lang.String r15 = Gj.w.B(r1, r7, r15)
            goto Lde
        Ldd:
            r15 = r1
        Lde:
            int r1 = r15.length()
            if (r1 != 0) goto Le6
            goto L16d
        Le6:
            gk.r r1 = p455w9.Q.f80937x
            r9.getClass()
            long r1 = p455w9.Q.v0()
            r11 = 0
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 != 0) goto L128
            x9.P0 r2 = r9.f80942e
            if (r2 == 0) goto L16d
            java.lang.String r1 = r9.E0()
            r14.f81826a = r15
            r14.f81827b = r2
            r14.f81828c = r1
            r14.f81830e = r8
            java.lang.Object r3 = r9.w0(r14)
            if (r3 != r0) goto L10d
            goto L169
        L10d:
            r13 = r5
            r5 = r15
            r15 = r3
            r3 = r1
            r1 = r13
        L112:
            r4 = r15
            java.lang.String r4 = (java.lang.String) r4
            r14.f81826a = r10
            r14.f81827b = r10
            r14.f81828c = r10
            r14.f81830e = r1
            r7 = r14
            java.lang.Object r15 = r2.c(r3, r4, r5, r6, r7)
            if (r15 != r0) goto L125
            goto L169
        L125:
            com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse r15 = (com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse) r15
            return r15
        L128:
            r7 = r14
            x9.P0 r14 = r9.f80942e
            if (r14 == 0) goto L16d
            long r1 = p455w9.Q.v0()
            java.lang.Long r5 = new java.lang.Long
            r5.<init>(r1)
            java.lang.String r1 = r9.E0()
            r7.f81826a = r15
            r7.f81827b = r14
            r7.f81828c = r5
            r7.f81829d = r1
            r7.f81830e = r4
            java.lang.Object r2 = r9.w0(r7)
            if (r2 != r0) goto L14b
            goto L169
        L14b:
            r4 = r5
            r5 = r15
            r15 = r2
            r2 = r4
            goto L37
        L151:
            java.lang.String r15 = (java.lang.String) r15
            r7.f81826a = r10
            r7.f81827b = r10
            r7.f81828c = r10
            r7.f81829d = r10
            r7.f81830e = r3
            r3 = r2
            r8 = r7
            r2 = r14
            r7 = r6
            r6 = r5
            r5 = r15
            java.lang.Object r15 = r2.l(r3, r4, r5, r6, r7, r8)
            if (r15 != r0) goto L16a
        L169:
            return r0
        L16a:
            com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse r15 = (com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse) r15
            return r15
        L16d:
            return r10
    }
}
