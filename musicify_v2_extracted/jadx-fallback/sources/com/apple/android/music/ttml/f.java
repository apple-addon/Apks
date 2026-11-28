package com.apple.android.music.ttml;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Ba.M f50622e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f50623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.ttml.SongInfoTimeProcessor f50624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f50625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.ttml.g f50626d;

    public f() {
            r1 = this;
            r1.<init>()
            java.lang.Class<com.apple.android.music.ttml.f> r0 = com.apple.android.music.ttml.f.class
            java.lang.String r0 = r0.getSimpleName()
            r1.f50623a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f50625c = r0
            return
    }

    public static com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr f(java.lang.String r1, long r2, long r4, S.M0 r6) throws java.lang.IllegalStateException, java.lang.IllegalArgumentException {
            if (r1 == 0) goto L80
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            boolean r1 = r0.exists()
            if (r1 == 0) goto L78
            java.nio.charset.Charset r1 = Gj.C1150b.f5517b
            java.lang.String r1 = li.d.j(r0, r1)
            java.lang.Object r1 = r6.invoke(r1)
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.music.mediaapi.models.MediaEntity r1 = p474x9.a2.a(r1)
            if (r1 == 0) goto L2b
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r1.getAttributes()
            if (r6 == 0) goto L2b
            java.lang.String r6 = r6.getTtmlLocalizations()
            if (r6 != 0) goto L3b
        L2b:
            if (r1 == 0) goto L38
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r1.getAttributes()
            if (r6 == 0) goto L38
            java.lang.String r6 = r6.getTtml()
            goto L39
        L38:
            r6 = 0
        L39:
            if (r6 == 0) goto L70
        L3b:
            com.apple.android.music.ttml.javanative.TTMLParser$TTMLParserNative r0 = new com.apple.android.music.ttml.javanative.TTMLParser$TTMLParserNative
            r0.<init>()
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r6 = r0.songInfoFromTTML(r6)
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r0 = r6.get()
            r0.setAdamId(r2)
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r2 = r6.get()
            r2.setQueueId(r4)
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r2 = r6.get()
            if (r1 == 0) goto L6a
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto L6a
            com.apple.android.music.mediaapi.models.internals.PlayParams r1 = r1.getPlayParams()
            if (r1 == 0) goto L6a
            java.lang.String r1 = r1.getId()
            if (r1 != 0) goto L6c
        L6a:
            java.lang.String r1 = ""
        L6c:
            r2.setLyricsId(r1)
            return r6
        L70:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "TTML Not found in lyrics entity!"
            r1.<init>(r2)
            throw r1
        L78:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "TTML Not found from file!"
            r1.<init>(r2)
            throw r1
        L80:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Lyrics file path cannot be null."
            r1.<init>(r2)
            throw r1
    }

    public final com.apple.android.music.ttml.SongInfoTimeProcessor a() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.ttml.SongInfoTimeProcessor r0 = r1.f50624b     // Catch: java.lang.Throwable -> Ld
            if (r0 != 0) goto Lf
            com.apple.android.music.ttml.SongInfoTimeProcessor r0 = new com.apple.android.music.ttml.SongInfoTimeProcessor     // Catch: java.lang.Throwable -> Ld
            r0.<init>()     // Catch: java.lang.Throwable -> Ld
            r1.f50624b = r0     // Catch: java.lang.Throwable -> Ld
            goto Lf
        Ld:
            r0 = move-exception
            goto L16
        Lf:
            com.apple.android.music.ttml.SongInfoTimeProcessor r0 = r1.f50624b     // Catch: java.lang.Throwable -> Ld
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)
            return r0
        L16:
            monitor-exit(r1)
            throw r0
    }

    public final com.apple.android.music.ttml.g b() {
            r1 = this;
            com.apple.android.music.ttml.g r0 = r1.f50626d
            if (r0 != 0) goto Lb
            com.apple.android.music.ttml.g r0 = new com.apple.android.music.ttml.g
            r0.<init>()
            r1.f50626d = r0
        Lb:
            com.apple.android.music.ttml.g r1 = r1.f50626d
            return r1
    }

    public final long c(com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr r3, long r4, com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f r6, com.apple.android.music.player.fragment.PlayerLyricsViewFragment.g r7, com.apple.android.music.player.fragment.PlayerLyricsViewFragment.n r8, com.apple.android.music.player.fragment.PlayerLyricsViewFragment.p r9, com.apple.android.music.player.fragment.PlayerLyricsViewFragment.r r10) {
            r2 = this;
            java.lang.String r0 = "songInfo"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "lineCallback"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "wordCallback"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "bgWordCallback"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "prWordCallback"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "prBgWordCallback"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = r2
            com.apple.android.music.ttml.SongInfoTimeProcessor r2 = r0.a()
            r1 = r6
            com.apple.android.music.ttml.a r6 = new com.apple.android.music.ttml.a
            r6.<init>(r0, r1)
            r0 = r7
            com.apple.android.music.ttml.b r7 = new com.apple.android.music.ttml.b
            r7.<init>(r0)
            r0 = r8
            com.apple.android.music.social.fragments.p r8 = new com.apple.android.music.social.fragments.p
            r1 = 1
            r8.<init>(r0, r1)
            r0 = r9
            com.apple.android.music.ttml.c r9 = new com.apple.android.music.ttml.c
            r9.<init>(r0)
            r0 = r10
            com.apple.android.music.ttml.d r10 = new com.apple.android.music.ttml.d
            r10.<init>(r0)
            long r2 = r2.processEvents(r3, r4, r6, r7, r8, r9, r10)
            long r2 = r2 - r4
            return r2
    }

    public final long d(com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr r11, com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f r12, com.apple.android.music.player.fragment.PlayerLyricsViewFragment.g r13, com.apple.android.music.player.fragment.PlayerLyricsViewFragment.n r14, com.apple.android.music.player.fragment.PlayerLyricsViewFragment.p r15, com.apple.android.music.player.fragment.PlayerLyricsViewFragment.r r16) {
            r10 = this;
            java.lang.String r0 = "songInfo"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "lineCallback"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "wordCallback"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "bgWordCallback"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "prWordCallback"
            kotlin.jvm.internal.l.g(r15, r0)
            java.lang.String r0 = "prBgWordCallback"
            r9 = r16
            kotlin.jvm.internal.l.g(r9, r0)
            Ba.M r0 = com.apple.android.music.ttml.f.f50622e
            kotlin.jvm.internal.l.d(r0)
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            r2 = 1000(0x3e8, float:1.401E-42)
            long r2 = (long) r2
            long r3 = r0 / r2
            java.util.Locale r0 = java.util.Locale.US
            java.text.NumberFormat r0 = java.text.NumberFormat.getNumberInstance(r0)
            r0.format(r3)
            r1 = r10
            r2 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r8 = r15
            long r10 = r1.c(r2, r3, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.io.Serializable e(long r5, java.lang.String[] r7, long r8, java.lang.String[] r10, p150gi.c r11) {
            r4 = this;
            boolean r0 = r11 instanceof com.apple.android.music.ttml.e
            if (r0 == 0) goto L13
            r0 = r11
            com.apple.android.music.ttml.e r0 = (com.apple.android.music.ttml.e) r0
            int r1 = r0.f50621e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50621e = r1
            goto L18
        L13:
            com.apple.android.music.ttml.e r0 = new com.apple.android.music.ttml.e
            r0.<init>(r4, r11)
        L18:
            java.lang.Object r4 = r0.f50619c
            fi.a r11 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f50621e
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            long r8 = r0.f50618b
            long r5 = r0.f50617a
            p020ai.r.b(r4)
            goto L4d
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r4)
            w9.a r4 = E.a.h()
            java.lang.String r1 = java.lang.String.valueOf(r5)
            r0.f50617a = r5
            r0.f50618b = r8
            r0.f50621e = r2
            w9.Q r4 = (p455w9.Q) r4
            java.lang.Object r4 = r4.D0(r1, r7, r10, r0)
            if (r4 != r11) goto L4d
            return r11
        L4d:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
            kotlin.jvm.internal.F r7 = new kotlin.jvm.internal.F
            r7.<init>()
            r10 = 0
            if (r4 == 0) goto L71
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = r4.getData()
            if (r11 == 0) goto L71
            java.lang.Object r11 = p042bi.n.S(r11)
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            if (r11 == 0) goto L71
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r11.getAttributes()
            if (r11 == 0) goto L71
            java.lang.String r11 = r11.getTtmlLocalizations()
            if (r11 != 0) goto L8f
        L71:
            if (r4 == 0) goto L8c
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = r4.getData()
            if (r11 == 0) goto L8c
            java.lang.Object r11 = p042bi.n.S(r11)
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            if (r11 == 0) goto L8c
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r11.getAttributes()
            if (r11 == 0) goto L8c
            java.lang.String r11 = r11.getTtml()
            goto L8d
        L8c:
            r11 = r10
        L8d:
            if (r11 == 0) goto Led
        L8f:
            r7.f62969a = r11
            com.apple.android.music.ttml.javanative.TTMLParser$TTMLParserNative r11 = new com.apple.android.music.ttml.javanative.TTMLParser$TTMLParserNative
            r11.<init>()
            T r7 = r7.f62969a
            java.lang.String r7 = (java.lang.String) r7
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r7 = r11.songInfoFromTTML(r7)
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r11 = r7.get()
            r11.setAdamId(r5)
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r5 = r7.get()
            r5.setQueueId(r8)
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r5 = r7.get()
            if (r4 == 0) goto Ld3
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r4.getData()
            if (r6 == 0) goto Ld3
            r8 = 0
            java.lang.Object r6 = p042bi.n.W(r8, r6)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            if (r6 == 0) goto Ld3
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto Ld3
            com.apple.android.music.mediaapi.models.internals.PlayParams r6 = r6.getPlayParams()
            if (r6 == 0) goto Ld3
            java.lang.String r6 = r6.getId()
            if (r6 != 0) goto Ld5
        Ld3:
            java.lang.String r6 = ""
        Ld5:
            r5.setLyricsId(r6)
            if (r4 == 0) goto Le7
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getData()
            if (r4 == 0) goto Le7
            java.lang.Object r4 = p042bi.n.S(r4)
            r10 = r4
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
        Le7:
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r7, r10)
            return r4
        Led:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = "TTML Not found!"
            r4.<init>(r5)
            throw r4
    }

    public final void finalize() {
            r1 = this;
            com.apple.android.music.ttml.SongInfoTimeProcessor r1 = r1.f50624b
            if (r1 != 0) goto L5
            return
        L5:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "Make sure to call release() on the LyricsController instance!"
            r1.<init>(r0)
            throw r1
    }
}
