package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p020ai.InterfaceC2824d
public final class U0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S.T0 f9552b;

    public U0() {
            r4 = this;
            r0 = 4284900966(0xff666666, double:2.117022363E-314)
            long r0 = F3.m.e(r0)
            r2 = 3
            r3 = 0
            S.T0 r2 = S.O0.a(r3, r2)
            r4.<init>()
            r4.f9551a = r0
            r4.f9552b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L32
        L3:
            if (r5 == 0) goto La
            java.lang.Class r0 = r5.getClass()
            goto Lb
        La:
            r0 = 0
        Lb:
            java.lang.Class<K.U0> r1 = K.U0.class
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L14
            goto L30
        L14:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration"
            kotlin.jvm.internal.l.e(r5, r0)
            K.U0 r5 = (K.U0) r5
            long r0 = r4.f9551a
            long r2 = r5.f9551a
            boolean r0 = V0.C2558y.c(r0, r2)
            if (r0 != 0) goto L26
            goto L30
        L26:
            S.T0 r4 = r4.f9552b
            S.T0 r5 = r5.f9552b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L32
        L30:
            r4 = 0
            return r4
        L32:
            r4 = 1
            return r4
    }

    public final int hashCode() {
            r2 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r2.f9551a
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 * 31
            S.T0 r2 = r2.f9552b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OverscrollConfiguration(glowColor="
            r0.<init>(r1)
            long r1 = r4.f9551a
            java.lang.String r3 = ", drawPadding="
            G4.C1135c.f(r1, r3, r0)
            S.T0 r4 = r4.f9552b
            r0.append(r4)
            r4 = 41
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
