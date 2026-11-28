package com.apple.android.music.player2;

import Gj.C1149a;
import J4.C1483x;
import Nj.C1699g;
import Nj.InterfaceC1721r0;
import android.app.Application;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.CaptioningManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.R;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.U0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.text.Collator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p202ja.C5125l;
import p202ja.C5127m;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC6998s0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u0000 ¶\u00012\u00020\u0001:\u0006·\u0001¸\u0001¹\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\bJ'\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b\t\u0010&J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b\n\u0010&J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b\u0013\u0010&J)\u0010*\u001a\u00020\u00062\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'2\b\u0010)\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b\"\u0010.R;\u00106\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R;\u0010:\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b7\u00101\u001a\u0004\b8\u00103\"\u0004\b9\u00105R/\u0010@\u001a\u0004\u0018\u00010\u001a2\b\u0010/\u001a\u0004\u0018\u00010\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b;\u00101\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR*\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR*\u0010M\u001a\u00020K2\u0006\u0010L\u001a\u00020K8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bM\u0010O\"\u0004\bP\u0010QR+\u0010U\u001a\u00020K2\u0006\u0010/\u001a\u00020K8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bR\u00101\u001a\u0004\bS\u0010O\"\u0004\bT\u0010QR+\u0010\\\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R+\u0010a\u001a\u00020$2\u0006\u0010/\u001a\u00020$8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b]\u00101\u001a\u0004\b^\u0010_\"\u0004\b`\u0010&R+\u0010e\u001a\u00020$2\u0006\u0010/\u001a\u00020$8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bb\u00101\u001a\u0004\bc\u0010_\"\u0004\bd\u0010&R+\u0010g\u001a\u00020K2\u0006\u0010/\u001a\u00020K8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bf\u00101\u001a\u0004\bg\u0010O\"\u0004\bh\u0010QR\"\u0010k\u001a\u0010\u0012\f\u0012\n j*\u0004\u0018\u00010K0K0i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001d\u0010n\u001a\b\u0012\u0004\u0012\u00020K0m8\u0006¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR+\u0010s\u001a\u00020K2\u0006\u0010/\u001a\u00020K8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\br\u00101\u001a\u0004\bs\u0010O\"\u0004\bt\u0010QR+\u0010v\u001a\u00020K2\u0006\u0010/\u001a\u00020K8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bu\u00101\u001a\u0004\bv\u0010O\"\u0004\bw\u0010QR+\u0010{\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bx\u0010W\u001a\u0004\by\u0010Y\"\u0004\bz\u0010[R+\u0010}\u001a\u00020K2\u0006\u0010/\u001a\u00020K8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b|\u00101\u001a\u0004\b}\u0010O\"\u0004\b~\u0010QR.\u0010\u0082\u0001\u001a\u00020K2\u0006\u0010/\u001a\u00020K8B@BX\u0082\u008e\u0002¢\u0006\u0014\n\u0004\b\u007f\u00101\u001a\u0005\b\u0080\u0001\u0010O\"\u0005\b\u0081\u0001\u0010QR1\u0010\u0088\u0001\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u000b8B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0005\b\u0087\u0001\u0010\u000eR+\u0010\u008a\u0001\u001a\u00030\u0089\u00012\u0007\u0010L\u001a\u00030\u0089\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0A8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010CR \u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0D8\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010F\u001a\u0005\b\u0090\u0001\u0010HR/\u0010\u0094\u0001\u001a\u00020K2\u0006\u0010/\u001a\u00020K8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0091\u0001\u00101\u001a\u0005\b\u0092\u0001\u0010O\"\u0005\b\u0093\u0001\u0010QR\u001c\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001c\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0097\u0001R\u001c\u0010\u009a\u0001\u001a\u00070\u0099\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001a\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0017\u0010¢\u0001\u001a\u0005\u0018\u00010\u009f\u00018F¢\u0006\b\u001a\u0006\b \u0001\u0010¡\u0001R7\u0010¥\u0001\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'2\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b£\u0001\u00103\"\u0005\b¤\u0001\u00105R7\u0010¨\u0001\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'2\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¦\u0001\u00103\"\u0005\b§\u0001\u00105R+\u0010«\u0001\u001a\u0004\u0018\u00010\u001a2\b\u0010L\u001a\u0004\u0018\u00010\u001a8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b©\u0001\u0010=\"\u0005\bª\u0001\u0010?R'\u0010¬\u0001\u001a\u00020K2\u0006\u0010L\u001a\u00020K8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¬\u0001\u0010O\"\u0005\b\u00ad\u0001\u0010QR'\u0010®\u0001\u001a\u00020K2\u0006\u0010L\u001a\u00020K8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b®\u0001\u0010O\"\u0005\b¯\u0001\u0010QR'\u0010²\u0001\u001a\u00020K2\u0006\u0010L\u001a\u00020K8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b°\u0001\u0010O\"\u0005\b±\u0001\u0010QR(\u0010µ\u0001\u001a\u00020\u000b2\u0006\u0010L\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0006\b³\u0001\u0010\u0086\u0001\"\u0005\b´\u0001\u0010\u000e¨\u0006º\u0001"}, d2 = {"Lcom/apple/android/music/player2/FullScreenVideoViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "onCleared", "()V", "resetFadePlayerControlsJob", "cancelFadePlayerControlsJob", "", "millis", "notifyPlaybackPosition", "(J)V", "Lkotlin/Function0;", "obtainPlaybackPosition", "resetIncrementPlaybackPositionJob", "(Loi/a;)V", "cancelIncrementPlaybackPositionJob", "", "currentVolume", "minVolume", "maxVolume", "getVolumeAsset", "(III)I", "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;", "desiredTrack", "getAvailableTrack", "(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;", "Landroid/view/accessibility/CaptioningManager$CaptionStyle;", "userStyle", "", "fontScale", "setCaptionStyle", "(Landroid/view/accessibility/CaptioningManager$CaptionStyle;Ljava/lang/Float;)V", "", "reason", "(Ljava/lang/String;)V", "", "tracks", "selectedTrack", "sortTracks", "(Ljava/util/List;Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V", "Lcom/apple/android/music/player2/a;", "styleInfo", "(Lcom/apple/android/music/player2/a;)V", "<set-?>", "languageTracksState$delegate", "Lz0/t0;", "getLanguageTracksState", "()Ljava/util/List;", "setLanguageTracksState", "(Ljava/util/List;)V", "languageTracksState", "subtitleTracksState$delegate", "getSubtitleTracksState", "setSubtitleTracksState", "subtitleTracksState", "selectedSubtitleTrackState$delegate", "getSelectedSubtitleTrackState", "()Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;", "setSelectedSubtitleTrackState", "(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V", "selectedSubtitleTrackState", "LQj/j0;", "selectedSubtitleStyleState", "LQj/j0;", "LQj/x0;", "selectedSubtitleStyle", "LQj/x0;", "getSelectedSubtitleStyle", "()LQj/x0;", "setSelectedSubtitleStyle", "(LQj/x0;)V", "", "value", "isTableTopPosture", "Z", "()Z", "setTableTopPosture", "(Z)V", "showBottomSheet$delegate", "getShowBottomSheet", "setShowBottomSheet", "showBottomSheet", "bottomSheetMenuId$delegate", "Lz0/r0;", "getBottomSheetMenuId", "()I", "setBottomSheetMenuId", "(I)V", "bottomSheetMenuId", "mediaTitle$delegate", "getMediaTitle", "()Ljava/lang/String;", "setMediaTitle", "mediaTitle", "mediaSubtitle$delegate", "getMediaSubtitle", "setMediaSubtitle", "mediaSubtitle", "isPauseDisplayedState$delegate", "isPauseDisplayedState", "setPauseDisplayedState", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "isMediaPlayingMutableData", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/H;", "observableIsMediaPlaying", "Landroidx/lifecycle/H;", "getObservableIsMediaPlaying", "()Landroidx/lifecycle/H;", "isPlaybackSuppressedState$delegate", "isPlaybackSuppressedState", "setPlaybackSuppressedState", "isPiPSupported$delegate", "isPiPSupported", "setPiPSupported", "volumeVectorResId$delegate", "getVolumeVectorResId", "setVolumeVectorResId", "volumeVectorResId", "isMuteDisplayed$delegate", "isMuteDisplayed", "setMuteDisplayed", "arePlayerControlsVisibleState$delegate", "getArePlayerControlsVisibleState", "setArePlayerControlsVisibleState", "arePlayerControlsVisibleState", "totalDurationState$delegate", "Lz0/s0;", "getTotalDurationState", "()J", "setTotalDurationState", "totalDurationState", "Lcom/apple/android/music/utils/U0;", "formattedTimePattern", "Lcom/apple/android/music/utils/U0;", "getFormattedTimePattern", "()Lcom/apple/android/music/utils/U0;", "playbackPositionFlow", "playbackPositionMillis", "getPlaybackPositionMillis", "disableScrubbing$delegate", "getDisableScrubbing", "setDisableScrubbing", "disableScrubbing", "LNj/r0;", "fadePlayerControlsJob", "LNj/r0;", "incrementPlaybackPositionJob", "Lcom/apple/android/music/player2/FullScreenVideoViewModel$c;", "captionsListener", "Lcom/apple/android/music/player2/FullScreenVideoViewModel$c;", "Landroid/view/accessibility/CaptioningManager;", "captionMgr", "Landroid/view/accessibility/CaptioningManager;", "LJ4/x;", "getMediaBrowser", "()LJ4/x;", "mediaBrowser", "getLanguageTracks", "setLanguageTracks", "languageTracks", "getSubtitleTracks", "setSubtitleTracks", "subtitleTracks", "getSelectedSubtitleTrack", "setSelectedSubtitleTrack", "selectedSubtitleTrack", "isPauseDisplayed", "setPauseDisplayed", "isPlaybackSuppressed", "setPlaybackSuppressed", "getArePlayerControlsVisible", "setArePlayerControlsVisible", "arePlayerControlsVisible", "getTotalDurationMillis", "setTotalDurationMillis", "totalDurationMillis", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "c", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FullScreenVideoViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final long FADE_PLAYER_CONTROLS_START_DELAY_MS = 3000;
    private static final long INCREMENT_PLAYBACK_POSITION_PERIOD_MS = 200;
    private static final String TAG = "FullScreenVideoViewModel";
    private static final b TRACK_COMPARATOR_FACTORY;

    /* JADX INFO: renamed from: arePlayerControlsVisibleState$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 arePlayerControlsVisibleState;

    /* JADX INFO: renamed from: bottomSheetMenuId$delegate, reason: from kotlin metadata */
    private final InterfaceC6996r0 bottomSheetMenuId;
    private final CaptioningManager captionMgr;
    private final c captionsListener;

    /* JADX INFO: renamed from: disableScrubbing$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 disableScrubbing;
    private InterfaceC1721r0 fadePlayerControlsJob;
    private U0 formattedTimePattern;
    private InterfaceC1721r0 incrementPlaybackPositionJob;
    private final MutableLiveData<Boolean> isMediaPlayingMutableData;

    /* JADX INFO: renamed from: isMuteDisplayed$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 isMuteDisplayed;

    /* JADX INFO: renamed from: isPauseDisplayedState$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 isPauseDisplayedState;

    /* JADX INFO: renamed from: isPiPSupported$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 isPiPSupported;

    /* JADX INFO: renamed from: isPlaybackSuppressedState$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 isPlaybackSuppressedState;
    private boolean isTableTopPosture;

    /* JADX INFO: renamed from: languageTracksState$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 languageTracksState;

    /* JADX INFO: renamed from: mediaSubtitle$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 mediaSubtitle;

    /* JADX INFO: renamed from: mediaTitle$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 mediaTitle;
    private final androidx.lifecycle.H<Boolean> observableIsMediaPlaying;
    private final Qj.j0<Long> playbackPositionFlow;
    private final Qj.x0<Long> playbackPositionMillis;
    private Qj.x0<C3980a> selectedSubtitleStyle;
    private final Qj.j0<C3980a> selectedSubtitleStyleState;

    /* JADX INFO: renamed from: selectedSubtitleTrackState$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 selectedSubtitleTrackState;

    /* JADX INFO: renamed from: showBottomSheet$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 showBottomSheet;

    /* JADX INFO: renamed from: subtitleTracksState$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 subtitleTracksState;

    /* JADX INFO: renamed from: totalDurationState$delegate, reason: from kotlin metadata */
    private final InterfaceC6998s0 totalDurationState;

    /* JADX INFO: renamed from: volumeVectorResId$delegate, reason: from kotlin metadata */
    private final InterfaceC6996r0 volumeVectorResId;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Object f47245c = p042bi.H.s(new Pair(4, 1), new Pair(3, 2));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MediaPlayerTrackInfo f47246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Locale f47247b;

        public final C3995l a() {
            Collator collator = Collator.getInstance();
            String languageTag = this.f47247b.toLanguageTag();
            String language = this.f47247b.getLanguage();
            MediaPlayerTrackInfo mediaPlayerTrackInfo = this.f47246a;
            if (mediaPlayerTrackInfo == null) {
                AtomicReference<C5125l.a> atomicReference = C5125l.f60877j;
                C5125l.a aVar = atomicReference.get();
                if (aVar != null) {
                    mediaPlayerTrackInfo = aVar.f60878a;
                } else {
                    Xj.c cVar = Nj.Y.f13596a;
                    MediaPlayerTrackInfo mediaPlayerTrackInfo2 = (MediaPlayerTrackInfo) C1699g.d(Xj.b.f26480b, new C5127m(2, null));
                    C5125l.a aVar2 = new C5125l.a(mediaPlayerTrackInfo2);
                    while (!atomicReference.compareAndSet(null, aVar2)) {
                        if (atomicReference.get() != null) {
                            C5125l.a aVar3 = atomicReference.get();
                            mediaPlayerTrackInfo = aVar3 != null ? aVar3.f60878a : null;
                        }
                    }
                    mediaPlayerTrackInfo = mediaPlayerTrackInfo2;
                }
            }
            return new C3995l(new C3994k(new C3993j(new C3992i(new C3991h(new C3990g(languageTag), language), mediaPlayerTrackInfo), collator)));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c extends CaptioningManager.CaptioningChangeListener {
        public c() {
        }

        @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
        public final void onFontScaleChanged(float f10) {
            C3980a c3980a;
            FullScreenVideoViewModel fullScreenVideoViewModel = FullScreenVideoViewModel.this;
            C3980a value = fullScreenVideoViewModel.getSelectedSubtitleStyle().getValue();
            if (value != null) {
                c3980a = new C3980a(value.f47358a, value.f47359b, value.f47360c, value.f47361d, value.f47362e, value.f47363f, value.f47364g, value.f47365h, value.f47366i, value.f47367j, value.f47368k, f10);
            } else {
                c3980a = new C3980a(f10, 2047);
            }
            fullScreenVideoViewModel.setCaptionStyle(c3980a);
        }

        @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
        public final void onUserStyleChanged(CaptioningManager.CaptionStyle userStyle) {
            kotlin.jvm.internal.l.g(userStyle, "userStyle");
            FullScreenVideoViewModel fullScreenVideoViewModel = FullScreenVideoViewModel.this;
            CaptioningManager captioningManager = fullScreenVideoViewModel.captionMgr;
            fullScreenVideoViewModel.setCaptionStyle(userStyle, captioningManager != null ? Float.valueOf(captioningManager.getFontScale()) : null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoViewModel$notifyPlaybackPosition$1", f = "FullScreenVideoViewModel.kt", l = {318}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47249a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f47251c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j10, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f47251c = j10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FullScreenVideoViewModel.this.new d(this.f47251c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f47249a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Qj.j0 j0Var = FullScreenVideoViewModel.this.playbackPositionFlow;
                Long l = new Long(this.f47251c);
                this.f47249a = 1;
                if (j0Var.emit(l, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoViewModel$resetFadePlayerControlsJob$1", f = "FullScreenVideoViewModel.kt", l = {BR.minLevelText}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47252a;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FullScreenVideoViewModel.this.new e(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f47252a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f47252a = 1;
                if (Nj.S.b(FullScreenVideoViewModel.FADE_PLAYER_CONTROLS_START_DELAY_MS, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            FullScreenVideoViewModel.this.setArePlayerControlsVisibleState(false);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoViewModel$resetIncrementPlaybackPositionJob$1", f = "FullScreenVideoViewModel.kt", l = {BR.pointerHeight, BR.popular}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f47255b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Long> f47257d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p308oi.a<Long> aVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f47257d = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = FullScreenVideoViewModel.this.new f(this.f47257d, continuation);
            fVar.f47255b = obj;
            return fVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0032  */
        /* JADX WARN: Code duplicated, block: B:17:0x0049  */
        /* JADX WARN: Code duplicated, block: B:21:0x0057  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
        
            if (Nj.S.b(com.apple.android.music.player2.FullScreenVideoViewModel.INCREMENT_PLAYBACK_POSITION_PERIOD_MS, r6) == r0) goto L20;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0054 -> B:7:0x0013). Please report as a decompilation issue!!! */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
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
                com.apple.android.music.player2.FullScreenVideoViewModel r1 = com.apple.android.music.player2.FullScreenVideoViewModel.this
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.player2.FullScreenVideoViewModel.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        b bVar = new b();
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.l.f(locale, "getDefault(...)");
        bVar.f47247b = locale;
        TRACK_COMPARATOR_FACTORY = bVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenVideoViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        CaptioningManager captioningManager = null;
        this.languageTracksState = C4.f.h(null);
        this.subtitleTracksState = C4.f.h(null);
        this.selectedSubtitleTrackState = C4.f.h(null);
        Qj.y0 y0VarA = Qj.z0.a(null);
        this.selectedSubtitleStyleState = y0VarA;
        this.selectedSubtitleStyle = Q0.f(y0VarA);
        Boolean bool = Boolean.FALSE;
        this.showBottomSheet = C4.f.h(bool);
        this.bottomSheetMenuId = new p506z0.A0(EnumC3996m.OVERFLOW.getId());
        this.mediaTitle = C4.f.h("");
        this.mediaSubtitle = C4.f.h("");
        this.isPauseDisplayedState = C4.f.h(bool);
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(Boolean.valueOf(isPauseDisplayed() && !isPlaybackSuppressed()));
        this.isMediaPlayingMutableData = mutableLiveData;
        this.observableIsMediaPlaying = mutableLiveData;
        this.isPlaybackSuppressedState = C4.f.h(bool);
        this.isPiPSupported = C4.f.h(bool);
        this.volumeVectorResId = new p506z0.A0(R.drawable.ic_video_player_volume_full);
        this.isMuteDisplayed = C4.f.h(bool);
        this.arePlayerControlsVisibleState = C4.f.h(bool);
        this.totalDurationState = new p506z0.B0(0L);
        int i10 = Hj.a.f6551d;
        this.formattedTimePattern = new U0(C1149a.u(0, Hj.c.MILLISECONDS));
        Qj.y0 y0VarA2 = Qj.z0.a(0L);
        this.playbackPositionFlow = y0VarA2;
        this.playbackPositionMillis = Q0.f(y0VarA2);
        this.disableScrubbing = C4.f.h(bool);
        c cVar = new c();
        this.captionsListener = cVar;
        Object systemService = application.getApplicationContext().getSystemService("captioning");
        CaptioningManager captioningManager2 = systemService instanceof CaptioningManager ? (CaptioningManager) systemService : null;
        if (captioningManager2 != null) {
            captioningManager2.addCaptioningChangeListener(cVar);
            CaptioningManager.CaptionStyle userStyle = captioningManager2.getUserStyle();
            kotlin.jvm.internal.l.f(userStyle, "getUserStyle(...)");
            setCaptionStyle(userStyle, Float.valueOf(captioningManager2.getFontScale()));
            captioningManager = captioningManager2;
        }
        this.captionMgr = captioningManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getArePlayerControlsVisibleState() {
        return ((Boolean) this.arePlayerControlsVisibleState.getValue()).booleanValue();
    }

    private final List<MediaPlayerTrackInfo> getLanguageTracksState() {
        return (List) this.languageTracksState.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final MediaPlayerTrackInfo getSelectedSubtitleTrackState() {
        return (MediaPlayerTrackInfo) this.selectedSubtitleTrackState.getValue();
    }

    private final List<MediaPlayerTrackInfo> getSubtitleTracksState() {
        return (List) this.subtitleTracksState.getValue();
    }

    private final long getTotalDurationState() {
        return this.totalDurationState.m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isPauseDisplayedState() {
        return ((Boolean) this.isPauseDisplayedState.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isPlaybackSuppressedState() {
        return ((Boolean) this.isPlaybackSuppressedState.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setArePlayerControlsVisibleState(boolean z10) {
        this.arePlayerControlsVisibleState.setValue(Boolean.valueOf(z10));
    }

    private final void setLanguageTracksState(List<MediaPlayerTrackInfo> list) {
        this.languageTracksState.setValue(list);
    }

    private final void setPauseDisplayedState(boolean z10) {
        this.isPauseDisplayedState.setValue(Boolean.valueOf(z10));
    }

    private final void setPlaybackSuppressedState(boolean z10) {
        this.isPlaybackSuppressedState.setValue(Boolean.valueOf(z10));
    }

    private final void setSelectedSubtitleTrackState(MediaPlayerTrackInfo mediaPlayerTrackInfo) {
        this.selectedSubtitleTrackState.setValue(mediaPlayerTrackInfo);
    }

    private final void setSubtitleTracksState(List<MediaPlayerTrackInfo> list) {
        this.subtitleTracksState.setValue(list);
    }

    private final void setTotalDurationState(long j10) {
        this.totalDurationState.r(j10);
    }

    private final void sortTracks(List<MediaPlayerTrackInfo> tracks, MediaPlayerTrackInfo selectedTrack) {
        b bVar = TRACK_COMPARATOR_FACTORY;
        bVar.f47246a = selectedTrack;
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.l.g(locale, "<set-?>");
        bVar.f47247b = locale;
        if (kotlin.jvm.internal.J.f(tracks)) {
            p042bi.s.P(tracks, bVar.a());
        } else if (tracks != null) {
            p042bi.v.E0(tracks, bVar.a());
        }
    }

    public final void cancelFadePlayerControlsJob() {
        cancelFadePlayerControlsJob("cancelFadePlayerControlsJob() explicitly called.");
    }

    public final void cancelIncrementPlaybackPositionJob() {
        cancelIncrementPlaybackPositionJob("cancelIncrementPlaybackPositionJob() explicitly called.");
    }

    public final boolean getArePlayerControlsVisible() {
        return getArePlayerControlsVisibleState();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    public final MediaPlayerTrackInfo getAvailableTrack(MediaPlayerTrackInfo desiredTrack) {
        MediaPlayerTrackInfo mediaPlayerTrackInfo;
        Object next;
        if (desiredTrack != null) {
            List<MediaPlayerTrackInfo> subtitleTracks = getSubtitleTracks();
            if (subtitleTracks != null) {
                Iterator<T> it = subtitleTracks.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    MediaPlayerTrackInfo mediaPlayerTrackInfo2 = (MediaPlayerTrackInfo) next;
                    if (kotlin.jvm.internal.l.c(mediaPlayerTrackInfo2.getLanguageTag(), desiredTrack.getLanguageTag()) && mediaPlayerTrackInfo2.getType() == desiredTrack.getType() && mediaPlayerTrackInfo2.getRoleFlags() == desiredTrack.getRoleFlags()) {
                        break;
                    }
                }
                mediaPlayerTrackInfo = (MediaPlayerTrackInfo) next;
                if (mediaPlayerTrackInfo != null) {
                    mediaPlayerTrackInfo.toString();
                } else {
                    mediaPlayerTrackInfo = null;
                }
            } else {
                mediaPlayerTrackInfo = null;
            }
            if (mediaPlayerTrackInfo != null) {
                return mediaPlayerTrackInfo;
            }
            String languageTag = desiredTrack.getLanguageTag();
            if (languageTag != null) {
                String str = (String) p042bi.v.d0(Gj.A.b0(languageTag, new char[]{'-', '_'}));
                if (str == null) {
                    str = "";
                }
                TreeSet treeSet = new TreeSet(TRACK_COMPARATOR_FACTORY.a());
                p042bi.n.h0(new MediaPlayerTrackInfo[0], treeSet);
                List<MediaPlayerTrackInfo> subtitleTracks2 = getSubtitleTracks();
                if (subtitleTracks2 != null) {
                    for (Object obj : subtitleTracks2) {
                        String languageTag2 = ((MediaPlayerTrackInfo) obj).getLanguageTag();
                        if (languageTag2 != null && Gj.w.E(languageTag2, str, false)) {
                            treeSet.add(obj);
                        }
                    }
                }
                MediaPlayerTrackInfo mediaPlayerTrackInfo3 = (MediaPlayerTrackInfo) p042bi.v.c0(treeSet);
                if (mediaPlayerTrackInfo3 != null) {
                    mediaPlayerTrackInfo3.toString();
                    return mediaPlayerTrackInfo3;
                }
            }
        }
        return null;
    }

    public final int getBottomSheetMenuId() {
        return this.bottomSheetMenuId.p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getDisableScrubbing() {
        return ((Boolean) this.disableScrubbing.getValue()).booleanValue();
    }

    public final U0 getFormattedTimePattern() {
        return this.formattedTimePattern;
    }

    public final List<MediaPlayerTrackInfo> getLanguageTracks() {
        return getLanguageTracksState();
    }

    public final C1483x getMediaBrowser() {
        p182ia.a.f59741a.getClass();
        return p182ia.a.f59746f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getMediaSubtitle() {
        return (String) this.mediaSubtitle.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getMediaTitle() {
        return (String) this.mediaTitle.getValue();
    }

    public final androidx.lifecycle.H<Boolean> getObservableIsMediaPlaying() {
        return this.observableIsMediaPlaying;
    }

    public final Qj.x0<Long> getPlaybackPositionMillis() {
        return this.playbackPositionMillis;
    }

    public final Qj.x0<C3980a> getSelectedSubtitleStyle() {
        return this.selectedSubtitleStyle;
    }

    public final MediaPlayerTrackInfo getSelectedSubtitleTrack() {
        return getSelectedSubtitleTrackState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getShowBottomSheet() {
        return ((Boolean) this.showBottomSheet.getValue()).booleanValue();
    }

    public final List<MediaPlayerTrackInfo> getSubtitleTracks() {
        return getSubtitleTracksState();
    }

    public final long getTotalDurationMillis() {
        return getTotalDurationState();
    }

    public final int getVolumeAsset(int currentVolume, int minVolume, int maxVolume) {
        int i10 = maxVolume - minVolume;
        int i11 = i10 / 3;
        int i12 = (i10 * 2) / 3;
        if (currentVolume == minVolume) {
            return R.drawable.ic_video_player_volume_muted;
        }
        if (currentVolume <= i11) {
            return R.drawable.ic_video_player_volume_low;
        }
        return currentVolume <= i12 ? R.drawable.ic_video_player_volume_medium : R.drawable.ic_video_player_volume_full;
    }

    public final int getVolumeVectorResId() {
        return this.volumeVectorResId.p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isMuteDisplayed() {
        return ((Boolean) this.isMuteDisplayed.getValue()).booleanValue();
    }

    public final boolean isPauseDisplayed() {
        return isPauseDisplayedState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isPiPSupported() {
        return ((Boolean) this.isPiPSupported.getValue()).booleanValue();
    }

    public final boolean isPlaybackSuppressed() {
        return isPlaybackSuppressedState();
    }

    /* JADX INFO: renamed from: isTableTopPosture, reason: from getter */
    public final boolean getIsTableTopPosture() {
        return this.isTableTopPosture;
    }

    public final void notifyPlaybackPosition(long millis) {
        C1699g.c(androidx.lifecycle.c0.a(this), null, null, new d(millis, null), 3);
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        CaptioningManager captioningManager = this.captionMgr;
        if (captioningManager != null) {
            captioningManager.removeCaptioningChangeListener(this.captionsListener);
        }
    }

    public final void resetFadePlayerControlsJob() {
        resetFadePlayerControlsJob("resetFadePlayerControlsJob() explicitly called.");
    }

    public final void resetIncrementPlaybackPositionJob(p308oi.a<Long> obtainPlaybackPosition) {
        kotlin.jvm.internal.l.g(obtainPlaybackPosition, "obtainPlaybackPosition");
        cancelIncrementPlaybackPositionJob("resetIncrementPlaybackPositionJob() explicitly called.");
        this.incrementPlaybackPositionJob = C1699g.c(androidx.lifecycle.c0.a(this), null, null, new f(obtainPlaybackPosition, null), 3);
    }

    public final void setArePlayerControlsVisible(boolean z10) {
        setArePlayerControlsVisibleState(z10);
        resetFadePlayerControlsJob("Player controls visibility explicitly set. Previous Job is now obsolete.");
    }

    public final void setBottomSheetMenuId(int i10) {
        this.bottomSheetMenuId.f(i10);
    }

    public final void setCaptionStyle(CaptioningManager.CaptionStyle userStyle, Float fontScale) {
        kotlin.jvm.internal.l.g(userStyle, "userStyle");
        setCaptionStyle(fontScale != null ? new C3980a(userStyle, fontScale.floatValue()) : new C3980a(userStyle, 1.0f));
    }

    public final void setDisableScrubbing(boolean z10) {
        this.disableScrubbing.setValue(Boolean.valueOf(z10));
    }

    public final void setLanguageTracks(List<MediaPlayerTrackInfo> list) {
        sortTracks(list, null);
        setLanguageTracksState(list);
    }

    public final void setMediaSubtitle(String str) {
        kotlin.jvm.internal.l.g(str, "<set-?>");
        this.mediaSubtitle.setValue(str);
    }

    public final void setMediaTitle(String str) {
        kotlin.jvm.internal.l.g(str, "<set-?>");
        this.mediaTitle.setValue(str);
    }

    public final void setMuteDisplayed(boolean z10) {
        this.isMuteDisplayed.setValue(Boolean.valueOf(z10));
    }

    public final void setPauseDisplayed(boolean z10) {
        setPauseDisplayedState(z10);
        ExtensionsKt.x(this.isMediaPlayingMutableData, Boolean.valueOf(z10 && !isPlaybackSuppressed()));
    }

    public final void setPiPSupported(boolean z10) {
        this.isPiPSupported.setValue(Boolean.valueOf(z10));
    }

    public final void setPlaybackSuppressed(boolean z10) {
        setPlaybackSuppressedState(z10);
        ExtensionsKt.x(this.isMediaPlayingMutableData, Boolean.valueOf(!z10 && isPauseDisplayed()));
    }

    public final void setSelectedSubtitleStyle(Qj.x0<C3980a> x0Var) {
        kotlin.jvm.internal.l.g(x0Var, "<set-?>");
        this.selectedSubtitleStyle = x0Var;
    }

    public final void setSelectedSubtitleTrack(MediaPlayerTrackInfo mediaPlayerTrackInfo) {
        setSelectedSubtitleTrackState(mediaPlayerTrackInfo);
        sortTracks(getSubtitleTracks(), mediaPlayerTrackInfo);
    }

    public final void setShowBottomSheet(boolean z10) {
        this.showBottomSheet.setValue(Boolean.valueOf(z10));
    }

    public final void setSubtitleTracks(List<MediaPlayerTrackInfo> list) {
        sortTracks(list, getSelectedSubtitleTrack());
        setSubtitleTracksState(list);
    }

    public final void setTableTopPosture(boolean z10) {
        this.isTableTopPosture = z10;
        if (z10) {
            setArePlayerControlsVisible(true);
        }
    }

    public final void setTotalDurationMillis(long j10) {
        setTotalDurationState(j10);
        int i10 = Hj.a.f6551d;
        this.formattedTimePattern = new U0(C1149a.v(j10, Hj.c.MILLISECONDS));
    }

    public final void setVolumeVectorResId(int i10) {
        this.volumeVectorResId.f(i10);
    }

    private final void cancelFadePlayerControlsJob(String reason) {
        InterfaceC1721r0 interfaceC1721r0 = this.fadePlayerControlsJob;
        if (interfaceC1721r0 != null) {
            J3.I.a(interfaceC1721r0, reason);
        }
        this.fadePlayerControlsJob = null;
    }

    private final void cancelIncrementPlaybackPositionJob(String reason) {
        InterfaceC1721r0 interfaceC1721r0 = this.incrementPlaybackPositionJob;
        if (interfaceC1721r0 != null) {
            J3.I.a(interfaceC1721r0, reason);
        }
        this.incrementPlaybackPositionJob = null;
    }

    private final void resetFadePlayerControlsJob(String reason) {
        cancelFadePlayerControlsJob(reason);
        Object systemService = getApplication().getApplicationContext().getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        Boolean boolValueOf = accessibilityManager != null ? Boolean.valueOf(accessibilityManager.isTouchExplorationEnabled()) : null;
        if (!getArePlayerControlsVisibleState() || !isPauseDisplayed() || this.isTableTopPosture || kotlin.jvm.internal.l.c(boolValueOf, Boolean.TRUE)) {
            return;
        }
        this.fadePlayerControlsJob = C1699g.c(androidx.lifecycle.c0.a(this), null, null, new e(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCaptionStyle(C3980a styleInfo) {
        if (styleInfo.a()) {
            styleInfo = null;
        }
        if (kotlin.jvm.internal.l.c(this.selectedSubtitleStyleState.getValue(), styleInfo)) {
            return;
        }
        this.selectedSubtitleStyleState.setValue(styleInfo);
        Objects.toString(styleInfo);
    }
}
