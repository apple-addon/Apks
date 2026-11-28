package V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f23050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.io.Serializable f23051b;

    public P(int[] r1, int[] r2) {
            r0 = this;
            r0.<init>()
            r0.f23050a = r1
            r0.f23051b = r2
            return
    }

    public static void a(p291o1.E r10) {
            int r0 = r10.f66506s0
            if (r0 <= 0) goto La6
            o1.J r0 = r10.f66496j0
            o1.E$d r0 = r0.f66532d
            o1.E$d r1 = o1.E.d.Idle
            r2 = 0
            if (r0 != r1) goto L90
            boolean r0 = r10.C()
            if (r0 != 0) goto L90
            boolean r0 = r10.D()
            if (r0 != 0) goto L90
            boolean r0 = r10.f66507t0
            if (r0 == 0) goto L1f
            goto L90
        L1f:
            boolean r0 = r10.h()
            if (r0 != 0) goto L27
            goto L90
        L27:
            o1.b0 r0 = r10.f66494i0
            O0.i$c r0 = r0.f66680f
            int r1 = r0.f14370d
            r3 = 256(0x100, float:3.59E-43)
            r1 = r1 & r3
            if (r1 == 0) goto L90
        L32:
            if (r0 == 0) goto L90
            int r1 = r0.f14369c
            r1 = r1 & r3
            if (r1 == 0) goto L88
            r1 = 0
            r4 = r0
            r5 = r1
        L3c:
            if (r4 == 0) goto L88
            boolean r6 = r4 instanceof p291o1.InterfaceC5584t
            if (r6 == 0) goto L4c
            o1.t r4 = (p291o1.InterfaceC5584t) r4
            o1.d0 r6 = p291o1.C5571k.e(r4, r3)
            r4.m(r6)
            goto L83
        L4c:
            int r6 = r4.f14369c
            r6 = r6 & r3
            if (r6 == 0) goto L83
            boolean r6 = r4 instanceof p291o1.AbstractC5575m
            if (r6 == 0) goto L83
            r6 = r4
            o1.m r6 = (p291o1.AbstractC5575m) r6
            O0.i$c r6 = r6.f66782M
            r7 = r2
        L5b:
            r8 = 1
            if (r6 == 0) goto L80
            int r9 = r6.f14369c
            r9 = r9 & r3
            if (r9 == 0) goto L7d
            int r7 = r7 + 1
            if (r7 != r8) goto L69
            r4 = r6
            goto L7d
        L69:
            if (r5 != 0) goto L74
            B0.c r5 = new B0.c
            r8 = 16
            O0.i$c[] r8 = new O0.i.c[r8]
            r5.<init>(r2, r8)
        L74:
            if (r4 == 0) goto L7a
            r5.e(r4)
            r4 = r1
        L7a:
            r5.e(r6)
        L7d:
            O0.i$c r6 = r6.f14372f
            goto L5b
        L80:
            if (r7 != r8) goto L83
            goto L3c
        L83:
            O0.i$c r4 = p291o1.C5571k.b(r5)
            goto L3c
        L88:
            int r1 = r0.f14370d
            r1 = r1 & r3
            if (r1 == 0) goto L90
            O0.i$c r0 = r0.f14372f
            goto L32
        L90:
            r10.f66505r0 = r2
            B0.c r10 = r10.K()
            T[] r0 = r10.f755a
            int r10 = r10.f757c
        L9a:
            if (r2 >= r10) goto La6
            r1 = r0[r2]
            o1.E r1 = (p291o1.E) r1
            a(r1)
            int r2 = r2 + 1
            goto L9a
        La6:
            return
    }

    public java.lang.Object b() {
            r9 = this;
            java.lang.Object r0 = r9.f23050a
            com.google.android.gms.internal.measurement.x2 r0 = (com.google.android.gms.internal.measurement.C4722x2) r0
            java.io.Serializable r9 = r9.f23051b
            java.lang.String r9 = (java.lang.String) r9
            android.content.Context r0 = r0.f53926a
            r0.getClass()
            android.content.ContentResolver r0 = r0.getContentResolver()
            com.google.android.gms.internal.measurement.k2 r1 = com.google.android.gms.internal.measurement.C4618i2.f53781a
            if (r0 == 0) goto L12e
            monitor-enter(r1)
            java.util.HashMap<java.lang.String, java.lang.String> r2 = r1.f53795b     // Catch: java.lang.Throwable -> L3e
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L41
            java.util.concurrent.atomic.AtomicBoolean r2 = r1.f53794a     // Catch: java.lang.Throwable -> L3e
            r2.set(r4)     // Catch: java.lang.Throwable -> L3e
            java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Throwable -> L3e
            r5 = 16
            r6 = 1065353216(0x3f800000, float:1.0)
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L3e
            r1.f53795b = r2     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r2 = new java.lang.Object     // Catch: java.lang.Throwable -> L3e
            r2.<init>()     // Catch: java.lang.Throwable -> L3e
            r1.f53800g = r2     // Catch: java.lang.Throwable -> L3e
            android.net.Uri r2 = com.google.android.gms.internal.measurement.C4611h2.f53768a     // Catch: java.lang.Throwable -> L3e
            com.google.android.gms.internal.measurement.n2 r5 = new com.google.android.gms.internal.measurement.n2     // Catch: java.lang.Throwable -> L3e
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L3e
            r0.registerContentObserver(r2, r3, r5)     // Catch: java.lang.Throwable -> L3e
            goto L6b
        L3e:
            r9 = move-exception
            goto L12c
        L41:
            java.util.concurrent.atomic.AtomicBoolean r2 = r1.f53794a     // Catch: java.lang.Throwable -> L3e
            boolean r2 = r2.getAndSet(r4)     // Catch: java.lang.Throwable -> L3e
            if (r2 == 0) goto L6b
            java.util.HashMap<java.lang.String, java.lang.String> r2 = r1.f53795b     // Catch: java.lang.Throwable -> L3e
            r2.clear()     // Catch: java.lang.Throwable -> L3e
            java.util.HashMap<java.lang.String, java.lang.Boolean> r2 = r1.f53796c     // Catch: java.lang.Throwable -> L3e
            r2.clear()     // Catch: java.lang.Throwable -> L3e
            java.util.HashMap<java.lang.String, java.lang.Integer> r2 = r1.f53797d     // Catch: java.lang.Throwable -> L3e
            r2.clear()     // Catch: java.lang.Throwable -> L3e
            java.util.HashMap<java.lang.String, java.lang.Long> r2 = r1.f53798e     // Catch: java.lang.Throwable -> L3e
            r2.clear()     // Catch: java.lang.Throwable -> L3e
            java.util.HashMap<java.lang.String, java.lang.Float> r2 = r1.f53799f     // Catch: java.lang.Throwable -> L3e
            r2.clear()     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r2 = new java.lang.Object     // Catch: java.lang.Throwable -> L3e
            r2.<init>()     // Catch: java.lang.Throwable -> L3e
            r1.f53800g = r2     // Catch: java.lang.Throwable -> L3e
            r1.f53801h = r4     // Catch: java.lang.Throwable -> L3e
        L6b:
            java.lang.Object r2 = r1.f53800g     // Catch: java.lang.Throwable -> L3e
            java.util.HashMap<java.lang.String, java.lang.String> r5 = r1.f53795b     // Catch: java.lang.Throwable -> L3e
            boolean r5 = r5.containsKey(r9)     // Catch: java.lang.Throwable -> L3e
            r6 = 0
            if (r5 == 0) goto L83
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r1.f53795b     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r9 = r0.get(r9)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L3e
            if (r9 == 0) goto L81
            r6 = r9
        L81:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3e
            return r6
        L83:
            java.lang.String[] r5 = r1.f53802i     // Catch: java.lang.Throwable -> L3e
            int r7 = r5.length     // Catch: java.lang.Throwable -> L3e
        L86:
            if (r4 >= r7) goto L104
            r8 = r5[r4]     // Catch: java.lang.Throwable -> L3e
            boolean r8 = r9.startsWith(r8)     // Catch: java.lang.Throwable -> L3e
            if (r8 == 0) goto L101
            boolean r2 = r1.f53801h     // Catch: java.lang.Throwable -> L3e
            if (r2 != 0) goto Lff
            java.lang.String[] r2 = r1.f53802i     // Catch: java.lang.Throwable -> L3e
            com.google.android.gms.internal.measurement.l2 r4 = r1.f53803j     // Catch: java.lang.Throwable -> L3e com.google.android.gms.internal.measurement.C4667p2 -> Lea
            com.apple.android.music.library3.X0 r5 = new com.apple.android.music.library3.X0     // Catch: java.lang.Throwable -> L3e com.google.android.gms.internal.measurement.C4667p2 -> Lea
            r5.<init>()     // Catch: java.lang.Throwable -> L3e com.google.android.gms.internal.measurement.C4667p2 -> Lea
            r4.getClass()     // Catch: java.lang.Throwable -> L3e com.google.android.gms.internal.measurement.C4667p2 -> Lea
            java.util.HashMap r0 = com.google.android.gms.internal.measurement.C4639l2.b(r0, r2, r5)     // Catch: java.lang.Throwable -> L3e com.google.android.gms.internal.measurement.C4667p2 -> Lea
            boolean r2 = r0.isEmpty()     // Catch: java.lang.Throwable -> L3e
            if (r2 != 0) goto Ld2
            java.util.Set r2 = r0.keySet()     // Catch: java.lang.Throwable -> L3e
            java.util.HashMap<java.lang.String, java.lang.Boolean> r4 = r1.f53796c     // Catch: java.lang.Throwable -> L3e
            java.util.Set r4 = r4.keySet()     // Catch: java.lang.Throwable -> L3e
            r2.removeAll(r4)     // Catch: java.lang.Throwable -> L3e
            java.util.HashMap<java.lang.String, java.lang.Integer> r4 = r1.f53797d     // Catch: java.lang.Throwable -> L3e
            java.util.Set r4 = r4.keySet()     // Catch: java.lang.Throwable -> L3e
            r2.removeAll(r4)     // Catch: java.lang.Throwable -> L3e
            java.util.HashMap<java.lang.String, java.lang.Long> r4 = r1.f53798e     // Catch: java.lang.Throwable -> L3e
            java.util.Set r4 = r4.keySet()     // Catch: java.lang.Throwable -> L3e
            r2.removeAll(r4)     // Catch: java.lang.Throwable -> L3e
            java.util.HashMap<java.lang.String, java.lang.Float> r4 = r1.f53799f     // Catch: java.lang.Throwable -> L3e
            java.util.Set r4 = r4.keySet()     // Catch: java.lang.Throwable -> L3e
            r2.removeAll(r4)     // Catch: java.lang.Throwable -> L3e
        Ld2:
            boolean r2 = r0.isEmpty()     // Catch: java.lang.Throwable -> L3e
            if (r2 != 0) goto Le8
            java.util.HashMap<java.lang.String, java.lang.String> r2 = r1.f53795b     // Catch: java.lang.Throwable -> L3e
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L3e
            if (r2 == 0) goto Le3
            r1.f53795b = r0     // Catch: java.lang.Throwable -> L3e
            goto Le8
        Le3:
            java.util.HashMap<java.lang.String, java.lang.String> r2 = r1.f53795b     // Catch: java.lang.Throwable -> L3e
            r2.putAll(r0)     // Catch: java.lang.Throwable -> L3e
        Le8:
            r1.f53801h = r3     // Catch: java.lang.Throwable -> L3e
        Lea:
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r1.f53795b     // Catch: java.lang.Throwable -> L3e
            boolean r0 = r0.containsKey(r9)     // Catch: java.lang.Throwable -> L3e
            if (r0 == 0) goto Lff
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r1.f53795b     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r9 = r0.get(r9)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L3e
            if (r9 == 0) goto Lfd
            r6 = r9
        Lfd:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3e
            goto L12b
        Lff:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3e
            goto L12b
        L101:
            int r4 = r4 + 1
            goto L86
        L104:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3e
            com.google.android.gms.internal.measurement.l2 r3 = r1.f53803j     // Catch: com.google.android.gms.internal.measurement.C4667p2 -> L12b
            r3.getClass()     // Catch: com.google.android.gms.internal.measurement.C4667p2 -> L12b
            java.lang.String r0 = com.google.android.gms.internal.measurement.C4639l2.a(r0, r9)     // Catch: com.google.android.gms.internal.measurement.C4667p2 -> L12b
            if (r0 == 0) goto L117
            boolean r3 = r0.equals(r6)
            if (r3 == 0) goto L117
            r0 = r6
        L117:
            monitor-enter(r1)
            java.lang.Object r3 = r1.f53800g     // Catch: java.lang.Throwable -> L122
            if (r2 != r3) goto L124
            java.util.HashMap<java.lang.String, java.lang.String> r2 = r1.f53795b     // Catch: java.lang.Throwable -> L122
            r2.put(r9, r0)     // Catch: java.lang.Throwable -> L122
            goto L124
        L122:
            r9 = move-exception
            goto L129
        L124:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L122
            if (r0 == 0) goto L128
            return r0
        L128:
            return r6
        L129:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L122
            throw r9
        L12b:
            return r6
        L12c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3e
            throw r9
        L12e:
            r1.getClass()
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "ContentResolver needed with GservicesDelegateSupplier.init()"
            r9.<init>(r0)
            throw r9
    }
}
