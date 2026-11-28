package p544a5;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: a5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8410b extends AbstractC19983n implements InterfaceC21233l<Context, C8412d> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f29179a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8410b(Context context) {
        super(1);
        this.f29179a = context;
    }

    @Override // p803oi.InterfaceC21233l
    public final C8412d invoke(Context context) {
        Context it = context;
        C19981l.m26525g(it, "it");
        Context context2 = this.f29179a;
        C19981l.m26525g(context2, "context");
        MeasurementManager measurementManager = MeasurementManager.get(context2);
        C19981l.m26524f(measurementManager, "get(context)");
        return new C8412d(measurementManager);
    }
}
