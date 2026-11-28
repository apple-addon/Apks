package p168Hi;

import java.util.Collection;
import java.util.Iterator;
import p085Dj.C0907d;
import p106Ei.InterfaceC1168v;
import p803oi.InterfaceC21222a;
import p903uj.C23586k0;

/* JADX INFO: renamed from: Hi.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1978B implements InterfaceC21222a<Collection<InterfaceC1168v>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23586k0 f6385a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC1980D f6386b;

    public C1978B(AbstractC1980D abstractC1980D, C23586k0 c23586k0) {
        this.f6386b = abstractC1980D;
        this.f6385a = c23586k0;
    }

    @Override // p803oi.InterfaceC21222a
    public final Collection<InterfaceC1168v> invoke() {
        C0907d c0907d = new C0907d();
        Iterator<? extends InterfaceC1168v> it = this.f6386b.mo1857k().iterator();
        while (it.hasNext()) {
            c0907d.add(it.next().mo1847b(this.f6385a));
        }
        return c0907d;
    }
}
