package p215K2;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K2.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3090G extends AbstractC19983n implements InterfaceC21237p<AbstractC3108Z.a<Object>, Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public static final C3090G f10025a = new C3090G(2);

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(AbstractC3108Z.a<Object> aVar, Throwable th2) {
        AbstractC3108Z.a<Object> msg = aVar;
        Throwable cancellationException = th2;
        C19981l.m26525g(msg, "msg");
        if (cancellationException == null) {
            cancellationException = new CancellationException("DataStore scope was cancelled before updateData could complete");
        }
        msg.f10083b.mo6252t(cancellationException);
        return Unit.f64582a;
    }
}
