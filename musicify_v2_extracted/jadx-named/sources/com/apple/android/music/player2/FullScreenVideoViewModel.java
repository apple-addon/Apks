package com.apple.android.music.player2;

import ai.C8541r;
import android.app.Application;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.CaptioningManager;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10056H;
import bi.C10075n;
import bi.C10080s;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.utils.C15529U0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p149Gj.C1708A;
import p149Gj.C1710a;
import p149Gj.C1732w;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p195J3.C2460I;
import p196J4.C2806x;
import p292Nj.C4054H;
import p292Nj.C4075S;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p692ia.C19132a;
import p712ja.C19446l;
import p712ja.C19448m;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25506A0;
import p984z0.C25509B0;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25620s0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u0000 ¶\u00012\u00020\u0001:\u0006·\u0001¸\u0001¹\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\bJ'\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b\t\u0010&J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b\n\u0010&J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b\u0013\u0010&J)\u0010*\u001a\u00020\u00062\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'2\b\u0010)\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b\"\u0010.R;\u00106\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R;\u0010:\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b7\u00101\u001a\u0004\b8\u00103\"\u0004\b9\u00105R/\u0010@\u001a\u0004\u0018\u00010\u001a2\b\u0010/\u001a\u0004\u0018\u00010\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b;\u00101\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR*\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR*\u0010M\u001a\u00020K2\u0006\u0010L\u001a\u00020K8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bM\u0010O\"\u0004\bP\u0010QR+\u0010U\u001a\u00020K2\u0006\u0010/\u001a\u00020K8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bR\u00101\u001a\u0004\bS\u0010O\"\u0004\bT\u0010QR+\u0010\\\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R+\u0010a\u001a\u00020$2\u0006\u0010/\u001a\u00020$8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b]\u00101\u001a\u0004\b^\u0010_\"\u0004\b`\u0010&R+\u0010e\u001a\u00020$2\u0006\u0010/\u001a\u00020$8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bb\u00101\u001a\u0004\bc\u0010_\"\u0004\bd\u0010&R+\u0010g\u001a\u00020K2\u0006\u0010/\u001a\u00020K8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bf\u00101\u001a\u0004\bg\u0010O\"\u0004\bh\u0010QR\"\u0010k\u001a\u0010\u0012\f\u0012\n j*\u0004\u0018\u00010K0K0i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001d\u0010n\u001a\b\u0012\u0004\u0012\u00020K0m8\u0006¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR+\u0010s\u001a\u00020K2\u0006\u0010/\u001a\u00020K8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\br\u00101\u001a\u0004\bs\u0010O\"\u0004\bt\u0010QR+\u0010v\u001a\u00020K2\u0006\u0010/\u001a\u00020K8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bu\u00101\u001a\u0004\bv\u0010O\"\u0004\bw\u0010QR+\u0010{\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bx\u0010W\u001a\u0004\by\u0010Y\"\u0004\bz\u0010[R+\u0010}\u001a\u00020K2\u0006\u0010/\u001a\u00020K8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b|\u00101\u001a\u0004\b}\u0010O\"\u0004\b~\u0010QR.\u0010\u0082\u0001\u001a\u00020K2\u0006\u0010/\u001a\u00020K8B@BX\u0082\u008e\u0002¢\u0006\u0014\n\u0004\b\u007f\u00101\u001a\u0005\b\u0080\u0001\u0010O\"\u0005\b\u0081\u0001\u0010QR1\u0010\u0088\u0001\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u000b8B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0005\b\u0087\u0001\u0010\u000eR+\u0010\u008a\u0001\u001a\u00030\u0089\u00012\u0007\u0010L\u001a\u00030\u0089\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0A8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010CR \u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0D8\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010F\u001a\u0005\b\u0090\u0001\u0010HR/\u0010\u0094\u0001\u001a\u00020K2\u0006\u0010/\u001a\u00020K8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0091\u0001\u00101\u001a\u0005\b\u0092\u0001\u0010O\"\u0005\b\u0093\u0001\u0010QR\u001c\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001c\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0097\u0001R\u001c\u0010\u009a\u0001\u001a\u00070\u0099\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001a\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0017\u0010¢\u0001\u001a\u0005\u0018\u00010\u009f\u00018F¢\u0006\b\u001a\u0006\b \u0001\u0010¡\u0001R7\u0010¥\u0001\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'2\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b£\u0001\u00103\"\u0005\b¤\u0001\u00105R7\u0010¨\u0001\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'2\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¦\u0001\u00103\"\u0005\b§\u0001\u00105R+\u0010«\u0001\u001a\u0004\u0018\u00010\u001a2\b\u0010L\u001a\u0004\u0018\u00010\u001a8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b©\u0001\u0010=\"\u0005\bª\u0001\u0010?R'\u0010¬\u0001\u001a\u00020K2\u0006\u0010L\u001a\u00020K8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¬\u0001\u0010O\"\u0005\b\u00ad\u0001\u0010QR'\u0010®\u0001\u001a\u00020K2\u0006\u0010L\u001a\u00020K8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b®\u0001\u0010O\"\u0005\b¯\u0001\u0010QR'\u0010²\u0001\u001a\u00020K2\u0006\u0010L\u001a\u00020K8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b°\u0001\u0010O\"\u0005\b±\u0001\u0010QR(\u0010µ\u0001\u001a\u00020\u000b2\u0006\u0010L\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0006\b³\u0001\u0010\u0086\u0001\"\u0005\b´\u0001\u0010\u000e¨\u0006º\u0001"}, m26487d2 = {"Lcom/apple/android/music/player2/FullScreenVideoViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "onCleared", "()V", "resetFadePlayerControlsJob", "cancelFadePlayerControlsJob", "", "millis", "notifyPlaybackPosition", "(J)V", "Lkotlin/Function0;", "obtainPlaybackPosition", "resetIncrementPlaybackPositionJob", "(Loi/a;)V", "cancelIncrementPlaybackPositionJob", "", "currentVolume", "minVolume", "maxVolume", "getVolumeAsset", "(III)I", "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;", "desiredTrack", "getAvailableTrack", "(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;", "Landroid/view/accessibility/CaptioningManager$CaptionStyle;", "userStyle", "", "fontScale", "setCaptionStyle", "(Landroid/view/accessibility/CaptioningManager$CaptionStyle;Ljava/lang/Float;)V", "", "reason", "(Ljava/lang/String;)V", "", "tracks", "selectedTrack", "sortTracks", "(Ljava/util/List;Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V", "Lcom/apple/android/music/player2/a;", "styleInfo", "(Lcom/apple/android/music/player2/a;)V", "<set-?>", "languageTracksState$delegate", "Lz0/t0;", "getLanguageTracksState", "()Ljava/util/List;", "setLanguageTracksState", "(Ljava/util/List;)V", "languageTracksState", "subtitleTracksState$delegate", "getSubtitleTracksState", "setSubtitleTracksState", "subtitleTracksState", "selectedSubtitleTrackState$delegate", "getSelectedSubtitleTrackState", "()Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;", "setSelectedSubtitleTrackState", "(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V", "selectedSubtitleTrackState", "LQj/j0;", "selectedSubtitleStyleState", "LQj/j0;", "LQj/x0;", "selectedSubtitleStyle", "LQj/x0;", "getSelectedSubtitleStyle", "()LQj/x0;", "setSelectedSubtitleStyle", "(LQj/x0;)V", "", "value", "isTableTopPosture", "Z", "()Z", "setTableTopPosture", "(Z)V", "showBottomSheet$delegate", "getShowBottomSheet", "setShowBottomSheet", "showBottomSheet", "bottomSheetMenuId$delegate", "Lz0/r0;", "getBottomSheetMenuId", "()I", "setBottomSheetMenuId", "(I)V", "bottomSheetMenuId", "mediaTitle$delegate", "getMediaTitle", "()Ljava/lang/String;", "setMediaTitle", "mediaTitle", "mediaSubtitle$delegate", "getMediaSubtitle", "setMediaSubtitle", "mediaSubtitle", "isPauseDisplayedState$delegate", "isPauseDisplayedState", "setPauseDisplayedState", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "isMediaPlayingMutableData", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/H;", "observableIsMediaPlaying", "Landroidx/lifecycle/H;", "getObservableIsMediaPlaying", "()Landroidx/lifecycle/H;", "isPlaybackSuppressedState$delegate", "isPlaybackSuppressedState", "setPlaybackSuppressedState", "isPiPSupported$delegate", "isPiPSupported", "setPiPSupported", "volumeVectorResId$delegate", "getVolumeVectorResId", "setVolumeVectorResId", "volumeVectorResId", "isMuteDisplayed$delegate", "isMuteDisplayed", "setMuteDisplayed", "arePlayerControlsVisibleState$delegate", "getArePlayerControlsVisibleState", "setArePlayerControlsVisibleState", "arePlayerControlsVisibleState", "totalDurationState$delegate", "Lz0/s0;", "getTotalDurationState", "()J", "setTotalDurationState", "totalDurationState", "Lcom/apple/android/music/utils/U0;", "formattedTimePattern", "Lcom/apple/android/music/utils/U0;", "getFormattedTimePattern", "()Lcom/apple/android/music/utils/U0;", "playbackPositionFlow", "playbackPositionMillis", "getPlaybackPositionMillis", "disableScrubbing$delegate", "getDisableScrubbing", "setDisableScrubbing", "disableScrubbing", "LNj/r0;", "fadePlayerControlsJob", "LNj/r0;", "incrementPlaybackPositionJob", "Lcom/apple/android/music/player2/FullScreenVideoViewModel$c;", "captionsListener", "Lcom/apple/android/music/player2/FullScreenVideoViewModel$c;", "Landroid/view/accessibility/CaptioningManager;", "captionMgr", "Landroid/view/accessibility/CaptioningManager;", "LJ4/x;", "getMediaBrowser", "()LJ4/x;", "mediaBrowser", "getLanguageTracks", "setLanguageTracks", "languageTracks", "getSubtitleTracks", "setSubtitleTracks", "subtitleTracks", "getSelectedSubtitleTrack", "setSelectedSubtitleTrack", "selectedSubtitleTrack", "isPauseDisplayed", "setPauseDisplayed", "isPlaybackSuppressed", "setPlaybackSuppressed", "getArePlayerControlsVisible", "setArePlayerControlsVisible", "arePlayerControlsVisible", "getTotalDurationMillis", "setTotalDurationMillis", "totalDurationMillis", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "c", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FullScreenVideoViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final long FADE_PLAYER_CONTROLS_START_DELAY_MS = 3000;
    private static final long INCREMENT_PLAYBACK_POSITION_PERIOD_MS = 200;
    private static final String TAG = "FullScreenVideoViewModel";
    private static final C13929b TRACK_COMPARATOR_FACTORY;

    /* JADX INFO: renamed from: arePlayerControlsVisibleState$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 arePlayerControlsVisibleState;

    /* JADX INFO: renamed from: bottomSheetMenuId$delegate, reason: from kotlin metadata */
    private final InterfaceC25617r0 bottomSheetMenuId;
    private final CaptioningManager captionMgr;
    private final C13930c captionsListener;

    /* JADX INFO: renamed from: disableScrubbing$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 disableScrubbing;
    private InterfaceC4124r0 fadePlayerControlsJob;
    private C15529U0 formattedTimePattern;
    private InterfaceC4124r0 incrementPlaybackPositionJob;
    private final MutableLiveData<Boolean> isMediaPlayingMutableData;

    /* JADX INFO: renamed from: isMuteDisplayed$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 isMuteDisplayed;

    /* JADX INFO: renamed from: isPauseDisplayedState$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 isPauseDisplayedState;

    /* JADX INFO: renamed from: isPiPSupported$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 isPiPSupported;

    /* JADX INFO: renamed from: isPlaybackSuppressedState$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 isPlaybackSuppressedState;
    private boolean isTableTopPosture;

    /* JADX INFO: renamed from: languageTracksState$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 languageTracksState;

    /* JADX INFO: renamed from: mediaSubtitle$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 mediaSubtitle;

    /* JADX INFO: renamed from: mediaTitle$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 mediaTitle;
    private final AbstractC9138H<Boolean> observableIsMediaPlaying;
    private final InterfaceC4871j0<Long> playbackPositionFlow;
    private final InterfaceC4899x0<Long> playbackPositionMillis;
    private InterfaceC4899x0<C13953a> selectedSubtitleStyle;
    private final InterfaceC4871j0<C13953a> selectedSubtitleStyleState;

    /* JADX INFO: renamed from: selectedSubtitleTrackState$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 selectedSubtitleTrackState;

    /* JADX INFO: renamed from: showBottomSheet$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 showBottomSheet;

    /* JADX INFO: renamed from: subtitleTracksState$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 subtitleTracksState;

    /* JADX INFO: renamed from: totalDurationState$delegate, reason: from kotlin metadata */
    private final InterfaceC25620s0 totalDurationState;

    /* JADX INFO: renamed from: volumeVectorResId$delegate, reason: from kotlin metadata */
    private final InterfaceC25617r0 volumeVectorResId;

    /* JADX INFO: renamed from: com.apple.android.music.player2.FullScreenVideoViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13929b {

        /* JADX INFO: renamed from: c */
        public static final Object f48525c = C10056H.m14324s(new Pair(4, 1), new Pair(3, 2));

        /* JADX INFO: renamed from: a */
        public MediaPlayerTrackInfo f48526a;

        /* JADX INFO: renamed from: b */
        public Locale f48527b;

        /* JADX INFO: renamed from: a */
        public final C13975l m17540a() {
            Collator collator = Collator.getInstance();
            String languageTag = this.f48527b.toLanguageTag();
            String language = this.f48527b.getLanguage();
            MediaPlayerTrackInfo mediaPlayerTrackInfo = this.f48526a;
            if (mediaPlayerTrackInfo == null) {
                AtomicReference<C19446l.a> atomicReference = C19446l.f62461j;
                C19446l.a aVar = atomicReference.get();
                if (aVar != null) {
                    mediaPlayerTrackInfo = aVar.f62462a;
                } else {
                    C7858c c7858c = C4087Y.f13770a;
                    MediaPlayerTrackInfo mediaPlayerTrackInfo2 = (MediaPlayerTrackInfo) C4101g.m6222d(ExecutorC7857b.f26834b, new C19448m(2, null));
                    C19446l.a aVar2 = new C19446l.a(mediaPlayerTrackInfo2);
                    while (!atomicReference.compareAndSet(null, aVar2)) {
                        if (atomicReference.get() != null) {
                            C19446l.a aVar3 = atomicReference.get();
                            mediaPlayerTrackInfo = aVar3 != null ? aVar3.f62462a : null;
                        }
                    }
                    mediaPlayerTrackInfo = mediaPlayerTrackInfo2;
                }
            }
            return new C13975l(new C13973k(new C13971j(new C13969i(new C13967h(new C13965g(languageTag), language), mediaPlayerTrackInfo), collator)));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.FullScreenVideoViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class C13930c extends CaptioningManager.CaptioningChangeListener {
        public C13930c() {
        }

        @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
        public final void onFontScaleChanged(float f10) {
            C13953a c13953a;
            FullScreenVideoViewModel fullScreenVideoViewModel = FullScreenVideoViewModel.this;
            C13953a value = fullScreenVideoViewModel.getSelectedSubtitleStyle().getValue();
            if (value != null) {
                c13953a = new C13953a(value.f48642a, value.f48643b, value.f48644c, value.f48645d, value.f48646e, value.f48647f, value.f48648g, value.f48649h, value.f48650i, value.f48651j, value.f48652k, f10);
            } else {
                c13953a = new C13953a(f10, 2047);
            }
            fullScreenVideoViewModel.setCaptionStyle(c13953a);
        }

        @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
        public final void onUserStyleChanged(CaptioningManager.CaptionStyle userStyle) {
            C19981l.m26525g(userStyle, "userStyle");
            FullScreenVideoViewModel fullScreenVideoViewModel = FullScreenVideoViewModel.this;
            CaptioningManager captioningManager = fullScreenVideoViewModel.captionMgr;
            fullScreenVideoViewModel.setCaptionStyle(userStyle, captioningManager != null ? Float.valueOf(captioningManager.getFontScale()) : null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.FullScreenVideoViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player2.FullScreenVideoViewModel$notifyPlaybackPosition$1", m24904f = "FullScreenVideoViewModel.kt", m24905l = {318}, m24906m = "invokeSuspend")
    public static final class C13931d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f48529a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f48531c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13931d(long j10, Continuation<? super C13931d> continuation) {
            super(2, continuation);
            this.f48531c = j10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FullScreenVideoViewModel.this.new C13931d(this.f48531c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C13931d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f48529a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4871j0 interfaceC4871j0 = FullScreenVideoViewModel.this.playbackPositionFlow;
                Long l = new Long(this.f48531c);
                this.f48529a = 1;
                if (interfaceC4871j0.emit(l, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.FullScreenVideoViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player2.FullScreenVideoViewModel$resetFadePlayerControlsJob$1", m24904f = "FullScreenVideoViewModel.kt", m24905l = {C13449BR.minLevelText}, m24906m = "invokeSuspend")
    public static final class C13932e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f48532a;

        public C13932e(Continuation<? super C13932e> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FullScreenVideoViewModel.this.new C13932e(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C13932e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f48532a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f48532a = 1;
                if (C4075S.m6178b(FullScreenVideoViewModel.FADE_PLAYER_CONTROLS_START_DELAY_MS, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            FullScreenVideoViewModel.this.setArePlayerControlsVisibleState(false);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.FullScreenVideoViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player2.FullScreenVideoViewModel$resetIncrementPlaybackPositionJob$1", m24904f = "FullScreenVideoViewModel.kt", m24905l = {C13449BR.pointerHeight, C13449BR.popular}, m24906m = "invokeSuspend")
    public static final class C13933f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f48534a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f48535b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21222a<Long> f48537d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13933f(InterfaceC21222a<Long> interfaceC21222a, Continuation<? super C13933f> continuation) {
            super(2, continuation);
            this.f48537d = interfaceC21222a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13933f c13933f = FullScreenVideoViewModel.this.new C13933f(this.f48537d, continuation);
            c13933f.f48535b = obj;
            return c13933f;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C13933f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0032  */
        /* JADX WARN: Code duplicated, block: B:17:0x0049  */
        /* JADX WARN: Code duplicated, block: B:21:0x0057  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
        
            if (p292Nj.C4075S.m6178b(com.apple.android.music.player2.FullScreenVideoViewModel.INCREMENT_PLAYBACK_POSITION_PERIOD_MS, r6) == r0) goto L20;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0054 -> B:7:0x0013). Please report as a decompilation issue!!! */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            InterfaceC4052G interfaceC4052G2;
            InterfaceC4871j0 interfaceC4871j0;
            Long lInvoke;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f48534a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                interfaceC4052G = (InterfaceC4052G) this.f48535b;
                if (C4054H.m6148g(interfaceC4052G)) {
                    return Unit.f64582a;
                }
                interfaceC4871j0 = FullScreenVideoViewModel.this.playbackPositionFlow;
                lInvoke = this.f48537d.invoke();
                this.f48535b = interfaceC4052G;
                this.f48534a = 1;
                if (interfaceC4871j0.emit(lInvoke, this) != enumC18475a) {
                    interfaceC4052G2 = interfaceC4052G;
                    this.f48535b = interfaceC4052G2;
                    this.f48534a = 2;
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                interfaceC4052G2 = (InterfaceC4052G) this.f48535b;
                C8541r.m11034b(obj);
                this.f48535b = interfaceC4052G2;
                this.f48534a = 2;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G2 = (InterfaceC4052G) this.f48535b;
                C8541r.m11034b(obj);
            }
            interfaceC4052G = interfaceC4052G2;
            if (C4054H.m6148g(interfaceC4052G)) {
                return Unit.f64582a;
            }
            interfaceC4871j0 = FullScreenVideoViewModel.this.playbackPositionFlow;
            lInvoke = this.f48537d.invoke();
            this.f48535b = interfaceC4052G;
            this.f48534a = 1;
            if (interfaceC4871j0.emit(lInvoke, this) != enumC18475a) {
                interfaceC4052G2 = interfaceC4052G;
                this.f48535b = interfaceC4052G2;
                this.f48534a = 2;
            }
            return enumC18475a;
        }
    }

    static {
        C13929b c13929b = new C13929b();
        Locale locale = Locale.getDefault();
        C19981l.m26524f(locale, "getDefault(...)");
        c13929b.f48527b = locale;
        TRACK_COMPARATOR_FACTORY = c13929b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenVideoViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        CaptioningManager captioningManager = null;
        this.languageTracksState = C0558f.m1093h(null);
        this.subtitleTracksState = C0558f.m1093h(null);
        this.selectedSubtitleTrackState = C0558f.m1093h(null);
        C4901y0 c4901y0M7132a = C4903z0.m7132a(null);
        this.selectedSubtitleStyleState = c4901y0M7132a;
        this.selectedSubtitleStyle = C12947Q0.m16676f(c4901y0M7132a);
        Boolean bool = Boolean.FALSE;
        this.showBottomSheet = C0558f.m1093h(bool);
        this.bottomSheetMenuId = new C25506A0(EnumC13977m.OVERFLOW.getId());
        this.mediaTitle = C0558f.m1093h("");
        this.mediaSubtitle = C0558f.m1093h("");
        this.isPauseDisplayedState = C0558f.m1093h(bool);
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(Boolean.valueOf(isPauseDisplayed() && !isPlaybackSuppressed()));
        this.isMediaPlayingMutableData = mutableLiveData;
        this.observableIsMediaPlaying = mutableLiveData;
        this.isPlaybackSuppressedState = C0558f.m1093h(bool);
        this.isPiPSupported = C0558f.m1093h(bool);
        this.volumeVectorResId = new C25506A0(R.drawable.ic_video_player_volume_full);
        this.isMuteDisplayed = C0558f.m1093h(bool);
        this.arePlayerControlsVisibleState = C0558f.m1093h(bool);
        this.totalDurationState = new C25509B0(0L);
        int i10 = C2035a.f6615d;
        this.formattedTimePattern = new C15529U0(C1710a.m2907u(0, EnumC2037c.MILLISECONDS));
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(0L);
        this.playbackPositionFlow = c4901y0M7132a2;
        this.playbackPositionMillis = C12947Q0.m16676f(c4901y0M7132a2);
        this.disableScrubbing = C0558f.m1093h(bool);
        C13930c c13930c = new C13930c();
        this.captionsListener = c13930c;
        Object systemService = application.getApplicationContext().getSystemService("captioning");
        CaptioningManager captioningManager2 = systemService instanceof CaptioningManager ? (CaptioningManager) systemService : null;
        if (captioningManager2 != null) {
            captioningManager2.addCaptioningChangeListener(c13930c);
            CaptioningManager.CaptionStyle userStyle = captioningManager2.getUserStyle();
            C19981l.m26524f(userStyle, "getUserStyle(...)");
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
        return this.totalDurationState.mo31952m();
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
        this.totalDurationState.mo31953r(j10);
    }

    private final void sortTracks(List<MediaPlayerTrackInfo> tracks, MediaPlayerTrackInfo selectedTrack) {
        C13929b c13929b = TRACK_COMPARATOR_FACTORY;
        c13929b.f48526a = selectedTrack;
        Locale locale = Locale.getDefault();
        C19981l.m26525g(locale, "<set-?>");
        c13929b.f48527b = locale;
        if (C19968J.m26508f(tracks)) {
            C10080s.m14412P(tracks, c13929b.m17540a());
        } else if (tracks != null) {
            C10083v.m14418E0(tracks, c13929b.m17540a());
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
                    if (C19981l.m26521c(mediaPlayerTrackInfo2.getLanguageTag(), desiredTrack.getLanguageTag()) && mediaPlayerTrackInfo2.getType() == desiredTrack.getType() && mediaPlayerTrackInfo2.getRoleFlags() == desiredTrack.getRoleFlags()) {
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
                String str = (String) C10083v.m14448d0(C1708A.m2871b0(languageTag, new char[]{'-', '_'}));
                if (str == null) {
                    str = "";
                }
                TreeSet treeSet = new TreeSet(TRACK_COMPARATOR_FACTORY.m17540a());
                C10075n.m14374h0(new MediaPlayerTrackInfo[0], treeSet);
                List<MediaPlayerTrackInfo> subtitleTracks2 = getSubtitleTracks();
                if (subtitleTracks2 != null) {
                    for (Object obj : subtitleTracks2) {
                        String languageTag2 = ((MediaPlayerTrackInfo) obj).getLanguageTag();
                        if (languageTag2 != null && C1732w.m2973E(languageTag2, str, false)) {
                            treeSet.add(obj);
                        }
                    }
                }
                MediaPlayerTrackInfo mediaPlayerTrackInfo3 = (MediaPlayerTrackInfo) C10083v.m14447c0(treeSet);
                if (mediaPlayerTrackInfo3 != null) {
                    mediaPlayerTrackInfo3.toString();
                    return mediaPlayerTrackInfo3;
                }
            }
        }
        return null;
    }

    public final int getBottomSheetMenuId() {
        return this.bottomSheetMenuId.mo31950p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getDisableScrubbing() {
        return ((Boolean) this.disableScrubbing.getValue()).booleanValue();
    }

    public final C15529U0 getFormattedTimePattern() {
        return this.formattedTimePattern;
    }

    public final List<MediaPlayerTrackInfo> getLanguageTracks() {
        return getLanguageTracksState();
    }

    public final C2806x getMediaBrowser() {
        C19132a.f61309a.getClass();
        return C19132a.f61314f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getMediaSubtitle() {
        return (String) this.mediaSubtitle.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getMediaTitle() {
        return (String) this.mediaTitle.getValue();
    }

    public final AbstractC9138H<Boolean> getObservableIsMediaPlaying() {
        return this.observableIsMediaPlaying;
    }

    public final InterfaceC4899x0<Long> getPlaybackPositionMillis() {
        return this.playbackPositionMillis;
    }

    public final InterfaceC4899x0<C13953a> getSelectedSubtitleStyle() {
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
        return this.volumeVectorResId.mo31950p();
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
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C13931d(millis, null), 3);
    }

    @Override // androidx.lifecycle.AbstractC9159b0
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

    public final void resetIncrementPlaybackPositionJob(InterfaceC21222a<Long> obtainPlaybackPosition) {
        C19981l.m26525g(obtainPlaybackPosition, "obtainPlaybackPosition");
        cancelIncrementPlaybackPositionJob("resetIncrementPlaybackPositionJob() explicitly called.");
        this.incrementPlaybackPositionJob = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C13933f(obtainPlaybackPosition, null), 3);
    }

    public final void setArePlayerControlsVisible(boolean z10) {
        setArePlayerControlsVisibleState(z10);
        resetFadePlayerControlsJob("Player controls visibility explicitly set. Previous Job is now obsolete.");
    }

    public final void setBottomSheetMenuId(int i10) {
        this.bottomSheetMenuId.mo31949f(i10);
    }

    public final void setCaptionStyle(CaptioningManager.CaptionStyle userStyle, Float fontScale) {
        C19981l.m26525g(userStyle, "userStyle");
        setCaptionStyle(fontScale != null ? new C13953a(userStyle, fontScale.floatValue()) : new C13953a(userStyle, 1.0f));
    }

    public final void setDisableScrubbing(boolean z10) {
        this.disableScrubbing.setValue(Boolean.valueOf(z10));
    }

    public final void setLanguageTracks(List<MediaPlayerTrackInfo> list) {
        sortTracks(list, null);
        setLanguageTracksState(list);
    }

    public final void setMediaSubtitle(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.mediaSubtitle.setValue(str);
    }

    public final void setMediaTitle(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.mediaTitle.setValue(str);
    }

    public final void setMuteDisplayed(boolean z10) {
        this.isMuteDisplayed.setValue(Boolean.valueOf(z10));
    }

    public final void setPauseDisplayed(boolean z10) {
        setPauseDisplayedState(z10);
        ExtensionsKt.m19318x(this.isMediaPlayingMutableData, Boolean.valueOf(z10 && !isPlaybackSuppressed()));
    }

    public final void setPiPSupported(boolean z10) {
        this.isPiPSupported.setValue(Boolean.valueOf(z10));
    }

    public final void setPlaybackSuppressed(boolean z10) {
        setPlaybackSuppressedState(z10);
        ExtensionsKt.m19318x(this.isMediaPlayingMutableData, Boolean.valueOf(!z10 && isPauseDisplayed()));
    }

    public final void setSelectedSubtitleStyle(InterfaceC4899x0<C13953a> interfaceC4899x0) {
        C19981l.m26525g(interfaceC4899x0, "<set-?>");
        this.selectedSubtitleStyle = interfaceC4899x0;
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
        int i10 = C2035a.f6615d;
        this.formattedTimePattern = new C15529U0(C1710a.m2908v(j10, EnumC2037c.MILLISECONDS));
    }

    public final void setVolumeVectorResId(int i10) {
        this.volumeVectorResId.mo31949f(i10);
    }

    private final void cancelFadePlayerControlsJob(String reason) {
        InterfaceC4124r0 interfaceC4124r0 = this.fadePlayerControlsJob;
        if (interfaceC4124r0 != null) {
            C2460I.m3873a(interfaceC4124r0, reason);
        }
        this.fadePlayerControlsJob = null;
    }

    private final void cancelIncrementPlaybackPositionJob(String reason) {
        InterfaceC4124r0 interfaceC4124r0 = this.incrementPlaybackPositionJob;
        if (interfaceC4124r0 != null) {
            C2460I.m3873a(interfaceC4124r0, reason);
        }
        this.incrementPlaybackPositionJob = null;
    }

    private final void resetFadePlayerControlsJob(String reason) {
        cancelFadePlayerControlsJob(reason);
        Object systemService = getApplication().getApplicationContext().getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        Boolean boolValueOf = accessibilityManager != null ? Boolean.valueOf(accessibilityManager.isTouchExplorationEnabled()) : null;
        if (!getArePlayerControlsVisibleState() || !isPauseDisplayed() || this.isTableTopPosture || C19981l.m26521c(boolValueOf, Boolean.TRUE)) {
            return;
        }
        this.fadePlayerControlsJob = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C13932e(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCaptionStyle(C13953a styleInfo) {
        if (styleInfo.m17548a()) {
            styleInfo = null;
        }
        if (C19981l.m26521c(this.selectedSubtitleStyleState.getValue(), styleInfo)) {
            return;
        }
        this.selectedSubtitleStyleState.setValue(styleInfo);
        Objects.toString(styleInfo);
    }
}
