package p263mc;

import K.C1565w;
import O0.i;
import O2.j;
import Rb.n;
import S.O0;
import S.T0;
import Sa.Q;
import Sb.C2298v;
import U.C2403c;
import U.InterfaceC2404d;
import U.L;
import U.O;
import androidx.fragment.app.a0;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.R;
import com.apple.android.music.library.fragments.M;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.C3964s;
import com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p042bi.o;
import p308oi.l;
import p308oi.r;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lmc/J;", "Lmc/v;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class J extends AbstractC5502v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f65246b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f65247a = a0.a(this, G.f62970a.b(RecommendationsWidgetConfigViewModel.class), new e(), new f(), new g());

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Q f65248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ J f65249b;

        public a(Q q2, J j10) {
            this.f65248a = q2;
            this.f65249b = j10;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            Serializable serializable = this.f65248a.f19232a;
            String str = serializable instanceof String ? (String) serializable : null;
            if (str != null) {
                J j10 = this.f65249b;
                ((RecommendationsWidgetConfigViewModel) j10.f65247a.getValue()).selectDataSource(str);
                j10.d1();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ M f65250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f65251b;

        public b(M m10, List list) {
            this.f65250a = m10;
            this.f65251b = list;
        }

        @Override // p308oi.l
        public final Object invoke(Integer num) {
            int iIntValue = num.intValue();
            return this.f65250a.invoke(Integer.valueOf(iIntValue), this.f65251b.get(iIntValue));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f65252a;

        public c(List list) {
            this.f65252a = list;
        }

        @Override // p308oi.l
        public final Object invoke(Integer num) {
            this.f65252a.get(num.intValue());
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f65253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f65254b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ J f65255c;

        public d(List list, List list2, J j10) {
            this.f65253a = list;
            this.f65254b = list2;
            this.f65255c = j10;
        }

        @Override // p308oi.r
        public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
            int i10;
            InterfaceC2404d interfaceC2404d2 = interfaceC2404d;
            int iIntValue = num.intValue();
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue2 = num2.intValue();
            if ((iIntValue2 & 6) == 0) {
                i10 = (interfaceC6988n2.O(interfaceC2404d2) ? 4 : 2) | iIntValue2;
            } else {
                i10 = iIntValue2;
            }
            if ((iIntValue2 & 48) == 0) {
                i10 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
            }
            if (interfaceC6988n2.s(i10 & 1, (i10 & BR.forceLyricsButtonEnabled) != 146)) {
                Q q2 = (Q) this.f65253a.get(iIntValue);
                interfaceC6988n2.P(1126289654);
                boolean z10 = iIntValue == o.s(this.f65254b);
                String str = q2.f19233b;
                J j10 = this.f65255c;
                boolean zC = kotlin.jvm.internal.l.c(q2.f19232a, ((RecommendationsWidgetConfigViewModel) j10.f65247a.getValue()).getDataSourceId());
                interfaceC6988n2.P(867622774);
                boolean zC2 = interfaceC6988n2.C(q2) | interfaceC6988n2.C(j10);
                Object objA = interfaceC6988n2.A();
                if (zC2 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new a(q2, j10);
                    interfaceC6988n2.t(objA);
                }
                p308oi.a aVar = (p308oi.a) objA;
                interfaceC6988n2.J();
                L.c(0, C1565w.b(Kf.f.f(i.a.f14365a, L.d(iIntValue == 0, z10, interfaceC6988n2)), ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35659q, V0.a0.f23213a), str, aVar, interfaceC6988n2, zC);
                interfaceC6988n2.P(867638330);
                if (!z10) {
                    L.a(interfaceC6988n2, 0);
                }
                interfaceC6988n2.J();
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return J.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return J.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = J.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // p263mc.AbstractC5502v
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(2069367475);
        List<Q> dataSourceOptions = ((RecommendationsWidgetConfigViewModel) this.f65247a.getValue()).getDataSourceOptions();
        L lA = O.a(0, interfaceC6988n, 3);
        i iVarG = Bh.b.g(i.a.f14365a);
        C2298v c2298v = C2298v.f20504a;
        float f10 = E1.M.f(interfaceC6988n, R.dimen.default_padding);
        c2298v.getClass();
        T0 t0J = j.j(C2298v.e(false, f10, interfaceC6988n, BR.showMoreOptionsButton, 0), O0.a(((p036bc.l) interfaceC6988n.y(n.f17008c)).f35817b, 2), interfaceC6988n);
        interfaceC6988n.P(664194323);
        boolean zC = interfaceC6988n.C(dataSourceOptions) | interfaceC6988n.C(this);
        Object objA = interfaceC6988n.A();
        if (zC || objA == InterfaceC6988n.a.f86081a) {
            objA = new C3964s(dataSourceOptions, 2, this);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        C2403c.a(iVarG, lA, t0J, null, null, null, false, null, (l) objA, interfaceC6988n, 6, 504);
        interfaceC6988n.J();
    }
}
