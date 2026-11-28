package p245le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 implements ke.h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p016ae.l f64419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p245le.r f64420b;

    public f0(p245le.r r1, p016ae.l r2) {
            r0 = this;
            r0.<init>()
            r0.f64419a = r2
            java.util.Objects.requireNonNull(r1)
            r0.f64420b = r1
            return
    }

    @Override // ke.h.a
    public final void a(com.google.android.gms.common.api.Status r1) {
            r0 = this;
            le.r r1 = r0.f64420b
            java.util.Map r1 = r1.f64451a
            ae.l r0 = r0.f64419a
            r1.remove(r0)
            return
    }
}
