package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2907e implements androidx.lifecycle.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.InterfaceC2918p[] f31549a;

    public C2907e(androidx.lifecycle.InterfaceC2918p[] r1) {
            r0 = this;
            r0.<init>()
            r0.f31549a = r1
            return
    }

    @Override // androidx.lifecycle.A
    public final void i(androidx.lifecycle.C r3, androidx.lifecycle.AbstractC2922u.a r4) {
            r2 = this;
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            androidx.lifecycle.p[] r2 = r2.f31549a
            int r3 = r2.length
            r4 = 0
            r0 = r4
        La:
            if (r0 >= r3) goto L14
            r1 = r2[r0]
            r1.a()
            int r0 = r0 + 1
            goto La
        L14:
            int r3 = r2.length
        L15:
            if (r4 >= r3) goto L1f
            r0 = r2[r4]
            r0.a()
            int r4 = r4 + 1
            goto L15
        L1f:
            return
    }
}
