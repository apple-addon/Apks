package I3;

/* JADX INFO: renamed from: I3.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1288i implements I3.y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f7084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O3.i f7085b;

    public C1288i(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            r1.f7084a = r2
            O3.i r0 = new O3.i
            r0.<init>(r2)
            r1.f7085b = r0
            return
    }

    @Override // I3.y0
    public final androidx.media3.exoplayer.j[] a(android.os.Handler r11, androidx.media3.exoplayer.c.b r12, androidx.media3.exoplayer.c.b r13, androidx.media3.exoplayer.c.b r14, androidx.media3.exoplayer.c.b r15) {
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            X3.i$c r1 = new X3.i$c
            android.content.Context r2 = r10.f7084a
            r1.<init>(r2)
            O3.i r5 = r10.f7085b
            r1.f25659c = r5
            r3 = 5000(0x1388, double:2.4703E-320)
            r1.f25660d = r3
            r1.f25661e = r11
            r1.f25662f = r12
            r12 = 50
            r1.f25663g = r12
            boolean r12 = r1.f25658b
            r3 = 1
            r12 = r12 ^ r3
            F3.m.y(r12)
            android.os.Handler r12 = r1.f25661e
            r9 = 0
            if (r12 != 0) goto L2c
            androidx.media3.exoplayer.c$b r4 = r1.f25662f
            if (r4 == 0) goto L32
        L2c:
            if (r12 == 0) goto L34
            androidx.media3.exoplayer.c$b r12 = r1.f25662f
            if (r12 == 0) goto L34
        L32:
            r12 = r3
            goto L35
        L34:
            r12 = r9
        L35:
            F3.m.y(r12)
            r1.f25658b = r3
            X3.i r12 = new X3.i
            r12.<init>(r1)
            r0.add(r12)
            K3.M$c r12 = new K3.M$c
            r12.<init>(r2)
            boolean r1 = r12.f10248d
            r1 = r1 ^ r3
            F3.m.y(r1)
            r12.f10248d = r3
            K3.M$e r1 = r12.f10247c
            if (r1 != 0) goto L5c
            K3.M$e r1 = new K3.M$e
            A3.l[] r4 = new A3.l[r9]
            r1.<init>(r4)
            r12.f10247c = r1
        L5c:
            K3.E r1 = r12.f10250f
            if (r1 != 0) goto L9d
            K3.J r1 = r12.f10251g
            if (r1 != 0) goto L6b
            K3.J r1 = new K3.J
            r1.<init>(r2)
            r12.f10251g = r1
        L6b:
            K3.N r1 = r12.f10249e
            if (r1 != 0) goto L73
            K3.N r1 = K3.M.b.f10244a
            r12.f10249e = r1
        L73:
            K3.E$a r1 = new K3.E$a
            r1.<init>(r2)
            if (r2 == 0) goto L7c
            r3 = 0
            goto L7e
        L7c:
            K3.a r3 = r12.f10246b
        L7e:
            android.content.Context r4 = r1.f10150a
            if (r4 != 0) goto L84
            r1.f10153d = r3
        L84:
            K3.J r3 = r12.f10251g
            r1.f10151b = r3
            K3.N r6 = r12.f10249e
            r1.f10152c = r6
            if (r3 != 0) goto L95
            K3.J r3 = new K3.J
            r3.<init>(r4)
            r1.f10151b = r3
        L95:
            K3.E r3 = new K3.E
            r3.<init>(r1)
            r12.f10250f = r3
            goto Lb0
        L9d:
            K3.J r1 = r12.f10251g
            if (r1 != 0) goto La3
            r1 = r3
            goto La4
        La3:
            r1 = r9
        La4:
            F3.m.y(r1)
            K3.N r1 = r12.f10249e
            if (r1 != 0) goto Lac
            goto Lad
        Lac:
            r3 = r9
        Lad:
            F3.m.y(r3)
        Lb0:
            K3.M r8 = new K3.M
            r8.<init>(r12)
            K3.Q r3 = new K3.Q
            android.content.Context r4 = r10.f7084a
            r6 = r11
            r7 = r13
            r3.<init>(r4, r5, r6, r7, r8)
            r0.add(r3)
            android.os.Looper r10 = r6.getLooper()
            T3.e r11 = new T3.e
            r11.<init>(r14, r10)
            r0.add(r11)
            android.os.Looper r10 = r6.getLooper()
            r11 = r9
        Ld2:
            r12 = 4
            if (r11 >= r12) goto Le0
            P3.b r12 = new P3.b
            r12.<init>(r15, r10)
            r0.add(r12)
            int r11 = r11 + 1
            goto Ld2
        Le0:
            Y3.b r10 = new Y3.b
            r10.<init>()
            r0.add(r10)
            N3.f r10 = new N3.f
            N3.b$a r11 = new N3.b$a
            r11.<init>(r2)
            r10.<init>(r11)
            r0.add(r10)
            androidx.media3.exoplayer.j[] r10 = new androidx.media3.exoplayer.j[r9]
            java.lang.Object[] r10 = r0.toArray(r10)
            androidx.media3.exoplayer.j[] r10 = (androidx.media3.exoplayer.j[]) r10
            return r10
    }

    @Override // I3.y0
    public final void b(androidx.media3.exoplayer.j r1) {
            r0 = this;
            r1.getClass()
            return
    }
}
