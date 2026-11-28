package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K.Q0 f79264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I.C1230b0<java.lang.Boolean> f79265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Nj.C1709l f79266c;

    public i6(K.Q0 r2) {
            r1 = this;
            r1.<init>()
            r1.f79264a = r2
            I.b0 r2 = new I.b0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.<init>(r0)
            r1.f79265b = r2
            return
    }

    public final void a() {
            r1 = this;
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            I.b0<java.lang.Boolean> r1 = r1.f79265b
            r1.I(r0)
            return
    }

    public final boolean b() {
            r1 = this;
            I.b0<java.lang.Boolean> r1 = r1.f79265b
            z0.C0 r0 = r1.f6712b
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L21
            z0.C0 r1 = r1.f6713c
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L1f
            goto L21
        L1f:
            r1 = 0
            return r1
        L21:
            r1 = 1
            return r1
    }

    public final java.lang.Object c(K.O0 r4, p150gi.i r5) {
            r3 = this;
            w0.h6 r0 = new w0.h6
            r1 = 0
            r0.<init>(r3, r1)
            w0.g6 r2 = new w0.g6
            r2.<init>(r3, r0, r4, r1)
            K.Q0 r3 = r3.f79264a
            r3.getClass()
            K.R0 r0 = new K.R0
            r0.<init>(r4, r3, r2, r1)
            java.lang.Object r3 = Nj.H.e(r0, r5)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L1e
            return r3
        L1e:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
