package Pe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends Pe.AbstractC1818b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ve.l f15418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Pe.C1817a f15419b;

    public g(Pe.C1817a r1, Ve.l r2) {
            r0 = this;
            r0.f15419b = r1
            r0.f15418a = r2
            r0.<init>()
            return
    }

    @Override // Pe.AbstractC1818b
    public final void a(com.google.android.gms.location.LocationResult r2) {
            r1 = this;
            java.util.List<android.location.Location> r2 = r2.f54203a
            int r0 = r2.size()
            if (r0 != 0) goto La
            r2 = 0
            goto L12
        La:
            int r0 = r0 + (-1)
            java.lang.Object r2 = r2.get(r0)
            android.location.Location r2 = (android.location.Location) r2
        L12:
            Ve.l r0 = r1.f15418a
            r0.d(r2)
            Pe.a r2 = r1.f15419b
            r2.f(r1)
            return
    }
}
