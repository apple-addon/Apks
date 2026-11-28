package p354Qi;

import ai.C8530g;
import ai.InterfaceC8527d;
import bi.C10085x;
import dj.C18164c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p106Ei.InterfaceC1119O;
import p231Ki.C3349D;
import p375Ri.C5483z;
import p803oi.InterfaceC21233l;
import tj.C23360c;
import tj.InterfaceC23358a;

/* JADX INFO: renamed from: Qi.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4818h implements InterfaceC1119O {

    /* JADX INFO: renamed from: a */
    public final C4819i f16104a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC23358a<C18164c, C5483z> f16105b;

    public C4818h(C4813c c4813c) {
        this.f16104a = new C4819i(c4813c, InterfaceC4821k.a.f16115a, new C8530g(null));
        this.f16105b = c4813c.f16071a.m29657d();
    }

    @Override // p106Ei.InterfaceC1119O
    /* JADX INFO: renamed from: a */
    public final boolean mo1826a(C18164c fqName) {
        C19981l.m26525g(fqName, "fqName");
        this.f16104a.f16106a.f16072b.getClass();
        new C3349D(fqName);
        return false;
    }

    @Override // p106Ei.InterfaceC1114J
    @InterfaceC8527d
    /* JADX INFO: renamed from: b */
    public final List<C5483z> mo1824b(C18164c fqName) {
        C19981l.m26525g(fqName, "fqName");
        return C0354c.m568l(m7092d(fqName));
    }

    @Override // p106Ei.InterfaceC1119O
    /* JADX INFO: renamed from: c */
    public final void mo1827c(C18164c fqName, ArrayList arrayList) {
        C19981l.m26525g(fqName, "fqName");
        arrayList.add(m7092d(fqName));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final C5483z m7092d(C18164c fqName) throws Throwable {
        this.f16104a.f16106a.f16072b.getClass();
        C19981l.m26525g(fqName, "fqName");
        C4817g c4817g = new C4817g(this, new C3349D(fqName));
        C23360c.b bVar = (C23360c.b) this.f16105b;
        bVar.getClass();
        V vInvoke = bVar.invoke(new C23360c.e(fqName, c4817g));
        if (vInvoke != 0) {
            return (C5483z) vInvoke;
        }
        C23360c.b.m29661a(3);
        throw null;
    }

    @Override // p106Ei.InterfaceC1114J
    /* JADX INFO: renamed from: s */
    public final Collection mo1825s(C18164c fqName, InterfaceC21233l interfaceC21233l) {
        C19981l.m26525g(fqName, "fqName");
        List<C18164c> listInvoke = m7092d(fqName).f18693x.invoke();
        if (listInvoke == null) {
            listInvoke = C10085x.f36819a;
        }
        return listInvoke;
    }

    public final String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.f16104a.f16106a.f16085o;
    }
}
