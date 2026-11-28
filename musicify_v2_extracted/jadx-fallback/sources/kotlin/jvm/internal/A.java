package kotlin.jvm.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class A extends kotlin.jvm.internal.AbstractC5259c implements p445vi.l {
    private final boolean syntheticJavaProperty;

    public A() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.syntheticJavaProperty = r0
            return
    }

    public A(java.lang.Object r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.syntheticJavaProperty = r1
            return
    }

    public A(java.lang.Object r10, java.lang.Class r11, java.lang.String r12, java.lang.String r13, int r14) {
            r9 = this;
            r0 = r14 & 1
            r1 = 0
            r2 = 1
            if (r0 != r2) goto Ld
            r8 = r2
        L7:
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            goto Lf
        Ld:
            r8 = r1
            goto L7
        Lf:
            r3.<init>(r4, r5, r6, r7, r8)
            r9 = 2
            r10 = r14 & 2
            if (r10 != r9) goto L18
            r1 = r2
        L18:
            r3.syntheticJavaProperty = r1
            return
    }

    @Override // kotlin.jvm.internal.AbstractC5259c
    public p445vi.c compute() {
            r1 = this;
            boolean r0 = r1.syntheticJavaProperty
            if (r0 == 0) goto L5
            return r1
        L5:
            vi.c r1 = super.compute()
            return r1
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof kotlin.jvm.internal.A
            r2 = 0
            if (r1 == 0) goto L45
            kotlin.jvm.internal.A r5 = (kotlin.jvm.internal.A) r5
            vi.f r1 = r4.getOwner()
            vi.f r3 = r5.getOwner()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L44
            java.lang.String r1 = r4.getName()
            java.lang.String r3 = r5.getName()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L44
            java.lang.String r1 = r4.getSignature()
            java.lang.String r3 = r5.getSignature()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L44
            java.lang.Object r4 = r4.getBoundReceiver()
            java.lang.Object r5 = r5.getBoundReceiver()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L44
            return r0
        L44:
            return r2
        L45:
            boolean r0 = r5 instanceof p445vi.l
            if (r0 == 0) goto L52
            vi.c r4 = r4.compute()
            boolean r4 = r5.equals(r4)
            return r4
        L52:
            return r2
    }

    @Override // kotlin.jvm.internal.AbstractC5259c
    public /* bridge */ /* synthetic */ p445vi.c getReflected() {
            r0 = this;
            vi.l r0 = r0.getReflected()
            return r0
    }

    @Override // kotlin.jvm.internal.AbstractC5259c
    public p445vi.l getReflected() {
            r1 = this;
            boolean r0 = r1.syntheticJavaProperty
            if (r0 != 0) goto Lb
            vi.c r1 = super.getReflected()
            vi.l r1 = (p445vi.l) r1
            return r1
        Lb:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980"
            r1.<init>(r0)
            throw r1
    }

    public int hashCode() {
            r2 = this;
            vi.f r0 = r2.getOwner()
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r2.getName()
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.lang.String r2 = r2.getSignature()
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }

    @Override // p445vi.l
    public boolean isConst() {
            r0 = this;
            vi.l r0 = r0.getReflected()
            boolean r0 = r0.isConst()
            return r0
    }

    @Override // p445vi.l
    public boolean isLateinit() {
            r0 = this;
            vi.l r0 = r0.getReflected()
            boolean r0 = r0.isLateinit()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            vi.c r0 = r2.compute()
            if (r0 == r2) goto Lb
            java.lang.String r2 = r0.toString()
            return r2
        Lb:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "property "
            r0.<init>(r1)
            java.lang.String r2 = r2.getName()
            r0.append(r2)
            java.lang.String r2 = " (Kotlin reflection is not available)"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
