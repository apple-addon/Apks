package p116f5;

import Fj.t;
import Gj.z;
import Zj.c;
import Zj.d;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p042bi.v;
import p295o5.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements a, Zj.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f57928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zj.a f57929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p108ei.e f57930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f57931d;

    public e(a delegate) {
        c cVarA = d.a();
        l.g(delegate, "delegate");
        this.f57928a = delegate;
        this.f57929b = cVarA;
    }

    @Override // p295o5.a
    public final p295o5.c J0(String sql) {
        l.g(sql, "sql");
        return this.f57928a.J0(sql);
    }

    @Override // Zj.a
    public final Object a(Continuation continuation) {
        return this.f57929b.a(continuation);
    }

    @Override // Zj.a
    public final void b(Object obj) {
        this.f57929b.b(null);
    }

    public final void c(StringBuilder sb2) {
        if (this.f57930c == null && this.f57931d == null) {
            sb2.append("\t\tStatus: Free connection");
            sb2.append('\n');
            return;
        }
        sb2.append("\t\tStatus: Acquired connection");
        sb2.append('\n');
        p108ei.e eVar = this.f57930c;
        if (eVar != null) {
            sb2.append("\t\tCoroutine: " + eVar);
            sb2.append('\n');
        }
        Throwable th2 = this.f57931d;
        if (th2 != null) {
            sb2.append("\t\tAcquired:");
            sb2.append('\n');
            Iterator it = v.V(t.M(new z(L0.a.w(th2))), 1).iterator();
            while (it.hasNext()) {
                sb2.append("\t\t" + ((String) it.next()));
                sb2.append('\n');
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        this.f57928a.close();
    }

    public final String toString() {
        return this.f57928a.toString();
    }
}
