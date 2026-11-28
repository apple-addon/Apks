package p942x1;

import android.os.Trace;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: x1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24853c extends AbstractC19983n implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24854d f84597a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24853c(C24854d c24854d) {
        super(0);
        this.f84597a = c24854d;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        C24854d c24854d = this.f84597a;
        c24854d.f84604g = null;
        Trace.beginSection("OnPositionedDispatch");
        try {
            c24854d.m30903a();
            Unit unit = Unit.f64582a;
            return Unit.f64582a;
        } finally {
            Trace.endSection();
        }
    }
}
