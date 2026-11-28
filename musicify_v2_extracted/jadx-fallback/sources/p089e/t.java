package p089e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f57039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList<p089e.InterfaceC4947c> f57040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlin.jvm.internal.C5267k f57041c;

    public t(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f57039a = r1
            java.util.concurrent.CopyOnWriteArrayList r1 = new java.util.concurrent.CopyOnWriteArrayList
            r1.<init>()
            r0.f57040b = r1
            return
    }

    public void a() {
            r0 = this;
            return
    }

    public abstract void b();

    public void c(p089e.C4946b r1) {
            r0 = this;
            java.lang.String r0 = "backEvent"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void d(p089e.C4946b r1) {
            r0 = this;
            java.lang.String r0 = "backEvent"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public final void e() {
            r1 = this;
            java.util.concurrent.CopyOnWriteArrayList<e.c> r1 = r1.f57040b
            java.util.Iterator r1 = r1.iterator()
        L6:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r1.next()
            e.c r0 = (p089e.InterfaceC4947c) r0
            r0.cancel()
            goto L6
        L16:
            return
    }

    public final void f(boolean r1) {
            r0 = this;
            r0.f57039a = r1
            kotlin.jvm.internal.k r0 = r0.f57041c
            if (r0 == 0) goto L9
            r0.invoke()
        L9:
            return
    }
}
