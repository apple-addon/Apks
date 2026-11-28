package p057cb;

/* JADX INFO: renamed from: cb.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3157d0 implements p308oi.a<kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M0.q<p079db.a> f36958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f36959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p079db.a f36960c;

    public C3157d0(M0.q<p079db.a> r1, int r2, p079db.a r3) {
            r0 = this;
            r0.<init>()
            r0.f36958a = r1
            r0.f36959b = r2
            r0.f36960c = r3
            return
    }

    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r8 = this;
            db.a r0 = r8.f36960c
            boolean r1 = r0.f56689e
            r6 = r1 ^ 1
            java.lang.String r1 = "id"
            java.lang.String r3 = r0.f56685a
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "title"
            java.lang.String r4 = r0.f56686b
            kotlin.jvm.internal.l.g(r4, r1)
            db.a r2 = new db.a
            java.lang.String r5 = r0.f56687c
            java.lang.String r7 = r0.f56688d
            r2.<init>(r3, r4, r5, r6, r7)
            M0.q<db.a> r0 = r8.f36958a
            int r8 = r8.f36959b
            r0.set(r8, r2)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
