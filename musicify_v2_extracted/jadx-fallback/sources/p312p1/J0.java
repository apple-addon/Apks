package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J0 implements p312p1.r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.ui.platform.a.j f67810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p506z0.C0 f67811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.C0 f67812c;

    public J0() {
            r1 = this;
            r1.<init>()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r1.f67812c = r0
            return
    }

    @Override // p312p1.r1
    public final long a() {
            r2 = this;
            z0.C0 r0 = r2.f67811b
            if (r0 != 0) goto L1a
            androidx.compose.ui.platform.a$j r0 = r2.f67810a
            if (r0 == 0) goto Lf
            androidx.compose.ui.platform.a r0 = r0.f30098a
            p1.q0 r0 = p312p1.Y.a(r0)
            goto L11
        Lf:
            p1.q0 r0 = p312p1.C5679q0.f68010c
        L11:
            z0.C0 r0 = C4.f.h(r0)
            r2.f67811b = r0
            r0 = 0
            r2.f67810a = r0
        L1a:
            z0.C0 r2 = r2.f67811b
            kotlin.jvm.internal.l.d(r2)
            java.lang.Object r2 = r2.getValue()
            p1.q0 r2 = (p312p1.C5679q0) r2
            long r0 = r2.f68011a
            return r0
    }

    @Override // p312p1.r1
    public final boolean b() {
            r0 = this;
            z0.C0 r0 = r0.f67812c
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }
}
