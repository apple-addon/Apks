package p371Re;

import android.os.Bundle;
import android.os.RemoteException;
import com.android.billingclient.api.C10474b;
import com.android.billingclient.api.C10476d;
import com.android.billingclient.api.C10481i;
import com.google.android.gms.internal.play_billing.AbstractC17311D;
import com.google.android.gms.internal.play_billing.C17299A;
import com.google.android.gms.internal.play_billing.C17335J;
import com.google.android.gms.internal.play_billing.EnumC17302A2;
import java.util.Iterator;
import java.util.TreeSet;
import kotlin.jvm.internal.C19981l;
import p135G5.C1557m;
import p149Gj.C1715f;
import p258M5.C3626e;
import p279N5.C3890j0;
import p279N5.C3901p;
import p341Q5.C4738k;
import p403T5.C6360b;
import p424U5.C6665z;
import p868s6.InterfaceC23069m;

/* JADX INFO: renamed from: Re.N1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5180N1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17711a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f17712b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f17713c;

    public /* synthetic */ RunnableC5180N1() {
        this.f17711a = 0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        C6665z c6665z = null;
        switch (this.f17711a) {
            case 0:
                Bundle bundle2 = (Bundle) this.f17713c;
                boolean zIsEmpty = bundle2.isEmpty();
                C5155I1 c5155i1 = (C5155I1) this.f17712b;
                if (zIsEmpty) {
                    bundle = bundle2;
                } else {
                    bundle = new Bundle(c5155i1.m7964d().f18431b0.m8018a());
                    Iterator<String> it = bundle2.keySet().iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        C1557m c1557m = c5155i1.f17647Y;
                        C5198R0 c5198r0 = c5155i1.f18376a;
                        if (zHasNext) {
                            String next = it.next();
                            Object obj = bundle2.get(next);
                            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                                c5155i1.m7965e();
                                if (C5331o4.m7875T(obj)) {
                                    c5155i1.m7965e();
                                    C5331o4.m7871A(c1557m, null, 27, null, null, 0);
                                }
                                c5155i1.mo7589j().f18229l.m7869c("Invalid default event parameter type. Name, value", next, obj);
                            } else if (C5331o4.m7883m0(next)) {
                                c5155i1.mo7589j().f18229l.m7867a(next, "Invalid default event parameter name. Name");
                            } else if (obj == null) {
                                bundle.remove(next);
                            } else {
                                C5331o4 c5331o4M7965e = c5155i1.m7965e();
                                c5198r0.f17823g.getClass();
                                if (c5331o4M7965e.m7905P(500, obj, "param", next)) {
                                    c5155i1.m7965e().m7894E(bundle, next, obj);
                                }
                            }
                        } else {
                            c5155i1.m7965e();
                            int i10 = c5198r0.f17823g.m7965e().m7909Z(201500000) ? 100 : 25;
                            if (bundle.size() > i10) {
                                int i11 = 0;
                                for (String str : new TreeSet(bundle.keySet())) {
                                    i11++;
                                    if (i11 > i10) {
                                        bundle.remove(str);
                                    }
                                }
                                c5155i1.m7965e();
                                C5331o4.m7871A(c1557m, null, 26, null, null, 0);
                                c5155i1.mo7589j().f18229l.m7868b("Too many default event parameters set. Discarding beyond event parameter limit");
                            }
                        }
                    }
                }
                c5155i1.m7964d().f18431b0.m8019b(bundle);
                boolean zIsEmpty2 = bundle2.isEmpty();
                C5198R0 c5198r1 = c5155i1.f18376a;
                if (!zIsEmpty2 || c5198r1.f17823g.m7745r(null, C5153I.f17580d1)) {
                    c5198r1.m7598s().m7492r(bundle);
                    return;
                }
                return;
            case 1:
                C5307k4 c5307k4 = (C5307k4) this.f17712b;
                C5166K2 c5166k2 = (C5166K2) this.f17713c;
                InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
                if (interfaceC5212U == null) {
                    c5166k2.mo7589j().f18224f.m7868b("Failed to send consent settings to service");
                    return;
                }
                try {
                    interfaceC5212U.mo7627r3(c5307k4);
                    c5166k2.m7488A();
                    return;
                } catch (RemoteException e10) {
                    c5166k2.mo7589j().f18224f.m7867a(e10, "Failed to send consent settings to the service");
                    return;
                }
            case 2:
                C3901p c3901p = ((C6360b) this.f17713c).f21405a.f13178f;
                String str2 = (String) this.f17712b;
                synchronized (c3901p.f13274k) {
                    try {
                        C3890j0 c3890j0M5977c = c3901p.m5977c(str2);
                        if (c3890j0M5977c != null) {
                            c6665z = c3890j0M5977c.f13215a;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (c6665z == null || C19981l.m26521c(C3626e.f12406j, c6665z.f22461j)) {
                    return;
                }
                synchronized (((C6360b) this.f17713c).f21407c) {
                    ((C6360b) this.f17713c).f21410f.put(C1715f.m2924j(c6665z), c6665z);
                    C6360b c6360b = (C6360b) this.f17713c;
                    ((C6360b) this.f17713c).f21411g.put(C1715f.m2924j(c6665z), C4738k.m7027a(c6360b.f21412h, c6665z, c6360b.f21406b.mo9552a(), (C6360b) this.f17713c));
                    break;
                }
                return;
            default:
                EnumC17302A2 enumC17302A2 = EnumC17302A2.EXECUTE_ASYNC_TIMEOUT;
                C10476d c10476d = C10481i.f38329k;
                ((C10474b) this.f17712b).m15030u(9, c10476d, enumC17302A2);
                C17299A c17299a = AbstractC17311D.f55388b;
                ((InterfaceC23069m) this.f17713c).onQueryPurchasesResponse(c10476d, C17335J.f55411e);
                return;
        }
    }

    public /* synthetic */ RunnableC5180N1(C10474b c10474b, InterfaceC23069m interfaceC23069m) {
        this.f17711a = 3;
        this.f17712b = c10474b;
        this.f17713c = interfaceC23069m;
    }

    public /* synthetic */ RunnableC5180N1(Object obj, int i10, Object obj2) {
        this.f17711a = i10;
        this.f17712b = obj2;
        this.f17713c = obj;
    }
}
