package com.apple.android.music.settings2.model;

import ai.C8540q;
import ai.C8541r;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import bi.C10056H;
import bi.C10085x;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p712ja.C19374E0;
import p712ja.C19465u0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J=\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001f\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010!R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020'0\"8\u0006¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020'0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, m26487d2 = {"Lcom/apple/android/music/settings2/model/AudioQualitySettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "LO2/e;", "preferences", "Lkotlin/Function0;", "", "onCellularStreamingClick", "onWifiStreamingClick", "onDownloadsStreamingClick", "Lcom/apple/android/music/settings2/model/b$a;", "getAudioPreference", "(LO2/e;Loi/a;Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "", "enabled", "onLosslessToggled", "(Z)V", "onScreenStarted", "()V", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Loi/a;Loi/a;Loi/a;)Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "_preferencesStateFlow", "LQj/j0;", "LQj/x0;", "preferencesStateFlow", "LQj/x0;", "getPreferencesStateFlow", "()LQj/x0;", "", "_refreshSignal", "refreshSignal", "getRefreshSignal", "", "Lcom/apple/android/music/playback/model/AudioQuality;", "audioQualityLabels", "Ljava/util/Map;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AudioQualitySettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final InterfaceC4871j0<AbstractC4310e> _preferencesStateFlow;
    private final InterfaceC4871j0<Integer> _refreshSignal;
    private final Map<AudioQuality, Integer> audioQualityLabels;
    private final InterfaceC4899x0<AbstractC4310e> preferencesStateFlow;
    private final InterfaceC4899x0<Integer> refreshSignal;
    private final C19374E0 settingsManager;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualitySettingsViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AudioQualitySettingsViewModel$1", m24904f = "AudioQualitySettingsViewModel.kt", m24905l = {53}, m24906m = "invokeSuspend")
    public static final class C15020a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51065a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualitySettingsViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AudioQualitySettingsViewModel f51067a;

            public a(AudioQualitySettingsViewModel audioQualitySettingsViewModel) {
                this.f51067a = audioQualitySettingsViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Object objEmit = this.f51067a._preferencesStateFlow.emit((AbstractC4310e) obj, continuation);
                return objEmit == EnumC18475a.COROUTINE_SUSPENDED ? objEmit : Unit.f64582a;
            }
        }

        public C15020a(Continuation<? super C15020a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AudioQualitySettingsViewModel.this.new C15020a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15020a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51065a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AudioQualitySettingsViewModel audioQualitySettingsViewModel = AudioQualitySettingsViewModel.this;
                InterfaceC4864g<AbstractC4310e> data = audioQualitySettingsViewModel.getSettingsManager().f61991a.getData();
                a aVar = new a(audioQualitySettingsViewModel);
                this.f51065a = 1;
                if (data.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualitySettingsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15021b extends C19980k implements InterfaceC21233l<Boolean, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Boolean bool) {
            ((AudioQualitySettingsViewModel) this.receiver).onLosslessToggled(bool.booleanValue());
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioQualitySettingsViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).m15187e();
        C4901y0 c4901y0M7132a = C4903z0.m7132a(null);
        this._preferencesStateFlow = c4901y0M7132a;
        this.preferencesStateFlow = C12947Q0.m16676f(c4901y0M7132a);
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(0);
        this._refreshSignal = c4901y0M7132a2;
        this.refreshSignal = C12947Q0.m16676f(c4901y0M7132a2);
        this.audioQualityLabels = C10056H.m14324s(new Pair(AudioQuality.HIGH_EFFICIENCY, Integer.valueOf(R.string.settings_streaming_option_high_efficiency_title)), new Pair(AudioQuality.HIGH_QUALITY, Integer.valueOf(R.string.settings_streaming_option_high_quality_title)), new Pair(AudioQuality.LOSSLESS, Integer.valueOf(R.string.settings_streaming_option_lossless_title)), new Pair(AudioQuality.HIGH_RES_LOSSLESS, Integer.valueOf(R.string.settings_streaming_option_high_res_lossless_title)));
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15020a(null), 3);
    }

    private final AbstractC15100b.a getAudioPreference(AbstractC4310e preferences, InterfaceC21222a<Unit> onCellularStreamingClick, InterfaceC21222a<Unit> onWifiStreamingClick, InterfaceC21222a<Unit> onDownloadsStreamingClick) {
        Object objM11033a;
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        C19981l.m26524f(mediaPlaybackPreferences, "getInstance(...)");
        boolean zIsLosslessEnabled = mediaPlaybackPreferences.isLosslessEnabled();
        ArrayList arrayList = new ArrayList();
        String string = getApplication().getApplicationContext().getString(R.string.settings_lossless_preference_title);
        C19981l.m26524f(string, "getString(...)");
        arrayList.add(new AbstractC15100b.b.e(zIsLosslessEnabled, string, getApplication().getApplicationContext().getString(R.string.settings_lossless_preference_description), false, new C15021b(1, this, AudioQualitySettingsViewModel.class, "onLosslessToggled", "onLosslessToggled(Z)V", 0), 8));
        String string2 = getApplication().getApplicationContext().getString(R.string.settings_cellular_streaming_preference_title);
        C19981l.m26524f(string2, "getString(...)");
        Integer num = this.audioQualityLabels.get(mediaPlaybackPreferences.getCellularAudioQuality());
        arrayList.add(new AbstractC15100b.b.C26191b(string2, num != null ? getApplication().getApplicationContext().getString(num.intValue()) : null, false, null, null, onCellularStreamingClick, C13449BR.sharedPlaylist));
        if (zIsLosslessEnabled) {
            String string3 = getApplication().getApplicationContext().getString(R.string.settings_wifi_streaming_preference_title);
            C19981l.m26524f(string3, "getString(...)");
            Integer num2 = this.audioQualityLabels.get(mediaPlaybackPreferences.getWifiAudioQuality());
            arrayList.add(new AbstractC15100b.b.C26191b(string3, num2 != null ? getApplication().getApplicationContext().getString(num2.intValue()) : null, false, null, null, onWifiStreamingClick, C13449BR.sharedPlaylist));
            try {
                C19465u0.f62547a.getClass();
                String str = (String) preferences.mo6534c(C19465u0.f62549c);
                if (str == null) {
                    str = C19465u0.f62550d;
                }
                objM11033a = AudioQuality.valueOf(str);
            } catch (Throwable th2) {
                objM11033a = C8541r.m11033a(th2);
            }
            Object obj = AudioQuality.LOSSLESS;
            if (objM11033a instanceof C8540q.a) {
                objM11033a = obj;
            }
            String string4 = getApplication().getApplicationContext().getString(R.string.settings_downloads_preference_title);
            C19981l.m26524f(string4, "getString(...)");
            Integer num3 = this.audioQualityLabels.get((AudioQuality) objM11033a);
            arrayList.add(new AbstractC15100b.b.C26191b(string4, num3 != null ? getApplication().getApplicationContext().getString(num3.intValue()) : null, false, null, null, onDownloadsStreamingClick, C13449BR.sharedPlaylist));
        }
        return new AbstractC15100b.a(null, arrayList, null, 59);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLosslessToggled(boolean enabled) {
        Integer value;
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        C19981l.m26524f(mediaPlaybackPreferences, "getInstance(...)");
        boolean zIsLosslessEnabled = mediaPlaybackPreferences.isLosslessEnabled();
        mediaPlaybackPreferences.setLosslessEnabled(enabled);
        if (!enabled && zIsLosslessEnabled) {
            mediaPlaybackPreferences.setCellularAudioQuality(AudioQuality.HIGH_EFFICIENCY);
            mediaPlaybackPreferences.setWifiAudioQuality(AudioQuality.LOSSLESS);
            C19465u0 c19465u0 = C19465u0.f62547a;
            C19465u0.f62547a.getClass();
            C19465u0.m25828j().m25683h(C19465u0.f62549c, "LOSSLESS");
        }
        InterfaceC4871j0<Integer> interfaceC4871j0 = this._refreshSignal;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, Integer.valueOf(value.intValue() + 1)));
    }

    public final List<AbstractC15100b> getPreferenceItems(InterfaceC21222a<Unit> onCellularStreamingClick, InterfaceC21222a<Unit> onWifiStreamingClick, InterfaceC21222a<Unit> onDownloadsStreamingClick) {
        C19981l.m26525g(onCellularStreamingClick, "onCellularStreamingClick");
        C19981l.m26525g(onWifiStreamingClick, "onWifiStreamingClick");
        C19981l.m26525g(onDownloadsStreamingClick, "onDownloadsStreamingClick");
        AbstractC4310e value = this._preferencesStateFlow.getValue();
        return value == null ? C10085x.f36819a : C0354c.m568l(getAudioPreference(value, onCellularStreamingClick, onWifiStreamingClick, onDownloadsStreamingClick));
    }

    public final InterfaceC4899x0<AbstractC4310e> getPreferencesStateFlow() {
        return this.preferencesStateFlow;
    }

    public final InterfaceC4899x0<Integer> getRefreshSignal() {
        return this.refreshSignal;
    }

    public final C19374E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final void onScreenStarted() {
        Integer value;
        InterfaceC4871j0<Integer> interfaceC4871j0 = this._refreshSignal;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, Integer.valueOf(value.intValue() + 1)));
    }
}
