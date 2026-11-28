package p931wb;

import bi.C10055G;
import bi.C10076o;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1731v;
import p292Nj.C4111l;
import p292Nj.InterfaceC4124r0;
import p306Oc.C4446c;
import p779nb.AbstractC20779a;
import p952xb.C25081a;
import p952xb.C25085e;
import p952xb.InterfaceC25084d;
import p974yb.C25370b;
import p974yb.C25371c;

/* JADX INFO: renamed from: wb.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24647A implements InterfaceC25084d {

    /* JADX INFO: renamed from: a */
    public final C25371c f84054a;

    /* JADX INFO: renamed from: b */
    public final String f84055b = C24647A.class.getSimpleName();

    /* JADX INFO: renamed from: wb.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InterfaceC25084d.b {
        /* JADX WARN: Code duplicated, block: B:18:0x002d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:19:0x002f  */
        /* JADX WARN: Code duplicated, block: B:21:0x0037  */
        /* JADX WARN: Code duplicated, block: B:23:0x003c  */
        /* JADX WARN: Code duplicated, block: B:36:0x0066  */
        /* JADX WARN: Code duplicated, block: B:51:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:63:0x00cd  */
        @Override // p952xb.InterfaceC25084d.b
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC25084d> mo19215a(Response response) {
            Map map;
            Long lM2968r;
            Object obj;
            C25371c.a failure;
            C25371c.b bVar;
            boolean z10;
            Map<String, Object> mapM31180a = C25085e.m31180a(response);
            if (mapM31180a != null) {
                Object obj2 = mapM31180a.get("dialog");
                if (!(obj2 instanceof Map)) {
                    obj2 = null;
                }
                map = (Map) obj2;
            } else {
                map = null;
            }
            if (mapM31180a != null) {
                Object obj3 = mapM31180a.get("failureType");
                if (!(obj3 instanceof String)) {
                    obj3 = null;
                }
                String str = (String) obj3;
                if (str == null || (lM2968r = C1731v.m2968r(str)) == null) {
                    if (mapM31180a != null) {
                        obj = mapM31180a.get("failureType");
                        if (!(obj instanceof Long)) {
                            obj = null;
                        }
                        lM2968r = (Long) obj;
                    } else {
                        lM2968r = null;
                    }
                }
            } else if (mapM31180a != null) {
                obj = mapM31180a.get("failureType");
                if (!(obj instanceof Long)) {
                    obj = null;
                }
                lM2968r = (Long) obj;
            } else {
                lM2968r = null;
            }
            boolean z11 = false;
            if (lM2968r != null) {
                long jLongValue = lM2968r.longValue();
                C25371c.a.Companion.getClass();
                C25371c.a[] aVarArrValues = C25371c.a.values();
                int length = aVarArrValues.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        failure = null;
                        break;
                    }
                    failure = aVarArrValues[i10];
                    if (failure.m31391a() == jLongValue) {
                        break;
                    }
                    i10++;
                }
                if (failure == null) {
                    failure = C25371c.a.Unset;
                }
                if (failure == null) {
                    failure = C25371c.a.Unset;
                }
            } else {
                failure = C25371c.a.Unset;
            }
            ArrayList arrayList = new ArrayList();
            boolean z12 = true;
            if (map != null) {
                C25371c c25371c = new C25371c();
                Object obj4 = map.get("kind");
                if (!(obj4 instanceof String)) {
                    obj4 = null;
                }
                String str2 = (String) obj4;
                if (str2 != null) {
                    C25371c.b.Companion.getClass();
                    Map mapM14318o = C10055G.m14318o(new Pair("authorization", C25371c.b.Authentication));
                    mapM14318o.containsKey(str2);
                    Object obj5 = mapM14318o.get(str2);
                    if (!(obj5 instanceof C25371c.b)) {
                        obj5 = null;
                    }
                    bVar = (C25371c.b) obj5;
                    if (bVar == null) {
                        bVar = C25371c.b.Unknown;
                    }
                    if (bVar == null) {
                        bVar = C25371c.b.Unknown;
                    }
                } else {
                    bVar = C25371c.b.Unknown;
                }
                c25371c.f87084a = bVar;
                C25371c.b bVar2 = C25371c.b.Authentication;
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
                c25371c.f87087d = z10;
                if (c25371c.f87084a != bVar2) {
                    c25371c.f87084a = C25371c.b.Default;
                }
                Object obj7 = map.get(Recommendation.DisplayDecoration.EXPLANATION);
                if (!(obj7 instanceof String)) {
                    obj7 = null;
                }
                c25371c.f87088e = (String) obj7;
                Object obj8 = map.get("message");
                if (!(obj8 instanceof String)) {
                    obj8 = null;
                }
                c25371c.f87089f = (String) obj8;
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
                ArrayList arrayList2 = c25371c.f87085b;
                if (str3 != null) {
                    arrayList2.add(C25370b.a.m31390a(str3, map2));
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
                    arrayList2.add(C25370b.a.m31390a(str4, map3));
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
                    arrayList2.add(C25370b.a.m31390a(str5, map4));
                }
                C19981l.m26525g(failure, "failure");
                c25371c.f87090g = failure;
                C25371c.b bVar3 = c25371c.f87084a;
                if (bVar3 == null) {
                    bVar3 = C25371c.b.Unknown;
                }
                if (bVar3 == bVar2) {
                    arrayList.add(new C24657h(c25371c));
                } else {
                    arrayList.add(new C24647A(c25371c));
                    z11 = true;
                }
                z12 = z11;
            }
            if (z12) {
                C25371c c25371c2 = new C25371c();
                C19981l.m26525g(failure, "failure");
                c25371c2.f87090g = failure;
                if (C10076o.m14390t(C25371c.a.BagSyncDataMissing, C25371c.a.UnknownErrorHasOccurred).contains(failure)) {
                    C25371c.b kind = C25371c.b.Default;
                    C19981l.m26525g(kind, "kind");
                    c25371c2.f87084a = kind;
                    arrayList.add(new C24647A(c25371c2));
                    return arrayList;
                }
                if (C10076o.m14390t(C25371c.a.AccountMissing, C25371c.a.WeakTokenMissing, C25371c.a.XTokenMissing, C25371c.a.WeakTokenExpired).contains(failure)) {
                    C25371c.b kind2 = C25371c.b.Authentication;
                    C19981l.m26525g(kind2, "kind");
                    c25371c2.f87084a = kind2;
                    arrayList.add(new C24657h(c25371c2));
                }
            }
            return arrayList;
        }
    }

    public C24647A(C25371c c25371c) {
        this.f84054a = c25371c;
    }

    @Override // p952xb.InterfaceC25084d
    /* JADX INFO: renamed from: a */
    public final Object mo19214a(C25081a c25081a, AbstractC18775c abstractC18775c) throws Throwable {
        C25371c c25371c = this.f84054a;
        AbstractC20779a abstractC20779aM26780e = C4446c.m6770h().m26780e();
        InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) abstractC18775c.getContext().get(InterfaceC4124r0.a.f13827a);
        C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18775c));
        c4111l.m6245s();
        C25371c.b bVar = c25371c.f87084a;
        if (bVar == null) {
            bVar = C25371c.b.Unknown;
        }
        Objects.toString(bVar);
        abstractC20779aM26780e.mo24816d(c25371c, new C24649C(this, interfaceC4124r0, c25081a, c4111l));
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    @Override // p952xb.InterfaceC25084d
    public final InterfaceC25084d.c type() {
        return InterfaceC25084d.c.ShowDialog;
    }
}
