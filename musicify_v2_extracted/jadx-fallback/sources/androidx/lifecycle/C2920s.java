package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2920s implements androidx.lifecycle.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.AbstractC2922u f31589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p218k5.c f31590b;

    public C2920s(androidx.lifecycle.AbstractC2922u r1, p218k5.c r2) {
            r0 = this;
            r0.<init>()
            r0.f31589a = r1
            r0.f31590b = r2
            return
    }

    @Override // androidx.lifecycle.A
    public final void i(androidx.lifecycle.C r1, androidx.lifecycle.AbstractC2922u.a r2) {
            r0 = this;
            androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_START
            if (r2 != r1) goto Le
            androidx.lifecycle.u r1 = r0.f31589a
            r1.d(r0)
            k5.c r0 = r0.f31590b
            r0.d()
        Le:
            return
    }
}
