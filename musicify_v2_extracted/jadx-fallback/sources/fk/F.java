package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F extends fk.C4958b0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f58267m;

    public F(java.lang.String r2, fk.G r3) {
            r1 = this;
            r0 = 1
            r1.<init>(r2, r3, r0)
            r1.f58267m = r0
            return
    }

    @Override // fk.C4958b0
    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            if (r5 != r6) goto L4
            goto L74
        L4:
            boolean r0 = r6 instanceof fk.F
            r1 = 0
            if (r0 != 0) goto Lb
            goto L76
        Lb:
            java.lang.String r0 = r5.f58297a
            r2 = r6
            dk.e r2 = (p088dk.e) r2
            java.lang.String r3 = r2.h()
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L1b
            goto L76
        L1b:
            fk.F r6 = (fk.F) r6
            boolean r0 = r6.f58267m
            if (r0 == 0) goto L76
            java.lang.Object r0 = r5.f58307k
            java.lang.Object r0 = r0.getValue()
            dk.e[] r0 = (p088dk.e[]) r0
            java.lang.Object r6 = r6.f58307k
            java.lang.Object r6 = r6.getValue()
            dk.e[] r6 = (p088dk.e[]) r6
            boolean r6 = java.util.Arrays.equals(r0, r6)
            if (r6 == 0) goto L76
            int r6 = r2.d()
            int r0 = r5.f58299c
            if (r0 == r6) goto L40
            goto L76
        L40:
            r6 = r1
        L41:
            if (r6 >= r0) goto L74
            dk.e r3 = r5.g(r6)
            java.lang.String r3 = r3.h()
            dk.e r4 = r2.g(r6)
            java.lang.String r4 = r4.h()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L5a
            goto L76
        L5a:
            dk.e r3 = r5.g(r6)
            dk.i r3 = r3.getKind()
            dk.e r4 = r2.g(r6)
            dk.i r4 = r4.getKind()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L71
            goto L76
        L71:
            int r6 = r6 + 1
            goto L41
        L74:
            r5 = 1
            return r5
        L76:
            return r1
    }

    @Override // fk.C4958b0
    public final int hashCode() {
            r0 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            return r0
    }

    @Override // p088dk.e
    public final boolean isInline() {
            r0 = this;
            boolean r0 = r0.f58267m
            return r0
    }
}
