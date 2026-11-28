package B0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class f<Key, Scope> {
    public static final void a(F.K<java.lang.Object, java.lang.Object> r5, Key r6, Scope r7) {
            int r0 = r5.i(r6)
            if (r0 >= 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            r2 = 0
            if (r1 == 0) goto Le
            r3 = r2
            goto L12
        Le:
            java.lang.Object[] r3 = r5.f3549c
            r3 = r3[r0]
        L12:
            if (r3 != 0) goto L15
            goto L30
        L15:
            boolean r4 = r3 instanceof F.L
            if (r4 == 0) goto L20
            r2 = r3
            F.L r2 = (F.L) r2
            r2.d(r7)
            goto L2f
        L20:
            if (r3 == r7) goto L2f
            F.L r4 = new F.L
            r4.<init>(r2)
            r4.d(r3)
            r4.d(r7)
            r7 = r4
            goto L30
        L2f:
            r7 = r3
        L30:
            if (r1 == 0) goto L3c
            int r0 = ~r0
            java.lang.Object[] r1 = r5.f3548b
            r1[r0] = r6
            java.lang.Object[] r5 = r5.f3549c
            r5[r0] = r7
            return
        L3c:
            java.lang.Object[] r5 = r5.f3549c
            r5[r0] = r7
            return
    }

    public static final boolean b(F.K<java.lang.Object, java.lang.Object> r3, Key r4, Scope r5) {
            java.lang.Object r0 = r3.d(r4)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r0 instanceof F.L
            if (r2 == 0) goto L1e
            F.L r0 = (F.L) r0
            boolean r5 = r0.l(r5)
            if (r5 == 0) goto L1d
            boolean r0 = r0.b()
            if (r0 == 0) goto L1d
            r3.k(r4)
        L1d:
            return r5
        L1e:
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L29
            r3.k(r4)
            r3 = 1
            return r3
        L29:
            return r1
    }

    public static final void c(F.K<java.lang.Object, java.lang.Object> r13, Scope r14) {
            long[] r0 = r13.f3547a
            int r1 = r0.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L61
            r2 = 0
            r3 = r2
        L9:
            r4 = r0[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L5c
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L23:
            if (r8 >= r6) goto L5a
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L56
            int r9 = r3 << 3
            int r9 = r9 + r8
            java.lang.Object[] r10 = r13.f3548b
            r10 = r10[r9]
            java.lang.Object[] r10 = r13.f3549c
            r10 = r10[r9]
            boolean r11 = r10 instanceof F.L
            if (r11 == 0) goto L4c
            java.lang.String r11 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>"
            kotlin.jvm.internal.l.e(r10, r11)
            F.L r10 = (F.L) r10
            r10.l(r14)
            boolean r10 = r10.b()
            goto L51
        L4c:
            if (r10 != r14) goto L50
            r10 = 1
            goto L51
        L50:
            r10 = r2
        L51:
            if (r10 == 0) goto L56
            r13.l(r9)
        L56:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L23
        L5a:
            if (r6 != r7) goto L61
        L5c:
            if (r3 == r1) goto L61
            int r3 = r3 + 1
            goto L9
        L61:
            return
    }
}
