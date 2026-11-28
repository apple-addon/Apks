package p890u3;

import bi.C10080s;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p296O2.C4315j;

/* JADX INFO: renamed from: u3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23410c {

    /* JADX INFO: renamed from: a */
    public final C4315j f78155a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f78156b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashSet f78157c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f78158d;

    public C23410c() {
        this.f78155a = new C4315j();
        this.f78156b = new LinkedHashMap();
        this.f78157c = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: c */
    public static void m29698c(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m29699a(AutoCloseable closeable) {
        C19981l.m26525g(closeable, "closeable");
        if (this.f78158d) {
            m29698c(closeable);
            return;
        }
        synchronized (this.f78155a) {
            this.f78157c.add(closeable);
            Unit unit = Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m29700b(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        if (this.f78158d) {
            m29698c(autoCloseable);
            return;
        }
        synchronized (this.f78155a) {
            autoCloseable2 = (AutoCloseable) this.f78156b.put(str, autoCloseable);
        }
        m29698c(autoCloseable2);
    }

    public C23410c(InterfaceC4052G interfaceC4052G) {
        this.f78155a = new C4315j();
        this.f78156b = new LinkedHashMap();
        this.f78157c = new LinkedHashSet();
        m29700b("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", new C23408a(interfaceC4052G.getCoroutineContext()));
    }

    public C23410c(AutoCloseable... closeables) {
        C19981l.m26525g(closeables, "closeables");
        this.f78155a = new C4315j();
        this.f78156b = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f78157c = linkedHashSet;
        C10080s.m14401E(linkedHashSet, closeables);
    }

    public C23410c(InterfaceC4052G interfaceC4052G, AutoCloseable... closeables) {
        C19981l.m26525g(closeables, "closeables");
        this.f78155a = new C4315j();
        this.f78156b = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f78157c = linkedHashSet;
        m29700b("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", new C23408a(interfaceC4052G.getCoroutineContext()));
        C10080s.m14401E(linkedHashSet, closeables);
    }
}
