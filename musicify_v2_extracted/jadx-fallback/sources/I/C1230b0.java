package I;

/* JADX INFO: renamed from: I.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1230b0<S> extends I.Q0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.C0 f6712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.C0 f6713c;

    public C1230b0(S r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            z0.C0 r0 = C4.f.h(r2)
            r1.f6712b = r0
            z0.C0 r2 = C4.f.h(r2)
            r1.f6713c = r2
            return
    }

    public final boolean C() {
            r2 = this;
            z0.C0 r0 = r2.f6712b
            java.lang.Object r0 = r0.getValue()
            z0.C0 r1 = r2.f6713c
            java.lang.Object r1 = r1.getValue()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L24
            java.lang.Object r2 = r2.f6668a
            z0.C0 r2 = (p506z0.C0) r2
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L24
            r2 = 1
            return r2
        L24:
            r2 = 0
            return r2
    }

    public final void F(S r1) {
            r0 = this;
            z0.C0 r0 = r0.f6712b
            r0.setValue(r1)
            return
    }

    public final void I(java.lang.Boolean r1) {
            r0 = this;
            z0.C0 r0 = r0.f6713c
            r0.setValue(r1)
            return
    }
}
