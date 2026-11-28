package kotlin.jvm.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class x extends kotlin.jvm.internal.w {
    public x(java.lang.Class r7, java.lang.String r8, java.lang.String r9, int r10) {
            r6 = this;
            java.lang.Object r1 = kotlin.jvm.internal.AbstractC5259c.NO_RECEIVER
            r0 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public x(java.lang.Object r1, java.lang.Class r2, java.lang.String r3, java.lang.String r4, int r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public x(p445vi.f r7, java.lang.String r8, java.lang.String r9) {
            r6 = this;
            java.lang.Object r1 = kotlin.jvm.internal.AbstractC5259c.NO_RECEIVER
            r0 = r7
            kotlin.jvm.internal.d r0 = (kotlin.jvm.internal.InterfaceC5260d) r0
            java.lang.Class r2 = r0.g()
            boolean r7 = r7 instanceof p445vi.d
            r5 = r7 ^ 1
            r0 = r6
            r3 = r8
            r4 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public java.lang.Object get(java.lang.Object r1) {
            r0 = this;
            vi.n$a r0 = r0.getGetter()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.Object r0 = r0.call(r1)
            return r0
    }
}
