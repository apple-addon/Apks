package T1;

import Zf.q;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends n implements l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f20788a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(q qVar) {
        super(1);
        this.f20788a = qVar;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        this.f20788a.cancel(false);
        return Unit.f62964a;
    }
}
