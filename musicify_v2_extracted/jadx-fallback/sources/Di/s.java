package Di;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements Dj.a.c, Ic.d, p522zh.o, Ve.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f2952b;

    public s() {
            r2 = this;
            r0 = 3
            r2.f2951a = r0
            r2.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r1 = 0
            r0.<init>(r1)
            r2.f2952b = r0
            return
    }

    public /* synthetic */ s(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2951a = r2
            r0.f2952b = r1
            r0.<init>()
            return
    }

    @Override // p522zh.o
    public void a(Ah.b r3) {
            r2 = this;
            D0.b r0 = new D0.b
            r1 = 3
            r0.<init>(r3, r1)
            java.lang.Object r2 = r2.f2952b
            Nj.l r2 = (Nj.C1709l) r2
            r2.u(r0)
            return
    }

    @Override // Ic.d
    public boolean c(java.lang.Object r4, java.io.File r5, Ic.i r6) {
            r3 = this;
            java.io.InputStream r4 = (java.io.InputStream) r4
            r6 = 65536(0x10000, float:9.1835E-41)
            java.lang.Class<byte[]> r0 = byte[].class
            java.lang.Object r3 = r3.f2952b
            Lc.g r3 = (Lc.g) r3
            java.lang.Object r6 = r3.d(r6, r0)
            byte[] r6 = (byte[]) r6
            r0 = 0
            r1 = 0
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34
        L17:
            int r5 = r4.read(r6)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25
            r1 = -1
            if (r5 == r1) goto L27
            r2.write(r6, r0, r5)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25
            goto L17
        L22:
            r4 = move-exception
            r1 = r2
            goto L43
        L25:
            r1 = r2
            goto L34
        L27:
            r2.close()     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L25
            r2.close()     // Catch: java.io.IOException -> L2d
        L2d:
            r3.h(r6)
            r0 = 1
            goto L42
        L32:
            r4 = move-exception
            goto L43
        L34:
            java.lang.String r4 = "StreamEncoder"
            r5 = 3
            android.util.Log.isLoggable(r4, r5)     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L3f
            r1.close()     // Catch: java.io.IOException -> L3f
        L3f:
            r3.h(r6)
        L42:
            return r0
        L43:
            if (r1 == 0) goto L48
            r1.close()     // Catch: java.io.IOException -> L48
        L48:
            r3.h(r6)
            throw r4
    }

    @Override // Dj.a.c
    public java.lang.Iterable d(java.lang.Object r5) {
            r4 = this;
            Ei.e r5 = (Ei.InterfaceC1072e) r5
            uj.Y r5 = r5.i()
            java.util.Collection r5 = r5.b()
            java.lang.String r0 = "getSupertypes(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r5 = r5.iterator()
        L1a:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L54
            java.lang.Object r1 = r5.next()
            uj.z r1 = (p426uj.AbstractC6333z) r1
            uj.Y r1 = r1.n0()
            Ei.h r1 = r1.d()
            r2 = 0
            if (r1 == 0) goto L36
            Ei.h r1 = r1.a()
            goto L37
        L36:
            r1 = r2
        L37:
            boolean r3 = r1 instanceof Ei.InterfaceC1072e
            if (r3 == 0) goto L3e
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            goto L3f
        L3e:
            r1 = r2
        L3f:
            if (r1 != 0) goto L42
            goto L4e
        L42:
            java.lang.Object r2 = r4.f2952b
            Di.t r2 = (Di.t) r2
            Ri.n r2 = r2.f(r1)
            if (r2 == 0) goto L4d
            goto L4e
        L4d:
            r2 = r1
        L4e:
            if (r2 == 0) goto L1a
            r0.add(r2)
            goto L1a
        L54:
            return r0
    }

    @Override // p522zh.o
    public void onError(java.lang.Throwable r1) {
            r0 = this;
            ai.q$a r1 = p020ai.r.a(r1)
            java.lang.Object r0 = r0.f2952b
            Nj.l r0 = (Nj.C1709l) r0
            r0.resumeWith(r1)
            return
    }

    @Override // p522zh.o, Ve.g
    public void onSuccess(java.lang.Object r3) {
            r2 = this;
            java.lang.Object r0 = r2.f2952b
            int r2 = r2.f2951a
            switch(r2) {
                case 2: goto L25;
                default: goto L7;
            }
        L7:
            com.google.android.gms.internal.cast.D0 r3 = (com.google.android.gms.internal.cast.D0) r3
            ge.b r2 = com.google.android.gms.internal.cast.C4417i0.f53157d
            r2 = 0
            if (r3 == 0) goto L1b
            com.google.android.gms.internal.cast.Q0 r3 = r3.f52886a
            com.google.android.gms.internal.cast.K0 r3 = r3.f52971b
            p283ne.C5538m.h(r3)
            int r3 = r3.f52937a
            r1 = 1
            if (r3 != r1) goto L1b
            r2 = r1
        L1b:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            Ve.l r0 = (Ve.l) r0
            r0.d(r2)
            return
        L25:
            Nj.l r0 = (Nj.C1709l) r0
            r0.resumeWith(r3)
            return
    }
}
