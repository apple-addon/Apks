package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.LyricsCoroutinesKt$awaitPlaybackQueuedAndSkipTo$job$1", f = "LyricsCoroutines.kt", l = {286}, m = "invokeSuspend")
public final class C4164n0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f51340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J4.C1483x f51341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f51342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f51343e;

    /* JADX INFO: renamed from: com.apple.android.music.utils.n0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.utils.LyricsCoroutinesKt$awaitPlaybackQueuedAndSkipTo$job$1$1", f = "LyricsCoroutines.kt", l = {287, 299}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Object>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ J4.C1483x f51345b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f51346c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f51347d;

        public a(J4.C1483x r1, java.lang.String r2, java.lang.String r3, kotlin.coroutines.Continuation<? super com.apple.android.music.utils.C4164n0.a> r4) {
                r0 = this;
                r0.f51345b = r1
                r0.f51346c = r2
                r0.f51347d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.utils.n0$a r3 = new com.apple.android.music.utils.n0$a
                java.lang.String r0 = r2.f51346c
                java.lang.String r1 = r2.f51347d
                J4.x r2 = r2.f51345b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Object> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.utils.n0$a r0 = (com.apple.android.music.utils.C4164n0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f51344a
                java.lang.String r2 = r10.f51346c
                J4.x r3 = r10.f51345b
                r4 = 2
                java.lang.String r5 = r10.f51347d
                r6 = 0
                r7 = 1
                if (r1 == 0) goto L24
                if (r1 == r7) goto L20
                if (r1 != r4) goto L18
                p020ai.r.b(r11)
                goto L9d
            L18:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L20:
                p020ai.r.b(r11)
                goto L38
            L24:
                p020ai.r.b(r11)
                r10.f51344a = r7
                Rb.k r11 = new Rb.k
                r1 = 4
                r11.<init>(r1)
                java.lang.String r1 = "com.apple.android.music.playback.event.QUEUE_ITEMS_ADDED"
                java.lang.Object r11 = com.apple.android.music.common.views.G.f(r1, r11, r10)
                if (r11 != r0) goto L38
                goto L9c
            L38:
                z3.M r11 = r3.getCurrentTimeline()
                r8 = 0
                z3.M$d r1 = r3.f7994a
                z3.M$d r11 = r11.m(r7, r1, r8)
                z3.w r11 = r11.f86534c
                java.lang.String r1 = "getMediaItemAt(...)"
                kotlin.jvm.internal.l.f(r11, r1)
                z3.y r1 = r11.f86992d
                java.lang.CharSequence r8 = r1.f87169a
                if (r8 == 0) goto L56
                java.lang.String r8 = r8.toString()
                goto L57
            L56:
                r8 = r6
            L57:
                java.lang.CharSequence r1 = r1.f87170b
                if (r1 == 0) goto L60
                java.lang.String r1 = r1.toString()
                goto L61
            L60:
                r1 = r6
            L61:
                boolean r8 = r2.equals(r8)
                if (r8 == 0) goto L70
                boolean r1 = kotlin.jvm.internal.l.c(r5, r1)
                if (r1 != 0) goto L9f
                if (r5 != 0) goto L70
                goto L9f
            L70:
                r10.f51344a = r4
                Nj.l r11 = new Nj.l
                kotlin.coroutines.Continuation r10 = com.apple.android.music.library3.W.c(r10)
                r11.<init>(r7, r10)
                r11.s()
                com.apple.android.music.common.views.k r10 = new com.apple.android.music.common.views.k
                r10.<init>(r3, r11)
                com.apple.android.music.common.views.j r1 = new com.apple.android.music.common.views.j
                r1.<init>(r10, r11)
                com.apple.android.music.common.views.i r4 = new com.apple.android.music.common.views.i
                r4.<init>(r10, r1)
                r11.u(r4)
                com.apple.android.music.player.C3890e.E(r10)
                com.apple.android.music.player.C3890e.F(r1)
                java.lang.Object r11 = r11.r()
                if (r11 != r0) goto L9d
            L9c:
                return r0
            L9d:
                z3.w r11 = (p509z3.C7059w) r11
            L9f:
                if (r11 == 0) goto La8
                z3.y r10 = r11.f86992d
                if (r10 == 0) goto La8
                java.lang.CharSequence r10 = r10.f87169a
                goto La9
            La8:
                r10 = r6
            La9:
                java.util.Objects.toString(r10)
                if (r11 == 0) goto Lbb
                z3.y r10 = r11.f86992d
                if (r10 == 0) goto Lbb
                java.lang.CharSequence r10 = r10.f87169a
                if (r10 == 0) goto Lbb
                java.lang.String r10 = r10.toString()
                goto Lbc
            Lbb:
                r10 = r6
            Lbc:
                boolean r10 = r2.equals(r10)
                if (r10 == 0) goto Lda
                z3.y r10 = r11.f86992d
                java.lang.CharSequence r10 = r10.f87170b
                if (r10 == 0) goto Lcc
                java.lang.String r6 = r10.toString()
            Lcc:
                boolean r10 = kotlin.jvm.internal.l.c(r5, r6)
                if (r10 != 0) goto Ld4
                if (r5 != 0) goto Lda
            Ld4:
                r3.y()
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            Lda:
                java.lang.String r10 = "LyricsCoroutines"
                java.lang.String r11 = "awaitPlaybackQueuedAndSkipTo(): received queue item title and artist DON'T match desired song title and artist. Unable to skip and play desired song!"
                int r10 = android.util.Log.w(r10, r11)
                java.lang.Integer r11 = new java.lang.Integer
                r11.<init>(r10)
                return r11
        }
    }

    public C4164n0(J4.C1483x r1, java.lang.String r2, java.lang.String r3, kotlin.coroutines.Continuation<? super com.apple.android.music.utils.C4164n0> r4) {
            r0 = this;
            r0.f51341c = r1
            r0.f51342d = r2
            r0.f51343e = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            com.apple.android.music.utils.n0 r0 = new com.apple.android.music.utils.n0
            java.lang.String r1 = r3.f51342d
            java.lang.String r2 = r3.f51343e
            J4.x r3 = r3.f51341c
            r0.<init>(r3, r1, r2, r5)
            r0.f51340b = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.utils.n0 r0 = (com.apple.android.music.utils.C4164n0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f51339a
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r8 = r8.f51340b
            Nj.G r8 = (Nj.G) r8
            p020ai.r.b(r9)     // Catch: Nj.Q0 -> L11
            goto L44
        L11:
            r9 = move-exception
            goto L3f
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1b:
            p020ai.r.b(r9)
            java.lang.Object r9 = r8.f51340b
            Nj.G r9 = (Nj.G) r9
            com.apple.android.music.utils.n0$a r1 = new com.apple.android.music.utils.n0$a     // Catch: Nj.Q0 -> L3b
            J4.x r3 = r8.f51341c     // Catch: Nj.Q0 -> L3b
            java.lang.String r4 = r8.f51342d     // Catch: Nj.Q0 -> L3b
            java.lang.String r5 = r8.f51343e     // Catch: Nj.Q0 -> L3b
            r6 = 0
            r1.<init>(r3, r4, r5, r6)     // Catch: Nj.Q0 -> L3b
            r8.f51340b = r9     // Catch: Nj.Q0 -> L3b
            r8.f51339a = r2     // Catch: Nj.Q0 -> L3b
            r2 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r8 = Nj.S0.b(r2, r1, r8)     // Catch: Nj.Q0 -> L3b
            if (r8 != r0) goto L44
            return r0
        L3b:
            r8 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
        L3f:
            java.lang.String r0 = "awaitPlaybackQueuedAndSkipTo(): Awaiting for the next playback item to be queued did not complete within the timeout (5000 ms)"
            Nj.H.c(r8, r0, r9)
        L44:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
