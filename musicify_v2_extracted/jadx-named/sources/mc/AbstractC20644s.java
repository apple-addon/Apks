package mc;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11375Z;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.profiles.C14065N;
import com.apple.android.music.settings2.model.AbstractC15100b;
import com.apple.android.music.widget.WidgetConfigViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p032Ba.C0280C;
import p035Bd.C0354c;
import p089E1.C0953M;
import p116F7.C1319b;
import p118F9.C1365k;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2162x0;
import p195J3.C2448C;
import p212K.C3018i1;
import p212K.C3039p1;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5632u;
import p389Sb.C6101n;
import p389Sb.C6157v;
import p389Sb.C6164w;
import p438V0.C6997i0;
import p438V0.C7017y;
import p559b1.C9743d;
import p559b1.C9744e;
import p559b1.C9751l;
import p568bc.C9920e;
import p632f3.C18384b;
import p632f3.C18386d;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p797oc.C21180a;
import p797oc.C21181b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21454i1;
import p862s0.C23006b;
import p984z0.C25506A0;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;
import sc.C23159A;
import sc.C23176q;

/* JADX INFO: renamed from: mc.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0007\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"Lmc/s;", "Landroidx/fragment/app/o;", "<init>", "()V", "", "titleHeight", "previewHeight", "settingsHeight", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class AbstractC20644s extends ComponentCallbacksC9028o {

    /* JADX INFO: renamed from: a */
    public int f67070a;

    /* JADX INFO: renamed from: mc.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public a() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5589f1.m8194e(aVar, 1.0f), 0.0f, C21181b.f69008b, 1);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, interfaceC25604n2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar2);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(interfaceC20508a0M8225d, cVar, interfaceC25604n2);
                InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n2);
                Integer numValueOf = Integer.valueOf(iHashCode);
                InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(interfaceC25604n2, numValueOf, bVar);
                InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(interfaceC25604n2, c26255a);
                InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n2);
                InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C5589f1.m8209t(aVar, 0.0f, C21181b.f69006a, 1), 0.85f);
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8194e, interfaceC25604n2);
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar2);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n2);
                C1365k.m2301e(iHashCode2, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n2);
                AbstractC20644s.this.mo27209g1(interfaceC25604n2);
                interfaceC25604n2.mo31831u();
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: mc.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public b() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C9920e.m14195b(false, C1853i.m3073c(1291581481, true, new C20645t(AbstractC20644s.this), interfaceC25604n2), interfaceC25604n2, 48, 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: d1 */
    public final void m27206d1(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2098448445);
        if ((((c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.done);
            C7017y c7017y = new C7017y(C7017y.f23612i);
            c25613qMo31819i.mo31810P(251922382);
            boolean zMo31797C = c25613qMo31819i.mo31797C(this);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C2162x0(this, 11);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C0280C.d dVar = new C0280C.d(strM6520s, R.drawable.ic_checkmark_circle_fill, c7017y, null, (InterfaceC21222a) objMo31795A, 8);
            C0280C c0280c = C0280C.f970a;
            List<C0280C.d> listM568l = C0354c.m568l(dVar);
            C9743d c9743dM14050b = C23006b.f76893a;
            if (c9743dM14050b == null) {
                C9743d.a aVar = new C9743d.a("Filled.Close", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i11 = C9751l.f35502a;
                C6997i0 c6997i0 = new C6997i0(C7017y.f23605b);
                C9744e c9744e = new C9744e();
                c9744e.m14056f(19.0f, 6.41f);
                c9744e.m14054d(17.59f, 5.0f);
                c9744e.m14054d(12.0f, 10.59f);
                c9744e.m14054d(6.41f, 5.0f);
                c9744e.m14054d(5.0f, 6.41f);
                c9744e.m14054d(10.59f, 12.0f);
                c9744e.m14054d(5.0f, 17.59f);
                c9744e.m14054d(6.41f, 19.0f);
                c9744e.m14054d(12.0f, 13.41f);
                c9744e.m14054d(17.59f, 19.0f);
                c9744e.m14054d(19.0f, 17.59f);
                c9744e.m14054d(13.41f, 12.0f);
                c9744e.m14051a();
                C9743d.a.m14049a(aVar, c9744e.f35392a, c6997i0);
                c9743dM14050b = aVar.m14050b();
                C23006b.f76893a = c9743dM14050b;
            }
            c25613qMo31819i.mo31810P(251928685);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(this);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C1319b(this, 8);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            c0280c.m527a(listM568l, null, c9743dM14050b, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 24576, 2);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10) { // from class: mc.q
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    this.f67062a.m27206d1((InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e1 */
    public final void m27207e1(InterfaceC25604n interfaceC25604n, int i10) {
        AbstractC20644s abstractC20644s;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1252006601);
        if ((((c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            abstractC20644s = this;
        } else {
            C3039p1 c3039p1M4849b = C3018i1.m4849b(c25613qMo31819i);
            C6157v.f20766a.getClass();
            float fM1665f = C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding) + C6157v.m8444d(0.0f, c25613qMo31819i, 48, 1).f18914e;
            C5559T0 c5559t0M8445e = C6157v.m8445e(false, 0.0f, c25613qMo31819i, C13449BR.showMoreOptionsButton, 2);
            c25613qMo31819i.mo31810P(-957503548);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C25506A0(0);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25617r0 interfaceC25617r0 = (InterfaceC25617r0) objMo31795A;
            Object objM3855d = C2448C.m3855d(-957501532, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = new C25506A0(0);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            InterfaceC25617r0 interfaceC25617r1 = (InterfaceC25617r0) objM3855d;
            Object objM3855d2 = C2448C.m3855d(-957499484, c25613qMo31819i, false);
            if (objM3855d2 == c26305a) {
                objM3855d2 = new C25506A0(0);
                c25613qMo31819i.mo31830t(objM3855d2);
            }
            c25613qMo31819i.m31917Y(false);
            abstractC20644s = this;
            C5632u.m8234a(C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f), null, C1853i.m3073c(1033619763, true, new C20643r(c5559t0M8445e.f18912c, c3039p1M4849b, interfaceC25617r0, (InterfaceC25617r0) objM3855d2, interfaceC25617r1, abstractC20644s, fM1665f), c25613qMo31819i), c25613qMo31819i, 3078, 6);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6101n(i10, 2, abstractC20644s);
        }
    }

    /* JADX INFO: renamed from: f1 */
    public final void m27208f1(InterfaceC25604n interfaceC25604n, int i10) {
        int i11 = 4;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(916830735);
        if ((((c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (!mo27211i1().getPreviewReady()) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new C14065N(this, i10);
                    return;
                }
                return;
            }
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            boolean useDeviceTheme = mo27211i1().getUseDeviceTheme();
            boolean zM492m = C0236h.m492m(c25613qMo31819i);
            c25613qMo31819i.mo31810P(-392408103);
            boolean zMo31813c = c25613qMo31819i.mo31813c(zM492m) | c25613qMo31819i.mo31813c(useDeviceTheme);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31813c || objMo31795A == InterfaceC25604n.a.f87992a) {
                C23176q c23176q = C23176q.f77375f;
                C19981l.m26525g(context, "context");
                if (useDeviceTheme) {
                    C18386d c18386d = C18386d.f59413B;
                    long jMo24551a = c18386d.f59389e.mo24551a(context);
                    objMo31795A = new C23176q(c18386d.f59404t.mo24551a(context), jMo24551a, c18386d.f59402r.mo24551a(context), new C7017y(c18386d.f59384A.mo24551a(context)), new C7017y(jMo24551a));
                } else {
                    C18384b c18384b = C21180a.f68978a;
                    objMo31795A = new C23176q(c18384b.f59404t.mo24551a(context), c18384b.f59389e.mo24551a(context), c18384b.f59402r.mo24551a(context), null, null);
                }
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C23159A.m29471a((C23176q) objMo31795A, C1853i.m3073c(661415836, true, new a(), c25613qMo31819i), c25613qMo31819i, 48);
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new C11375Z(i10, i11, this);
        }
    }

    /* JADX INFO: renamed from: g1 */
    public abstract void mo27209g1(InterfaceC25604n interfaceC25604n);

    /* JADX INFO: renamed from: h1 */
    public ArrayList mo27210h1(InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(1361568022);
        ArrayList arrayListM27212j1 = m27212j1(interfaceC25604n);
        interfaceC25604n.mo31804J();
        return arrayListM27212j1;
    }

    /* JADX INFO: renamed from: i1 */
    public abstract WidgetConfigViewModel mo27211i1();

    /* JADX INFO: renamed from: j1 */
    public final ArrayList m27212j1(InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(-1378346879);
        ArrayList arrayList = new ArrayList();
        boolean useDeviceTheme = mo27211i1().getUseDeviceTheme();
        String strM6520s = C4303q.m6520s(interfaceC25604n, R.string.appwidget_config_theme_preference_title);
        String strM6520s2 = C4303q.m6520s(interfaceC25604n, R.string.appwidget_config_theme_preference_subtitle);
        interfaceC25604n.mo31810P(1661185834);
        boolean zMo31797C = interfaceC25604n.mo31797C(this);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C6164w(this, 4);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        arrayList.add(new AbstractC15100b.b.e(useDeviceTheme, strM6520s, strM6520s2, false, (InterfaceC21233l) objMo31795A, 8));
        interfaceC25604n.mo31804J();
        return arrayList;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        int i10 = arguments != null ? arguments.getInt("appWidgetId") : 0;
        this.f67070a = i10;
        if (i10 == 0) {
            ActivityC9033t activity = getActivity();
            if (activity != null) {
                activity.setResult(0);
            }
            ActivityC9033t activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 6, 0);
        composeView.setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
        composeView.setContent(new C1852h(780339863, new b(), true));
        return composeView;
    }
}
