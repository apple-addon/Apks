package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class G3 {
    public static void a(U.E r10, O0.i r11, int r12, java.util.List r13, java.lang.String r14, p308oi.q r15, p308oi.p r16, int r17) {
            O0.i$a r4 = O0.i.a.f14365a
            r0 = r17 & 16
            r8 = 0
            if (r0 == 0) goto L9
            r5 = r8
            goto La
        L9:
            r5 = r14
        La:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "rowModifier"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r13, r0)
            r0 = 2
            if (r12 < r0) goto L41
            int r0 = r13.size()
            double r0 = (double) r0
            double r2 = (double) r12
            double r0 = r0 / r2
            double r0 = java.lang.Math.ceil(r0)
            int r9 = (int) r0
            Sb.F3 r0 = new Sb.F3
            r3 = r11
            r1 = r12
            r2 = r13
            r6 = r15
            r7 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            H0.h r11 = new H0.h
            r12 = -585902107(0xffffffffdd13d7e5, float:-6.658272E17)
            r13 = 1
            r11.<init>(r12, r0, r13)
            r12 = 6
            U.E.d(r10, r9, r8, r11, r12)
            return
        L41:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "numOfColumns must be at least 2. For a single-column list, use stackedListShelf."
            r10.<init>(r11)
            throw r10
    }
}
