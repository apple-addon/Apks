package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.AppIntegrityManager$requestIntegrityToken$2", f = "AppIntegrityManager.kt", l = {42, 45}, m = "invokeSuspend")
public final class C4145e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super p020ai.q<? extends kotlin.Unit>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f51247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<java.lang.String> f51248c;

    public C4145e(kotlin.jvm.internal.F<java.lang.String> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.utils.C4145e> r2) {
            r0 = this;
            r0.f51248c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.utils.e r0 = new com.apple.android.music.utils.e
            kotlin.jvm.internal.F<java.lang.String> r1 = r1.f51248c
            r0.<init>(r1, r3)
            r0.f51247b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super p020ai.q<? extends kotlin.Unit>> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.utils.e r0 = (com.apple.android.music.utils.C4145e) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r7.f51246a
            r3 = 2
            if (r2 == 0) goto L29
            if (r2 == r0) goto L1d
            if (r2 != r3) goto L15
            java.lang.Object r7 = r7.f51247b
            kotlin.jvm.internal.F r7 = (kotlin.jvm.internal.F) r7
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> Le4
            goto Lcf
        L15:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1d:
            java.lang.Object r0 = r7.f51247b
            kotlin.jvm.internal.F r0 = (kotlin.jvm.internal.F) r0
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> Le4
            r6 = r0
            r0 = r8
            r8 = r6
            goto Lab
        L29:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f51247b
            Nj.G r8 = (Nj.G) r8
            kotlin.jvm.internal.F<java.lang.String> r8 = r7.f51248c
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Throwable -> Le4
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Throwable -> Le4
            java.lang.Class<Mf.e> r4 = Mf.e.class
            monitor-enter(r4)     // Catch: java.lang.Throwable -> Le4
            Mf.c r5 = Mf.e.f12487b     // Catch: java.lang.Throwable -> L4e
            if (r5 != 0) goto L51
            android.content.Context r5 = r2.getApplicationContext()     // Catch: java.lang.Throwable -> L4e
            if (r5 == 0) goto L46
            r2 = r5
        L46:
            Mf.c r5 = new Mf.c     // Catch: java.lang.Throwable -> L4e
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L4e
            Mf.e.f12487b = r5     // Catch: java.lang.Throwable -> L4e
            goto L51
        L4e:
            r7 = move-exception
            goto Le2
        L51:
            Mf.c r2 = Mf.e.f12487b     // Catch: java.lang.Throwable -> L4e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le4
            java.lang.Object r2 = r2.f12486a     // Catch: java.lang.Throwable -> Le4
            Rf.p r2 = (Rf.p) r2     // Catch: java.lang.Throwable -> Le4
            java.lang.Object r2 = r2.o()     // Catch: java.lang.Throwable -> Le4
            Mf.b r2 = (Mf.b) r2     // Catch: java.lang.Throwable -> Le4
            java.lang.String r4 = "createStandard(...)"
            kotlin.jvm.internal.l.f(r2, r4)     // Catch: java.lang.Throwable -> Le4
            byte r4 = (byte) r3     // Catch: java.lang.Throwable -> Le4
            java.lang.String r5 = com.apple.android.music.utils.G.f51104a     // Catch: java.lang.Throwable -> Le4
            r4 = r4 | r0
            byte r4 = (byte) r4     // Catch: java.lang.Throwable -> Le4
            r5 = 3
            if (r4 == r5) goto L92
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Le4
            r7.<init>()     // Catch: java.lang.Throwable -> Le4
            r8 = r4 & 1
            if (r8 != 0) goto L79
            java.lang.String r8 = " cloudProjectNumber"
            r7.append(r8)     // Catch: java.lang.Throwable -> Le4
        L79:
            r8 = r4 & 2
            if (r8 != 0) goto L82
            java.lang.String r8 = " webViewRequestMode"
            r7.append(r8)     // Catch: java.lang.Throwable -> Le4
        L82:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Le4
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> Le4
            java.lang.String r0 = "Missing required properties:"
            java.lang.String r7 = r0.concat(r7)     // Catch: java.lang.Throwable -> Le4
            r8.<init>(r7)     // Catch: java.lang.Throwable -> Le4
            throw r8     // Catch: java.lang.Throwable -> Le4
        L92:
            Mf.u r4 = new Mf.u     // Catch: java.lang.Throwable -> Le4
            r4.<init>()     // Catch: java.lang.Throwable -> Le4
            Ve.k r2 = r2.a(r4)     // Catch: java.lang.Throwable -> Le4
            java.lang.String r4 = "prepareIntegrityToken(...)"
            kotlin.jvm.internal.l.f(r2, r4)     // Catch: java.lang.Throwable -> Le4
            r7.f51247b = r8     // Catch: java.lang.Throwable -> Le4
            r7.f51246a = r0     // Catch: java.lang.Throwable -> Le4
            java.lang.Object r0 = Ji.e.e(r2, r7)     // Catch: java.lang.Throwable -> Le4
            if (r0 != r1) goto Lab
            goto Lcb
        Lab:
            Mf.b$c r0 = (Mf.b.c) r0     // Catch: java.lang.Throwable -> Le4
            int r2 = Rf.m.f18281c     // Catch: java.lang.Throwable -> Le4
            Rf.o r2 = Rf.o.f18286g     // Catch: java.lang.Throwable -> Le4
            if (r2 == 0) goto Lda
            Mf.v r4 = new Mf.v     // Catch: java.lang.Throwable -> Le4
            r4.<init>(r2)     // Catch: java.lang.Throwable -> Le4
            Ve.F r0 = r0.a(r4)     // Catch: java.lang.Throwable -> Le4
            java.lang.String r2 = "request(...)"
            kotlin.jvm.internal.l.f(r0, r2)     // Catch: java.lang.Throwable -> Le4
            r7.f51247b = r8     // Catch: java.lang.Throwable -> Le4
            r7.f51246a = r3     // Catch: java.lang.Throwable -> Le4
            java.lang.Object r7 = Ji.e.e(r0, r7)     // Catch: java.lang.Throwable -> Le4
            if (r7 != r1) goto Lcc
        Lcb:
            return r1
        Lcc:
            r6 = r8
            r8 = r7
            r7 = r6
        Lcf:
            Mf.b$b r8 = (Mf.b.AbstractC0119b) r8     // Catch: java.lang.Throwable -> Le4
            java.lang.String r8 = r8.a()     // Catch: java.lang.Throwable -> Le4
            r7.f62969a = r8     // Catch: java.lang.Throwable -> Le4
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Le4
            goto Le9
        Lda:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> Le4
            java.lang.String r8 = "Null verdictOptOut"
            r7.<init>(r8)     // Catch: java.lang.Throwable -> Le4
            throw r7     // Catch: java.lang.Throwable -> Le4
        Le2:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4e
            throw r7     // Catch: java.lang.Throwable -> Le4
        Le4:
            r7 = move-exception
            ai.q$a r7 = p020ai.r.a(r7)
        Le9:
            java.lang.Throwable r8 = p020ai.q.a(r7)
            if (r8 == 0) goto Lf5
            boolean r0 = r8 instanceof java.util.concurrent.CancellationException
            if (r0 != 0) goto Lf4
            goto Lf5
        Lf4:
            throw r8
        Lf5:
            ai.q r8 = new ai.q
            r8.<init>(r7)
            return r8
    }
}
