package com.apple.android.music.settings2.fragment;

import Sb.C2253o2;
import Sb.E1;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel;
import com.apple.android.music.ui.modal.C4116p;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment;", "LYb/f;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadLocationSettingsFragment extends Yb.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f49353b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f49354a;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            ((DownloadLocationSettingsViewModel) this.receiver).onDownloadInProgressDialogDismissed();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        public b() {
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String strS = O1.q.s(interfaceC6988n2, R.string.ok);
                int i10 = DownloadLocationSettingsFragment.f49353b;
                DownloadLocationSettingsViewModel downloadLocationSettingsViewModel = (DownloadLocationSettingsViewModel) DownloadLocationSettingsFragment.this.f49354a.getValue();
                interfaceC6988n2.P(-834037617);
                boolean zC = interfaceC6988n2.C(downloadLocationSettingsViewModel);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    w wVar = new w(0, downloadLocationSettingsViewModel, DownloadLocationSettingsViewModel.class, "onDownloadInProgressDialogDismissed", "onDownloadInProgressDialogDismissed()V", 0);
                    interfaceC6988n2.t(wVar);
                    objA = wVar;
                }
                interfaceC6988n2.J();
                p014ac.b.a(strS, (p308oi.a) ((p445vi.g) objA), null, 0L, null, interfaceC6988n2, 0, 28);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return DownloadLocationSettingsFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f49357a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(c cVar) {
            super(0);
            this.f49357a = cVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f49357a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49358a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f49358a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f49358a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49359a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f49359a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f49359a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f49361b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p020ai.k kVar) {
            super(0);
            this.f49361b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f49361b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = DownloadLocationSettingsFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public DownloadLocationSettingsFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new d(new c()));
        this.f49354a = a0.a(this, kotlin.jvm.internal.G.f62970a.b(DownloadLocationSettingsViewModel.class), new e(kVarA), new f(kVarA), new g(kVarA));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-947827536);
        d0 d0Var = this.f49354a;
        DownloadLocationSettingsViewModel.b bVar = (DownloadLocationSettingsViewModel.b) p333q3.b.c(((DownloadLocationSettingsViewModel) d0Var.getValue()).getState(), interfaceC6988n).getValue();
        interfaceC6988n.P(-2061595665);
        if (bVar == null) {
            E1.b(null, interfaceC6988n, 0, 1);
            interfaceC6988n.J();
            interfaceC6988n.J();
            return;
        }
        interfaceC6988n.J();
        interfaceC6988n.P(-2061586149);
        boolean zO = interfaceC6988n.O(bVar);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (zO || objA == obj) {
            objA = ((DownloadLocationSettingsViewModel) d0Var.getValue()).getPreferenceItems(bVar);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        C2253o2.a((List) objA, ((DownloadLocationSettingsViewModel) d0Var.getValue()).getSettingsManager(), null, null, O1.q.s(interfaceC6988n, R.string.downloads), 0.0f, null, null, null, interfaceC6988n, 0, 492);
        if (bVar.f49708d) {
            Object obj2 = (DownloadLocationSettingsViewModel) d0Var.getValue();
            interfaceC6988n.P(-2061571504);
            boolean zC = interfaceC6988n.C(obj2);
            Object objA2 = interfaceC6988n.A();
            if (zC || objA2 == obj) {
                Object aVar = new a(0, obj2, DownloadLocationSettingsViewModel.class, "onDownloadInProgressDialogDismissed", "onDownloadInProgressDialogDismissed()V", 0);
                interfaceC6988n.t(aVar);
                objA2 = aVar;
            }
            interfaceC6988n.J();
            C4116p.a((p308oi.a) ((p445vi.g) objA2), H0.i.c(291655878, true, new b(), interfaceC6988n), null, null, r.f49567a, r.f49568b, interfaceC6988n, 221232, 12);
        }
        interfaceC6988n.J();
    }
}
