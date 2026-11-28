package p609e;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: e.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18209t {

    /* JADX INFO: renamed from: a */
    public boolean f58552a;

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList<InterfaceC18192c> f58553b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c */
    public C19980k f58554c;

    public AbstractC18209t(boolean z10) {
        this.f58552a = z10;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo6725b();

    /* JADX INFO: renamed from: c */
    public void mo24227c(C18191b backEvent) {
        C19981l.m26525g(backEvent, "backEvent");
    }

    /* JADX INFO: renamed from: d */
    public void mo24228d(C18191b backEvent) {
        C19981l.m26525g(backEvent, "backEvent");
    }

    /* JADX INFO: renamed from: e */
    public final void m24229e() {
        Iterator<T> it = this.f58553b.iterator();
        while (it.hasNext()) {
            ((InterfaceC18192c) it.next()).cancel();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.internal.k, oi.a] */
    /* JADX INFO: renamed from: f */
    public final void m24230f(boolean z10) {
        this.f58552a = z10;
        ?? r10 = this.f58554c;
        if (r10 != 0) {
            r10.invoke();
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo24226a() {
    }
}
