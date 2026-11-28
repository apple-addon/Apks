package I1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final float a(long r4, float r6, O1.c r7) {
            long r0 = O1.p.f14409c
            boolean r0 = O1.p.a(r4, r0)
            if (r0 == 0) goto L9
            return r6
        L9:
            long r0 = O1.p.b(r4)
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r2 = O1.r.a(r0, r2)
            if (r2 == 0) goto L1d
            float r4 = r7.H0(r4)
            return r4
        L1d:
            r2 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r7 = O1.r.a(r0, r2)
            if (r7 == 0) goto L2e
            float r4 = O1.p.c(r4)
            float r4 = r4 * r6
            return r4
        L2e:
            r4 = 2143289344(0x7fc00000, float:NaN)
            return r4
    }

    public static final float b(long r4, float r6, O1.c r7) {
            long r0 = O1.p.b(r4)
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r2 = O1.r.a(r0, r2)
            if (r2 == 0) goto L31
            float r0 = r7.y1()
            double r0 = (double) r0
            r2 = 4607407598781385933(0x3ff0cccccccccccd, double:1.05)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L2c
            long r0 = r7.U(r6)
            float r4 = O1.p.c(r4)
            float r5 = O1.p.c(r0)
            float r4 = r4 / r5
        L2a:
            float r4 = r4 * r6
            return r4
        L2c:
            float r4 = r7.H0(r4)
            return r4
        L31:
            r2 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r7 = O1.r.a(r0, r2)
            if (r7 == 0) goto L41
            float r4 = O1.p.c(r4)
            goto L2a
        L41:
            r4 = 2143289344(0x7fc00000, float:NaN)
            return r4
    }

    public static final void c(android.text.Spannable r2, long r3, int r5, int r6) {
            r0 = 16
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L14
            android.text.style.ForegroundColorSpan r0 = new android.text.style.ForegroundColorSpan
            int r3 = F3.m.L(r3)
            r0.<init>(r3)
            r3 = 33
            r2.setSpan(r0, r5, r6, r3)
        L14:
            return
    }

    public static final void d(android.text.Spannable r6, long r7, O1.c r9, int r10, int r11) {
            long r0 = O1.p.b(r7)
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r2 = O1.r.a(r0, r2)
            r3 = 33
            if (r2 == 0) goto L23
            android.text.style.AbsoluteSizeSpan r0 = new android.text.style.AbsoluteSizeSpan
            float r7 = r9.H0(r7)
            int r7 = p347qi.a.b(r7)
            r8 = 0
            r0.<init>(r7, r8)
            r6.setSpan(r0, r10, r11, r3)
            return
        L23:
            r4 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r9 = O1.r.a(r0, r4)
            if (r9 == 0) goto L3a
            android.text.style.RelativeSizeSpan r9 = new android.text.style.RelativeSizeSpan
            float r7 = O1.p.c(r7)
            r9.<init>(r7)
            r6.setSpan(r9, r10, r11, r3)
        L3a:
            return
    }

    public static final void e(android.text.Spannable r2, G1.c r3, int r4, int r5) {
            if (r3 == 0) goto L44
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r3, r1)
            r0.<init>(r1)
            java.util.List<G1.b> r3 = r3.f4538a
            java.util.Iterator r3 = r3.iterator()
        L13:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r3.next()
            G1.b r1 = (G1.b) r1
            java.util.Locale r1 = r1.f4536a
            r0.add(r1)
            goto L13
        L25:
            r3 = 0
            java.util.Locale[] r3 = new java.util.Locale[r3]
            java.lang.Object[] r3 = r0.toArray(r3)
            java.util.Locale[] r3 = (java.util.Locale[]) r3
            int r0 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r0)
            java.util.Locale[] r3 = (java.util.Locale[]) r3
            android.os.LocaleList r0 = new android.os.LocaleList
            r0.<init>(r3)
            android.text.style.LocaleSpan r3 = new android.text.style.LocaleSpan
            r3.<init>(r0)
            r0 = 33
            r2.setSpan(r3, r4, r5, r0)
        L44:
            return
    }

    public static final void f(android.text.Spannable r1, java.lang.Object r2, int r3, int r4) {
            r0 = 33
            r1.setSpan(r2, r3, r4, r0)
            return
    }
}
