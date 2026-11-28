package com.apple.android.music.settings2.fragment;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10075n;
import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.library2.C12867q;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.settings2.model.SettingsViewModel;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p032Ba.C0315g;
import p089E1.C0953M;
import p149Gj.C1715f;
import p151H0.C1852h;
import p212K.C3058w;
import p234L0.C3411d;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p296O2.C4315j;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5605l;
import p388Sa.C5780Q;
import p389Sb.C6157v;
import p389Sb.C6174x2;
import p418U.C6509L;
import p418U.C6512O;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p418U.InterfaceC6518d;
import p508Yb.AbstractC7972f;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p568bc.C9927l;
import p757m1.C20535o;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p865s3.AbstractC23015a;
import p920w0.C23995S5;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;
import p985z1.C25665X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;", "LYb/f;", "<init>", "()V", "", "valueSelected", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ListPreferenceFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f50804g = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f50805a;

    /* JADX INFO: renamed from: b */
    public int f50806b;

    /* JADX INFO: renamed from: c */
    public int f50807c;

    /* JADX INFO: renamed from: d */
    public List<C5780Q> f50808d;

    /* JADX INFO: renamed from: e */
    public String f50809e;

    /* JADX INFO: renamed from: f */
    public String f50810f;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.ListPreferenceFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14903a implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List<C5780Q> f50811a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ListPreferenceFragment f50812b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25617r0 f50813c;

        public C14903a(ListPreferenceFragment listPreferenceFragment, List list, InterfaceC25617r0 interfaceC25617r0) {
            this.f50811a = list;
            this.f50812b = listPreferenceFragment;
            this.f50813c = interfaceC25617r0;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(InterfaceC4280i.a.f14547a, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36207q, ((C9921f) interfaceC25604n2.mo31835y(C5068n.f17227f)).f36233i);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4886b, interfaceC25604n2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                int i10 = ListPreferenceFragment.f50804g;
                InterfaceC25617r0 interfaceC25617r0 = this.f50813c;
                Integer numValueOf = Integer.valueOf(interfaceC25617r0.mo31950p());
                interfaceC25604n2.mo31810P(2037237075);
                ListPreferenceFragment listPreferenceFragment = this.f50812b;
                boolean zMo31797C = interfaceC25604n2.mo31797C(listPreferenceFragment) | interfaceC25604n2.mo31809O(interfaceC25617r0);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C0315g(listPreferenceFragment, 4, interfaceC25617r0);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C6174x2.m8451a(this.f50811a, numValueOf, (InterfaceC21233l) objMo31795A, interfaceC25604n2, 0);
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.ListPreferenceFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14904b implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f50814a;

        public C14904b(String str) {
            this.f50814a = str;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36266t.m24823d(interfaceC25604n2);
                long j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36161A;
                C23995S5.m30325b(this.f50814a, C5550O0.m8152j(InterfaceC4280i.a.f14547a, C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding), C0953M.m1665f(interfaceC25604n2, R.dimen.padding_8), C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding), 0.0f, 8), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, interfaceC25604n2, 0, 0, 131064);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.ListPreferenceFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14905c extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14905c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ListPreferenceFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.ListPreferenceFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14906d extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14905c f50816a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14906d(C14905c c14905c) {
            super(0);
            this.f50816a = c14905c;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50816a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.ListPreferenceFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14907e extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50817a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14907e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50817a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50817a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.ListPreferenceFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14908f extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50818a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14908f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50818a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50818a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.ListPreferenceFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14909g extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f50820b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14909g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50820b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50820b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = ListPreferenceFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public ListPreferenceFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14906d(new C14905c()));
        this.f50805a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(SettingsViewModel.class), new C14907e(interfaceC8534kM11030a), new C14908f(interfaceC8534kM11030a), new C14909g(interfaceC8534kM11030a));
        this.f50808d = C10085x.f36819a;
        this.f50809e = "";
    }

    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-960531120);
        Object[] objArr = new Object[0];
        interfaceC25604n.mo31810P(966715438);
        boolean zMo31797C = interfaceC25604n.mo31797C(this);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (zMo31797C || objMo31795A == obj) {
            objMo31795A = new C12867q(this, 1);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        final InterfaceC25617r0 interfaceC25617r0 = (InterfaceC25617r0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, interfaceC25604n, 0);
        C20704w c20704wM2927m = C1715f.m2927m(interfaceC25604n);
        final List<C5780Q> list = this.f50808d;
        interfaceC25604n.mo31810P(966721896);
        if (list != null) {
            C6509L c6509lM8762a = C6512O.m8762a(0, interfaceC25604n, 3);
            InterfaceC4280i interfaceC4280iM2925k = C1715f.m2925k(InterfaceC4280i.a.f14547a, c20704wM2927m, 0.0f, 6);
            C6157v.f20766a.getClass();
            C5559T0 c5559t0M6555j = C4315j.m6555j(C6157v.m8445e(false, 0.0f, interfaceC25604n, C13449BR.showDescription, 3), C5550O0.m8143a(((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36370b, 2), interfaceC25604n);
            interfaceC25604n.mo31810P(1994358823);
            boolean zMo31797C2 = interfaceC25604n.mo31797C(list) | interfaceC25604n.mo31809O(interfaceC25617r0) | interfaceC25604n.mo31797C(this);
            Object objMo31795A2 = interfaceC25604n.mo31795A();
            if (zMo31797C2 || objMo31795A2 == obj) {
                objMo31795A2 = new InterfaceC21233l() { // from class: com.apple.android.music.settings2.fragment.B
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) {
                        InterfaceC6502E LazyColumn = (InterfaceC6502E) obj2;
                        int i11 = ListPreferenceFragment.f50804g;
                        C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                        ListPreferenceFragment listPreferenceFragment = this.f50702a;
                        InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(578445878, new ListPreferenceFragment.C14903a(listPreferenceFragment, list, interfaceC25617r0), true), 3);
                        String str = listPreferenceFragment.f50810f;
                        if (str != null) {
                            InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(-272982762, new ListPreferenceFragment.C14904b(str), true), 3);
                        }
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A2);
            }
            interfaceC25604n.mo31804J();
            C6517c.m8768a(interfaceC4280iM2925k, c6509lM8762a, c5559t0M6555j, null, null, null, false, null, (InterfaceC21233l) objMo31795A2, interfaceC25604n, 0, 504);
            Unit unit = Unit.f64582a;
        }
        interfaceC25604n.mo31804J();
        C25520F.m31681a(C5068n.f17223b.mo31680b(c20704wM2927m), C14973u.f50948a, interfaceC25604n, 56);
        interfaceC25604n.mo31804J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        Parcelable[] parcelableArray;
        super.onCreate(bundle);
        this.f50806b = requireArguments().getInt("default_value", 0);
        this.f50807c = requireArguments().getInt("selected_value", this.f50806b);
        String string = requireArguments().getString("preference_key", "");
        this.f50809e = string;
        if (string.length() <= 0) {
            throw new IllegalArgumentException("ListPreferenceFragment requires ARG_PREFERENCE_KEY in its arguments bundle");
        }
        Bundle bundleRequireArguments = requireArguments();
        C19981l.m26524f(bundleRequireArguments, "requireArguments(...)");
        C20535o c20535o = ExtensionsKt.f52459a;
        if (Build.VERSION.SDK_INT >= 33) {
            parcelableArray = (Parcelable[]) bundleRequireArguments.getParcelableArray("entries", C5780Q.class);
        } else {
            parcelableArray = bundleRequireArguments.getParcelableArray("entries");
            if (parcelableArray == null) {
                parcelableArray = null;
            }
        }
        C5780Q[] c5780qArr = (C5780Q[]) parcelableArray;
        this.f50808d = c5780qArr != null ? C10075n.m14379m0(c5780qArr) : null;
        this.f50810f = requireArguments().getString("preference_description", null);
    }
}
