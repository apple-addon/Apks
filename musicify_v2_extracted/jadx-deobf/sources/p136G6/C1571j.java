package p136G6;

import java.util.HashSet;
import p072D6.AbstractC0794a;
import p083Dh.InterfaceC0869a;
import p094E6.C1002a;

/* JADX INFO: renamed from: G6.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1571j implements InterfaceC0869a {

    /* JADX INFO: renamed from: a */
    public final AbstractC0794a<?> f5103a;

    /* JADX INFO: renamed from: b */
    public final C1002a f5104b;

    public C1571j(AbstractC0794a<?> abstractC0794a, C1002a c1002a) {
        this.f5103a = abstractC0794a;
        this.f5104b = c1002a;
    }

    @Override // p083Dh.InterfaceC0869a
    public final void run() throws Exception {
        this.f5103a.m1453p();
        AbstractC0794a<?> abstractC0794a = this.f5103a;
        C1002a c1002a = this.f5104b;
        synchronized (c1002a) {
            HashSet hashSet = (HashSet) c1002a.f3203a;
            if (hashSet.contains(abstractC0794a)) {
                hashSet.remove(abstractC0794a);
            }
            abstractC0794a.m1453p();
            synchronized (c1002a) {
                ((HashSet) c1002a.f3203a).size();
            }
        }
    }
}
