package N2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.n implements p308oi.a<java.io.File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f12663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N2.c f12664b;

    public b(android.content.Context r1, N2.c r2) {
            r0 = this;
            r0.f12663a = r1
            r0.f12664b = r2
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final java.io.File invoke() {
            r2 = this;
            android.content.Context r0 = r2.f12663a
            java.lang.String r1 = "applicationContext"
            kotlin.jvm.internal.l.f(r0, r1)
            N2.c r2 = r2.f12664b
            java.lang.String r2 = r2.f12665a
            java.io.File r2 = Jc.a.d(r0, r2)
            return r2
    }
}
