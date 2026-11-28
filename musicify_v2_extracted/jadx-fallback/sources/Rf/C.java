package Rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class C implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ve.l f18248a;

    public C() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f18248a = r0
            return
    }

    public C(Ve.l r1) {
            r0 = this;
            r0.<init>()
            r0.f18248a = r1
            return
    }

    public void a(java.lang.Exception r1) {
            r0 = this;
            Ve.l r0 = r0.f18248a
            if (r0 == 0) goto L7
            r0.c(r1)
        L7:
            return
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            r1.b()     // Catch: java.lang.Exception -> L4
            return
        L4:
            r0 = move-exception
            r1.a(r0)
            return
    }
}
