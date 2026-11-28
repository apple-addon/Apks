package p413u3;

import Nj.G;
import O2.j;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f76409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f76410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f76411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f76412d;

    public c() {
        this.f76409a = new j();
        this.f76410b = new LinkedHashMap();
        this.f76411c = new LinkedHashSet();
    }

    public static void c(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final void a(AutoCloseable closeable) {
        l.g(closeable, "closeable");
        if (this.f76412d) {
            c(closeable);
            return;
        }
        synchronized (this.f76409a) {
            this.f76411c.add(closeable);
            Unit unit = Unit.f62964a;
        }
    }

    public final void b(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        if (this.f76412d) {
            c(autoCloseable);
            return;
        }
        synchronized (this.f76409a) {
            autoCloseable2 = (AutoCloseable) this.f76410b.put(str, autoCloseable);
        }
        c(autoCloseable2);
    }

    public c(G g10) {
        this.f76409a = new j();
        this.f76410b = new LinkedHashMap();
        this.f76411c = new LinkedHashSet();
        b("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", new a(g10.getCoroutineContext()));
    }

    public c(AutoCloseable... closeables) {
        l.g(closeables, "closeables");
        this.f76409a = new j();
        this.f76410b = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f76411c = linkedHashSet;
        s.E(linkedHashSet, closeables);
    }

    public c(G g10, AutoCloseable... closeables) {
        l.g(closeables, "closeables");
        this.f76409a = new j();
        this.f76410b = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f76411c = linkedHashSet;
        b("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", new a(g10.getCoroutineContext()));
        s.E(linkedHashSet, closeables);
    }
}
