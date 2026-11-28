package N1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.D f12659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12660b;

    public /* synthetic */ a(kotlin.jvm.internal.D r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f12659a = r1
            r0.f12660b = r2
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            java.util.List<java.lang.String> r0 = N1.b.f12661a
            kotlin.jvm.internal.D r1 = r4.f12659a
            int r2 = r1.f62967a
            int r3 = r2 + 1
            r1.f62967a = r3
            int r4 = r4.f12660b
            int r2 = r2 % r4
            java.lang.Object r4 = r0.get(r2)
            java.lang.String r4 = (java.lang.String) r4
            return r4
    }
}
