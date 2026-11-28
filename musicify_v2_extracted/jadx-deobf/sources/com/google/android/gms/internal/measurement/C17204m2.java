package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import p000A.C0002c;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17204m2 {

    /* JADX INFO: renamed from: a */
    public final C17204m2 f55260a;

    /* JADX INFO: renamed from: b */
    public final C16944C f55261b;

    /* JADX INFO: renamed from: c */
    public final HashMap f55262c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final HashMap f55263d = new HashMap();

    public C17204m2(C17204m2 c17204m2, C16944C c16944c) {
        this.f55260a = c17204m2;
        this.f55261b = c16944c;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q m21599a(C17159g c17159g) {
        InterfaceC17229q interfaceC17229qM20744a = InterfaceC17229q.f55292v;
        Iterator<Integer> itM21452H = c17159g.m21452H();
        while (itM21452H.hasNext()) {
            interfaceC17229qM20744a = this.f55261b.m20744a(this, c17159g.m21463u(itM21452H.next().intValue()));
            if (interfaceC17229qM20744a instanceof C17187k) {
                break;
            }
        }
        return interfaceC17229qM20744a;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC17229q m21600b(InterfaceC17229q interfaceC17229q) {
        return this.f55261b.m20744a(this, interfaceC17229q);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC17229q m21601c(String str) {
        while (!this.f55262c.containsKey(str)) {
            this = this.f55260a;
            if (this == null) {
                throw new IllegalArgumentException(C0002c.m10d(str, " is not defined"));
            }
        }
        return (InterfaceC17229q) this.f55262c.get(str);
    }

    /* JADX INFO: renamed from: d */
    public final C17204m2 m21602d() {
        return new C17204m2(this, this.f55261b);
    }

    /* JADX INFO: renamed from: e */
    public final void m21603e(String str, InterfaceC17229q interfaceC17229q) {
        if (this.f55263d.containsKey(str)) {
            return;
        }
        HashMap map = this.f55262c;
        if (interfaceC17229q == null) {
            map.remove(str);
        } else {
            map.put(str, interfaceC17229q);
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m21604f(String str) {
        while (!this.f55262c.containsKey(str)) {
            this = this.f55260a;
            if (this == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m21605g(String str, InterfaceC17229q interfaceC17229q) {
        C17204m2 c17204m2;
        while (!this.f55262c.containsKey(str) && (c17204m2 = this.f55260a) != null && c17204m2.m21604f(str)) {
            this = c17204m2;
        }
        if (this.f55263d.containsKey(str)) {
            return;
        }
        HashMap map = this.f55262c;
        if (interfaceC17229q == null) {
            map.remove(str);
        } else {
            map.put(str, interfaceC17229q);
        }
    }
}
