package com.apple.android.music.settings2.fragment;

import E1.M;
import Sb.C2253o2;
import Sb.E1;
import V0.C2558y;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.settings2.model.DownloadedMusicViewModel;
import com.apple.android.music.ui.modal.C4116p;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import p202ja.E0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u0018\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;", "LYb/f;", "<init>", "()V", "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;", "state", "", "", "artworkUrls", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadedMusicFragment extends Yb.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f49362b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f49363a;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            DownloadedMusicFragment downloadedMusicFragment = (DownloadedMusicFragment) this.receiver;
            int i10 = DownloadedMusicFragment.f49362b;
            if (downloadedMusicFragment.isAdded()) {
                M.g(downloadedMusicFragment).f();
            }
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
                interfaceC6988n2.P(1538923999);
                DownloadedMusicFragment downloadedMusicFragment = DownloadedMusicFragment.this;
                boolean zC = interfaceC6988n2.C(downloadedMusicFragment);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    x xVar = new x(0, downloadedMusicFragment, DownloadedMusicFragment.class, "navigateUp", "navigateUp()V", 0);
                    interfaceC6988n2.t(xVar);
                    objA = xVar;
                }
                interfaceC6988n2.J();
                p014ac.b.a(strS, (p308oi.a) ((p445vi.g) objA), null, 0L, null, interfaceC6988n2, 0, 28);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.fragment.DownloadedMusicFragment$PageContent$3$1", f = "DownloadedMusicFragment.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DownloadedMusicFragment.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            DownloadedMusicFragment downloadedMusicFragment = DownloadedMusicFragment.this;
            int i10 = DownloadedMusicFragment.f49362b;
            if (downloadedMusicFragment.isAdded()) {
                M.g(downloadedMusicFragment).f();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends C5267k implements p308oi.l<DownloadedMusicViewModel.b, Unit> {
        @Override // p308oi.l
        public final Unit invoke(DownloadedMusicViewModel.b bVar) {
            DownloadedMusicViewModel.b p8 = bVar;
            kotlin.jvm.internal.l.g(p8, "p0");
            DownloadedMusicFragment downloadedMusicFragment = (DownloadedMusicFragment) this.receiver;
            int i10 = DownloadedMusicFragment.f49362b;
            if (downloadedMusicFragment.isAdded()) {
                M9.p.p(M.g(downloadedMusicFragment), R.id.settings_manage_downloaded_content, p352r2.c.a(new Pair("medialibrary_pid", Long.valueOf(p8.f49724j)), new Pair("intent_key_content_type", Integer.valueOf(p8.f49723i)), new Pair("titleOfPage", p8.f49716b)), null, null, 12);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return DownloadedMusicFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f49367a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(e eVar) {
            super(0);
            this.f49367a = eVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f49367a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49368a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p020ai.k kVar) {
            super(0);
            this.f49368a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f49368a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49369a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p020ai.k kVar) {
            super(0);
            this.f49369a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f49369a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f49371b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p020ai.k kVar) {
            super(0);
            this.f49371b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f49371b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = DownloadedMusicFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public DownloadedMusicFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new f(new e()));
        this.f49363a = a0.a(this, kotlin.jvm.internal.G.f62970a.b(DownloadedMusicViewModel.class), new g(kVarA), new h(kVarA), new i(kVarA));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        DownloadedMusicFragment downloadedMusicFragment;
        Object objT;
        DownloadedMusicFragment downloadedMusicFragment2;
        interfaceC6988n.P(-1436388440);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(s1().getState(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(s1().getArtworkUrls(), interfaceC6988n);
        String strS = O1.q.s(interfaceC6988n, R.string.downloaded_music);
        interfaceC6988n.P(-1557991198);
        if (((DownloadedMusicViewModel.c) interfaceC7000t0C.getValue()).f49725a == null) {
            E1.b(null, interfaceC6988n, 0, 1);
            interfaceC6988n.J();
            interfaceC6988n.J();
            return;
        }
        interfaceC6988n.J();
        Object obj = (DownloadedMusicViewModel.c) interfaceC7000t0C.getValue();
        Object obj2 = (Map) interfaceC7000t0C2.getValue();
        interfaceC6988n.P(-1557981953);
        boolean zO = interfaceC6988n.O(obj) | interfaceC6988n.O(obj2);
        Object objA = interfaceC6988n.A();
        Object obj3 = InterfaceC6988n.a.f86081a;
        if (zO || objA == obj3) {
            downloadedMusicFragment = this;
            objA = s1().getPreferenceItems((DownloadedMusicViewModel.c) interfaceC7000t0C.getValue(), (Map) interfaceC7000t0C2.getValue(), new d(1, this, DownloadedMusicFragment.class, "navigateToChildPage", "navigateToChildPage(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$DownloadedItem;)V", 0));
            interfaceC6988n.t(objA);
        } else {
            downloadedMusicFragment = this;
        }
        List list = (List) objA;
        interfaceC6988n.J();
        E0 settingsManager = downloadedMusicFragment.s1().getSettingsManager();
        String pageTitle = downloadedMusicFragment.s1().getPageTitle();
        String str = pageTitle == null ? strS : pageTitle;
        DownloadedMusicViewModel.c cVar = (DownloadedMusicViewModel.c) interfaceC7000t0C.getValue();
        interfaceC6988n.P(480542809);
        Resources resources = (Resources) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29973c);
        List<DownloadedMusicViewModel.e> list2 = cVar.f49725a;
        boolean z10 = list2 == null || list2.isEmpty();
        boolean z11 = !z10;
        boolean z12 = (cVar.f49727c.isEmpty() || cVar.f49729e) ? false : true;
        interfaceC6988n.P(525492544);
        boolean zC = interfaceC6988n.c(z11) | interfaceC6988n.O(resources);
        boolean z13 = cVar.f49726b;
        boolean zC2 = zC | interfaceC6988n.c(z13) | interfaceC6988n.c(z12);
        Object objA2 = interfaceC6988n.A();
        if (zC2 || objA2 == obj3) {
            if (z10) {
                objT = p042bi.x.f36258a;
            } else if (z13) {
                String string = resources.getString(R.string.done);
                kotlin.jvm.internal.l.f(string, "getString(...)");
                Ba.C.d dVar = new Ba.C.d(string, R.drawable.ic_checkmark_circle_fill, new C2558y(C2558y.f23311i), null, new Ck.D(downloadedMusicFragment, 3), 8);
                if (z12) {
                    String string2 = resources.getString(R.string.playlist_menu_delete);
                    kotlin.jvm.internal.l.f(string2, "getString(...)");
                    objT = p042bi.o.t(new Ba.C.d(string2, R.drawable.ic_swipe_delete, null, null, new y(0, downloadedMusicFragment.s1(), DownloadedMusicViewModel.class, "deleteSelected", "deleteSelected()V", 0), 12), dVar);
                } else {
                    objT = Bd.c.l(dVar);
                }
            } else {
                String string3 = resources.getString(R.string.playlist_menu_edit);
                kotlin.jvm.internal.l.f(string3, "getString(...)");
                objT = Bd.c.l(new Ba.C.d(string3, R.drawable.playlist_button_pencil, null, null, new Ck.C(downloadedMusicFragment, 5), 12));
            }
            objA2 = objT;
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        interfaceC6988n.J();
        C2253o2.a(list, settingsManager, null, null, str, 0.0f, (List) objA2, null, null, interfaceC6988n, 0, BR.symbolImageRes);
        if (((DownloadedMusicViewModel.c) interfaceC7000t0C.getValue()).f49730f) {
            interfaceC6988n.P(-1052272262);
            interfaceC6988n.P(-1557960480);
            boolean zC3 = interfaceC6988n.C(this);
            Object objA3 = interfaceC6988n.A();
            if (zC3 || objA3 == obj3) {
                downloadedMusicFragment2 = this;
                Object aVar = new a(0, downloadedMusicFragment2, DownloadedMusicFragment.class, "navigateUp", "navigateUp()V", 0);
                interfaceC6988n.t(aVar);
                objA3 = aVar;
            } else {
                downloadedMusicFragment2 = this;
            }
            interfaceC6988n.J();
            C4116p.a((p308oi.a) ((p445vi.g) objA3), H0.i.c(-1949077186, true, downloadedMusicFragment2.new b(), interfaceC6988n), null, null, s.f49571a, s.f49572b, interfaceC6988n, 221232, 12);
            interfaceC6988n.J();
        } else if (((DownloadedMusicViewModel.c) interfaceC7000t0C.getValue()).f49731g) {
            interfaceC6988n.P(-1051630190);
            Unit unit = Unit.f62964a;
            interfaceC6988n.P(-1557934236);
            boolean zC4 = interfaceC6988n.C(this);
            Object objA4 = interfaceC6988n.A();
            if (zC4 || objA4 == obj3) {
                objA4 = new c(null);
                interfaceC6988n.t(objA4);
            }
            interfaceC6988n.J();
            V.g(unit, (p308oi.p) objA4, interfaceC6988n);
            interfaceC6988n.J();
        } else {
            interfaceC6988n.P(-1051295762);
            interfaceC6988n.J();
        }
        interfaceC6988n.J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
        if (!s1().getState().getValue().f49726b) {
            return super.onBackPressed();
        }
        s1().setEditMode(false);
        return true;
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        s1().refresh();
    }

    public final DownloadedMusicViewModel s1() {
        return (DownloadedMusicViewModel) this.f49363a.getValue();
    }
}
