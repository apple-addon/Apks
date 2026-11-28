package p453w7;

/* JADX INFO: renamed from: w7.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6577n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f80512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f80513b;

    public /* synthetic */ C6577n(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f80512a = r2
            r0.f80513b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f80512a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            z0.t0 r1 = r1.f80513b
            r1.setValue(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        Lf:
            z0.t0 r1 = r1.f80513b
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r1 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r1
            boolean r1 = Ta.a0.e(r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }
}
