package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d2 implements p252m1.M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p024b0.J1 f34489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E1.Y f34491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.a<p024b0.O1> f34492d;

    public d2(p024b0.J1 r1, int r2, E1.Y r3, p308oi.a<p024b0.O1> r4) {
            r0 = this;
            r0.<init>()
            r0.f34489a = r1
            r0.f34490b = r2
            r0.f34491c = r3
            r0.f34492d = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p024b0.d2
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            b0.d2 r5 = (p024b0.d2) r5
            b0.J1 r1 = r5.f34489a
            b0.J1 r3 = r4.f34489a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.f34490b
            int r3 = r5.f34490b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            E1.Y r1 = r4.f34491c
            E1.Y r3 = r5.f34491c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            oi.a<b0.O1> r4 = r4.f34492d
            oi.a<b0.O1> r5 = r5.f34492d
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L34
            return r2
        L34:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            b0.J1 r0 = r3.f34489a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f34490b
            int r0 = I.W.a(r2, r0, r1)
            E1.Y r2 = r3.f34491c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            oi.a<b0.O1> r3 = r3.f34492d
            int r3 = r3.hashCode()
            int r3 = r3 + r2
            return r3
    }

    @Override // p252m1.M
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r8, p252m1.Z r9, long r10) {
            r7 = this;
            r4 = 0
            r5 = 2147483647(0x7fffffff, float:NaN)
            r2 = 0
            r3 = 0
            r6 = 7
            r0 = r10
            long r10 = O1.a.a(r0, r2, r3, r4, r5, r6)
            m1.y0 r9 = r9.z(r10)
            int r10 = r9.f65020b
            int r11 = O1.a.g(r0)
            int r10 = java.lang.Math.min(r10, r11)
            int r11 = r9.f65019a
            b0.c2 r0 = new b0.c2
            r0.<init>(r7, r9, r10)
            bi.y r7 = p042bi.y.f36259a
            m1.b0 r7 = r8.G0(r11, r10, r7, r0)
            return r7
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "VerticalScrollLayoutModifier(scrollerPosition="
            r0.<init>(r1)
            b0.J1 r1 = r2.f34489a
            r0.append(r1)
            java.lang.String r1 = ", cursorOffset="
            r0.append(r1)
            int r1 = r2.f34490b
            r0.append(r1)
            java.lang.String r1 = ", transformedText="
            r0.append(r1)
            E1.Y r1 = r2.f34491c
            r0.append(r1)
            java.lang.String r1 = ", textLayoutResultProvider="
            r0.append(r1)
            oi.a<b0.O1> r2 = r2.f34492d
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
