package p202ja;

/* JADX INFO: renamed from: ja.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5126l0<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1833h f60883a;

    /* JADX INFO: renamed from: ja.l0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$lyricsLargerTextOptionFlow$$inlined$map$1$2", f = "LyricsPreferencesManager.kt", l = {50}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f60884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f60885b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p202ja.C5126l0 f60886c;

        public a(p202ja.C5126l0 r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f60886c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f60884a = r2
                int r2 = r1.f60885b
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f60885b = r2
                ja.l0 r2 = r1.f60886c
                r0 = 0
                java.lang.Object r1 = r2.emit(r0, r1)
                return r1
        }
    }

    public C5126l0(Qj.InterfaceC1833h r1) {
            r0 = this;
            r0.<init>()
            r0.f60883a = r1
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
            r4 = this;
            boolean r0 = r6 instanceof p202ja.C5126l0.a
            if (r0 == 0) goto L13
            r0 = r6
            ja.l0$a r0 = (p202ja.C5126l0.a) r0
            int r1 = r0.f60885b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60885b = r1
            goto L18
        L13:
            ja.l0$a r0 = new ja.l0$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f60884a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60885b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L64
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            ja.i0 r6 = p202ja.C5120i0.f60834a
            hi.a r6 = com.apple.android.music.player.O.a()     // Catch: java.lang.Throwable -> L45
            java.lang.Object r5 = r6.get(r5)     // Catch: java.lang.Throwable -> L45
            com.apple.android.music.player.O r5 = (com.apple.android.music.player.O) r5     // Catch: java.lang.Throwable -> L45
            goto L4a
        L45:
            r5 = move-exception
            ai.q$a r5 = p020ai.r.a(r5)
        L4a:
            com.apple.android.music.player.O r6 = com.apple.android.music.player.O.LYRICS
            boolean r2 = r5 instanceof ai.q.a
            if (r2 == 0) goto L51
            r5 = r6
        L51:
            com.apple.android.music.player.O r5 = (com.apple.android.music.player.O) r5
            com.apple.android.music.player.O r6 = com.apple.android.music.player.O.PRONUNCIATION
            if (r5 != r6) goto L59
            com.apple.android.music.player.O r5 = com.apple.android.music.player.O.TRANSLITERATION
        L59:
            r0.f60885b = r3
            Qj.h r4 = r4.f60883a
            java.lang.Object r4 = r4.emit(r5, r0)
            if (r4 != r1) goto L64
            return r1
        L64:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
