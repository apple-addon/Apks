.class public final Lcom/apple/android/music/player2/FullScreenVideoViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player2/FullScreenVideoViewModel$a;,
        Lcom/apple/android/music/player2/FullScreenVideoViewModel$b;,
        Lcom/apple/android/music/player2/FullScreenVideoViewModel$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ae\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u001d\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u001b\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u001b\u0008\u0007\u0018\u0000 \u00b6\u00012\u00020\u0001:\u0006\u00b7\u0001\u00b8\u0001\u00b9\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\t\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\u0008J\r\u0010\n\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\n\u0010\u0008J\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u00062\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0013\u0010\u0008J\'\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0008\u0010!\u001a\u0004\u0018\u00010 \u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0002\u00a2\u0006\u0004\u0008\t\u0010&J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0002\u00a2\u0006\u0004\u0008\n\u0010&J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010&J)\u0010*\u001a\u00020\u00062\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\'2\u0008\u0010)\u001a\u0004\u0018\u00010\u001aH\u0002\u00a2\u0006\u0004\u0008*\u0010+J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,H\u0002\u00a2\u0006\u0004\u0008\"\u0010.R;\u00106\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\'2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\'8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00080\u00101\u001a\u0004\u00082\u00103\"\u0004\u00084\u00105R;\u0010:\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\'2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\'8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00087\u00101\u001a\u0004\u00088\u00103\"\u0004\u00089\u00105R/\u0010@\u001a\u0004\u0018\u00010\u001a2\u0008\u0010/\u001a\u0004\u0018\u00010\u001a8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008;\u00101\u001a\u0004\u0008<\u0010=\"\u0004\u0008>\u0010?R\u001c\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0A8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008B\u0010CR*\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0D8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008E\u0010F\u001a\u0004\u0008G\u0010H\"\u0004\u0008I\u0010JR*\u0010M\u001a\u00020K2\u0006\u0010L\u001a\u00020K8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008M\u0010N\u001a\u0004\u0008M\u0010O\"\u0004\u0008P\u0010QR+\u0010U\u001a\u00020K2\u0006\u0010/\u001a\u00020K8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008R\u00101\u001a\u0004\u0008S\u0010O\"\u0004\u0008T\u0010QR+\u0010\\\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u00148F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008V\u0010W\u001a\u0004\u0008X\u0010Y\"\u0004\u0008Z\u0010[R+\u0010a\u001a\u00020$2\u0006\u0010/\u001a\u00020$8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008]\u00101\u001a\u0004\u0008^\u0010_\"\u0004\u0008`\u0010&R+\u0010e\u001a\u00020$2\u0006\u0010/\u001a\u00020$8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008b\u00101\u001a\u0004\u0008c\u0010_\"\u0004\u0008d\u0010&R+\u0010g\u001a\u00020K2\u0006\u0010/\u001a\u00020K8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008f\u00101\u001a\u0004\u0008g\u0010O\"\u0004\u0008h\u0010QR\"\u0010k\u001a\u0010\u0012\u000c\u0012\n j*\u0004\u0018\u00010K0K0i8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008k\u0010lR\u001d\u0010n\u001a\u0008\u0012\u0004\u0012\u00020K0m8\u0006\u00a2\u0006\u000c\n\u0004\u0008n\u0010o\u001a\u0004\u0008p\u0010qR+\u0010s\u001a\u00020K2\u0006\u0010/\u001a\u00020K8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008r\u00101\u001a\u0004\u0008s\u0010O\"\u0004\u0008t\u0010QR+\u0010v\u001a\u00020K2\u0006\u0010/\u001a\u00020K8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008u\u00101\u001a\u0004\u0008v\u0010O\"\u0004\u0008w\u0010QR+\u0010{\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u00148F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008x\u0010W\u001a\u0004\u0008y\u0010Y\"\u0004\u0008z\u0010[R+\u0010}\u001a\u00020K2\u0006\u0010/\u001a\u00020K8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008|\u00101\u001a\u0004\u0008}\u0010O\"\u0004\u0008~\u0010QR.\u0010\u0082\u0001\u001a\u00020K2\u0006\u0010/\u001a\u00020K8B@BX\u0082\u008e\u0002\u00a2\u0006\u0014\n\u0004\u0008\u007f\u00101\u001a\u0005\u0008\u0080\u0001\u0010O\"\u0005\u0008\u0081\u0001\u0010QR1\u0010\u0088\u0001\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u000b8B@BX\u0082\u008e\u0002\u00a2\u0006\u0017\n\u0006\u0008\u0083\u0001\u0010\u0084\u0001\u001a\u0006\u0008\u0085\u0001\u0010\u0086\u0001\"\u0005\u0008\u0087\u0001\u0010\u000eR+\u0010\u008a\u0001\u001a\u00030\u0089\u00012\u0007\u0010L\u001a\u00030\u0089\u00018\u0006@BX\u0086\u000e\u00a2\u0006\u0010\n\u0006\u0008\u008a\u0001\u0010\u008b\u0001\u001a\u0006\u0008\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u008e\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u000b0A8\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u008e\u0001\u0010CR \u0010\u008f\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u000b0D8\u0006\u00a2\u0006\u000e\n\u0005\u0008\u008f\u0001\u0010F\u001a\u0005\u0008\u0090\u0001\u0010HR/\u0010\u0094\u0001\u001a\u00020K2\u0006\u0010/\u001a\u00020K8F@FX\u0086\u008e\u0002\u00a2\u0006\u0015\n\u0005\u0008\u0091\u0001\u00101\u001a\u0005\u0008\u0092\u0001\u0010O\"\u0005\u0008\u0093\u0001\u0010QR\u001c\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0096\u0001\u0010\u0097\u0001R\u001c\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0098\u0001\u0010\u0097\u0001R\u001c\u0010\u009a\u0001\u001a\u00070\u0099\u0001R\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009a\u0001\u0010\u009b\u0001R\u001a\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009d\u0001\u0010\u009e\u0001R\u0017\u0010\u00a2\u0001\u001a\u0005\u0018\u00010\u009f\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u00a0\u0001\u0010\u00a1\u0001R7\u0010\u00a5\u0001\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\'2\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\'8F@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u00a3\u0001\u00103\"\u0005\u0008\u00a4\u0001\u00105R7\u0010\u00a8\u0001\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\'2\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\'8F@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u00a6\u0001\u00103\"\u0005\u0008\u00a7\u0001\u00105R+\u0010\u00ab\u0001\u001a\u0004\u0018\u00010\u001a2\u0008\u0010L\u001a\u0004\u0018\u00010\u001a8F@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u00a9\u0001\u0010=\"\u0005\u0008\u00aa\u0001\u0010?R\'\u0010\u00ac\u0001\u001a\u00020K2\u0006\u0010L\u001a\u00020K8F@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u00ac\u0001\u0010O\"\u0005\u0008\u00ad\u0001\u0010QR\'\u0010\u00ae\u0001\u001a\u00020K2\u0006\u0010L\u001a\u00020K8F@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u00ae\u0001\u0010O\"\u0005\u0008\u00af\u0001\u0010QR\'\u0010\u00b2\u0001\u001a\u00020K2\u0006\u0010L\u001a\u00020K8F@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u00b0\u0001\u0010O\"\u0005\u0008\u00b1\u0001\u0010QR(\u0010\u00b5\u0001\u001a\u00020\u000b2\u0006\u0010L\u001a\u00020\u000b8F@FX\u0086\u000e\u00a2\u0006\u000f\u001a\u0006\u0008\u00b3\u0001\u0010\u0086\u0001\"\u0005\u0008\u00b4\u0001\u0010\u000e\u00a8\u0006\u00ba\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/player2/FullScreenVideoViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "onCleared",
        "()V",
        "resetFadePlayerControlsJob",
        "cancelFadePlayerControlsJob",
        "",
        "millis",
        "notifyPlaybackPosition",
        "(J)V",
        "Lkotlin/Function0;",
        "obtainPlaybackPosition",
        "resetIncrementPlaybackPositionJob",
        "(Loi/a;)V",
        "cancelIncrementPlaybackPositionJob",
        "",
        "currentVolume",
        "minVolume",
        "maxVolume",
        "getVolumeAsset",
        "(III)I",
        "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
        "desiredTrack",
        "getAvailableTrack",
        "(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
        "Landroid/view/accessibility/CaptioningManager$CaptionStyle;",
        "userStyle",
        "",
        "fontScale",
        "setCaptionStyle",
        "(Landroid/view/accessibility/CaptioningManager$CaptionStyle;Ljava/lang/Float;)V",
        "",
        "reason",
        "(Ljava/lang/String;)V",
        "",
        "tracks",
        "selectedTrack",
        "sortTracks",
        "(Ljava/util/List;Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V",
        "Lcom/apple/android/music/player2/a;",
        "styleInfo",
        "(Lcom/apple/android/music/player2/a;)V",
        "<set-?>",
        "languageTracksState$delegate",
        "Lz0/t0;",
        "getLanguageTracksState",
        "()Ljava/util/List;",
        "setLanguageTracksState",
        "(Ljava/util/List;)V",
        "languageTracksState",
        "subtitleTracksState$delegate",
        "getSubtitleTracksState",
        "setSubtitleTracksState",
        "subtitleTracksState",
        "selectedSubtitleTrackState$delegate",
        "getSelectedSubtitleTrackState",
        "()Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
        "setSelectedSubtitleTrackState",
        "(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V",
        "selectedSubtitleTrackState",
        "LQj/j0;",
        "selectedSubtitleStyleState",
        "LQj/j0;",
        "LQj/x0;",
        "selectedSubtitleStyle",
        "LQj/x0;",
        "getSelectedSubtitleStyle",
        "()LQj/x0;",
        "setSelectedSubtitleStyle",
        "(LQj/x0;)V",
        "",
        "value",
        "isTableTopPosture",
        "Z",
        "()Z",
        "setTableTopPosture",
        "(Z)V",
        "showBottomSheet$delegate",
        "getShowBottomSheet",
        "setShowBottomSheet",
        "showBottomSheet",
        "bottomSheetMenuId$delegate",
        "Lz0/r0;",
        "getBottomSheetMenuId",
        "()I",
        "setBottomSheetMenuId",
        "(I)V",
        "bottomSheetMenuId",
        "mediaTitle$delegate",
        "getMediaTitle",
        "()Ljava/lang/String;",
        "setMediaTitle",
        "mediaTitle",
        "mediaSubtitle$delegate",
        "getMediaSubtitle",
        "setMediaSubtitle",
        "mediaSubtitle",
        "isPauseDisplayedState$delegate",
        "isPauseDisplayedState",
        "setPauseDisplayedState",
        "Landroidx/lifecycle/MutableLiveData;",
        "kotlin.jvm.PlatformType",
        "isMediaPlayingMutableData",
        "Landroidx/lifecycle/MutableLiveData;",
        "Landroidx/lifecycle/H;",
        "observableIsMediaPlaying",
        "Landroidx/lifecycle/H;",
        "getObservableIsMediaPlaying",
        "()Landroidx/lifecycle/H;",
        "isPlaybackSuppressedState$delegate",
        "isPlaybackSuppressedState",
        "setPlaybackSuppressedState",
        "isPiPSupported$delegate",
        "isPiPSupported",
        "setPiPSupported",
        "volumeVectorResId$delegate",
        "getVolumeVectorResId",
        "setVolumeVectorResId",
        "volumeVectorResId",
        "isMuteDisplayed$delegate",
        "isMuteDisplayed",
        "setMuteDisplayed",
        "arePlayerControlsVisibleState$delegate",
        "getArePlayerControlsVisibleState",
        "setArePlayerControlsVisibleState",
        "arePlayerControlsVisibleState",
        "totalDurationState$delegate",
        "Lz0/s0;",
        "getTotalDurationState",
        "()J",
        "setTotalDurationState",
        "totalDurationState",
        "Lcom/apple/android/music/utils/U0;",
        "formattedTimePattern",
        "Lcom/apple/android/music/utils/U0;",
        "getFormattedTimePattern",
        "()Lcom/apple/android/music/utils/U0;",
        "playbackPositionFlow",
        "playbackPositionMillis",
        "getPlaybackPositionMillis",
        "disableScrubbing$delegate",
        "getDisableScrubbing",
        "setDisableScrubbing",
        "disableScrubbing",
        "LNj/r0;",
        "fadePlayerControlsJob",
        "LNj/r0;",
        "incrementPlaybackPositionJob",
        "Lcom/apple/android/music/player2/FullScreenVideoViewModel$c;",
        "captionsListener",
        "Lcom/apple/android/music/player2/FullScreenVideoViewModel$c;",
        "Landroid/view/accessibility/CaptioningManager;",
        "captionMgr",
        "Landroid/view/accessibility/CaptioningManager;",
        "LJ4/x;",
        "getMediaBrowser",
        "()LJ4/x;",
        "mediaBrowser",
        "getLanguageTracks",
        "setLanguageTracks",
        "languageTracks",
        "getSubtitleTracks",
        "setSubtitleTracks",
        "subtitleTracks",
        "getSelectedSubtitleTrack",
        "setSelectedSubtitleTrack",
        "selectedSubtitleTrack",
        "isPauseDisplayed",
        "setPauseDisplayed",
        "isPlaybackSuppressed",
        "setPlaybackSuppressed",
        "getArePlayerControlsVisible",
        "setArePlayerControlsVisible",
        "arePlayerControlsVisible",
        "getTotalDurationMillis",
        "setTotalDurationMillis",
        "totalDurationMillis",
        "Companion",
        "a",
        "b",
        "c",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/player2/FullScreenVideoViewModel$a;

