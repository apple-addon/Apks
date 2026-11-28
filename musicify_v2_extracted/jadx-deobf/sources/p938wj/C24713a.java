package p938wj;

import bi.C10085x;
import dj.C18167f;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1162q;
import p106Ei.EnumC1106B;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1152l;
import p127Fi.InterfaceC1441g;
import p129G.C1477b;
import p168Hi.C2023o;
import p168Hi.C2025q;
import p782nj.InterfaceC20897l;
import p903uj.AbstractC23578g0;
import p903uj.C23586k0;
import p918vj.AbstractC23843g;
import tj.C23360c;

/* JADX INFO: renamed from: wj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24713a extends C2025q {
    /* JADX WARN: Illegal instructions before constructor call */
    public C24713a(C18167f c18167f) {
        C24724l c24724l = C24724l.f84205a;
        C24717e c24717e = C24724l.f84206b;
        EnumC1106B enumC1106B = EnumC1106B.OPEN;
        EnumC1140f enumC1140f = EnumC1140f.CLASS;
        List list = C10085x.f36819a;
        InterfaceC1133b0.a aVar = InterfaceC1133b0.f3439a;
        super(c24717e, c18167f, enumC1106B, enumC1140f, list, C23360c.f78045e);
        C2023o c2023o = new C2023o(this, null, InterfaceC1441g.a.f4468a, true, InterfaceC1132b.a.DECLARATION, aVar);
        c2023o.m3350Y0(list, C1162q.f3463d);
        C24719g c24719gM30715b = C24724l.m30715b(EnumC24720h.SCOPE_FOR_ERROR_CLASS, c2023o.getName().f58414a, "");
        EnumC24723k enumC24723k = EnumC24723k.ERROR_CLASS;
        c2023o.f6408g = new C24721i(C24724l.m30717d(enumC24723k, new String[0]), c24719gM30715b, enumC24723k, list, false, new String[0]);
        m3354U(c24719gM30715b, C1477b.m2539m(c2023o), c2023o);
    }

    @Override // p168Hi.AbstractC2008d, p106Ei.InterfaceC1137d0
    /* JADX INFO: renamed from: b */
    public final InterfaceC1152l mo1847b(C23586k0 substitutor) {
        C19981l.m26525g(substitutor, "substitutor");
        return this;
    }

    @Override // p168Hi.AbstractC2008d, p168Hi.AbstractC1986J
    /* JADX INFO: renamed from: o */
    public final InterfaceC20897l mo3287o(AbstractC23578g0 abstractC23578g0, AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return C24724l.m30715b(EnumC24720h.SCOPE_FOR_ERROR_CLASS, getName().f58414a, abstractC23578g0.toString());
    }

    @Override // p168Hi.C2025q
    public final String toString() {
        String strM24185e = getName().m24185e();
        C19981l.m26524f(strM24185e, "asString(...)");
        return strM24185e;
    }

    @Override // p168Hi.AbstractC2008d
    /* JADX INFO: renamed from: y */
    public final InterfaceC1138e mo1847b(C23586k0 substitutor) {
        C19981l.m26525g(substitutor, "substitutor");
        return this;
    }
}
