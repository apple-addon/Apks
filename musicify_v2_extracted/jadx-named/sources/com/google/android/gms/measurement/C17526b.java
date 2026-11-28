package com.google.android.gms.measurement;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import ne.C20856m;
import p108F.C1199a;
import p371Re.C5131D2;
import p371Re.C5141F2;
import p371Re.C5155I1;
import p371Re.C5184O0;
import p371Re.C5198R0;
import p371Re.C5266e;
import p371Re.C5295i4;
import p371Re.C5315m0;
import p371Re.C5331o4;
import p371Re.C5374w;
import p371Re.RunnableC5299j2;
import p371Re.RunnableC5317m2;

/* JADX INFO: renamed from: com.google.android.gms.measurement.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17526b extends AppMeasurement.AbstractC17524a {

    /* JADX INFO: renamed from: a */
    public final C5198R0 f55655a;

    /* JADX INFO: renamed from: b */
    public final C5155I1 f55656b;

    public C17526b(C5198R0 c5198r0) {
        C20856m.m27427h(c5198r0);
        this.f55655a = c5198r0;
        C5155I1 c5155i1 = c5198r0.f17802M;
        C5198R0.m7582e(c5155i1);
        this.f55656b = c5155i1;
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: e */
    public final long mo7943e() {
        C5331o4 c5331o4 = this.f55655a.f17831x;
        C5198R0.m7583g(c5331o4);
        return c5331o4.m7924r0();
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: g */
    public final String mo7944g() {
        C5141F2 c5141f2 = this.f55656b.f18376a.f17801L;
        C5198R0.m7582e(c5141f2);
        C5131D2 c5131d2 = c5141f2.f17466c;
        if (c5131d2 != null) {
            return c5131d2.f17445b;
        }
        return null;
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: h */
    public final String mo7945h() {
        return this.f55656b.f17652g.get();
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: i */
    public final String mo7946i() {
        C5141F2 c5141f2 = this.f55656b.f18376a.f17801L;
        C5198R0.m7582e(c5141f2);
        C5131D2 c5131d2 = c5141f2.f17466c;
        if (c5131d2 != null) {
            return c5131d2.f17444a;
        }
        return null;
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: j */
    public final String mo7947j() {
        return this.f55656b.f17652g.get();
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: n */
    public final int mo7948n(String str) {
        C20856m.m27424e(str);
        return 25;
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: o */
    public final void mo7949o(Bundle bundle) {
        C5155I1 c5155i1 = this.f55656b;
        c5155i1.f18376a.f17800H.getClass();
        c5155i1.m7476w(bundle, System.currentTimeMillis());
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: p */
    public final void mo7950p(String str, String str2, Bundle bundle) {
        C5155I1 c5155i1 = this.f55655a.f17802M;
        C5198R0.m7582e(c5155i1);
        c5155i1.m7479z(str, str2, bundle);
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: q */
    public final void mo7951q(String str) {
        C5198R0 c5198r0 = this.f55655a;
        C5374w c5374w = c5198r0.f17803Q;
        C5198R0.m7581d(c5374w);
        c5198r0.f17800H.getClass();
        c5374w.m7977r(SystemClock.elapsedRealtime(), str);
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: r */
    public final void mo7952r(String str, String str2, Bundle bundle) {
        C5155I1 c5155i1 = this.f55656b;
        c5155i1.f18376a.f17800H.getClass();
        c5155i1.m7459A(str, str2, bundle, true, true, System.currentTimeMillis());
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: s */
    public final void mo7953s(String str) {
        C5198R0 c5198r0 = this.f55655a;
        C5374w c5374w = c5198r0.f17803Q;
        C5198R0.m7581d(c5374w);
        c5198r0.f17800H.getClass();
        c5374w.m7974o(SystemClock.elapsedRealtime(), str);
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: t */
    public final Map<String, Object> mo7954t(String str, String str2, boolean z10) {
        C5155I1 c5155i1 = this.f55656b;
        if (c5155i1.mo7590k().m7528t()) {
            c5155i1.mo7589j().f18224f.m7868b("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        if (C5266e.m7722g()) {
            c5155i1.mo7589j().f18224f.m7868b("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        C5184O0 c5184o0 = c5155i1.f18376a.f17829k;
        C5198R0.m7584h(c5184o0);
        c5184o0.m7522n(atomicReference, 5000L, "get user properties", new RunnableC5317m2(c5155i1, atomicReference, str, str2, z10));
        List<C5295i4> list = (List) atomicReference.get();
        if (list == null) {
            C5315m0 c5315m0Mo7589j = c5155i1.mo7589j();
            c5315m0Mo7589j.f18224f.m7867a(Boolean.valueOf(z10), "Timed out waiting for handle get user properties, includeInternal");
            return Collections.EMPTY_MAP;
        }
        C1199a c1199a = new C1199a(list.size());
        for (C5295i4 c5295i4 : list) {
            Object objM7736a = c5295i4.m7736a();
            if (objM7736a != null) {
                c1199a.put(c5295i4.f18122b, objM7736a);
            }
        }
        return c1199a;
    }

    @Override // p371Re.InterfaceC5353s2
    /* JADX INFO: renamed from: u */
    public final List<Bundle> mo7955u(String str, String str2) {
        C5155I1 c5155i1 = this.f55656b;
        if (c5155i1.mo7590k().m7528t()) {
            c5155i1.mo7589j().f18224f.m7868b("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if (C5266e.m7722g()) {
            c5155i1.mo7589j().f18224f.m7868b("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        C5184O0 c5184o0 = c5155i1.f18376a.f17829k;
        C5198R0.m7584h(c5184o0);
        c5184o0.m7522n(atomicReference, 5000L, "get conditional user properties", new RunnableC5299j2(c5155i1, atomicReference, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return C5331o4.m7879c0(list);
        }
        c5155i1.mo7589j().f18224f.m7867a(null, "Timed out waiting for get conditional user properties");
        return new ArrayList();
    }
}
