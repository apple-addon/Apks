package p027b3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s implements p027b3.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f35027a;

    public s(java.util.ArrayList r1) {
            r0 = this;
            r0.<init>()
            r0.f35027a = r1
            return
    }

    @Override // p027b3.u
    public final void a(int r8, p308oi.l r9, H0.h r10) {
            r7 = this;
            r0 = 0
        L1:
            if (r0 >= r8) goto L25
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Object r1 = r9.invoke(r1)
            java.lang.Number r1 = (java.lang.Number) r1
            long r1 = r1.longValue()
            b3.r r3 = new b3.r
            r3.<init>(r10, r0)
            H0.h r4 = new H0.h
            r5 = 499182208(0x1dc0ea80, float:5.1064444E-21)
            r6 = 1
            r4.<init>(r5, r3, r6)
            r7.b(r1, r4)
            int r0 = r0 + 1
            goto L1
        L25:
            return
    }

    @Override // p027b3.u
    public final void b(long r3, H0.h r5) {
            r2 = this;
            r0 = -9223372036854775808
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L15
            r0 = -4611686018427387904(0xc000000000000000, double:-2.0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto Ld
            goto L15
        Ld:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "You may not specify item ids less than -4611686018427387904 in a Glance\nwidget. These are reserved."
            r2.<init>(r3)
            throw r2
        L15:
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r3, r5)
            java.util.ArrayList r2 = r2.f35027a
            r2.add(r4)
            return
    }
}
