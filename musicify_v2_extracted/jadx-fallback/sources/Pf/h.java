package Pf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ve.l f15436a;

    public h() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f15436a = r0
            return
    }

    public h(Ve.l r1) {
            r0 = this;
            r0.<init>()
            r0.f15436a = r1
            return
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            r1.a()     // Catch: java.lang.Exception -> L4
            return
        L4:
            r0 = move-exception
            Ve.l r1 = r1.f15436a
            if (r1 == 0) goto Lc
            r1.c(r0)
        Lc:
            return
    }
}
