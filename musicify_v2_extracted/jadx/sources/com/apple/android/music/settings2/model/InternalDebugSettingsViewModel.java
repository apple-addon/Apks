package com.apple.android.music.settings2.model;

import J3.C;
import J3.C1334e;
import Nj.C1699g;
import Nj.G;
import O2.e;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import Sa.C2149x;
import Sa.EnumC2148w;
import Sa.H;
import Sa.I;
import Sa.N;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.o;
import p150gi.i;
import p202ja.B;
import p202ja.C5107c;
import p202ja.C5141t0;
import p202ja.E0;
import p202ja.J;
import p202ja.M0;
import p202ja.Y;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 k2\u00020\u0001:\u0001lB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u000eJ¥\u0005\u0010C\u001a\b\u0012\u0004\u0012\u00020B0A2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u00105\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\b\b\u0002\u00108\u001a\u0002072\b\b\u0002\u00109\u001a\u00020\u00182\b\b\u0002\u0010:\u001a\u00020\u00182\b\b\u0002\u0010;\u001a\u00020\u00182\b\b\u0002\u0010<\u001a\u00020\u00182\b\b\u0002\u0010=\u001a\u00020\u00182\b\b\u0002\u0010>\u001a\u00020\u00182\b\b\u0002\u0010?\u001a\u00020\b2\b\b\u0002\u0010@\u001a\u00020\b¢\u0006\u0004\bC\u0010DJ\u001d\u0010F\u001a\u00020E2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\bF\u0010GJ1\u0010H\u001a\u00020E2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u0017H\u0002¢\u0006\u0004\bH\u0010IJ·\u0001\u0010J\u001a\u00020E2\u0006\u00108\u001a\u0002072\u0006\u0010:\u001a\u00020\u00182\u0006\u0010;\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\bJ\u0010KJ\u0081\u0002\u0010L\u001a\u00020E2\u0006\u0010>\u001a\u00020\u00182\u0006\u00109\u001a\u00020\u00182\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\bL\u0010MJG\u0010N\u001a\u00020E2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u00100\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u00101\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u00102\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\bN\u0010OJO\u0010P\u001a\u00020E2\u0006\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020\b2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u00105\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\bP\u0010QR\u0014\u0010S\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0017\u0010V\u001a\u00020U8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001c\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u001f\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0^8\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u001c\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010c0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010]R\u001f\u0010e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010c0^8\u0006¢\u0006\f\n\u0004\be\u0010`\u001a\u0004\bf\u0010bR\u001c\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010g0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010]R\u001f\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010g0^8\u0006¢\u0006\f\n\u0004\bi\u0010`\u001a\u0004\bj\u0010b¨\u0006m"}, d2 = {"Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "LSa/w;", "selection", "", "selected", "", "showSelectionDialog", "(LSa/w;Ljava/lang/String;)V", "dismissSelectionDialog", "()V", "LSa/H;", "textInput", "initialValue", "showTextInputDialog", "(LSa/H;Ljava/lang/String;)V", "dismissTextInputDialog", "Lkotlin/Function0;", "onChromecastAppIdClicked", "Lkotlin/Function1;", "", "onChromecastAllTypesToggled", "onAudioFlavorListClicked", "onRandomAudioFlavorToggled", "onBitStreamSwitchingToggled", "onHlsAlwaysToggled", "onDefaultBandwidthMeterToggled", "onExperimentalAdaptiveTrackToggled", "onKillMusicServiceClicked", "onInternalFeaturesClicked", "onDumpDbClicked", "onPafFileToggled", "onCaptureLogsClicked", "onForceDataSaverToggled", "onCrashAppleMusicClicked", "onLibraryLoggerToggled", "onLibraryAuditToggled", "onDeveloperTokenClicked", "onPrestoAppIdClicked", "onIdmsEnvClicked", "onAmsHeartbeatClicked", "onCpuLoggingWhenBackgroundedToggled", "onMockNearbyLocationClicked", "onWhatsNewClicked", "onInappBannerClicked", "onSonosUiClicked", "onConsumptionUiClicked", "onJingleIpClicked", "onLeakCanaryToggled", "onGuidClicked", "onApnsEnvironmentClicked", "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;", "flavorSelection", "isDumpDbInProgress", "bitStreamSwitchingEnabled", "hlsAlwaysEnabled", "useDefaultBandwidthMeter", "experimentalAdaptiveTrackEnabled", "pafFileEnabled", "guid", "applicationUid", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/l;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/a;Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;ZZZZZZLjava/lang/String;Ljava/lang/String;)Ljava/util/List;", "Lcom/apple/android/music/settings2/model/b$a;", "getApnsCategory", "(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "getChromecastCategory", "(Loi/a;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;", "getPlaybackCategory", "(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;ZZZZLoi/l;Loi/a;Loi/l;Loi/l;Loi/l;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "getForceValuesCategory", "(ZZLoi/a;Loi/a;Loi/l;Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "getShortcutsCategory", "(Loi/a;Loi/a;Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "getMiscellaneousCategory", "(Ljava/lang/String;Ljava/lang/String;Loi/a;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "Lcom/apple/android/music/AppleMusicApplication;", "appleMusicApplication", "Lcom/apple/android/music/AppleMusicApplication;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "LO2/e;", "_preferencesStateFlow", "LQj/j0;", "LQj/x0;", "preferencesStateFlow", "LQj/x0;", "getPreferencesStateFlow", "()LQj/x0;", "LSa/x;", "_selectionDialog", "selectionDialog", "getSelectionDialog", "LSa/I;", "_textInputDialog", "textInputDialog", "getTextInputDialog", "Companion", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InternalDebugSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "InternalDebugSettingsViewModel";
    private final j0<e> _preferencesStateFlow;
    private final j0<C2149x> _selectionDialog;
    private final j0<I> _textInputDialog;
    private final AppleMusicApplication appleMusicApplication;
    private final x0<e> preferencesStateFlow;
    private final x0<C2149x> selectionDialog;
    private final E0 settingsManager;
    private final x0<I> textInputDialog;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.InternalDebugSettingsViewModel$1", f = "InternalDebugSettingsViewModel.kt", l = {71}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49782a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.InternalDebugSettingsViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0590a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InternalDebugSettingsViewModel f49784a;

            public C0590a(InternalDebugSettingsViewModel internalDebugSettingsViewModel) {
                this.f49784a = internalDebugSettingsViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Object objEmit = this.f49784a._preferencesStateFlow.emit((e) obj, continuation);
                return objEmit == p129fi.a.COROUTINE_SUSPENDED ? objEmit : Unit.f62964a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InternalDebugSettingsViewModel.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49782a;
            if (i10 == 0) {
                r.b(obj);
                InternalDebugSettingsViewModel internalDebugSettingsViewModel = InternalDebugSettingsViewModel.this;
                InterfaceC1832g<e> data = internalDebugSettingsViewModel.getSettingsManager().f60418a.getData();
                C0590a c0590a = new C0590a(internalDebugSettingsViewModel);
                this.f49782a = 1;
                if (data.collect(c0590a, this) == aVar) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalDebugSettingsViewModel(Application application) {
        super(application);
        l.g(application, "application");
        AppleMusicApplication appleMusicApplication = (AppleMusicApplication) application;
        this.appleMusicApplication = appleMusicApplication;
        this.settingsManager = appleMusicApplication.e();
        y0 y0VarA = z0.a(null);
        this._preferencesStateFlow = y0VarA;
        this.preferencesStateFlow = Q0.f(y0VarA);
        y0 y0VarA2 = z0.a(null);
        this._selectionDialog = y0VarA2;
        this.selectionDialog = Q0.f(y0VarA2);
        y0 y0VarA3 = z0.a(null);
        this._textInputDialog = y0VarA3;
        this.textInputDialog = Q0.f(y0VarA3);
        C1699g.c(c0.a(this), null, null, new a(null), 3);
    }

    private final b.a getApnsCategory(p308oi.a<Unit> onApnsEnvironmentClicked) {
        return new b.a(C.f(this, R.string.debug_settings_category_apns, "getString(...)"), o.t(new b.AbstractC0601b.C0602b(C.f(this, R.string.debug_apns_environment, "getString(...)"), getApplication().getApplicationContext().getString(R.string.debug_apns_environment_sum), false, null, null, onApnsEnvironmentClicked, BR.sharedPlaylist), new b.AbstractC0601b.i(new N(B.f60382h, Boolean.TRUE), C.f(this, R.string.debug_enable_apns_channel_subscriptions, "getString(...)"), getApplication().getApplicationContext().getString(R.string.debug_enable_apns_channel_subscriptions_sum), null, 24)), null, 58);
    }

    private final b.a getChromecastCategory(p308oi.a<Unit> onChromecastAppIdClicked, p308oi.l<? super Boolean, Unit> onChromecastAllTypesToggled) {
        String strF = C.f(this, R.string.debug_settings_category_chromecast, "getString(...)");
        b.AbstractC0601b.C0602b c0602b = new b.AbstractC0601b.C0602b(C.f(this, R.string.debug_chromecast, "getString(...)"), null, false, null, null, onChromecastAppIdClicked, 382);
        String strF2 = C.f(this, R.string.debug_enable_chromecast_qa, "getString(...)");
        String string = getApplication().getApplicationContext().getString(R.string.debug_enable_chromecast_qa_description);
        e.a<Boolean> aVar = B.f60377c;
        Boolean bool = Boolean.FALSE;
        return new b.a(strF, o.t(c0602b, new b.AbstractC0601b.i(new N(aVar, bool), strF2, string, null, 24), new b.AbstractC0601b.i(new N(B.f60376b, bool), C.f(this, R.string.debug_enable_chromecast_extra_media, "getString(...)"), getApplication().getApplicationContext().getString(R.string.debug_enable_chromecast_extra_media_sum), onChromecastAllTypesToggled, 8)), null, 58);
    }

    private final b.a getForceValuesCategory(boolean pafFileEnabled, boolean isDumpDbInProgress, p308oi.a<Unit> onInternalFeaturesClicked, p308oi.a<Unit> onDumpDbClicked, p308oi.l<? super Boolean, Unit> onPafFileToggled, p308oi.a<Unit> onCaptureLogsClicked, p308oi.l<? super Boolean, Unit> onForceDataSaverToggled, p308oi.a<Unit> onCrashAppleMusicClicked, p308oi.l<? super Boolean, Unit> onLibraryLoggerToggled, p308oi.l<? super Boolean, Unit> onLibraryAuditToggled, p308oi.a<Unit> onDeveloperTokenClicked, p308oi.a<Unit> onPrestoAppIdClicked, p308oi.a<Unit> onIdmsEnvClicked, p308oi.a<Unit> onAmsHeartbeatClicked, p308oi.l<? super Boolean, Unit> onCpuLoggingWhenBackgroundedToggled, p308oi.a<Unit> onMockNearbyLocationClicked) {
        String strF = C.f(this, R.string.debug_settings_category_force_values_and_actions, "getString(...)");
        b.AbstractC0601b.C0602b c0602b = new b.AbstractC0601b.C0602b(C.f(this, R.string.debug_settings_internal_features, "getString(...)"), null, false, null, null, onInternalFeaturesClicked, 382);
        b.AbstractC0601b.C0602b c0602b2 = new b.AbstractC0601b.C0602b(C.f(this, R.string.copy_db_text, "getString(...)"), isDumpDbInProgress ? getApplication().getApplicationContext().getString(R.string.copy_db_saving) : null, false, null, null, onDumpDbClicked, 506);
        b.AbstractC0601b.e eVar = new b.AbstractC0601b.e(pafFileEnabled, C.f(this, R.string.debug_settings_paf_file, "getString(...)"), null, false, onPafFileToggled, 12);
        b.AbstractC0601b.C0602b c0602b3 = new b.AbstractC0601b.C0602b(C.f(this, R.string.debug_capture_logs, "getString(...)"), getApplication().getApplicationContext().getString(R.string.debug_capture_logs_summary), false, null, null, onCaptureLogsClicked, 506);
        String strF2 = C.f(this, R.string.debug_settings_force_performance_metrics, "getString(...)");
        C5107c.f60731a.getClass();
        e.a<Boolean> aVar = C5107c.f60718N;
        Boolean bool = Boolean.FALSE;
        b.AbstractC0601b.i iVar = new b.AbstractC0601b.i(new N(aVar, bool), strF2, null, null, 28);
        b.AbstractC0601b.i iVar2 = new b.AbstractC0601b.i(new N(B.f60384j, bool), C.f(this, R.string.debug_settings_save_page_render_perf_metrics, "getString(...)"), null, null, 28);
        b.AbstractC0601b.i iVar3 = new b.AbstractC0601b.i(new N(B.f60387n, bool), C.f(this, R.string.debug_settings_force_data_saver_enabled, "getString(...)"), null, onForceDataSaverToggled, 12);
        b.AbstractC0601b.C0602b c0602b4 = new b.AbstractC0601b.C0602b(C.f(this, R.string.debug_settings_crash_apple_music, "getString(...)"), getApplication().getApplicationContext().getString(R.string.debug_settings_crash_apple_music_summary), false, null, null, onCrashAppleMusicClicked, 506);
        String strF3 = C.f(this, R.string.debug_settings_library_logger, "getString(...)");
        Y.f60604a.getClass();
        b.AbstractC0601b.i iVar4 = new b.AbstractC0601b.i(new N(Y.f60608e, Boolean.TRUE), strF3, null, onLibraryLoggerToggled, 12);
        b.AbstractC0601b.i iVar5 = new b.AbstractC0601b.i(new N(B.f60389p, bool), C.f(this, R.string.debug_settings_libraryaudit_run, "getString(...)"), null, onLibraryAuditToggled, 12);
        b.AbstractC0601b.C0602b c0602b5 = new b.AbstractC0601b.C0602b(C.f(this, R.string.debug_settings_developer_token, "getString(...)"), null, false, null, null, onDeveloperTokenClicked, 510);
        String strF4 = C.f(this, R.string.debug_settings_search_weights, "getString(...)");
        M0.f60526a.getClass();
        b.AbstractC0601b.i iVar6 = new b.AbstractC0601b.i(new N(M0.f60527b, bool), strF4, null, null, 28);
        b.AbstractC0601b.i iVar7 = new b.AbstractC0601b.i(new N(B.f60396x, bool), C.f(this, R.string.debug_always_show_tooltips, "getString(...)"), null, null, 28);
        b.AbstractC0601b.C0602b c0602b6 = new b.AbstractC0601b.C0602b(C.f(this, R.string.debug_presto_package_name, "getString(...)"), null, false, null, null, onPrestoAppIdClicked, 382);
        b.AbstractC0601b.C0602b c0602b7 = new b.AbstractC0601b.C0602b(C.f(this, R.string.debug_idms_env, "getString(...)"), null, false, null, null, onIdmsEnvClicked, 382);
        b.AbstractC0601b.C0602b c0602b8 = new b.AbstractC0601b.C0602b(C.f(this, R.string.debug_perform_ams_heartbeat, "getString(...)"), null, false, null, null, onAmsHeartbeatClicked, 510);
        b.AbstractC0601b.i iVar8 = new b.AbstractC0601b.i(new N(B.f60379e, bool), C.f(this, R.string.debug_settings_cpu_logging_when_backgrounded, "getString(...)"), null, onCpuLoggingWhenBackgroundedToggled, 12);
        b.AbstractC0601b.i iVar9 = new b.AbstractC0601b.i(new N(B.f60391r, bool), C.f(this, R.string.debug_settings_enable_memory_usage_overlay, "getString(...)"), null, null, 28);
        String string = getApplication().getApplicationContext().getString(R.string.debug_settings_mock_last_nearby_location);
        l.f(string, "getString(...)");
        return new b.a(strF, o.t(c0602b, c0602b2, eVar, c0602b3, iVar, iVar2, iVar3, c0602b4, iVar4, iVar5, c0602b5, iVar6, iVar7, c0602b6, c0602b7, c0602b8, iVar8, iVar9, new b.AbstractC0601b.C0602b(string, getApplication().getApplicationContext().getString(R.string.debug_settings_mock_last_nearby_location_summary), false, null, null, onMockNearbyLocationClicked, 506)), null, 58);
    }

    private final b.a getMiscellaneousCategory(String guid, String applicationUid, p308oi.a<Unit> onJingleIpClicked, p308oi.l<? super Boolean, Unit> onLeakCanaryToggled, p308oi.a<Unit> onGuidClicked) {
        String string = applicationUid.length() == 0 ? getApplication().getApplicationContext().getString(R.string.debug_settings_application_uid) : C1334e.a(getApplication().getApplicationContext().getString(R.string.debug_settings_application_uid), ": ", applicationUid);
        l.d(string);
        String strF = C.f(this, R.string.debug_settings_category_miscellaneous, "getString(...)");
        b.AbstractC0601b.C0602b c0602b = new b.AbstractC0601b.C0602b(C.f(this, R.string.debug_settings_jingle_ip, "getString(...)"), null, false, null, null, onJingleIpClicked, 382);
        b.AbstractC0601b.C0602b c0602b2 = new b.AbstractC0601b.C0602b(string, null, false, null, null, null, 1014);
        String strF2 = C.f(this, R.string.title_preference_leakcanary, "getString(...)");
        e.a<Boolean> aVar = B.f60398z;
        Boolean bool = Boolean.FALSE;
        return new b.a(strF, o.t(c0602b, c0602b2, new b.AbstractC0601b.i(new N(aVar, bool), strF2, null, onLeakCanaryToggled, 12), new b.AbstractC0601b.i(new N(B.f60373A, bool), C.f(this, R.string.title_preference_compose_page_banner, "getString(...)"), getApplication().getApplicationContext().getString(R.string.debug_settings_compose_page_banner_summary), null, 24), new b.AbstractC0601b.C0602b(C.f(this, R.string.debug_settings_device_guid, "getString(...)"), guid, false, null, null, onGuidClicked, 506)), null, 58);
    }

    private final b.a getPlaybackCategory(MediaPlaybackPreferences.FlavorSelection flavorSelection, boolean bitStreamSwitchingEnabled, boolean hlsAlwaysEnabled, boolean useDefaultBandwidthMeter, boolean experimentalAdaptiveTrackEnabled, p308oi.l<? super Boolean, Unit> onRandomAudioFlavorToggled, p308oi.a<Unit> onAudioFlavorListClicked, p308oi.l<? super Boolean, Unit> onBitStreamSwitchingToggled, p308oi.l<? super Boolean, Unit> onHlsAlwaysToggled, p308oi.l<? super Boolean, Unit> onDefaultBandwidthMeterToggled, p308oi.l<? super Boolean, Unit> onExperimentalAdaptiveTrackToggled, p308oi.a<Unit> onKillMusicServiceClicked) {
        String string;
        boolean z10 = flavorSelection.ordinal() > 0;
        if (z10) {
            String[] stringArray = getApplication().getApplicationContext().getResources().getStringArray(R.array.asset_flavor_selection_entries);
            l.f(stringArray, "getStringArray(...)");
            Context applicationContext = getApplication().getApplicationContext();
            int iOrdinal = flavorSelection.ordinal() - 1;
            string = applicationContext.getString(R.string.debug_settings_asset_flavor_selection_current, (iOrdinal < 0 || iOrdinal >= stringArray.length) ? flavorSelection.name() : stringArray[iOrdinal]);
        } else {
            string = getApplication().getApplicationContext().getString(R.string.debug_settings_asset_flavor_selection_enable);
        }
        l.d(string);
        String strF = C.f(this, R.string.debug_settings_category_playback, "getString(...)");
        b.AbstractC0601b.e eVar = new b.AbstractC0601b.e(z10, C.f(this, R.string.debug_settings_random_audio_flavor, "getString(...)"), null, false, onRandomAudioFlavorToggled, 12);
        b.AbstractC0601b.C0602b c0602b = new b.AbstractC0601b.C0602b(C.f(this, R.string.debug_settings_asset_flavor_selection, "getString(...)"), string, z10, null, null, onAudioFlavorListClicked, BR.secondarySubTitle);
        b.AbstractC0601b.e eVar2 = new b.AbstractC0601b.e(bitStreamSwitchingEnabled, C.f(this, R.string.debug_settings_bit_stream_switching, "getString(...)"), null, false, onBitStreamSwitchingToggled, 12);
        b.AbstractC0601b.e eVar3 = new b.AbstractC0601b.e(hlsAlwaysEnabled, C.f(this, R.string.debug_enable_hls_stream_always, "getString(...)"), null, false, onHlsAlwaysToggled, 12);
        b.AbstractC0601b.e eVar4 = new b.AbstractC0601b.e(useDefaultBandwidthMeter, C.f(this, R.string.debug_settings_use_default_bandwith_meter, "getString(...)"), null, false, onDefaultBandwidthMeterToggled, 12);
        b.AbstractC0601b.e eVar5 = new b.AbstractC0601b.e(experimentalAdaptiveTrackEnabled, C.f(this, R.string.debug_settings_experimental_adaptive_track_selection, "getString(...)"), null, false, onExperimentalAdaptiveTrackToggled, 12);
        String strF2 = C.f(this, R.string.debug_settings_extra_logs_downloads, "getString(...)");
        J.f60481a.getClass();
        return new b.a(strF, o.t(eVar, c0602b, eVar2, eVar3, eVar4, eVar5, new b.AbstractC0601b.i(new N(J.f60487g, Boolean.TRUE), strF2, null, null, 28), new b.AbstractC0601b.C0602b(C.f(this, R.string.debug_setting_kill_music_service, "getString(...)"), null, false, null, null, onKillMusicServiceClicked, 510)), null, 58);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$1(boolean z10) {
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$11(boolean z10) {
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$13(boolean z10) {
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$15(boolean z10) {
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$16(boolean z10) {
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$21(boolean z10) {
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$28(boolean z10) {
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$3(boolean z10) {
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$4(boolean z10) {
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$5(boolean z10) {
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$6(boolean z10) {
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$7(boolean z10) {
        return Unit.f62964a;
    }

    private final b.a getShortcutsCategory(p308oi.a<Unit> onWhatsNewClicked, p308oi.a<Unit> onInappBannerClicked, p308oi.a<Unit> onSonosUiClicked, p308oi.a<Unit> onConsumptionUiClicked) {
        return new b.a(C.f(this, R.string.debug_settings_category_shortcuts, "getString(...)"), o.t(new b.AbstractC0601b.C0602b(C.f(this, R.string.whats_new_debug, "getString(...)"), null, false, null, null, onWhatsNewClicked, 510), new b.AbstractC0601b.C0602b(C.f(this, R.string.debug_inapp_banner, "getString(...)"), null, false, null, null, onInappBannerClicked, 510), new b.AbstractC0601b.i(new N(C5141t0.f60942d, Boolean.TRUE), C.f(this, R.string.account_notifications, "getString(...)"), null, null, 28), new b.AbstractC0601b.C0602b(C.f(this, R.string.debug_sonos_ui, "getString(...)"), null, false, null, null, onSonosUiClicked, 510), new b.AbstractC0601b.C0602b(C.f(this, R.string.debug_consumptiononly_ui, "getString(...)"), null, false, null, null, onConsumptionUiClicked, 510)), null, 58);
    }

    public final void dismissSelectionDialog() {
        this._selectionDialog.setValue(null);
    }

    public final void dismissTextInputDialog() {
        this._textInputDialog.setValue(null);
    }

    public final List<b> getPreferenceItems(p308oi.a<Unit> onChromecastAppIdClicked, p308oi.l<? super Boolean, Unit> onChromecastAllTypesToggled, p308oi.a<Unit> onAudioFlavorListClicked, p308oi.l<? super Boolean, Unit> onRandomAudioFlavorToggled, p308oi.l<? super Boolean, Unit> onBitStreamSwitchingToggled, p308oi.l<? super Boolean, Unit> onHlsAlwaysToggled, p308oi.l<? super Boolean, Unit> onDefaultBandwidthMeterToggled, p308oi.l<? super Boolean, Unit> onExperimentalAdaptiveTrackToggled, p308oi.a<Unit> onKillMusicServiceClicked, p308oi.a<Unit> onInternalFeaturesClicked, p308oi.a<Unit> onDumpDbClicked, p308oi.l<? super Boolean, Unit> onPafFileToggled, p308oi.a<Unit> onCaptureLogsClicked, p308oi.l<? super Boolean, Unit> onForceDataSaverToggled, p308oi.a<Unit> onCrashAppleMusicClicked, p308oi.l<? super Boolean, Unit> onLibraryLoggerToggled, p308oi.l<? super Boolean, Unit> onLibraryAuditToggled, p308oi.a<Unit> onDeveloperTokenClicked, p308oi.a<Unit> onPrestoAppIdClicked, p308oi.a<Unit> onIdmsEnvClicked, p308oi.a<Unit> onAmsHeartbeatClicked, p308oi.l<? super Boolean, Unit> onCpuLoggingWhenBackgroundedToggled, p308oi.a<Unit> onMockNearbyLocationClicked, p308oi.a<Unit> onWhatsNewClicked, p308oi.a<Unit> onInappBannerClicked, p308oi.a<Unit> onSonosUiClicked, p308oi.a<Unit> onConsumptionUiClicked, p308oi.a<Unit> onJingleIpClicked, p308oi.l<? super Boolean, Unit> onLeakCanaryToggled, p308oi.a<Unit> onGuidClicked, p308oi.a<Unit> onApnsEnvironmentClicked, MediaPlaybackPreferences.FlavorSelection flavorSelection, boolean isDumpDbInProgress, boolean bitStreamSwitchingEnabled, boolean hlsAlwaysEnabled, boolean useDefaultBandwidthMeter, boolean experimentalAdaptiveTrackEnabled, boolean pafFileEnabled, String guid, String applicationUid) {
        l.g(onChromecastAppIdClicked, "onChromecastAppIdClicked");
        l.g(onChromecastAllTypesToggled, "onChromecastAllTypesToggled");
        l.g(onAudioFlavorListClicked, "onAudioFlavorListClicked");
        l.g(onRandomAudioFlavorToggled, "onRandomAudioFlavorToggled");
        l.g(onBitStreamSwitchingToggled, "onBitStreamSwitchingToggled");
        l.g(onHlsAlwaysToggled, "onHlsAlwaysToggled");
        l.g(onDefaultBandwidthMeterToggled, "onDefaultBandwidthMeterToggled");
        l.g(onExperimentalAdaptiveTrackToggled, "onExperimentalAdaptiveTrackToggled");
        l.g(onKillMusicServiceClicked, "onKillMusicServiceClicked");
        l.g(onInternalFeaturesClicked, "onInternalFeaturesClicked");
        l.g(onDumpDbClicked, "onDumpDbClicked");
        l.g(onPafFileToggled, "onPafFileToggled");
        l.g(onCaptureLogsClicked, "onCaptureLogsClicked");
        l.g(onForceDataSaverToggled, "onForceDataSaverToggled");
        l.g(onCrashAppleMusicClicked, "onCrashAppleMusicClicked");
        l.g(onLibraryLoggerToggled, "onLibraryLoggerToggled");
        l.g(onLibraryAuditToggled, "onLibraryAuditToggled");
        l.g(onDeveloperTokenClicked, "onDeveloperTokenClicked");
        l.g(onPrestoAppIdClicked, "onPrestoAppIdClicked");
        l.g(onIdmsEnvClicked, "onIdmsEnvClicked");
        l.g(onAmsHeartbeatClicked, "onAmsHeartbeatClicked");
        l.g(onCpuLoggingWhenBackgroundedToggled, "onCpuLoggingWhenBackgroundedToggled");
        l.g(onMockNearbyLocationClicked, "onMockNearbyLocationClicked");
        l.g(onWhatsNewClicked, "onWhatsNewClicked");
        l.g(onInappBannerClicked, "onInappBannerClicked");
        l.g(onSonosUiClicked, "onSonosUiClicked");
        l.g(onConsumptionUiClicked, "onConsumptionUiClicked");
        l.g(onJingleIpClicked, "onJingleIpClicked");
        l.g(onLeakCanaryToggled, "onLeakCanaryToggled");
        l.g(onGuidClicked, "onGuidClicked");
        l.g(onApnsEnvironmentClicked, "onApnsEnvironmentClicked");
        l.g(flavorSelection, "flavorSelection");
        l.g(guid, "guid");
        l.g(applicationUid, "applicationUid");
        ArrayList arrayList = new ArrayList();
        arrayList.add(getChromecastCategory(onChromecastAppIdClicked, onChromecastAllTypesToggled));
        arrayList.add(getPlaybackCategory(flavorSelection, bitStreamSwitchingEnabled, hlsAlwaysEnabled, useDefaultBandwidthMeter, experimentalAdaptiveTrackEnabled, onRandomAudioFlavorToggled, onAudioFlavorListClicked, onBitStreamSwitchingToggled, onHlsAlwaysToggled, onDefaultBandwidthMeterToggled, onExperimentalAdaptiveTrackToggled, onKillMusicServiceClicked));
        arrayList.add(getForceValuesCategory(pafFileEnabled, isDumpDbInProgress, onInternalFeaturesClicked, onDumpDbClicked, onPafFileToggled, onCaptureLogsClicked, onForceDataSaverToggled, onCrashAppleMusicClicked, onLibraryLoggerToggled, onLibraryAuditToggled, onDeveloperTokenClicked, onPrestoAppIdClicked, onIdmsEnvClicked, onAmsHeartbeatClicked, onCpuLoggingWhenBackgroundedToggled, onMockNearbyLocationClicked));
        arrayList.add(getShortcutsCategory(onWhatsNewClicked, onInappBannerClicked, onSonosUiClicked, onConsumptionUiClicked));
        arrayList.add(getApnsCategory(onApnsEnvironmentClicked));
        arrayList.add(getMiscellaneousCategory(guid, applicationUid, onJingleIpClicked, onLeakCanaryToggled, onGuidClicked));
        return arrayList;
    }

    public final x0<e> getPreferencesStateFlow() {
        return this.preferencesStateFlow;
    }

    public final x0<C2149x> getSelectionDialog() {
        return this.selectionDialog;
    }

    public final E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final x0<I> getTextInputDialog() {
        return this.textInputDialog;
    }

    public final void showSelectionDialog(EnumC2148w selection, String selected) {
        l.g(selection, "selection");
        l.g(selected, "selected");
        this._selectionDialog.setValue(new C2149x(selection, selected));
    }

    public final void showTextInputDialog(H textInput, String initialValue) {
        l.g(textInput, "textInput");
        l.g(initialValue, "initialValue");
        this._textInputDialog.setValue(new I(textInput, initialValue));
    }
}
