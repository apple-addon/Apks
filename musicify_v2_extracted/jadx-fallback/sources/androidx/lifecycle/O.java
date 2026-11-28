package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.Deprecated
public final class O implements androidx.lifecycle.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.B f31463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.C2906d.a f31464b;

    public O(androidx.lifecycle.B r3) {
            r2 = this;
            r2.<init>()
            r2.f31463a = r3
            androidx.lifecycle.d r0 = androidx.lifecycle.C2906d.f31537c
            java.lang.Class r3 = r3.getClass()
            java.util.HashMap r1 = r0.f31538a
            java.lang.Object r1 = r1.get(r3)
            androidx.lifecycle.d$a r1 = (androidx.lifecycle.C2906d.a) r1
            if (r1 == 0) goto L16
            goto L1b
        L16:
            r1 = 0
            androidx.lifecycle.d$a r1 = r0.a(r3, r1)
        L1b:
            r2.f31464b = r1
            return
    }

    @Override // androidx.lifecycle.A
    public final void i(androidx.lifecycle.C r3, androidx.lifecycle.AbstractC2922u.a r4) {
            r2 = this;
            androidx.lifecycle.d$a r0 = r2.f31464b
            java.util.HashMap r0 = r0.f31540a
            java.lang.Object r1 = r0.get(r4)
            java.util.List r1 = (java.util.List) r1
            androidx.lifecycle.B r2 = r2.f31463a
            androidx.lifecycle.C2906d.a.a(r1, r3, r4, r2)
            androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_ANY
            java.lang.Object r0 = r0.get(r1)
            java.util.List r0 = (java.util.List) r0
            androidx.lifecycle.C2906d.a.a(r0, r3, r4, r2)
            return
    }
}
