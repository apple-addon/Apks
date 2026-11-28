package p007a5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.n implements p308oi.l<android.content.Context, p007a5.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f28770a;

    public b(android.content.Context r1) {
            r0 = this;
            r0.f28770a = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final p007a5.d invoke(android.content.Context r2) {
            r1 = this;
            android.content.Context r2 = (android.content.Context) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            a5.d r2 = new a5.d
            java.lang.String r0 = "context"
            android.content.Context r1 = r1.f28770a
            kotlin.jvm.internal.l.g(r1, r0)
            android.adservices.measurement.MeasurementManager r1 = A1.C0938b.a(r1)
            java.lang.String r0 = "get(context)"
            kotlin.jvm.internal.l.f(r1, r0)
            r2.<init>(r1)
            return r2
    }
}
