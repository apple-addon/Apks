package com.apple.android.music.settings2.fragment;

import Sb.C2253o2;
import Sb.E1;
import Sb.Z0;
import V0.C2558y;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p202ja.E0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;", "LYb/f;", "<init>", "()V", "Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;", "state", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SDKLinkedAppsSettingsFragment extends Yb.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f49481b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f49482a;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p308oi.p<String, Boolean, Unit> {
        @Override // p308oi.p
        public final Unit invoke(String str, Boolean bool) {
            String p8 = str;
            boolean zBooleanValue = bool.booleanValue();
            kotlin.jvm.internal.l.g(p8, "p0");
            ((SDKLinkedAppsSettingsViewModel) this.receiver).setSelection(p8, zBooleanValue);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return SDKLinkedAppsSettingsFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f49484a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar) {
            super(0);
            this.f49484a = bVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f49484a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49485a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f49485a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f49485a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49486a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f49486a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f49486a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f49488b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f49488b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f49488b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = SDKLinkedAppsSettingsFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public SDKLinkedAppsSettingsFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new c(new b()));
        this.f49482a = a0.a(this, kotlin.jvm.internal.G.f62970a.b(SDKLinkedAppsSettingsViewModel.class), new d(kVarA), new e(kVarA), new f(kVarA));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        List listL;
        interfaceC6988n.P(385580052);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(s1().getState(), interfaceC6988n);
        List<S9.e> list = ((SDKLinkedAppsSettingsViewModel.b) interfaceC7000t0C.getValue()).f49853a;
        if (((SDKLinkedAppsSettingsViewModel.b) interfaceC7000t0C.getValue()).f49853a == null) {
            interfaceC6988n.P(-1454971156);
            E1.b(null, interfaceC6988n, 0, 1);
            interfaceC6988n.J();
        } else {
            List<S9.e> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                interfaceC6988n.P(-1454969407);
                Z0.b(0, 14, null, O1.q.s(interfaceC6988n, R.string.sdk_linked_apps_empty), null, interfaceC6988n);
                interfaceC6988n.J();
            } else {
                interfaceC6988n.P(2140732977);
                boolean z10 = ((SDKLinkedAppsSettingsViewModel.b) interfaceC7000t0C.getValue()).f49854b;
                Set<String> set = ((SDKLinkedAppsSettingsViewModel.b) interfaceC7000t0C.getValue()).f49855c;
                interfaceC6988n.P(-1454959212);
                boolean zC = interfaceC6988n.c(z10) | interfaceC6988n.O(list) | interfaceC6988n.O(set);
                Object objA = interfaceC6988n.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zC || objA == c0912a) {
                    objA = s1().getPreferenceItems(list, ((SDKLinkedAppsSettingsViewModel.b) interfaceC7000t0C.getValue()).f49854b, ((SDKLinkedAppsSettingsViewModel.b) interfaceC7000t0C.getValue()).f49855c, new a(2, s1(), SDKLinkedAppsSettingsViewModel.class, "setSelection", "setSelection(Ljava/lang/String;Z)V", 0));
                    interfaceC6988n.t(objA);
                }
                List list3 = (List) objA;
                interfaceC6988n.J();
                E0 settingsManager = s1().getSettingsManager();
                String strS = O1.q.s(interfaceC6988n, R.string.account_settings_sdk_apps_title);
                SDKLinkedAppsSettingsViewModel.b bVar = (SDKLinkedAppsSettingsViewModel.b) interfaceC7000t0C.getValue();
                interfaceC6988n.P(-1585397531);
                interfaceC6988n.P(1678682918);
                if (bVar.f49854b) {
                    interfaceC6988n.J();
                    String strS2 = O1.q.s(interfaceC6988n, R.string.playlist_menu_delete);
                    interfaceC6988n.P(1678700979);
                    boolean zC2 = interfaceC6988n.C(this);
                    Object objA2 = interfaceC6988n.A();
                    if (zC2 || objA2 == c0912a) {
                        D d10 = new D(0, this, SDKLinkedAppsSettingsFragment.class, "revokeSelectedApps", "revokeSelectedApps()V", 0);
                        interfaceC6988n.t(d10);
                        objA2 = d10;
                    }
                    interfaceC6988n.J();
                    Ba.C.d dVar = new Ba.C.d(strS2, R.drawable.ic_swipe_delete, null, null, (p308oi.a) ((p445vi.g) objA2), 12);
                    String strS3 = O1.q.s(interfaceC6988n, R.string.done);
                    C2558y c2558y = new C2558y(C2558y.f23311i);
                    interfaceC6988n.P(1678710047);
                    boolean zC3 = interfaceC6988n.C(this);
                    Object objA3 = interfaceC6988n.A();
                    if (zC3 || objA3 == c0912a) {
                        objA3 = new F7.m(this, 8);
                        interfaceC6988n.t(objA3);
                    }
                    interfaceC6988n.J();
                    Ba.C.d dVar2 = new Ba.C.d(strS3, R.drawable.ic_checkmark_circle_fill, c2558y, null, (p308oi.a) objA3, 8);
                    listL = (bVar.f49855c.isEmpty() || bVar.f49856d) ? Bd.c.l(dVar2) : p042bi.o.t(dVar, dVar2);
                    interfaceC6988n.J();
                } else {
                    String strS4 = O1.q.s(interfaceC6988n, R.string.playlist_menu_edit);
                    interfaceC6988n.P(1678691678);
                    boolean zC4 = interfaceC6988n.C(this);
                    Object objA4 = interfaceC6988n.A();
                    if (zC4 || objA4 == c0912a) {
                        objA4 = new F7.l(this, 9);
                        interfaceC6988n.t(objA4);
                    }
                    interfaceC6988n.J();
                    listL = Bd.c.l(new Ba.C.d(strS4, R.drawable.playlist_button_pencil, null, null, (p308oi.a) objA4, 12));
                    interfaceC6988n.J();
                    interfaceC6988n.J();
                }
                C2253o2.a(list3, settingsManager, null, null, strS, 0.0f, listL, null, null, interfaceC6988n, 0, BR.symbolImageRes);
                interfaceC6988n.J();
            }
        }
        interfaceC6988n.J();
    }

    public final SDKLinkedAppsSettingsViewModel s1() {
        return (SDKLinkedAppsSettingsViewModel) this.f49482a.getValue();
    }
}
