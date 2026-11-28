package K2;

import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends kotlin.jvm.internal.n implements p308oi.p<Z.a<Object>, Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G f9913a = new G(2);

    @Override // p308oi.p
    public final Unit invoke(Z.a<Object> aVar, Throwable th2) {
        Z.a<Object> msg = aVar;
        Throwable cancellationException = th2;
        kotlin.jvm.internal.l.g(msg, "msg");
        if (cancellationException == null) {
            cancellationException = new CancellationException("DataStore scope was cancelled before updateData could complete");
        }
        msg.f9971b.t(cancellationException);
        return Unit.f62964a;
    }
}
