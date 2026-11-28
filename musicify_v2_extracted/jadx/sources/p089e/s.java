package p089e;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f57036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f57037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f57038c;

    public s(i.d executor, l lVar) {
        l.g(executor, "executor");
        this.f57036a = new Object();
        this.f57038c = new ArrayList();
    }

    public final void a() {
        synchronized (this.f57036a) {
            try {
                this.f57037b = true;
                Iterator it = this.f57038c.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).invoke();
                }
                this.f57038c.clear();
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
