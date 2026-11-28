package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class J0 implements p308oi.l<java.lang.Integer, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O.C1744d f36728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f36729b;

    public J0(O.C1744d r1, java.util.ArrayList r2) {
            r0 = this;
            r0.<init>()
            r0.f36728a = r1
            r0.f36729b = r2
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Integer r2) {
            r1 = this;
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.util.ArrayList r0 = r1.f36729b
            java.lang.Object r2 = r0.get(r2)
            O.d r1 = r1.f36728a
            java.lang.Object r1 = r1.invoke(r2)
            return r1
    }
}
