package p047C3;

import android.os.Looper;

/* JADX INFO: renamed from: C3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0522f<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0546t f1735a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0546t f1736b;

    /* JADX INFO: renamed from: c */
    public final a<T> f1737c;

    /* JADX INFO: renamed from: d */
    public T f1738d;

    /* JADX INFO: renamed from: e */
    public T f1739e;

    /* JADX INFO: renamed from: f */
    public int f1740f;

    /* JADX INFO: renamed from: C3.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T> {
        /* JADX INFO: renamed from: a */
        void mo1015a(T t9, T t10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0522f(Object obj, Looper looper, Looper looper2, C0503Q c0503q, a aVar) {
        this.f1735a = c0503q.createHandler(looper, null);
        this.f1736b = c0503q.createHandler(looper2, null);
        this.f1738d = obj;
        this.f1739e = obj;
        this.f1737c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m1013a(Runnable runnable) {
        InterfaceC0546t interfaceC0546t = this.f1735a;
        if (interfaceC0546t.getLooper().getThread().isAlive()) {
            interfaceC0546t.post(runnable);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1014b(T t9) {
        T t10 = this.f1738d;
        this.f1738d = t9;
        if (t10.equals(t9)) {
            return;
        }
        this.f1737c.mo1015a(t10, t9);
    }
}
