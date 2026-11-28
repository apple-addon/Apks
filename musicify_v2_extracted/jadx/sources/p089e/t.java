package p089e;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f57039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList<InterfaceC4947c> f57040b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C5267k f57041c;

    public t(boolean z10) {
        this.f57039a = z10;
    }

    public abstract void b();

    public void c(C4946b backEvent) {
        l.g(backEvent, "backEvent");
    }

    public void d(C4946b backEvent) {
        l.g(backEvent, "backEvent");
    }

    public final void e() {
        Iterator<T> it = this.f57040b.iterator();
        while (it.hasNext()) {
            ((InterfaceC4947c) it.next()).cancel();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.internal.k, oi.a] */
    public final void f(boolean z10) {
        this.f57039a = z10;
        ?? r10 = this.f57041c;
        if (r10 != 0) {
            r10.invoke();
        }
    }

    public void a() {
    }
}
