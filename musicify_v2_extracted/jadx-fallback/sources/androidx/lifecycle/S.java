package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S implements androidx.lifecycle.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.V f31494a;

    public S(androidx.lifecycle.V r1) {
            r0 = this;
            r0.<init>()
            r0.f31494a = r1
            return
    }

    @Override // androidx.lifecycle.A
    public final void i(androidx.lifecycle.C r2, androidx.lifecycle.AbstractC2922u.a r3) {
            r1 = this;
            androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_CREATE
            if (r3 != r0) goto L11
            androidx.lifecycle.u r2 = r2.getLifecycle()
            r2.d(r1)
            androidx.lifecycle.V r1 = r1.f31494a
            r1.b()
            return
        L11:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Next event must be ON_CREATE, it was "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }
}
