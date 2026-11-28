package p634f5;

import bi.C10083v;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1471t;
import p149Gj.C1735z;
import p234L0.C3408a;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p625ei.InterfaceC18310e;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;

/* JADX INFO: renamed from: f5.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18396e implements InterfaceC21050a, InterfaceC8346a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21050a f59471a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8346a f59472b;

    /* JADX INFO: renamed from: c */
    public InterfaceC18310e f59473c;

    /* JADX INFO: renamed from: d */
    public Throwable f59474d;

    public C18396e(InterfaceC21050a delegate) {
        C8348c c8348cM10877a = C8349d.m10877a();
        C19981l.m26525g(delegate, "delegate");
        this.f59471a = delegate;
        this.f59472b = c8348cM10877a;
    }

    @Override // p790o5.InterfaceC21050a
    /* JADX INFO: renamed from: J0 */
    public final InterfaceC21052c mo24558J0(String sql) {
        C19981l.m26525g(sql, "sql");
        return this.f59471a.mo24558J0(sql);
    }

    @Override // p537Zj.InterfaceC8346a
    /* JADX INFO: renamed from: a */
    public final Object mo10873a(Continuation continuation) {
        return this.f59472b.mo10873a(continuation);
    }

    @Override // p537Zj.InterfaceC8346a
    /* JADX INFO: renamed from: b */
    public final void mo10874b(Object obj) {
        this.f59472b.mo10874b(null);
    }

    /* JADX INFO: renamed from: c */
    public final void m24559c(StringBuilder sb2) {
        if (this.f59473c == null && this.f59474d == null) {
            sb2.append("\t\tStatus: Free connection");
            sb2.append('\n');
            return;
        }
        sb2.append("\t\tStatus: Acquired connection");
        sb2.append('\n');
        InterfaceC18310e interfaceC18310e = this.f59473c;
        if (interfaceC18310e != null) {
            sb2.append("\t\tCoroutine: " + interfaceC18310e);
            sb2.append('\n');
        }
        Throwable th2 = this.f59474d;
        if (th2 != null) {
            sb2.append("\t\tAcquired:");
            sb2.append('\n');
            Iterator it = C10083v.m14440V(C1471t.m2521M(new C1735z(C3408a.m5318w(th2))), 1).iterator();
            while (it.hasNext()) {
                sb2.append("\t\t" + ((String) it.next()));
                sb2.append('\n');
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        this.f59471a.close();
    }

    public final String toString() {
        return this.f59471a.toString();
    }
}
