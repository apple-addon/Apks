package dk;

import bi.C10075n;
import ci.C10360c;
import ci.C10363f;
import fk.C18550g0;
import fk.C18552h0;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p149Gj.C1728s;
import p150H.C1787a;
import p569bk.InterfaceC10091c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: dk.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18180h {
    /* JADX INFO: renamed from: a */
    public static final C18550g0 m24204a(String str, AbstractC18176d kind) {
        C19981l.m26525g(kind, "kind");
        if (C1708A.m2860Q(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        Object it = ((C10363f) C18552h0.f59870a.values()).iterator();
        while (((C10360c.d) it).hasNext()) {
            InterfaceC10091c interfaceC10091c = (InterfaceC10091c) ((C10360c.f) it).next();
            if (str.equals(interfaceC10091c.getDescriptor().mo24201h())) {
                StringBuilder sbM3022h = C1787a.m3022h("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name ", str, " there already exists ");
                sbM3022h.append(C19965G.f64588a.mo26494b(interfaceC10091c.getClass()).mo26515i());
                sbM3022h.append(".\n                Please refer to SerialDescriptor documentation for additional information.\n            ");
                throw new IllegalArgumentException(C1728s.m2962l(sbM3022h.toString()));
            }
        }
        return new C18550g0(str, kind);
    }

    /* JADX INFO: renamed from: b */
    public static C18178f m24205b(String str, InterfaceC18177e[] interfaceC18177eArr) {
        if (C1708A.m2860Q(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        C18173a c18173a = new C18173a(str);
        Unit unit = Unit.f64582a;
        return new C18178f(str, AbstractC18182j.a.f58488a, c18173a.f58453c.size(), C10075n.m14379m0(interfaceC18177eArr), c18173a);
    }

    /* JADX INFO: renamed from: c */
    public static final C18178f m24206c(String serialName, AbstractC18181i kind, InterfaceC18177e[] interfaceC18177eArr, InterfaceC21233l interfaceC21233l) {
        C19981l.m26525g(serialName, "serialName");
        C19981l.m26525g(kind, "kind");
        if (C1708A.m2860Q(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (kind.equals(AbstractC18182j.a.f58488a)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        C18173a c18173a = new C18173a(serialName);
        interfaceC21233l.invoke(c18173a);
        return new C18178f(serialName, kind, c18173a.f58453c.size(), C10075n.m14379m0(interfaceC18177eArr), c18173a);
    }
}