.field private static final FADE_PLAYER_CONTROLS_START_DELAY_MS:J = 0xbb8L

.field private static final INCREMENT_PLAYBACK_POSITION_PERIOD_MS:J = 0xc8L

.field private static final TAG:Ljava/lang/String; = "FullScreenVideoViewModel"

.field private static final TRACK_COMPARATOR_FACTORY:Lcom/apple/android/music/player2/FullScreenVideoViewModel$b;


# instance fields
.field private final arePlayerControlsVisibleState$delegate:Lz0/t0;

.field private final bottomSheetMenuId$delegate:Lz0/r0;

.field private final captionMgr:Landroid/view/accessibility/CaptioningManager;

.field private final captionsListener:Lcom/apple/android/music/player2/FullScreenVideoViewModel$c;

.field private final disableScrubbing$delegate:Lz0/t0;

.field private fadePlayerControlsJob:LNj/r0;

.field private formattedTimePattern:Lcom/apple/android/music/utils/U0;

.field private incrementPlaybackPositionJob:LNj/r0;

.field private final isMediaPlayingMutableData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isMuteDisplayed$delegate:Lz0/t0;

.field private final isPauseDisplayedState$delegate:Lz0/t0;

.field private final isPiPSupported$delegate:Lz0/t0;

.field private final isPlaybackSuppressedState$delegate:Lz0/t0;

