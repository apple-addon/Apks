package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$receiveDeepLinks$1", f = "MusicContentFragment.kt", l = {608, 618}, m = "invokeSuspend")
public final class v extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Pj.j f41601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.navigation.deeplink.C3833b f41602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f41604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ android.view.View f41606f;

    public v(com.apple.android.music.common.fragment.MusicContentFragment r1, android.view.View r2, kotlin.coroutines.Continuation<? super com.apple.android.music.common.fragment.v> r3) {
            r0 = this;
            r0.f41605e = r1
            r0.f41606f = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.common.fragment.v r0 = new com.apple.android.music.common.fragment.v
            com.apple.android.music.common.fragment.MusicContentFragment r1 = r2.f41605e
            android.view.View r2 = r2.f41606f
            r0.<init>(r1, r2, r4)
            r0.f41604d = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.common.fragment.v r0 = (com.apple.android.music.common.fragment.v) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            r20 = this;
            r1 = r20
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r1.f41603c
            com.apple.android.music.common.fragment.MusicContentFragment r3 = r1.f41605e
            r4 = 2
            r5 = 1
            java.lang.String r6 = "MusicContentFragment"
            r7 = 0
            if (r0 == 0) goto L44
            if (r0 == r5) goto L36
            if (r0 != r4) goto L2e
            com.apple.android.music.navigation.deeplink.b r8 = r1.f41602b
            Pj.j r9 = r1.f41601a
            java.lang.Object r0 = r1.f41604d
            r10 = r0
            Nj.G r10 = (Nj.G) r10
            p020ai.r.b(r21)     // Catch: java.lang.Exception -> L26 java.util.concurrent.CancellationException -> L198
            r19 = r10
            r10 = r9
            r9 = r19
            goto Le2
        L26:
            r0 = move-exception
            r19 = r10
            r10 = r9
            r9 = r19
            goto L17c
        L2e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L36:
            Pj.j r0 = r1.f41601a
            java.lang.Object r8 = r1.f41604d
            Nj.G r8 = (Nj.G) r8
            p020ai.r.b(r21)
            r10 = r0
            r9 = r8
            r8 = r21
            goto L6c
        L44:
            p020ai.r.b(r21)
            java.lang.Object r0 = r1.f41604d
            Nj.G r0 = (Nj.G) r0
            M9.p r8 = M9.p.f12358a
            r8.getClass()
            Pj.c r8 = M9.p.f12363f
            r8.getClass()
            Pj.c$a r9 = new Pj.c$a
            r9.<init>(r8)
        L5a:
            r1.f41604d = r0
            r1.f41601a = r9
            r1.f41602b = r7
            r1.f41603c = r5
            java.lang.Object r8 = r9.a(r1)
            if (r8 != r2) goto L6a
            goto Le1
        L6a:
            r10 = r9
            r9 = r0
        L6c:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r0 = r8.booleanValue()
            if (r0 == 0) goto L19a
            java.lang.Object r0 = r10.next()
            r8 = r0
            com.apple.android.music.navigation.deeplink.b r8 = (com.apple.android.music.navigation.deeplink.C3833b) r8
            java.util.Objects.toString(r8)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            android.os.Bundle r0 = r8.f45602b     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            if (r0 == 0) goto L8c
            java.lang.String r11 = "intent_key_play_content_url"
            java.lang.String r0 = r0.getString(r11)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            goto L8d
        L89:
            r0 = move-exception
            goto L17c
        L8c:
            r0 = r7
        L8d:
            if (r0 == 0) goto Lc5
            lb.b r11 = D1.v.e()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r11 = r11.a()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            boolean r11 = r11.isLoggedIn()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            if (r11 != 0) goto La8
            Qb.a r11 = Qb.a.f15781a     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            r11.getClass()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            boolean r11 = Qb.a.k()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            if (r11 == 0) goto Lc5
        La8:
            androidx.lifecycle.d0 r11 = r3.f41437H     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            java.lang.Object r11 = r11.getValue()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            com.apple.android.music.radio3.RadioViewModel r11 = (com.apple.android.music.radio3.RadioViewModel) r11     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            boolean r11 = r11.shouldUseDirectPlay(r0)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            if (r11 == 0) goto Lc2
            android.content.Context r11 = r3.requireContext()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            java.lang.String r12 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r11, r12)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            com.apple.android.music.player.L0.J(r11, r0)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
        Lc2:
            r0 = r9
            r9 = r10
            goto L5a
        Lc5:
            r1.f41604d = r9     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            r1.f41601a = r10     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            r1.f41602b = r8     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            r1.f41603c = r4     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            com.apple.android.music.common.fragment.q r0 = new com.apple.android.music.common.fragment.q     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            r0.<init>(r3, r7)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            r11 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r0 = Nj.S0.b(r11, r0, r1)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            fi.a r11 = p129fi.a.COROUTINE_SUSPENDED     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            if (r0 != r11) goto Ldd
            goto Ldf
        Ldd:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
        Ldf:
            if (r0 != r2) goto Le2
        Le1:
            return r2
        Le2:
            com.apple.android.music.common.z r0 = r8.f45603c     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            if (r0 == 0) goto Lee
            java.util.Objects.toString(r0)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            com.apple.android.music.common.z r0 = r8.f45603c     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            com.apple.android.music.common.fragment.MusicContentFragment.k1(r3, r0)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
        Lee:
            r0 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            android.os.Bundle r11 = r8.f45602b
            int r12 = r8.f45601a
            if (r12 != r0) goto L110
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            r0.<init>()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            java.lang.String r12 = "receiveDeepLinks(): destinationId is none, nothing to navigate to for "
            r0.append(r12)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            r0.append(r8)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            int r0 = android.util.Log.i(r6, r0)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            Nj.K.c(r0)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            goto L168
        L110:
            boolean r0 = r8.f45605e     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            if (r0 == 0) goto L13f
            androidx.fragment.app.t r0 = r3.getActivity()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            if (r0 == 0) goto L121
            r13 = 4
            M9.p.d(r0, r12, r11, r13)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            goto L168
        L121:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            r0.<init>()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            java.lang.String r12 = "receiveDeepLinks(): parent activity is null. Unable to navigate to "
            r0.append(r12)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            r0.append(r8)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            java.lang.String r12 = "!"
            r0.append(r12)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            int r0 = android.util.Log.e(r6, r0)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            Nj.K.c(r0)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            goto L168
        L13f:
            M9.p r0 = M9.p.f12358a     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            android.view.View r12 = r1.f41606f     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            r0.getClass()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            r0 = 0
            O4.w r13 = M9.p.f(r12, r0)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            if (r13 == 0) goto L15f
            int r14 = r8.f45601a     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            android.os.Bundle r15 = r8.f45602b     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            O4.L r0 = r8.f45604d     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            r18 = 8
            r17 = 0
            r16 = r0
            M9.p.p(r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            goto L168
        L15f:
            java.lang.String r0 = "receiveDeepLinks(): unable to find the active fragment NavController!"
            int r0 = android.util.Log.e(r6, r0)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            Nj.K.c(r0)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
        L168:
            if (r11 == 0) goto L177
            java.lang.String r0 = com.apple.android.music.utils.G.f51125x     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            boolean r0 = r11.getBoolean(r0)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            if (r0 != r5) goto L177
            r3.o1()     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            goto Lc2
        L177:
            com.apple.android.music.common.fragment.MusicContentFragment.i1(r3)     // Catch: java.lang.Exception -> L89 java.util.concurrent.CancellationException -> L198
            goto Lc2
        L17c:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "receiveDeepLinks(): error handling deep link "
            r11.<init>(r12)
            r11.append(r8)
            java.lang.String r8 = "}"
            r11.append(r8)
            java.lang.String r8 = r11.toString()
            int r0 = android.util.Log.e(r6, r8, r0)
            Nj.K.c(r0)
            goto Lc2
        L198:
            r0 = move-exception
            throw r0
        L19a:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
