package com.apple.android.music.settings2.fragment;

import Ba.C0964g;
import E1.M;
import K.C1565w;
import Nj.K;
import S.C2076l;
import S.O0;
import S.T0;
import Sa.Q;
import Sb.C2298v;
import Sb.C2315x2;
import U.C2403c;
import U.InterfaceC2404d;
import U.L;
import U.O;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.library2.C3659q;
import com.apple.android.music.playback.BR;
import com.apple.android.music.settings2.model.SettingsViewModel;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import p252m1.C5461o;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p506z0.J0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;", "LYb/f;", "<init>", "()V", "", "valueSelected", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListPreferenceFragment extends Yb.f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f49434g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f49435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f49436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f49437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<Q> f49438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f49439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f49440f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List<Q> f49441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ListPreferenceFragment f49442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6996r0 f49443c;

        public a(ListPreferenceFragment listPreferenceFragment, List list, InterfaceC6996r0 interfaceC6996r0) {
            this.f49441a = list;
            this.f49442b = listPreferenceFragment;
            this.f49443c = interfaceC6996r0;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i iVarB = C1565w.b(O0.i.a.f14365a, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35659q, ((p036bc.f) interfaceC6988n2.y(Rb.n.f17011f)).f35684i);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC = O0.h.c(iVarB, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                int i10 = ListPreferenceFragment.f49434g;
                InterfaceC6996r0 interfaceC6996r0 = this.f49443c;
                Integer numValueOf = Integer.valueOf(interfaceC6996r0.p());
                interfaceC6988n2.P(2037237075);
                ListPreferenceFragment listPreferenceFragment = this.f49442b;
                boolean zC = interfaceC6988n2.C(listPreferenceFragment) | interfaceC6988n2.O(interfaceC6996r0);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C0964g(listPreferenceFragment, 4, interfaceC6996r0);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                C2315x2.a(this.f49441a, numValueOf, (p308oi.l) objA, interfaceC6988n2, 0);
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f49444a;

        public b(String str) {
            this.f49444a = str;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                X xD = ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35716t.d(interfaceC6988n2);
                long j10 = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35614A;
                S5.b(this.f49444a, O0.j(O0.i.a.f14365a, M.f(interfaceC6988n2, R.dimen.default_padding), M.f(interfaceC6988n2, R.dimen.padding_8), M.f(interfaceC6988n2, R.dimen.default_padding), 0.0f, 8), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 0, 0, 131064);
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
            return ListPreferenceFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f49446a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(c cVar) {
            super(0);
            this.f49446a = cVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f49446a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49447a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f49447a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f49447a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49448a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f49448a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f49448a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f49450b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p020ai.k kVar) {
            super(0);
            this.f49450b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f49450b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = ListPreferenceFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public ListPreferenceFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new d(new c()));
        this.f49435a = a0.a(this, kotlin.jvm.internal.G.f62970a.b(SettingsViewModel.class), new e(kVarA), new f(kVarA), new g(kVarA));
        this.f49438d = p042bi.x.f36258a;
        this.f49439e = "";
    }

    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-960531120);
        Object[] objArr = new Object[0];
        interfaceC6988n.P(966715438);
        boolean zC = interfaceC6988n.C(this);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (zC || objA == obj) {
            objA = new C3659q(this, 1);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        final InterfaceC6996r0 interfaceC6996r0 = (InterfaceC6996r0) L0.d.d(objArr, (p308oi.a) objA, interfaceC6988n, 0);
        C5525w c5525wM = Gj.f.m(interfaceC6988n);
        final List<Q> list = this.f49438d;
        interfaceC6988n.P(966721896);
        if (list != null) {
            L lA = O.a(0, interfaceC6988n, 3);
            O0.i iVarK = Gj.f.k(O0.i.a.f14365a, c5525wM, 0.0f, 6);
            C2298v.f20504a.getClass();
            T0 t0J = O2.j.j(C2298v.e(false, 0.0f, interfaceC6988n, BR.showDescription, 3), O0.a(((p036bc.l) interfaceC6988n.y(Rb.n.f17008c)).f35817b, 2), interfaceC6988n);
            interfaceC6988n.P(1994358823);
            boolean zC2 = interfaceC6988n.C(list) | interfaceC6988n.O(interfaceC6996r0) | interfaceC6988n.C(this);
            Object objA2 = interfaceC6988n.A();
            if (zC2 || objA2 == obj) {
                objA2 = new p308oi.l() { // from class: com.apple.android.music.settings2.fragment.B
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        U.E LazyColumn = (U.E) obj2;
                        int i11 = ListPreferenceFragment.f49434g;
                        kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                        ListPreferenceFragment listPreferenceFragment = this.f49333a;
                        U.E.f(LazyColumn, null, new H0.h(578445878, new ListPreferenceFragment.a(listPreferenceFragment, list, interfaceC6996r0), true), 3);
                        String str = listPreferenceFragment.f49440f;
                        if (str != null) {
                            U.E.f(LazyColumn, null, new H0.h(-272982762, new ListPreferenceFragment.b(str), true), 3);
                        }
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n.t(objA2);
            }
            interfaceC6988n.J();
            C2403c.a(iVarK, lA, t0J, null, null, null, false, null, (p308oi.l) objA2, interfaceC6988n, 0, 504);
            Unit unit = Unit.f62964a;
        }
        interfaceC6988n.J();
        p506z0.F.a(Rb.n.f17007b.b(c5525wM), u.f49577a, interfaceC6988n, 56);
        interfaceC6988n.J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        Parcelable[] parcelableArray;
        super.onCreate(bundle);
        this.f49436b = requireArguments().getInt("default_value", 0);
        this.f49437c = requireArguments().getInt("selected_value", this.f49436b);
        String string = requireArguments().getString("preference_key", "");
        this.f49439e = string;
        if (string.length() <= 0) {
            throw new IllegalArgumentException("ListPreferenceFragment requires ARG_PREFERENCE_KEY in its arguments bundle");
        }
        Bundle bundleRequireArguments = requireArguments();
        kotlin.jvm.internal.l.f(bundleRequireArguments, "requireArguments(...)");
        C5461o c5461o = ExtensionsKt.f51081a;
        if (Build.VERSION.SDK_INT >= 33) {
            parcelableArray = (Parcelable[]) bundleRequireArguments.getParcelableArray("entries", Q.class);
        } else {
            parcelableArray = bundleRequireArguments.getParcelableArray("entries");
            if (parcelableArray == null) {
                parcelableArray = null;
            }
        }
        Q[] qArr = (Q[]) parcelableArray;
        this.f49438d = qArr != null ? p042bi.n.m0(qArr) : null;
        this.f49440f = requireArguments().getString("preference_description", null);
    }
}
