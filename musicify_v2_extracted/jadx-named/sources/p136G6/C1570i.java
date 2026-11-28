package p136G6;

import java.util.HashSet;
import p017Ah.InterfaceC0136b;
import p072D6.AbstractC0794a;
import p083Dh.InterfaceC0873e;
import p094E6.C1002a;

/* JADX INFO: renamed from: G6.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1570i implements InterfaceC0873e<InterfaceC0136b> {

    /* JADX INFO: renamed from: a */
    public final AbstractC0794a<?> f5101a;

    /* JADX INFO: renamed from: b */
    public final C1002a f5102b;

    public C1570i(AbstractC0794a<?> abstractC0794a, C1002a c1002a) {
        this.f5101a = abstractC0794a;
        this.f5102b = c1002a;
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(InterfaceC0136b interfaceC0136b) throws Throwable {
        this.f5101a.m1453p();
        this.f5101a.mo1456s(interfaceC0136b);
        C1002a c1002a = this.f5102b;
        AbstractC0794a<?> abstractC0794a = this.f5101a;
        synchronized (c1002a) {
            if (!((HashSet) c1002a.f3203a).contains(abstractC0794a)) {
                ((HashSet) c1002a.f3203a).add(abstractC0794a);
            }
        }
    }
}
