package p054c8;

import com.airbnb.epoxy.AbstractC3243u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h<T extends com.airbnb.epoxy.AbstractC3243u> extends com.airbnb.epoxy.D<T> implements androidx.lifecycle.C {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.lifecycle.D f36628k;
    public androidx.lifecycle.C l;

    public h() {
            r1 = this;
            r1.<init>()
            androidx.lifecycle.D r0 = new androidx.lifecycle.D
            r0.<init>(r1)
            r1.f36628k = r0
            return
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public /* bridge */ /* synthetic */ void A(java.lang.Object r1) {
            r0 = this;
            com.airbnb.epoxy.u r1 = (com.airbnb.epoxy.AbstractC3243u) r1
            r0.I(r1)
            return
    }

    @Override // com.airbnb.epoxy.D
    public void C(T r2) {
            r1 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.D r1 = r1.f36628k
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.CREATED
            r1.i(r2)
            return
    }

    @Override // com.airbnb.epoxy.D
    public final void E(T r2) {
            r1 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.D r1 = r1.f36628k
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.STARTED
            r1.i(r2)
            return
    }

    @Override // com.airbnb.epoxy.D
    public final void F(T r2) {
            r1 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.D r1 = r1.f36628k
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.CREATED
            r1.i(r2)
            return
    }

    @Override // com.airbnb.epoxy.D
    public void H(int r2, T r3) {
            r1 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.lifecycle.D r1 = r1.f36628k
            if (r2 == 0) goto L13
            r3 = 1
            if (r2 == r3) goto Ld
            return
        Ld:
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.STARTED
            r1.i(r2)
            return
        L13:
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.RESUMED
            r1.i(r2)
            return
    }

    @Override // com.airbnb.epoxy.D
    public void I(T r2) {
            r1 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.D r1 = r1.f36628k
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.INITIALIZED
            r1.i(r2)
            return
    }

    @Override // androidx.lifecycle.C
    public final androidx.lifecycle.AbstractC2922u getLifecycle() {
            r1 = this;
            androidx.lifecycle.C r0 = r1.l
            if (r0 == 0) goto Lc
            androidx.lifecycle.u r0 = r0.getLifecycle()
            if (r0 != 0) goto Lb
            goto Lc
        Lb:
            return r0
        Lc:
            androidx.lifecycle.D r1 = r1.f36628k
            return r1
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void u(java.lang.Object r1) {
            r0 = this;
            com.airbnb.epoxy.u r1 = (com.airbnb.epoxy.AbstractC3243u) r1
            r0.E(r1)
            return
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void v(java.lang.Object r1) {
            r0 = this;
            com.airbnb.epoxy.u r1 = (com.airbnb.epoxy.AbstractC3243u) r1
            r0.F(r1)
            return
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public /* bridge */ /* synthetic */ void x(int r1, java.lang.Object r2) {
            r0 = this;
            com.airbnb.epoxy.u r2 = (com.airbnb.epoxy.AbstractC3243u) r2
            r0.H(r1, r2)
            return
    }
}
