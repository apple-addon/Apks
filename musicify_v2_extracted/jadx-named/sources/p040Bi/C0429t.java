package p040Bi;

import dj.C18167f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p035Bd.C0354c;
import p106Ei.C1162q;
import p106Ei.EnumC1106B;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1168v;
import p168Hi.C1991O;
import p168Hi.C2007c0;
import p168Hi.C2023o;
import p168Hi.C2029u;
import p903uj.C23583j;
import p903uj.EnumC23596p0;
import p938wj.C24724l;
import tj.C23360c;

/* JADX INFO: renamed from: Bi.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0429t {

    /* JADX INFO: renamed from: a */
    public static final C1991O f1538a;

    static {
        C24724l c24724l = C24724l.f84205a;
        C2029u c2029u = new C2029u(C24724l.f84206b, C0428s.f1470f);
        EnumC1140f enumC1140f = EnumC1140f.INTERFACE;
        C18167f c18167fM24177f = C0428s.f1471g.f58406a.m24177f();
        C23360c.a aVar = C23360c.f78045e;
        C1991O c1991o = new C1991O(c2029u, enumC1140f, c18167fM24177f, aVar);
        EnumC1106B enumC1106B = EnumC1106B.ABSTRACT;
        if (enumC1106B == null) {
            C1991O.m3291u(6);
            throw null;
        }
        c1991o.f6471h = enumC1106B;
        C1162q.h hVar = C1162q.f3464e;
        if (hVar == null) {
            C1991O.m3291u(9);
            throw null;
        }
        c1991o.f6472j = hVar;
        List listM568l = C0354c.m568l(C2007c0.m3326Q0(c1991o, EnumC23596p0.IN_VARIANCE, C18167f.m24182o("T"), 0, aVar));
        if (c1991o.f6474l != null) {
            throw new IllegalStateException("Type parameters are already set for " + c1991o.getName());
        }
        ArrayList arrayList = new ArrayList(listM568l);
        c1991o.f6474l = arrayList;
        c1991o.f6473k = new C23583j(c1991o, arrayList, c1991o.f6475x, c1991o.f6476y);
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            C1991O.m3291u(13);
            throw null;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((C2023o) ((InterfaceC1168v) it.next())).m3283V0(c1991o.mo1865m());
        }
        f1538a = c1991o;
    }
}
