package p279N5;

import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.C9559c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import p149Gj.C1715f;
import p258M5.AbstractC3639r;
import p258M5.C3638q;
import p292Nj.C4130u0;
import p399T1.C6265c;
import p424U5.C6657r;
import p424U5.C6665z;
import p424U5.InterfaceC6636U;

/* JADX INFO: renamed from: N5.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC3867W implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13162a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f13163b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f13164c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f13165d;

    public /* synthetic */ RunnableC3867W(Object obj, Object obj2, Object obj3, int i10) {
        this.f13162a = i10;
        this.f13163b = obj;
        this.f13164c = obj2;
        this.f13165d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        switch (this.f13162a) {
            case 0:
                C3868X c3868x = (C3868X) this.f13163b;
                C3908v c3908v = (C3908v) this.f13164c;
                WorkerParameters.C9551a c9551a = (WorkerParameters.C9551a) this.f13165d;
                final C3901p c3901p = c3868x.f13166a;
                c3901p.getClass();
                final C6657r c6657r = c3908v.f13286a;
                final String str = c6657r.f22438a;
                final ArrayList arrayList = new ArrayList();
                C6665z c6665z = (C6665z) c3901p.f13268e.runInTransaction(new Callable() { // from class: N5.m
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        WorkDatabase workDatabase = c3901p.f13268e;
                        InterfaceC6636U interfaceC6636UMo13941h = workDatabase.mo13941h();
                        String str2 = str;
                        arrayList.addAll(interfaceC6636UMo13941h.mo8992a(str2));
                        return workDatabase.mo13940g().mo8972i(str2);
                    }
                });
                if (c6665z == null) {
                    AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
                    c6657r.toString();
                    abstractC3639rM5643a.getClass();
                    c3901p.f13267d.f23806d.execute(new Runnable() { // from class: N5.o
                        @Override // java.lang.Runnable
                        public final void run() {
                            C3901p c3901p2 = c3901p;
                            C6657r c6657r2 = c6657r;
                            synchronized (c3901p2.f13274k) {
                                try {
                                    Iterator it = c3901p2.f13273j.iterator();
                                    while (it.hasNext()) {
                                        ((InterfaceC3873b) it.next()).mo5956d(c6657r2, false);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    });
                    return;
                }
                synchronized (c3901p.f13274k) {
                    try {
                        synchronized (c3901p.f13274k) {
                            z10 = c3901p.m5977c(str) != null;
                            break;
                        }
                        if (z10) {
                            Set set = (Set) c3901p.f13271h.get(str);
                            if (((C3908v) set.iterator().next()).f13286a.f22439b == c6657r.f22439b) {
                                set.add(c3908v);
                                AbstractC3639r abstractC3639rM5643a2 = AbstractC3639r.m5643a();
                                c6657r.toString();
                                abstractC3639rM5643a2.getClass();
                            } else {
                                c3901p.f13267d.f23806d.execute(new Runnable() { // from class: N5.o
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C3901p c3901p2 = c3901p;
                                        C6657r c6657r2 = c6657r;
                                        synchronized (c3901p2.f13274k) {
                                            try {
                                                Iterator it = c3901p2.f13273j.iterator();
                                                while (it.hasNext()) {
                                                    ((InterfaceC3873b) it.next()).mo5956d(c6657r2, false);
                                                }
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                    }
                                });
                            }
                            return;
                        }
                        if (c6665z.f22471t != c6657r.f22439b) {
                            c3901p.f13267d.f23806d.execute(new Runnable() { // from class: N5.o
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C3901p c3901p2 = c3901p;
                                    C6657r c6657r2 = c6657r;
                                    synchronized (c3901p2.f13274k) {
                                        try {
                                            Iterator it = c3901p2.f13273j.iterator();
                                            while (it.hasNext()) {
                                                ((InterfaceC3873b) it.next()).mo5956d(c6657r2, false);
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            });
                            return;
                        }
                        C3890j0.a aVar = new C3890j0.a(c3901p.f13265b, c3901p.f13266c, c3901p.f13267d, c3901p, c3901p.f13268e, c6665z, arrayList);
                        if (c9551a != null) {
                            aVar.f13235h = c9551a;
                        }
                        final C3890j0 c3890j0 = new C3890j0(aVar);
                        final C6265c.d dVarM5642b = C3638q.m5642b(c3890j0.f13219e.f23804b.plus(C4130u0.m6259c()), new C3894l0(c3890j0, null));
                        dVarM5642b.f21049b.mo8594o(new Runnable() { // from class: N5.n
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean zBooleanValue;
                                C3901p c3901p2 = c3901p;
                                C6265c.d dVar = dVarM5642b;
                                C3890j0 c3890j1 = c3890j0;
                                c3901p2.getClass();
                                try {
                                    zBooleanValue = ((Boolean) dVar.f21049b.get()).booleanValue();
                                } catch (InterruptedException | ExecutionException unused) {
                                    zBooleanValue = true;
                                }
                                synchronized (c3901p2.f13274k) {
                                    try {
                                        C6657r c6657rM2924j = C1715f.m2924j(c3890j1.f13215a);
                                        String str2 = c6657rM2924j.f22438a;
                                        if (c3901p2.m5977c(str2) == c3890j1) {
                                            c3901p2.m5976b(str2);
                                        }
                                        AbstractC3639r.m5643a().getClass();
                                        Iterator it = c3901p2.f13273j.iterator();
                                        while (it.hasNext()) {
                                            ((InterfaceC3873b) it.next()).mo5956d(c6657rM2924j, zBooleanValue);
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                        }, c3901p.f13267d.f23806d);
                        c3901p.f13270g.put(str, c3890j0);
                        HashSet hashSet = new HashSet();
                        hashSet.add(c3908v);
                        c3901p.f13271h.put(str, hashSet);
                        AbstractC3639r abstractC3639rM5643a3 = AbstractC3639r.m5643a();
                        c6657r.toString();
                        abstractC3639rM5643a3.getClass();
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            default:
                Iterator<String> it = ((WorkDatabase) this.f13163b).mo13940g().mo8974k((String) this.f13164c).iterator();
                while (it.hasNext()) {
                    C9559c.m13948a((C3870Z) this.f13165d, it.next());
                }
                return;
        }
    }
}
