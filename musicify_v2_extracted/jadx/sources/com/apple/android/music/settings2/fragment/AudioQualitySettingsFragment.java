package com.apple.android.music.settings2.fragment;

import Ba.N;
import Ba.O;
import Ba.P;
import E1.M;
import O4.L;
import Sb.C2253o2;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.settings2.model.AudioQualitySettingsViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;", "LYb/f;", "<init>", "()V", "LO2/e;", "preferencesData", "", "refreshSignal", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioQualitySettingsFragment extends Yb.f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f49321f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f49322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L f49323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N f49324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O f49325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final P f49326e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return AudioQualitySettingsFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f49328a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(0);
            this.f49328a = aVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f49328a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49329a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p020ai.k kVar) {
            super(0);
            this.f49329a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f49329a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49330a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f49330a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f49330a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f49332b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f49332b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f49332b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = AudioQualitySettingsFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public AudioQualitySettingsFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new b(new a()));
        this.f49322a = a0.a(this, kotlin.jvm.internal.G.f62970a.b(AudioQualitySettingsViewModel.class), new c(kVarA), new d(kVarA), new e(kVarA));
        this.f49323b = new L(true, false, -1, false, false, -1, -1, -1, -1);
        this.f49324c = new N(this, 5);
        this.f49325d = new O(this, 4);
        this.f49326e = new P(this, 6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-656990928);
        d0 d0Var = this.f49322a;
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(((AudioQualitySettingsViewModel) d0Var.getValue()).getPreferencesStateFlow(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(((AudioQualitySettingsViewModel) d0Var.getValue()).getRefreshSignal(), interfaceC6988n);
        O2.e eVar = (O2.e) interfaceC7000t0C.getValue();
        int iIntValue = ((Number) interfaceC7000t0C2.getValue()).intValue();
        interfaceC6988n.P(-433427261);
        boolean zE = interfaceC6988n.e(iIntValue) | interfaceC6988n.O(eVar);
        Object objA = interfaceC6988n.A();
        if (zE || objA == InterfaceC6988n.a.f86081a) {
            objA = ((AudioQualitySettingsViewModel) d0Var.getValue()).getPreferenceItems(this.f49324c, this.f49325d, this.f49326e);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        C2253o2.a((List) objA, ((AudioQualitySettingsViewModel) d0Var.getValue()).getSettingsManager(), null, (O2.e) interfaceC7000t0C.getValue(), O1.q.s(interfaceC6988n, R.string.settings_audio_quality_preference_title), 0.0f, null, null, null, interfaceC6988n, 0, 484);
        interfaceC6988n.J();
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        ((AudioQualitySettingsViewModel) this.f49322a.getValue()).onScreenStarted();
    }

    public final void s1(com.apple.android.music.settings2.model.a aVar) {
        M9.p.p(M.g(this), R.id.settings_cellular_audio_quality, p352r2.c.a(new Pair(com.apple.android.music.settings2.model.a.KEY_AUDIO_TYPE, aVar.name())), this.f49323b, null, 8);
    }
}
