package Z7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Z7.d.a<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Z7.a f28229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.e0.a f28230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Z7.d f28231e;

    public b(Z7.d r1, int r2, int r3, Z7.a r4, androidx.paging.e0.a r5) {
            r0 = this;
            r0.<init>()
            r0.f28231e = r1
            r0.f28227a = r2
            r0.f28228b = r3
            r0.f28229c = r4
            r0.f28230d = r5
            return
    }

    @Override // Z7.d.a
    public final void b(java.util.List<java.lang.Object> r4) {
            r3 = this;
            int r0 = r3.f28227a
            if (r0 == 0) goto L11
            int r4 = r3.f28228b
            int r4 = r4 - r0
            Z7.a r0 = r3.f28229c
            r1 = 0
            Z7.d r3 = r3.f28231e
            r2 = 0
            r3.p(r2, r4, r0, r1)
            return
        L11:
            androidx.paging.e0$a r3 = r3.f28230d
            r3.b(r0, r4)
            return
    }
}
