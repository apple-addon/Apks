package p731k8;

import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.DataProvider;
import com.apple.android.music.mediaapi.models.Ticket;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p135G5.C1555k;
import p151H0.C1852h;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5559T0;
import p377S.C5584e;
import p377S.C5585e0;
import p377S.C5641x;
import p377S.C5647z;
import p418U.C6509L;
import p418U.C6512O;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p418U.InterfaceC6518d;
import p568bc.C9922g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.j2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19808j2 {

    /* JADX INFO: renamed from: k8.j2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List<Ticket> f64010a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21233l<Ticket, Unit> f64011b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<Ticket> list, InterfaceC21233l<? super Ticket, Unit> interfaceC21233l) {
            this.f64010a = list;
            this.f64011b = interfaceC21233l;
        }

        @Override // p803oi.InterfaceC21239r
        public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
            InterfaceC6518d items = interfaceC6518d;
            int iIntValue = num.intValue();
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue2 = num2.intValue();
            C19981l.m26525g(items, "$this$items");
            if ((iIntValue2 & 48) == 0) {
                iIntValue2 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
            }
            if ((iIntValue2 & C13449BR.footerAction) == 144 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                Ticket ticket = this.f64010a.get(iIntValue);
                String vendor = ticket.getVendor();
                if (vendor != null) {
                    interfaceC25604n2.mo31810P(-1135092559);
                    InterfaceC21233l<Ticket, Unit> interfaceC21233l = this.f64011b;
                    boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31797C(ticket);
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new C1555k(interfaceC21233l, 6, ticket);
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    interfaceC25604n2.mo31804J();
                    C19792f2.m26306a(null, vendor, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: k8.j2$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ DataProvider f64012a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21233l<String, Unit> f64013b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(DataProvider dataProvider, InterfaceC21233l<? super String, Unit> interfaceC21233l) {
            this.f64012a = dataProvider;
            this.f64013b = interfaceC21233l;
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
                DataProvider dataProvider = this.f64012a;
                String name = dataProvider != null ? dataProvider.getName() : null;
                String url = dataProvider != null ? dataProvider.getUrl() : null;
                if (name != null && url != null) {
                    C19820m2.m26317a(null, name, url, this.f64013b, interfaceC25604n2, 0, 1);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m26312a(final List<Ticket> tickets, final DataProvider dataProvider, final InterfaceC21233l<? super Ticket, Unit> onTicketClicked, final InterfaceC21233l<? super String, Unit> onVendorFootnoteClicked, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(tickets, "tickets");
        C19981l.m26525g(onTicketClicked, "onTicketClicked");
        C19981l.m26525g(onVendorFootnoteClicked, "onVendorFootnoteClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(547845591);
        int i11 = i10 | (c25613qMo31819i.mo31797C(tickets) ? 4 : 2) | (c25613qMo31819i.mo31797C(dataProvider) ? 32 : 16) | (c25613qMo31819i.mo31797C(onTicketClicked) ? 256 : 128) | (c25613qMo31819i.mo31797C(onVendorFootnoteClicked) ? 2048 : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(aVar, "ticket_modal_bottom_sheet", c25613qMo31819i);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM19296b, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C4276e.a aVar3 = InterfaceC4274c.a.f14533n;
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, R.string.get_tickets), new C5585e0(aVar3), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36260n.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 131068);
            c25613qMo31819i = c25613qMo31819i;
            InterfaceC4280i interfaceC4280iM19296b2 = ExtensionsKt.m19296b(aVar, "ticket_modal_ticket_list", c25613qMo31819i);
            C6509L c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
            float f10 = C19812k2.f64029c;
            C5559T0 c5559t0 = new C5559T0(f10, C19812k2.f64027a, f10, C19812k2.f64028b);
            C5584e.j jVarM8186g = C5584e.m8186g(C19812k2.f64030d);
            c25613qMo31819i.mo31810P(1636353032);
            boolean zMo31797C = ((i11 & 7168) == 2048) | c25613qMo31819i.mo31797C(tickets) | ((i11 & 896) == 256) | c25613qMo31819i.mo31797C(dataProvider);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21233l() { // from class: k8.h2
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                        C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                        List list = tickets;
                        InterfaceC6502E.m8743d(LazyColumn, list.size(), null, new C1852h(-890574741, new C19808j2.a(list, onTicketClicked), true), 6);
                        InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(3761250, new C19808j2.b(dataProvider, onVendorFootnoteClicked), true), 3);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C6517c.m8768a(interfaceC4280iM19296b2, c6509lM8762a, c5559t0, jVarM8186g, aVar3, null, false, null, (InterfaceC21233l) objMo31795A, c25613qMo31819i, 221184, C13449BR.useBigFont);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C19804i2(tickets, dataProvider, onTicketClicked, onVendorFootnoteClicked, i10, 0);
        }
    }
}
