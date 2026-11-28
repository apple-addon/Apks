package Y4;

import Nj.O;
import T1.c;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends n implements l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.a<Object> f26685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O f26686b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c.a aVar, O o10) {
        super(1);
        this.f26685a = aVar;
        this.f26686b = o10;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        Throwable th3 = th2;
        c.a<Object> aVar = this.f26685a;
        if (th3 == null) {
            aVar.a(this.f26686b.Y());
        } else if (th3 instanceof CancellationException) {
            aVar.b();
        } else {
            aVar.c(th3);
        }
        return Unit.f62964a;
    }
}
