package androidx.media3.exoplayer.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d implements androidx.media3.exoplayer.drm.l {
    protected p509z3.C7059w.e drmConfiguration;
    protected F3.f.a drmHttpDataSourceFactory;
    protected V3.i drmLoadErrorHandlingPolicy;
    protected final java.lang.Object lock;
    protected androidx.media3.exoplayer.drm.k manager;
    protected java.lang.String userAgent;

    public d() {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.lock = r0
            return
    }

    public androidx.media3.exoplayer.drm.k createManager(p509z3.C7059w.e r15) {
            r14 = this;
            r0 = 1
            android.os.Bundle r1 = r15.b()
            r1.toString()
            F3.f$a r1 = r14.drmHttpDataSourceFactory
            if (r1 == 0) goto Ld
            goto L16
        Ld:
            F3.p$a r1 = new F3.p$a
            r1.<init>()
            java.lang.String r2 = r14.userAgent
            r1.f3802b = r2
        L16:
            androidx.media3.exoplayer.drm.u r4 = new androidx.media3.exoplayer.drm.u
            android.net.Uri r2 = r15.f87044b
            r10 = 0
            if (r2 != 0) goto L1f
            r2 = r10
            goto L23
        L1f:
            java.lang.String r2 = r2.toString()
        L23:
            boolean r3 = r15.f87048f
            r4.<init>(r2, r3, r1)
            Uf.G<java.lang.String, java.lang.String> r1 = r15.f87045c
            Uf.L<java.util.Map$Entry<K, V>> r2 = r1.f22676a
            if (r2 != 0) goto L34
            Uf.m0$a r2 = r1.c()
            r1.f22676a = r2
        L34:
            Uf.z0 r1 = r2.r()
        L38:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L64
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            r3.getClass()
            r2.getClass()
            java.util.HashMap r5 = r4.f31966b
            monitor-enter(r5)
            java.util.HashMap r6 = r4.f31966b     // Catch: java.lang.Throwable -> L60
            r6.put(r3, r2)     // Catch: java.lang.Throwable -> L60
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L60
            goto L38
        L60:
            r0 = move-exception
            r14 = r0
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L60
            throw r14
        L64:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            int r1 = p509z3.C7048k.f86764a
            V3.h r1 = new V3.h
            r2 = -1
            r1.<init>(r2)
            java.util.UUID r3 = r15.f87043a
            r3.getClass()
            boolean r6 = r15.f87046d
            boolean r8 = r15.f87047e
            Uf.E<java.lang.Integer> r2 = r15.f87049g
            int[] r2 = Yf.b.n1(r2)
            int r7 = r2.length
            r9 = 0
            r11 = r9
        L83:
            if (r11 >= r7) goto L95
            r12 = r2[r11]
            r13 = 2
            if (r12 == r13) goto L8f
            if (r12 != r0) goto L8d
            goto L8f
        L8d:
            r12 = r9
            goto L90
        L8f:
            r12 = r0
        L90:
            F3.m.n(r12)
            int r11 = r11 + r0
            goto L83
        L95:
            java.lang.Object r0 = r2.clone()
            r7 = r0
            int[] r7 = (int[]) r7
            V3.i r14 = r14.drmLoadErrorHandlingPolicy
            if (r14 == 0) goto La2
            r9 = r14
            goto La3
        La2:
            r9 = r1
        La3:
            androidx.media3.exoplayer.drm.b r2 = new androidx.media3.exoplayer.drm.b
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            byte[] r14 = r15.f87050h
            if (r14 == 0) goto Lb1
            int r15 = r14.length
            byte[] r10 = java.util.Arrays.copyOf(r14, r15)
        Lb1:
            java.util.ArrayList r14 = r2.f31891m
            boolean r14 = r14.isEmpty()
            F3.m.y(r14)
            r2.f31900v = r10
            return r2
    }

    @Override // androidx.media3.exoplayer.drm.l
    public androidx.media3.exoplayer.drm.k get(p509z3.C7059w r3) {
            r2 = this;
            java.util.Objects.toString(r3)
            z3.w$g r0 = r3.f86990b
            r0.getClass()
            z3.w$g r3 = r3.f86990b
            z3.w$e r3 = r3.f87084c
            java.util.Objects.toString(r3)
            if (r3 != 0) goto L14
            androidx.media3.exoplayer.drm.k$a r2 = androidx.media3.exoplayer.drm.k.f31946a
            return r2
        L14:
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            z3.w$e r1 = r2.drmConfiguration     // Catch: java.lang.Throwable -> L28
            boolean r1 = r3.equals(r1)     // Catch: java.lang.Throwable -> L28
            if (r1 != 0) goto L2a
            r2.drmConfiguration = r3     // Catch: java.lang.Throwable -> L28
            androidx.media3.exoplayer.drm.k r3 = r2.createManager(r3)     // Catch: java.lang.Throwable -> L28
            r2.manager = r3     // Catch: java.lang.Throwable -> L28
            goto L2a
        L28:
            r2 = move-exception
            goto L31
        L2a:
            androidx.media3.exoplayer.drm.k r2 = r2.manager     // Catch: java.lang.Throwable -> L28
            r2.getClass()     // Catch: java.lang.Throwable -> L28
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            return r2
        L31:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            throw r2
    }

    public void setDrmHttpDataSourceFactory(F3.f.a r1) {
            r0 = this;
            r0.drmHttpDataSourceFactory = r1
            return
    }

    public void setDrmLoadErrorHandlingPolicy(V3.i r1) {
            r0 = this;
            r0.drmLoadErrorHandlingPolicy = r1
            return
    }

    @java.lang.Deprecated
    public void setDrmUserAgent(java.lang.String r1) {
            r0 = this;
            r0.userAgent = r1
            return
    }
}
