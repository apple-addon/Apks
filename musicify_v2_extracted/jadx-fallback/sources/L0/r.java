package L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements L0.n, p218k5.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L0.o f11352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.lifecycle.D f11353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p218k5.d f11354c;

    public r(L0.o r6) {
            r5 = this;
            r5.<init>()
            r5.f11352a = r6
            java.lang.String r0 = "androidx.savedstate.SavedStateRegistry"
            java.lang.Object r1 = r6.d(r0)
            boolean r2 = r1 instanceof android.os.Bundle
            if (r2 == 0) goto L12
            android.os.Bundle r1 = (android.os.Bundle) r1
            goto L13
        L12:
            r1 = 0
        L13:
            if (r1 == 0) goto L2f
            k5.d r2 = r5.f11354c
            if (r2 != 0) goto L2f
            m5.b r2 = new m5.b
            I.x0 r3 = new I.x0
            r4 = 9
            r3.<init>(r5, r4)
            r2.<init>(r5, r3)
            k5.d r3 = new k5.d
            r3.<init>(r2)
            r5.f11354c = r3
            r3.a(r1)
        L2f:
            Ck.D r1 = new Ck.D
            r2 = 1
            r1.<init>(r5, r2)
            r6.b(r0, r1)
            return
    }

    @Override // L0.n
    public final boolean a(java.lang.Object r1) {
            r0 = this;
            L0.o r0 = r0.f11352a
            boolean r0 = r0.a(r1)
            return r0
    }

    @Override // L0.n
    public final L0.n.a b(java.lang.String r1, p308oi.a<? extends java.lang.Object> r2) {
            r0 = this;
            L0.o r0 = r0.f11352a
            L0.n$a r0 = r0.b(r1, r2)
            return r0
    }

    @Override // L0.n
    public final java.util.Map<java.lang.String, java.util.List<java.lang.Object>> c() {
            r0 = this;
            L0.o r0 = r0.f11352a
            java.util.Map r0 = r0.c()
            return r0
    }

    @Override // L0.n
    public final java.lang.Object d(java.lang.String r1) {
            r0 = this;
            L0.o r0 = r0.f11352a
            java.lang.Object r0 = r0.d(r1)
            return r0
    }

    @Override // androidx.lifecycle.C
    public final androidx.lifecycle.AbstractC2922u getLifecycle() {
            r2 = this;
            androidx.lifecycle.D r0 = r2.f11353b
            if (r0 != 0) goto Lc
            androidx.lifecycle.D r0 = new androidx.lifecycle.D
            r1 = 0
            r0.<init>(r2, r1)
            r2.f11353b = r0
        Lc:
            return r0
    }

    @Override // p218k5.e
    public final p218k5.c getSavedStateRegistry() {
            r3 = this;
            k5.d r0 = r3.f11354c
            if (r0 != 0) goto L1c
            m5.b r0 = new m5.b
            I.x0 r1 = new I.x0
            r2 = 9
            r1.<init>(r3, r2)
            r0.<init>(r3, r1)
            k5.d r1 = new k5.d
            r1.<init>(r0)
            r3.f11354c = r1
            r3 = 0
            r1.a(r3)
            r0 = r1
        L1c:
            k5.c r3 = r0.f61877b
            return r3
    }
}
