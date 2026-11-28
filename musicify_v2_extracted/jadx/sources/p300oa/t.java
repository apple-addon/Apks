package p300oa;

import E1.M;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import Rb.n;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.O0;
import Sb.Z3;
import U.InterfaceC2404d;
import Vb.G;
import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.o;
import p042bi.p;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class t implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditorialElement f67221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f67222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<Link> f67223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f67224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q<Integer, List<? extends MediaEntity>, Bundle, Unit> f67225e;

    /* JADX WARN: Multi-variable type inference failed */
    public t(EditorialElement editorialElement, i iVar, List<Link> list, int i10, q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> qVar) {
        this.f67221a = editorialElement;
        this.f67222b = iVar;
        this.f67223c = list;
        this.f67224d = i10;
        this.f67225e = qVar;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2;
        final String str;
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n3 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n3.j()) {
            interfaceC6988n3.I();
        } else {
            String title = this.f67221a.getTitle();
            interfaceC6988n3.P(2019270189);
            if (title != null) {
                interfaceC6988n2 = interfaceC6988n3;
                Z3.a(this.f67222b, title, null, false, null, interfaceC6988n2, 24576, 44);
            } else {
                interfaceC6988n2 = interfaceC6988n3;
            }
            interfaceC6988n2.J();
            i.a aVar = i.a.f14365a;
            i iVarJ = O0.j(aVar, ((p036bc.l) interfaceC6988n2.y(n.f17008c)).f35817b, 0.0f, 0.0f, 0.0f, 14);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = h.c(iVarJ, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            interfaceC6988n2.P(-1934544313);
            final List<Link> list = this.f67223c;
            final int i10 = 0;
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    o.z();
                    throw null;
                }
                Link link = (Link) obj;
                String strValueOf = String.valueOf(link.getLabel());
                String url = link.getUrl();
                Uri uri = url != null ? Uri.parse(url) : null;
                String queryParameter = uri != null ? uri.getQueryParameter("fcId") : null;
                boolean z10 = i10 > 0;
                interfaceC6988n2.P(447280369);
                final int i12 = this.f67224d;
                boolean zE = interfaceC6988n2.e(i12) | interfaceC6988n2.O(strValueOf) | interfaceC6988n2.O(queryParameter);
                final q<Integer, List<? extends MediaEntity>, Bundle, Unit> qVar = this.f67225e;
                boolean zO = zE | interfaceC6988n2.O(qVar) | interfaceC6988n2.e(i10) | interfaceC6988n2.C(list);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    final String str2 = queryParameter;
                    str = strValueOf;
                    a aVar3 = new a() { // from class: oa.s
                        @Override // p308oi.a
                        public final Object invoke() {
                            Bundle bundle = new Bundle();
                            bundle.putInt("KEY_SHELF_INDEX", i12);
                            bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", ClickEvent.ClickTargetType.menuItem.ordinal());
                            bundle.putSerializable("key_action_detail_override", new Pair("MenuListItem", str));
                            bundle.putString("ARGS_METRICS_TARGET_ID", str2);
                            Integer numValueOf = Integer.valueOf(i10);
                            List list2 = list;
                            ArrayList arrayList = new ArrayList(p.A(list2, 10));
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((Link) it.next()).toMediaEntity());
                            }
                            qVar.invoke(numValueOf, arrayList, bundle);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(aVar3);
                    objA = aVar3;
                } else {
                    str = strValueOf;
                }
                a aVar4 = (a) objA;
                interfaceC6988n2.J();
                InterfaceC6988n interfaceC6988n4 = interfaceC6988n2;
                G.a(null, str, z10, aVar4, interfaceC6988n4, 0);
                interfaceC6988n2 = interfaceC6988n4;
                i10 = i11;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.u();
            M.c(C2062f1.f(aVar, ((p036bc.l) interfaceC6988n2.y(n.f17008c)).f35823h), interfaceC6988n2);
        }
        return Unit.f62964a;
    }
}
