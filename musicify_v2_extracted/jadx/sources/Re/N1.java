package Re;

import M5.C1645e;
import N5.C1665p;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.Iterator;
import java.util.TreeSet;
import p377s6.InterfaceC6269m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class N1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f17487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f17488c;

    public /* synthetic */ N1() {
        this.f17486a = 0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        U5.z zVar = null;
        switch (this.f17486a) {
            case 0:
                Bundle bundle2 = (Bundle) this.f17488c;
                boolean zIsEmpty = bundle2.isEmpty();
                I1 i10 = (I1) this.f17487b;
                if (zIsEmpty) {
                    bundle = bundle2;
                } else {
                    bundle = new Bundle(i10.d().f18196b0.a());
                    Iterator<String> it = bundle2.keySet().iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        G5.m mVar = i10.f17424Y;
                        R0 r10 = i10.f18141a;
                        if (zHasNext) {
                            String next = it.next();
                            Object obj = bundle2.get(next);
                            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                                i10.e();
                                if (o4.T(obj)) {
                                    i10.e();
                                    o4.A(mVar, null, 27, null, null, 0);
                                }
                                i10.j().l.c("Invalid default event parameter type. Name, value", next, obj);
                            } else if (o4.m0(next)) {
                                i10.j().l.a(next, "Invalid default event parameter name. Name");
                            } else if (obj == null) {
                                bundle.remove(next);
                            } else {
                                o4 o4VarE = i10.e();
                                r10.f17595g.getClass();
                                if (o4VarE.P(500, obj, "param", next)) {
                                    i10.e().E(bundle, next, obj);
                                }
                            }
                        } else {
                            i10.e();
                            int i11 = r10.f17595g.e().Z(201500000) ? 100 : 25;
                            if (bundle.size() > i11) {
                                int i12 = 0;
                                for (String str : new TreeSet(bundle.keySet())) {
                                    i12++;
                                    if (i12 > i11) {
                                        bundle.remove(str);
                                    }
                                }
                                i10.e();
                                o4.A(mVar, null, 26, null, null, 0);
                                i10.j().l.b("Too many default event parameters set. Discarding beyond event parameter limit");
                            }
                        }
                    }
                }
                i10.d().f18196b0.b(bundle);
                boolean zIsEmpty2 = bundle2.isEmpty();
                R0 r11 = i10.f18141a;
                if (!zIsEmpty2 || r11.f17595g.r(null, I.f17359d1)) {
                    r11.s().r(bundle);
                    return;
                }
                return;
            case 1:
                k4 k4Var = (k4) this.f17487b;
                K2 k10 = (K2) this.f17488c;
                U u9 = k10.f17447d;
                if (u9 == null) {
                    k10.j().f17991f.b("Failed to send consent settings to service");
                    return;
                }
                try {
                    u9.r3(k4Var);
                    k10.A();
                    return;
                } catch (RemoteException e10) {
                    k10.j().f17991f.a(e10, "Failed to send consent settings to the service");
                    return;
                }
            case 2:
                C1665p c1665p = ((T5.b) this.f17488c).f21140a.f13014f;
                String str2 = (String) this.f17487b;
                synchronized (c1665p.f13109k) {
                    try {
                        N5.j0 j0VarC = c1665p.c(str2);
                        if (j0VarC != null) {
                            zVar = j0VarC.f13051a;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (zVar == null || kotlin.jvm.internal.l.c(C1645e.f12254j, zVar.f22178j)) {
                    return;
                }
                synchronized (((T5.b) this.f17488c).f21142c) {
                    ((T5.b) this.f17488c).f21145f.put(Gj.f.j(zVar), zVar);
                    T5.b bVar = (T5.b) this.f17488c;
                    ((T5.b) this.f17488c).f21146g.put(Gj.f.j(zVar), Q5.k.a(bVar.f21147h, zVar, bVar.f21141b.a(), (T5.b) this.f17488c));
                    break;
                }
                return;
            default:
                com.google.android.gms.internal.play_billing.A2 a10 = com.google.android.gms.internal.play_billing.A2.EXECUTE_ASYNC_TIMEOUT;
                com.android.billingclient.api.d dVar = com.android.billingclient.api.i.f37738k;
                ((com.android.billingclient.api.b) this.f17487b).u(9, dVar, a10);
                com.google.android.gms.internal.play_billing.A a11 = com.google.android.gms.internal.play_billing.D.f53943b;
                ((InterfaceC6269m) this.f17488c).onQueryPurchasesResponse(dVar, com.google.android.gms.internal.play_billing.J.f53966e);
                return;
        }
    }

    public /* synthetic */ N1(com.android.billingclient.api.b bVar, InterfaceC6269m interfaceC6269m) {
        this.f17486a = 3;
        this.f17487b = bVar;
        this.f17488c = interfaceC6269m;
    }

    public /* synthetic */ N1(Object obj, int i10, Object obj2) {
        this.f17486a = i10;
        this.f17487b = obj2;
        this.f17488c = obj;
    }
}
