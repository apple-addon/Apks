package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class F0 implements java.util.concurrent.Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Re.G0 f17242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.String f17243b;

    @Override // java.util.concurrent.Callable
    public final java.lang.Object call() {
            r3 = this;
            com.google.android.gms.internal.measurement.Y3 r0 = new com.google.android.gms.internal.measurement.Y3
            Re.L0 r1 = new Re.L0
            Re.G0 r2 = r3.f17242a
            java.lang.String r3 = r3.f17243b
            r1.<init>(r2, r3)
            java.lang.String r3 = "internal.remoteConfig"
            r0.<init>(r3)
            java.util.HashMap r3 = r0.f53815b
            com.google.android.gms.internal.measurement.n5 r2 = new com.google.android.gms.internal.measurement.n5
            r2.<init>(r1)
            java.lang.String r1 = "getValue"
            r3.put(r1, r2)
            return r0
    }
}
