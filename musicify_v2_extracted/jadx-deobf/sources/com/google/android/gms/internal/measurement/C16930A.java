package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16930A {

    /* JADX INFO: renamed from: a */
    public final C17070U0 f54820a;

    /* JADX INFO: renamed from: b */
    public C17204m2 f54821b;

    /* JADX INFO: renamed from: c */
    public final C17135d f54822c;

    /* JADX INFO: renamed from: d */
    public final C17119b f54823d;

    public C16930A() {
        C17070U0 c17070u0 = new C17070U0();
        this.f54820a = c17070u0;
        this.f54821b = c17070u0.f55053b.m21602d();
        C17135d c17135d = new C17135d();
        c17135d.f55151a = new C17143e("", 0L, null);
        c17135d.f55152b = new C17143e("", 0L, null);
        c17135d.f55153c = new ArrayList();
        this.f54822c = c17135d;
        this.f54823d = new C17119b();
        CallableC17111a callableC17111a = new CallableC17111a();
        callableC17111a.f55118a = this;
        C17004K3 c17004k3 = c17070u0.f55055d;
        c17004k3.f54914a.put("internal.registerCallback", callableC17111a);
        CallableC17174i0 callableC17174i0 = new CallableC17174i0();
        callableC17174i0.f55224a = this;
        c17004k3.f54914a.put("internal.eventLogger", callableC17174i0);
    }

    /* JADX INFO: renamed from: a */
    public final void m20729a(C17138d2 c17138d2) throws C17097Y {
        AbstractC17201m abstractC17201m;
        C17070U0 c17070u0 = this.f54820a;
        try {
            this.f54821b = c17070u0.f55053b.m21602d();
            if (c17070u0.m21332a(this.f54821b, (C17146e2[]) c17138d2.m21405u().toArray(new C17146e2[0])) instanceof C17187k) {
                throw new IllegalStateException("Program loading failed");
            }
            for (C17130c2 c17130c2 : c17138d2.m21404t().m21399v()) {
                InterfaceC16948C3 interfaceC16948C3M21401u = c17130c2.m21401u();
                String strM21400t = c17130c2.m21400t();
                Iterator<E> it = interfaceC16948C3M21401u.iterator();
                while (it.hasNext()) {
                    InterfaceC17229q interfaceC17229qM21332a = c17070u0.m21332a(this.f54821b, (C17146e2) it.next());
                    if (!(interfaceC17229qM21332a instanceof C17222p)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    C17204m2 c17204m2 = this.f54821b;
                    if (c17204m2.m21604f(strM21400t)) {
                        InterfaceC17229q interfaceC17229qM21601c = c17204m2.m21601c(strM21400t);
                        if (!(interfaceC17229qM21601c instanceof AbstractC17201m)) {
                            throw new IllegalStateException("Invalid function name: " + strM21400t);
                        }
                        abstractC17201m = (AbstractC17201m) interfaceC17229qM21601c;
                    } else {
                        abstractC17201m = null;
                    }
                    if (abstractC17201m == null) {
                        throw new IllegalStateException("Rule function is undefined: " + strM21400t);
                    }
                    abstractC17201m.mo21220a(this.f54821b, Collections.singletonList(interfaceC17229qM21332a));
                }
            }
        } catch (Throwable th2) {
            throw new C17097Y(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m20730b(C17143e c17143e) throws C17097Y {
        C17135d c17135d = this.f54822c;
        try {
            c17135d.f55151a = c17143e;
            c17135d.f55152b = (C17143e) c17143e.clone();
            c17135d.f55153c.clear();
            this.f54820a.f55054c.m21605g("runtime.counter", new C17180j(Double.valueOf(0.0d)));
            this.f54823d.m21396a(this.f54821b.m21602d(), c17135d);
            C17135d c17135d2 = this.f54822c;
            return (c17135d2.f55152b.equals(c17135d2.f55151a) && this.f54822c.f55153c.isEmpty()) ? false : true;
        } catch (Throwable th2) {
            throw new C17097Y(th2);
        }
    }
}