.field private isTableTopPosture:Z

.field private final languageTracksState$delegate:Lz0/t0;

.field private final mediaSubtitle$delegate:Lz0/t0;

.field private final mediaTitle$delegate:Lz0/t0;

.field private final observableIsMediaPlaying:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final playbackPositionFlow:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private final playbackPositionMillis:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private selectedSubtitleStyle:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/player2/a;",
            ">;"
        }
    .end annotation
.end field

.field private final selectedSubtitleStyleState:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/player2/a;",
            ">;"
        }
    .end annotation
.end field

.field private final selectedSubtitleTrackState$delegate:Lz0/t0;

.field private final showBottomSheet$delegate:Lz0/t0;

.field private final subtitleTracksState$delegate:Lz0/t0;

.field private final totalDurationState$delegate:Lz0/s0;

.field private final volumeVectorResId$delegate:Lz0/r0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/player2/FullScreenVideoViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->Companion:Lcom/apple/android/music/player2/FullScreenVideoViewModel$a;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/player2/FullScreenVideoViewModel$b;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v2, "getDefault(...)"

    .line 18
    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, v0, Lcom/apple/android/music/player2/FullScreenVideoViewModel$b;->b:Ljava/util/Locale;

    .line 23
    .line 24
    sput-object v0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->TRACK_COMPARATOR_FACTORY:Lcom/apple/android/music/player2/FullScreenVideoViewModel$b;

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 7

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iput-object v1, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->languageTracksState$delegate:Lz0/t0;

    .line 15
    .line 16
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iput-object v1, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->subtitleTracksState$delegate:Lz0/t0;

    .line 21
    .line 22
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iput-object v1, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->selectedSubtitleTrackState$delegate:Lz0/t0;

    .line 27
    .line 28
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iput-object v1, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->selectedSubtitleStyleState:LQj/j0;

    .line 33
    .line 34
    invoke-static {v1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iput-object v1, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->selectedSubtitleStyle:LQj/x0;

    .line 39
    .line 40
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 41
    .line 42
    invoke-static {v1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    iput-object v2, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->showBottomSheet$delegate:Lz0/t0;

    .line 47
    .line 48
    sget-object v2, Lcom/apple/android/music/player2/m;->OVERFLOW:Lcom/apple/android/music/player2/m;

    .line 49
    .line 50
    invoke-virtual {v2}, Lcom/apple/android/music/player2/m;->getId()I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    new-instance v3, Lz0/A0;

    .line 55
    .line 56
    invoke-direct {v3, v2}, Lz0/A0;-><init>(I)V

    .line 57
    .line 58
    .line 59
    iput-object v3, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->bottomSheetMenuId$delegate:Lz0/r0;

    .line 60
    .line 61
    const-string v2, ""

    .line 62
    .line 63
    invoke-static {v2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    iput-object v3, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->mediaTitle$delegate:Lz0/t0;

    .line 68
    .line 69
    invoke-static {v2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    iput-object v2, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->mediaSubtitle$delegate:Lz0/t0;

    .line 74
    .line 75
    invoke-static {v1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    iput-object v2, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPauseDisplayedState$delegate:Lz0/t0;

    .line 80
    .line 81
    new-instance v2, Landroidx/lifecycle/MutableLiveData;

    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPauseDisplayed()Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    const/4 v4, 0x0

    .line 88
    if-eqz v3, :cond_0

    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPlaybackSuppressed()Z

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    if-nez v3, :cond_0

    .line 95
    .line 96
    const/4 v3, 0x1

    .line 97
    goto :goto_0

    .line 98
    :cond_0
    move v3, v4

    .line 99
    :goto_0
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-direct {v2, v3}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    iput-object v2, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isMediaPlayingMutableData:Landroidx/lifecycle/MutableLiveData;

    .line 107
    .line 108
    iput-object v2, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->observableIsMediaPlaying:Landroidx/lifecycle/H;

    .line 109
    .line 110
    invoke-static {v1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    iput-object v2, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPlaybackSuppressedState$delegate:Lz0/t0;

    .line 115
    .line 116
    invoke-static {v1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    iput-object v2, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPiPSupported$delegate:Lz0/t0;

    .line 121
    .line 122
    new-instance v2, Lz0/A0;

    .line 123
    .line 124
    const v3, 0x7f080656

    .line 125
    .line 126
    .line 127
    invoke-direct {v2, v3}, Lz0/A0;-><init>(I)V

    .line 128
    .line 129
    .line 130
    iput-object v2, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->volumeVectorResId$delegate:Lz0/r0;

    .line 131
    .line 132
    invoke-static {v1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    iput-object v2, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isMuteDisplayed$delegate:Lz0/t0;

    .line 137
    .line 138
    invoke-static {v1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    iput-object v2, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->arePlayerControlsVisibleState$delegate:Lz0/t0;

    .line 143
    .line 144
    new-instance v2, Lz0/B0;

    .line 145
    .line 146
    const-wide/16 v5, 0x0

    .line 147
    .line 148
    invoke-direct {v2, v5, v6}, Lz0/B0;-><init>(J)V

    .line 149
    .line 150
    .line 151
    iput-object v2, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->totalDurationState$delegate:Lz0/s0;

    .line 152
    .line 153
    new-instance v2, Lcom/apple/android/music/utils/U0;

    .line 154
    .line 155
    sget v3, LHj/a;->d:I

    .line 156
    .line 157
    sget-object v3, LHj/c;->MILLISECONDS:LHj/c;

    .line 158
    .line 159
    invoke-static {v4, v3}, LGj/a;->u(ILHj/c;)J

    .line 160
    .line 161
    .line 162
    move-result-wide v3

    .line 163
    invoke-direct {v2, v3, v4}, Lcom/apple/android/music/utils/U0;-><init>(J)V

    .line 164
    .line 165
    .line 166
    iput-object v2, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->formattedTimePattern:Lcom/apple/android/music/utils/U0;

    .line 167
    .line 168
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    invoke-static {v2}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    iput-object v2, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->playbackPositionFlow:LQj/j0;

    .line 177
    .line 178
    invoke-static {v2}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    iput-object v2, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->playbackPositionMillis:LQj/x0;

    .line 183
    .line 184
    invoke-static {v1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    iput-object v1, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->disableScrubbing$delegate:Lz0/t0;

    .line 189
    .line 190
    new-instance v1, Lcom/apple/android/music/player2/FullScreenVideoViewModel$c;

    .line 191
    .line 192
    invoke-direct {v1, p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel$c;-><init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;)V

    .line 193
    .line 194
    .line 195
    iput-object v1, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->captionsListener:Lcom/apple/android/music/player2/FullScreenVideoViewModel$c;

    .line 196
    .line 197
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    const-string v2, "captioning"

    .line 202
    .line 203
    invoke-virtual {p1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    instance-of v2, p1, Landroid/view/accessibility/CaptioningManager;

    .line 208
    .line 209
    if-eqz v2, :cond_1

    .line 210
    .line 211
    check-cast p1, Landroid/view/accessibility/CaptioningManager;

    .line 212
    .line 213
    goto :goto_1

    .line 214
    :cond_1
    move-object p1, v0

    .line 215
    :goto_1
    if-eqz p1, :cond_2

    .line 216
    .line 217
    invoke-virtual {p1, v1}, Landroid/view/accessibility/CaptioningManager;->addCaptioningChangeListener(Landroid/view/accessibility/CaptioningManager$CaptioningChangeListener;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {p1}, Landroid/view/accessibility/CaptioningManager;->getUserStyle()Landroid/view/accessibility/CaptioningManager$CaptionStyle;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    const-string v1, "getUserStyle(...)"

    .line 225
    .line 226
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {p1}, Landroid/view/accessibility/CaptioningManager;->getFontScale()F

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setCaptionStyle(Landroid/view/accessibility/CaptioningManager$CaptionStyle;Ljava/lang/Float;)V

    .line 238
    .line 239
    .line 240
    move-object v0, p1

    .line 241
    :cond_2
    iput-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->captionMgr:Landroid/view/accessibility/CaptioningManager;

    .line 242
    .line 243
    return-void
.end method

.method public static final synthetic access$getCaptionMgr$p(Lcom/apple/android/music/player2/FullScreenVideoViewModel;)Landroid/view/accessibility/CaptioningManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->captionMgr:Landroid/view/accessibility/CaptioningManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getPlaybackPositionFlow$p(Lcom/apple/android/music/player2/FullScreenVideoViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->playbackPositionFlow:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$setArePlayerControlsVisibleState(Lcom/apple/android/music/player2/FullScreenVideoViewModel;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setArePlayerControlsVisibleState(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setCaptionStyle(Lcom/apple/android/music/player2/FullScreenVideoViewModel;Lcom/apple/android/music/player2/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setCaptionStyle(Lcom/apple/android/music/player2/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final cancelFadePlayerControlsJob(Ljava/lang/String;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->fadePlayerControlsJob:LNj/r0;

    if-eqz v0, :cond_0

    .line 3
    invoke-static {v0, p1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    :cond_0
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->fadePlayerControlsJob:LNj/r0;

    return-void
.end method

.method private final cancelIncrementPlaybackPositionJob(Ljava/lang/String;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->incrementPlaybackPositionJob:LNj/r0;

    if-eqz v0, :cond_0

    .line 3
    invoke-static {v0, p1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    :cond_0
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->incrementPlaybackPositionJob:LNj/r0;

    return-void
.end method

.method private final getArePlayerControlsVisibleState()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->arePlayerControlsVisibleState$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method private final getLanguageTracksState()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->languageTracksState$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getSelectedSubtitleTrackState()Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->selectedSubtitleTrackState$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getSubtitleTracksState()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->subtitleTracksState$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getTotalDurationState()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->totalDurationState$delegate:Lz0/s0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/s0;->m()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method private final isPauseDisplayedState()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPauseDisplayedState$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method private final isPlaybackSuppressedState()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPlaybackSuppressedState$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method private final resetFadePlayerControlsJob(Ljava/lang/String;)V
    .locals 3

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->cancelFadePlayerControlsJob(Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    const-string v0, "accessibility"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Landroid/view/accessibility/AccessibilityManager;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Landroid/view/accessibility/AccessibilityManager;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_1

    .line 4
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    goto :goto_1

    :cond_1
    move-object p1, v1

    .line 5
    :goto_1
    invoke-direct {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getArePlayerControlsVisibleState()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPauseDisplayed()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 7
    iget-boolean v0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isTableTopPosture:Z

    if-nez v0, :cond_2

    .line 8
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    .line 9
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    move-result-object p1

    new-instance v0, Lcom/apple/android/music/player2/FullScreenVideoViewModel$e;

    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel$e;-><init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;Lkotlin/coroutines/Continuation;)V

    const/4 v2, 0x3

    invoke-static {p1, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->fadePlayerControlsJob:LNj/r0;

    :cond_2
    return-void
.end method

.method private final setArePlayerControlsVisibleState(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->arePlayerControlsVisibleState$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private final setCaptionStyle(Lcom/apple/android/music/player2/a;)V
    .locals 1

    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/player2/a;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->selectedSubtitleStyleState:LQj/j0;

    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->selectedSubtitleStyleState:LQj/j0;

    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 8
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    :cond_1
    return-void
.end method

.method private final setLanguageTracksState(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->languageTracksState$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final setPauseDisplayedState(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPauseDisplayedState$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private final setPlaybackSuppressedState(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPlaybackSuppressedState$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private final setSelectedSubtitleTrackState(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->selectedSubtitleTrackState$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final setSubtitleTracksState(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->subtitleTracksState$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final setTotalDurationState(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->totalDurationState$delegate:Lz0/s0;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lz0/s0;->r(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final sortTracks(Ljava/util/List;Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->TRACK_COMPARATOR_FACTORY:Lcom/apple/android/music/player2/FullScreenVideoViewModel$b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel$b;->a:Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 4
    .line 5
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const-string v0, "<set-?>"

    .line 10
    .line 11
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel$b;->b:Ljava/util/Locale;

    .line 15
    .line 16
    invoke-static {p1}, Lkotlin/jvm/internal/J;->f(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel$b;->a()Lcom/apple/android/music/player2/l;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-static {p1, p0}, Lbi/s;->P(Ljava/util/List;Ljava/util/Comparator;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    if-eqz p1, :cond_1

    .line 31
    .line 32
    check-cast p1, Ljava/lang/Iterable;

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel$b;->a()Lcom/apple/android/music/player2/l;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-static {p1, p0}, Lbi/v;->E0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method


# virtual methods
.method public final cancelFadePlayerControlsJob()V
    .locals 1

    .line 1
    const-string v0, "cancelFadePlayerControlsJob() explicitly called."

    invoke-direct {p0, v0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->cancelFadePlayerControlsJob(Ljava/lang/String;)V

    return-void
.end method

.method public final cancelIncrementPlaybackPositionJob()V
    .locals 1

    .line 1
    const-string v0, "cancelIncrementPlaybackPositionJob() explicitly called."

    invoke-direct {p0, v0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->cancelIncrementPlaybackPositionJob(Ljava/lang/String;)V

    return-void
.end method

.method public final getArePlayerControlsVisible()Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getArePlayerControlsVisibleState()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final getAvailableTrack(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    goto/16 :goto_3

    .line 5
    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getSubtitleTracks()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_3

    .line 11
    .line 12
    check-cast v1, Ljava/lang/Iterable;

    .line 13
    .line 14
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    move-object v3, v2

    .line 29
    check-cast v3, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 30
    .line 31
    invoke-virtual {v3}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getLanguageTag()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getLanguageTag()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_1

    .line 44
    .line 45
    invoke-virtual {v3}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getType()I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getType()I

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    if-ne v4, v5, :cond_1

    .line 54
    .line 55
    invoke-virtual {v3}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getRoleFlags()I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getRoleFlags()I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-ne v3, v4, :cond_1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    move-object v2, v0

    .line 67
    :goto_0
    check-cast v2, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 68
    .line 69
    if-eqz v2, :cond_3

    .line 70
    .line 71
    invoke-virtual {v2}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    move-object v2, v0

    .line 76
    :goto_1
    if-nez v2, :cond_8

    .line 77
    .line 78
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getLanguageTag()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-eqz p1, :cond_7

    .line 83
    .line 84
    const/4 v1, 0x2

    .line 85
    new-array v1, v1, [C

    .line 86
    .line 87
    fill-array-data v1, :array_0

    .line 88
    .line 89
    .line 90
    invoke-static {p1, v1}, LGj/A;->b0(Ljava/lang/String;[C)Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-static {p1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    check-cast p1, Ljava/lang/String;

    .line 99
    .line 100
    if-nez p1, :cond_4

    .line 101
    .line 102
    const-string p1, ""

    .line 103
    .line 104
    :cond_4
    sget-object v1, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->TRACK_COMPARATOR_FACTORY:Lcom/apple/android/music/player2/FullScreenVideoViewModel$b;

    .line 105
    .line 106
    invoke-virtual {v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel$b;->a()Lcom/apple/android/music/player2/l;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    const/4 v2, 0x0

    .line 111
    new-array v3, v2, [Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 112
    .line 113
    new-instance v4, Ljava/util/TreeSet;

    .line 114
    .line 115
    invoke-direct {v4, v1}, Ljava/util/TreeSet;-><init>(Ljava/util/Comparator;)V

    .line 116
    .line 117
    .line 118
    invoke-static {v3, v4}, Lbi/n;->h0([Ljava/lang/Object;Ljava/util/AbstractSet;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getSubtitleTracks()Ljava/util/List;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    if-eqz p0, :cond_6

    .line 126
    .line 127
    check-cast p0, Ljava/lang/Iterable;

    .line 128
    .line 129
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    :cond_5
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-eqz v1, :cond_6

    .line 138
    .line 139
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    move-object v3, v1

    .line 144
    check-cast v3, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 145
    .line 146
    invoke-virtual {v3}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getLanguageTag()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    if-eqz v3, :cond_5

    .line 151
    .line 152
    invoke-static {v3, p1, v2}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    const/4 v5, 0x1

    .line 157
    if-ne v3, v5, :cond_5

    .line 158
    .line 159
    invoke-virtual {v4, v1}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    goto :goto_2

    .line 163
    :cond_6
    invoke-static {v4}, Lbi/v;->c0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    check-cast p0, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 168
    .line 169
    if-eqz p0, :cond_7

    .line 170
    .line 171
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    return-object p0

    .line 175
    :cond_7
    :goto_3
    return-object v0

    .line 176
    :cond_8
    return-object v2

    .line 177
    :array_0
    .array-data 2
        0x2ds
        0x5fs
    .end array-data
.end method

.method public final getBottomSheetMenuId()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->bottomSheetMenuId$delegate:Lz0/r0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/r0;->p()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getDisableScrubbing()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->disableScrubbing$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final getFormattedTimePattern()Lcom/apple/android/music/utils/U0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->formattedTimePattern:Lcom/apple/android/music/utils/U0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLanguageTracks()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getLanguageTracksState()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getMediaBrowser()LJ4/x;
    .locals 0

    .line 1
    sget-object p0, Lia/a;->a:Lia/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object p0, Lia/a;->f:LJ4/x;

    .line 7
    .line 8
    return-object p0
.end method

.method public final getMediaSubtitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->mediaSubtitle$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getMediaTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->mediaTitle$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getObservableIsMediaPlaying()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->observableIsMediaPlaying:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaybackPositionMillis()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->playbackPositionMillis:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSelectedSubtitleStyle()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/player2/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->selectedSubtitleStyle:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSelectedSubtitleTrack()Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getSelectedSubtitleTrackState()Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getShowBottomSheet()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->showBottomSheet$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final getSubtitleTracks()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getSubtitleTracksState()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getTotalDurationMillis()J
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getTotalDurationState()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public final getVolumeAsset(III)I
    .locals 0

    .line 1
    sub-int/2addr p3, p2

    .line 2
    div-int/lit8 p0, p3, 0x3

    .line 3
    .line 4
    mul-int/lit8 p3, p3, 0x2

    .line 5
    .line 6
    div-int/lit8 p3, p3, 0x3

    .line 7
    .line 8
    if-ne p1, p2, :cond_0

    .line 9
    .line 10
    const p0, 0x7f080659

    .line 11
    .line 12
    .line 13
    return p0

    .line 14
    :cond_0
    if-gt p1, p0, :cond_1

    .line 15
    .line 16
    const p0, 0x7f080657

    .line 17
    .line 18
    .line 19
    return p0

    .line 20
    :cond_1
    if-gt p1, p3, :cond_2

    .line 21
    .line 22
    const p0, 0x7f080658

    .line 23
    .line 24
    .line 25
    return p0

    .line 26
    :cond_2
    const p0, 0x7f080656

    .line 27
    .line 28
    .line 29
    return p0
.end method

.method public final getVolumeVectorResId()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->volumeVectorResId$delegate:Lz0/r0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/r0;->p()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final isMuteDisplayed()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isMuteDisplayed$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final isPauseDisplayed()Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPauseDisplayedState()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final isPiPSupported()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPiPSupported$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final isPlaybackSuppressed()Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPlaybackSuppressedState()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final isTableTopPosture()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isTableTopPosture:Z

    .line 2
    .line 3
    return p0
.end method

.method public final notifyPlaybackPosition(J)V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/player2/FullScreenVideoViewModel$d;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/apple/android/music/player2/FullScreenVideoViewModel$d;-><init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;JLkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onCleared()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->captionMgr:Landroid/view/accessibility/CaptioningManager;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->captionsListener:Lcom/apple/android/music/player2/FullScreenVideoViewModel$c;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Landroid/view/accessibility/CaptioningManager;->removeCaptioningChangeListener(Landroid/view/accessibility/CaptioningManager$CaptioningChangeListener;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final resetFadePlayerControlsJob()V
    .locals 1

    .line 1
    const-string v0, "resetFadePlayerControlsJob() explicitly called."

    invoke-direct {p0, v0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->resetFadePlayerControlsJob(Ljava/lang/String;)V

    return-void
.end method

.method public final resetIncrementPlaybackPositionJob(Loi/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "obtainPlaybackPosition"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "resetIncrementPlaybackPositionJob() explicitly called."

    .line 7
    .line 8
    invoke-direct {p0, v0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->cancelIncrementPlaybackPositionJob(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Lcom/apple/android/music/player2/FullScreenVideoViewModel$f;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/player2/FullScreenVideoViewModel$f;-><init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x3

    .line 22
    invoke-static {v0, v2, v2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->incrementPlaybackPositionJob:LNj/r0;

    .line 27
    .line 28
    return-void
.end method

.method public final setArePlayerControlsVisible(Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setArePlayerControlsVisibleState(Z)V

    .line 2
    .line 3
    .line 4
    const-string p1, "Player controls visibility explicitly set. Previous Job is now obsolete."

    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->resetFadePlayerControlsJob(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setBottomSheetMenuId(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->bottomSheetMenuId$delegate:Lz0/r0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/r0;->f(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setCaptionStyle(Landroid/view/accessibility/CaptioningManager$CaptionStyle;Ljava/lang/Float;)V
    .locals 1

    const-string v0, "userStyle"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    .line 1
    new-instance v0, Lcom/apple/android/music/player2/a;

    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result p2

    invoke-direct {v0, p1, p2}, Lcom/apple/android/music/player2/a;-><init>(Landroid/view/accessibility/CaptioningManager$CaptionStyle;F)V

    goto :goto_0

    .line 2
    :cond_0
    new-instance v0, Lcom/apple/android/music/player2/a;

    const/high16 p2, 0x3f800000    # 1.0f

    .line 3
    invoke-direct {v0, p1, p2}, Lcom/apple/android/music/player2/a;-><init>(Landroid/view/accessibility/CaptioningManager$CaptionStyle;F)V

    .line 4
    :goto_0
    invoke-direct {p0, v0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setCaptionStyle(Lcom/apple/android/music/player2/a;)V

    return-void
.end method

.method public final setDisableScrubbing(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->disableScrubbing$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setLanguageTracks(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->sortTracks(Ljava/util/List;Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V

    .line 3
    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setLanguageTracksState(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setMediaSubtitle(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->mediaSubtitle$delegate:Lz0/t0;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setMediaTitle(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->mediaTitle$delegate:Lz0/t0;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setMuteDisplayed(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isMuteDisplayed$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setPauseDisplayed(Z)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setPauseDisplayedState(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isMediaPlayingMutableData:Landroidx/lifecycle/MutableLiveData;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPlaybackSuppressed()Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {v0, p0}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final setPiPSupported(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPiPSupported$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setPlaybackSuppressed(Z)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setPlaybackSuppressedState(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isMediaPlayingMutableData:Landroidx/lifecycle/MutableLiveData;

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPauseDisplayed()Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {v0, p0}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final setSelectedSubtitleStyle(LQj/x0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQj/x0<",
            "Lcom/apple/android/music/player2/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->selectedSubtitleStyle:LQj/x0;

    .line 7
    .line 8
    return-void
.end method

.method public final setSelectedSubtitleTrack(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setSelectedSubtitleTrackState(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getSubtitleTracks()Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->sortTracks(Ljava/util/List;Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setShowBottomSheet(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->showBottomSheet$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setSubtitleTracks(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getSelectedSubtitleTrack()Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->sortTracks(Ljava/util/List;Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setSubtitleTracksState(Ljava/util/List;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setTableTopPosture(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isTableTopPosture:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setArePlayerControlsVisible(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final setTotalDurationMillis(J)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setTotalDurationState(J)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/utils/U0;

    .line 5
    .line 6
    sget v1, LHj/a;->d:I

    .line 7
    .line 8
    sget-object v1, LHj/c;->MILLISECONDS:LHj/c;

    .line 9
    .line 10
    invoke-static {p1, p2, v1}, LGj/a;->v(JLHj/c;)J

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    invoke-direct {v0, p1, p2}, Lcom/apple/android/music/utils/U0;-><init>(J)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->formattedTimePattern:Lcom/apple/android/music/utils/U0;

    .line 18
    .line 19
    return-void
.end method

.method public final setVolumeVectorResId(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->volumeVectorResId$delegate:Lz0/r0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/r0;->f(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
