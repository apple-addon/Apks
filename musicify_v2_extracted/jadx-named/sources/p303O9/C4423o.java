package p303O9;

import android.os.Bundle;
import bi.C10075n;
import bi.C10076o;
import bi.C10077p;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p151H0.C1853i;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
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
import p529Zb.InterfaceC8260g;
import p568bc.C9927l;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25545P0;
import p984z0.C25555V;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: O9.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4423o implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<MediaEntity> f15064a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21237p<MediaEntity, Boolean, Unit> f15065b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC8260g f15066c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC8260g f15067d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> f15068e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> f15069f;

    /* JADX WARN: Multi-variable type inference failed */
    public C4423o(List<? extends MediaEntity> list, InterfaceC21237p<? super MediaEntity, ? super Boolean, Unit> interfaceC21237p, InterfaceC8260g interfaceC8260g, InterfaceC8260g interfaceC8260g2, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> interfaceC21238q, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> interfaceC21238q2) {
        this.f15064a = list;
        this.f15065b = interfaceC21237p;
        this.f15066c = interfaceC8260g;
        this.f15067d = interfaceC8260g2;
        this.f15068e = interfaceC21238q;
        this.f15069f = interfaceC21238q2;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0299  */
    /* JADX WARN: Code duplicated, block: B:89:0x022d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) throws Throwable {
        InterfaceC4280i.a aVar;
        InterfaceC25604n interfaceC25604n2;
        C19964F c19964f;
        InterfaceC4280i.a aVar2;
        int i10;
        InterfaceC25604n interfaceC25604n3;
        Throwable th2;
        InterfaceC25604n.a.C26305a c26305a;
        InterfaceC25604n interfaceC25604n4;
        Relationship relationship;
        List listM14379m0;
        InterfaceC21222a interfaceC21222a;
        String[] resourceTypes;
        Relationship relationship2;
        MediaEntity[] entities;
        Meta meta;
        Metrics metrics;
        Relationship relationship3;
        MediaEntity[] entities2;
        InterfaceC6518d items = interfaceC6518d;
        final int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n5 = interfaceC25604n;
        int iIntValue2 = num2.intValue();
        C19981l.m26525g(items, "$this$items");
        int i11 = 32;
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= interfaceC25604n5.mo31815e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & C13449BR.footerAction) == 144 && interfaceC25604n5.mo31820j()) {
            interfaceC25604n5.mo31803I();
        } else {
            List<MediaEntity> list = this.f15064a;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof EditorialElement) {
                    arrayList.add(obj);
                }
            }
            EditorialElement editorialElement = (EditorialElement) arrayList.get(iIntValue);
            String kind = editorialElement.getKind();
            Integer numValueOf = kind != null ? Integer.valueOf(Integer.parseInt(kind)) : null;
            C3932d f27290a = ((InterfaceC3945q) interfaceC25604n5.mo31835y(C5068n.f17230i)).getF27290a();
            String id2 = editorialElement.getId();
            C19964F c19964f2 = new C19964F();
            InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            if (numValueOf != null && numValueOf.intValue() == 391) {
                interfaceC25604n5.mo31810P(522630935);
                Link[] links = editorialElement.getLinks();
                final List listM14379m1 = links != null ? C10075n.m14379m0(links) : null;
                List list2 = listM14379m1;
                if (list2 == null || list2.isEmpty()) {
                    aVar = aVar3;
                    interfaceC25604n2 = interfaceC25604n5;
                } else {
                    String title = editorialElement.getTitle();
                    interfaceC25604n5.mo31810P(709600593);
                    if (title != null) {
                        th2 = null;
                        InterfaceC25604n interfaceC25604n6 = interfaceC25604n5;
                        aVar2 = aVar3;
                        i10 = 0;
                        C6000Z3.m8386a(C5550O0.m8150h(aVar3, ((C9927l) interfaceC25604n5.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2), title, null, false, null, interfaceC25604n6, 24576, 44);
                        interfaceC25604n3 = interfaceC25604n6;
                    } else {
                        aVar2 = aVar3;
                        i10 = 0;
                        interfaceC25604n3 = interfaceC25604n5;
                        th2 = null;
                    }
                    interfaceC25604n3.mo31804J();
                    InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar2, ((C9927l) interfaceC25604n3.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 0.0f, 0.0f, 14);
                    aVar = aVar2;
                    C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n3, i10);
                    int iHashCode = Long.hashCode(interfaceC25604n3.mo31823m());
                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n3.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8152j, interfaceC25604n3);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
                    if (interfaceC25604n3.mo31821k() == null) {
                        C4060K.m6155g();
                        throw th2;
                    }
                    interfaceC25604n3.mo31801G();
                    if (interfaceC25604n3.mo31817g()) {
                        interfaceC25604n3.mo31802H(aVar4);
                    } else {
                        interfaceC25604n3.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n3);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n3);
                    C25528H1.m31690a(interfaceC25604n3, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(interfaceC25604n3, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n3);
                    interfaceC25604n3.mo31810P(-678115255);
                    final int i12 = i10;
                    InterfaceC25604n interfaceC25604n7 = interfaceC25604n3;
                    for (Object obj2 : listM14379m1) {
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            C10076o.m14396z();
                            throw th2;
                        }
                        String strValueOf = String.valueOf(((Link) obj2).getLabel());
                        boolean z10 = i12 > 0 ? 1 : i10;
                        interfaceC25604n7.mo31810P(911439053);
                        int i14 = (iIntValue2 & 112) == i11 ? 1 : i10;
                        final InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> interfaceC21238q = this.f15068e;
                        boolean z11 = ((i14 | (interfaceC25604n7.mo31809O(interfaceC21238q) ? 1 : 0)) == true ? 1 : 0) | (interfaceC25604n7.mo31815e(i12) ? 1 : 0) | (interfaceC25604n7.mo31797C(listM14379m1) ? 1 : 0);
                        Object objMo31795A = interfaceC25604n7.mo31795A();
                        if (z11) {
                            c26305a = c26305a2;
                        } else {
                            c26305a = c26305a2;
                            if (objMo31795A == c26305a) {
                            }
                            interfaceC25604n7.mo31804J();
                            c26305a2 = c26305a;
                            InterfaceC25604n interfaceC25604n8 = interfaceC25604n7;
                            C7097G.m9619a(null, strValueOf, z10, (InterfaceC21222a) objMo31795A, interfaceC25604n8, 0);
                            interfaceC25604n7 = interfaceC25604n8;
                            i12 = i13;
                            i11 = 32;
                        }
                        objMo31795A = new InterfaceC21222a() { // from class: O9.i
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                Bundle bundle = new Bundle();
                                bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", ClickEvent.ClickTargetType.link.ordinal());
                                Integer numValueOf2 = Integer.valueOf(i12);
                                List list3 = listM14379m1;
                                ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list3, 10));
                                Iterator it = list3.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add(((Link) it.next()).toMediaEntity());
                                }
                                interfaceC21238q.invoke(numValueOf2, arrayList2, bundle);
                                return Unit.f64582a;
                            }
                        };
                        interfaceC25604n7.mo31830t(objMo31795A);
                        interfaceC25604n7.mo31804J();
                        c26305a2 = c26305a;
                        InterfaceC25604n interfaceC25604n9 = interfaceC25604n7;
                        C7097G.m9619a(null, strValueOf, z10, (InterfaceC21222a) objMo31795A, interfaceC25604n9, 0);
                        interfaceC25604n7 = interfaceC25604n9;
                        i12 = i13;
                        i11 = 32;
                    }
                    interfaceC25604n7.mo31804J();
                    interfaceC25604n7.mo31831u();
                    interfaceC25604n2 = interfaceC25604n7;
                }
                interfaceC25604n2.mo31804J();
                c19964f = c19964f2;
                interfaceC25604n4 = interfaceC25604n2;
            } else {
                aVar = aVar3;
                InterfaceC25604n interfaceC25604n10 = interfaceC25604n5;
                interfaceC25604n10.mo31810P(524315320);
                if ((numValueOf != null && numValueOf.intValue() == 385) || (numValueOf != null && numValueOf.intValue() == 316)) {
                    Map<String, Relationship> relationships = editorialElement.getRelationships();
                    if (relationships != null) {
                        relationship = relationships.get("children");
                    } else {
                        relationship = null;
                    }
                } else {
                    Map<String, Relationship> relationships2 = editorialElement.getRelationships();
                    if (relationships2 != null) {
                        relationship = relationships2.get("contents");
                    } else {
                        relationship = null;
                    }
                }
                MediaEntity[] entities3 = relationship != null ? relationship.getEntities() : null;
                if (entities3 == null || entities3.length == 0) {
                    listM14379m0 = null;
                } else if (C10075n.m14359S(entities3) instanceof EditorialElement) {
                    ArrayList arrayList2 = new ArrayList();
                    for (MediaEntity mediaEntity : entities3) {
                        Map<String, Relationship> relationships3 = mediaEntity.getRelationships();
                        if (((relationships3 == null || (relationship3 = relationships3.get("contents")) == null || (entities2 = relationship3.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities2)) != null) {
                            arrayList2.add(mediaEntity);
                        } else if (mediaEntity.getAttributes() != null) {
                            Attributes attributes = mediaEntity.getAttributes();
                            if ((attributes != null ? attributes.getLink() : null) != null) {
                                arrayList2.add(mediaEntity);
                            }
                        }
                    }
                    listM14379m0 = arrayList2;
                } else {
                    listM14379m0 = C10075n.m14379m0(entities3);
                }
                c19964f2.f64587a = (relationship == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? 0 : metrics.getRecoId();
                boolean zM26521c = C19981l.m26521c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED);
                Map<String, Relationship> relationships4 = editorialElement.getRelationships();
                MediaEntity mediaEntity2 = (relationships4 == null || (relationship2 = relationships4.get(EditorialElement.Relationship.ROOM)) == null || (entities = relationship2.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities);
                interfaceC25604n10.mo31810P(709673554);
                if (mediaEntity2 != null) {
                    interfaceC25604n10.mo31810P(709674810);
                    InterfaceC21237p<MediaEntity, Boolean, Unit> interfaceC21237p = this.f15065b;
                    boolean zMo31809O = interfaceC25604n10.mo31809O(interfaceC21237p) | interfaceC25604n10.mo31797C(mediaEntity2) | interfaceC25604n10.mo31813c(zM26521c);
                    Object objMo31795A2 = interfaceC25604n10.mo31795A();
                    Object obj3 = objMo31795A2;
                    if (zMo31809O || objMo31795A2 == c26305a2) {
                        C4418j c4418j = new C4418j(interfaceC21237p, mediaEntity2, zM26521c);
                        interfaceC25604n10.mo31830t(c4418j);
                        obj3 = c4418j;
                    }
                    interfaceC25604n10.mo31804J();
                    interfaceC21222a = (InterfaceC21222a) obj3;
                } else {
                    interfaceC21222a = null;
                }
                interfaceC25604n10.mo31804J();
                List list3 = listM14379m0;
                if (list3 == null || list3.isEmpty()) {
                    c19964f = c19964f2;
                } else {
                    Attributes attributes2 = editorialElement.getAttributes();
                    C25545P0 c25545p0Mo31680b = C5068n.f17229h.mo31680b(((attributes2 == null || (resourceTypes = attributes2.getResourceTypes()) == null) ? 0 : resourceTypes.length) > 1 ? this.f15066c : this.f15067d);
                    C4421m c4421m = new C4421m(zM26521c, listM14379m0, editorialElement, c19964f2, interfaceC21222a, this.f15068e, iIntValue, this.f15069f);
                    editorialElement = editorialElement;
                    c19964f = c19964f2;
                    iIntValue = iIntValue;
                    C25520F.m31681a(c25545p0Mo31680b, C1853i.m3073c(-1460211627, true, c4421m, interfaceC25604n10), interfaceC25604n10, 56);
                }
                interfaceC25604n10.mo31804J();
                interfaceC25604n4 = interfaceC25604n10;
            }
            C0953M.m1662c(C5589f1.m8195f(aVar, ((C9927l) interfaceC25604n4.mo31835y(C5068n.f17224c)).f36376h), interfaceC25604n4);
            if (f27290a != null) {
                C25555V.m31752e(id2, Integer.valueOf(iIntValue), c19964f.f64587a, new C4422n(editorialElement, c19964f, id2, iIntValue, f27290a, null), interfaceC25604n4);
            }
        }
        return Unit.f64582a;
    }
}
