package C3;

import android.os.Looper;

/* JADX INFO: renamed from: C3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0988f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1001t f1741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1001t f1742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a<T> f1743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public T f1744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public T f1745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1746f;

    /* JADX INFO: renamed from: C3.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T> {
        void a(T t9, T t10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0988f(Object obj, Looper looper, Looper looper2, Q q2, a aVar) {
        this.f1741a = q2.createHandler(looper, null);
        this.f1742b = q2.createHandler(looper2, null);
        this.f1744d = obj;
        this.f1745e = obj;
        this.f1743c = aVar;
    }

    public final void a(Runnable runnable) {
        InterfaceC1001t interfaceC1001t = this.f1741a;
        if (interfaceC1001t.getLooper().getThread().isAlive()) {
            interfaceC1001t.post(runnable);
        }
    }

    public final void b(T t9) {
        T t10 = this.f1744d;
        this.f1744d = t9;
        if (t10.equals(t9)) {
            return;
        }
        this.f1743c.a(t10, t9);
    }
}
