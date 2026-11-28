package p258M5;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import p196J4.RunnableC2650W1;
import p399T1.C6265c;
import p399T1.C6268f;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: M5.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3620H implements C6265c.c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Executor f12399a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f12400b;

    public /* synthetic */ C3620H(Executor executor, InterfaceC21222a interfaceC21222a) {
        this.f12399a = executor;
        this.f12400b = interfaceC21222a;
    }

    @Override // p399T1.C6265c.c
    /* JADX INFO: renamed from: g */
    public final Object mo833g(C6265c.a aVar) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        RunnableC3621I runnableC3621I = new RunnableC3621I(atomicBoolean, 0);
        EnumC3629h enumC3629h = EnumC3629h.INSTANCE;
        C6268f<Void> c6268f = aVar.f21046c;
        if (c6268f != null) {
            c6268f.mo8594o(runnableC3621I, enumC3629h);
        }
        this.f12399a.execute(new RunnableC2650W1(atomicBoolean, aVar, this.f12400b, 1));
        return Unit.f64582a;
    }
}
