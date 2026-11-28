package p387S9;

import bi.C10075n;
import dk.AbstractC18182j;
import dk.C18173a;
import dk.C18178f;
import dk.InterfaceC18177e;
import fk.C18543d;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p170I.C2085W0;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18817l;
import p660gk.C18809d;
import p660gk.C18810e;
import p660gk.C18818m;
import p660gk.C18828w;
import p660gk.C18830y;
import p660gk.C18831z;
import p660gk.InterfaceC18816k;
import p660gk.InterfaceC18821p;

/* JADX INFO: renamed from: S9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5758a implements InterfaceC10091c<List<? extends C5762e>> {

    /* JADX INFO: renamed from: a */
    public static final C5758a f19433a = new C5758a();

    /* JADX INFO: renamed from: b */
    public static final C18543d f19434b;

    static {
        InterfaceC18177e[] interfaceC18177eArr = new InterfaceC18177e[0];
        C2085W0 c2085w0 = new C2085W0(1);
        if (C1708A.m2860Q("appList")) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        C18173a c18173a = new C18173a("appList");
        c2085w0.invoke(c18173a);
        f19434b = new C18543d(new C18178f("appList", AbstractC18182j.a.f58488a, c18173a.f58453c.size(), C10075n.m14379m0(interfaceC18177eArr), c18173a));
    }

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18816k interfaceC18816k = decoder instanceof InterfaceC18816k ? (InterfaceC18816k) decoder : null;
        if (interfaceC18816k == null) {
            throw new IllegalArgumentException("Error with deserialization of AppPermissionsData");
        }
        ArrayList arrayList = new ArrayList();
        AbstractC18817l abstractC18817lMo25057A = interfaceC18816k.mo25057A();
        if (abstractC18817lMo25057A instanceof C18809d) {
            for (Object obj : ((C18809d) abstractC18817lMo25057A).f60463a) {
                if (obj instanceof C18830y) {
                    String strMo25048d = null;
                    String strMo25048d2 = null;
                    Long lM25072n = null;
                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                        String str = (String) entry.getKey();
                        AbstractC18817l abstractC18817l = (AbstractC18817l) entry.getValue();
                        int iHashCode = str.hashCode();
                        if (iHashCode != 3355) {
                            if (iHashCode != 3373707) {
                                if (iHashCode == 1028554472 && str.equals("created")) {
                                    lM25072n = C18818m.m25072n(C18818m.m25070l(abstractC18817l));
                                }
                            } else if (str.equals("name")) {
                                AbstractC18803B abstractC18803BM25070l = C18818m.m25070l(abstractC18817l);
                                strMo25048d2 = abstractC18803BM25070l instanceof C18828w ? null : abstractC18803BM25070l.mo25048d();
                            }
                        } else if (str.equals("id")) {
                            AbstractC18803B abstractC18803BM25070l2 = C18818m.m25070l(abstractC18817l);
                            strMo25048d = abstractC18803BM25070l2 instanceof C18828w ? null : abstractC18803BM25070l2.mo25048d();
                        }
                    }
                    if (!C5763f.f19450a.contains(strMo25048d)) {
                        arrayList.add(new C5762e(strMo25048d, strMo25048d2, lM25072n));
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f19434b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        List<C5762e> value = (List) obj;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18821p interfaceC18821p = encoder instanceof InterfaceC18821p ? (InterfaceC18821p) encoder : null;
        if (interfaceC18821p == null) {
            throw new IllegalArgumentException("Error with serialization of AppPermissionsData");
        }
        C18810e c18810e = new C18810e();
        for (C5762e c5762e : value) {
            C18831z c18831z = new C18831z();
            String str = c5762e.f19447a;
            if (str != null) {
                c18831z.m25080b(C18818m.m25061c(str), "id");
            }
            String str2 = c5762e.f19448b;
            if (str2 != null) {
                c18831z.m25080b(C18818m.m25061c(str2), "name");
            }
            Long l = c5762e.f19449c;
            if (l != null) {
                c18831z.m25080b(C18818m.m25060b(Long.valueOf(l.longValue())), "created");
            }
            c18810e.m25055a(c18831z.m25079a());
        }
        interfaceC18821p.mo25075E(c18810e.m25056b());
    }
}
