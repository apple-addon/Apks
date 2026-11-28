package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U0 f53379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C4646m2 f53380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4580d f53381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4566b f53382d;

    public A() {
        U0 u9 = new U0();
        this.f53379a = u9;
        this.f53380b = u9.f53610b.d();
        C4580d c4580d = new C4580d();
        c4580d.f53707a = new C4587e("", 0L, null);
        c4580d.f53708b = new C4587e("", 0L, null);
        c4580d.f53709c = new ArrayList();
        this.f53381c = c4580d;
        this.f53382d = new C4566b();
        CallableC4559a callableC4559a = new CallableC4559a();
        callableC4559a.f53674a = this;
        K3 k10 = u9.f53612d;
        k10.f53473a.put("internal.registerCallback", callableC4559a);
        CallableC4616i0 callableC4616i0 = new CallableC4616i0();
        callableC4616i0.f53780a = this;
        k10.f53473a.put("internal.eventLogger", callableC4616i0);
    }

    public final void a(C4583d2 c4583d2) throws Y {
        AbstractC4643m abstractC4643m;
        U0 u9 = this.f53379a;
        try {
            this.f53380b = u9.f53610b.d();
            if (u9.a(this.f53380b, (C4590e2[]) c4583d2.u().toArray(new C4590e2[0])) instanceof C4629k) {
                throw new IllegalStateException("Program loading failed");
            }
            for (C4576c2 c4576c2 : c4583d2.t().v()) {
                C3 c3U = c4576c2.u();
                String strT = c4576c2.t();
                Iterator<E> it = c3U.iterator();
                while (it.hasNext()) {
                    InterfaceC4671q interfaceC4671qA = u9.a(this.f53380b, (C4590e2) it.next());
                    if (!(interfaceC4671qA instanceof C4664p)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    C4646m2 c4646m2 = this.f53380b;
                    if (c4646m2.f(strT)) {
                        InterfaceC4671q interfaceC4671qC = c4646m2.c(strT);
                        if (!(interfaceC4671qC instanceof AbstractC4643m)) {
                            throw new IllegalStateException("Invalid function name: " + strT);
                        }
                        abstractC4643m = (AbstractC4643m) interfaceC4671qC;
                    } else {
                        abstractC4643m = null;
                    }
                    if (abstractC4643m == null) {
                        throw new IllegalStateException("Rule function is undefined: " + strT);
                    }
                    abstractC4643m.a(this.f53380b, Collections.singletonList(interfaceC4671qA));
                }
            }
        } catch (Throwable th2) {
            throw new Y(th2);
        }
    }

    public final boolean b(C4587e c4587e) throws Y {
        C4580d c4580d = this.f53381c;
        try {
            c4580d.f53707a = c4587e;
            c4580d.f53708b = (C4587e) c4587e.clone();
            c4580d.f53709c.clear();
            this.f53379a.f53611c.g("runtime.counter", new C4622j(Double.valueOf(0.0d)));
            this.f53382d.a(this.f53380b.d(), c4580d);
            C4580d c4580d2 = this.f53381c;
            return (c4580d2.f53708b.equals(c4580d2.f53707a) && this.f53381c.f53709c.isEmpty()) ? false : true;
        } catch (Throwable th2) {
            throw new Y(th2);
        }
    }
}
