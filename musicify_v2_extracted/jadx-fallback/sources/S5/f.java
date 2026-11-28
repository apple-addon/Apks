package S5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class f<T> extends S5.i<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final S5.e f19123f;

    public f(android.content.Context r1, V5.c r2) {
            r0 = this;
            r0.<init>(r1, r2)
            S5.e r1 = new S5.e
            r1.<init>(r0)
            r0.f19123f = r1
            return
    }

    @Override // S5.i
    public final void c() {
            r2 = this;
            M5.r r0 = M5.r.a()
            int r1 = S5.g.f19124a
            r0.getClass()
            android.content.IntentFilter r0 = r2.e()
            android.content.Context r1 = r2.f19129b
            S5.e r2 = r2.f19123f
            r1.registerReceiver(r2, r0)
            return
    }

    @Override // S5.i
    public final void d() {
            r2 = this;
            M5.r r0 = M5.r.a()
            int r1 = S5.g.f19124a
            r0.getClass()
            S5.e r0 = r2.f19123f
            android.content.Context r2 = r2.f19129b
            r2.unregisterReceiver(r0)
            return
    }

    public abstract android.content.IntentFilter e();

    public abstract void f(android.content.Intent r1);
}
