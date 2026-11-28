package com.apple.android.music.player.viewmodel;

import ai.C8541r;
import android.animation.Animator;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.CoroutineLiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import bi.C10077p;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.util.LocaleUtil;
import com.apple.android.music.ttml.C15349f;
import com.apple.android.music.ttml.C15353j;
import com.apple.android.music.ttml.javanative.model.LyricsAgent;
import com.apple.android.music.ttml.javanative.model.LyricsLine;
import com.apple.android.music.ttml.javanative.model.LyricsSectionVector;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.apple.android.music.utils.C15600z0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p074D8.C0817b;
import p074D8.C0821f;
import p089E1.C0976k;
import p108F.C1201b;
import p118F9.C1364j;
import p138G8.C1592m;
import p149Gj.C1708A;
import p170I.C2084W;
import p174I3.C2212d;
import p195J3.C2448C;
import p195J3.C2501h;
import p281N7.InterfaceC3927c;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.C4855b0;
import p377S.C5525E0;
import p377S.C5534H0;
import p377S.C5546M0;
import p424U5.C6628L;
import p658gc.C18715d;
import p679hi.InterfaceC18961a;
import p712ja.C19441i0;
import p712ja.C19455p0;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22015I9;
import p829q8.AbstractC22049K9;
import p950x9.C25000a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 ^2\u00020\u0001:\u0005_`abcB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\f\u0012\n\u0018\u00010\fj\u0004\u0018\u0001`\r0\n0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\t¢\u0006\u0004\b\u001a\u0010\u000fJ-\u0010!\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00180\t¢\u0006\u0004\b$\u0010\u000fJ\u0019\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u00180\t¢\u0006\u0004\b&\u0010\u000fJ\u0019\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00180\t¢\u0006\u0004\b(\u0010\u000fJ\u0015\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020#¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020%¢\u0006\u0004\b-\u0010.J%\u00102\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\u001f¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u0004\u0018\u00010\u001b2\u0006\u00100\u001a\u00020\u001b¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u00020\u00062\b\u00106\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b7\u00108R0\u0010:\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\f\u0012\n\u0018\u00010\fj\u0004\u0018\u0001`\r0\n098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R \u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u0018098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R \u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u0018098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R \u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u0018098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010;R \u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR \u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010;R\"\u0010C\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010I\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010\u0012\"\u0004\bL\u0010MR\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020\u001f0\t8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010\u000fR%\u0010R\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010\u001f0\u001f098\u0006¢\u0006\f\n\u0004\bR\u0010;\u001a\u0004\bS\u0010TR\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020\u001f0\t8\u0006¢\u0006\f\n\u0004\bU\u0010O\u001a\u0004\bV\u0010\u000fR%\u0010W\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010\u001f0\u001f098\u0006¢\u0006\f\n\u0004\bW\u0010;\u001a\u0004\bX\u0010TR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u001f0Y8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]¨\u0006d"}, m26487d2 = {"Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "onCleared", "()V", "Landroidx/lifecycle/H;", "Lkotlin/Pair;", "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "getLyricsResult", "()Landroidx/lifecycle/H;", "", "getCurrentLyricsAdamId", "()Ljava/lang/String;", "getCurrentLyricsId", "Lcom/apple/android/music/model/PlaybackItem;", "currentPlaybackItem", "loadLyrics", "(Lcom/apple/android/music/model/PlaybackItem;)V", "Lcom/apple/android/music/player/viewmodel/a;", "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;", "getLiveWordHighlightProperties", "", "lineId", "wordId", "wordAnimationDuration", "", "isBackgroundWord", "notifyWordHighlight", "(IIIZ)V", "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;", "getLiveShareLyricsLifetime", "Landroid/os/Bundle;", "getLiveHighlightedLineVisualProperties", "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$c;", "getLiveLyricsDeeplink", "stage", "notifyShareLyricsLifetime", "(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;)V", "visualProps", "describeHighlightedLine", "(Landroid/os/Bundle;)V", "adamId", "startMillis", "awaitPlayFromStartMillis", "setLyricsDeeplink", "(Ljava/lang/String;IZ)V", "getLyricLineIndex", "(I)Ljava/lang/Integer;", "songInfo", "buildTimeRangeToLyricsMap", "(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V", "Landroidx/lifecycle/MutableLiveData;", "mLyricsResult", "Landroidx/lifecycle/MutableLiveData;", "mShareLyricsLifetime", "mHighlightedLineViewProps", "mLyricsDeeplink", "Lcom/apple/android/music/utils/z0;", "mTimeRangeToLyricIndexMap", "Lcom/apple/android/music/utils/z0;", "mWordHighlightProps", "currentHighlightedLine", "I", "getCurrentHighlightedLine", "()I", "setCurrentHighlightedLine", "(I)V", "currentSystemLyricsLanguage", "Ljava/lang/String;", "getCurrentSystemLyricsLanguage", "setCurrentSystemLyricsLanguage", "(Ljava/lang/String;)V", "translationSelectedLiveResult", "Landroidx/lifecycle/H;", "getTranslationSelectedLiveResult", "kotlin.jvm.PlatformType", "translationAvailableLiveResult", "getTranslationAvailableLiveResult", "()Landroidx/lifecycle/MutableLiveData;", "pronunciationSelectedLiveResult", "getPronunciationSelectedLiveResult", "pronunciationAvailableLiveResult", "getPronunciationAvailableLiveResult", "Landroidx/lifecycle/MediatorLiveData;", "translationOrPronunciationSelectedLiveResult", "Landroidx/lifecycle/MediatorLiveData;", "getTranslationOrPronunciationSelectedLiveResult", "()Landroidx/lifecycle/MediatorLiveData;", "Companion", "b", "d", "c", "e", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlayerLyricsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "PlayerLyricsViewModel";
    private int currentHighlightedLine;
    private String currentSystemLyricsLanguage;
    private final MutableLiveData<C13898a<Bundle>> mHighlightedLineViewProps;
    private final MutableLiveData<C13898a<C13894c>> mLyricsDeeplink;
    private final MutableLiveData<Pair<SongInfo.SongInfoPtr, Exception>> mLyricsResult;
    private final MutableLiveData<C13898a<EnumC13895d>> mShareLyricsLifetime;
    private final C15600z0<Integer, Integer> mTimeRangeToLyricIndexMap;
    private final MutableLiveData<C13898a<C13896e>> mWordHighlightProps;
    private final MutableLiveData<Boolean> pronunciationAvailableLiveResult;
    private final AbstractC9138H<Boolean> pronunciationSelectedLiveResult;
    private final MutableLiveData<Boolean> translationAvailableLiveResult;
    private final MediatorLiveData<Boolean> translationOrPronunciationSelectedLiveResult;
    private final AbstractC9138H<Boolean> translationSelectedLiveResult;

    /* JADX INFO: renamed from: com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13892a {

        /* JADX INFO: renamed from: a */
        public final String f48395a;

        /* JADX INFO: renamed from: b */
        public final LyricsAgent.LyricsAgentNative.EnumC15355b f48396b;

        /* JADX INFO: renamed from: c */
        public final int f48397c;

        public C13892a(String str, LyricsAgent.LyricsAgentNative.EnumC15355b enumC15355b, int i10) {
            this.f48395a = str;
            this.f48396b = enumC15355b;
            this.f48397c = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C13892a)) {
                return false;
            }
            C13892a c13892a = (C13892a) obj;
            return C19981l.m26521c(this.f48395a, c13892a.f48395a) && this.f48396b == c13892a.f48396b && this.f48397c == c13892a.f48397c;
        }

        public final int hashCode() {
            int iHashCode = this.f48395a.hashCode() * 31;
            LyricsAgent.LyricsAgentNative.EnumC15355b enumC15355b = this.f48396b;
            return Integer.hashCode(this.f48397c) + ((iHashCode + (enumC15355b == null ? 0 : enumC15355b.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("AgentProperties(agentId=");
            sb2.append(this.f48395a);
            sb2.append(", agentType=");
            sb2.append(this.f48396b);
            sb2.append(", textAlignment=");
            return C1592m.m2677b(this.f48397c, ")", sb2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13894c {

        /* JADX INFO: renamed from: a */
        public final String f48398a;

        /* JADX INFO: renamed from: b */
        public final int f48399b;

        /* JADX INFO: renamed from: c */
        public final boolean f48400c;

        public C13894c(String str, int i10, boolean z10) {
            this.f48398a = str;
            this.f48399b = i10;
            this.f48400c = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C13894c)) {
                return false;
            }
            C13894c c13894c = (C13894c) obj;
            return C19981l.m26521c(this.f48398a, c13894c.f48398a) && this.f48399b == c13894c.f48399b && this.f48400c == c13894c.f48400c;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f48400c) + C2084W.m3470a(this.f48399b, this.f48398a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("LyricsDeeplink(adamId=");
            sb2.append(this.f48398a);
            sb2.append(", startMillis=");
            sb2.append(this.f48399b);
            sb2.append(", awaitPlayFromStartMillis=");
            return C2501h.m3991b(sb2, this.f48400c, ")");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC13895d {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ EnumC13895d[] $VALUES;
        public static final EnumC13895d LAUNCHING;
        public static final EnumC13895d REQUEST_TRANSITION_PROPERTIES;
        public static final EnumC13895d VISIBLE;

        static {
            EnumC13895d enumC13895d = new EnumC13895d("LAUNCHING", 0);
            LAUNCHING = enumC13895d;
            EnumC13895d enumC13895d2 = new EnumC13895d("REQUEST_TRANSITION_PROPERTIES", 1);
            REQUEST_TRANSITION_PROPERTIES = enumC13895d2;
            EnumC13895d enumC13895d3 = new EnumC13895d("VISIBLE", 2);
            VISIBLE = enumC13895d3;
            EnumC13895d[] enumC13895dArr = {enumC13895d, enumC13895d2, enumC13895d3};
            $VALUES = enumC13895dArr;
            $ENTRIES = C17167h0.m21477e(enumC13895dArr);
        }

        public EnumC13895d() {
            throw null;
        }

        public static EnumC13895d valueOf(String str) {
            return (EnumC13895d) Enum.valueOf(EnumC13895d.class, str);
        }

        public static EnumC13895d[] values() {
            return (EnumC13895d[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$loadLyrics$1", m24904f = "PlayerLyricsViewModel.kt", m24905l = {C13449BR.inLibrary}, m24906m = "invokeSuspend")
    public static final class C13897f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f48418a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f48420c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String[] f48421d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f48422e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String[] f48423f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ PlaybackItem f48424g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13897f(long j10, String[] strArr, long j11, String[] strArr2, PlaybackItem playbackItem, Continuation<? super C13897f> continuation) {
            super(2, continuation);
            this.f48420c = j10;
            this.f48421d = strArr;
            this.f48422e = j11;
            this.f48423f = strArr2;
            this.f48424g = playbackItem;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayerLyricsViewModel.this.new C13897f(this.f48420c, this.f48421d, this.f48422e, this.f48423f, this.f48424g, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C13897f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            SongInfo.SongInfoPtr songInfoPtrM19226f;
            Object objM19231e;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f48418a;
            PlayerLyricsViewModel playerLyricsViewModel = PlayerLyricsViewModel.this;
            PlaybackItem playbackItem = this.f48424g;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C18715d c18715dM24829d = C18715d.m24829d();
                    Context applicationContext = playerLyricsViewModel.getApplication().getApplicationContext();
                    c18715dM24829d.getClass();
                    if (C18715d.m24828c(applicationContext)) {
                        C15349f c15349f = new C15349f();
                        long j10 = this.f48420c;
                        String[] strArr = this.f48421d;
                        long j11 = this.f48422e;
                        String[] strArr2 = this.f48423f;
                        this.f48418a = 1;
                        objM19231e = c15349f.m19231e(j10, strArr, j11, strArr2, this);
                        if (objM19231e == enumC18475a) {
                            return enumC18475a;
                        }
                    } else {
                        new C15349f();
                        songInfoPtrM19226f = C15349f.m19226f(playbackItem.offlineLyricsFilePath(), this.f48420c, this.f48422e, new C5546M0(playbackItem, 12));
                    }
                    songInfoPtrM19226f.get().setScript(playerLyricsViewModel.getCurrentSystemLyricsLanguage());
                    ExtensionsKt.m19318x(playerLyricsViewModel.mLyricsResult, new Pair(songInfoPtrM19226f, null));
                    playerLyricsViewModel.buildTimeRangeToLyricsMap(songInfoPtrM19226f);
                    return Unit.f64582a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                objM19231e = obj;
                Pair pair = (Pair) objM19231e;
                songInfoPtrM19226f = (SongInfo.SongInfoPtr) pair.component1();
                MediaEntity mediaEntity = (MediaEntity) pair.component2();
                if (playbackItem.isDownloaded() && playbackItem.hasLyrics() && mediaEntity != null) {
                    String title = playbackItem.getTitle();
                    if (playbackItem instanceof BaseContentItem) {
                        String unused = PlayerLyricsViewModel.TAG;
                        C0821f c0821f = C0821f.f2777a;
                        C0817b c0817b = new C0817b((BaseContentItem) playbackItem, C25000a2.m31161d(mediaEntity));
                        c0821f.getClass();
                        C0821f.m1466b(c0817b);
                    } else {
                        C4060K.m6151c(Log.w(PlayerLyricsViewModel.TAG, "loadLyrics(): Cannot cache lyrics: currentPlaybackItem (" + title + ") is not a BaseContentItem"));
                    }
                }
                songInfoPtrM19226f.get().setScript(playerLyricsViewModel.getCurrentSystemLyricsLanguage());
                ExtensionsKt.m19318x(playerLyricsViewModel.mLyricsResult, new Pair(songInfoPtrM19226f, null));
                playerLyricsViewModel.buildTimeRangeToLyricsMap(songInfoPtrM19226f);
            } catch (Exception e10) {
                String unused2 = PlayerLyricsViewModel.TAG;
                e10.getMessage();
                ExtensionsKt.m19318x(playerLyricsViewModel.mLyricsResult, new Pair(null, e10));
                playerLyricsViewModel.buildTimeRangeToLyricsMap(null);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerLyricsViewModel(Application application) {
        super(application);
        int i10 = 1;
        int i11 = 2;
        C19981l.m26525g(application, "application");
        this.mLyricsResult = new MutableLiveData<>();
        this.mShareLyricsLifetime = new MutableLiveData<>();
        this.mHighlightedLineViewProps = new MutableLiveData<>();
        this.mLyricsDeeplink = new MutableLiveData<>();
        this.mTimeRangeToLyricIndexMap = new C15600z0<>();
        this.mWordHighlightProps = new MutableLiveData<>();
        this.currentHighlightedLine = -1;
        this.currentSystemLyricsLanguage = LocaleUtil.getSystemLyricsLanguage();
        C19441i0 c19441i0 = C19441i0.f62417a;
        CoroutineLiveData coroutineLiveDataM12819b = C9180n.m12819b(C19441i0.m25798j(), C9161c0.m12808a(this).f78153a, 2);
        this.translationSelectedLiveResult = coroutineLiveDataM12819b;
        Boolean bool = Boolean.FALSE;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(bool);
        this.translationAvailableLiveResult = mutableLiveData;
        CoroutineLiveData coroutineLiveDataM12819b2 = C9180n.m12819b(new C4855b0(C19441i0.m25796h().m25678c(C19441i0.f62427k, bool), new C19455p0(2, null)), C9161c0.m12808a(this).f78153a, 2);
        this.pronunciationSelectedLiveResult = coroutineLiveDataM12819b2;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>(bool);
        this.pronunciationAvailableLiveResult = mutableLiveData2;
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        mediatorLiveData.addSource(coroutineLiveDataM12819b, new PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0(new C0976k(mediatorLiveData, i11, this)));
        mediatorLiveData.addSource(coroutineLiveDataM12819b2, new PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0(new C5525E0(mediatorLiveData, i10, this)));
        mediatorLiveData.addSource(mutableLiveData, new PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0(new C5534H0(mediatorLiveData, i11, this)));
        mediatorLiveData.addSource(mutableLiveData2, new PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0(new C6628L(mediatorLiveData, i10, this)));
        this.translationOrPronunciationSelectedLiveResult = mediatorLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void buildTimeRangeToLyricsMap(SongInfo.SongInfoPtr songInfo) {
        SongInfo.SongInfoNative songInfoNative;
        LyricsSectionVector sections;
        this.mTimeRangeToLyricIndexMap.f52877a.clear();
        if (songInfo == null || (songInfoNative = songInfo.get()) == null || (sections = songInfoNative.getSections()) == null) {
            return;
        }
        C15353j c15353j = new C15353j(sections);
        int iM19236b = c15353j.m19236b();
        for (int i10 = 0; i10 < iM19236b; i10++) {
            LyricsLine.LyricsLineNative lyricsLineNative = c15353j.m19235a(i10).get();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    public static final Unit translationOrPronunciationSelectedLiveResult$lambda$4$lambda$0(MediatorLiveData mediatorLiveData, PlayerLyricsViewModel playerLyricsViewModel, Boolean bool) {
        boolean z10;
        if (bool.booleanValue() && C19981l.m26521c(playerLyricsViewModel.translationAvailableLiveResult.getValue(), Boolean.TRUE)) {
            z10 = true;
        } else {
            Boolean value = playerLyricsViewModel.pronunciationSelectedLiveResult.getValue();
            Boolean bool2 = Boolean.TRUE;
            if (C19981l.m26521c(value, bool2) && C19981l.m26521c(playerLyricsViewModel.pronunciationAvailableLiveResult.getValue(), bool2)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        ExtensionsKt.m19318x(mediatorLiveData, Boolean.valueOf(z10));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    public static final Unit translationOrPronunciationSelectedLiveResult$lambda$4$lambda$1(MediatorLiveData mediatorLiveData, PlayerLyricsViewModel playerLyricsViewModel, Boolean bool) {
        boolean z10;
        if (bool.booleanValue() && C19981l.m26521c(playerLyricsViewModel.pronunciationAvailableLiveResult.getValue(), Boolean.TRUE)) {
            z10 = true;
        } else {
            Boolean value = playerLyricsViewModel.translationSelectedLiveResult.getValue();
            Boolean bool2 = Boolean.TRUE;
            if (C19981l.m26521c(value, bool2) && C19981l.m26521c(playerLyricsViewModel.translationAvailableLiveResult.getValue(), bool2)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        ExtensionsKt.m19318x(mediatorLiveData, Boolean.valueOf(z10));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit translationOrPronunciationSelectedLiveResult$lambda$4$lambda$2(MediatorLiveData mediatorLiveData, PlayerLyricsViewModel playerLyricsViewModel, Boolean bool) {
        Boolean value = playerLyricsViewModel.translationSelectedLiveResult.getValue();
        Boolean bool2 = Boolean.TRUE;
        ExtensionsKt.m19318x(mediatorLiveData, Boolean.valueOf((C19981l.m26521c(value, bool2) && bool.booleanValue()) || (C19981l.m26521c(playerLyricsViewModel.pronunciationSelectedLiveResult.getValue(), bool2) && C19981l.m26521c(playerLyricsViewModel.pronunciationAvailableLiveResult.getValue(), bool2))));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit translationOrPronunciationSelectedLiveResult$lambda$4$lambda$3(MediatorLiveData mediatorLiveData, PlayerLyricsViewModel playerLyricsViewModel, Boolean bool) {
        Boolean value = playerLyricsViewModel.pronunciationSelectedLiveResult.getValue();
        Boolean bool2 = Boolean.TRUE;
        ExtensionsKt.m19318x(mediatorLiveData, Boolean.valueOf((C19981l.m26521c(value, bool2) && bool.booleanValue()) || (C19981l.m26521c(playerLyricsViewModel.translationSelectedLiveResult.getValue(), bool2) && C19981l.m26521c(playerLyricsViewModel.translationAvailableLiveResult.getValue(), bool2))));
        return Unit.f64582a;
    }

    public final void describeHighlightedLine(Bundle visualProps) {
        C19981l.m26525g(visualProps, "visualProps");
        this.mHighlightedLineViewProps.setValue(new C13898a<>(visualProps));
    }

    public final int getCurrentHighlightedLine() {
        return this.currentHighlightedLine;
    }

    public final String getCurrentLyricsAdamId() {
        SongInfo.SongInfoPtr first;
        SongInfo.SongInfoNative songInfoNative;
        Pair<SongInfo.SongInfoPtr, Exception> value = this.mLyricsResult.getValue();
        if (value == null || (first = value.getFirst()) == null || (songInfoNative = first.get()) == null) {
            return null;
        }
        return Long.valueOf(songInfoNative.getAdamId()).toString();
    }

    public final String getCurrentLyricsId() {
        SongInfo.SongInfoPtr first;
        SongInfo.SongInfoNative songInfoNative;
        Pair<SongInfo.SongInfoPtr, Exception> value = this.mLyricsResult.getValue();
        if (value == null || (first = value.getFirst()) == null || (songInfoNative = first.get()) == null) {
            return null;
        }
        return songInfoNative.getLyricsId();
    }

    public final String getCurrentSystemLyricsLanguage() {
        return this.currentSystemLyricsLanguage;
    }

    public final AbstractC9138H<C13898a<Bundle>> getLiveHighlightedLineVisualProperties() {
        return this.mHighlightedLineViewProps;
    }

    public final AbstractC9138H<C13898a<C13894c>> getLiveLyricsDeeplink() {
        return this.mLyricsDeeplink;
    }

    public final AbstractC9138H<C13898a<EnumC13895d>> getLiveShareLyricsLifetime() {
        return this.mShareLyricsLifetime;
    }

    public final AbstractC9138H<C13898a<C13896e>> getLiveWordHighlightProperties() {
        return this.mWordHighlightProps;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0037  */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final Integer getLyricLineIndex(int startMillis) {
        C15600z0.a aVar;
        C15600z0<Integer, Integer> c15600z0 = this.mTimeRangeToLyricIndexMap;
        Integer numValueOf = Integer.valueOf(startMillis);
        c15600z0.getClass();
        TreeMap<B, C15600z0.b<B, V>> treeMap = c15600z0.f52877a;
        Map.Entry entryFloorEntry = treeMap.floorEntry(numValueOf);
        if (entryFloorEntry == null) {
            aVar = C15600z0.a.OUT_OF_RANGE_MIN;
        } else {
            if (numValueOf.compareTo(((C15600z0.b) entryFloorEntry.getValue()).f52878a) <= 0) {
                aVar = C15600z0.a.IN_RANGE;
            } else {
                aVar = C19981l.m26521c(treeMap.lastKey(), entryFloorEntry.getKey()) ? C15600z0.a.OUT_OF_RANGE_MAX : C15600z0.a.HOLE;
            }
            if (aVar == null) {
                aVar = C15600z0.a.OUT_OF_RANGE_MIN;
            }
        }
        if (aVar == C15600z0.a.IN_RANGE) {
            return this.mTimeRangeToLyricIndexMap.m19499a(Integer.valueOf(startMillis));
        }
        Objects.toString(aVar);
        return null;
    }

    public final AbstractC9138H<Pair<SongInfo.SongInfoPtr, Exception>> getLyricsResult() {
        return this.mLyricsResult;
    }

    public final MutableLiveData<Boolean> getPronunciationAvailableLiveResult() {
        return this.pronunciationAvailableLiveResult;
    }

    public final AbstractC9138H<Boolean> getPronunciationSelectedLiveResult() {
        return this.pronunciationSelectedLiveResult;
    }

    public final MutableLiveData<Boolean> getTranslationAvailableLiveResult() {
        return this.translationAvailableLiveResult;
    }

    public final MediatorLiveData<Boolean> getTranslationOrPronunciationSelectedLiveResult() {
        return this.translationOrPronunciationSelectedLiveResult;
    }

    public final AbstractC9138H<Boolean> getTranslationSelectedLiveResult() {
        return this.translationSelectedLiveResult;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0086  */
    public final void loadLyrics(PlaybackItem currentPlaybackItem) {
        String[] strArr;
        C19981l.m26525g(currentPlaybackItem, "currentPlaybackItem");
        if (!currentPlaybackItem.hasLyrics() && !currentPlaybackItem.hasCustomLyrics()) {
            currentPlaybackItem.getId();
            ExtensionsKt.m19318x(this.mLyricsResult, new Pair(null, null));
            buildTimeRangeToLyricsMap(null);
            return;
        }
        long j10 = Long.parseLong(currentPlaybackItem.getId());
        long queueId = currentPlaybackItem.getQueueId();
        String[] strArr2 = {this.currentSystemLyricsLanguage};
        Locale locale = Locale.getDefault();
        List<String> systemLyricsScripts = LocaleUtil.getSystemLyricsScripts();
        if (systemLyricsScripts != null) {
            List<String> list = systemLyricsScripts;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
            for (String str : list) {
                arrayList.add(locale.getLanguage() + "-" + str);
            }
            strArr = (String[]) arrayList.toArray(new String[0]);
            if (strArr == null) {
                strArr = new String[0];
            }
        } else {
            strArr = new String[0];
        }
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C13897f(j10, strArr2, queueId, strArr, currentPlaybackItem, null), 3);
    }

    public final void notifyShareLyricsLifetime(EnumC13895d stage) {
        C19981l.m26525g(stage, "stage");
        this.mShareLyricsLifetime.setValue(new C13898a<>(stage));
    }

    public final void notifyWordHighlight(int lineId, int wordId, int wordAnimationDuration, boolean isBackgroundWord) {
        this.mWordHighlightProps.setValue(new C13898a<>(new C13896e(lineId, wordId, null, 0, wordAnimationDuration, isBackgroundWord, null, null, 876)));
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        ExtensionsKt.m19318x(this.mLyricsResult, new Pair(null, null));
        MediatorLiveData<Boolean> mediatorLiveData = this.translationOrPronunciationSelectedLiveResult;
        mediatorLiveData.removeSource(this.translationSelectedLiveResult);
        mediatorLiveData.removeSource(this.pronunciationSelectedLiveResult);
        mediatorLiveData.removeSource(this.translationAvailableLiveResult);
        mediatorLiveData.removeSource(this.pronunciationAvailableLiveResult);
    }

    public final void setCurrentHighlightedLine(int i10) {
        this.currentHighlightedLine = i10;
    }

    public final void setCurrentSystemLyricsLanguage(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.currentSystemLyricsLanguage = str;
    }

    public final void setLyricsDeeplink(String adamId, int startMillis, boolean awaitPlayFromStartMillis) {
        C19981l.m26525g(adamId, "adamId");
        this.mLyricsDeeplink.setValue(new C13898a<>(new C13894c(adamId, startMillis, awaitPlayFromStartMillis)));
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13896e {

        /* JADX INFO: renamed from: a */
        public final int f48401a;

        /* JADX INFO: renamed from: b */
        public final int f48402b;

        /* JADX INFO: renamed from: c */
        public final String f48403c;

        /* JADX INFO: renamed from: d */
        public final int f48404d;

        /* JADX INFO: renamed from: e */
        public final int f48405e;

        /* JADX INFO: renamed from: f */
        public int f48406f;

        /* JADX INFO: renamed from: g */
        public int f48407g;

        /* JADX INFO: renamed from: h */
        public final boolean f48408h;

        /* JADX INFO: renamed from: i */
        public ViewDataBinding f48409i;

        /* JADX INFO: renamed from: j */
        public final ViewDataBinding f48410j;

        /* JADX INFO: renamed from: k */
        public ArrayList f48411k;

        /* JADX INFO: renamed from: l */
        public Integer f48412l;

        /* JADX INFO: renamed from: m */
        public boolean f48413m;

        /* JADX INFO: renamed from: n */
        public final LinkedHashMap f48414n;

        /* JADX INFO: renamed from: o */
        public Animator f48415o;

        /* JADX INFO: renamed from: p */
        public final C1201b<Animator> f48416p;

        /* JADX INFO: renamed from: q */
        public boolean f48417q;

        public C13896e(int i10, int i11, String wordText, int i12, int i13, int i14, int i15, boolean z10, ViewDataBinding viewDataBinding, ViewDataBinding viewDataBinding2) {
            C19981l.m26525g(wordText, "wordText");
            this.f48401a = i10;
            this.f48402b = i11;
            this.f48403c = wordText;
            this.f48404d = i12;
            this.f48405e = i13;
            this.f48406f = i14;
            this.f48407g = i15;
            this.f48408h = z10;
            this.f48409i = viewDataBinding;
            this.f48410j = viewDataBinding2;
            this.f48414n = new LinkedHashMap();
            this.f48416p = new C1201b<>(null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m17529a() {
            int i10;
            this.f48417q = true;
            C1201b<Animator> c1201b = this.f48416p;
            if (!c1201b.isEmpty() && (i10 = c1201b.f3596c - 1) >= 0) {
                while (true) {
                    int i11 = i10 - 1;
                    Animator animator = (Animator) c1201b.f3595b[i10];
                    InterfaceC3927c interfaceC3927c = animator instanceof InterfaceC3927c ? (InterfaceC3927c) animator : null;
                    if (C19981l.m26521c(interfaceC3927c != null ? interfaceC3927c.getTag() : null, "KARAOKE_WORD_LIFT_TAG")) {
                        if (animator != 0) {
                            animator.cancel();
                        }
                        if (i10 < c1201b.f3596c) {
                            c1201b.m2089d(i10);
                        }
                    }
                    if (i11 < 0) {
                        break;
                    } else {
                        i10 = i11;
                    }
                }
            }
            this.f48417q = false;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C13896e)) {
                return false;
            }
            C13896e c13896e = (C13896e) obj;
            return this.f48401a == c13896e.f48401a && this.f48402b == c13896e.f48402b && C19981l.m26521c(this.f48403c, c13896e.f48403c) && this.f48404d == c13896e.f48404d && this.f48405e == c13896e.f48405e && this.f48406f == c13896e.f48406f && this.f48407g == c13896e.f48407g && this.f48408h == c13896e.f48408h && C19981l.m26521c(this.f48409i, c13896e.f48409i) && C19981l.m26521c(this.f48410j, c13896e.f48410j);
        }

        public final int hashCode() {
            int iM2296b = C1364j.m2296b(C2084W.m3470a(this.f48407g, C2084W.m3470a(this.f48406f, C2084W.m3470a(this.f48405e, C2084W.m3470a(this.f48404d, C2448C.m3853a(C2084W.m3470a(this.f48402b, Integer.hashCode(this.f48401a) * 31, 31), 31, this.f48403c), 31), 31), 31), 31), 31, this.f48408h);
            ViewDataBinding viewDataBinding = this.f48409i;
            int iHashCode = (iM2296b + (viewDataBinding == null ? 0 : viewDataBinding.hashCode())) * 31;
            ViewDataBinding viewDataBinding2 = this.f48410j;
            return iHashCode + (viewDataBinding2 != null ? viewDataBinding2.hashCode() : 0);
        }

        public final String toString() {
            int i10 = this.f48406f;
            int i11 = this.f48407g;
            ViewDataBinding viewDataBinding = this.f48409i;
            StringBuilder sb2 = new StringBuilder("WordProperties(lineId=");
            sb2.append(this.f48401a);
            sb2.append(", wordId=");
            sb2.append(this.f48402b);
            sb2.append(", wordText=");
            sb2.append(this.f48403c);
            sb2.append(", begin=");
            sb2.append(this.f48404d);
            sb2.append(", duration=");
            C2212d.m3579f(sb2, this.f48405e, ", cumulativeDuration=", i10, ", cumulativeWordLength=");
            sb2.append(i11);
            sb2.append(", isBackground=");
            sb2.append(this.f48408h);
            sb2.append(", wordBinding=");
            sb2.append(viewDataBinding);
            sb2.append(", bgWordBinding=");
            sb2.append(this.f48410j);
            sb2.append(")");
            return sb2.toString();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ C13896e(int i10, int i11, String str, int i12, int i13, boolean z10, AbstractC22049K9 abstractC22049K9, AbstractC22015I9 abstractC22015I9, int i14) {
            String str2 = (i14 & 4) != 0 ? "" : str;
            this(i10, i11, str2, (i14 & 8) != 0 ? 0 : i12, i13, i13, C1708A.m2880k0(str2).toString().length(), z10, (i14 & 256) != 0 ? null : abstractC22049K9, (i14 & 512) != 0 ? null : abstractC22015I9);
        }
    }
}
