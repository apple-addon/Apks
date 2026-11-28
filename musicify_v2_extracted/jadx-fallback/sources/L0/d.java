package L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final java.lang.String a(java.lang.Object r1) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable()."
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static final java.lang.Object b(java.lang.Object[] r7, L0.u r8, p308oi.a r9, p506z0.InterfaceC6988n r10, int r11) {
            int r0 = r7.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r7, r0)
            int r7 = r11 << 3
            r7 = r7 & 7168(0x1c00, float:1.0045E-41)
            r11 = 384(0x180, float:5.38E-43)
            r5 = r11 | r7
            r6 = 0
            r2 = r8
            r3 = r9
            r4 = r10
            java.lang.Object r7 = c(r1, r2, r3, r4, r5, r6)
            return r7
    }

    @p020ai.InterfaceC2824d
    public static final java.lang.Object c(java.lang.Object[] r7, L0.u r8, p308oi.a r9, p506z0.InterfaceC6988n r10, int r11, int r12) {
            r12 = r12 & 2
            if (r12 == 0) goto L6
            L0.u r8 = L0.v.f11358a
        L6:
            r1 = r8
            long r2 = r10.m()
            r8 = 36
            Gj.C1149a.h(r8)
            java.lang.String r3 = java.lang.Long.toString(r2, r8)
            java.lang.String r8 = "toString(...)"
            kotlin.jvm.internal.l.f(r3, r8)
            java.lang.String r8 = "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>"
            kotlin.jvm.internal.l.e(r1, r8)
            z0.E1 r8 = L0.q.f11351a
            java.lang.Object r8 = r10.y(r8)
            r2 = r8
            L0.n r2 = (L0.n) r2
            java.lang.Object r8 = r10.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            r6 = 0
            if (r8 != r12) goto L54
            if (r2 == 0) goto L41
            java.lang.Object r8 = r2.d(r3)
            if (r8 == 0) goto L41
            java.lang.Object r0 = r1.f11357b
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r8 = r0.invoke(r8)
            goto L42
        L41:
            r8 = r6
        L42:
            if (r8 != 0) goto L48
            java.lang.Object r8 = r9.invoke()
        L48:
            r4 = r8
            L0.e r0 = new L0.e
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r10.t(r0)
            r8 = r0
            goto L55
        L54:
            r5 = r7
        L55:
            L0.e r8 = (L0.e) r8
            java.lang.Object[] r7 = r8.f11321e
            boolean r7 = java.util.Arrays.equals(r5, r7)
            if (r7 == 0) goto L61
            T r6 = r8.f11320d
        L61:
            if (r6 != 0) goto L67
            java.lang.Object r6 = r9.invoke()
        L67:
            boolean r7 = r10.C(r8)
            r9 = r11 & 112(0x70, float:1.57E-43)
            r9 = r9 ^ 48
            r0 = 32
            if (r9 <= r0) goto L79
            boolean r9 = r10.C(r1)
            if (r9 != 0) goto L7d
        L79:
            r9 = r11 & 48
            if (r9 != r0) goto L7f
        L7d:
            r9 = 1
            goto L80
        L7f:
            r9 = 0
        L80:
            r7 = r7 | r9
            boolean r9 = r10.C(r2)
            r7 = r7 | r9
            boolean r9 = r10.O(r3)
            r7 = r7 | r9
            boolean r9 = r10.C(r6)
            r7 = r7 | r9
            boolean r9 = r10.C(r5)
            r7 = r7 | r9
            java.lang.Object r9 = r10.A()
            if (r7 != 0) goto La0
            if (r9 != r12) goto L9e
            goto La0
        L9e:
            r5 = r6
            goto Lb0
        La0:
            L0.b r0 = new L0.b
            r4 = r6
            r6 = r5
            r5 = r4
            r4 = r3
            r3 = r2
            r2 = r1
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r10.t(r0)
            r9 = r0
        Lb0:
            oi.a r9 = (p308oi.a) r9
            z0.S r7 = p506z0.V.f85954a
            r10.D(r9)
            return r5
    }

    public static final <T> T d(java.lang.Object[] r7, p308oi.a<? extends T> r8, p506z0.InterfaceC6988n r9, int r10) {
            int r0 = r7.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r7, r0)
            L0.u r2 = L0.v.f11358a
            int r7 = r10 << 6
            r7 = r7 & 7168(0x1c00, float:1.0045E-41)
            r5 = r7 | 384(0x180, float:5.38E-43)
            r6 = 0
            r3 = r8
            r4 = r9
            java.lang.Object r7 = c(r1, r2, r3, r4, r5, r6)
            return r7
    }
}
