package p089e;

import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends n implements a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f57032a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(i iVar) {
        super(0);
        this.f57032a = iVar;
    }

    @Override // p308oi.a
    public final Unit invoke() {
        this.f57032a.reportFullyDrawn();
        return Unit.f62964a;
    }
}
