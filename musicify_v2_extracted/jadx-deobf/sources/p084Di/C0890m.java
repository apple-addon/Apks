package p084Di;

import java.util.List;
import p035Bd.C0354c;
import p127Fi.C1440f;
import p127Fi.C1442h;
import p127Fi.InterfaceC1441g;
import p803oi.InterfaceC21222a;
import p903uj.AbstractC23578g0;
import p903uj.C23586k0;
import p980yi.C25457Z;

/* JADX INFO: renamed from: Di.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0890m implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2944a;

    /* JADX INFO: renamed from: b */
    public final Object f2945b;

    public /* synthetic */ C0890m(Object obj, int i10) {
        this.f2944a = i10;
        this.f2945b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f2944a) {
            case 0:
                List listM568l = C0354c.m568l(C1440f.m2477a(((C0897t) this.f2945b).f2957a.f6462d, "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", "", "WARNING"));
                return listM568l.isEmpty() ? InterfaceC1441g.a.f4468a : new C1442h(listM568l);
            case 1:
                AbstractC23578g0 abstractC23578g0M29939g = ((C23586k0) this.f2945b).m29939g();
                abstractC23578g0M29939g.getClass();
                return C23586k0.m29936e(abstractC23578g0M29939g);
            default:
                return ((C25457Z) this.f2945b).m31596v();
        }
    }
}
