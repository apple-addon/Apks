package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H {
    public static final <T> T a(p506z0.J0 r1, p506z0.C<T> r2) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r2, r0)
            java.lang.Object r0 = r1.get(r2)
            if (r0 != 0) goto Lf
            z0.I1 r0 = r2.a()
        Lf:
            z0.I1 r0 = (p506z0.I1) r0
            java.lang.Object r1 = r0.a(r1)
            return r1
    }

    public static final p506z0.J0 b(p506z0.P0<?>[] r6, p506z0.J0 r7, p506z0.J0 r8) {
            H0.l r0 = H0.l.f5949d
            H0.l$a r1 = new H0.l$a
            r1.<init>(r0)
            int r0 = r6.length
            r2 = 0
        L9:
            if (r2 >= r0) goto L29
            r3 = r6[r2]
            z0.O0 r4 = r3.f85909a
            boolean r5 = r3.f85914f
            if (r5 != 0) goto L19
            boolean r5 = r7.containsKey(r4)
            if (r5 != 0) goto L26
        L19:
            java.lang.Object r5 = r8.get(r4)
            z0.I1 r5 = (p506z0.I1) r5
            z0.I1 r3 = r4.c(r3, r5)
            r1.put(r4, r3)
        L26:
            int r2 = r2 + 1
            goto L9
        L29:
            H0.l r6 = r1.i()
            return r6
    }
}
