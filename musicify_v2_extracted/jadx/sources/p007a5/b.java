package p007a5;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends n implements l<Context, d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f28770a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(1);
        this.f28770a = context;
    }

    @Override // p308oi.l
    public final d invoke(Context context) {
        Context it = context;
        kotlin.jvm.internal.l.g(it, "it");
        Context context2 = this.f28770a;
        kotlin.jvm.internal.l.g(context2, "context");
        MeasurementManager measurementManager = MeasurementManager.get(context2);
        kotlin.jvm.internal.l.f(measurementManager, "get(context)");
        return new d(measurementManager);
    }
}
