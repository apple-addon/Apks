package kotlin.jvm.internal;

/* JADX INFO: renamed from: kotlin.jvm.internal.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C5266j extends kotlin.jvm.internal.AbstractC5259c implements kotlin.jvm.internal.InterfaceC5265i, p445vi.g {
    private final int arity;
    private final int flags;

    public C5266j(int r8) {
            r7 = this;
            java.lang.Object r2 = kotlin.jvm.internal.AbstractC5259c.NO_RECEIVER
            r5 = 0
            r6 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public C5266j(int r8, java.lang.Object r9) {
            r7 = this;
            r5 = 0
            r6 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public C5266j(int r9, java.lang.Object r10, java.lang.Class r11, java.lang.String r12, java.lang.String r13, int r14) {
            r8 = this;
            r0 = r14 & 1
            r1 = 1
            if (r0 != r1) goto Lc
            r7 = r1
        L6:
            r2 = r8
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            goto Lf
        Lc:
            r0 = 0
            r7 = r0
            goto L6
        Lf:
            r2.<init>(r3, r4, r5, r6, r7)
            r2.arity = r9
            int r8 = r14 >> 1
            r2.flags = r8
            return
    }

    @Override // kotlin.jvm.internal.AbstractC5259c
    public p445vi.c computeReflected() {
            r1 = this;
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            vi.g r1 = r0.a(r1)
            return r1
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof kotlin.jvm.internal.C5266j
            r2 = 0
            if (r1 == 0) goto L51
            kotlin.jvm.internal.j r5 = (kotlin.jvm.internal.C5266j) r5
            java.lang.String r1 = r4.getName()
            java.lang.String r3 = r5.getName()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L50
            java.lang.String r1 = r4.getSignature()
            java.lang.String r3 = r5.getSignature()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L50
            int r1 = r4.flags
            int r3 = r5.flags
            if (r1 != r3) goto L50
            int r1 = r4.arity
            int r3 = r5.arity
            if (r1 != r3) goto L50
            java.lang.Object r1 = r4.getBoundReceiver()
            java.lang.Object r3 = r5.getBoundReceiver()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L50
            vi.f r4 = r4.getOwner()
            vi.f r5 = r5.getOwner()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L50
            return r0
        L50:
            return r2
        L51:
            boolean r0 = r5 instanceof p445vi.g
            if (r0 == 0) goto L5e
            vi.c r4 = r4.compute()
            boolean r4 = r5.equals(r4)
            return r4
        L5e:
            return r2
    }

    @Override // kotlin.jvm.internal.InterfaceC5265i
    public int getArity() {
            r0 = this;
            int r0 = r0.arity
            return r0
    }

    @Override // kotlin.jvm.internal.AbstractC5259c
    public /* bridge */ /* synthetic */ p445vi.c getReflected() {
            r0 = this;
            vi.g r0 = r0.getReflected()
            return r0
    }

    @Override // kotlin.jvm.internal.AbstractC5259c
    public p445vi.g getReflected() {
            r0 = this;
            vi.c r0 = super.getReflected()
            vi.g r0 = (p445vi.g) r0
            return r0
    }

    public int hashCode() {
            r2 = this;
            vi.f r0 = r2.getOwner()
            if (r0 != 0) goto L8
            r0 = 0
            goto L12
        L8:
            vi.f r0 = r2.getOwner()
            int r0 = r0.hashCode()
            int r0 = r0 * 31
        L12:
            java.lang.String r1 = r2.getName()
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.lang.String r2 = r2.getSignature()
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }

    @Override // p445vi.g
    public boolean isExternal() {
            r0 = this;
            vi.g r0 = r0.getReflected()
            boolean r0 = r0.isExternal()
            return r0
    }

    @Override // p445vi.g
    public boolean isInfix() {
            r0 = this;
            vi.g r0 = r0.getReflected()
            boolean r0 = r0.isInfix()
            return r0
    }

    @Override // p445vi.g
    public boolean isInline() {
            r0 = this;
            vi.g r0 = r0.getReflected()
            boolean r0 = r0.isInline()
            return r0
    }

    @Override // p445vi.g
    public boolean isOperator() {
            r0 = this;
            vi.g r0 = r0.getReflected()
            boolean r0 = r0.isOperator()
            return r0
    }

    @Override // kotlin.jvm.internal.AbstractC5259c, p445vi.c
    public boolean isSuspend() {
            r0 = this;
            vi.g r0 = r0.getReflected()
            boolean r0 = r0.isSuspend()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            vi.c r0 = r2.compute()
            if (r0 == r2) goto Lb
            java.lang.String r2 = r0.toString()
            return r2
        Lb:
            java.lang.String r0 = "<init>"
            java.lang.String r1 = r2.getName()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1a
            java.lang.String r2 = "constructor (Kotlin reflection is not available)"
            return r2
        L1a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "function "
            r0.<init>(r1)
            java.lang.String r2 = r2.getName()
            r0.append(r2)
            java.lang.String r2 = " (Kotlin reflection is not available)"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
