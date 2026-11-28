package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4646m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4646m2 f53816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f53817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f53818c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f53819d = new HashMap();

    public C4646m2(C4646m2 c4646m2, C c10) {
        this.f53816a = c4646m2;
        this.f53817b = c10;
    }

    public final InterfaceC4671q a(C4601g c4601g) {
        InterfaceC4671q interfaceC4671qA = InterfaceC4671q.f53848v;
        Iterator<Integer> itH = c4601g.H();
        while (itH.hasNext()) {
            interfaceC4671qA = this.f53817b.a(this, c4601g.u(itH.next().intValue()));
            if (interfaceC4671qA instanceof C4629k) {
                break;
            }
        }
        return interfaceC4671qA;
    }

    public final InterfaceC4671q b(InterfaceC4671q interfaceC4671q) {
        return this.f53817b.a(this, interfaceC4671q);
    }

    public final InterfaceC4671q c(String str) {
        while (!this.f53818c.containsKey(str)) {
            this = this.f53816a;
            if (this == null) {
                throw new IllegalArgumentException(A.c.d(str, " is not defined"));
            }
        }
        return (InterfaceC4671q) this.f53818c.get(str);
    }

    public final C4646m2 d() {
        return new C4646m2(this, this.f53817b);
    }

    public final void e(String str, InterfaceC4671q interfaceC4671q) {
        if (this.f53819d.containsKey(str)) {
            return;
        }
        HashMap map = this.f53818c;
        if (interfaceC4671q == null) {
            map.remove(str);
        } else {
            map.put(str, interfaceC4671q);
        }
    }

    public final boolean f(String str) {
        while (!this.f53818c.containsKey(str)) {
            this = this.f53816a;
            if (this == null) {
                return false;
            }
        }
        return true;
    }

    public final void g(String str, InterfaceC4671q interfaceC4671q) {
        C4646m2 c4646m2;
        while (!this.f53818c.containsKey(str) && (c4646m2 = this.f53816a) != null && c4646m2.f(str)) {
            this = c4646m2;
        }
        if (this.f53819d.containsKey(str)) {
            return;
        }
        HashMap map = this.f53818c;
        if (interfaceC4671q == null) {
            map.remove(str);
        } else {
            map.put(str, interfaceC4671q);
        }
    }
}
