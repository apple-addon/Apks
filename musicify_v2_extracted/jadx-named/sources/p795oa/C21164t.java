package p795oa;

import android.net.Uri;
import android.os.Bundle;
import bi.C10076o;
import bi.C10077p;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p389Sb.C6000Z3;
import p418U.InterfaceC6518d;
import p449Vb.C7097G;
import p568bc.C9927l;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: oa.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21164t implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ EditorialElement f68896a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i f68897b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List<Link> f68898c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f68899d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> f68900e;

    /* JADX WARN: Multi-variable type inference failed */
    public C21164t(EditorialElement editorialElement, InterfaceC4280i interfaceC4280i, List<Link> list, int i10, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> interfaceC21238q) {
        this.f68896a = editorialElement;
        this.f68897b = interfaceC4280i;
        this.f68898c = list;
        this.f68899d = i10;
        this.f68900e = interfaceC21238q;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2;
        final String str;
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n3 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n3.mo31820j()) {
            interfaceC25604n3.mo31803I();
        } else {
            String title = this.f68896a.getTitle();
            interfaceC25604n3.mo31810P(2019270189);
            if (title != null) {
                interfaceC25604n2 = interfaceC25604n3;
                C6000Z3.m8386a(this.f68897b, title, null, false, null, interfaceC25604n2, 24576, 44);
            } else {
                interfaceC25604n2 = interfaceC25604n3;
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 0.0f, 0.0f, 14);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8152j, interfaceC25604n2);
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
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            interfaceC25604n2.mo31810P(-1934544313);
            final List<Link> list = this.f68898c;
            final int i10 = 0;
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                Link link = (Link) obj;
                String strValueOf = String.valueOf(link.getLabel());
                String url = link.getUrl();
                Uri uri = url != null ? Uri.parse(url) : null;
                String queryParameter = uri != null ? uri.getQueryParameter("fcId") : null;
                boolean z10 = i10 > 0;
                interfaceC25604n2.mo31810P(447280369);
                final int i12 = this.f68899d;
                boolean zMo31815e = interfaceC25604n2.mo31815e(i12) | interfaceC25604n2.mo31809O(strValueOf) | interfaceC25604n2.mo31809O(queryParameter);
                final InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> interfaceC21238q = this.f68900e;
                boolean zMo31809O = zMo31815e | interfaceC25604n2.mo31809O(interfaceC21238q) | interfaceC25604n2.mo31815e(i10) | interfaceC25604n2.mo31797C(list);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    final String str2 = queryParameter;
                    str = strValueOf;
                    InterfaceC21222a interfaceC21222a = new InterfaceC21222a() { // from class: oa.s
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            Bundle bundle = new Bundle();
                            bundle.putInt("KEY_SHELF_INDEX", i12);
                            bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", ClickEvent.ClickTargetType.menuItem.ordinal());
                            bundle.putSerializable("key_action_detail_override", new Pair("MenuListItem", str));
                            bundle.putString("ARGS_METRICS_TARGET_ID", str2);
                            Integer numValueOf = Integer.valueOf(i10);
                            List list2 = list;
                            ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((Link) it.next()).toMediaEntity());
                            }
                            interfaceC21238q.invoke(numValueOf, arrayList, bundle);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(interfaceC21222a);
                    objMo31795A = interfaceC21222a;
                } else {
                    str = strValueOf;
                }
                InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A;
                interfaceC25604n2.mo31804J();
                InterfaceC25604n interfaceC25604n4 = interfaceC25604n2;
                C7097G.m9619a(null, str, z10, interfaceC21222a2, interfaceC25604n4, 0);
                interfaceC25604n2 = interfaceC25604n4;
                i10 = i11;
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31831u();
            C0953M.m1662c(C5589f1.m8195f(aVar, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36376h), interfaceC25604n2);
        }
        return Unit.f64582a;
    }
}
