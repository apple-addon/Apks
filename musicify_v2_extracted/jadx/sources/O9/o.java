package O9;

import E1.M;
import Nj.K;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.O0;
import Sb.Z3;
import U.InterfaceC2404d;
import Vb.G;
import android.os.Bundle;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p308oi.q;
import p308oi.r;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.P0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f14875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p<MediaEntity, Boolean, Unit> f14876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Zb.g f14877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Zb.g f14878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q<Integer, List<? extends MediaEntity>, Bundle, Unit> f14879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q<Integer, List<? extends MediaEntity>, Bundle, Unit> f14880f;

    /* JADX WARN: Multi-variable type inference failed */
    public o(List<? extends MediaEntity> list, p<? super MediaEntity, ? super Boolean, Unit> pVar, Zb.g gVar, Zb.g gVar2, q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> qVar, q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> qVar2) {
        this.f14875a = list;
        this.f14876b = pVar;
        this.f14877c = gVar;
        this.f14878d = gVar2;
        this.f14879e = qVar;
        this.f14880f = qVar2;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0299  */
    /* JADX WARN: Code duplicated, block: B:89:0x022d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.r
    public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) throws Throwable {
        O0.i.a aVar;
        InterfaceC6988n interfaceC6988n2;
        F f10;
        O0.i.a aVar2;
        int i10;
        InterfaceC6988n interfaceC6988n3;
        Throwable th2;
        InterfaceC6988n.a.C0912a c0912a;
        InterfaceC6988n interfaceC6988n4;
        Relationship relationship;
        List listM0;
        p308oi.a aVar3;
        String[] resourceTypes;
        Relationship relationship2;
        MediaEntity[] entities;
        Meta meta;
        Metrics metrics;
        Relationship relationship3;
        MediaEntity[] entities2;
        InterfaceC2404d items = interfaceC2404d;
        final int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n5 = interfaceC6988n;
        int iIntValue2 = num2.intValue();
        kotlin.jvm.internal.l.g(items, "$this$items");
        int i11 = 32;
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= interfaceC6988n5.e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & BR.footerAction) == 144 && interfaceC6988n5.j()) {
            interfaceC6988n5.I();
        } else {
            List<MediaEntity> list = this.f14875a;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof EditorialElement) {
                    arrayList.add(obj);
                }
            }
            EditorialElement editorialElement = (EditorialElement) arrayList.get(iIntValue);
            String kind = editorialElement.getKind();
            Integer numValueOf = kind != null ? Integer.valueOf(Integer.parseInt(kind)) : null;
            N8.d f26924a = ((N8.q) interfaceC6988n5.y(Rb.n.f17014i)).getF26924a();
            String id2 = editorialElement.getId();
            F f11 = new F();
            InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
            O0.i.a aVar4 = O0.i.a.f14365a;
            if (numValueOf != null && numValueOf.intValue() == 391) {
                interfaceC6988n5.P(522630935);
                Link[] links = editorialElement.getLinks();
                final List listM1 = links != null ? p042bi.n.m0(links) : null;
                List list2 = listM1;
                if (list2 == null || list2.isEmpty()) {
                    aVar = aVar4;
                    interfaceC6988n2 = interfaceC6988n5;
                } else {
                    String title = editorialElement.getTitle();
                    interfaceC6988n5.P(709600593);
                    if (title != null) {
                        th2 = null;
                        InterfaceC6988n interfaceC6988n6 = interfaceC6988n5;
                        aVar2 = aVar4;
                        i10 = 0;
                        Z3.a(O0.h(aVar4, ((p036bc.l) interfaceC6988n5.y(Rb.n.f17008c)).f35817b, 0.0f, 2), title, null, false, null, interfaceC6988n6, 24576, 44);
                        interfaceC6988n3 = interfaceC6988n6;
                    } else {
                        aVar2 = aVar4;
                        i10 = 0;
                        interfaceC6988n3 = interfaceC6988n5;
                        th2 = null;
                    }
                    interfaceC6988n3.J();
                    O0.i iVarJ = O0.j(aVar2, ((p036bc.l) interfaceC6988n3.y(Rb.n.f17008c)).f35817b, 0.0f, 0.0f, 0.0f, 14);
                    aVar = aVar2;
                    C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n3, i10);
                    int iHashCode = Long.hashCode(interfaceC6988n3.m());
                    J0 j0Q = interfaceC6988n3.q();
                    O0.i iVarC = O0.h.c(iVarJ, interfaceC6988n3);
                    InterfaceC5563g.f66765I.getClass();
                    E.a aVar5 = InterfaceC5563g.a.f66767b;
                    if (interfaceC6988n3.k() == null) {
                        K.g();
                        throw th2;
                    }
                    interfaceC6988n3.G();
                    if (interfaceC6988n3.g()) {
                        interfaceC6988n3.H(aVar5);
                    } else {
                        interfaceC6988n3.r();
                    }
                    H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n3);
                    H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n3);
                    H1.a(interfaceC6988n3, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    H1.b(interfaceC6988n3, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n3);
                    interfaceC6988n3.P(-678115255);
                    final int i12 = i10;
                    InterfaceC6988n interfaceC6988n7 = interfaceC6988n3;
                    for (Object obj2 : listM1) {
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            p042bi.o.z();
                            throw th2;
                        }
                        String strValueOf = String.valueOf(((Link) obj2).getLabel());
                        boolean z10 = i12 > 0 ? 1 : i10;
                        interfaceC6988n7.P(911439053);
                        int i14 = (iIntValue2 & 112) == i11 ? 1 : i10;
                        final q<Integer, List<? extends MediaEntity>, Bundle, Unit> qVar = this.f14879e;
                        boolean z11 = ((i14 | (interfaceC6988n7.O(qVar) ? 1 : 0)) == true ? 1 : 0) | (interfaceC6988n7.e(i12) ? 1 : 0) | (interfaceC6988n7.C(listM1) ? 1 : 0);
                        Object objA = interfaceC6988n7.A();
                        if (z11) {
                            c0912a = c0912a2;
                        } else {
                            c0912a = c0912a2;
                            if (objA == c0912a) {
                            }
                            interfaceC6988n7.J();
                            c0912a2 = c0912a;
                            InterfaceC6988n interfaceC6988n8 = interfaceC6988n7;
                            G.a(null, strValueOf, z10, (p308oi.a) objA, interfaceC6988n8, 0);
                            interfaceC6988n7 = interfaceC6988n8;
                            i12 = i13;
                            i11 = 32;
                        }
                        objA = new p308oi.a() { // from class: O9.i
                            @Override // p308oi.a
                            public final Object invoke() {
                                Bundle bundle = new Bundle();
                                bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", ClickEvent.ClickTargetType.link.ordinal());
                                Integer numValueOf2 = Integer.valueOf(i12);
                                List list3 = listM1;
                                ArrayList arrayList2 = new ArrayList(p042bi.p.A(list3, 10));
                                Iterator it = list3.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add(((Link) it.next()).toMediaEntity());
                                }
                                qVar.invoke(numValueOf2, arrayList2, bundle);
                                return Unit.f62964a;
                            }
                        };
                        interfaceC6988n7.t(objA);
                        interfaceC6988n7.J();
                        c0912a2 = c0912a;
                        InterfaceC6988n interfaceC6988n9 = interfaceC6988n7;
                        G.a(null, strValueOf, z10, (p308oi.a) objA, interfaceC6988n9, 0);
                        interfaceC6988n7 = interfaceC6988n9;
                        i12 = i13;
                        i11 = 32;
                    }
                    interfaceC6988n7.J();
                    interfaceC6988n7.u();
                    interfaceC6988n2 = interfaceC6988n7;
                }
                interfaceC6988n2.J();
                f10 = f11;
                interfaceC6988n4 = interfaceC6988n2;
            } else {
                aVar = aVar4;
                InterfaceC6988n interfaceC6988n10 = interfaceC6988n5;
                interfaceC6988n10.P(524315320);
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
                    listM0 = null;
                } else if (p042bi.n.S(entities3) instanceof EditorialElement) {
                    ArrayList arrayList2 = new ArrayList();
                    for (MediaEntity mediaEntity : entities3) {
                        Map<String, Relationship> relationships3 = mediaEntity.getRelationships();
                        if (((relationships3 == null || (relationship3 = relationships3.get("contents")) == null || (entities2 = relationship3.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities2)) != null) {
                            arrayList2.add(mediaEntity);
                        } else if (mediaEntity.getAttributes() != null) {
                            Attributes attributes = mediaEntity.getAttributes();
                            if ((attributes != null ? attributes.getLink() : null) != null) {
                                arrayList2.add(mediaEntity);
                            }
                        }
                    }
                    listM0 = arrayList2;
                } else {
                    listM0 = p042bi.n.m0(entities3);
                }
                f11.f62969a = (relationship == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? 0 : metrics.getRecoId();
                boolean zC = kotlin.jvm.internal.l.c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED);
                Map<String, Relationship> relationships4 = editorialElement.getRelationships();
                MediaEntity mediaEntity2 = (relationships4 == null || (relationship2 = relationships4.get(EditorialElement.Relationship.ROOM)) == null || (entities = relationship2.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities);
                interfaceC6988n10.P(709673554);
                if (mediaEntity2 != null) {
                    interfaceC6988n10.P(709674810);
                    p<MediaEntity, Boolean, Unit> pVar = this.f14876b;
                    boolean zO = interfaceC6988n10.O(pVar) | interfaceC6988n10.C(mediaEntity2) | interfaceC6988n10.c(zC);
                    Object objA2 = interfaceC6988n10.A();
                    Object obj3 = objA2;
                    if (zO || objA2 == c0912a2) {
                        j jVar = new j(pVar, mediaEntity2, zC);
                        interfaceC6988n10.t(jVar);
                        obj3 = jVar;
                    }
                    interfaceC6988n10.J();
                    aVar3 = (p308oi.a) obj3;
                } else {
                    aVar3 = null;
                }
                interfaceC6988n10.J();
                List list3 = listM0;
                if (list3 == null || list3.isEmpty()) {
                    f10 = f11;
                } else {
                    Attributes attributes2 = editorialElement.getAttributes();
                    P0 p0B = Rb.n.f17013h.b(((attributes2 == null || (resourceTypes = attributes2.getResourceTypes()) == null) ? 0 : resourceTypes.length) > 1 ? this.f14877c : this.f14878d);
                    m mVar = new m(zC, listM0, editorialElement, f11, aVar3, this.f14879e, iIntValue, this.f14880f);
                    editorialElement = editorialElement;
                    f10 = f11;
                    iIntValue = iIntValue;
                    p506z0.F.a(p0B, H0.i.c(-1460211627, true, mVar, interfaceC6988n10), interfaceC6988n10, 56);
                }
                interfaceC6988n10.J();
                interfaceC6988n4 = interfaceC6988n10;
            }
            M.c(C2062f1.f(aVar, ((p036bc.l) interfaceC6988n4.y(Rb.n.f17008c)).f35823h), interfaceC6988n4);
            if (f26924a != null) {
                V.e(id2, Integer.valueOf(iIntValue), f10.f62969a, new n(editorialElement, f10, id2, iIntValue, f26924a, null), interfaceC6988n4);
            }
        }
        return Unit.f62964a;
    }
}
