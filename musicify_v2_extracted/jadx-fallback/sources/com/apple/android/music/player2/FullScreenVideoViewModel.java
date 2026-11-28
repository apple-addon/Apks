package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u0000 ¶\u00012\u00020\u0001:\u0006·\u0001¸\u0001¹\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\bJ'\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b\t\u0010&J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b\n\u0010&J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b\u0013\u0010&J)\u0010*\u001a\u00020\u00062\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'2\b\u0010)\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b\"\u0010.R;\u00106\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R;\u0010:\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b7\u00101\u001a\u0004\b8\u00103\"\u0004\b9\u00105R/\u0010@\u001a\u0004\u0018\u00010\u001a2\b\u0010/\u001a\u0004\u0018\u00010\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b;\u00101\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR*\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR*\u0010M\u001a\u00020K2\u0006\u0010L\u001a\u00020K8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bM\u0010O\"\u0004\bP\u0010QR+\u0010U\u001a\u00020K2\u0006\u0010/\u001a\u00020K8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bR\u00101\u001a\u0004\bS\u0010O\"\u0004\bT\u0010QR+\u0010\\\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R+\u0010a\u001a\u00020$2\u0006\u0010/\u001a\u00020$8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b]\u00101\u001a\u0004\b^\u0010_\"\u0004\b`\u0010&R+\u0010e\u001a\u00020$2\u0006\u0010/\u001a\u00020$8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bb\u00101\u001a\u0004\bc\u0010_\"\u0004\bd\u0010&R+\u0010g\u001a\u00020K2\u0006\u0010/\u001a\u00020K8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bf\u00101\u001a\u0004\bg\u0010O\"\u0004\bh\u0010QR\"\u0010k\u001a\u0010\u0012\f\u0012\n j*\u0004\u0018\u00010K0K0i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001d\u0010n\u001a\b\u0012\u0004\u0012\u00020K0m8\u0006¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR+\u0010s\u001a\u00020K2\u0006\u0010/\u001a\u00020K8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\br\u00101\u001a\u0004\bs\u0010O\"\u0004\bt\u0010QR+\u0010v\u001a\u00020K2\u0006\u0010/\u001a\u00020K8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bu\u00101\u001a\u0004\bv\u0010O\"\u0004\bw\u0010QR+\u0010{\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bx\u0010W\u001a\u0004\by\u0010Y\"\u0004\bz\u0010[R+\u0010}\u001a\u00020K2\u0006\u0010/\u001a\u00020K8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b|\u00101\u001a\u0004\b}\u0010O\"\u0004\b~\u0010QR.\u0010\u0082\u0001\u001a\u00020K2\u0006\u0010/\u001a\u00020K8B@BX\u0082\u008e\u0002¢\u0006\u0014\n\u0004\b\u007f\u00101\u001a\u0005\b\u0080\u0001\u0010O\"\u0005\b\u0081\u0001\u0010QR1\u0010\u0088\u0001\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u000b8B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0005\b\u0087\u0001\u0010\u000eR+\u0010\u008a\u0001\u001a\u00030\u0089\u00012\u0007\u0010L\u001a\u00030\u0089\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0A8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010CR \u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0D8\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010F\u001a\u0005\b\u0090\u0001\u0010HR/\u0010\u0094\u0001\u001a\u00020K2\u0006\u0010/\u001a\u00020K8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0091\u0001\u00101\u001a\u0005\b\u0092\u0001\u0010O\"\u0005\b\u0093\u0001\u0010QR\u001c\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001c\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0097\u0001R\u001c\u0010\u009a\u0001\u001a\u00070\u0099\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001a\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0017\u0010¢\u0001\u001a\u0005\u0018\u00010\u009f\u00018F¢\u0006\b\u001a\u0006\b \u0001\u0010¡\u0001R7\u0010¥\u0001\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'2\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b£\u0001\u00103\"\u0005\b¤\u0001\u00105R7\u0010¨\u0001\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'2\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¦\u0001\u00103\"\u0005\b§\u0001\u00105R+\u0010«\u0001\u001a\u0004\u0018\u00010\u001a2\b\u0010L\u001a\u0004\u0018\u00010\u001a8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b©\u0001\u0010=\"\u0005\bª\u0001\u0010?R'\u0010¬\u0001\u001a\u00020K2\u0006\u0010L\u001a\u00020K8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¬\u0001\u0010O\"\u0005\b\u00ad\u0001\u0010QR'\u0010®\u0001\u001a\u00020K2\u0006\u0010L\u001a\u00020K8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b®\u0001\u0010O\"\u0005\b¯\u0001\u0010QR'\u0010²\u0001\u001a\u00020K2\u0006\u0010L\u001a\u00020K8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b°\u0001\u0010O\"\u0005\b±\u0001\u0010QR(\u0010µ\u0001\u001a\u00020\u000b2\u0006\u0010L\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0006\b³\u0001\u0010\u0086\u0001\"\u0005\b´\u0001\u0010\u000e¨\u0006º\u0001"}, d2 = {"Lcom/apple/android/music/player2/FullScreenVideoViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "onCleared", "()V", "resetFadePlayerControlsJob", "cancelFadePlayerControlsJob", "", "millis", "notifyPlaybackPosition", "(J)V", "Lkotlin/Function0;", "obtainPlaybackPosition", "resetIncrementPlaybackPositionJob", "(Loi/a;)V", "cancelIncrementPlaybackPositionJob", "", "currentVolume", "minVolume", "maxVolume", "getVolumeAsset", "(III)I", "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;", "desiredTrack", "getAvailableTrack", "(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;", "Landroid/view/accessibility/CaptioningManager$CaptionStyle;", "userStyle", "", "fontScale", "setCaptionStyle", "(Landroid/view/accessibility/CaptioningManager$CaptionStyle;Ljava/lang/Float;)V", "", "reason", "(Ljava/lang/String;)V", "", "tracks", "selectedTrack", "sortTracks", "(Ljava/util/List;Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V", "Lcom/apple/android/music/player2/a;", "styleInfo", "(Lcom/apple/android/music/player2/a;)V", "<set-?>", "languageTracksState$delegate", "Lz0/t0;", "getLanguageTracksState", "()Ljava/util/List;", "setLanguageTracksState", "(Ljava/util/List;)V", "languageTracksState", "subtitleTracksState$delegate", "getSubtitleTracksState", "setSubtitleTracksState", "subtitleTracksState", "selectedSubtitleTrackState$delegate", "getSelectedSubtitleTrackState", "()Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;", "setSelectedSubtitleTrackState", "(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V", "selectedSubtitleTrackState", "LQj/j0;", "selectedSubtitleStyleState", "LQj/j0;", "LQj/x0;", "selectedSubtitleStyle", "LQj/x0;", "getSelectedSubtitleStyle", "()LQj/x0;", "setSelectedSubtitleStyle", "(LQj/x0;)V", "", "value", "isTableTopPosture", "Z", "()Z", "setTableTopPosture", "(Z)V", "showBottomSheet$delegate", "getShowBottomSheet", "setShowBottomSheet", "showBottomSheet", "bottomSheetMenuId$delegate", "Lz0/r0;", "getBottomSheetMenuId", "()I", "setBottomSheetMenuId", "(I)V", "bottomSheetMenuId", "mediaTitle$delegate", "getMediaTitle", "()Ljava/lang/String;", "setMediaTitle", "mediaTitle", "mediaSubtitle$delegate", "getMediaSubtitle", "setMediaSubtitle", "mediaSubtitle", "isPauseDisplayedState$delegate", "isPauseDisplayedState", "setPauseDisplayedState", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "isMediaPlayingMutableData", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/H;", "observableIsMediaPlaying", "Landroidx/lifecycle/H;", "getObservableIsMediaPlaying", "()Landroidx/lifecycle/H;", "isPlaybackSuppressedState$delegate", "isPlaybackSuppressedState", "setPlaybackSuppressedState", "isPiPSupported$delegate", "isPiPSupported", "setPiPSupported", "volumeVectorResId$delegate", "getVolumeVectorResId", "setVolumeVectorResId", "volumeVectorResId", "isMuteDisplayed$delegate", "isMuteDisplayed", "setMuteDisplayed", "arePlayerControlsVisibleState$delegate", "getArePlayerControlsVisibleState", "setArePlayerControlsVisibleState", "arePlayerControlsVisibleState", "totalDurationState$delegate", "Lz0/s0;", "getTotalDurationState", "()J", "setTotalDurationState", "totalDurationState", "Lcom/apple/android/music/utils/U0;", "formattedTimePattern", "Lcom/apple/android/music/utils/U0;", "getFormattedTimePattern", "()Lcom/apple/android/music/utils/U0;", "playbackPositionFlow", "playbackPositionMillis", "getPlaybackPositionMillis", "disableScrubbing$delegate", "getDisableScrubbing", "setDisableScrubbing", "disableScrubbing", "LNj/r0;", "fadePlayerControlsJob", "LNj/r0;", "incrementPlaybackPositionJob", "Lcom/apple/android/music/player2/FullScreenVideoViewModel$c;", "captionsListener", "Lcom/apple/android/music/player2/FullScreenVideoViewModel$c;", "Landroid/view/accessibility/CaptioningManager;", "captionMgr", "Landroid/view/accessibility/CaptioningManager;", "LJ4/x;", "getMediaBrowser", "()LJ4/x;", "mediaBrowser", "getLanguageTracks", "setLanguageTracks", "languageTracks", "getSubtitleTracks", "setSubtitleTracks", "subtitleTracks", "getSelectedSubtitleTrack", "setSelectedSubtitleTrack", "selectedSubtitleTrack", "isPauseDisplayed", "setPauseDisplayed", "isPlaybackSuppressed", "setPlaybackSuppressed", "getArePlayerControlsVisible", "setArePlayerControlsVisible", "arePlayerControlsVisible", "getTotalDurationMillis", "setTotalDurationMillis", "totalDurationMillis", "Companion", "a", "b", "c", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FullScreenVideoViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.player2.FullScreenVideoViewModel.a Companion = null;
    private static final long FADE_PLAYER_CONTROLS_START_DELAY_MS = 3000;
    private static final long INCREMENT_PLAYBACK_POSITION_PERIOD_MS = 200;
    private static final java.lang.String TAG = "FullScreenVideoViewModel";
    private static final com.apple.android.music.player2.FullScreenVideoViewModel.b TRACK_COMPARATOR_FACTORY = null;
    private final p506z0.InterfaceC7000t0 arePlayerControlsVisibleState$delegate;
    private final p506z0.InterfaceC6996r0 bottomSheetMenuId$delegate;
    private final android.view.accessibility.CaptioningManager captionMgr;
    private final com.apple.android.music.player2.FullScreenVideoViewModel.c captionsListener;
    private final p506z0.InterfaceC7000t0 disableScrubbing$delegate;
    private Nj.InterfaceC1721r0 fadePlayerControlsJob;
    private com.apple.android.music.utils.U0 formattedTimePattern;
    private Nj.InterfaceC1721r0 incrementPlaybackPositionJob;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> isMediaPlayingMutableData;
    private final p506z0.InterfaceC7000t0 isMuteDisplayed$delegate;
    private final p506z0.InterfaceC7000t0 isPauseDisplayedState$delegate;
    private final p506z0.InterfaceC7000t0 isPiPSupported$delegate;
    private final p506z0.InterfaceC7000t0 isPlaybackSuppressedState$delegate;
    private boolean isTableTopPosture;
    private final p506z0.InterfaceC7000t0 languageTracksState$delegate;
    private final p506z0.InterfaceC7000t0 mediaSubtitle$delegate;
    private final p506z0.InterfaceC7000t0 mediaTitle$delegate;
    private final androidx.lifecycle.H<java.lang.Boolean> observableIsMediaPlaying;
    private final Qj.j0<java.lang.Long> playbackPositionFlow;
    private final Qj.x0<java.lang.Long> playbackPositionMillis;
    private Qj.x0<com.apple.android.music.player2.C3980a> selectedSubtitleStyle;
    private final Qj.j0<com.apple.android.music.player2.C3980a> selectedSubtitleStyleState;
    private final p506z0.InterfaceC7000t0 selectedSubtitleTrackState$delegate;
    private final p506z0.InterfaceC7000t0 showBottomSheet$delegate;
    private final p506z0.InterfaceC7000t0 subtitleTracksState$delegate;
    private final p506z0.InterfaceC6998s0 totalDurationState$delegate;
    private final p506z0.InterfaceC6996r0 volumeVectorResId$delegate;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final java.lang.Object f47245c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.playback.model.MediaPlayerTrackInfo f47246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.Locale f47247b;

        static {
                r0 = 4
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                r1 = 1
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                kotlin.Pair r2 = new kotlin.Pair
                r2.<init>(r0, r1)
                r0 = 3
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                r1 = 2
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                kotlin.Pair r3 = new kotlin.Pair
                r3.<init>(r0, r1)
                kotlin.Pair[] r0 = new kotlin.Pair[]{r2, r3}
                java.util.Map r0 = p042bi.H.s(r0)
                com.apple.android.music.player2.FullScreenVideoViewModel.b.f47245c = r0
                return
        }

        public final com.apple.android.music.player2.C3995l a() {
                r7 = this;
                java.text.Collator r0 = java.text.Collator.getInstance()
                java.util.Locale r1 = r7.f47247b
                java.lang.String r1 = r1.toLanguageTag()
                java.util.Locale r2 = r7.f47247b
                java.lang.String r2 = r2.getLanguage()
                com.apple.android.music.playback.model.MediaPlayerTrackInfo r7 = r7.f47246a
                if (r7 != 0) goto L52
                java.util.concurrent.atomic.AtomicReference<ja.l$a> r3 = p202ja.C5125l.f60877j
                java.lang.Object r7 = r3.get()
                ja.l$a r7 = (p202ja.C5125l.a) r7
                if (r7 == 0) goto L21
                com.apple.android.music.playback.model.MediaPlayerTrackInfo r7 = r7.f60878a
                goto L52
            L21:
                Xj.c r7 = Nj.Y.f13596a
                Xj.b r7 = Xj.b.f26480b
                ja.m r4 = new ja.m
                r5 = 2
                r6 = 0
                r4.<init>(r5, r6)
                java.lang.Object r7 = Nj.C1699g.d(r7, r4)
                r4 = r7
                com.apple.android.music.playback.model.MediaPlayerTrackInfo r4 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r4
                ja.l$a r5 = new ja.l$a
                r5.<init>(r4)
            L38:
                boolean r7 = r3.compareAndSet(r6, r5)
                if (r7 == 0) goto L40
                r7 = r4
                goto L52
            L40:
                java.lang.Object r7 = r3.get()
                if (r7 == 0) goto L38
                java.lang.Object r7 = r3.get()
                ja.l$a r7 = (p202ja.C5125l.a) r7
                if (r7 == 0) goto L51
                com.apple.android.music.playback.model.MediaPlayerTrackInfo r7 = r7.f60878a
                goto L52
            L51:
                r7 = r6
            L52:
                com.apple.android.music.player2.g r3 = new com.apple.android.music.player2.g
                r3.<init>(r1)
                com.apple.android.music.player2.h r1 = new com.apple.android.music.player2.h
                r1.<init>(r3, r2)
                com.apple.android.music.player2.i r2 = new com.apple.android.music.player2.i
                r2.<init>(r1, r7)
                com.apple.android.music.player2.j r7 = new com.apple.android.music.player2.j
                r7.<init>(r2, r0)
                com.apple.android.music.player2.k r0 = new com.apple.android.music.player2.k
                r0.<init>(r7)
                com.apple.android.music.player2.l r7 = new com.apple.android.music.player2.l
                r7.<init>(r0)
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c extends android.view.accessibility.CaptioningManager.CaptioningChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoViewModel f47248a;

        public c(com.apple.android.music.player2.FullScreenVideoViewModel r1) {
                r0 = this;
                r0.f47248a = r1
                r0.<init>()
                return
        }

        @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
        public final void onFontScaleChanged(float r15) {
                r14 = this;
                com.apple.android.music.player2.FullScreenVideoViewModel r14 = r14.f47248a
                Qj.x0 r0 = r14.getSelectedSubtitleStyle()
                java.lang.Object r0 = r0.getValue()
                com.apple.android.music.player2.a r0 = (com.apple.android.music.player2.C3980a) r0
                if (r0 == 0) goto L2b
                com.apple.android.music.player2.a r1 = new com.apple.android.music.player2.a
                boolean r11 = r0.f47367j
                android.graphics.Typeface r12 = r0.f47368k
                int r2 = r0.f47358a
                boolean r3 = r0.f47359b
                int r4 = r0.f47360c
                boolean r5 = r0.f47361d
                int r6 = r0.f47362e
                boolean r7 = r0.f47363f
                int r8 = r0.f47364g
                boolean r9 = r0.f47365h
                int r10 = r0.f47366i
                r13 = r15
                r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                goto L33
            L2b:
                r13 = r15
                com.apple.android.music.player2.a r1 = new com.apple.android.music.player2.a
                r15 = 2047(0x7ff, float:2.868E-42)
                r1.<init>(r13, r15)
            L33:
                com.apple.android.music.player2.FullScreenVideoViewModel.access$setCaptionStyle(r14, r1)
                return
        }

        @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
        public final void onUserStyleChanged(android.view.accessibility.CaptioningManager.CaptionStyle r2) {
                r1 = this;
                java.lang.String r0 = "userStyle"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player2.FullScreenVideoViewModel r1 = r1.f47248a
                android.view.accessibility.CaptioningManager r0 = com.apple.android.music.player2.FullScreenVideoViewModel.access$getCaptionMgr$p(r1)
                if (r0 == 0) goto L16
                float r0 = r0.getFontScale()
                java.lang.Float r0 = java.lang.Float.valueOf(r0)
                goto L17
            L16:
                r0 = 0
            L17:
                r1.setCaptionStyle(r2, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoViewModel$notifyPlaybackPosition$1", f = "FullScreenVideoViewModel.kt", l = {318}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoViewModel f47250b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f47251c;

        public d(com.apple.android.music.player2.FullScreenVideoViewModel r1, long r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player2.FullScreenVideoViewModel.d> r4) {
                r0 = this;
                r0.f47250b = r1
                r0.f47251c = r2
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.android.music.player2.FullScreenVideoViewModel$d r4 = new com.apple.android.music.player2.FullScreenVideoViewModel$d
                com.apple.android.music.player2.FullScreenVideoViewModel r0 = r3.f47250b
                long r1 = r3.f47251c
                r4.<init>(r0, r1, r5)
                return r4
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player2.FullScreenVideoViewModel$d r0 = (com.apple.android.music.player2.FullScreenVideoViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f47249a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L2e
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                com.apple.android.music.player2.FullScreenVideoViewModel r6 = r5.f47250b
                Qj.j0 r6 = com.apple.android.music.player2.FullScreenVideoViewModel.access$getPlaybackPositionFlow$p(r6)
                java.lang.Long r1 = new java.lang.Long
                long r3 = r5.f47251c
                r1.<init>(r3)
                r5.f47249a = r2
                java.lang.Object r5 = r6.emit(r1, r5)
                if (r5 != r0) goto L2e
                return r0
            L2e:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoViewModel$resetFadePlayerControlsJob$1", f = "FullScreenVideoViewModel.kt", l = {293}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoViewModel f47253b;

        public e(com.apple.android.music.player2.FullScreenVideoViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player2.FullScreenVideoViewModel.e> r2) {
                r0 = this;
                r0.f47253b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player2.FullScreenVideoViewModel$e r1 = new com.apple.android.music.player2.FullScreenVideoViewModel$e
                com.apple.android.music.player2.FullScreenVideoViewModel r0 = r0.f47253b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player2.FullScreenVideoViewModel$e r0 = (com.apple.android.music.player2.FullScreenVideoViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f47252a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f47252a = r2
                r1 = 3000(0xbb8, double:1.482E-320)
                java.lang.Object r4 = Nj.S.b(r1, r3)
                if (r4 != r0) goto L23
                return r0
            L23:
                com.apple.android.music.player2.FullScreenVideoViewModel r3 = r3.f47253b
                r4 = 0
                com.apple.android.music.player2.FullScreenVideoViewModel.access$setArePlayerControlsVisibleState(r3, r4)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoViewModel$resetIncrementPlaybackPositionJob$1", f = "FullScreenVideoViewModel.kt", l = {334, 335}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f47255b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoViewModel f47256c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<java.lang.Long> f47257d;

        public f(com.apple.android.music.player2.FullScreenVideoViewModel r1, p308oi.a<java.lang.Long> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player2.FullScreenVideoViewModel.f> r3) {
                r0 = this;
                r0.f47256c = r1
                r0.f47257d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.player2.FullScreenVideoViewModel$f r0 = new com.apple.android.music.player2.FullScreenVideoViewModel$f
                com.apple.android.music.player2.FullScreenVideoViewModel r1 = r2.f47256c
                oi.a<java.lang.Long> r2 = r2.f47257d
                r0.<init>(r1, r2, r4)
                r0.f47255b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player2.FullScreenVideoViewModel$f r0 = (com.apple.android.music.player2.FullScreenVideoViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f47254a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L25
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                java.lang.Object r1 = r6.f47255b
                Nj.G r1 = (Nj.G) r1
                p020ai.r.b(r7)
            L13:
                r7 = r1
                goto L2c
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1d:
                java.lang.Object r1 = r6.f47255b
                Nj.G r1 = (Nj.G) r1
                p020ai.r.b(r7)
                goto L4a
            L25:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f47255b
                Nj.G r7 = (Nj.G) r7
            L2c:
                boolean r1 = Nj.H.g(r7)
                if (r1 == 0) goto L57
                com.apple.android.music.player2.FullScreenVideoViewModel r1 = r6.f47256c
                Qj.j0 r1 = com.apple.android.music.player2.FullScreenVideoViewModel.access$getPlaybackPositionFlow$p(r1)
                oi.a<java.lang.Long> r4 = r6.f47257d
                java.lang.Object r4 = r4.invoke()
                r6.f47255b = r7
                r6.f47254a = r3
                java.lang.Object r1 = r1.emit(r4, r6)
                if (r1 != r0) goto L49
                goto L56
            L49:
                r1 = r7
            L4a:
                r6.f47255b = r1
                r6.f47254a = r2
                r4 = 200(0xc8, double:9.9E-322)
                java.lang.Object r7 = Nj.S.b(r4, r6)
                if (r7 != r0) goto L13
            L56:
                return r0
            L57:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    static {
            com.apple.android.music.player2.FullScreenVideoViewModel$a r0 = new com.apple.android.music.player2.FullScreenVideoViewModel$a
            r0.<init>()
            com.apple.android.music.player2.FullScreenVideoViewModel.Companion = r0
            com.apple.android.music.player2.FullScreenVideoViewModel$b r0 = new com.apple.android.music.player2.FullScreenVideoViewModel$b
            r0.<init>()
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r2 = "getDefault(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.f47247b = r1
            com.apple.android.music.player2.FullScreenVideoViewModel.TRACK_COMPARATOR_FACTORY = r0
            return
    }

    public FullScreenVideoViewModel(android.app.Application r8) {
            r7 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r8, r0)
            r7.<init>(r8)
            r0 = 0
            z0.C0 r1 = C4.f.h(r0)
            r7.languageTracksState$delegate = r1
            z0.C0 r1 = C4.f.h(r0)
            r7.subtitleTracksState$delegate = r1
            z0.C0 r1 = C4.f.h(r0)
            r7.selectedSubtitleTrackState$delegate = r1
            Qj.y0 r1 = Qj.z0.a(r0)
            r7.selectedSubtitleStyleState = r1
            Qj.l0 r1 = com.apple.android.music.library3.Q0.f(r1)
            r7.selectedSubtitleStyle = r1
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            z0.C0 r2 = C4.f.h(r1)
            r7.showBottomSheet$delegate = r2
            com.apple.android.music.player2.m r2 = com.apple.android.music.player2.EnumC3996m.OVERFLOW
            int r2 = r2.getId()
            z0.A0 r3 = new z0.A0
            r3.<init>(r2)
            r7.bottomSheetMenuId$delegate = r3
            java.lang.String r2 = ""
            z0.C0 r3 = C4.f.h(r2)
            r7.mediaTitle$delegate = r3
            z0.C0 r2 = C4.f.h(r2)
            r7.mediaSubtitle$delegate = r2
            z0.C0 r2 = C4.f.h(r1)
            r7.isPauseDisplayedState$delegate = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            boolean r3 = r7.isPauseDisplayed()
            r4 = 0
            if (r3 == 0) goto L61
            boolean r3 = r7.isPlaybackSuppressed()
            if (r3 != 0) goto L61
            r3 = 1
            goto L62
        L61:
            r3 = r4
        L62:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r2.<init>(r3)
            r7.isMediaPlayingMutableData = r2
            r7.observableIsMediaPlaying = r2
            z0.C0 r2 = C4.f.h(r1)
            r7.isPlaybackSuppressedState$delegate = r2
            z0.C0 r2 = C4.f.h(r1)
            r7.isPiPSupported$delegate = r2
            z0.A0 r2 = new z0.A0
            r3 = 2131232342(0x7f080656, float:1.808079E38)
            r2.<init>(r3)
            r7.volumeVectorResId$delegate = r2
            z0.C0 r2 = C4.f.h(r1)
            r7.isMuteDisplayed$delegate = r2
            z0.C0 r2 = C4.f.h(r1)
            r7.arePlayerControlsVisibleState$delegate = r2
            z0.B0 r2 = new z0.B0
            r5 = 0
            r2.<init>(r5)
            r7.totalDurationState$delegate = r2
            com.apple.android.music.utils.U0 r2 = new com.apple.android.music.utils.U0
            int r3 = Hj.a.f6551d
            Hj.c r3 = Hj.c.MILLISECONDS
            long r3 = Gj.C1149a.u(r4, r3)
            r2.<init>(r3)
            r7.formattedTimePattern = r2
            java.lang.Long r2 = java.lang.Long.valueOf(r5)
            Qj.y0 r2 = Qj.z0.a(r2)
            r7.playbackPositionFlow = r2
            Qj.l0 r2 = com.apple.android.music.library3.Q0.f(r2)
            r7.playbackPositionMillis = r2
            z0.C0 r1 = C4.f.h(r1)
            r7.disableScrubbing$delegate = r1
            com.apple.android.music.player2.FullScreenVideoViewModel$c r1 = new com.apple.android.music.player2.FullScreenVideoViewModel$c
            r1.<init>(r7)
            r7.captionsListener = r1
            android.content.Context r8 = r8.getApplicationContext()
            java.lang.String r2 = "captioning"
            java.lang.Object r8 = r8.getSystemService(r2)
            boolean r2 = r8 instanceof android.view.accessibility.CaptioningManager
            if (r2 == 0) goto Ld5
            android.view.accessibility.CaptioningManager r8 = (android.view.accessibility.CaptioningManager) r8
            goto Ld6
        Ld5:
            r8 = r0
        Ld6:
            if (r8 == 0) goto Lf0
            r8.addCaptioningChangeListener(r1)
            android.view.accessibility.CaptioningManager$CaptionStyle r0 = r8.getUserStyle()
            java.lang.String r1 = "getUserStyle(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            float r1 = r8.getFontScale()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r7.setCaptionStyle(r0, r1)
            r0 = r8
        Lf0:
            r7.captionMgr = r0
            return
    }

    public static final /* synthetic */ android.view.accessibility.CaptioningManager access$getCaptionMgr$p(com.apple.android.music.player2.FullScreenVideoViewModel r0) {
            android.view.accessibility.CaptioningManager r0 = r0.captionMgr
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$getPlaybackPositionFlow$p(com.apple.android.music.player2.FullScreenVideoViewModel r0) {
            Qj.j0<java.lang.Long> r0 = r0.playbackPositionFlow
            return r0
    }

    public static final /* synthetic */ void access$setArePlayerControlsVisibleState(com.apple.android.music.player2.FullScreenVideoViewModel r0, boolean r1) {
            r0.setArePlayerControlsVisibleState(r1)
            return
    }

    public static final /* synthetic */ void access$setCaptionStyle(com.apple.android.music.player2.FullScreenVideoViewModel r0, com.apple.android.music.player2.C3980a r1) {
            r0.setCaptionStyle(r1)
            return
    }

    private final void cancelFadePlayerControlsJob(java.lang.String r2) {
            r1 = this;
            Nj.r0 r0 = r1.fadePlayerControlsJob
            if (r0 == 0) goto L7
            J3.I.a(r0, r2)
        L7:
            r2 = 0
            r1.fadePlayerControlsJob = r2
            return
    }

    private final void cancelIncrementPlaybackPositionJob(java.lang.String r2) {
            r1 = this;
            Nj.r0 r0 = r1.incrementPlaybackPositionJob
            if (r0 == 0) goto L7
            J3.I.a(r0, r2)
        L7:
            r2 = 0
            r1.incrementPlaybackPositionJob = r2
            return
    }

    private final boolean getArePlayerControlsVisibleState() {
            r0 = this;
            z0.t0 r0 = r0.arePlayerControlsVisibleState$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private final java.util.List<com.apple.android.music.playback.model.MediaPlayerTrackInfo> getLanguageTracksState() {
            r0 = this;
            z0.t0 r0 = r0.languageTracksState$delegate
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    private final com.apple.android.music.playback.model.MediaPlayerTrackInfo getSelectedSubtitleTrackState() {
            r0 = this;
            z0.t0 r0 = r0.selectedSubtitleTrackState$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r0 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r0
            return r0
    }

    private final java.util.List<com.apple.android.music.playback.model.MediaPlayerTrackInfo> getSubtitleTracksState() {
            r0 = this;
            z0.t0 r0 = r0.subtitleTracksState$delegate
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    private final long getTotalDurationState() {
            r2 = this;
            z0.s0 r2 = r2.totalDurationState$delegate
            long r0 = r2.m()
            return r0
    }

    private final boolean isPauseDisplayedState() {
            r0 = this;
            z0.t0 r0 = r0.isPauseDisplayedState$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private final boolean isPlaybackSuppressedState() {
            r0 = this;
            z0.t0 r0 = r0.isPlaybackSuppressedState$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private final void resetFadePlayerControlsJob(java.lang.String r4) {
            r3 = this;
            r3.cancelFadePlayerControlsJob(r4)
            android.app.Application r4 = r3.getApplication()
            android.content.Context r4 = r4.getApplicationContext()
            java.lang.String r0 = "accessibility"
            java.lang.Object r4 = r4.getSystemService(r0)
            boolean r0 = r4 instanceof android.view.accessibility.AccessibilityManager
            r1 = 0
            if (r0 == 0) goto L19
            android.view.accessibility.AccessibilityManager r4 = (android.view.accessibility.AccessibilityManager) r4
            goto L1a
        L19:
            r4 = r1
        L1a:
            if (r4 == 0) goto L25
            boolean r4 = r4.isTouchExplorationEnabled()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            goto L26
        L25:
            r4 = r1
        L26:
            boolean r0 = r3.getArePlayerControlsVisibleState()
            if (r0 == 0) goto L4e
            boolean r0 = r3.isPauseDisplayed()
            if (r0 == 0) goto L4e
            boolean r0 = r3.isTableTopPosture
            if (r0 != 0) goto L4e
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.l.c(r4, r0)
            if (r4 != 0) goto L4e
            u3.a r4 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.player2.FullScreenVideoViewModel$e r0 = new com.apple.android.music.player2.FullScreenVideoViewModel$e
            r0.<init>(r3, r1)
            r2 = 3
            Nj.J0 r4 = Nj.C1699g.c(r4, r1, r1, r0, r2)
            r3.fadePlayerControlsJob = r4
        L4e:
            return
    }

    private final void setArePlayerControlsVisibleState(boolean r1) {
            r0 = this;
            z0.t0 r0 = r0.arePlayerControlsVisibleState$delegate
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    private final void setCaptionStyle(com.apple.android.music.player2.C3980a r2) {
            r1 = this;
            boolean r0 = r2.a()
            if (r0 == 0) goto L7
            r2 = 0
        L7:
            Qj.j0<com.apple.android.music.player2.a> r0 = r1.selectedSubtitleStyleState
            java.lang.Object r0 = r0.getValue()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L1b
            Qj.j0<com.apple.android.music.player2.a> r1 = r1.selectedSubtitleStyleState
            r1.setValue(r2)
            java.util.Objects.toString(r2)
        L1b:
            return
    }

    private final void setLanguageTracksState(java.util.List<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r1) {
            r0 = this;
            z0.t0 r0 = r0.languageTracksState$delegate
            r0.setValue(r1)
            return
    }

    private final void setPauseDisplayedState(boolean r1) {
            r0 = this;
            z0.t0 r0 = r0.isPauseDisplayedState$delegate
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    private final void setPlaybackSuppressedState(boolean r1) {
            r0 = this;
            z0.t0 r0 = r0.isPlaybackSuppressedState$delegate
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    private final void setSelectedSubtitleTrackState(com.apple.android.music.playback.model.MediaPlayerTrackInfo r1) {
            r0 = this;
            z0.t0 r0 = r0.selectedSubtitleTrackState$delegate
            r0.setValue(r1)
            return
    }

    private final void setSubtitleTracksState(java.util.List<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r1) {
            r0 = this;
            z0.t0 r0 = r0.subtitleTracksState$delegate
            r0.setValue(r1)
            return
    }

    private final void setTotalDurationState(long r1) {
            r0 = this;
            z0.s0 r0 = r0.totalDurationState$delegate
            r0.r(r1)
            return
    }

    private final void sortTracks(java.util.List<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r2, com.apple.android.music.playback.model.MediaPlayerTrackInfo r3) {
            r1 = this;
            com.apple.android.music.player2.FullScreenVideoViewModel$b r1 = com.apple.android.music.player2.FullScreenVideoViewModel.TRACK_COMPARATOR_FACTORY
            r1.f47246a = r3
            java.util.Locale r3 = java.util.Locale.getDefault()
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.f47247b = r3
            boolean r3 = kotlin.jvm.internal.J.f(r2)
            if (r3 == 0) goto L1d
            com.apple.android.music.player2.l r1 = r1.a()
            p042bi.s.P(r2, r1)
            return
        L1d:
            if (r2 == 0) goto L28
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            com.apple.android.music.player2.l r1 = r1.a()
            p042bi.v.E0(r2, r1)
        L28:
            return
    }

    public final void cancelFadePlayerControlsJob() {
            r1 = this;
            java.lang.String r0 = "cancelFadePlayerControlsJob() explicitly called."
            r1.cancelFadePlayerControlsJob(r0)
            return
    }

    public final void cancelIncrementPlaybackPositionJob() {
            r1 = this;
            java.lang.String r0 = "cancelIncrementPlaybackPositionJob() explicitly called."
            r1.cancelIncrementPlaybackPositionJob(r0)
            return
    }

    public final boolean getArePlayerControlsVisible() {
            r0 = this;
            boolean r0 = r0.getArePlayerControlsVisibleState()
            return r0
    }

    public final com.apple.android.music.playback.model.MediaPlayerTrackInfo getAvailableTrack(com.apple.android.music.playback.model.MediaPlayerTrackInfo r7) {
            r6 = this;
            r0 = 0
            if (r7 != 0) goto L5
            goto Lae
        L5:
            java.util.List r1 = r6.getSubtitleTracks()
            if (r1 == 0) goto L4a
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L11:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L41
            java.lang.Object r2 = r1.next()
            r3 = r2
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r3 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r3
            java.lang.String r4 = r3.getLanguageTag()
            java.lang.String r5 = r7.getLanguageTag()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L11
            int r4 = r3.getType()
            int r5 = r7.getType()
            if (r4 != r5) goto L11
            int r3 = r3.getRoleFlags()
            int r4 = r7.getRoleFlags()
            if (r3 != r4) goto L11
            goto L42
        L41:
            r2 = r0
        L42:
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r2 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r2
            if (r2 == 0) goto L4a
            r2.toString()
            goto L4b
        L4a:
            r2 = r0
        L4b:
            if (r2 != 0) goto Laf
            java.lang.String r7 = r7.getLanguageTag()
            if (r7 == 0) goto Lae
            r1 = 2
            char[] r1 = new char[r1]
            r1 = {x00b0: FILL_ARRAY_DATA , data: [45, 95} // fill-array
            java.util.List r7 = Gj.A.b0(r7, r1)
            java.lang.Object r7 = p042bi.v.d0(r7)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L67
            java.lang.String r7 = ""
        L67:
            com.apple.android.music.player2.FullScreenVideoViewModel$b r1 = com.apple.android.music.player2.FullScreenVideoViewModel.TRACK_COMPARATOR_FACTORY
            com.apple.android.music.player2.l r1 = r1.a()
            r2 = 0
            com.apple.android.music.playback.model.MediaPlayerTrackInfo[] r3 = new com.apple.android.music.playback.model.MediaPlayerTrackInfo[r2]
            java.util.TreeSet r4 = new java.util.TreeSet
            r4.<init>(r1)
            p042bi.n.h0(r3, r4)
            java.util.List r6 = r6.getSubtitleTracks()
            if (r6 == 0) goto La2
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L84:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto La2
            java.lang.Object r1 = r6.next()
            r3 = r1
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r3 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r3
            java.lang.String r3 = r3.getLanguageTag()
            if (r3 == 0) goto L84
            boolean r3 = Gj.w.E(r3, r7, r2)
            r5 = 1
            if (r3 != r5) goto L84
            r4.add(r1)
            goto L84
        La2:
            java.lang.Object r6 = p042bi.v.c0(r4)
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r6 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r6
            if (r6 == 0) goto Lae
            r6.toString()
            return r6
        Lae:
            return r0
        Laf:
            return r2
    }

    public final int getBottomSheetMenuId() {
            r0 = this;
            z0.r0 r0 = r0.bottomSheetMenuId$delegate
            int r0 = r0.p()
            return r0
    }

    public final boolean getDisableScrubbing() {
            r0 = this;
            z0.t0 r0 = r0.disableScrubbing$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final com.apple.android.music.utils.U0 getFormattedTimePattern() {
            r0 = this;
            com.apple.android.music.utils.U0 r0 = r0.formattedTimePattern
            return r0
    }

    public final java.util.List<com.apple.android.music.playback.model.MediaPlayerTrackInfo> getLanguageTracks() {
            r0 = this;
            java.util.List r0 = r0.getLanguageTracksState()
            return r0
    }

    public final J4.C1483x getMediaBrowser() {
            r0 = this;
            ia.a r0 = p182ia.a.f59741a
            r0.getClass()
            J4.x r0 = p182ia.a.f59746f
            return r0
    }

    public final java.lang.String getMediaSubtitle() {
            r0 = this;
            z0.t0 r0 = r0.mediaSubtitle$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final java.lang.String getMediaTitle() {
            r0 = this;
            z0.t0 r0 = r0.mediaTitle$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Boolean> getObservableIsMediaPlaying() {
            r0 = this;
            androidx.lifecycle.H<java.lang.Boolean> r0 = r0.observableIsMediaPlaying
            return r0
    }

    public final Qj.x0<java.lang.Long> getPlaybackPositionMillis() {
            r0 = this;
            Qj.x0<java.lang.Long> r0 = r0.playbackPositionMillis
            return r0
    }

    public final Qj.x0<com.apple.android.music.player2.C3980a> getSelectedSubtitleStyle() {
            r0 = this;
            Qj.x0<com.apple.android.music.player2.a> r0 = r0.selectedSubtitleStyle
            return r0
    }

    public final com.apple.android.music.playback.model.MediaPlayerTrackInfo getSelectedSubtitleTrack() {
            r0 = this;
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r0 = r0.getSelectedSubtitleTrackState()
            return r0
    }

    public final boolean getShowBottomSheet() {
            r0 = this;
            z0.t0 r0 = r0.showBottomSheet$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final java.util.List<com.apple.android.music.playback.model.MediaPlayerTrackInfo> getSubtitleTracks() {
            r0 = this;
            java.util.List r0 = r0.getSubtitleTracksState()
            return r0
    }

    public final long getTotalDurationMillis() {
            r2 = this;
            long r0 = r2.getTotalDurationState()
            return r0
    }

    public final int getVolumeAsset(int r1, int r2, int r3) {
            r0 = this;
            int r3 = r3 - r2
            int r0 = r3 / 3
            int r3 = r3 * 2
            int r3 = r3 / 3
            if (r1 != r2) goto Ld
            r0 = 2131232345(0x7f080659, float:1.8080797E38)
            return r0
        Ld:
            if (r1 > r0) goto L13
            r0 = 2131232343(0x7f080657, float:1.8080793E38)
            return r0
        L13:
            if (r1 > r3) goto L19
            r0 = 2131232344(0x7f080658, float:1.8080795E38)
            return r0
        L19:
            r0 = 2131232342(0x7f080656, float:1.808079E38)
            return r0
    }

    public final int getVolumeVectorResId() {
            r0 = this;
            z0.r0 r0 = r0.volumeVectorResId$delegate
            int r0 = r0.p()
            return r0
    }

    public final boolean isMuteDisplayed() {
            r0 = this;
            z0.t0 r0 = r0.isMuteDisplayed$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final boolean isPauseDisplayed() {
            r0 = this;
            boolean r0 = r0.isPauseDisplayedState()
            return r0
    }

    public final boolean isPiPSupported() {
            r0 = this;
            z0.t0 r0 = r0.isPiPSupported$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final boolean isPlaybackSuppressed() {
            r0 = this;
            boolean r0 = r0.isPlaybackSuppressedState()
            return r0
    }

    public final boolean isTableTopPosture() {
            r0 = this;
            boolean r0 = r0.isTableTopPosture
            return r0
    }

    public final void notifyPlaybackPosition(long r4) {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.player2.FullScreenVideoViewModel$d r1 = new com.apple.android.music.player2.FullScreenVideoViewModel$d
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r1 = this;
            super.onCleared()
            android.view.accessibility.CaptioningManager r0 = r1.captionMgr
            if (r0 == 0) goto Lc
            com.apple.android.music.player2.FullScreenVideoViewModel$c r1 = r1.captionsListener
            r0.removeCaptioningChangeListener(r1)
        Lc:
            return
    }

    public final void resetFadePlayerControlsJob() {
            r1 = this;
            java.lang.String r0 = "resetFadePlayerControlsJob() explicitly called."
            r1.resetFadePlayerControlsJob(r0)
            return
    }

    public final void resetIncrementPlaybackPositionJob(p308oi.a<java.lang.Long> r4) {
            r3 = this;
            java.lang.String r0 = "obtainPlaybackPosition"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "resetIncrementPlaybackPositionJob() explicitly called."
            r3.cancelIncrementPlaybackPositionJob(r0)
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.player2.FullScreenVideoViewModel$f r1 = new com.apple.android.music.player2.FullScreenVideoViewModel$f
            r2 = 0
            r1.<init>(r3, r4, r2)
            r4 = 3
            Nj.J0 r4 = Nj.C1699g.c(r0, r2, r2, r1, r4)
            r3.incrementPlaybackPositionJob = r4
            return
    }

    public final void setArePlayerControlsVisible(boolean r1) {
            r0 = this;
            r0.setArePlayerControlsVisibleState(r1)
            java.lang.String r1 = "Player controls visibility explicitly set. Previous Job is now obsolete."
            r0.resetFadePlayerControlsJob(r1)
            return
    }

    public final void setBottomSheetMenuId(int r1) {
            r0 = this;
            z0.r0 r0 = r0.bottomSheetMenuId$delegate
            r0.f(r1)
            return
    }

    public final void setCaptionStyle(android.view.accessibility.CaptioningManager.CaptionStyle r2, java.lang.Float r3) {
            r1 = this;
            java.lang.String r0 = "userStyle"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 == 0) goto L11
            com.apple.android.music.player2.a r0 = new com.apple.android.music.player2.a
            float r3 = r3.floatValue()
            r0.<init>(r2, r3)
            goto L18
        L11:
            com.apple.android.music.player2.a r0 = new com.apple.android.music.player2.a
            r3 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r2, r3)
        L18:
            r1.setCaptionStyle(r0)
            return
    }

    public final void setDisableScrubbing(boolean r1) {
            r0 = this;
            z0.t0 r0 = r0.disableScrubbing$delegate
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    public final void setLanguageTracks(java.util.List<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r2) {
            r1 = this;
            r0 = 0
            r1.sortTracks(r2, r0)
            r1.setLanguageTracksState(r2)
            return
    }

    public final void setMediaSubtitle(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0 r1 = r1.mediaSubtitle$delegate
            r1.setValue(r2)
            return
    }

    public final void setMediaTitle(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0 r1 = r1.mediaTitle$delegate
            r1.setValue(r2)
            return
    }

    public final void setMuteDisplayed(boolean r1) {
            r0 = this;
            z0.t0 r0 = r0.isMuteDisplayed$delegate
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    public final void setPauseDisplayed(boolean r2) {
            r1 = this;
            r1.setPauseDisplayedState(r2)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r1.isMediaPlayingMutableData
            if (r2 == 0) goto Lf
            boolean r1 = r1.isPlaybackSuppressed()
            if (r1 != 0) goto Lf
            r1 = 1
            goto L10
        Lf:
            r1 = 0
        L10:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
            return
    }

    public final void setPiPSupported(boolean r1) {
            r0 = this;
            z0.t0 r0 = r0.isPiPSupported$delegate
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    public final void setPlaybackSuppressed(boolean r2) {
            r1 = this;
            r1.setPlaybackSuppressedState(r2)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r1.isMediaPlayingMutableData
            if (r2 != 0) goto Lf
            boolean r1 = r1.isPauseDisplayed()
            if (r1 == 0) goto Lf
            r1 = 1
            goto L10
        Lf:
            r1 = 0
        L10:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
            return
    }

    public final void setSelectedSubtitleStyle(Qj.x0<com.apple.android.music.player2.C3980a> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.selectedSubtitleStyle = r2
            return
    }

    public final void setSelectedSubtitleTrack(com.apple.android.music.playback.model.MediaPlayerTrackInfo r2) {
            r1 = this;
            r1.setSelectedSubtitleTrackState(r2)
            java.util.List r0 = r1.getSubtitleTracks()
            r1.sortTracks(r0, r2)
            return
    }

    public final void setShowBottomSheet(boolean r1) {
            r0 = this;
            z0.t0 r0 = r0.showBottomSheet$delegate
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    public final void setSubtitleTracks(java.util.List<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r2) {
            r1 = this;
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r0 = r1.getSelectedSubtitleTrack()
            r1.sortTracks(r2, r0)
            r1.setSubtitleTracksState(r2)
            return
    }

    public final void setTableTopPosture(boolean r1) {
            r0 = this;
            r0.isTableTopPosture = r1
            if (r1 == 0) goto L8
            r1 = 1
            r0.setArePlayerControlsVisible(r1)
        L8:
            return
    }

    public final void setTotalDurationMillis(long r3) {
            r2 = this;
            r2.setTotalDurationState(r3)
            com.apple.android.music.utils.U0 r0 = new com.apple.android.music.utils.U0
            int r1 = Hj.a.f6551d
            Hj.c r1 = Hj.c.MILLISECONDS
            long r3 = Gj.C1149a.v(r3, r1)
            r0.<init>(r3)
            r2.formattedTimePattern = r0
            return
    }

    public final void setVolumeVectorResId(int r1) {
            r0 = this;
            z0.r0 r0 = r0.volumeVectorResId$delegate
            r0.f(r1)
            return
    }
}
