package com.google.android.gms.measurement;

import F.C1093a;
import Re.C1906e;
import Re.C1947m0;
import Re.C1995w;
import Re.D2;
import Re.F2;
import Re.I1;
import Re.O0;
import Re.R0;
import Re.RunnableC1934j2;
import Re.RunnableC1949m2;
import Re.i4;
import Re.o4;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends AppMeasurement.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R0 f54210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I1 f54211b;

    public b(R0 r10) {
        C5538m.h(r10);
        this.f54210a = r10;
        I1 i10 = r10.f17574M;
        R0.e(i10);
        this.f54211b = i10;
    }

    @Override // Re.InterfaceC1978s2
    public final long e() {
        o4 o4Var = this.f54210a.f17602x;
        R0.g(o4Var);
        return o4Var.r0();
    }

    @Override // Re.InterfaceC1978s2
    public final String g() {
        F2 f10 = this.f54211b.f18141a.f17573L;
        R0.e(f10);
        D2 d10 = f10.f17247c;
        if (d10 != null) {
            return d10.f17226b;
        }
        return null;
    }

    @Override // Re.InterfaceC1978s2
    public final String h() {
        return this.f54211b.f17429g.get();
    }

    @Override // Re.InterfaceC1978s2
    public final String i() {
        F2 f10 = this.f54211b.f18141a.f17573L;
        R0.e(f10);
        D2 d10 = f10.f17247c;
        if (d10 != null) {
            return d10.f17225a;
        }
        return null;
    }

    @Override // Re.InterfaceC1978s2
    public final String j() {
        return this.f54211b.f17429g.get();
    }

    @Override // Re.InterfaceC1978s2
    public final int n(String str) {
        C5538m.e(str);
        return 25;
    }

    @Override // Re.InterfaceC1978s2
    public final void o(Bundle bundle) {
        I1 i10 = this.f54211b;
        i10.f18141a.f17572H.getClass();
        i10.w(bundle, System.currentTimeMillis());
    }

    @Override // Re.InterfaceC1978s2
    public final void p(String str, String str2, Bundle bundle) {
        I1 i10 = this.f54210a.f17574M;
        R0.e(i10);
        i10.z(str, str2, bundle);
    }

    @Override // Re.InterfaceC1978s2
    public final void q(String str) {
        R0 r10 = this.f54210a;
        C1995w c1995w = r10.f17575Q;
        R0.d(c1995w);
        r10.f17572H.getClass();
        c1995w.r(SystemClock.elapsedRealtime(), str);
    }

    @Override // Re.InterfaceC1978s2
    public final void r(String str, String str2, Bundle bundle) {
        I1 i10 = this.f54211b;
        i10.f18141a.f17572H.getClass();
        i10.A(str, str2, bundle, true, true, System.currentTimeMillis());
    }

    @Override // Re.InterfaceC1978s2
    public final void s(String str) {
        R0 r10 = this.f54210a;
        C1995w c1995w = r10.f17575Q;
        R0.d(c1995w);
        r10.f17572H.getClass();
        c1995w.o(SystemClock.elapsedRealtime(), str);
    }

    @Override // Re.InterfaceC1978s2
    public final Map<String, Object> t(String str, String str2, boolean z10) {
        I1 i10 = this.f54211b;
        if (i10.k().t()) {
            i10.j().f17991f.b("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        if (C1906e.g()) {
            i10.j().f17991f.b("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        O0 o10 = i10.f18141a.f17601k;
        R0.h(o10);
        o10.n(atomicReference, 5000L, "get user properties", new RunnableC1949m2(i10, atomicReference, str, str2, z10));
        List<i4> list = (List) atomicReference.get();
        if (list == null) {
            C1947m0 c1947m0J = i10.j();
            c1947m0J.f17991f.a(Boolean.valueOf(z10), "Timed out waiting for handle get user properties, includeInternal");
            return Collections.EMPTY_MAP;
        }
        C1093a c1093a = new C1093a(list.size());
        for (i4 i4Var : list) {
            Object objA = i4Var.a();
            if (objA != null) {
                c1093a.put(i4Var.f17890b, objA);
            }
        }
        return c1093a;
    }

    @Override // Re.InterfaceC1978s2
    public final List<Bundle> u(String str, String str2) {
        I1 i10 = this.f54211b;
        if (i10.k().t()) {
            i10.j().f17991f.b("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if (C1906e.g()) {
            i10.j().f17991f.b("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        O0 o10 = i10.f18141a.f17601k;
        R0.h(o10);
        o10.n(atomicReference, 5000L, "get conditional user properties", new RunnableC1934j2(i10, atomicReference, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return o4.c0(list);
        }
        i10.j().f17991f.a(null, "Timed out waiting for get conditional user properties");
        return new ArrayList();
    }
}
