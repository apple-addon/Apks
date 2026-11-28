package p195j3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.session.SessionManagerImpl", f = "SessionManager.kt", l = {233, 170}, m = "runWithLock$suspendImpl", v = 1)
public final class m<T> extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f60087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p308oi.p f60088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Zj.c f60089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f60090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p195j3.r f60091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f60092f;

    public m(p195j3.r r1, p150gi.c r2) {
            r0 = this;
            r0.f60091e = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f60090d = r2
            int r2 = r1.f60092f
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f60092f = r2
            j3.r r2 = r1.f60091e
            r0 = 0
            java.lang.Object r1 = p195j3.r.b(r2, r0, r1)
            return r1
    }
}
