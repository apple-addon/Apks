package Qd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements Qd.a, Re.Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static com.apple.android.music.storeapi.api.ModelDiscoveryApi f15820b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15821a;

    public b() {
            r2 = this;
            r0 = 1
            r2.f15821a = r0
            r2.<init>()
            r2 = 7
            r0 = 0
            r1 = 0
            Qj.q0.b(r0, r0, r1, r2)
            return
    }

    public /* synthetic */ b(int r1) {
            r0 = this;
            r0.f15821a = r1
            r0.<init>()
            return
    }

    public static android.graphics.BitmapShader c(V0.C2541g r3) {
            android.graphics.BitmapShader r0 = new android.graphics.BitmapShader
            android.graphics.Bitmap r3 = V0.C2542h.a(r3)
            r1 = 0
            android.graphics.Shader$TileMode r2 = V0.C2550p.a(r1)
            android.graphics.Shader$TileMode r1 = V0.C2550p.a(r1)
            r0.<init>(r3, r2, r1)
            return r0
    }

    public static final void d(long r6, p507z1.X r8, p308oi.p r9, p506z0.InterfaceC6988n r10, int r11) {
            r0 = -684938728(0xffffffffd72caa18, float:-1.8984655E14)
            z0.q r10 = r10.i(r0)
            r0 = r11 & 6
            if (r0 != 0) goto L16
            boolean r0 = r10.f(r6)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r11
            goto L17
        L16:
            r0 = r11
        L17:
            r1 = r11 & 48
            if (r1 != 0) goto L27
            boolean r1 = r10.O(r8)
            if (r1 == 0) goto L24
            r1 = 32
            goto L26
        L24:
            r1 = 16
        L26:
            r0 = r0 | r1
        L27:
            r1 = r11 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L37
            boolean r1 = r10.C(r9)
            if (r1 == 0) goto L34
            r1 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r1 = 128(0x80, float:1.8E-43)
        L36:
            r0 = r0 | r1
        L37:
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 == r2) goto L3f
            r1 = 1
            goto L40
        L3f:
            r1 = 0
        L40:
            r2 = r0 & 1
            boolean r1 = r10.s(r2, r1)
            if (r1 == 0) goto L72
            z0.T r1 = p446w0.S5.f78580a
            java.lang.Object r2 = r10.y(r1)
            z1.X r2 = (p507z1.X) r2
            z1.X r2 = r2.d(r8)
            z0.T r3 = p446w0.C6519w0.f79895a
            V0.y r4 = new V0.y
            r4.<init>(r6)
            z0.P0 r3 = r3.b(r4)
            z0.P0 r1 = r1.b(r2)
            z0.P0[] r1 = new p506z0.P0[]{r3, r1}
            int r0 = r0 >> 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r2 = 8
            r0 = r0 | r2
            p506z0.F.b(r1, r9, r10, r0)
            goto L75
        L72:
            r10.I()
        L75:
            z0.S0 r10 = r10.a0()
            if (r10 == 0) goto L86
            x0.n0 r0 = new x0.n0
            r1 = r6
            r3 = r8
            r4 = r9
            r5 = r11
            r0.<init>(r1, r3, r4, r5)
            r10.f85921d = r0
        L86:
            return
    }

    public static final android.graphics.RadialGradient e(float r7, long r8, java.util.ArrayList r10, java.util.List r11) {
            V0.C2549o.c(r10, r11)
            android.graphics.RadialGradient r0 = new android.graphics.RadialGradient
            r1 = 32
            long r1 = r8 >> r1
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r2
            int r8 = (int) r8
            float r2 = java.lang.Float.intBitsToFloat(r8)
            int[] r4 = V0.C2549o.a(r11)
            float[] r5 = V0.C2549o.b(r10, r11)
            r8 = 0
            android.graphics.Shader$TileMode r6 = V0.C2550p.a(r8)
            r3 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public static void f(Nh.a r8, Yh.a r9, Ah.b r10, Ph.d r11) {
            r0 = 1
            r1 = r0
        L2:
            boolean r2 = r11.f15481g
            java.lang.Object r3 = r8.poll()
            if (r3 != 0) goto Lc
            r4 = r0
            goto Ld
        Lc:
            r4 = 0
        Ld:
            boolean r5 = r11.f15480f
            if (r5 == 0) goto L15
            r8.clear()
            goto L1c
        L15:
            if (r2 == 0) goto L22
            if (r4 == 0) goto L22
            r9.b()
        L1c:
            if (r10 == 0) goto L2d
            r10.dispose()
            return
        L22:
            if (r4 == 0) goto L2e
            int r1 = -r1
            java.util.concurrent.atomic.AtomicInteger r2 = r11.f15476b
            int r1 = r2.addAndGet(r1)
            if (r1 != 0) goto L2
        L2d:
            return
        L2e:
            java.util.concurrent.atomic.AtomicLong r2 = r11.f15477c
            long r4 = r2.get()
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 == 0) goto L4e
            r11.r(r9, r3)
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 == 0) goto L2
            java.util.concurrent.atomic.AtomicLong r2 = r11.f15477c
            r3 = -1
            r2.addAndGet(r3)
            goto L2
        L4e:
            r8.clear()
            if (r10 == 0) goto L56
            r10.dispose()
        L56:
            Bh.c r8 = new Bh.c
            java.lang.String r10 = "Could not emit value due to lack of requests"
            r8.<init>(r10)
            r9.onError(r8)
            return
    }

    public static final com.apple.android.music.storeapi.api.ModelDiscoveryApi g() {
            java.lang.Class<lb.b> r0 = p243lb.b.class
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r1.b(r0)
            monitor-enter(r0)
            com.apple.android.music.storeapi.api.ModelDiscoveryApi r1 = Qd.b.f15820b     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L17
            com.apple.android.music.storeapi.api.ModelDiscoveryApi r1 = new com.apple.android.music.storeapi.api.ModelDiscoveryApi     // Catch: java.lang.Throwable -> L15
            r1.<init>()     // Catch: java.lang.Throwable -> L15
            Qd.b.f15820b = r1     // Catch: java.lang.Throwable -> L15
            goto L17
        L15:
            r1 = move-exception
            goto L26
        L17:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L15
            monitor-exit(r0)
            com.apple.android.music.storeapi.api.ModelDiscoveryApi r0 = Qd.b.f15820b
            if (r0 == 0) goto L1f
            return r0
        L1f:
            java.lang.String r0 = "sModelDiscoveryInstance"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
        L26:
            monitor-exit(r0)
            throw r1
    }

    public static O0.i h(O0.i r1, p173i1.C5045b r2) {
            i1.r r0 = new i1.r
            r0.<init>(r2)
            O0.i r1 = r1.d1(r0)
            return r1
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r0 = this;
            int r0 = r0.f15821a
            switch(r0) {
                case 2: goto L12;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r0 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.L4 r0 = (com.google.android.gms.internal.measurement.L4) r0
            java.lang.String r0 = r0.a0()
            return r0
        L12:
            com.google.android.gms.internal.measurement.g5 r0 = com.google.android.gms.internal.measurement.C4607g5.f53762b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.j5 r0 = (com.google.android.gms.internal.measurement.InterfaceC4628j5) r0
            boolean r0 = r0.a()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // Qd.a
    public long b() {
            r2 = this;
            long r0 = android.os.SystemClock.elapsedRealtime()
            return r0
    }
}
