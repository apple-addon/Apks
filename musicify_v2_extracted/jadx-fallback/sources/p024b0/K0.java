package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K0 implements p252m1.M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p024b0.J1 f34280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E1.Y f34282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.a<p024b0.O1> f34283d;

    public K0(p024b0.J1 r1, int r2, E1.Y r3, p308oi.a<p024b0.O1> r4) {
            r0 = this;
            r0.<init>()
            r0.f34280a = r1
            r0.f34281b = r2
            r0.f34282c = r3
            r0.f34283d = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p024b0.K0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            b0.K0 r5 = (p024b0.K0) r5
            b0.J1 r1 = r5.f34280a
            b0.J1 r3 = r4.f34280a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.f34281b
            int r3 = r5.f34281b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            E1.Y r1 = r4.f34282c
            E1.Y r3 = r5.f34282c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            oi.a<b0.O1> r4 = r4.f34283d
            oi.a<b0.O1> r5 = r5.f34283d
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L34
            return r2
        L34:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            b0.J1 r0 = r3.f34280a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f34281b
            int r0 = I.W.a(r2, r0, r1)
            E1.Y r2 = r3.f34282c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            oi.a<b0.O1> r3 = r3.f34283d
            int r3 = r3.hashCode()
            int r3 = r3 + r2
            return r3
    }

    @Override // p252m1.M
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r10, p252m1.Z r11, long r12) {
            r9 = this;
            int r0 = O1.a.g(r12)
            int r0 = r11.x(r0)
            int r1 = O1.a.h(r12)
            if (r0 >= r1) goto L10
            r2 = r12
            goto L1d
        L10:
            r6 = 0
            r7 = 0
            r4 = 0
            r5 = 2147483647(0x7fffffff, float:NaN)
            r8 = 13
            r2 = r12
            long r12 = O1.a.a(r2, r4, r5, r6, r7, r8)
        L1d:
            m1.y0 r11 = r11.z(r12)
            int r12 = r11.f65019a
            int r13 = O1.a.h(r2)
            int r4 = java.lang.Math.min(r12, r13)
            int r12 = r11.f65020b
            b0.J0 r0 = new b0.J0
            r5 = 0
            r1 = r9
            r2 = r10
            r3 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            bi.y r9 = p042bi.y.f36259a
            m1.b0 r9 = r2.G0(r4, r12, r9, r0)
            return r9
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "HorizontalScrollLayoutModifier(scrollerPosition="
            r0.<init>(r1)
            b0.J1 r1 = r2.f34280a
            r0.append(r1)
            java.lang.String r1 = ", cursorOffset="
            r0.append(r1)
            int r1 = r2.f34281b
            r0.append(r1)
            java.lang.String r1 = ", transformedText="
            r0.append(r1)
            E1.Y r1 = r2.f34282c
            r0.append(r1)
            java.lang.String r1 = ", textLayoutResultProvider="
            r0.append(r1)
            oi.a<b0.O1> r2 = r2.f34283d
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
