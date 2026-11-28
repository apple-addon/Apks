package com.apple.android.music.settings2.model;

import Nj.C1699g;
import Nj.G;
import O2.e;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import p020ai.q;
import p020ai.r;
import p042bi.H;
import p042bi.x;
import p150gi.i;
import p202ja.C5143u0;
import p202ja.E0;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J=\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001f\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010!R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020'0\"8\u0006¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020'0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/apple/android/music/settings2/model/AudioQualitySettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "LO2/e;", "preferences", "Lkotlin/Function0;", "", "onCellularStreamingClick", "onWifiStreamingClick", "onDownloadsStreamingClick", "Lcom/apple/android/music/settings2/model/b$a;", "getAudioPreference", "(LO2/e;Loi/a;Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "", "enabled", "onLosslessToggled", "(Z)V", "onScreenStarted", "()V", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Loi/a;Loi/a;Loi/a;)Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "_preferencesStateFlow", "LQj/j0;", "LQj/x0;", "preferencesStateFlow", "LQj/x0;", "getPreferencesStateFlow", "()LQj/x0;", "", "_refreshSignal", "refreshSignal", "getRefreshSignal", "", "Lcom/apple/android/music/playback/model/AudioQuality;", "audioQualityLabels", "Ljava/util/Map;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioQualitySettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final j0<e> _preferencesStateFlow;
    private final j0<Integer> _refreshSignal;
    private final Map<AudioQuality, Integer> audioQualityLabels;
    private final x0<e> preferencesStateFlow;
    private final x0<Integer> refreshSignal;
    private final E0 settingsManager;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AudioQualitySettingsViewModel$1", f = "AudioQualitySettingsViewModel.kt", l = {53}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49694a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualitySettingsViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0587a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AudioQualitySettingsViewModel f49696a;

            public C0587a(AudioQualitySettingsViewModel audioQualitySettingsViewModel) {
                this.f49696a = audioQualitySettingsViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Object objEmit = this.f49696a._preferencesStateFlow.emit((e) obj, continuation);
                return objEmit == p129fi.a.COROUTINE_SUSPENDED ? objEmit : Unit.f62964a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AudioQualitySettingsViewModel.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49694a;
            if (i10 == 0) {
                r.b(obj);
                AudioQualitySettingsViewModel audioQualitySettingsViewModel = AudioQualitySettingsViewModel.this;
                InterfaceC1832g<e> data = audioQualitySettingsViewModel.getSettingsManager().f60418a.getData();
                C0587a c0587a = new C0587a(audioQualitySettingsViewModel);
                this.f49694a = 1;
                if (data.collect(c0587a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends C5267k implements l<Boolean, Unit> {
        @Override // p308oi.l
        public final Unit invoke(Boolean bool) {
            ((AudioQualitySettingsViewModel) this.receiver).onLosslessToggled(bool.booleanValue());
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioQualitySettingsViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).e();
        y0 y0VarA = z0.a(null);
        this._preferencesStateFlow = y0VarA;
        this.preferencesStateFlow = Q0.f(y0VarA);
        y0 y0VarA2 = z0.a(0);
        this._refreshSignal = y0VarA2;
        this.refreshSignal = Q0.f(y0VarA2);
        this.audioQualityLabels = H.s(new Pair(AudioQuality.HIGH_EFFICIENCY, Integer.valueOf(R.string.settings_streaming_option_high_efficiency_title)), new Pair(AudioQuality.HIGH_QUALITY, Integer.valueOf(R.string.settings_streaming_option_high_quality_title)), new Pair(AudioQuality.LOSSLESS, Integer.valueOf(R.string.settings_streaming_option_lossless_title)), new Pair(AudioQuality.HIGH_RES_LOSSLESS, Integer.valueOf(R.string.settings_streaming_option_high_res_lossless_title)));
        C1699g.c(c0.a(this), null, null, new a(null), 3);
    }

    private final com.apple.android.music.settings2.model.b.a getAudioPreference(e preferences, p308oi.a<Unit> onCellularStreamingClick, p308oi.a<Unit> onWifiStreamingClick, p308oi.a<Unit> onDownloadsStreamingClick) {
        Object objA;
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        kotlin.jvm.internal.l.f(mediaPlaybackPreferences, "getInstance(...)");
        boolean zIsLosslessEnabled = mediaPlaybackPreferences.isLosslessEnabled();
        ArrayList arrayList = new ArrayList();
        String string = getApplication().getApplicationContext().getString(R.string.settings_lossless_preference_title);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        arrayList.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.e(zIsLosslessEnabled, string, getApplication().getApplicationContext().getString(R.string.settings_lossless_preference_description), false, new b(1, this, AudioQualitySettingsViewModel.class, "onLosslessToggled", "onLosslessToggled(Z)V", 0), 8));
        String string2 = getApplication().getApplicationContext().getString(R.string.settings_cellular_streaming_preference_title);
        kotlin.jvm.internal.l.f(string2, "getString(...)");
        Integer num = this.audioQualityLabels.get(mediaPlaybackPreferences.getCellularAudioQuality());
        arrayList.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(string2, num != null ? getApplication().getApplicationContext().getString(num.intValue()) : null, false, null, null, onCellularStreamingClick, BR.sharedPlaylist));
        if (zIsLosslessEnabled) {
            String string3 = getApplication().getApplicationContext().getString(R.string.settings_wifi_streaming_preference_title);
            kotlin.jvm.internal.l.f(string3, "getString(...)");
            Integer num2 = this.audioQualityLabels.get(mediaPlaybackPreferences.getWifiAudioQuality());
            arrayList.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(string3, num2 != null ? getApplication().getApplicationContext().getString(num2.intValue()) : null, false, null, null, onWifiStreamingClick, BR.sharedPlaylist));
            try {
                C5143u0.f60961a.getClass();
                String str = (String) preferences.c(C5143u0.f60963c);
                if (str == null) {
                    str = C5143u0.f60964d;
                }
                objA = AudioQuality.valueOf(str);
            } catch (Throwable th2) {
                objA = r.a(th2);
            }
            Object obj = AudioQuality.LOSSLESS;
            if (objA instanceof q.a) {
                objA = obj;
            }
            String string4 = getApplication().getApplicationContext().getString(R.string.settings_downloads_preference_title);
            kotlin.jvm.internal.l.f(string4, "getString(...)");
            Integer num3 = this.audioQualityLabels.get((AudioQuality) objA);
            arrayList.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(string4, num3 != null ? getApplication().getApplicationContext().getString(num3.intValue()) : null, false, null, null, onDownloadsStreamingClick, BR.sharedPlaylist));
        }
        return new com.apple.android.music.settings2.model.b.a(null, arrayList, null, 59);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLosslessToggled(boolean enabled) {
        Integer value;
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        kotlin.jvm.internal.l.f(mediaPlaybackPreferences, "getInstance(...)");
        boolean zIsLosslessEnabled = mediaPlaybackPreferences.isLosslessEnabled();
        mediaPlaybackPreferences.setLosslessEnabled(enabled);
        if (!enabled && zIsLosslessEnabled) {
            mediaPlaybackPreferences.setCellularAudioQuality(AudioQuality.HIGH_EFFICIENCY);
            mediaPlaybackPreferences.setWifiAudioQuality(AudioQuality.LOSSLESS);
            C5143u0 c5143u0 = C5143u0.f60961a;
            C5143u0.f60961a.getClass();
            C5143u0.j().h(C5143u0.f60963c, "LOSSLESS");
        }
        j0<Integer> j0Var = this._refreshSignal;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, Integer.valueOf(value.intValue() + 1)));
    }

    public final List<com.apple.android.music.settings2.model.b> getPreferenceItems(p308oi.a<Unit> onCellularStreamingClick, p308oi.a<Unit> onWifiStreamingClick, p308oi.a<Unit> onDownloadsStreamingClick) {
        kotlin.jvm.internal.l.g(onCellularStreamingClick, "onCellularStreamingClick");
        kotlin.jvm.internal.l.g(onWifiStreamingClick, "onWifiStreamingClick");
        kotlin.jvm.internal.l.g(onDownloadsStreamingClick, "onDownloadsStreamingClick");
        e value = this._preferencesStateFlow.getValue();
        return value == null ? x.f36258a : Bd.c.l(getAudioPreference(value, onCellularStreamingClick, onWifiStreamingClick, onDownloadsStreamingClick));
    }

    public final x0<e> getPreferencesStateFlow() {
        return this.preferencesStateFlow;
    }

    public final x0<Integer> getRefreshSignal() {
        return this.refreshSignal;
    }

    public final E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final void onScreenStarted() {
        Integer value;
        j0<Integer> j0Var = this._refreshSignal;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, Integer.valueOf(value.intValue() + 1)));
    }
}
