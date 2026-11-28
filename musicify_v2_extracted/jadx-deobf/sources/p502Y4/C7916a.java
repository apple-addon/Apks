package p502Y4;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p292Nj.C4068O;
import p399T1.C6265c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Y4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7916a extends AbstractC19983n implements InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6265c.a<Object> f27046a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4068O f27047b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7916a(C6265c.a aVar, C4068O c4068o) {
        super(1);
        this.f27046a = aVar;
        this.f27047b = c4068o;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        Throwable th3 = th2;
        C6265c.a<Object> aVar = this.f27046a;
        if (th3 == null) {
            aVar.m8605a(this.f27047b.m6285Y());
        } else if (th3 instanceof CancellationException) {
            aVar.m8606b();
        } else {
            aVar.m8607c(th3);
        }
        return Unit.f64582a;
    }
}
