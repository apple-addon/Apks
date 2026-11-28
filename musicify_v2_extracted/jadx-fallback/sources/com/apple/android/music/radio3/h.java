package com.apple.android.music.radio3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.radio3.RadioViewModel$RadioRemoteDataSource$fetchRadioGroupResponse$1", f = "RadioViewModel.kt", l = {254, 255, 260}, m = "invokeSuspend")
public final class h extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f48333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.radio3.RadioViewModel.b f48334c;

    public h(com.apple.android.music.radio3.RadioViewModel.b r1, kotlin.coroutines.Continuation<? super com.apple.android.music.radio3.h> r2) {
            r0 = this;
            r0.f48334c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.radio3.h r0 = new com.apple.android.music.radio3.h
            com.apple.android.music.radio3.RadioViewModel$b r1 = r1.f48334c
            r0.<init>(r1, r3)
            r0.f48333b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.radio3.h r0 = (com.apple.android.music.radio3.h) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f48332a
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2b
            if (r1 == r4) goto L23
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            p020ai.r.b(r8)
            goto L73
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1b:
            java.lang.Object r1 = r7.f48333b
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            goto L73
        L23:
            java.lang.Object r1 = r7.f48333b
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            goto L5a
        L2b:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f48333b
            r1 = r8
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r8 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            r8.<init>()     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r5 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.EDITORIAL_GROUPING     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            java.lang.String r6 = "radio"
            r8.withGroup(r5, r6)     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r5 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            com.apple.android.music.mediaapi.repository.MediaApiRepository r5 = r5.getInstance()     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r8 = r8.build()     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            com.apple.android.music.radio3.RadioViewModel$b r6 = r7.f48334c     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            java.util.HashMap r6 = com.apple.android.music.radio3.RadioViewModel.b.a(r6)     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            r7.f48333b = r1     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            r7.f48332a = r4     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            java.lang.Object r8 = r5.getGroupResponse(r8, r6, r7)     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            if (r8 != r0) goto L5a
            goto L72
        L5a:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            r7.f48333b = r1     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            r7.f48332a = r3     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            java.lang.Object r7 = r1.emit(r8, r7)     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            if (r7 != r0) goto L73
            goto L72
        L67:
            r8 = 0
            r7.f48333b = r8
            r7.f48332a = r2
            java.lang.Object r7 = r1.emit(r8, r7)
            if (r7 != r0) goto L73
        L72:
            return r0
        L73:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L76:
            r7 = move-exception
            throw r7
    }
}
