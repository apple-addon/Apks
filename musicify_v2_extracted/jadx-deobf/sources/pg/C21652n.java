package pg;

import com.google.firebase.messaging.C17804k;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kg.C19941b;
import p269Mg.InterfaceC3744b;
import p269Mg.InterfaceC3745c;
import p269Mg.InterfaceC3746d;
import p835qg.EnumC22827p;

/* JADX INFO: renamed from: pg.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21652n implements InterfaceC3746d, InterfaceC3745c {

    /* JADX INFO: renamed from: a */
    public final HashMap f70282a = new HashMap();

    /* JADX INFO: renamed from: b */
    public ArrayDeque f70283b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    public final EnumC22827p f70284c;

    public C21652n(EnumC22827p enumC22827p) {
        this.f70284c = enumC22827p;
    }

    @Override // p269Mg.InterfaceC3746d
    /* JADX INFO: renamed from: a */
    public final synchronized void mo5755a(InterfaceC3744b interfaceC3744b) {
        interfaceC3744b.getClass();
        if (this.f70282a.containsKey(C19941b.class)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f70282a.get(C19941b.class);
            concurrentHashMap.remove(interfaceC3744b);
            if (concurrentHashMap.isEmpty()) {
                this.f70282a.remove(C19941b.class);
            }
        }
    }

    @Override // p269Mg.InterfaceC3746d
    /* JADX INFO: renamed from: b */
    public final synchronized void mo5756b(Executor executor, InterfaceC3744b interfaceC3744b) {
        try {
            executor.getClass();
            if (!this.f70282a.containsKey(C19941b.class)) {
                this.f70282a.put(C19941b.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f70282a.get(C19941b.class)).put(interfaceC3744b, executor);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p269Mg.InterfaceC3746d
    /* JADX INFO: renamed from: c */
    public final void mo5757c(C17804k c17804k) {
        mo5756b(this.f70284c, c17804k);
    }
}
