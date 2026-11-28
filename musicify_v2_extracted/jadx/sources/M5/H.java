package M5;

import J4.W1;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements T1.c.InterfaceC0208c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Executor f12247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f12248b;

    public /* synthetic */ H(Executor executor, p308oi.a aVar) {
        this.f12247a = executor;
        this.f12248b = aVar;
    }

    @Override // T1.c.InterfaceC0208c
    public final Object g(T1.c.a aVar) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        I i10 = new I(atomicBoolean, 0);
        EnumC1648h enumC1648h = EnumC1648h.INSTANCE;
        T1.f<Void> fVar = aVar.f20783c;
        if (fVar != null) {
            fVar.o(i10, enumC1648h);
        }
        this.f12247a.execute(new W1(atomicBoolean, aVar, this.f12248b, 1));
        return Unit.f62964a;
    }
}
