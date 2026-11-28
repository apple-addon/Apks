package mc;

import androidx.fragment.app.C9009a0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.library.fragments.C12724M;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13881s;
import com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p039Bh.C0404b;
import p089E1.C0953M;
import p212K.C3058w;
import p228Kf.C3300f;
import p294O0.InterfaceC4280i;
import p296O2.C4315j;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p388Sa.C5780Q;
import p389Sb.C6157v;
import p418U.C6509L;
import p418U.C6512O;
import p418U.C6517c;
import p418U.InterfaceC6518d;
import p438V0.C6981a0;
import p568bc.C9916a;
import p568bc.C9927l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21239r;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: mc.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lmc/J;", "Lmc/v;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C20613J extends AbstractC20647v {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f66898b = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f66899a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(RecommendationsWidgetConfigViewModel.class), new e(), new f(), new g());

    /* JADX INFO: renamed from: mc.J$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C5780Q f66900a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20613J f66901b;

        public a(C5780Q c5780q, C20613J c20613j) {
            this.f66900a = c5780q;
            this.f66901b = c20613j;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            Serializable serializable = this.f66900a.f19479a;
            String str = serializable instanceof String ? (String) serializable : null;
            if (str != null) {
                C20613J c20613j = this.f66901b;
                ((RecommendationsWidgetConfigViewModel) c20613j.f66899a.getValue()).selectDataSource(str);
                c20613j.m27213d1();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: mc.J$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21233l<Integer, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12724M f66902a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List f66903b;

        public b(C12724M c12724m, List list) {
            this.f66902a = c12724m;
            this.f66903b = list;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Integer num) {
            int iIntValue = num.intValue();
            return this.f66902a.invoke(Integer.valueOf(iIntValue), this.f66903b.get(iIntValue));
        }
    }

    /* JADX INFO: renamed from: mc.J$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21233l<Integer, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f66904a;

        public c(List list) {
            this.f66904a = list;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Integer num) {
            this.f66904a.get(num.intValue());
            return null;
        }
    }

    /* JADX INFO: renamed from: mc.J$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f66905a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List f66906b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C20613J f66907c;

        public d(List list, List list2, C20613J c20613j) {
            this.f66905a = list;
            this.f66906b = list2;
            this.f66907c = c20613j;
        }

        @Override // p803oi.InterfaceC21239r
        public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
            int i10;
            InterfaceC6518d interfaceC6518d2 = interfaceC6518d;
            int iIntValue = num.intValue();
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue2 = num2.intValue();
            if ((iIntValue2 & 6) == 0) {
                i10 = (interfaceC25604n2.mo31809O(interfaceC6518d2) ? 4 : 2) | iIntValue2;
            } else {
                i10 = iIntValue2;
            }
            if ((iIntValue2 & 48) == 0) {
                i10 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
            }
            if (interfaceC25604n2.mo31829s(i10 & 1, (i10 & C13449BR.forceLyricsButtonEnabled) != 146)) {
                C5780Q c5780q = (C5780Q) this.f66905a.get(iIntValue);
                interfaceC25604n2.mo31810P(1126289654);
                boolean z10 = iIntValue == C10076o.m14389s(this.f66906b);
                String str = c5780q.f19480b;
                C20613J c20613j = this.f66907c;
                boolean zM26521c = C19981l.m26521c(c5780q.f19479a, ((RecommendationsWidgetConfigViewModel) c20613j.f66899a.getValue()).getDataSourceId());
                interfaceC25604n2.mo31810P(867622774);
                boolean zMo31797C = interfaceC25604n2.mo31797C(c5780q) | interfaceC25604n2.mo31797C(c20613j);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new a(c5780q, c20613j);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
                interfaceC25604n2.mo31804J();
                C20615L.m27170c(0, C3058w.m4886b(C3300f.m5179f(InterfaceC4280i.a.f14547a, C20615L.m27171d(iIntValue == 0, z10, interfaceC25604n2)), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36207q, C6981a0.f23513a), str, interfaceC21222a, interfaceC25604n2, zM26521c);
                interfaceC25604n2.mo31810P(867638330);
                if (!z10) {
                    C20615L.m27168a(interfaceC25604n2, 0);
                }
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: mc.J$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return C20613J.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: mc.J$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return C20613J.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: mc.J$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = C20613J.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // mc.AbstractC20647v
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(2069367475);
        List<C5780Q> dataSourceOptions = ((RecommendationsWidgetConfigViewModel) this.f66899a.getValue()).getDataSourceOptions();
        C6509L c6509lM8762a = C6512O.m8762a(0, interfaceC25604n, 3);
        InterfaceC4280i interfaceC4280iM726g = C0404b.m726g(InterfaceC4280i.a.f14547a);
        C6157v c6157v = C6157v.f20766a;
        float fM1665f = C0953M.m1665f(interfaceC25604n, R.dimen.default_padding);
        c6157v.getClass();
        C5559T0 c5559t0M6555j = C4315j.m6555j(C6157v.m8445e(false, fM1665f, interfaceC25604n, C13449BR.showMoreOptionsButton, 0), C5550O0.m8143a(((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36370b, 2), interfaceC25604n);
        interfaceC25604n.mo31810P(664194323);
        boolean zMo31797C = interfaceC25604n.mo31797C(dataSourceOptions) | interfaceC25604n.mo31797C(this);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C13881s(dataSourceOptions, 2, this);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C6517c.m8768a(interfaceC4280iM726g, c6509lM8762a, c5559t0M6555j, null, null, null, false, null, (InterfaceC21233l) objMo31795A, interfaceC25604n, 6, 504);
        interfaceC25604n.mo31804J();
    }
}
