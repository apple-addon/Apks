package p457wb;

import Gj.v;
import Nj.C1709l;
import Nj.InterfaceC1721r0;
import com.apple.android.music.library3.W;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p042bi.G;
import p042bi.o;
import p476xb.d;
import p476xb.e;
import p496yb.b;
import p496yb.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f82210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f82211b = A.class.getSimpleName();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends d.b {
        /* JADX WARN: Code duplicated, block: B:18:0x002d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:19:0x002f  */
        /* JADX WARN: Code duplicated, block: B:21:0x0037  */
        /* JADX WARN: Code duplicated, block: B:23:0x003c  */
        /* JADX WARN: Code duplicated, block: B:36:0x0066  */
        /* JADX WARN: Code duplicated, block: B:51:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:63:0x00cd  */
        @Override // xb.d.b
        public final List<d> a(Response response) {
            Map map;
            Long lR;
            Object obj;
            c.a failure;
            c.b bVar;
            boolean z10;
            Map<String, Object> mapA = e.a(response);
            if (mapA != null) {
                Object obj2 = mapA.get("dialog");
                if (!(obj2 instanceof Map)) {
                    obj2 = null;
                }
                map = (Map) obj2;
            } else {
                map = null;
            }
            if (mapA != null) {
                Object obj3 = mapA.get("failureType");
                if (!(obj3 instanceof String)) {
                    obj3 = null;
                }
                String str = (String) obj3;
                if (str == null || (lR = v.r(str)) == null) {
                    if (mapA != null) {
                        obj = mapA.get("failureType");
                        if (!(obj instanceof Long)) {
                            obj = null;
                        }
                        lR = (Long) obj;
                    } else {
                        lR = null;
                    }
                }
            } else if (mapA != null) {
                obj = mapA.get("failureType");
                if (!(obj instanceof Long)) {
                    obj = null;
                }
                lR = (Long) obj;
            } else {
                lR = null;
            }
            boolean z11 = false;
            if (lR != null) {
                long jLongValue = lR.longValue();
                c.a.Companion.getClass();
                c.a[] aVarArrValues = c.a.values();
                int length = aVarArrValues.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        failure = null;
                        break;
                    }
                    failure = aVarArrValues[i10];
                    if (failure.a() == jLongValue) {
                        break;
                    }
                    i10++;
                }
                if (failure == null) {
                    failure = c.a.Unset;
                }
                if (failure == null) {
                    failure = c.a.Unset;
                }
            } else {
                failure = c.a.Unset;
            }
            ArrayList arrayList = new ArrayList();
            boolean z12 = true;
            if (map != null) {
                c cVar = new c();
                Object obj4 = map.get("kind");
                if (!(obj4 instanceof String)) {
                    obj4 = null;
                }
                String str2 = (String) obj4;
                if (str2 != null) {
                    c.b.Companion.getClass();
                    Map mapO = G.o(new Pair("authorization", c.b.Authentication));
                    mapO.containsKey(str2);
                    Object obj5 = mapO.get(str2);
                    if (!(obj5 instanceof c.b)) {
                        obj5 = null;
                    }
                    bVar = (c.b) obj5;
                    if (bVar == null) {
                        bVar = c.b.Unknown;
                    }
                    if (bVar == null) {
                        bVar = c.b.Unknown;
                    }
                } else {
                    bVar = c.b.Unknown;
                }
                cVar.f85191a = bVar;
                c.b bVar2 = c.b.Authentication;
                if (bVar == bVar2) {
                    Object obj6 = map.get("m-allowed");
                    if (!(obj6 instanceof Boolean)) {
                        obj6 = null;
                    }
                    Boolean bool = (Boolean) obj6;
                    if (bool != null ? bool.booleanValue() : false) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                cVar.f85194d = z10;
                if (cVar.f85191a != bVar2) {
                    cVar.f85191a = c.b.Default;
                }
                Object obj7 = map.get(Recommendation.DisplayDecoration.EXPLANATION);
                if (!(obj7 instanceof String)) {
                    obj7 = null;
                }
                cVar.f85195e = (String) obj7;
                Object obj8 = map.get("message");
                if (!(obj8 instanceof String)) {
                    obj8 = null;
                }
                cVar.f85196f = (String) obj8;
                Object obj9 = map.get("cancelButtonString");
                if (!(obj9 instanceof String)) {
                    obj9 = null;
                }
                String str3 = (String) obj9;
                if (str3 == null) {
                    Object obj10 = map.get("cancelButton");
                    if (!(obj10 instanceof String)) {
                        obj10 = null;
                    }
                    str3 = (String) obj10;
                }
                Object obj11 = map.get("cancelButtonAction");
                if (!(obj11 instanceof Map)) {
                    obj11 = null;
                }
                Map map2 = (Map) obj11;
                ArrayList arrayList2 = cVar.f85192b;
                if (str3 != null) {
                    arrayList2.add(b.a.a(str3, map2));
                }
                Object obj12 = map.get("otherButtonString");
                if (!(obj12 instanceof String)) {
                    obj12 = null;
                }
                String str4 = (String) obj12;
                Object obj13 = map.get("otherButtonAction");
                if (!(obj13 instanceof Map)) {
                    obj13 = null;
                }
                Map map3 = (Map) obj13;
                if (str4 != null) {
                    arrayList2.add(b.a.a(str4, map3));
                }
                Object obj14 = map.get("okButtonString");
                if (!(obj14 instanceof String)) {
                    obj14 = null;
                }
                String str5 = (String) obj14;
                if (str5 == null) {
                    Object obj15 = map.get("okButton");
                    if (!(obj15 instanceof String)) {
                        obj15 = null;
                    }
                    str5 = (String) obj15;
                }
                Object obj16 = map.get("okButtonAction");
                Map map4 = (Map) (obj16 instanceof Map ? obj16 : null);
                if (str5 != null) {
                    arrayList2.add(b.a.a(str5, map4));
                }
                l.g(failure, "failure");
                cVar.f85197g = failure;
                c.b bVar3 = cVar.f85191a;
                if (bVar3 == null) {
                    bVar3 = c.b.Unknown;
                }
                if (bVar3 == bVar2) {
                    arrayList.add(new h(cVar));
                } else {
                    arrayList.add(new A(cVar));
                    z11 = true;
                }
                z12 = z11;
            }
            if (z12) {
                c cVar2 = new c();
                l.g(failure, "failure");
                cVar2.f85197g = failure;
                if (o.t(c.a.BagSyncDataMissing, c.a.UnknownErrorHasOccurred).contains(failure)) {
                    c.b kind = c.b.Default;
                    l.g(kind, "kind");
                    cVar2.f85191a = kind;
                    arrayList.add(new A(cVar2));
                    return arrayList;
                }
                if (o.t(c.a.AccountMissing, c.a.WeakTokenMissing, c.a.XTokenMissing, c.a.WeakTokenExpired).contains(failure)) {
                    c.b kind2 = c.b.Authentication;
                    l.g(kind2, "kind");
                    cVar2.f85191a = kind2;
                    arrayList.add(new h(cVar2));
                }
            }
            return arrayList;
        }
    }

    public A(c cVar) {
        this.f82210a = cVar;
    }

    @Override // p476xb.d
    public final Object a(p476xb.a aVar, p150gi.c cVar) throws Throwable {
        c cVar2 = this.f82210a;
        p280nb.a aVarE = Oc.c.h().e();
        InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) cVar.getContext().get(InterfaceC1721r0.a.f13653a);
        C1709l c1709l = new C1709l(1, W.c(cVar));
        c1709l.s();
        c.b bVar = cVar2.f85191a;
        if (bVar == null) {
            bVar = c.b.Unknown;
        }
        Objects.toString(bVar);
        aVarE.d(cVar2, new C(this, interfaceC1721r0, aVar, c1709l));
        Object objR = c1709l.r();
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }

    @Override // p476xb.d
    public final d.c type() {
        return d.c.ShowDialog;
    }
}
