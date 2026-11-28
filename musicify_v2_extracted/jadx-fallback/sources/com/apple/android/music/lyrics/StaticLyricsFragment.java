package com.apple.android.music.lyrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class StaticLyricsFragment extends com.apple.android.music.common.BaseActivityFragment {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final java.lang.String f45290H = null;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final java.lang.String f45291L = null;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final java.lang.String f45292M = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.model.PlaybackItem f45293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f45294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public N8.q f45295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p338q8.B5 f45296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.lyrics.a f45297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f45298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.lyrics.StaticLyricsViewModel f45299g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.apple.android.music.player.viewmodel.PlayerLyricsViewModel f45300h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr f45301j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.ttml.javanative.LyricsController.LyricsControllerPtr f45302k;
    public java.lang.Boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f45303x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final java.util.ArrayList f45304y;


    static {
            java.lang.Class<com.apple.android.music.lyrics.StaticLyricsFragment> r0 = com.apple.android.music.lyrics.StaticLyricsFragment.class
            java.lang.String r1 = r0.getName()
            java.lang.String r2 = ".BUNDLE_KEY_LYRICS_METRIC_PAGE_ID"
            java.lang.String r1 = r1.concat(r2)
            com.apple.android.music.lyrics.StaticLyricsFragment.f45290H = r1
            java.lang.String r1 = r0.getName()
            java.lang.String r2 = ".BUNDLE_KEY_SERIALIZABLE_METRICS_PROVIDER"
            java.lang.String r1 = r1.concat(r2)
            com.apple.android.music.lyrics.StaticLyricsFragment.f45291L = r1
            java.lang.String r0 = r0.getName()
            java.lang.String r1 = ".BUNDLE_KEY_LAUNCH_FROM_CREDITS"
            java.lang.String r0 = r0.concat(r1)
            com.apple.android.music.lyrics.StaticLyricsFragment.f45292M = r0
            return
    }

    public StaticLyricsFragment() {
            r1 = this;
            r1.<init>()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.l = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f45304y = r0
            return
    }

    public static void r1(com.apple.android.music.lyrics.StaticLyricsFragment r12, com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr r13) {
            r0 = 1
            r1 = 0
            if (r13 == 0) goto Lb8
            r12.getClass()
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r2 = r13.get()
            if (r2 == 0) goto Lb8
            r12.f45301j = r13
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r2 = r13.get()
            Dk.a r2 = r2.getAvailableTiming()
            Dk.a r3 = Dk.a.None
            r4 = 0
            if (r2 != r3) goto L1e
            r2 = r0
            goto L1f
        L1e:
            r2 = r4
        L1f:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r3 = r13.get()
            java.lang.String r5 = ""
            com.apple.android.mediaservices.javanative.common.StringVector$StringVectorNative r3 = r3.generateLegacyLyricsLines(r5)
            long r6 = r3.size()
            int r6 = (int) r6
            java.lang.String[] r7 = new java.lang.String[r6]
            r8 = r4
        L35:
            if (r8 >= r6) goto L40
            long r9 = (long) r8
            java.lang.String r9 = r3.get(r9)
            r7[r8] = r9
            int r8 = r8 + r0
            goto L35
        L40:
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r3 = r13.get()
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r6 = r12.f45300h
            java.lang.String r6 = r6.getCurrentSystemLyricsLanguage()
            boolean r3 = r3.setTranslation(r6)
            r8 = 0
            if (r3 == 0) goto L7d
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r3 = r13.get()
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r6 = r12.f45300h
            java.lang.String r6 = r6.getCurrentSystemLyricsLanguage()
            com.apple.android.mediaservices.javanative.common.StringVector$StringVectorNative r3 = r3.generateLegacyLyricsLinesTranslations(r6, r5)
            if (r3 == 0) goto L7d
            long r5 = r3.size()
            int r5 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r5 != 0) goto L6b
            goto L7d
        L6b:
            long r5 = r3.size()
            int r5 = (int) r5
            java.lang.String[] r6 = new java.lang.String[r5]
        L72:
            if (r4 >= r5) goto L7e
            long r10 = (long) r4
            java.lang.String r10 = r3.get(r10)
            r6[r4] = r10
            int r4 = r4 + r0
            goto L72
        L7d:
            r6 = r1
        L7e:
            com.apple.android.music.lyrics.StaticLyricsViewModel r0 = r12.f45299g
            r0.setLyrics(r7, r6)
            com.apple.android.music.lyrics.StaticLyricsViewModel r0 = r12.f45299g
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r13 = r13.get()
            java.lang.String r13 = r13.getLyricsId()
            r0.setLyricsId(r13)
            com.apple.android.music.lyrics.a r13 = r12.f45297e
            com.apple.android.music.lyrics.b r0 = com.apple.android.music.lyrics.b.SUCCESS
            r13.f45307f = r0
            r13.f45308g = r7
            r13.f45309h = r6
            r13.g()
            java.util.Date r13 = new java.util.Date
            r13.<init>()
            long r3 = r13.getTime()
            r12.f45298f = r3
            com.apple.android.music.ttml.javanative.LyricsController$LyricsControllerPtr r13 = r12.f45302k
            com.apple.android.music.ttml.javanative.LyricsController$LyricsControllerNative r13 = r13.get()
            com.apple.android.music.ttml.g r13 = r13.getVisualState()
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = r12.f45301j
            r13.b(r0, r8)
            goto L10f
        Lb8:
            com.apple.android.music.model.PlaybackItem r13 = r12.f45293a
            if (r13 == 0) goto Le3
            boolean r13 = r13.hasCustomLyrics()
            if (r13 == 0) goto Le3
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            com.apple.android.music.model.PlaybackItem r13 = r12.f45293a
            java.lang.String r13 = r13.customLyrics()
            java.lang.String r0 = "\\R"
            java.lang.String[] r13 = r13.split(r0)
            com.apple.android.music.lyrics.StaticLyricsViewModel r0 = r12.f45299g
            r0.setLyrics(r13, r1)
            com.apple.android.music.lyrics.a r0 = r12.f45297e
            com.apple.android.music.lyrics.b r3 = com.apple.android.music.lyrics.b.SUCCESS
            r0.f45307f = r3
            r0.f45308g = r13
            r0.f45309h = r1
            r0.g()
            goto L10f
        Le3:
            r12.f45301j = r1
            boolean r13 = r12.canLoadContent()
            if (r13 != 0) goto L105
            com.apple.android.music.commerce.fragments.b$c r13 = new com.apple.android.music.commerce.fragments.b$c
            r13.<init>()
            r0 = 2132018049(0x7f140381, float:1.9674394E38)
            java.lang.String r0 = r12.getString(r0)
            r13.f40223a = r0
            r0 = 2132018048(0x7f140380, float:1.9674392E38)
            java.lang.String r0 = r12.getString(r0)
            r13.f40224b = r0
            r12.showCommonDialog(r13)
        L105:
            com.apple.android.music.lyrics.a r13 = r12.f45297e
            com.apple.android.music.lyrics.b r0 = com.apple.android.music.lyrics.b.ERROR
            r13.f45307f = r0
            r13.g()
            r2 = r1
        L10f:
            r12.invalidateOptionsMenu()
            java.lang.String r13 = "LyricsStatic"
            if (r2 != 0) goto L119
            java.lang.String r0 = r12.f45294b
            goto L123
        L119:
            boolean r0 = r2.booleanValue()
            if (r0 == 0) goto L121
            r0 = r13
            goto L123
        L121:
            java.lang.String r0 = r12.f45294b
        L123:
            N8.e r3 = new N8.e
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r4 = r12.f45301j
            if (r4 == 0) goto L132
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r4 = r4.get()
            java.lang.String r4 = r4.getLanguage()
            goto L136
        L132:
            java.lang.String r4 = com.apple.android.music.playback.util.LocaleUtil.getSystemLyricsLanguage()
        L136:
            N8.q r5 = r12.f45295c
            if (r5 == 0) goto L13b
            goto L13c
        L13b:
            r5 = r12
        L13c:
            r3.<init>(r0, r4, r2, r5)
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            java.lang.String r0 = "lyricsType"
            java.lang.String r2 = "static"
            java.util.HashMap r9 = J3.B.b(r0, r2)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            r7 = 0
            r8 = 0
            java.lang.String r6 = "showLyrics"
            r10 = 0
            r11 = 0
            com.apple.android.music.metrics.c.f(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Boolean r0 = r12.l
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L176
            com.apple.android.music.metrics.a r13 = new com.apple.android.music.metrics.a
            java.lang.String r0 = r12.f45294b
            java.lang.String r1 = "Lyrics"
            r13.<init>(r1, r0, r12)
            java.util.HashMap r12 = N8.e.a(r1, r0)
            java.lang.String r0 = "pageDisplayType"
            java.lang.String r1 = "cardView"
            r12.put(r0, r1)
            com.apple.android.music.metrics.c.i(r13, r12)
            return
        L176:
            com.apple.android.music.metrics.a r0 = new com.apple.android.music.metrics.a
            N8.q r2 = r12.f45295c
            if (r2 == 0) goto L17d
            r12 = r2
        L17d:
            r0.<init>(r13, r13, r12)
            com.apple.android.music.metrics.c.i(r0, r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final com.apple.android.music.common.I0.b getCallback() {
            r0 = this;
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            java.lang.String r0 = r0.f45303x
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.f45293a
            if (r0 == 0) goto Le
            boolean r0 = r0.hasTimeSyncedLyrics()
            if (r0 == 0) goto Le
            r0 = 2131689475(0x7f0f0003, float:1.9007966E38)
            return r0
        Le:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r0 = this;
            q8.B5 r0 = r0.f45296d
            androidx.recyclerview.widget.RecyclerView r0 = r0.f69609X
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final java.util.List<p160h8.a> getTitleScrollListenerViewBundles() {
            r0 = this;
            java.util.ArrayList r0 = r0.f45304y
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r8) {
            r7 = this;
            super.onCreate(r8)
            java.util.ArrayList r8 = r7.f45304y
            h8.a r0 = new h8.a
            r1 = 2131363362(0x7f0a0622, float:1.834653E38)
            r2 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            r0.<init>(r1, r1, r2)
            r8.add(r0)
            com.apple.android.music.ttml.javanative.LyricsController$LyricsControllerPtr r8 = com.apple.android.music.ttml.javanative.LyricsController.LyricsControllerNative.instance()
            r7.f45302k = r8
            androidx.lifecycle.f0 r8 = r7.getViewModelStore()
            androidx.lifecycle.e0$c r0 = r7.getDefaultViewModelProviderFactory()
            s3.a r1 = r7.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "store"
            kotlin.jvm.internal.l.g(r8, r2)
            java.lang.String r3 = "factory"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r4 = "defaultCreationExtras"
            u3.d r8 = B3.b.b(r1, r4, r8, r0, r1)
            java.lang.Class<com.apple.android.music.lyrics.StaticLyricsViewModel> r0 = com.apple.android.music.lyrics.StaticLyricsViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            java.lang.String r5 = "Local and anonymous classes can not be ViewModels"
            if (r1 == 0) goto Lc0
            java.lang.String r6 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r1 = r6.concat(r1)
            androidx.lifecycle.b0 r8 = r8.a(r1, r0)
            com.apple.android.music.lyrics.StaticLyricsViewModel r8 = (com.apple.android.music.lyrics.StaticLyricsViewModel) r8
            r7.f45299g = r8
            androidx.lifecycle.f0 r8 = r7.getViewModelStore()
            androidx.lifecycle.e0$c r0 = r7.getDefaultViewModelProviderFactory()
            s3.a r1 = r7.getDefaultViewModelCreationExtras()
            kotlin.jvm.internal.l.g(r8, r2)
            kotlin.jvm.internal.l.g(r0, r3)
            u3.d r8 = B3.b.b(r1, r4, r8, r0, r1)
            java.lang.Class<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel> r0 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            if (r1 == 0) goto Lba
            java.lang.String r1 = r6.concat(r1)
            androidx.lifecycle.b0 r8 = r8.a(r1, r0)
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r8 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel) r8
            r7.f45300h = r8
            android.os.Bundle r8 = r7.getArguments()
            if (r8 == 0) goto Lb9
            java.lang.String r0 = "lyrics_contentitem"
            java.io.Serializable r0 = r8.getSerializable(r0)
            com.apple.android.music.model.PlaybackItem r0 = (com.apple.android.music.model.PlaybackItem) r0
            r7.f45293a = r0
            java.lang.String r0 = com.apple.android.music.lyrics.StaticLyricsFragment.f45290H
            java.lang.String r0 = r8.getString(r0)
            r7.f45294b = r0
            java.lang.String r0 = com.apple.android.music.lyrics.StaticLyricsFragment.f45291L
            java.io.Serializable r0 = r8.getSerializable(r0)
            boolean r1 = r0 instanceof N8.q
            if (r1 == 0) goto La5
            N8.q r0 = (N8.q) r0
            r7.f45295c = r0
        La5:
            java.lang.String r0 = com.apple.android.music.lyrics.StaticLyricsFragment.f45292M
            boolean r0 = r8.getBoolean(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r7.l = r0
            java.lang.String r0 = "pageContext"
            java.lang.String r8 = r8.getString(r0)
            r7.f45303x = r8
        Lb9:
            return
        Lba:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>(r5)
            throw r7
        Lc0:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>(r5)
            throw r7
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            super.onCreateView(r3, r4, r5)
            q8.W2 r5 = androidx.databinding.g.f30585b
            r0 = 2131559011(0x7f0d0263, float:1.8743354E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r3, r0, r4, r1, r5)
            q8.B5 r3 = (p338q8.B5) r3
            r2.f45296d = r3
            com.apple.android.music.lyrics.a r3 = new com.apple.android.music.lyrics.a
            android.content.Context r4 = r2.getContext()
            com.apple.android.music.model.PlaybackItem r5 = r2.f45293a
            r3.<init>()
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            r3.f45305d = r4
            r3.f45306e = r5
            java.lang.String[] r4 = new java.lang.String[r1]
            r3.f45308g = r4
            com.apple.android.music.lyrics.b r4 = com.apple.android.music.lyrics.b.LOADING
            r3.f45307f = r4
            r2.f45297e = r3
            q8.B5 r4 = r2.f45296d
            androidx.recyclerview.widget.RecyclerView r4 = r4.f69609X
            r4.setAdapter(r3)
            q8.B5 r3 = r2.f45296d
            androidx.recyclerview.widget.RecyclerView r3 = r3.f69609X
            androidx.recyclerview.widget.LinearLayoutManager r4 = new androidx.recyclerview.widget.LinearLayoutManager
            r2.getContext()
            r5 = 1
            r4.<init>(r5)
            r3.setLayoutManager(r4)
            q8.B5 r2 = r2.f45296d
            android.view.View r2 = r2.f30564d
            return r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r1 = this;
            super.onDestroy()
            java.util.ArrayList r0 = r1.f45304y
            r0.clear()
            com.apple.android.music.ttml.javanative.LyricsController$LyricsControllerPtr r0 = r1.f45302k
            if (r0 == 0) goto L12
            r0.deallocate()
            r0 = 0
            r1.f45302k = r0
        L12:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r4) {
            r3 = this;
            int r0 = r4.getItemId()
            r1 = 2131364298(0x7f0a09ca, float:1.834843E38)
            r2 = 1
            if (r0 == r1) goto L47
            r1 = 2131364643(0x7f0a0b23, float:1.8349129E38)
            if (r0 == r1) goto L14
            boolean r3 = super.onOptionsItemSelected(r4)
            return r3
        L14:
            boolean r0 = p202ja.C5120i0.g()
            r1 = r0 ^ 1
            p202ja.C5120i0.n(r1)
            boolean r1 = p202ja.C5120i0.f()
            if (r1 != 0) goto L26
            p202ja.C5120i0.l()
        L26:
            if (r0 != 0) goto L35
            r0 = 2131232239(0x7f0805ef, float:1.8080582E38)
            r4.setIcon(r0)
            r0 = 2132018768(0x7f140650, float:1.9675852E38)
            r4.setTitle(r0)
            goto L41
        L35:
            r0 = 2131232238(0x7f0805ee, float:1.808058E38)
            r4.setIcon(r0)
            r0 = 2132018774(0x7f140656, float:1.9675864E38)
            r4.setTitle(r0)
        L41:
            com.apple.android.music.lyrics.a r3 = r3.f45297e
            r3.g()
            return r2
        L47:
            com.apple.android.music.common.actionsheet.e r4 = new com.apple.android.music.common.actionsheet.e
            android.content.Context r0 = r3.getContext()
            com.apple.android.music.model.PlaybackItem r3 = r3.f45293a
            r4.<init>(r0, r3)
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r0 = "BUNDLE_LYRICS_LOAD_REQUESTED"
            r3.putBoolean(r0, r2)
            r4.B0(r3)
            return r2
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
            r4 = this;
            super.onPause()
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = r4.f45301j
            if (r0 == 0) goto L21
            java.util.Date r0 = new java.util.Date
            r0.<init>()
            long r0 = r0.getTime()
            long r2 = r4.f45298f
            long r0 = r0 - r2
            com.apple.android.music.ttml.javanative.LyricsController$LyricsControllerPtr r4 = r4.f45302k
            com.apple.android.music.ttml.javanative.LyricsController$LyricsControllerNative r4 = r4.get()
            com.apple.android.music.ttml.g r4 = r4.getVisualState()
            r2 = 1
            r4.a(r0, r2)
        L21:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(android.view.Menu r3) {
            r2 = this;
            r0 = 2131364643(0x7f0a0b23, float:1.8349129E38)
            android.view.MenuItem r3 = r3.findItem(r0)
            if (r3 == 0) goto L4d
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = r2.f45301j
            r1 = 0
            if (r0 == 0) goto L4a
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r0 = r0.get()
            if (r0 == 0) goto L4a
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = r2.f45301j
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r0 = r0.get()
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r2 = r2.f45300h
            java.lang.String r2 = r2.getCurrentSystemLyricsLanguage()
            boolean r2 = r0.setTranslation(r2)
            if (r2 == 0) goto L46
            boolean r2 = p202ja.C5120i0.g()
            if (r2 == 0) goto L39
            r2 = 2131232239(0x7f0805ef, float:1.8080582E38)
            r3.setIcon(r2)
            r2 = 2132018768(0x7f140650, float:1.9675852E38)
            r3.setTitle(r2)
            return
        L39:
            r2 = 2131232238(0x7f0805ee, float:1.808058E38)
            r3.setIcon(r2)
            r2 = 2132018774(0x7f140656, float:1.9675864E38)
            r3.setTitle(r2)
            return
        L46:
            r3.setVisible(r1)
            return
        L4a:
            r3.setVisible(r1)
        L4d:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r3 = this;
            super.onResume()
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = r3.f45301j
            if (r0 == 0) goto L23
            java.util.Date r0 = new java.util.Date
            r0.<init>()
            long r0 = r0.getTime()
            r3.f45298f = r0
            com.apple.android.music.ttml.javanative.LyricsController$LyricsControllerPtr r0 = r3.f45302k
            com.apple.android.music.ttml.javanative.LyricsController$LyricsControllerNative r0 = r0.get()
            com.apple.android.music.ttml.g r0 = r0.getVisualState()
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r3 = r3.f45301j
            r1 = 0
            r0.b(r3, r1)
        L23:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.I0.b
    public final void onTitleViewScrolled(int r1, float r2) {
            r0 = this;
            com.apple.android.music.common.I0$b r0 = r0.titleScrollCallback
            if (r0 == 0) goto L7
            r0.onTitleViewScrolled(r1, r2)
        L7:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r5, android.os.Bundle r6) {
            r4 = this;
            super.onViewCreated(r5, r6)
            boolean r5 = p202ja.L0.d()
            if (r5 != 0) goto L35
            com.apple.android.music.model.PlaybackItem r5 = r4.f45293a
            boolean r5 = r5.isExplicit()
            if (r5 == 0) goto L35
            com.apple.android.music.commerce.fragments.b$c r5 = new com.apple.android.music.commerce.fragments.b$c
            r5.<init>()
            r6 = 2132018473(0x7f140529, float:1.9675254E38)
            java.lang.String r6 = r4.getString(r6)
            r5.f40223a = r6
            r6 = 2132018472(0x7f140528, float:1.9675252E38)
            java.lang.String r6 = r4.getString(r6)
            r5.f40224b = r6
            r4.showCommonDialog(r5)
            com.apple.android.music.lyrics.a r4 = r4.f45297e
            com.apple.android.music.lyrics.b r5 = com.apple.android.music.lyrics.b.ERROR
            r4.f45307f = r5
            r4.g()
            return
        L35:
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r5 = r4.f45300h
            androidx.lifecycle.H r5 = r5.getLyricsResult()
            androidx.lifecycle.C r6 = r4.getViewLifecycleOwner()
            com.apple.android.music.lyrics.StaticLyricsFragment$1 r0 = new com.apple.android.music.lyrics.StaticLyricsFragment$1
            r0.<init>(r4)
            r5.observe(r6, r0)
            com.apple.android.music.lyrics.StaticLyricsViewModel r5 = r4.f45299g
            java.lang.String[] r5 = r5.getLyrics()
            if (r5 == 0) goto L69
            com.apple.android.music.lyrics.StaticLyricsViewModel r5 = r4.f45299g
            java.lang.String[] r5 = r5.getLyrics()
            com.apple.android.music.lyrics.StaticLyricsViewModel r6 = r4.f45299g
            java.lang.String[] r6 = r6.getTranslations()
            com.apple.android.music.lyrics.a r0 = r4.f45297e
            com.apple.android.music.lyrics.b r1 = com.apple.android.music.lyrics.b.SUCCESS
            r0.f45307f = r1
            r0.f45308g = r5
            r0.f45309h = r6
            r0.g()
            goto L79
        L69:
            com.apple.android.music.lyrics.a r5 = r4.f45297e
            com.apple.android.music.lyrics.b r6 = com.apple.android.music.lyrics.b.LOADING
            r5.f45307f = r6
            r5.g()
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r5 = r4.f45300h
            com.apple.android.music.model.PlaybackItem r6 = r4.f45293a
            r5.loadLyrics(r6)
        L79:
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r5 = r4.f45300h
            androidx.lifecycle.H r5 = r5.getLyricsResult()
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r6 = r4.f45300h
            java.lang.String r6 = r6.getCurrentSystemLyricsLanguage()
            java.lang.String r0 = "liveLyricsResult"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "currentSystemLyricsLanguage"
            kotlin.jvm.internal.l.g(r6, r0)
            android.view.View r0 = r4.getView()
            if (r0 == 0) goto L9f
            r1 = 2131362134(0x7f0a0156, float:1.834404E38)
            android.view.View r0 = r0.findViewById(r1)
            eightbitlab.com.blurview.BlurTarget r0 = (eightbitlab.com.blurview.BlurTarget) r0
            goto La0
        L9f:
            r0 = 0
        La0:
            android.view.View r1 = r4.getView()
            r2 = 1
            if (r1 == 0) goto Lc7
            r3 = 2131362804(0x7f0a03f4, float:1.8345399E38)
            android.view.View r1 = r1.findViewById(r3)
            androidx.compose.ui.platform.ComposeView r1 = (androidx.compose.ui.platform.ComposeView) r1
            if (r1 == 0) goto Lc7
            p1.i1$c r3 = p1.i1.c.f67935a
            r1.setViewCompositionStrategy(r3)
            com.apple.android.music.lyrics.e r3 = new com.apple.android.music.lyrics.e
            r3.<init>(r5, r0, r4, r6)
            H0.h r5 = new H0.h
            r6 = 1791706877(0x6acb46fd, float:1.2287359E26)
            r5.<init>(r6, r3, r2)
            r1.setContent(r5)
        Lc7:
            q8.B5 r5 = r4.f45296d
            androidx.recyclerview.widget.RecyclerView r5 = r5.f69609X
            androidx.lifecycle.C r6 = r4.getViewLifecycleOwner()
            com.apple.android.music.viewmodel.FloatingElementsViewModel r4 = r4.getFloatingElementsViewModel()
            androidx.lifecycle.H r4 = r4.getContainerBottomGradientOverlayColor()
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d(r5, r6, r4, r2)
            return
    }
}
