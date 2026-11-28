package p559b1;

import kotlin.Unit;
import p478X0.InterfaceC7568e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: b1.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9748i {

    /* JADX INFO: renamed from: a */
    public C9742c.a f35475a;

    /* JADX INFO: renamed from: a */
    public abstract void mo14043a(InterfaceC7568e interfaceC7568e);

    /* JADX INFO: renamed from: b */
    public InterfaceC21233l<AbstractC9748i, Unit> mo14044b() {
        return this.f35475a;
    }

    /* JADX INFO: renamed from: c */
    public final void m14063c() {
        InterfaceC21233l<AbstractC9748i, Unit> interfaceC21233lMo14044b = mo14044b();
        if (interfaceC21233lMo14044b != null) {
            interfaceC21233lMo14044b.invoke(this);
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo14045d(C9742c.a aVar) {
        this.f35475a = aVar;
    }
}
