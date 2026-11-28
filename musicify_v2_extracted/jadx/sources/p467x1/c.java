package p467x1;

import android.os.Trace;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends n implements a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f82749a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        super(0);
        this.f82749a = dVar;
    }

    @Override // p308oi.a
    public final Unit invoke() {
        d dVar = this.f82749a;
        dVar.f82756g = null;
        Trace.beginSection("OnPositionedDispatch");
        try {
            dVar.a();
            Unit unit = Unit.f62964a;
            return Unit.f62964a;
        } finally {
            Trace.endSection();
        }
    }
}
