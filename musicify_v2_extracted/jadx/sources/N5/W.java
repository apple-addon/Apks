package N5;

import Nj.C1727u0;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13002d;

    public /* synthetic */ W(Object obj, Object obj2, Object obj3, int i10) {
        this.f12999a = i10;
        this.f13000b = obj;
        this.f13001c = obj2;
        this.f13002d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        switch (this.f12999a) {
            case 0:
                X x10 = (X) this.f13000b;
                C1670v c1670v = (C1670v) this.f13001c;
                WorkerParameters.a aVar = (WorkerParameters.a) this.f13002d;
                final C1665p c1665p = x10.f13003a;
                c1665p.getClass();
                final U5.r rVar = c1670v.f13121a;
                final String str = rVar.f22155a;
                final ArrayList arrayList = new ArrayList();
                U5.z zVar = (U5.z) c1665p.f13103e.runInTransaction(new Callable() { // from class: N5.m
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        WorkDatabase workDatabase = c1665p.f13103e;
                        U5.U uH = workDatabase.h();
                        String str2 = str;
                        arrayList.addAll(uH.a(str2));
                        return workDatabase.g().i(str2);
                    }
                });
                if (zVar == null) {
                    M5.r rVarA = M5.r.a();
                    rVar.toString();
                    rVarA.getClass();
                    c1665p.f13102d.f23502d.execute(new Runnable() { // from class: N5.o
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1665p c1665p2 = c1665p;
                            U5.r rVar2 = rVar;
                            synchronized (c1665p2.f13109k) {
                                try {
                                    Iterator it = c1665p2.f13108j.iterator();
                                    while (it.hasNext()) {
                                        ((InterfaceC1651b) it.next()).d(rVar2, false);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    });
                    return;
                }
                synchronized (c1665p.f13109k) {
                    try {
                        synchronized (c1665p.f13109k) {
                            z10 = c1665p.c(str) != null;
                            break;
                        }
                        if (z10) {
                            Set set = (Set) c1665p.f13106h.get(str);
                            if (((C1670v) set.iterator().next()).f13121a.f22156b == rVar.f22156b) {
                                set.add(c1670v);
                                M5.r rVarA2 = M5.r.a();
                                rVar.toString();
                                rVarA2.getClass();
                            } else {
                                c1665p.f13102d.f23502d.execute(new Runnable() { // from class: N5.o
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1665p c1665p2 = c1665p;
                                        U5.r rVar2 = rVar;
                                        synchronized (c1665p2.f13109k) {
                                            try {
                                                Iterator it = c1665p2.f13108j.iterator();
                                                while (it.hasNext()) {
                                                    ((InterfaceC1651b) it.next()).d(rVar2, false);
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
                        if (zVar.f22187t != rVar.f22156b) {
                            c1665p.f13102d.f23502d.execute(new Runnable() { // from class: N5.o
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1665p c1665p2 = c1665p;
                                    U5.r rVar2 = rVar;
                                    synchronized (c1665p2.f13109k) {
                                        try {
                                            Iterator it = c1665p2.f13108j.iterator();
                                            while (it.hasNext()) {
                                                ((InterfaceC1651b) it.next()).d(rVar2, false);
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            });
                            return;
                        }
                        j0.a aVar2 = new j0.a(c1665p.f13100b, c1665p.f13101c, c1665p.f13102d, c1665p, c1665p.f13103e, zVar, arrayList);
                        if (aVar != null) {
                            aVar2.f13070h = aVar;
                        }
                        final j0 j0Var = new j0(aVar2);
                        final T1.c.d dVarB = M5.q.b(j0Var.f13055e.f23500b.plus(C1727u0.c()), new l0(j0Var, null));
                        dVarB.f20786b.o(new Runnable() { // from class: N5.n
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean zBooleanValue;
                                C1665p c1665p2 = c1665p;
                                T1.c.d dVar = dVarB;
                                j0 j0Var2 = j0Var;
                                c1665p2.getClass();
                                try {
                                    zBooleanValue = ((Boolean) dVar.f20786b.get()).booleanValue();
                                } catch (InterruptedException | ExecutionException unused) {
                                    zBooleanValue = true;
                                }
                                synchronized (c1665p2.f13109k) {
                                    try {
                                        U5.r rVarJ = Gj.f.j(j0Var2.f13051a);
                                        String str2 = rVarJ.f22155a;
                                        if (c1665p2.c(str2) == j0Var2) {
                                            c1665p2.b(str2);
                                        }
                                        M5.r.a().getClass();
                                        Iterator it = c1665p2.f13108j.iterator();
                                        while (it.hasNext()) {
                                            ((InterfaceC1651b) it.next()).d(rVarJ, zBooleanValue);
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                        }, c1665p.f13102d.f23502d);
                        c1665p.f13105g.put(str, j0Var);
                        HashSet hashSet = new HashSet();
                        hashSet.add(c1670v);
                        c1665p.f13106h.put(str, hashSet);
                        M5.r rVarA3 = M5.r.a();
                        rVar.toString();
                        rVarA3.getClass();
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            default:
                Iterator<String> it = ((WorkDatabase) this.f13000b).g().k((String) this.f13001c).iterator();
                while (it.hasNext()) {
                    androidx.work.impl.utils.c.a((Z) this.f13002d, it.next());
                }
                return;
        }
    }
}
