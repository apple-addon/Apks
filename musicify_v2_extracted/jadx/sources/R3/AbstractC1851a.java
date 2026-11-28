package R3;

import J3.R0;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: R3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1851a implements InterfaceC1871v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<InterfaceC1871v.c> f16701a = new ArrayList<>(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet<InterfaceC1871v.c> f16702b = new HashSet<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z.a f16703c = new z.a(new CopyOnWriteArrayList(), 0, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.j.a f16704d = new androidx.media3.exoplayer.drm.j.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Looper f16705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p509z3.M f16706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public R0 f16707g;

    @Override // R3.InterfaceC1871v
    public final void a(InterfaceC1871v.c cVar) {
        this.f16705e.getClass();
        HashSet<InterfaceC1871v.c> hashSet = this.f16702b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(cVar);
        if (zIsEmpty) {
            q();
        }
    }

    @Override // R3.InterfaceC1871v
    public final void c(InterfaceC1871v.c cVar, F3.C c10, R0 r10) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f16705e;
        F3.m.n(looper == null || looper == looperMyLooper);
        this.f16707g = r10;
        p509z3.M m10 = this.f16706f;
        this.f16701a.add(cVar);
        if (this.f16705e == null) {
            this.f16705e = looperMyLooper;
            this.f16702b.add(cVar);
            r(c10);
        } else if (m10 != null) {
            a(cVar);
            cVar.a(this, m10);
        }
    }

    @Override // R3.InterfaceC1871v
    public final void d(InterfaceC1871v.c cVar) {
        ArrayList<InterfaceC1871v.c> arrayList = this.f16701a;
        arrayList.remove(cVar);
        if (!arrayList.isEmpty()) {
            m(cVar);
            return;
        }
        this.f16705e = null;
        this.f16706f = null;
        this.f16707g = null;
        this.f16702b.clear();
        t();
    }

    @Override // R3.InterfaceC1871v
    public final void e(Handler handler, androidx.media3.exoplayer.drm.j jVar) {
        handler.getClass();
        androidx.media3.exoplayer.drm.j.a aVar = this.f16704d;
        aVar.getClass();
        androidx.media3.exoplayer.drm.j.a.C0376a c0376a = new androidx.media3.exoplayer.drm.j.a.C0376a();
        c0376a.f31944a = handler;
        c0376a.f31945b = jVar;
        aVar.f31943c.add(c0376a);
    }

    @Override // R3.InterfaceC1871v
    public final void f(androidx.media3.exoplayer.drm.j jVar) {
        CopyOnWriteArrayList<androidx.media3.exoplayer.drm.j.a.C0376a> copyOnWriteArrayList = this.f16704d.f31943c;
        for (androidx.media3.exoplayer.drm.j.a.C0376a c0376a : copyOnWriteArrayList) {
            if (c0376a.f31945b == jVar) {
                copyOnWriteArrayList.remove(c0376a);
            }
        }
    }

    @Override // R3.InterfaceC1871v
    public final void m(InterfaceC1871v.c cVar) {
        HashSet<InterfaceC1871v.c> hashSet = this.f16702b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(cVar);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        p();
    }

    @Override // R3.InterfaceC1871v
    public final void n(z zVar) {
        CopyOnWriteArrayList<z.a.C0185a> copyOnWriteArrayList = this.f16703c.f16844c;
        for (z.a.C0185a c0185a : copyOnWriteArrayList) {
            if (c0185a.f16846b == zVar) {
                copyOnWriteArrayList.remove(c0185a);
            }
        }
    }

    @Override // R3.InterfaceC1871v
    public final void o(Handler handler, z zVar) {
        handler.getClass();
        z.a aVar = this.f16703c;
        aVar.getClass();
        z.a.C0185a c0185a = new z.a.C0185a();
        c0185a.f16845a = handler;
        c0185a.f16846b = zVar;
        aVar.f16844c.add(c0185a);
    }

    public abstract void r(F3.C c10);

    public final void s(p509z3.M m10) {
        this.f16706f = m10;
        Iterator<InterfaceC1871v.c> it = this.f16701a.iterator();
        while (it.hasNext()) {
            it.next().a(this, m10);
        }
    }

    public abstract void t();

    public void p() {
    }

    public void q() {
    }
}
