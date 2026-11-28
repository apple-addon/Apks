package com.apple.android.music.settings2.fragment;

import Ba.C0966i;
import S.C2064g0;
import Sb.C2253o2;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.settings2.model.RestrictionsSettingsViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.H;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;", "LYb/f;", "<init>", "()V", "Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;", "state", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RestrictionsSettingsFragment extends Yb.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f49467e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f49468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f49469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0966i f49470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2064g0 f49471d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return RestrictionsSettingsFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return RestrictionsSettingsFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = RestrictionsSettingsFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return RestrictionsSettingsFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f49476a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(0);
            this.f49476a = dVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f49476a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49477a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f49477a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f49477a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49478a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p020ai.k kVar) {
            super(0);
            this.f49478a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f49478a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f49480b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p020ai.k kVar) {
            super(0);
            this.f49480b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f49480b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = RestrictionsSettingsFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public RestrictionsSettingsFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new e(new d()));
        H h3 = kotlin.jvm.internal.G.f62970a;
        this.f49468a = a0.a(this, h3.b(RestrictionsSettingsViewModel.class), new f(kVarA), new g(kVarA), new h(kVarA));
        this.f49469b = a0.a(this, h3.b(ActivityViewModel.class), new a(), new b(), new c());
        this.f49470c = new C0966i(this, 5);
        this.f49471d = new C2064g0(this, 4);
    }

    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(1848892784);
        d0 d0Var = this.f49468a;
        RestrictionsSettingsViewModel.e eVar = (RestrictionsSettingsViewModel.e) p333q3.b.c(((RestrictionsSettingsViewModel) d0Var.getValue()).getState(), interfaceC6988n).getValue();
        interfaceC6988n.P(1444737963);
        boolean zO = interfaceC6988n.O(eVar);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            objA = ((RestrictionsSettingsViewModel) d0Var.getValue()).getPreferenceItems(this.f49470c, this.f49471d);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        C2253o2.a((List) objA, ((RestrictionsSettingsViewModel) d0Var.getValue()).getSettingsManager(), null, null, O1.q.s(interfaceC6988n, R.string.settings_content_restrictions), 0.0f, null, null, null, interfaceC6988n, 0, 492);
        interfaceC6988n.J();
    }
}
