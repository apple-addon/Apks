package Wi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public static final Wi.x a(Yi.m r2, p021aj.c r3, p021aj.g r4, boolean r5, boolean r6, boolean r7) {
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r3, r0)
            ej.h$f<Yi.m, bj.a$c> r0 = p043bj.a.f36264d
            java.lang.String r1 = "propertySignature"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = p021aj.e.a(r2, r0)
            bj.a$c r0 = (bj.a.c) r0
            r1 = 0
            if (r0 != 0) goto L1b
            goto L50
        L1b:
            if (r5 == 0) goto L2b
            ej.f r5 = p065cj.h.f37361a
            cj.d$a r2 = p065cj.h.b(r2, r3, r4, r7)
            if (r2 != 0) goto L26
            goto L50
        L26:
            Wi.x r2 = Wi.x.a.a(r2)
            return r2
        L2b:
            if (r6 == 0) goto L50
            int r2 = r0.f36298b
            r4 = 2
            r2 = r2 & r4
            if (r2 != r4) goto L50
            bj.a$b r2 = r0.f36300d
            java.lang.String r4 = "getSyntheticMethod(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            int r4 = r2.f36289c
            java.lang.String r4 = r3.c(r4)
            int r2 = r2.f36290d
            java.lang.String r2 = r3.c(r2)
            Wi.x r3 = new Wi.x
            java.lang.String r2 = r4.concat(r2)
            r3.<init>(r2)
            return r3
        L50:
            return r1
    }

    public static /* synthetic */ Wi.x b(Yi.m r9, p021aj.c r10, p021aj.g r11, int r12) {
            r0 = r12 & 8
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L8
            r6 = r2
            goto L9
        L8:
            r6 = r1
        L9:
            r12 = r12 & 16
            if (r12 == 0) goto Lf
            r7 = r2
            goto L10
        Lf:
            r7 = r1
        L10:
            r8 = 1
            r3 = r9
            r4 = r10
            r5 = r11
            Wi.x r9 = a(r3, r4, r5, r6, r7, r8)
            return r9
    }
}
