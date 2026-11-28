package com.apple.android.music.player.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 ^2\u00020\u0001:\u0005_`abcB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\f\u0012\n\u0018\u00010\fj\u0004\u0018\u0001`\r0\n0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\t¢\u0006\u0004\b\u001a\u0010\u000fJ-\u0010!\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00180\t¢\u0006\u0004\b$\u0010\u000fJ\u0019\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u00180\t¢\u0006\u0004\b&\u0010\u000fJ\u0019\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00180\t¢\u0006\u0004\b(\u0010\u000fJ\u0015\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020#¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020%¢\u0006\u0004\b-\u0010.J%\u00102\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\u001f¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u0004\u0018\u00010\u001b2\u0006\u00100\u001a\u00020\u001b¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u00020\u00062\b\u00106\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b7\u00108R0\u0010:\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\f\u0012\n\u0018\u00010\fj\u0004\u0018\u0001`\r0\n098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R \u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u0018098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R \u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u0018098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R \u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u0018098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010;R \u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR \u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010;R\"\u0010C\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010I\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010\u0012\"\u0004\bL\u0010MR\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020\u001f0\t8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010\u000fR%\u0010R\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010\u001f0\u001f098\u0006¢\u0006\f\n\u0004\bR\u0010;\u001a\u0004\bS\u0010TR\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020\u001f0\t8\u0006¢\u0006\f\n\u0004\bU\u0010O\u001a\u0004\bV\u0010\u000fR%\u0010W\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010\u001f0\u001f098\u0006¢\u0006\f\n\u0004\bW\u0010;\u001a\u0004\bX\u0010TR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u001f0Y8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]¨\u0006d"}, d2 = {"Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "onCleared", "()V", "Landroidx/lifecycle/H;", "Lkotlin/Pair;", "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "getLyricsResult", "()Landroidx/lifecycle/H;", "", "getCurrentLyricsAdamId", "()Ljava/lang/String;", "getCurrentLyricsId", "Lcom/apple/android/music/model/PlaybackItem;", "currentPlaybackItem", "loadLyrics", "(Lcom/apple/android/music/model/PlaybackItem;)V", "Lcom/apple/android/music/player/viewmodel/a;", "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;", "getLiveWordHighlightProperties", "", "lineId", "wordId", "wordAnimationDuration", "", "isBackgroundWord", "notifyWordHighlight", "(IIIZ)V", "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;", "getLiveShareLyricsLifetime", "Landroid/os/Bundle;", "getLiveHighlightedLineVisualProperties", "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$c;", "getLiveLyricsDeeplink", "stage", "notifyShareLyricsLifetime", "(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;)V", "visualProps", "describeHighlightedLine", "(Landroid/os/Bundle;)V", "adamId", "startMillis", "awaitPlayFromStartMillis", "setLyricsDeeplink", "(Ljava/lang/String;IZ)V", "getLyricLineIndex", "(I)Ljava/lang/Integer;", "songInfo", "buildTimeRangeToLyricsMap", "(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V", "Landroidx/lifecycle/MutableLiveData;", "mLyricsResult", "Landroidx/lifecycle/MutableLiveData;", "mShareLyricsLifetime", "mHighlightedLineViewProps", "mLyricsDeeplink", "Lcom/apple/android/music/utils/z0;", "mTimeRangeToLyricIndexMap", "Lcom/apple/android/music/utils/z0;", "mWordHighlightProps", "currentHighlightedLine", "I", "getCurrentHighlightedLine", "()I", "setCurrentHighlightedLine", "(I)V", "currentSystemLyricsLanguage", "Ljava/lang/String;", "getCurrentSystemLyricsLanguage", "setCurrentSystemLyricsLanguage", "(Ljava/lang/String;)V", "translationSelectedLiveResult", "Landroidx/lifecycle/H;", "getTranslationSelectedLiveResult", "kotlin.jvm.PlatformType", "translationAvailableLiveResult", "getTranslationAvailableLiveResult", "()Landroidx/lifecycle/MutableLiveData;", "pronunciationSelectedLiveResult", "getPronunciationSelectedLiveResult", "pronunciationAvailableLiveResult", "getPronunciationAvailableLiveResult", "Landroidx/lifecycle/MediatorLiveData;", "translationOrPronunciationSelectedLiveResult", "Landroidx/lifecycle/MediatorLiveData;", "getTranslationOrPronunciationSelectedLiveResult", "()Landroidx/lifecycle/MediatorLiveData;", "Companion", "b", "d", "c", "e", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerLyricsViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.b Companion = null;
    private static final java.lang.String TAG = "PlayerLyricsViewModel";
    private int currentHighlightedLine;
    private java.lang.String currentSystemLyricsLanguage;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.a<android.os.Bundle>> mHighlightedLineViewProps;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.a<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.c>> mLyricsDeeplink;
    private final androidx.lifecycle.MutableLiveData<kotlin.Pair<com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr, java.lang.Exception>> mLyricsResult;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.a<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d>> mShareLyricsLifetime;
    private final com.apple.android.music.utils.C4187z0<java.lang.Integer, java.lang.Integer> mTimeRangeToLyricIndexMap;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.a<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.e>> mWordHighlightProps;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> pronunciationAvailableLiveResult;
    private final androidx.lifecycle.H<java.lang.Boolean> pronunciationSelectedLiveResult;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> translationAvailableLiveResult;
    private final androidx.lifecycle.MediatorLiveData<java.lang.Boolean> translationOrPronunciationSelectedLiveResult;
    private final androidx.lifecycle.H<java.lang.Boolean> translationSelectedLiveResult;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f47117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b f47118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f47119c;

        public a(java.lang.String r1, com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f47117a = r1
                r0.f47118b = r2
                r0.f47119c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$a r5 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.a) r5
                java.lang.String r1 = r5.f47117a
                java.lang.String r3 = r4.f47117a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b r1 = r4.f47118b
                com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b r3 = r5.f47118b
                if (r1 == r3) goto L1e
                return r2
            L1e:
                int r4 = r4.f47119c
                int r5 = r5.f47119c
                if (r4 == r5) goto L25
                return r2
            L25:
                return r0
        }

        public final int hashCode() {
                r2 = this;
                java.lang.String r0 = r2.f47117a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b r1 = r2.f47118b
                if (r1 != 0) goto Le
                r1 = 0
                goto L12
            Le:
                int r1 = r1.hashCode()
            L12:
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r2 = r2.f47119c
                int r2 = java.lang.Integer.hashCode(r2)
                int r2 = r2 + r0
                return r2
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AgentProperties(agentId="
                r0.<init>(r1)
                java.lang.String r1 = r2.f47117a
                r0.append(r1)
                java.lang.String r1 = ", agentType="
                r0.append(r1)
                com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b r1 = r2.f47118b
                r0.append(r1)
                java.lang.String r1 = ", textAlignment="
                r0.append(r1)
                int r2 = r2.f47119c
                java.lang.String r1 = ")"
                java.lang.String r2 = G8.m.b(r2, r1, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f47120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f47121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f47122c;

        public c(java.lang.String r1, int r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f47120a = r1
                r0.f47121b = r2
                r0.f47122c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$c r5 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.c) r5
                java.lang.String r1 = r5.f47120a
                java.lang.String r3 = r4.f47120a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                int r1 = r4.f47121b
                int r3 = r5.f47121b
                if (r1 == r3) goto L1e
                return r2
            L1e:
                boolean r4 = r4.f47122c
                boolean r5 = r5.f47122c
                if (r4 == r5) goto L25
                return r2
            L25:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.f47120a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                int r2 = r3.f47121b
                int r0 = I.W.a(r2, r0, r1)
                boolean r3 = r3.f47122c
                int r3 = java.lang.Boolean.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "LyricsDeeplink(adamId="
                r0.<init>(r1)
                java.lang.String r1 = r2.f47120a
                r0.append(r1)
                java.lang.String r1 = ", startMillis="
                r0.append(r1)
                int r1 = r2.f47121b
                r0.append(r1)
                java.lang.String r1 = ", awaitPlayFromStartMillis="
                r0.append(r1)
                boolean r2 = r2.f47122c
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum d extends java.lang.Enum<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d[] $VALUES = null;
        public static final com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d LAUNCHING = null;
        public static final com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d REQUEST_TRANSITION_PROPERTIES = null;
        public static final com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d VISIBLE = null;

        static {
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d r0 = new com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d
                java.lang.String r1 = "LAUNCHING"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d.LAUNCHING = r0
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d r1 = new com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d
                java.lang.String r2 = "REQUEST_TRANSITION_PROPERTIES"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d.REQUEST_TRANSITION_PROPERTIES = r1
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d r2 = new com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d
                java.lang.String r3 = "VISIBLE"
                r4 = 2
                r2.<init>(r3, r4)
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d.VISIBLE = r2
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d[] r0 = new com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d[]{r0, r1, r2}
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d.$ENTRIES = r0
                return
        }

        public d() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d> r0 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d r1 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d) r1
                return r1
        }

        public static com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d[] values() {
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d[] r0 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d[] r0 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f47123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f47124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f47125c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f47126d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f47127e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f47128f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f47129g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f47130h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public androidx.databinding.ViewDataBinding f47131i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final androidx.databinding.ViewDataBinding f47132j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public java.util.ArrayList f47133k;
        public java.lang.Integer l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f47134m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final java.util.LinkedHashMap f47135n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public android.animation.Animator f47136o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final F.C1094b<android.animation.Animator> f47137p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f47138q;

        public e(int r2, int r3, java.lang.String r4, int r5, int r6, int r7, int r8, boolean r9, androidx.databinding.ViewDataBinding r10, androidx.databinding.ViewDataBinding r11) {
                r1 = this;
                java.lang.String r0 = "wordText"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.f47123a = r2
                r1.f47124b = r3
                r1.f47125c = r4
                r1.f47126d = r5
                r1.f47127e = r6
                r1.f47128f = r7
                r1.f47129g = r8
                r1.f47130h = r9
                r1.f47131i = r10
                r1.f47132j = r11
                java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
                r2.<init>()
                r1.f47135n = r2
                F.b r2 = new F.b
                r3 = 0
                r2.<init>(r3)
                r1.f47137p = r2
                return
        }

        public /* synthetic */ e(int r14, int r15, java.lang.String r16, int r17, int r18, boolean r19, p338q8.K9 r20, p338q8.I9 r21, int r22) {
                r13 = this;
                r0 = r22
                r1 = r0 & 4
                if (r1 == 0) goto La
                java.lang.String r1 = ""
                r5 = r1
                goto Lc
            La:
                r5 = r16
            Lc:
                r1 = r0 & 8
                if (r1 == 0) goto L13
                r1 = 0
                r6 = r1
                goto L15
            L13:
                r6 = r17
            L15:
                java.lang.CharSequence r1 = Gj.A.k0(r5)
                java.lang.String r1 = r1.toString()
                int r9 = r1.length()
                r1 = r0 & 256(0x100, float:3.59E-43)
                r2 = 0
                if (r1 == 0) goto L28
                r11 = r2
                goto L2a
            L28:
                r11 = r20
            L2a:
                r0 = r0 & 512(0x200, float:7.17E-43)
                if (r0 == 0) goto L30
                r12 = r2
                goto L32
            L30:
                r12 = r21
            L32:
                r8 = r18
                r2 = r13
                r3 = r14
                r4 = r15
                r7 = r18
                r10 = r19
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                return
        }

        public final void a() {
                r6 = this;
                r0 = 1
                r6.f47138q = r0
                F.b<android.animation.Animator> r0 = r6.f47137p
                boolean r1 = r0.isEmpty()
                if (r1 != 0) goto L42
                int r1 = r0.f3586c
                int r1 = r1 + (-1)
                if (r1 < 0) goto L42
            L11:
                int r2 = r1 + (-1)
                java.lang.Object[] r3 = r0.f3585b
                r3 = r3[r1]
                android.animation.Animator r3 = (android.animation.Animator) r3
                boolean r4 = r3 instanceof N7.c
                r5 = 0
                if (r4 == 0) goto L22
                r4 = r3
                N7.c r4 = (N7.c) r4
                goto L23
            L22:
                r4 = r5
            L23:
                if (r4 == 0) goto L29
                java.lang.Object r5 = r4.getTag()
            L29:
                java.lang.String r4 = "KARAOKE_WORD_LIFT_TAG"
                boolean r4 = kotlin.jvm.internal.l.c(r5, r4)
                if (r4 == 0) goto L3d
                if (r3 == 0) goto L36
                r3.cancel()
            L36:
                int r3 = r0.f3586c
                if (r1 >= r3) goto L3d
                r0.d(r1)
            L3d:
                if (r2 >= 0) goto L40
                goto L42
            L40:
                r1 = r2
                goto L11
            L42:
                r0 = 0
                r6.f47138q = r0
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.e
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$e r5 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.e) r5
                int r1 = r5.f47123a
                int r3 = r4.f47123a
                if (r3 == r1) goto L13
                return r2
            L13:
                int r1 = r4.f47124b
                int r3 = r5.f47124b
                if (r1 == r3) goto L1a
                return r2
            L1a:
                java.lang.String r1 = r4.f47125c
                java.lang.String r3 = r5.f47125c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L25
                return r2
            L25:
                int r1 = r4.f47126d
                int r3 = r5.f47126d
                if (r1 == r3) goto L2c
                return r2
            L2c:
                int r1 = r4.f47127e
                int r3 = r5.f47127e
                if (r1 == r3) goto L33
                return r2
            L33:
                int r1 = r4.f47128f
                int r3 = r5.f47128f
                if (r1 == r3) goto L3a
                return r2
            L3a:
                int r1 = r4.f47129g
                int r3 = r5.f47129g
                if (r1 == r3) goto L41
                return r2
            L41:
                boolean r1 = r4.f47130h
                boolean r3 = r5.f47130h
                if (r1 == r3) goto L48
                return r2
            L48:
                androidx.databinding.ViewDataBinding r1 = r4.f47131i
                androidx.databinding.ViewDataBinding r3 = r5.f47131i
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L53
                return r2
            L53:
                androidx.databinding.ViewDataBinding r4 = r4.f47132j
                androidx.databinding.ViewDataBinding r5 = r5.f47132j
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L5e
                return r2
            L5e:
                return r0
        }

        public final int hashCode() {
                r4 = this;
                int r0 = r4.f47123a
                int r0 = java.lang.Integer.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                int r2 = r4.f47124b
                int r0 = I.W.a(r2, r0, r1)
                java.lang.String r2 = r4.f47125c
                int r0 = J3.C.a(r0, r1, r2)
                int r2 = r4.f47126d
                int r0 = I.W.a(r2, r0, r1)
                int r2 = r4.f47127e
                int r0 = I.W.a(r2, r0, r1)
                int r2 = r4.f47128f
                int r0 = I.W.a(r2, r0, r1)
                int r2 = r4.f47129g
                int r0 = I.W.a(r2, r0, r1)
                boolean r2 = r4.f47130h
                int r0 = F9.j.b(r0, r1, r2)
                androidx.databinding.ViewDataBinding r2 = r4.f47131i
                r3 = 0
                if (r2 != 0) goto L3a
                r2 = r3
                goto L3e
            L3a:
                int r2 = r2.hashCode()
            L3e:
                int r0 = r0 + r2
                int r0 = r0 * r1
                androidx.databinding.ViewDataBinding r4 = r4.f47132j
                if (r4 != 0) goto L45
                goto L49
            L45:
                int r3 = r4.hashCode()
            L49:
                int r0 = r0 + r3
                return r0
        }

        public final java.lang.String toString() {
                r7 = this;
                int r0 = r7.f47128f
                int r1 = r7.f47129g
                androidx.databinding.ViewDataBinding r2 = r7.f47131i
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "WordProperties(lineId="
                r3.<init>(r4)
                int r4 = r7.f47123a
                r3.append(r4)
                java.lang.String r4 = ", wordId="
                r3.append(r4)
                int r4 = r7.f47124b
                r3.append(r4)
                java.lang.String r4 = ", wordText="
                r3.append(r4)
                java.lang.String r4 = r7.f47125c
                r3.append(r4)
                java.lang.String r4 = ", begin="
                r3.append(r4)
                int r4 = r7.f47126d
                r3.append(r4)
                java.lang.String r4 = ", duration="
                r3.append(r4)
                int r4 = r7.f47127e
                java.lang.String r5 = ", cumulativeDuration="
                java.lang.String r6 = ", cumulativeWordLength="
                I3.C1283d.f(r3, r4, r5, r0, r6)
                r3.append(r1)
                java.lang.String r0 = ", isBackground="
                r3.append(r0)
                boolean r0 = r7.f47130h
                r3.append(r0)
                java.lang.String r0 = ", wordBinding="
                r3.append(r0)
                r3.append(r2)
                java.lang.String r0 = ", bgWordBinding="
                r3.append(r0)
                androidx.databinding.ViewDataBinding r7 = r7.f47132j
                r3.append(r7)
                java.lang.String r7 = ")"
                r3.append(r7)
                java.lang.String r7 = r3.toString()
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$loadLyrics$1", f = "PlayerLyricsViewModel.kt", l = {195}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47139a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.viewmodel.PlayerLyricsViewModel f47140b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f47141c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String[] f47142d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f47143e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String[] f47144f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.PlaybackItem f47145g;

        public f(com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r1, long r2, java.lang.String[] r4, long r5, java.lang.String[] r7, com.apple.android.music.model.PlaybackItem r8, kotlin.coroutines.Continuation<? super com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.f> r9) {
                r0 = this;
                r0.f47140b = r1
                r0.f47141c = r2
                r0.f47142d = r4
                r0.f47143e = r5
                r0.f47144f = r7
                r0.f47145g = r8
                r1 = 2
                r0.<init>(r1, r9)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r11, kotlin.coroutines.Continuation<?> r12) {
                r10 = this;
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$f r0 = new com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$f
                java.lang.String[] r7 = r10.f47144f
                com.apple.android.music.model.PlaybackItem r8 = r10.f47145g
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r1 = r10.f47140b
                long r2 = r10.f47141c
                java.lang.String[] r4 = r10.f47142d
                long r5 = r10.f47143e
                r9 = r12
                r0.<init>(r1, r2, r4, r5, r7, r8, r9)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$f r0 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r16) {
                r15 = this;
                java.lang.String r0 = "loadLyrics(): Cannot cache lyrics: currentPlaybackItem ("
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r15.f47139a
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r3 = r15.f47140b
                com.apple.android.music.model.PlaybackItem r4 = r15.f47145g
                r5 = 1
                r6 = 0
                if (r2 == 0) goto L22
                if (r2 != r5) goto L1a
                p020ai.r.b(r16)     // Catch: java.lang.Exception -> L16
                r15 = r16
                goto L51
            L16:
                r0 = move-exception
                r15 = r0
                goto Ldc
            L1a:
                java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r15.<init>(r0)
                throw r15
            L22:
                p020ai.r.b(r16)
                gc.d r2 = p144gc.d.d()     // Catch: java.lang.Exception -> L16
                android.app.Application r7 = r3.getApplication()     // Catch: java.lang.Exception -> L16
                android.content.Context r7 = r7.getApplicationContext()     // Catch: java.lang.Exception -> L16
                r2.getClass()     // Catch: java.lang.Exception -> L16
                boolean r2 = p144gc.d.c(r7)     // Catch: java.lang.Exception -> L16
                if (r2 == 0) goto La9
                com.apple.android.music.ttml.f r7 = new com.apple.android.music.ttml.f     // Catch: java.lang.Exception -> L16
                r7.<init>()     // Catch: java.lang.Exception -> L16
                long r8 = r15.f47141c     // Catch: java.lang.Exception -> L16
                java.lang.String[] r10 = r15.f47142d     // Catch: java.lang.Exception -> L16
                long r11 = r15.f47143e     // Catch: java.lang.Exception -> L16
                java.lang.String[] r13 = r15.f47144f     // Catch: java.lang.Exception -> L16
                r15.f47139a = r5     // Catch: java.lang.Exception -> L16
                r14 = r15
                java.io.Serializable r15 = r7.e(r8, r10, r11, r13, r14)     // Catch: java.lang.Exception -> L16
                if (r15 != r1) goto L51
                return r1
            L51:
                kotlin.Pair r15 = (kotlin.Pair) r15     // Catch: java.lang.Exception -> L16
                java.lang.Object r1 = r15.component1()     // Catch: java.lang.Exception -> L16
                com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r1 = (com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr) r1     // Catch: java.lang.Exception -> L16
                java.lang.Object r15 = r15.component2()     // Catch: java.lang.Exception -> L16
                com.apple.android.music.mediaapi.models.MediaEntity r15 = (com.apple.android.music.mediaapi.models.MediaEntity) r15     // Catch: java.lang.Exception -> L16
                boolean r2 = r4.isDownloaded()     // Catch: java.lang.Exception -> L16
                if (r2 == 0) goto Lc1
                boolean r2 = r4.hasLyrics()     // Catch: java.lang.Exception -> L16
                if (r2 == 0) goto Lc1
                if (r15 == 0) goto Lc1
                java.lang.String r2 = r4.getTitle()     // Catch: java.lang.Exception -> L16
                boolean r5 = r4 instanceof com.apple.android.music.model.BaseContentItem     // Catch: java.lang.Exception -> L16
                if (r5 == 0) goto L8c
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.access$getTAG$cp()     // Catch: java.lang.Exception -> L16
                D8.f r0 = D8.f.f2775a     // Catch: java.lang.Exception -> L16
                D8.b r2 = new D8.b     // Catch: java.lang.Exception -> L16
                com.apple.android.music.model.BaseContentItem r4 = (com.apple.android.music.model.BaseContentItem) r4     // Catch: java.lang.Exception -> L16
                java.lang.String r15 = p474x9.a2.d(r15)     // Catch: java.lang.Exception -> L16
                r2.<init>(r4, r15)     // Catch: java.lang.Exception -> L16
                r0.getClass()     // Catch: java.lang.Exception -> L16
                D8.f.b(r2)     // Catch: java.lang.Exception -> L16
                goto Lc1
            L8c:
                java.lang.String r15 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.access$getTAG$cp()     // Catch: java.lang.Exception -> L16
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L16
                r4.<init>(r0)     // Catch: java.lang.Exception -> L16
                r4.append(r2)     // Catch: java.lang.Exception -> L16
                java.lang.String r0 = ") is not a BaseContentItem"
                r4.append(r0)     // Catch: java.lang.Exception -> L16
                java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L16
                int r15 = android.util.Log.w(r15, r0)     // Catch: java.lang.Exception -> L16
                Nj.K.c(r15)     // Catch: java.lang.Exception -> L16
                goto Lc1
            La9:
                com.apple.android.music.ttml.f r0 = new com.apple.android.music.ttml.f     // Catch: java.lang.Exception -> L16
                r0.<init>()     // Catch: java.lang.Exception -> L16
                java.lang.String r7 = r4.offlineLyricsFilePath()     // Catch: java.lang.Exception -> L16
                long r8 = r15.f47141c     // Catch: java.lang.Exception -> L16
                long r10 = r15.f47143e     // Catch: java.lang.Exception -> L16
                S.M0 r12 = new S.M0     // Catch: java.lang.Exception -> L16
                r15 = 12
                r12.<init>(r4, r15)     // Catch: java.lang.Exception -> L16
                com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r1 = com.apple.android.music.ttml.f.f(r7, r8, r10, r12)     // Catch: java.lang.Exception -> L16
            Lc1:
                com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r15 = r1.get()     // Catch: java.lang.Exception -> L16
                java.lang.String r0 = r3.getCurrentSystemLyricsLanguage()     // Catch: java.lang.Exception -> L16
                r15.setScript(r0)     // Catch: java.lang.Exception -> L16
                androidx.lifecycle.MutableLiveData r15 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.access$getMLyricsResult$p(r3)     // Catch: java.lang.Exception -> L16
                kotlin.Pair r0 = new kotlin.Pair     // Catch: java.lang.Exception -> L16
                r0.<init>(r1, r6)     // Catch: java.lang.Exception -> L16
                com.apple.android.music.utils.ExtensionsKt.x(r15, r0)     // Catch: java.lang.Exception -> L16
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.access$buildTimeRangeToLyricsMap(r3, r1)     // Catch: java.lang.Exception -> L16
                goto Lf1
            Ldc:
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.access$getTAG$cp()
                r15.getMessage()
                androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.access$getMLyricsResult$p(r3)
                kotlin.Pair r1 = new kotlin.Pair
                r1.<init>(r6, r15)
                com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.access$buildTimeRangeToLyricsMap(r3, r6)
            Lf1:
                kotlin.Unit r15 = kotlin.Unit.f62964a
                return r15
        }
    }

    static {
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$b r0 = new com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$b
            r0.<init>()
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.Companion = r0
            return
    }

    public PlayerLyricsViewModel(android.app.Application r9) {
            r8 = this;
            r0 = 1
            r1 = 2
            java.lang.String r2 = "application"
            kotlin.jvm.internal.l.g(r9, r2)
            r8.<init>(r9)
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData
            r9.<init>()
            r8.mLyricsResult = r9
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData
            r9.<init>()
            r8.mShareLyricsLifetime = r9
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData
            r9.<init>()
            r8.mHighlightedLineViewProps = r9
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData
            r9.<init>()
            r8.mLyricsDeeplink = r9
            com.apple.android.music.utils.z0 r9 = new com.apple.android.music.utils.z0
            r9.<init>()
            r8.mTimeRangeToLyricIndexMap = r9
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData
            r9.<init>()
            r8.mWordHighlightProps = r9
            r9 = -1
            r8.currentHighlightedLine = r9
            java.lang.String r9 = com.apple.android.music.playback.util.LocaleUtil.getSystemLyricsLanguage()
            r8.currentSystemLyricsLanguage = r9
            ja.i0 r9 = p202ja.C5120i0.f60834a
            Qj.b0 r9 = p202ja.C5120i0.j()
            u3.a r2 = androidx.lifecycle.c0.a(r8)
            ei.e r2 = r2.f76407a
            androidx.lifecycle.CoroutineLiveData r9 = androidx.lifecycle.C2916n.b(r9, r2, r1)
            r8.translationSelectedLiveResult = r9
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r2.<init>(r3)
            r8.translationAvailableLiveResult = r2
            ja.E0 r4 = p202ja.C5120i0.h()
            O2.e$a<java.lang.Boolean> r5 = p202ja.C5120i0.f60844k
            Qj.g r4 = r4.c(r5, r3)
            ja.p0 r5 = new ja.p0
            r6 = 0
            r5.<init>(r1, r6)
            Qj.b0 r6 = new Qj.b0
            r6.<init>(r4, r5)
            u3.a r4 = androidx.lifecycle.c0.a(r8)
            ei.e r4 = r4.f76407a
            androidx.lifecycle.CoroutineLiveData r4 = androidx.lifecycle.C2916n.b(r6, r4, r1)
            r8.pronunciationSelectedLiveResult = r4
            androidx.lifecycle.MutableLiveData r5 = new androidx.lifecycle.MutableLiveData
            r5.<init>(r3)
            r8.pronunciationAvailableLiveResult = r5
            androidx.lifecycle.MediatorLiveData r3 = new androidx.lifecycle.MediatorLiveData
            r3.<init>()
            E1.k r6 = new E1.k
            r6.<init>(r3, r1, r8)
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0 r7 = new com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0
            r7.<init>(r6)
            r3.addSource(r9, r7)
            S.E0 r9 = new S.E0
            r9.<init>(r3, r0, r8)
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0 r6 = new com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0
            r6.<init>(r9)
            r3.addSource(r4, r6)
            S.H0 r9 = new S.H0
            r9.<init>(r3, r1, r8)
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0
            r1.<init>(r9)
            r3.addSource(r2, r1)
            U5.L r9 = new U5.L
            r9.<init>(r3, r0, r8)
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0 r0 = new com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0
            r0.<init>(r9)
            r3.addSource(r5, r0)
            r8.translationOrPronunciationSelectedLiveResult = r3
            return
    }

    public static /* synthetic */ kotlin.Unit a(androidx.lifecycle.MediatorLiveData r0, com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r1, java.lang.Boolean r2) {
            kotlin.Unit r0 = translationOrPronunciationSelectedLiveResult$lambda$4$lambda$3(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$buildTimeRangeToLyricsMap(com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r0, com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr r1) {
            r0.buildTimeRangeToLyricsMap(r1)
            return
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getMLyricsResult$p(com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r0) {
            androidx.lifecycle.MutableLiveData<kotlin.Pair<com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr, java.lang.Exception>> r0 = r0.mLyricsResult
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.TAG
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(androidx.lifecycle.MediatorLiveData r0, com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r1, java.lang.Boolean r2) {
            kotlin.Unit r0 = translationOrPronunciationSelectedLiveResult$lambda$4$lambda$2(r0, r1, r2)
            return r0
    }

    private final void buildTimeRangeToLyricsMap(com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr r8) {
            r7 = this;
            com.apple.android.music.utils.z0<java.lang.Integer, java.lang.Integer> r0 = r7.mTimeRangeToLyricIndexMap
            java.util.TreeMap<B extends java.lang.Comparable<? super B>, com.apple.android.music.utils.z0$b<B extends java.lang.Comparable<? super B>, V>> r0 = r0.f51493a
            r0.clear()
            if (r8 == 0) goto L4f
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r8 = r8.get()
            if (r8 == 0) goto L4f
            com.apple.android.music.ttml.javanative.model.LyricsSectionVector r8 = r8.getSections()
            if (r8 == 0) goto L4f
            com.apple.android.music.ttml.j r0 = new com.apple.android.music.ttml.j
            r0.<init>(r8)
            int r8 = r0.b()
            r1 = 0
        L1f:
            if (r1 >= r8) goto L4f
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLinePtr r2 = r0.a(r1)
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLineNative r2 = r2.get()
            com.apple.android.music.utils.z0<java.lang.Integer, java.lang.Integer> r3 = r7.mTimeRangeToLyricIndexMap
            int r4 = r2.getBegin()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r2 = r2.getEnd()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            java.util.TreeMap<B extends java.lang.Comparable<? super B>, com.apple.android.music.utils.z0$b<B extends java.lang.Comparable<? super B>, V>> r3 = r3.f51493a
            com.apple.android.music.utils.z0$b r6 = new com.apple.android.music.utils.z0$b
            r6.<init>(r2, r5)
            java.lang.Object r2 = r3.put(r4, r6)
            com.apple.android.music.utils.z0$b r2 = (com.apple.android.music.utils.C4187z0.b) r2
            int r1 = r1 + 1
            goto L1f
        L4f:
            return
    }

    public static /* synthetic */ kotlin.Unit c(androidx.lifecycle.MediatorLiveData r0, com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r1, java.lang.Boolean r2) {
            kotlin.Unit r0 = translationOrPronunciationSelectedLiveResult$lambda$4$lambda$1(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit d(androidx.lifecycle.MediatorLiveData r0, com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r1, java.lang.Boolean r2) {
            kotlin.Unit r0 = translationOrPronunciationSelectedLiveResult$lambda$4$lambda$0(r0, r1, r2)
            return r0
    }

    private static final kotlin.Unit translationOrPronunciationSelectedLiveResult$lambda$4$lambda$0(androidx.lifecycle.MediatorLiveData r1, com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r2, java.lang.Boolean r3) {
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L14
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r2.translationAvailableLiveResult
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 != 0) goto L2e
        L14:
            androidx.lifecycle.H<java.lang.Boolean> r3 = r2.pronunciationSelectedLiveResult
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 == 0) goto L30
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r2.pronunciationAvailableLiveResult
            java.lang.Object r2 = r2.getValue()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r0)
            if (r2 == 0) goto L30
        L2e:
            r2 = 1
            goto L31
        L30:
            r2 = 0
        L31:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            com.apple.android.music.utils.ExtensionsKt.x(r1, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit translationOrPronunciationSelectedLiveResult$lambda$4$lambda$1(androidx.lifecycle.MediatorLiveData r1, com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r2, java.lang.Boolean r3) {
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L14
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r2.pronunciationAvailableLiveResult
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 != 0) goto L2e
        L14:
            androidx.lifecycle.H<java.lang.Boolean> r3 = r2.translationSelectedLiveResult
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 == 0) goto L30
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r2.translationAvailableLiveResult
            java.lang.Object r2 = r2.getValue()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r0)
            if (r2 == 0) goto L30
        L2e:
            r2 = 1
            goto L31
        L30:
            r2 = 0
        L31:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            com.apple.android.music.utils.ExtensionsKt.x(r1, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit translationOrPronunciationSelectedLiveResult$lambda$4$lambda$2(androidx.lifecycle.MediatorLiveData r2, com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r3, java.lang.Boolean r4) {
            androidx.lifecycle.H<java.lang.Boolean> r0 = r3.translationSelectedLiveResult
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L14
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L2c
        L14:
            androidx.lifecycle.H<java.lang.Boolean> r4 = r3.pronunciationSelectedLiveResult
            java.lang.Object r4 = r4.getValue()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r1)
            if (r4 == 0) goto L2e
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r3.pronunciationAvailableLiveResult
            java.lang.Object r3 = r3.getValue()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r1)
            if (r3 == 0) goto L2e
        L2c:
            r3 = 1
            goto L2f
        L2e:
            r3 = 0
        L2f:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            com.apple.android.music.utils.ExtensionsKt.x(r2, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit translationOrPronunciationSelectedLiveResult$lambda$4$lambda$3(androidx.lifecycle.MediatorLiveData r2, com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r3, java.lang.Boolean r4) {
            androidx.lifecycle.H<java.lang.Boolean> r0 = r3.pronunciationSelectedLiveResult
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L14
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L2c
        L14:
            androidx.lifecycle.H<java.lang.Boolean> r4 = r3.translationSelectedLiveResult
            java.lang.Object r4 = r4.getValue()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r1)
            if (r4 == 0) goto L2e
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r3.translationAvailableLiveResult
            java.lang.Object r3 = r3.getValue()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r1)
            if (r3 == 0) goto L2e
        L2c:
            r3 = 1
            goto L2f
        L2e:
            r3 = 0
        L2f:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            com.apple.android.music.utils.ExtensionsKt.x(r2, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public final void describeHighlightedLine(android.os.Bundle r2) {
            r1 = this;
            java.lang.String r0 = "visualProps"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.a<android.os.Bundle>> r1 = r1.mHighlightedLineViewProps
            com.apple.android.music.player.viewmodel.a r0 = new com.apple.android.music.player.viewmodel.a
            r0.<init>(r2)
            r1.setValue(r0)
            return
    }

    public final int getCurrentHighlightedLine() {
            r0 = this;
            int r0 = r0.currentHighlightedLine
            return r0
    }

    public final java.lang.String getCurrentLyricsAdamId() {
            r2 = this;
            androidx.lifecycle.MutableLiveData<kotlin.Pair<com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr, java.lang.Exception>> r2 = r2.mLyricsResult
            java.lang.Object r2 = r2.getValue()
            kotlin.Pair r2 = (kotlin.Pair) r2
            if (r2 == 0) goto L25
            java.lang.Object r2 = r2.getFirst()
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r2 = (com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr) r2
            if (r2 == 0) goto L25
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r2 = r2.get()
            if (r2 == 0) goto L25
            long r0 = r2.getAdamId()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            java.lang.String r2 = r2.toString()
            return r2
        L25:
            r2 = 0
            return r2
    }

    public final java.lang.String getCurrentLyricsId() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<kotlin.Pair<com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr, java.lang.Exception>> r0 = r0.mLyricsResult
            java.lang.Object r0 = r0.getValue()
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r0.getFirst()
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = (com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr) r0
            if (r0 == 0) goto L1d
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r0 = r0.get()
            if (r0 == 0) goto L1d
            java.lang.String r0 = r0.getLyricsId()
            return r0
        L1d:
            r0 = 0
            return r0
    }

    public final java.lang.String getCurrentSystemLyricsLanguage() {
            r0 = this;
            java.lang.String r0 = r0.currentSystemLyricsLanguage
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.player.viewmodel.a<android.os.Bundle>> getLiveHighlightedLineVisualProperties() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.a<android.os.Bundle>> r0 = r0.mHighlightedLineViewProps
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.player.viewmodel.a<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.c>> getLiveLyricsDeeplink() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.a<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$c>> r0 = r0.mLyricsDeeplink
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.player.viewmodel.a<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d>> getLiveShareLyricsLifetime() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.a<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d>> r0 = r0.mShareLyricsLifetime
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.player.viewmodel.a<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.e>> getLiveWordHighlightProperties() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.a<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$e>> r0 = r0.mWordHighlightProps
            return r0
    }

    public final java.lang.Integer getLyricLineIndex(int r5) {
            r4 = this;
            com.apple.android.music.utils.z0<java.lang.Integer, java.lang.Integer> r0 = r4.mTimeRangeToLyricIndexMap
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            r0.getClass()
            java.util.TreeMap<B extends java.lang.Comparable<? super B>, com.apple.android.music.utils.z0$b<B extends java.lang.Comparable<? super B>, V>> r0 = r0.f51493a
            java.util.Map$Entry r2 = r0.floorEntry(r1)
            if (r2 == 0) goto L37
            java.lang.Object r3 = r2.getValue()
            com.apple.android.music.utils.z0$b r3 = (com.apple.android.music.utils.C4187z0.b) r3
            java.lang.Comparable r3 = r3.f51494a
            int r1 = r1.compareTo(r3)
            if (r1 > 0) goto L22
            com.apple.android.music.utils.z0$a r0 = com.apple.android.music.utils.C4187z0.a.IN_RANGE
            goto L35
        L22:
            java.lang.Object r0 = r0.lastKey()
            java.lang.Object r1 = r2.getKey()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L33
            com.apple.android.music.utils.z0$a r0 = com.apple.android.music.utils.C4187z0.a.OUT_OF_RANGE_MAX
            goto L35
        L33:
            com.apple.android.music.utils.z0$a r0 = com.apple.android.music.utils.C4187z0.a.HOLE
        L35:
            if (r0 != 0) goto L39
        L37:
            com.apple.android.music.utils.z0$a r0 = com.apple.android.music.utils.C4187z0.a.OUT_OF_RANGE_MIN
        L39:
            com.apple.android.music.utils.z0$a r1 = com.apple.android.music.utils.C4187z0.a.IN_RANGE
            if (r0 != r1) goto L4a
            com.apple.android.music.utils.z0<java.lang.Integer, java.lang.Integer> r4 = r4.mTimeRangeToLyricIndexMap
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object r4 = r4.a(r5)
            java.lang.Integer r4 = (java.lang.Integer) r4
            return r4
        L4a:
            java.util.Objects.toString(r0)
            r4 = 0
            return r4
    }

    public final androidx.lifecycle.H<kotlin.Pair<com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr, java.lang.Exception>> getLyricsResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<kotlin.Pair<com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr, java.lang.Exception>> r0 = r0.mLyricsResult
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getPronunciationAvailableLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.pronunciationAvailableLiveResult
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Boolean> getPronunciationSelectedLiveResult() {
            r0 = this;
            androidx.lifecycle.H<java.lang.Boolean> r0 = r0.pronunciationSelectedLiveResult
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getTranslationAvailableLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.translationAvailableLiveResult
            return r0
    }

    public final androidx.lifecycle.MediatorLiveData<java.lang.Boolean> getTranslationOrPronunciationSelectedLiveResult() {
            r0 = this;
            androidx.lifecycle.MediatorLiveData<java.lang.Boolean> r0 = r0.translationOrPronunciationSelectedLiveResult
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Boolean> getTranslationSelectedLiveResult() {
            r0 = this;
            androidx.lifecycle.H<java.lang.Boolean> r0 = r0.translationSelectedLiveResult
            return r0
    }

    public final void loadLyrics(com.apple.android.music.model.PlaybackItem r14) {
            r13 = this;
            java.lang.String r0 = "currentPlaybackItem"
            kotlin.jvm.internal.l.g(r14, r0)
            boolean r0 = r14.hasLyrics()
            r1 = 0
            if (r0 != 0) goto L23
            boolean r0 = r14.hasCustomLyrics()
            if (r0 != 0) goto L23
            r14.getId()
            androidx.lifecycle.MutableLiveData<kotlin.Pair<com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr, java.lang.Exception>> r14 = r13.mLyricsResult
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r1, r1)
            com.apple.android.music.utils.ExtensionsKt.x(r14, r0)
            r13.buildTimeRangeToLyricsMap(r1)
            return
        L23:
            java.lang.String r0 = r14.getId()
            long r4 = java.lang.Long.parseLong(r0)
            long r7 = r14.getQueueId()
            java.lang.String r0 = r13.currentSystemLyricsLanguage
            java.lang.String[] r6 = new java.lang.String[]{r0}
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.util.List r2 = com.apple.android.music.playback.util.LocaleUtil.getSystemLyricsScripts()
            r3 = 0
            if (r2 == 0) goto L86
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r9 = new java.util.ArrayList
            r10 = 10
            int r10 = p042bi.p.A(r2, r10)
            r9.<init>(r10)
            java.util.Iterator r2 = r2.iterator()
        L51:
            boolean r10 = r2.hasNext()
            if (r10 == 0) goto L79
            java.lang.Object r10 = r2.next()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r11 = r0.getLanguage()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r11)
            java.lang.String r11 = "-"
            r12.append(r11)
            r12.append(r10)
            java.lang.String r10 = r12.toString()
            r9.add(r10)
            goto L51
        L79:
            java.lang.String[] r0 = new java.lang.String[r3]
            java.lang.Object[] r0 = r9.toArray(r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            if (r0 != 0) goto L84
            goto L86
        L84:
            r9 = r0
            goto L89
        L86:
            java.lang.String[] r0 = new java.lang.String[r3]
            goto L84
        L89:
            u3.a r0 = androidx.lifecycle.c0.a(r13)
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$f r2 = new com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$f
            r11 = 0
            r3 = r13
            r10 = r14
            r2.<init>(r3, r4, r6, r7, r9, r10, r11)
            r13 = 3
            Nj.C1699g.c(r0, r1, r1, r2, r13)
            return
    }

    public final void notifyShareLyricsLifetime(com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d r2) {
            r1 = this;
            java.lang.String r0 = "stage"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.a<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d>> r1 = r1.mShareLyricsLifetime
            com.apple.android.music.player.viewmodel.a r0 = new com.apple.android.music.player.viewmodel.a
            r0.<init>(r2)
            r1.setValue(r0)
            return
    }

    public final void notifyWordHighlight(int r12, int r13, int r14, boolean r15) {
            r11 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.a<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$e>> r11 = r11.mWordHighlightProps
            com.apple.android.music.player.viewmodel.a r0 = new com.apple.android.music.player.viewmodel.a
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$e r1 = new com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$e
            r8 = 0
            r9 = 0
            r4 = 0
            r5 = 0
            r10 = 876(0x36c, float:1.228E-42)
            r2 = r12
            r3 = r13
            r6 = r14
            r7 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0.<init>(r1)
            r11.setValue(r0)
            return
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r3 = this;
            super.onCleared()
            androidx.lifecycle.MutableLiveData<kotlin.Pair<com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr, java.lang.Exception>> r0 = r3.mLyricsResult
            kotlin.Pair r1 = new kotlin.Pair
            r2 = 0
            r1.<init>(r2, r2)
            com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
            androidx.lifecycle.MediatorLiveData<java.lang.Boolean> r0 = r3.translationOrPronunciationSelectedLiveResult
            androidx.lifecycle.H<java.lang.Boolean> r1 = r3.translationSelectedLiveResult
            r0.removeSource(r1)
            androidx.lifecycle.H<java.lang.Boolean> r1 = r3.pronunciationSelectedLiveResult
            r0.removeSource(r1)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r3.translationAvailableLiveResult
            r0.removeSource(r1)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r3.pronunciationAvailableLiveResult
            r0.removeSource(r3)
            return
    }

    public final void setCurrentHighlightedLine(int r1) {
            r0 = this;
            r0.currentHighlightedLine = r1
            return
    }

    public final void setCurrentSystemLyricsLanguage(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.currentSystemLyricsLanguage = r2
            return
    }

    public final void setLyricsDeeplink(java.lang.String r3, int r4, boolean r5) {
            r2 = this;
            java.lang.String r0 = "adamId"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.a<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$c>> r2 = r2.mLyricsDeeplink
            com.apple.android.music.player.viewmodel.a r0 = new com.apple.android.music.player.viewmodel.a
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$c r1 = new com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$c
            r1.<init>(r3, r4, r5)
            r0.<init>(r1)
            r2.setValue(r0)
            return
    }
}
