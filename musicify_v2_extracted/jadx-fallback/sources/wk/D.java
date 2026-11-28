package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f82380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f82381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f82382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f82383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f82384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public wk.D f82385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public wk.D f82386g;

    public D() {
            r1 = this;
            r1.<init>()
            r0 = 8192(0x2000, float:1.148E-41)
            byte[] r0 = new byte[r0]
            r1.f82380a = r0
            r0 = 1
            r1.f82384e = r0
            r0 = 0
            r1.f82383d = r0
            return
    }

    public D(byte[] r2, int r3, int r4, boolean r5) {
            r1 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f82380a = r2
            r1.f82381b = r3
            r1.f82382c = r4
            r1.f82383d = r5
            r2 = 0
            r1.f82384e = r2
            return
    }

    public final wk.D a() {
            r4 = this;
            wk.D r0 = r4.f82385f
            r1 = 0
            if (r0 == r4) goto L6
            goto L7
        L6:
            r0 = r1
        L7:
            wk.D r2 = r4.f82386g
            kotlin.jvm.internal.l.d(r2)
            wk.D r3 = r4.f82385f
            r2.f82385f = r3
            wk.D r2 = r4.f82385f
            kotlin.jvm.internal.l.d(r2)
            wk.D r3 = r4.f82386g
            r2.f82386g = r3
            r4.f82385f = r1
            r4.f82386g = r1
            return r0
    }

    public final void b(wk.D r2) {
            r1 = this;
            java.lang.String r0 = "segment"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.f82386g = r1
            wk.D r0 = r1.f82385f
            r2.f82385f = r0
            wk.D r0 = r1.f82385f
            kotlin.jvm.internal.l.d(r0)
            r0.f82386g = r2
            r1.f82385f = r2
            return
    }

    public final wk.D c() {
            r4 = this;
            r0 = 1
            r4.f82383d = r0
            wk.D r1 = new wk.D
            int r2 = r4.f82381b
            int r3 = r4.f82382c
            byte[] r4 = r4.f82380a
            r1.<init>(r4, r2, r3, r0)
            return r1
    }

    public final void d(wk.D r6, int r7) {
            r5 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.l.g(r6, r0)
            boolean r0 = r6.f82384e
            if (r0 == 0) goto L4c
            int r0 = r6.f82382c
            int r1 = r0 + r7
            byte[] r2 = r6.f82380a
            r3 = 8192(0x2000, float:1.148E-41)
            if (r1 <= r3) goto L36
            boolean r4 = r6.f82383d
            if (r4 != 0) goto L30
            int r4 = r6.f82381b
            int r1 = r1 - r4
            if (r1 > r3) goto L2a
            r1 = 0
            p242la.C5335f0.h(r1, r2, r4, r2, r0)
            int r0 = r6.f82382c
            int r3 = r6.f82381b
            int r0 = r0 - r3
            r6.f82382c = r0
            r6.f82381b = r1
            goto L36
        L2a:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>()
            throw r5
        L30:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>()
            throw r5
        L36:
            int r0 = r6.f82382c
            int r1 = r5.f82381b
            int r3 = r1 + r7
            byte[] r4 = r5.f82380a
            p242la.C5335f0.h(r0, r4, r1, r2, r3)
            int r0 = r6.f82382c
            int r0 = r0 + r7
            r6.f82382c = r0
            int r6 = r5.f82381b
            int r6 = r6 + r7
            r5.f82381b = r6
            return
        L4c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "only owner can write"
            r5.<init>(r6)
            throw r5
    }
}
