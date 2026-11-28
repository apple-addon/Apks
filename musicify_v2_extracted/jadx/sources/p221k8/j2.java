package p221k8;

import G5.k;
import O0.c;
import O0.e;
import O0.h;
import O0.i;
import Rb.n;
import S.C2057e;
import S.C2058e0;
import S.C2099x;
import S.C2103z;
import S.T0;
import U.C2403c;
import U.InterfaceC2404d;
import U.L;
import U.O;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.DataProvider;
import com.apple.android.music.mediaapi.models.Ticket;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.List;
import kotlin.Unit;
import p036bc.g;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.q;
import p308oi.r;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j2 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List<Ticket> f62396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l<Ticket, Unit> f62397b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<Ticket> list, l<? super Ticket, Unit> lVar) {
            this.f62396a = list;
            this.f62397b = lVar;
        }

        @Override // p308oi.r
        public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
            InterfaceC2404d items = interfaceC2404d;
            int iIntValue = num.intValue();
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue2 = num2.intValue();
            kotlin.jvm.internal.l.g(items, "$this$items");
            if ((iIntValue2 & 48) == 0) {
                iIntValue2 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
            }
            if ((iIntValue2 & BR.footerAction) == 144 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                Ticket ticket = this.f62396a.get(iIntValue);
                String vendor = ticket.getVendor();
                if (vendor != null) {
                    interfaceC6988n2.P(-1135092559);
                    l<Ticket, Unit> lVar = this.f62397b;
                    boolean zO = interfaceC6988n2.O(lVar) | interfaceC6988n2.C(ticket);
                    Object objA = interfaceC6988n2.A();
                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                        objA = new k(lVar, 6, ticket);
                        interfaceC6988n2.t(objA);
                    }
                    interfaceC6988n2.J();
                    f2.a(null, vendor, (p308oi.a) objA, interfaceC6988n2, 0);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ DataProvider f62398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l<String, Unit> f62399b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(DataProvider dataProvider, l<? super String, Unit> lVar) {
            this.f62398a = dataProvider;
            this.f62399b = lVar;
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
                DataProvider dataProvider = this.f62398a;
                String name = dataProvider != null ? dataProvider.getName() : null;
                String url = dataProvider != null ? dataProvider.getUrl() : null;
                if (name != null && url != null) {
                    m2.a(null, name, url, this.f62399b, interfaceC6988n2, 0, 1);
                }
            }
            return Unit.f62964a;
        }
    }

    public static final void a(final List<Ticket> tickets, final DataProvider dataProvider, final l<? super Ticket, Unit> onTicketClicked, final l<? super String, Unit> onVendorFootnoteClicked, InterfaceC6988n interfaceC6988n, int i10) {
        kotlin.jvm.internal.l.g(tickets, "tickets");
        kotlin.jvm.internal.l.g(onTicketClicked, "onTicketClicked");
        kotlin.jvm.internal.l.g(onVendorFootnoteClicked, "onVendorFootnoteClicked");
        C6994q c6994qI = interfaceC6988n.i(547845591);
        int i11 = i10 | (c6994qI.C(tickets) ? 4 : 2) | (c6994qI.C(dataProvider) ? 32 : 16) | (c6994qI.C(onTicketClicked) ? 256 : 128) | (c6994qI.C(onVendorFootnoteClicked) ? 2048 : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i.a aVar = i.a.f14365a;
            i iVarB = ExtensionsKt.b(aVar, "ticket_modal_bottom_sheet", c6994qI);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            e.a aVar3 = c.a.f14351n;
            S5.b(O1.q.s(c6994qI, R.string.get_tickets), new C2058e0(aVar3), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).f35710n.d(c6994qI), c6994qI, 0, 0, 131068);
            c6994qI = c6994qI;
            i iVarB2 = ExtensionsKt.b(aVar, "ticket_modal_ticket_list", c6994qI);
            L lA = O.a(0, c6994qI, 3);
            float f10 = k2.f62415c;
            T0 t9 = new T0(f10, k2.f62413a, f10, k2.f62414b);
            C2057e.j jVarG = C2057e.g(k2.f62416d);
            c6994qI.P(1636353032);
            boolean zC = ((i11 & 7168) == 2048) | c6994qI.C(tickets) | ((i11 & 896) == 256) | c6994qI.C(dataProvider);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new l() { // from class: k8.h2
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        U.E LazyColumn = (U.E) obj;
                        kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                        List list = tickets;
                        U.E.d(LazyColumn, list.size(), null, new H0.h(-890574741, new j2.a(list, onTicketClicked), true), 6);
                        U.E.f(LazyColumn, null, new H0.h(3761250, new j2.b(dataProvider, onVendorFootnoteClicked), true), 3);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C2403c.a(iVarB2, lA, t9, jVarG, aVar3, null, false, null, (l) objA, c6994qI, 221184, BR.useBigFont);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new i2(tickets, dataProvider, onTicketClicked, onVendorFootnoteClicked, i10, 0);
        }
    }
}
