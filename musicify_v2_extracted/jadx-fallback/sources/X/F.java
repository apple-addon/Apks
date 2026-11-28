package X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F implements W.L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X.C2677d f25162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X.C f25163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W.z0 f25164c;

    public F(X.C2677d r1, X.C r2, W.z0 r3) {
            r0 = this;
            r0.<init>()
            r0.f25162a = r1
            r0.f25163b = r2
            r0.f25164c = r3
            return
    }

    @Override // W.L
    public final int b(java.lang.Object r1) {
            r0 = this;
            W.z0 r0 = r0.f25164c
            int r0 = r0.b(r1)
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof X.F
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            X.F r2 = (X.F) r2
            X.C r2 = r2.f25163b
            X.C r1 = r1.f25163b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            return r1
    }

    @Override // W.L
    public final java.lang.Object f(int r2) {
            r1 = this;
            W.z0 r0 = r1.f25164c
            java.lang.Object r0 = r0.a(r2)
            if (r0 != 0) goto Lf
            X.C r1 = r1.f25163b
            java.lang.Object r1 = r1.j(r2)
            return r1
        Lf:
            return r0
    }

    @Override // W.L
    public final int getItemCount() {
            r0 = this;
            X.C r0 = r0.f25163b
            W.y0 r0 = r0.i()
            int r0 = r0.f24646b
            return r0
    }

    @Override // W.L
    public final void h(int r8, java.lang.Object r9, p506z0.InterfaceC6988n r10, int r11) {
            r7 = this;
            r0 = -1201380429(0xffffffffb86463b3, float:-5.4452288E-5)
            z0.q r5 = r10.i(r0)
            boolean r10 = r5.e(r8)
            if (r10 == 0) goto Lf
            r10 = 4
            goto L10
        Lf:
            r10 = 2
        L10:
            r10 = r10 | r11
            boolean r0 = r5.C(r9)
            if (r0 == 0) goto L1a
            r0 = 32
            goto L1c
        L1a:
            r0 = 16
        L1c:
            r10 = r10 | r0
            boolean r0 = r5.O(r7)
            if (r0 == 0) goto L26
            r0 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r0 = 128(0x80, float:1.8E-43)
        L28:
            r10 = r10 | r0
            r0 = r10 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            r2 = 1
            if (r0 == r1) goto L32
            r0 = r2
            goto L33
        L32:
            r0 = 0
        L33:
            r1 = r10 & 1
            boolean r0 = r5.s(r1, r0)
            if (r0 == 0) goto L5d
            X.d r0 = r7.f25162a
            W.e0 r3 = r0.f25225C
            X.D r0 = new X.D
            r0.<init>(r7, r8)
            r1 = 1142237095(0x441527a7, float:596.61957)
            H0.h r4 = H0.i.c(r1, r2, r0, r5)
            int r0 = r10 >> 3
            r0 = r0 & 14
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            int r10 = r10 << 3
            r10 = r10 & 112(0x70, float:1.57E-43)
            r6 = r0 | r10
            r2 = r8
            r1 = r9
            E0.x.g(r1, r2, r3, r4, r5, r6)
            goto L62
        L5d:
            r2 = r8
            r1 = r9
            r5.I()
        L62:
            z0.S0 r8 = r5.a0()
            if (r8 == 0) goto L6f
            X.E r9 = new X.E
            r9.<init>(r7, r2, r1, r11)
            r8.f85921d = r9
        L6f:
            return
    }

    public final int hashCode() {
            r0 = this;
            X.C r0 = r0.f25163b
            int r0 = r0.hashCode()
            return r0
    }
}
