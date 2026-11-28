package V3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements V3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public V3.a[] f23385f;

    public e() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.f23380a = r0
            r0 = 65536(0x10000, float:9.1835E-41)
            r1.f23381b = r0
            r0 = 0
            r1.f23384e = r0
            r0 = 100
            V3.a[] r0 = new V3.a[r0]
            r1.f23385f = r0
            return
    }

    @Override // V3.b
    public final synchronized void a(V3.a r4) {
            r3 = this;
            monitor-enter(r3)
            V3.a[] r0 = r3.f23385f     // Catch: java.lang.Throwable -> L13
            int r1 = r3.f23384e     // Catch: java.lang.Throwable -> L13
            int r2 = r1 + 1
            r3.f23384e = r2     // Catch: java.lang.Throwable -> L13
            r0[r1] = r4     // Catch: java.lang.Throwable -> L13
            int r4 = r3.f23383d     // Catch: java.lang.Throwable -> L13
            int r4 = r4 + (-1)
            r3.f23383d = r4     // Catch: java.lang.Throwable -> L13
            monitor-exit(r3)
            return
        L13:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L13
            throw r4
    }

    @Override // V3.b
    public final synchronized V3.a allocate() {
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.f23383d     // Catch: java.lang.Throwable -> L1e
            int r0 = r0 + 1
            r4.f23383d = r0     // Catch: java.lang.Throwable -> L1e
            int r1 = r4.f23384e     // Catch: java.lang.Throwable -> L1e
            if (r1 <= 0) goto L20
            V3.a[] r0 = r4.f23385f     // Catch: java.lang.Throwable -> L1e
            int r1 = r1 + (-1)
            r4.f23384e = r1     // Catch: java.lang.Throwable -> L1e
            r0 = r0[r1]     // Catch: java.lang.Throwable -> L1e
            r0.getClass()     // Catch: java.lang.Throwable -> L1e
            V3.a[] r1 = r4.f23385f     // Catch: java.lang.Throwable -> L1e
            int r2 = r4.f23384e     // Catch: java.lang.Throwable -> L1e
            r3 = 0
            r1[r2] = r3     // Catch: java.lang.Throwable -> L1e
            goto L3b
        L1e:
            r0 = move-exception
            goto L3d
        L20:
            V3.a r1 = new V3.a     // Catch: java.lang.Throwable -> L1e
            int r2 = r4.f23381b     // Catch: java.lang.Throwable -> L1e
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L1e
            r3 = 0
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L1e
            V3.a[] r2 = r4.f23385f     // Catch: java.lang.Throwable -> L1e
            int r3 = r2.length     // Catch: java.lang.Throwable -> L1e
            if (r0 <= r3) goto L3a
            int r0 = r2.length     // Catch: java.lang.Throwable -> L1e
            int r0 = r0 * 2
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r2, r0)     // Catch: java.lang.Throwable -> L1e
            V3.a[] r0 = (V3.a[]) r0     // Catch: java.lang.Throwable -> L1e
            r4.f23385f = r0     // Catch: java.lang.Throwable -> L1e
        L3a:
            r0 = r1
        L3b:
            monitor-exit(r4)
            return r0
        L3d:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1e
            throw r0
    }

    @Override // V3.b
    public final synchronized void b(R3.H.a r4) {
            r3 = this;
            monitor-enter(r3)
        L1:
            if (r4 == 0) goto L25
            V3.a[] r0 = r3.f23385f     // Catch: java.lang.Throwable -> L22
            int r1 = r3.f23384e     // Catch: java.lang.Throwable -> L22
            int r2 = r1 + 1
            r3.f23384e = r2     // Catch: java.lang.Throwable -> L22
            V3.a r2 = r4.f16600c     // Catch: java.lang.Throwable -> L22
            r2.getClass()     // Catch: java.lang.Throwable -> L22
            r0[r1] = r2     // Catch: java.lang.Throwable -> L22
            int r0 = r3.f23383d     // Catch: java.lang.Throwable -> L22
            int r0 = r0 + (-1)
            r3.f23383d = r0     // Catch: java.lang.Throwable -> L22
            R3.H$a r4 = r4.f16601d     // Catch: java.lang.Throwable -> L22
            if (r4 == 0) goto L20
            V3.a r0 = r4.f16600c     // Catch: java.lang.Throwable -> L22
            if (r0 != 0) goto L1
        L20:
            r4 = 0
            goto L1
        L22:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L22
            throw r4
        L25:
            monitor-exit(r3)
            return
    }

    public final synchronized void c(int r2) {
            r1 = this;
            monitor-enter(r1)
            int r0 = r1.f23382c     // Catch: java.lang.Throwable -> L10
            if (r2 >= r0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            r1.f23382c = r2     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto L12
            r1.trim()     // Catch: java.lang.Throwable -> L10
            goto L12
        L10:
            r2 = move-exception
            goto L14
        L12:
            monitor-exit(r1)
            return
        L14:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r2
    }

    @Override // V3.b
    public final int getIndividualAllocationLength() {
            r0 = this;
            int r0 = r0.f23381b
            return r0
    }

    @Override // V3.b
    public final synchronized void trim() {
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.f23382c     // Catch: java.lang.Throwable -> L21
            int r1 = r4.f23381b     // Catch: java.lang.Throwable -> L21
            int r0 = C3.d0.g(r0, r1)     // Catch: java.lang.Throwable -> L21
            int r1 = r4.f23383d     // Catch: java.lang.Throwable -> L21
            int r0 = r0 - r1
            r1 = 0
            int r0 = java.lang.Math.max(r1, r0)     // Catch: java.lang.Throwable -> L21
            int r1 = r4.f23384e     // Catch: java.lang.Throwable -> L21
            if (r0 < r1) goto L17
            monitor-exit(r4)
            return
        L17:
            V3.a[] r2 = r4.f23385f     // Catch: java.lang.Throwable -> L21
            r3 = 0
            java.util.Arrays.fill(r2, r0, r1, r3)     // Catch: java.lang.Throwable -> L21
            r4.f23384e = r0     // Catch: java.lang.Throwable -> L21
            monitor-exit(r4)
            return
        L21:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L21
            throw r0
    }
}
