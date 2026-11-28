package p375Ri;

import bi.C10060L;
import dj.C18163b;
import dj.C18164c;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p084Di.C0881d;
import p106Ei.C1167u;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1150k;
import p231Ki.C3375t;
import p354Qi.C4813c;
import p354Qi.C4819i;
import p435Ui.InterfaceC6840a;
import p515Yi.C7997b;
import p515Yi.C8003h;
import p515Yi.C8008m;
import p782nj.InterfaceC20900o;
import p803oi.InterfaceC21222a;
import p838qj.C22835F;
import p838qj.C22858n;
import p903uj.AbstractC23607z;
import p938wj.C24724l;
import p938wj.EnumC24723k;
import sj.C23219j;

/* JADX INFO: renamed from: Ri.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5464g implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18622a;

    /* JADX INFO: renamed from: b */
    public final Object f18623b;

    public /* synthetic */ C5464g(Object obj, int i10) {
        this.f18622a = i10;
        this.f18623b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f18622a) {
            case 0:
                C5466i c5466i = (C5466i) this.f18623b;
                C18164c c18164cMo2473c = c5466i.mo2473c();
                InterfaceC6840a interfaceC6840a = c5466i.f18628b;
                if (c18164cMo2473c == null) {
                    return C24724l.m30716c(EnumC24723k.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, interfaceC6840a.toString());
                }
                C4819i c4819i = c5466i.f18627a;
                InterfaceC1138e interfaceC1138eM1543b = C0881d.m1543b(c18164cMo2473c, c4819i.f16106a.f16085o.f6462d);
                if (interfaceC1138eM1543b == null) {
                    C3375t c3375tMo5240p = interfaceC6840a.mo5240p();
                    C4813c c4813c = c4819i.f16106a;
                    interfaceC1138eM1543b = c4813c.f16081k.m29441d(c3375tMo5240p);
                    if (interfaceC1138eM1543b == null) {
                        interfaceC1138eM1543b = C1167u.m1966c(c4813c.f16085o, new C18163b(c18164cMo2473c.m24169b(), c18164cMo2473c.f58406a.m24177f()), c4813c.f16074d.m9948c().f76166l);
                    }
                }
                return interfaceC1138eM1543b.mo1865m();
            default:
                C23219j.c cVar = (C23219j.c) this.f18623b;
                cVar.getClass();
                HashSet hashSet = new HashSet();
                C23219j c23219j = C23219j.this;
                Iterator<AbstractC23607z> it = c23219j.f77456H.mo3337b().iterator();
                while (it.hasNext()) {
                    for (InterfaceC1150k interfaceC1150k : InterfaceC20900o.a.m27462a(it.next().mo8499l(), null, 3)) {
                        if ((interfaceC1150k instanceof InterfaceC1131a0) || (interfaceC1150k instanceof InterfaceC1124U)) {
                            hashSet.add(((InterfaceC1132b) interfaceC1150k).getName());
                        }
                    }
                }
                C7997b c7997b = c23219j.f77467e;
                List<C8003h> list = c7997b.f27410Q;
                C19981l.m26524f(list, "getFunctionList(...)");
                Iterator<T> it2 = list.iterator();
                while (true) {
                    boolean zHasNext = it2.hasNext();
                    C22858n c22858n = c23219j.f77474x;
                    if (!zHasNext) {
                        List<C8008m> list2 = c7997b.f27411T;
                        C19981l.m26524f(list2, "getPropertyList(...)");
                        Iterator<T> it3 = list2.iterator();
                        while (it3.hasNext()) {
                            hashSet.add(C22835F.m29144b(c22858n.f76177b, ((C8008m) it3.next()).f27613f));
                        }
                        return C10060L.m14338u(hashSet, hashSet);
                    }
                    hashSet.add(C22835F.m29144b(c22858n.f76177b, ((C8003h) it2.next()).f27545f));
                }
                break;
        }
    }
}
