package U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface E {
    static /* synthetic */ void d(U.E r0, int r1, p308oi.l r2, H0.h r3, int r4) {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r2 = 0
        L5:
            U.D r4 = U.D.f21586a
            r0.b(r1, r2, r4, r3)
            return
    }

    static /* synthetic */ void f(U.E r1, java.lang.String r2, p308oi.q r3, int r4) {
            r4 = r4 & 1
            r0 = 0
            if (r4 == 0) goto L6
            r2 = r0
        L6:
            r1.g(r2, r0, r3)
            return
    }

    default void b(int r1, p308oi.l r2, p308oi.l r3, H0.h r4) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "The method is not implemented"
            r0.<init>(r1)
            throw r0
    }

    default void e(java.lang.String r4, H0.h r5) {
            r3 = this;
            U.C r0 = new U.C
            r1 = 0
            r0.<init>(r5, r1)
            H0.h r5 = new H0.h
            r1 = 1691919627(0x64d8a50b, float:3.1971115E22)
            r2 = 1
            r5.<init>(r1, r0, r2)
            r0 = 0
            r3.g(r4, r0, r5)
            return
    }

    default void g(java.lang.Object r1, java.lang.String r2, p308oi.q r3) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "The method is not implemented"
            r0.<init>(r1)
            throw r0
    }
}
