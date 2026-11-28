package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.AbstractC4802p1;
import com.google.android.gms.internal.play_billing.C4786l1;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4802p1<MessageType extends com.google.android.gms.internal.play_billing.AbstractC4802p1<MessageType, BuilderType>, BuilderType extends com.google.android.gms.internal.play_billing.C4786l1<MessageType, BuilderType>> extends com.google.android.gms.internal.play_billing.K0<MessageType, BuilderType> {
    private static final java.util.Map zzb = null;
    protected com.google.android.gms.internal.play_billing.C4763f2 zzc;
    private int zzd;

    static {
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            com.google.android.gms.internal.play_billing.AbstractC4802p1.zzb = r0
            return
    }

    public AbstractC4802p1() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.zzd = r0
            com.google.android.gms.internal.play_billing.f2 r0 = com.google.android.gms.internal.play_billing.C4763f2.f54101f
            r1.zzc = r0
            return
    }

    public static void e(java.lang.Class r1, com.google.android.gms.internal.play_billing.AbstractC4802p1 r2) {
            r2.d()
            java.util.Map r0 = com.google.android.gms.internal.play_billing.AbstractC4802p1.zzb
            r0.put(r1, r2)
            return
    }

    public static final boolean h(com.google.android.gms.internal.play_billing.AbstractC4802p1 r2, boolean r3) {
            r0 = 1
            java.lang.Object r1 = r2.i(r0)
            java.lang.Byte r1 = (java.lang.Byte) r1
            byte r1 = r1.byteValue()
            if (r1 != r0) goto Le
            return r0
        Le:
            if (r1 != 0) goto L12
            r2 = 0
            return r2
        L12:
            com.google.android.gms.internal.play_billing.Q1 r0 = com.google.android.gms.internal.play_billing.Q1.f54018b
            java.lang.Class r1 = r2.getClass()
            com.google.android.gms.internal.play_billing.T1 r0 = r0.a(r1)
            boolean r0 = r0.e(r2)
            if (r3 == 0) goto L26
            r3 = 2
            r2.i(r3)
        L26:
            return r0
    }

    public static com.google.android.gms.internal.play_billing.AbstractC4802p1 n(java.lang.Class r4) {
            java.util.Map r0 = com.google.android.gms.internal.play_billing.AbstractC4802p1.zzb
            java.lang.Object r1 = r0.get(r4)
            com.google.android.gms.internal.play_billing.p1 r1 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r1
            if (r1 != 0) goto L26
            java.lang.String r1 = r4.getName()     // Catch: java.lang.ClassNotFoundException -> L1d
            java.lang.ClassLoader r2 = r4.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> L1d
            r3 = 1
            java.lang.Class.forName(r1, r3, r2)     // Catch: java.lang.ClassNotFoundException -> L1d
            java.lang.Object r1 = r0.get(r4)
            com.google.android.gms.internal.play_billing.p1 r1 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r1
            goto L26
        L1d:
            r4 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Class initialization cannot fail."
            r0.<init>(r1, r4)
            throw r0
        L26:
            if (r1 != 0) goto L41
            java.lang.Object r1 = com.google.android.gms.internal.play_billing.C4783k2.c(r4)
            com.google.android.gms.internal.play_billing.p1 r1 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r1
            r2 = 6
            java.lang.Object r1 = r1.i(r2)
            com.google.android.gms.internal.play_billing.p1 r1 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r1
            if (r1 == 0) goto L3b
            r0.put(r4, r1)
            return r1
        L3b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            r4.<init>()
            throw r4
        L41:
            return r1
    }

    public static com.google.android.gms.internal.play_billing.AbstractC4802p1 q(com.google.android.gms.internal.play_billing.AbstractC4802p1 r6, byte[] r7) throws com.google.android.gms.internal.play_billing.B1 {
            int r4 = r7.length
            com.google.android.gms.internal.play_billing.c1 r0 = com.google.android.gms.internal.play_billing.C4750c1.f54086b
            int r0 = com.google.android.gms.internal.play_billing.M0.f53976a
            com.google.android.gms.internal.play_billing.c1 r0 = com.google.android.gms.internal.play_billing.C4750c1.f54086b
            if (r4 != 0) goto La
            goto L27
        La:
            com.google.android.gms.internal.play_billing.p1 r1 = r6.o()
            com.google.android.gms.internal.play_billing.Q1 r6 = com.google.android.gms.internal.play_billing.Q1.f54018b     // Catch: java.io.IOException -> L41 com.google.android.gms.internal.play_billing.C4759e2 -> L44 com.google.android.gms.internal.play_billing.B1 -> L47 java.lang.IndexOutOfBoundsException -> L4a
            java.lang.Class r2 = r1.getClass()     // Catch: java.io.IOException -> L41 com.google.android.gms.internal.play_billing.C4759e2 -> L44 com.google.android.gms.internal.play_billing.B1 -> L47 java.lang.IndexOutOfBoundsException -> L4a
            com.google.android.gms.internal.play_billing.T1 r6 = r6.a(r2)     // Catch: java.io.IOException -> L41 com.google.android.gms.internal.play_billing.C4759e2 -> L44 com.google.android.gms.internal.play_billing.B1 -> L47 java.lang.IndexOutOfBoundsException -> L4a
            com.google.android.gms.internal.play_billing.N0 r5 = new com.google.android.gms.internal.play_billing.N0     // Catch: java.io.IOException -> L41 com.google.android.gms.internal.play_billing.C4759e2 -> L44 com.google.android.gms.internal.play_billing.B1 -> L47 java.lang.IndexOutOfBoundsException -> L4a
            r5.<init>(r0)     // Catch: java.io.IOException -> L41 com.google.android.gms.internal.play_billing.C4759e2 -> L44 com.google.android.gms.internal.play_billing.B1 -> L47 java.lang.IndexOutOfBoundsException -> L4a
            r3 = 0
            r0 = r6
            r2 = r7
            r0.i(r1, r2, r3, r4, r5)     // Catch: java.io.IOException -> L41 com.google.android.gms.internal.play_billing.C4759e2 -> L44 com.google.android.gms.internal.play_billing.B1 -> L47 java.lang.IndexOutOfBoundsException -> L4a
            r0.a(r1)     // Catch: java.io.IOException -> L41 com.google.android.gms.internal.play_billing.C4759e2 -> L44 com.google.android.gms.internal.play_billing.B1 -> L47 java.lang.IndexOutOfBoundsException -> L4a
            r6 = r1
        L27:
            if (r6 == 0) goto L40
            r7 = 1
            boolean r7 = h(r6, r7)
            if (r7 == 0) goto L31
            goto L40
        L31:
            com.google.android.gms.internal.play_billing.e2 r6 = new com.google.android.gms.internal.play_billing.e2
            r6.<init>()
            com.google.android.gms.internal.play_billing.B1 r7 = new com.google.android.gms.internal.play_billing.B1
            java.lang.String r6 = r6.getMessage()
            r7.<init>(r6)
            throw r7
        L40:
            return r6
        L41:
            r0 = move-exception
            r6 = r0
            goto L52
        L44:
            r0 = move-exception
            r6 = r0
            goto L6b
        L47:
            r0 = move-exception
            r6 = r0
            goto L75
        L4a:
            com.google.android.gms.internal.play_billing.B1 r6 = new com.google.android.gms.internal.play_billing.B1
            java.lang.String r7 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            r6.<init>(r7)
            throw r6
        L52:
            java.lang.Throwable r7 = r6.getCause()
            boolean r7 = r7 instanceof com.google.android.gms.internal.play_billing.B1
            if (r7 == 0) goto L61
            java.lang.Throwable r6 = r6.getCause()
            com.google.android.gms.internal.play_billing.B1 r6 = (com.google.android.gms.internal.play_billing.B1) r6
            throw r6
        L61:
            com.google.android.gms.internal.play_billing.B1 r7 = new com.google.android.gms.internal.play_billing.B1
            java.lang.String r0 = r6.getMessage()
            r7.<init>(r0, r6)
            throw r7
        L6b:
            com.google.android.gms.internal.play_billing.B1 r7 = new com.google.android.gms.internal.play_billing.B1
            java.lang.String r6 = r6.getMessage()
            r7.<init>(r6)
            throw r7
        L75:
            throw r6
    }

    public static java.lang.Object r(java.lang.reflect.Method r0, com.google.android.gms.internal.play_billing.L1 r1, java.lang.Object... r2) {
            java.lang.Object r0 = r0.invoke(r1, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L5 java.lang.IllegalAccessException -> L20
            return r0
        L5:
            r0 = move-exception
            java.lang.Throwable r0 = r0.getCause()
            boolean r1 = r0 instanceof java.lang.RuntimeException
            if (r1 != 0) goto L1d
            boolean r1 = r0 instanceof java.lang.Error
            if (r1 == 0) goto L15
            java.lang.Error r0 = (java.lang.Error) r0
            throw r0
        L15:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Unexpected exception thrown by generated accessor method."
            r1.<init>(r2, r0)
            throw r1
        L1d:
            java.lang.RuntimeException r0 = (java.lang.RuntimeException) r0
            throw r0
        L20:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Couldn't use Java reflection to implement protocol message reflection."
            r1.<init>(r2, r0)
            throw r1
    }

    @Override // com.google.android.gms.internal.play_billing.L1
    public final void a(com.google.android.gms.internal.play_billing.W0 r3) throws java.io.IOException {
            r2 = this;
            com.google.android.gms.internal.play_billing.Q1 r0 = com.google.android.gms.internal.play_billing.Q1.f54018b
            java.lang.Class r1 = r2.getClass()
            com.google.android.gms.internal.play_billing.T1 r0 = r0.a(r1)
            com.google.android.gms.internal.play_billing.Y0 r1 = r3.f54048a
            if (r1 == 0) goto Lf
            goto L14
        Lf:
            com.google.android.gms.internal.play_billing.Y0 r1 = new com.google.android.gms.internal.play_billing.Y0
            r1.<init>(r3)
        L14:
            r0.f(r2, r1)
            return
    }

    @Override // com.google.android.gms.internal.play_billing.K0
    public final int c(com.google.android.gms.internal.play_billing.T1 r4) {
            r3 = this;
            boolean r0 = r3.g()
            java.lang.String r1 = "serialized size must be non-negative, was "
            if (r0 == 0) goto L19
            int r3 = r4.g(r3)
            if (r3 < 0) goto Lf
            return r3
        Lf:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r3 = F9.c.a(r3, r1)
            r4.<init>(r3)
            throw r4
        L19:
            int r0 = r3.zzd
            r2 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 & r2
            if (r0 != r2) goto L3a
            int r4 = r4.g(r3)
            if (r4 < 0) goto L30
            int r0 = r3.zzd
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            r0 = r0 | r4
            r3.zzd = r0
            return r4
        L30:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = F9.c.a(r4, r1)
            r3.<init>(r4)
            throw r3
        L3a:
            return r0
    }

    public final void d() {
            r2 = this;
            int r0 = r2.zzd
            r1 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 & r1
            r2.zzd = r0
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            if (r3 != 0) goto L7
            goto L11
        L7:
            java.lang.Class r0 = r2.getClass()
            java.lang.Class r1 = r3.getClass()
            if (r0 == r1) goto L13
        L11:
            r2 = 0
            return r2
        L13:
            java.lang.Class r0 = r2.getClass()
            com.google.android.gms.internal.play_billing.Q1 r1 = com.google.android.gms.internal.play_billing.Q1.f54018b
            com.google.android.gms.internal.play_billing.T1 r0 = r1.a(r0)
            com.google.android.gms.internal.play_billing.p1 r3 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r3
            boolean r2 = r0.c(r2, r3)
            return r2
    }

    public final void f() {
            r2 = this;
            int r0 = r2.zzd
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            r1 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 | r1
            r2.zzd = r0
            return
    }

    public final boolean g() {
            r1 = this;
            int r1 = r1.zzd
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r2 = this;
            boolean r0 = r2.g()
            if (r0 != 0) goto L1b
            int r0 = r2.zza
            if (r0 != 0) goto L1a
            com.google.android.gms.internal.play_billing.Q1 r0 = com.google.android.gms.internal.play_billing.Q1.f54018b
            java.lang.Class r1 = r2.getClass()
            com.google.android.gms.internal.play_billing.T1 r0 = r0.a(r1)
            int r0 = r0.h(r2)
            r2.zza = r0
        L1a:
            return r0
        L1b:
            com.google.android.gms.internal.play_billing.Q1 r0 = com.google.android.gms.internal.play_billing.Q1.f54018b
            java.lang.Class r1 = r2.getClass()
            com.google.android.gms.internal.play_billing.T1 r0 = r0.a(r1)
            int r2 = r0.h(r2)
            return r2
    }

    public abstract java.lang.Object i(int r1);

    public final com.google.android.gms.internal.play_billing.C4786l1 j() {
            r1 = this;
            r0 = 5
            java.lang.Object r1 = r1.i(r0)
            com.google.android.gms.internal.play_billing.l1 r1 = (com.google.android.gms.internal.play_billing.C4786l1) r1
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.M1
    public final /* synthetic */ com.google.android.gms.internal.play_billing.AbstractC4802p1 k() {
            r1 = this;
            r0 = 6
            java.lang.Object r1 = r1.i(r0)
            com.google.android.gms.internal.play_billing.p1 r1 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r1
            return r1
    }

    public final com.google.android.gms.internal.play_billing.C4786l1 l() {
            r4 = this;
            r0 = 5
            java.lang.Object r0 = r4.i(r0)
            com.google.android.gms.internal.play_billing.l1 r0 = (com.google.android.gms.internal.play_billing.C4786l1) r0
            com.google.android.gms.internal.play_billing.p1 r1 = r0.f54126a
            java.lang.Class r2 = r1.getClass()
            boolean r2 = r2.isInstance(r4)
            if (r2 == 0) goto L34
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L33
            com.google.android.gms.internal.play_billing.p1 r1 = r0.f54127b
            boolean r1 = r1.g()
            if (r1 != 0) goto L24
            r0.f()
        L24:
            com.google.android.gms.internal.play_billing.p1 r1 = r0.f54127b
            com.google.android.gms.internal.play_billing.Q1 r2 = com.google.android.gms.internal.play_billing.Q1.f54018b
            java.lang.Class r3 = r1.getClass()
            com.google.android.gms.internal.play_billing.T1 r2 = r2.a(r3)
            r2.b(r1, r4)
        L33:
            return r0
        L34:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "mergeFrom(MessageLite) can only merge messages of the same type."
            r4.<init>(r0)
            throw r4
    }

    @Override // com.google.android.gms.internal.play_billing.L1
    public final /* synthetic */ com.google.android.gms.internal.play_billing.C4786l1 m() {
            r1 = this;
            r0 = 5
            java.lang.Object r1 = r1.i(r0)
            com.google.android.gms.internal.play_billing.l1 r1 = (com.google.android.gms.internal.play_billing.C4786l1) r1
            return r1
    }

    public final com.google.android.gms.internal.play_billing.AbstractC4802p1 o() {
            r1 = this;
            r0 = 4
            java.lang.Object r1 = r1.i(r0)
            com.google.android.gms.internal.play_billing.p1 r1 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r1
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.L1
    public final int p() {
            r3 = this;
            boolean r0 = r3.g()
            java.lang.String r1 = "serialized size must be non-negative, was "
            if (r0 == 0) goto L23
            com.google.android.gms.internal.play_billing.Q1 r0 = com.google.android.gms.internal.play_billing.Q1.f54018b
            java.lang.Class r2 = r3.getClass()
            com.google.android.gms.internal.play_billing.T1 r0 = r0.a(r2)
            int r3 = r0.g(r3)
            if (r3 < 0) goto L19
            return r3
        L19:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r3 = F9.c.a(r3, r1)
            r0.<init>(r3)
            throw r0
        L23:
            int r0 = r3.zzd
            r2 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 & r2
            if (r0 == r2) goto L2c
            return r0
        L2c:
            com.google.android.gms.internal.play_billing.Q1 r0 = com.google.android.gms.internal.play_billing.Q1.f54018b
            java.lang.Class r2 = r3.getClass()
            com.google.android.gms.internal.play_billing.T1 r0 = r0.a(r2)
            int r0 = r0.g(r3)
            if (r0 < 0) goto L45
            int r1 = r3.zzd
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            r1 = r1 | r0
            r3.zzd = r1
            return r0
        L45:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = F9.c.a(r0, r1)
            r3.<init>(r0)
            throw r3
    }

    public final void s() {
            r2 = this;
            com.google.android.gms.internal.play_billing.Q1 r0 = com.google.android.gms.internal.play_billing.Q1.f54018b
            java.lang.Class r1 = r2.getClass()
            com.google.android.gms.internal.play_billing.T1 r0 = r0.a(r1)
            r0.a(r2)
            r2.d()
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = super.toString()
            char[] r1 = com.google.android.gms.internal.play_billing.N1.f53985a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "# "
            r1.append(r2)
            r1.append(r0)
            r0 = 0
            com.google.android.gms.internal.play_billing.N1.c(r3, r1, r0)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
