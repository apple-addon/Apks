package p468x2;

/* JADX INFO: renamed from: x2.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6766j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Runnable f82867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList<p468x2.InterfaceC6767k> f82868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashMap f82869c;

    /* JADX INFO: renamed from: x2.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.lifecycle.AbstractC2922u f82870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p468x2.C6765i f82871b;

        public a(androidx.lifecycle.AbstractC2922u r1, p468x2.C6765i r2) {
                r0 = this;
                r0.<init>()
                r0.f82870a = r1
                r0.f82871b = r2
                r1.a(r2)
                return
        }
    }

    public C6766j(java.lang.Runnable r2) {
            r1 = this;
            r1.<init>()
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r1.f82868b = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f82869c = r0
            r1.f82867a = r2
            return
    }

    public final void a(p468x2.InterfaceC6767k r3) {
            r2 = this;
            java.util.concurrent.CopyOnWriteArrayList<x2.k> r0 = r2.f82868b
            r0.remove(r3)
            java.util.HashMap r0 = r2.f82869c
            java.lang.Object r3 = r0.remove(r3)
            x2.j$a r3 = (p468x2.C6766j.a) r3
            if (r3 == 0) goto L19
            androidx.lifecycle.u r0 = r3.f82870a
            x2.i r1 = r3.f82871b
            r0.d(r1)
            r0 = 0
            r3.f82871b = r0
        L19:
            java.lang.Runnable r2 = r2.f82867a
            r2.run()
            return
    }
}
