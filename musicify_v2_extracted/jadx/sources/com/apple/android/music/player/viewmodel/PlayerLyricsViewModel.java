package com.apple.android.music.player.viewmodel;

import D8.b;
import E1.C1052k;
import F.C1094b;
import G8.m;
import Gj.A;
import I.W;
import I3.C1283d;
import J3.C;
import J3.C1340h;
import Nj.C1699g;
import Nj.G;
import Nj.K;
import Qj.C1824b0;
import S.E0;
import S.H0;
import S.M0;
import U5.L;
import android.animation.Animator;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.CoroutineLiveData;
import androidx.lifecycle.H;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.util.LocaleUtil;
import com.apple.android.music.ttml.j;
import com.apple.android.music.ttml.javanative.model.LyricsAgent;
import com.apple.android.music.ttml.javanative.model.LyricsLine;
import com.apple.android.music.ttml.javanative.model.LyricsSectionVector;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.apple.android.music.utils.C4187z0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C4609h0;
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
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.i;
import p202ja.C5120i0;
import p202ja.C5134p0;
import p308oi.p;
import p338q8.I9;
import p338q8.K9;
import p474x9.a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 ^2\u00020\u0001:\u0005_`abcB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\f\u0012\n\u0018\u00010\fj\u0004\u0018\u0001`\r0\n0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\t¢\u0006\u0004\b\u001a\u0010\u000fJ-\u0010!\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00180\t¢\u0006\u0004\b$\u0010\u000fJ\u0019\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u00180\t¢\u0006\u0004\b&\u0010\u000fJ\u0019\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00180\t¢\u0006\u0004\b(\u0010\u000fJ\u0015\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020#¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020%¢\u0006\u0004\b-\u0010.J%\u00102\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\u001f¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u0004\u0018\u00010\u001b2\u0006\u00100\u001a\u00020\u001b¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u00020\u00062\b\u00106\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b7\u00108R0\u0010:\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\f\u0012\n\u0018\u00010\fj\u0004\u0018\u0001`\r0\n098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R \u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u0018098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R \u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u0018098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R \u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u0018098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010;R \u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR \u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010;R\"\u0010C\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010I\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010\u0012\"\u0004\bL\u0010MR\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020\u001f0\t8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010\u000fR%\u0010R\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010\u001f0\u001f098\u0006¢\u0006\f\n\u0004\bR\u0010;\u001a\u0004\bS\u0010TR\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020\u001f0\t8\u0006¢\u0006\f\n\u0004\bU\u0010O\u001a\u0004\bV\u0010\u000fR%\u0010W\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010\u001f0\u001f098\u0006¢\u0006\f\n\u0004\bW\u0010;\u001a\u0004\bX\u0010TR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u001f0Y8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]¨\u0006d"}, d2 = {"Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "onCleared", "()V", "Landroidx/lifecycle/H;", "Lkotlin/Pair;", "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "getLyricsResult", "()Landroidx/lifecycle/H;", "", "getCurrentLyricsAdamId", "()Ljava/lang/String;", "getCurrentLyricsId", "Lcom/apple/android/music/model/PlaybackItem;", "currentPlaybackItem", "loadLyrics", "(Lcom/apple/android/music/model/PlaybackItem;)V", "Lcom/apple/android/music/player/viewmodel/a;", "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;", "getLiveWordHighlightProperties", "", "lineId", "wordId", "wordAnimationDuration", "", "isBackgroundWord", "notifyWordHighlight", "(IIIZ)V", "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;", "getLiveShareLyricsLifetime", "Landroid/os/Bundle;", "getLiveHighlightedLineVisualProperties", "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$c;", "getLiveLyricsDeeplink", "stage", "notifyShareLyricsLifetime", "(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;)V", "visualProps", "describeHighlightedLine", "(Landroid/os/Bundle;)V", "adamId", "startMillis", "awaitPlayFromStartMillis", "setLyricsDeeplink", "(Ljava/lang/String;IZ)V", "getLyricLineIndex", "(I)Ljava/lang/Integer;", "songInfo", "buildTimeRangeToLyricsMap", "(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V", "Landroidx/lifecycle/MutableLiveData;", "mLyricsResult", "Landroidx/lifecycle/MutableLiveData;", "mShareLyricsLifetime", "mHighlightedLineViewProps", "mLyricsDeeplink", "Lcom/apple/android/music/utils/z0;", "mTimeRangeToLyricIndexMap", "Lcom/apple/android/music/utils/z0;", "mWordHighlightProps", "currentHighlightedLine", "I", "getCurrentHighlightedLine", "()I", "setCurrentHighlightedLine", "(I)V", "currentSystemLyricsLanguage", "Ljava/lang/String;", "getCurrentSystemLyricsLanguage", "setCurrentSystemLyricsLanguage", "(Ljava/lang/String;)V", "translationSelectedLiveResult", "Landroidx/lifecycle/H;", "getTranslationSelectedLiveResult", "kotlin.jvm.PlatformType", "translationAvailableLiveResult", "getTranslationAvailableLiveResult", "()Landroidx/lifecycle/MutableLiveData;", "pronunciationSelectedLiveResult", "getPronunciationSelectedLiveResult", "pronunciationAvailableLiveResult", "getPronunciationAvailableLiveResult", "Landroidx/lifecycle/MediatorLiveData;", "translationOrPronunciationSelectedLiveResult", "Landroidx/lifecycle/MediatorLiveData;", "getTranslationOrPronunciationSelectedLiveResult", "()Landroidx/lifecycle/MediatorLiveData;", "Companion", "b", "d", "c", "e", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerLyricsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "PlayerLyricsViewModel";
    private int currentHighlightedLine;
    private String currentSystemLyricsLanguage;
    private final MutableLiveData<com.apple.android.music.player.viewmodel.a<Bundle>> mHighlightedLineViewProps;
    private final MutableLiveData<com.apple.android.music.player.viewmodel.a<c>> mLyricsDeeplink;
    private final MutableLiveData<Pair<SongInfo.SongInfoPtr, Exception>> mLyricsResult;
    private final MutableLiveData<com.apple.android.music.player.viewmodel.a<d>> mShareLyricsLifetime;
    private final C4187z0<Integer, Integer> mTimeRangeToLyricIndexMap;
    private final MutableLiveData<com.apple.android.music.player.viewmodel.a<e>> mWordHighlightProps;
    private final MutableLiveData<Boolean> pronunciationAvailableLiveResult;
    private final H<Boolean> pronunciationSelectedLiveResult;
    private final MutableLiveData<Boolean> translationAvailableLiveResult;
    private final MediatorLiveData<Boolean> translationOrPronunciationSelectedLiveResult;
    private final H<Boolean> translationSelectedLiveResult;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f47117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LyricsAgent.LyricsAgentNative.b f47118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f47119c;

        public a(String str, LyricsAgent.LyricsAgentNative.b bVar, int i10) {
            this.f47117a = str;
            this.f47118b = bVar;
            this.f47119c = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.c(this.f47117a, aVar.f47117a) && this.f47118b == aVar.f47118b && this.f47119c == aVar.f47119c;
        }

        public final int hashCode() {
            int iHashCode = this.f47117a.hashCode() * 31;
            LyricsAgent.LyricsAgentNative.b bVar = this.f47118b;
            return Integer.hashCode(this.f47119c) + ((iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("AgentProperties(agentId=");
            sb2.append(this.f47117a);
            sb2.append(", agentType=");
            sb2.append(this.f47118b);
            sb2.append(", textAlignment=");
            return m.b(this.f47119c, ")", sb2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f47120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f47121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f47122c;

        public c(String str, int i10, boolean z10) {
            this.f47120a = str;
            this.f47121b = i10;
            this.f47122c = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return l.c(this.f47120a, cVar.f47120a) && this.f47121b == cVar.f47121b && this.f47122c == cVar.f47122c;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f47122c) + W.a(this.f47121b, this.f47120a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("LyricsDeeplink(adamId=");
            sb2.append(this.f47120a);
            sb2.append(", startMillis=");
            sb2.append(this.f47121b);
            sb2.append(", awaitPlayFromStartMillis=");
            return C1340h.b(sb2, this.f47122c, ")");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d LAUNCHING;
        public static final d REQUEST_TRANSITION_PROPERTIES;
        public static final d VISIBLE;

        static {
            d dVar = new d("LAUNCHING", 0);
            LAUNCHING = dVar;
            d dVar2 = new d("REQUEST_TRANSITION_PROPERTIES", 1);
            REQUEST_TRANSITION_PROPERTIES = dVar2;
            d dVar3 = new d("VISIBLE", 2);
            VISIBLE = dVar3;
            d[] dVarArr = {dVar, dVar2, dVar3};
            $VALUES = dVarArr;
            $ENTRIES = C4609h0.e(dVarArr);
        }

        public d() {
            throw null;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$loadLyrics$1", f = "PlayerLyricsViewModel.kt", l = {BR.inLibrary}, m = "invokeSuspend")
    public static final class f extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47139a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f47141c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String[] f47142d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f47143e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String[] f47144f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ PlaybackItem f47145g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(long j10, String[] strArr, long j11, String[] strArr2, PlaybackItem playbackItem, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f47141c = j10;
            this.f47142d = strArr;
            this.f47143e = j11;
            this.f47144f = strArr2;
            this.f47145g = playbackItem;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayerLyricsViewModel.this.new f(this.f47141c, this.f47142d, this.f47143e, this.f47144f, this.f47145g, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            SongInfo.SongInfoPtr songInfoPtrF;
            Object objE;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f47139a;
            PlayerLyricsViewModel playerLyricsViewModel = PlayerLyricsViewModel.this;
            PlaybackItem playbackItem = this.f47145g;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    p144gc.d dVarD = p144gc.d.d();
                    Context applicationContext = playerLyricsViewModel.getApplication().getApplicationContext();
                    dVarD.getClass();
                    if (p144gc.d.c(applicationContext)) {
                        com.apple.android.music.ttml.f fVar = new com.apple.android.music.ttml.f();
                        long j10 = this.f47141c;
                        String[] strArr = this.f47142d;
                        long j11 = this.f47143e;
                        String[] strArr2 = this.f47144f;
                        this.f47139a = 1;
                        objE = fVar.e(j10, strArr, j11, strArr2, this);
                        if (objE == aVar) {
                            return aVar;
                        }
                    } else {
                        new com.apple.android.music.ttml.f();
                        songInfoPtrF = com.apple.android.music.ttml.f.f(playbackItem.offlineLyricsFilePath(), this.f47141c, this.f47143e, new M0(playbackItem, 12));
                    }
                    songInfoPtrF.get().setScript(playerLyricsViewModel.getCurrentSystemLyricsLanguage());
                    ExtensionsKt.x(playerLyricsViewModel.mLyricsResult, new Pair(songInfoPtrF, null));
                    playerLyricsViewModel.buildTimeRangeToLyricsMap(songInfoPtrF);
                    return Unit.f62964a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                objE = obj;
                Pair pair = (Pair) objE;
                songInfoPtrF = (SongInfo.SongInfoPtr) pair.component1();
                MediaEntity mediaEntity = (MediaEntity) pair.component2();
                if (playbackItem.isDownloaded() && playbackItem.hasLyrics() && mediaEntity != null) {
                    String title = playbackItem.getTitle();
                    if (playbackItem instanceof BaseContentItem) {
                        String unused = PlayerLyricsViewModel.TAG;
                        D8.f fVar2 = D8.f.f2775a;
                        b bVar = new b((BaseContentItem) playbackItem, a2.d(mediaEntity));
                        fVar2.getClass();
                        D8.f.b(bVar);
                    } else {
                        K.c(Log.w(PlayerLyricsViewModel.TAG, "loadLyrics(): Cannot cache lyrics: currentPlaybackItem (" + title + ") is not a BaseContentItem"));
                    }
                }
                songInfoPtrF.get().setScript(playerLyricsViewModel.getCurrentSystemLyricsLanguage());
                ExtensionsKt.x(playerLyricsViewModel.mLyricsResult, new Pair(songInfoPtrF, null));
                playerLyricsViewModel.buildTimeRangeToLyricsMap(songInfoPtrF);
            } catch (Exception e10) {
                String unused2 = PlayerLyricsViewModel.TAG;
                e10.getMessage();
                ExtensionsKt.x(playerLyricsViewModel.mLyricsResult, new Pair(null, e10));
                playerLyricsViewModel.buildTimeRangeToLyricsMap(null);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerLyricsViewModel(Application application) {
        super(application);
        int i10 = 1;
        int i11 = 2;
        l.g(application, "application");
        this.mLyricsResult = new MutableLiveData<>();
        this.mShareLyricsLifetime = new MutableLiveData<>();
        this.mHighlightedLineViewProps = new MutableLiveData<>();
        this.mLyricsDeeplink = new MutableLiveData<>();
        this.mTimeRangeToLyricIndexMap = new C4187z0<>();
        this.mWordHighlightProps = new MutableLiveData<>();
        this.currentHighlightedLine = -1;
        this.currentSystemLyricsLanguage = LocaleUtil.getSystemLyricsLanguage();
        C5120i0 c5120i0 = C5120i0.f60834a;
        CoroutineLiveData coroutineLiveDataB = C2916n.b(C5120i0.j(), c0.a(this).f76407a, 2);
        this.translationSelectedLiveResult = coroutineLiveDataB;
        Boolean bool = Boolean.FALSE;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(bool);
        this.translationAvailableLiveResult = mutableLiveData;
        CoroutineLiveData coroutineLiveDataB2 = C2916n.b(new C1824b0(C5120i0.h().c(C5120i0.f60844k, bool), new C5134p0(2, null)), c0.a(this).f76407a, 2);
        this.pronunciationSelectedLiveResult = coroutineLiveDataB2;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>(bool);
        this.pronunciationAvailableLiveResult = mutableLiveData2;
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        mediatorLiveData.addSource(coroutineLiveDataB, new PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0(new C1052k(mediatorLiveData, i11, this)));
        mediatorLiveData.addSource(coroutineLiveDataB2, new PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0(new E0(mediatorLiveData, i10, this)));
        mediatorLiveData.addSource(mutableLiveData, new PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0(new H0(mediatorLiveData, i11, this)));
        mediatorLiveData.addSource(mutableLiveData2, new PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0(new L(mediatorLiveData, i10, this)));
        this.translationOrPronunciationSelectedLiveResult = mediatorLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void buildTimeRangeToLyricsMap(SongInfo.SongInfoPtr songInfo) {
        SongInfo.SongInfoNative songInfoNative;
        LyricsSectionVector sections;
        this.mTimeRangeToLyricIndexMap.f51493a.clear();
        if (songInfo == null || (songInfoNative = songInfo.get()) == null || (sections = songInfoNative.getSections()) == null) {
            return;
        }
        j jVar = new j(sections);
        int iB = jVar.b();
        for (int i10 = 0; i10 < iB; i10++) {
            LyricsLine.LyricsLineNative lyricsLineNative = jVar.a(i10).get();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    public static final Unit translationOrPronunciationSelectedLiveResult$lambda$4$lambda$0(MediatorLiveData mediatorLiveData, PlayerLyricsViewModel playerLyricsViewModel, Boolean bool) {
        boolean z10;
        if (bool.booleanValue() && l.c(playerLyricsViewModel.translationAvailableLiveResult.getValue(), Boolean.TRUE)) {
            z10 = true;
        } else {
            Boolean value = playerLyricsViewModel.pronunciationSelectedLiveResult.getValue();
            Boolean bool2 = Boolean.TRUE;
            if (l.c(value, bool2) && l.c(playerLyricsViewModel.pronunciationAvailableLiveResult.getValue(), bool2)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        ExtensionsKt.x(mediatorLiveData, Boolean.valueOf(z10));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    public static final Unit translationOrPronunciationSelectedLiveResult$lambda$4$lambda$1(MediatorLiveData mediatorLiveData, PlayerLyricsViewModel playerLyricsViewModel, Boolean bool) {
        boolean z10;
        if (bool.booleanValue() && l.c(playerLyricsViewModel.pronunciationAvailableLiveResult.getValue(), Boolean.TRUE)) {
            z10 = true;
        } else {
            Boolean value = playerLyricsViewModel.translationSelectedLiveResult.getValue();
            Boolean bool2 = Boolean.TRUE;
            if (l.c(value, bool2) && l.c(playerLyricsViewModel.translationAvailableLiveResult.getValue(), bool2)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        ExtensionsKt.x(mediatorLiveData, Boolean.valueOf(z10));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit translationOrPronunciationSelectedLiveResult$lambda$4$lambda$2(MediatorLiveData mediatorLiveData, PlayerLyricsViewModel playerLyricsViewModel, Boolean bool) {
        Boolean value = playerLyricsViewModel.translationSelectedLiveResult.getValue();
        Boolean bool2 = Boolean.TRUE;
        ExtensionsKt.x(mediatorLiveData, Boolean.valueOf((l.c(value, bool2) && bool.booleanValue()) || (l.c(playerLyricsViewModel.pronunciationSelectedLiveResult.getValue(), bool2) && l.c(playerLyricsViewModel.pronunciationAvailableLiveResult.getValue(), bool2))));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit translationOrPronunciationSelectedLiveResult$lambda$4$lambda$3(MediatorLiveData mediatorLiveData, PlayerLyricsViewModel playerLyricsViewModel, Boolean bool) {
        Boolean value = playerLyricsViewModel.pronunciationSelectedLiveResult.getValue();
        Boolean bool2 = Boolean.TRUE;
        ExtensionsKt.x(mediatorLiveData, Boolean.valueOf((l.c(value, bool2) && bool.booleanValue()) || (l.c(playerLyricsViewModel.translationSelectedLiveResult.getValue(), bool2) && l.c(playerLyricsViewModel.translationAvailableLiveResult.getValue(), bool2))));
        return Unit.f62964a;
    }

    public final void describeHighlightedLine(Bundle visualProps) {
        l.g(visualProps, "visualProps");
        this.mHighlightedLineViewProps.setValue(new com.apple.android.music.player.viewmodel.a<>(visualProps));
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

    public final H<com.apple.android.music.player.viewmodel.a<Bundle>> getLiveHighlightedLineVisualProperties() {
        return this.mHighlightedLineViewProps;
    }

    public final H<com.apple.android.music.player.viewmodel.a<c>> getLiveLyricsDeeplink() {
        return this.mLyricsDeeplink;
    }

    public final H<com.apple.android.music.player.viewmodel.a<d>> getLiveShareLyricsLifetime() {
        return this.mShareLyricsLifetime;
    }

    public final H<com.apple.android.music.player.viewmodel.a<e>> getLiveWordHighlightProperties() {
        return this.mWordHighlightProps;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0037  */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final Integer getLyricLineIndex(int startMillis) {
        C4187z0.a aVar;
        C4187z0<Integer, Integer> c4187z0 = this.mTimeRangeToLyricIndexMap;
        Integer numValueOf = Integer.valueOf(startMillis);
        c4187z0.getClass();
        TreeMap<B, C4187z0.b<B, V>> treeMap = c4187z0.f51493a;
        Map.Entry entryFloorEntry = treeMap.floorEntry(numValueOf);
        if (entryFloorEntry == null) {
            aVar = C4187z0.a.OUT_OF_RANGE_MIN;
        } else {
            if (numValueOf.compareTo(((C4187z0.b) entryFloorEntry.getValue()).f51494a) <= 0) {
                aVar = C4187z0.a.IN_RANGE;
            } else {
                aVar = l.c(treeMap.lastKey(), entryFloorEntry.getKey()) ? C4187z0.a.OUT_OF_RANGE_MAX : C4187z0.a.HOLE;
            }
            if (aVar == null) {
                aVar = C4187z0.a.OUT_OF_RANGE_MIN;
            }
        }
        if (aVar == C4187z0.a.IN_RANGE) {
            return this.mTimeRangeToLyricIndexMap.a(Integer.valueOf(startMillis));
        }
        Objects.toString(aVar);
        return null;
    }

    public final H<Pair<SongInfo.SongInfoPtr, Exception>> getLyricsResult() {
        return this.mLyricsResult;
    }

    public final MutableLiveData<Boolean> getPronunciationAvailableLiveResult() {
        return this.pronunciationAvailableLiveResult;
    }

    public final H<Boolean> getPronunciationSelectedLiveResult() {
        return this.pronunciationSelectedLiveResult;
    }

    public final MutableLiveData<Boolean> getTranslationAvailableLiveResult() {
        return this.translationAvailableLiveResult;
    }

    public final MediatorLiveData<Boolean> getTranslationOrPronunciationSelectedLiveResult() {
        return this.translationOrPronunciationSelectedLiveResult;
    }

    public final H<Boolean> getTranslationSelectedLiveResult() {
        return this.translationSelectedLiveResult;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0086  */
    public final void loadLyrics(PlaybackItem currentPlaybackItem) {
        String[] strArr;
        l.g(currentPlaybackItem, "currentPlaybackItem");
        if (!currentPlaybackItem.hasLyrics() && !currentPlaybackItem.hasCustomLyrics()) {
            currentPlaybackItem.getId();
            ExtensionsKt.x(this.mLyricsResult, new Pair(null, null));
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
            ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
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
        C1699g.c(c0.a(this), null, null, new f(j10, strArr2, queueId, strArr, currentPlaybackItem, null), 3);
    }

    public final void notifyShareLyricsLifetime(d stage) {
        l.g(stage, "stage");
        this.mShareLyricsLifetime.setValue(new com.apple.android.music.player.viewmodel.a<>(stage));
    }

    public final void notifyWordHighlight(int lineId, int wordId, int wordAnimationDuration, boolean isBackgroundWord) {
        this.mWordHighlightProps.setValue(new com.apple.android.music.player.viewmodel.a<>(new e(lineId, wordId, null, 0, wordAnimationDuration, isBackgroundWord, null, null, 876)));
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        ExtensionsKt.x(this.mLyricsResult, new Pair(null, null));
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
        l.g(str, "<set-?>");
        this.currentSystemLyricsLanguage = str;
    }

    public final void setLyricsDeeplink(String adamId, int startMillis, boolean awaitPlayFromStartMillis) {
        l.g(adamId, "adamId");
        this.mLyricsDeeplink.setValue(new com.apple.android.music.player.viewmodel.a<>(new c(adamId, startMillis, awaitPlayFromStartMillis)));
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f47123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f47124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f47125c;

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
        public ViewDataBinding f47131i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final ViewDataBinding f47132j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public ArrayList f47133k;
        public Integer l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f47134m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final LinkedHashMap f47135n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Animator f47136o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final C1094b<Animator> f47137p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f47138q;

        public e(int i10, int i11, String wordText, int i12, int i13, int i14, int i15, boolean z10, ViewDataBinding viewDataBinding, ViewDataBinding viewDataBinding2) {
            l.g(wordText, "wordText");
            this.f47123a = i10;
            this.f47124b = i11;
            this.f47125c = wordText;
            this.f47126d = i12;
            this.f47127e = i13;
            this.f47128f = i14;
            this.f47129g = i15;
            this.f47130h = z10;
            this.f47131i = viewDataBinding;
            this.f47132j = viewDataBinding2;
            this.f47135n = new LinkedHashMap();
            this.f47137p = new C1094b<>(null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a() {
            int i10;
            this.f47138q = true;
            C1094b<Animator> c1094b = this.f47137p;
            if (!c1094b.isEmpty() && (i10 = c1094b.f3586c - 1) >= 0) {
                while (true) {
                    int i11 = i10 - 1;
                    Animator animator = (Animator) c1094b.f3585b[i10];
                    N7.c cVar = animator instanceof N7.c ? (N7.c) animator : null;
                    if (l.c(cVar != null ? cVar.getTag() : null, "KARAOKE_WORD_LIFT_TAG")) {
                        if (animator != 0) {
                            animator.cancel();
                        }
                        if (i10 < c1094b.f3586c) {
                            c1094b.d(i10);
                        }
                    }
                    if (i11 < 0) {
                        break;
                    } else {
                        i10 = i11;
                    }
                }
            }
            this.f47138q = false;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f47123a == eVar.f47123a && this.f47124b == eVar.f47124b && l.c(this.f47125c, eVar.f47125c) && this.f47126d == eVar.f47126d && this.f47127e == eVar.f47127e && this.f47128f == eVar.f47128f && this.f47129g == eVar.f47129g && this.f47130h == eVar.f47130h && l.c(this.f47131i, eVar.f47131i) && l.c(this.f47132j, eVar.f47132j);
        }

        public final int hashCode() {
            int iB = F9.j.b(W.a(this.f47129g, W.a(this.f47128f, W.a(this.f47127e, W.a(this.f47126d, C.a(W.a(this.f47124b, Integer.hashCode(this.f47123a) * 31, 31), 31, this.f47125c), 31), 31), 31), 31), 31, this.f47130h);
            ViewDataBinding viewDataBinding = this.f47131i;
            int iHashCode = (iB + (viewDataBinding == null ? 0 : viewDataBinding.hashCode())) * 31;
            ViewDataBinding viewDataBinding2 = this.f47132j;
            return iHashCode + (viewDataBinding2 != null ? viewDataBinding2.hashCode() : 0);
        }

        public final String toString() {
            int i10 = this.f47128f;
            int i11 = this.f47129g;
            ViewDataBinding viewDataBinding = this.f47131i;
            StringBuilder sb2 = new StringBuilder("WordProperties(lineId=");
            sb2.append(this.f47123a);
            sb2.append(", wordId=");
            sb2.append(this.f47124b);
            sb2.append(", wordText=");
            sb2.append(this.f47125c);
            sb2.append(", begin=");
            sb2.append(this.f47126d);
            sb2.append(", duration=");
            C1283d.f(sb2, this.f47127e, ", cumulativeDuration=", i10, ", cumulativeWordLength=");
            sb2.append(i11);
            sb2.append(", isBackground=");
            sb2.append(this.f47130h);
            sb2.append(", wordBinding=");
            sb2.append(viewDataBinding);
            sb2.append(", bgWordBinding=");
            sb2.append(this.f47132j);
            sb2.append(")");
            return sb2.toString();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ e(int i10, int i11, String str, int i12, int i13, boolean z10, K9 k10, I9 i14, int i15) {
            String str2 = (i15 & 4) != 0 ? "" : str;
            this(i10, i11, str2, (i15 & 8) != 0 ? 0 : i12, i13, i13, A.k0(str2).toString().length(), z10, (i15 & 256) != 0 ? null : k10, (i15 & 512) != 0 ? null : i14);
        }
    }
}
