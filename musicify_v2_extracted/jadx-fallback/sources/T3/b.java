package T3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends H3.h implements p450w4.i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p450w4.n f20813n;

    public b(p450w4.n r6) {
            r5 = this;
            r0 = 2
            w4.l[] r1 = new p450w4.l[r0]
            w4.m[] r0 = new p450w4.m[r0]
            r5.<init>(r1, r0)
            int r0 = r5.f6081g
            I extends H3.f[] r1 = r5.f6079e
            int r2 = r1.length
            r3 = 0
            if (r0 != r2) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = r3
        L13:
            F3.m.y(r0)
            int r0 = r1.length
        L17:
            if (r3 >= r0) goto L23
            r2 = r1[r3]
            r4 = 1024(0x400, float:1.435E-42)
            r2.o(r4)
            int r3 = r3 + 1
            goto L17
        L23:
            r5.f20813n = r6
            return
    }

    @Override // H3.h
    public final H3.f c() {
            r0 = this;
            w4.l r0 = new w4.l
            r0.<init>()
            return r0
    }

    @Override // H3.h
    public final H3.g d() {
            r1 = this;
            w4.g r0 = new w4.g
            r0.<init>(r1)
            return r0
    }

    @Override // H3.h
    public final H3.e e(java.lang.Throwable r2) {
            r1 = this;
            w4.j r1 = new w4.j
            java.lang.String r0 = "Unexpected decode error"
            r1.<init>(r0, r2)
            return r1
    }

    @Override // H3.h
    public final H3.e f(H3.f r5, H3.g r6, boolean r7) {
            r4 = this;
            w4.l r5 = (p450w4.l) r5
            w4.m r6 = (p450w4.m) r6
            java.nio.ByteBuffer r0 = r5.f6068d     // Catch: p450w4.j -> L36
            r0.getClass()     // Catch: p450w4.j -> L36
            byte[] r1 = r0.array()     // Catch: p450w4.j -> L36
            int r0 = r0.limit()     // Catch: p450w4.j -> L36
            w4.n r4 = r4.f20813n     // Catch: p450w4.j -> L36
            if (r7 == 0) goto L18
            r4.reset()     // Catch: p450w4.j -> L36
        L18:
            r7 = 0
            w4.h r4 = r4.a(r1, r7, r0)     // Catch: p450w4.j -> L36
            long r0 = r5.f6070f     // Catch: p450w4.j -> L36
            long r2 = r5.f80230j     // Catch: p450w4.j -> L36
            r6.f6073b = r0     // Catch: p450w4.j -> L36
            r6.f80231d = r4     // Catch: p450w4.j -> L36
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L2f
            goto L30
        L2f:
            r0 = r2
        L30:
            r6.f80232e = r0     // Catch: p450w4.j -> L36
            r6.f6074c = r7     // Catch: p450w4.j -> L36
            r4 = 0
            return r4
        L36:
            r4 = move-exception
            return r4
    }

    @Override // p450w4.i
    public final void setPositionUs(long r1) {
            r0 = this;
            return
    }
}
