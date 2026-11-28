package com.google.android.gms.internal.cast;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C6 f52877d = new C6(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t7 f52878a = new t7();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f52879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f52880c;

    public C6() {
    }

    public static boolean d(Map.Entry entry) {
        ((B6) entry.getKey()).c();
        throw null;
    }

    public static final int e(Map.Entry entry) {
        B6 b10 = (B6) entry.getKey();
        entry.getValue();
        b10.c();
        throw null;
    }

    public final void a() {
        if (this.f52879b) {
            return;
        }
        t7 t7Var = this.f52878a;
        int i10 = t7Var.f53369b;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = t7Var.b(i11).f53329b;
            if (obj instanceof K6) {
                K6 k10 = (K6) obj;
                k10.getClass();
                o7.f53234c.a(k10.getClass()).h(k10);
                k10.n();
            }
        }
        Iterator it = t7Var.c().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof K6) {
                K6 k11 = (K6) value;
                k11.getClass();
                o7.f53234c.a(k11.getClass()).h(k11);
                k11.n();
            }
        }
        t7Var.a();
        this.f52879b = true;
    }

    public final Iterator b() {
        t7 t7Var = this.f52878a;
        if (t7Var.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f52880c ? new U6(((w7) t7Var.entrySet()).iterator()) : ((w7) t7Var.entrySet()).iterator();
    }

    public final boolean c() {
        t7 t7Var = this.f52878a;
        if (t7Var.f53369b > 0) {
            d(t7Var.b(0));
            throw null;
        }
        Iterator it = t7Var.c().iterator();
        if (!it.hasNext()) {
            return true;
        }
        d((Map.Entry) it.next());
        throw null;
    }

    public final Object clone() throws CloneNotSupportedException {
        C6 c10 = new C6();
        t7 t7Var = this.f52878a;
        if (t7Var.f53369b > 0) {
            u7 u7VarB = t7Var.b(0);
            B6 b10 = (B6) u7VarB.f53328a;
            Object obj = u7VarB.f53329b;
            b10.f();
            throw null;
        }
        Iterator it = t7Var.c().iterator();
        if (!it.hasNext()) {
            c10.f52880c = this.f52880c;
            return c10;
        }
        Map.Entry entry = (Map.Entry) it.next();
        B6 b11 = (B6) entry.getKey();
        entry.getValue();
        b11.f();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6) {
            return this.f52878a.equals(((C6) obj).f52878a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f52878a.hashCode();
    }

    public C6(int i10) {
        a();
        a();
    }
}
