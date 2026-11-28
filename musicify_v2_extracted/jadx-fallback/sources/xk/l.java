package xk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l {
    public static final java.util.LinkedHashMap a(java.util.ArrayList r4) {
            java.lang.String r0 = wk.z.f82455b
            java.lang.String r0 = "/"
            wk.z r0 = wk.z.a.a(r0)
            xk.h r1 = new xk.h
            r1.<init>(r0)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r0, r1)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r2}
            java.util.LinkedHashMap r0 = p042bi.H.t(r0)
            xk.i r1 = new xk.i
            r1.<init>()
            java.util.List r4 = p042bi.v.E0(r4, r1)
            java.util.Iterator r4 = r4.iterator()
        L27:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L63
            java.lang.Object r1 = r4.next()
            xk.h r1 = (xk.h) r1
            wk.z r2 = r1.f84156a
            java.lang.Object r2 = r0.put(r2, r1)
            xk.h r2 = (xk.h) r2
            if (r2 != 0) goto L27
        L3d:
            wk.z r1 = r1.f84156a
            wk.z r2 = r1.e()
            if (r2 != 0) goto L46
            goto L27
        L46:
            java.lang.Object r3 = r0.get(r2)
            xk.h r3 = (xk.h) r3
            if (r3 == 0) goto L54
            java.util.ArrayList r2 = r3.f84163h
            r2.add(r1)
            goto L27
        L54:
            xk.h r3 = new xk.h
            r3.<init>(r2)
            r0.put(r2, r3)
            java.util.ArrayList r2 = r3.f84163h
            r2.add(r1)
            r1 = r3
            goto L3d
        L63:
            return r0
    }

    public static final java.lang.String b(int r1) {
            r0 = 16
            Gj.C1149a.h(r0)
            java.lang.String r1 = java.lang.Integer.toString(r1, r0)
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            java.lang.String r0 = "0x"
            java.lang.String r1 = r0.concat(r1)
            return r1
    }

    public static final xk.h c(wk.C r22) throws java.io.IOException {
            r5 = r22
            int r0 = r5.j()
            r1 = 33639248(0x2014b50, float:9.499037E-38)
            if (r0 != r1) goto L141
            r0 = 4
            r5.r(r0)
            short r0 = r5.m()
            r1 = 65535(0xffff, float:9.1834E-41)
            r2 = r0 & r1
            r0 = r0 & 1
            if (r0 != 0) goto L129
            short r0 = r5.m()
            r10 = r0 & r1
            short r0 = r5.m()
            r2 = r0 & r1
            short r3 = r5.m()
            r4 = r3 & r1
            r8 = 0
            r6 = -1
            if (r2 != r6) goto L36
            r0 = 0
        L34:
            r11 = r0
            goto L6a
        L36:
            java.util.GregorianCalendar r11 = new java.util.GregorianCalendar
            r11.<init>()
            r6 = 14
            r11.set(r6, r8)
            int r6 = r4 >> 9
            r6 = r6 & 127(0x7f, float:1.78E-43)
            int r12 = r6 + 1980
            int r4 = r4 >> 5
            r4 = r4 & 15
            r14 = r3 & 31
            int r3 = r2 >> 11
            r15 = r3 & 31
            int r2 = r2 >> 5
            r16 = r2 & 63
            r0 = r0 & 31
            int r17 = r0 << 1
            int r13 = r4 + (-1)
            r11.set(r12, r13, r14, r15, r16, r17)
            java.util.Date r0 = r11.getTime()
            long r2 = r0.getTime()
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            goto L34
        L6a:
            r5.j()
            kotlin.jvm.internal.E r6 = new kotlin.jvm.internal.E
            r6.<init>()
            int r0 = r5.j()
            long r2 = (long) r0
            r12 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r12
            r6.f62968a = r2
            kotlin.jvm.internal.E r4 = new kotlin.jvm.internal.E
            r4.<init>()
            int r0 = r5.j()
            long r2 = (long) r0
            long r2 = r2 & r12
            r4.f62968a = r2
            short r0 = r5.m()
            r0 = r0 & r1
            short r2 = r5.m()
            r9 = r2 & r1
            short r2 = r5.m()
            r14 = r2 & r1
            r1 = 8
            r5.r(r1)
            kotlin.jvm.internal.E r7 = new kotlin.jvm.internal.E
            r7.<init>()
            int r1 = r5.j()
            long r1 = (long) r1
            long r1 = r1 & r12
            r7.f62968a = r1
            long r0 = (long) r0
            java.lang.String r15 = r5.n(r0)
            boolean r0 = Gj.A.G(r15, r8)
            if (r0 != 0) goto L121
            long r0 = r4.f62968a
            int r0 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            r16 = 0
            r1 = 8
            if (r0 != 0) goto Lc8
            long r2 = (long) r1
        Lc5:
            r18 = r12
            goto Lcb
        Lc8:
            r2 = r16
            goto Lc5
        Lcb:
            long r12 = r6.f62968a
            int r0 = (r12 > r18 ? 1 : (r12 == r18 ? 0 : -1))
            if (r0 != 0) goto Ld3
            long r12 = (long) r1
            long r2 = r2 + r12
        Ld3:
            long r12 = r7.f62968a
            int r0 = (r12 > r18 ? 1 : (r12 == r18 ? 0 : -1))
            if (r0 != 0) goto Ldb
            long r0 = (long) r1
            long r2 = r2 + r0
        Ldb:
            kotlin.jvm.internal.B r1 = new kotlin.jvm.internal.B
            r1.<init>()
            xk.j r0 = new xk.j
            r0.<init>(r1, r2, r4, r5, r6, r7)
            d(r5, r9, r0)
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 <= 0) goto Lf9
            boolean r0 = r1.f62965a
            if (r0 == 0) goto Lf1
            goto Lf9
        Lf1:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "bad zip: zip64 extra required but absent"
            r0.<init>(r1)
            throw r0
        Lf9:
            long r0 = (long) r14
            java.lang.String r5 = r5.n(r0)
            java.lang.String r0 = wk.z.f82455b
            java.lang.String r0 = "/"
            wk.z r1 = wk.z.a.a(r0)
            wk.z r3 = r1.n(r15)
            boolean r0 = Gj.w.x(r15, r0, r8)
            xk.h r2 = new xk.h
            long r8 = r6.f62968a
            long r12 = r4.f62968a
            long r6 = r7.f62968a
            r20 = r12
            r12 = r6
            r6 = r8
            r8 = r20
            r4 = r0
            r2.<init>(r3, r4, r5, r6, r8, r10, r11, r12)
            return r2
        L121:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "bad zip: filename contains 0x00"
            r0.<init>(r1)
            throw r0
        L129:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "unsupported zip: general purpose bit flag="
            r1.<init>(r3)
            java.lang.String r2 = b(r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L141:
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "bad zip: expected "
            r3.<init>(r4)
            java.lang.String r1 = b(r1)
            r3.append(r1)
            java.lang.String r1 = " but was "
            r3.append(r1)
            java.lang.String r0 = b(r0)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
    }

    public static final void d(wk.C r11, int r12, p308oi.p r13) {
            long r0 = (long) r12
        L1:
            r2 = 0
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r12 == 0) goto L62
            r4 = 4
            int r12 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r12 < 0) goto L5a
            short r12 = r11.m()
            r4 = 65535(0xffff, float:9.1834E-41)
            r12 = r12 & r4
            short r4 = r11.m()
            long r4 = (long) r4
            r6 = 65535(0xffff, double:3.23786E-319)
            long r4 = r4 & r6
            r6 = 4
            long r6 = (long) r6
            long r0 = r0 - r6
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 < 0) goto L52
            r11.p(r4)
            wk.f r6 = r11.f82377b
            long r7 = r6.f82414b
            java.lang.Integer r9 = java.lang.Integer.valueOf(r12)
            java.lang.Long r10 = java.lang.Long.valueOf(r4)
            r13.invoke(r9, r10)
            long r9 = r6.f82414b
            long r9 = r9 + r4
            long r9 = r9 - r7
            int r2 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r2 < 0) goto L46
            if (r2 <= 0) goto L44
            r6.C(r9)
        L44:
            long r0 = r0 - r4
            goto L1
        L46:
            java.io.IOException r11 = new java.io.IOException
            java.lang.String r13 = "unsupported zip: too many bytes processed for "
            java.lang.String r12 = F9.c.a(r12, r13)
            r11.<init>(r12)
            throw r11
        L52:
            java.io.IOException r11 = new java.io.IOException
            java.lang.String r12 = "bad zip: truncated value in extra field"
            r11.<init>(r12)
            throw r11
        L5a:
            java.io.IOException r11 = new java.io.IOException
            java.lang.String r12 = "bad zip: truncated header in extra field"
            r11.<init>(r12)
            throw r11
        L62:
            return
    }

    public static final wk.C6721k e(wk.C r13, wk.C6721k r14) {
            kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
            r0.<init>()
            r1 = 0
            if (r14 == 0) goto Lb
            java.lang.Long r2 = r14.f82431f
            goto Lc
        Lb:
            r2 = r1
        Lc:
            r0.f62969a = r2
            kotlin.jvm.internal.F r2 = new kotlin.jvm.internal.F
            r2.<init>()
            kotlin.jvm.internal.F r3 = new kotlin.jvm.internal.F
            r3.<init>()
            int r4 = r13.j()
            r5 = 67324752(0x4034b50, float:1.5433558E-36)
            if (r4 != r5) goto L8c
            r4 = 2
            r13.r(r4)
            short r4 = r13.m()
            r5 = 65535(0xffff, float:9.1834E-41)
            r6 = r4 & r5
            r4 = r4 & 1
            if (r4 != 0) goto L74
            r6 = 18
            r13.r(r6)
            short r4 = r13.m()
            long r6 = (long) r4
            r8 = 65535(0xffff, double:3.23786E-319)
            long r6 = r6 & r8
            short r4 = r13.m()
            r4 = r4 & r5
            r13.r(r6)
            if (r14 != 0) goto L50
            long r2 = (long) r4
            r13.r(r2)
            return r1
        L50:
            xk.k r1 = new xk.k
            r1.<init>(r13, r0, r2, r3)
            d(r13, r4, r1)
            wk.k r5 = new wk.k
            T r13 = r3.f62969a
            r10 = r13
            java.lang.Long r10 = (java.lang.Long) r10
            T r13 = r0.f62969a
            r11 = r13
            java.lang.Long r11 = (java.lang.Long) r11
            T r13 = r2.f62969a
            r12 = r13
            java.lang.Long r12 = (java.lang.Long) r12
            r8 = 0
            java.lang.Long r9 = r14.f82429d
            boolean r6 = r14.f82426a
            boolean r7 = r14.f82427b
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            return r5
        L74:
            java.io.IOException r13 = new java.io.IOException
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "unsupported zip: general purpose bit flag="
            r14.<init>(r0)
            java.lang.String r0 = b(r6)
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
        L8c:
            java.io.IOException r13 = new java.io.IOException
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "bad zip: expected "
            r14.<init>(r0)
            java.lang.String r0 = b(r5)
            r14.append(r0)
            java.lang.String r0 = " but was "
            r14.append(r0)
            java.lang.String r0 = b(r4)
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
    }
}
