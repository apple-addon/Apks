package com.google.android.gms.internal.cast;

import com.google.android.gms.internal.cast.H6;
import com.google.android.gms.internal.cast.K6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class K6<MessageType extends com.google.android.gms.internal.cast.K6<MessageType, BuilderType>, BuilderType extends com.google.android.gms.internal.cast.H6<MessageType, BuilderType>> extends com.google.android.gms.internal.cast.AbstractC4431j6<MessageType, BuilderType> {
    private static final java.util.Map zzd = null;
    private int zzb;
    protected com.google.android.gms.internal.cast.C4376d zzc;

    static {
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            com.google.android.gms.internal.cast.K6.zzd = r0
            return
    }

    public K6() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.zzb = r0
            com.google.android.gms.internal.cast.d r0 = com.google.android.gms.internal.cast.C4376d.f53095e
            r1.zzc = r0
            return
    }

    public static com.google.android.gms.internal.cast.K6 i(java.lang.Class r4) {
            java.util.Map r0 = com.google.android.gms.internal.cast.K6.zzd
            java.lang.Object r1 = r0.get(r4)
            com.google.android.gms.internal.cast.K6 r1 = (com.google.android.gms.internal.cast.K6) r1
            if (r1 != 0) goto L26
            java.lang.String r1 = r4.getName()     // Catch: java.lang.ClassNotFoundException -> L1d
            java.lang.ClassLoader r2 = r4.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> L1d
            r3 = 1
            java.lang.Class.forName(r1, r3, r2)     // Catch: java.lang.ClassNotFoundException -> L1d
            java.lang.Object r1 = r0.get(r4)
            com.google.android.gms.internal.cast.K6 r1 = (com.google.android.gms.internal.cast.K6) r1
            goto L26
        L1d:
            r4 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Class initialization cannot fail."
            r0.<init>(r1, r4)
            throw r0
        L26:
            if (r1 != 0) goto L42
            java.lang.Object r1 = com.google.android.gms.internal.cast.C4416i.d(r4)
            com.google.android.gms.internal.cast.K6 r1 = (com.google.android.gms.internal.cast.K6) r1
            r2 = 6
            r3 = 0
            java.lang.Object r1 = r1.l(r2, r3)
            com.google.android.gms.internal.cast.K6 r1 = (com.google.android.gms.internal.cast.K6) r1
            if (r1 == 0) goto L3c
            r0.put(r4, r1)
            return r1
        L3c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            r4.<init>()
            throw r4
        L42:
            return r1
    }

    public static void j(java.lang.Class r1, com.google.android.gms.internal.cast.K6 r2) {
            r2.n()
            java.util.Map r0 = com.google.android.gms.internal.cast.K6.zzd
            r0.put(r1, r2)
            return
    }

    public static java.lang.Object k(java.lang.reflect.Method r0, com.google.android.gms.internal.cast.i7 r1, java.lang.Object... r2) {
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

    @Override // com.google.android.gms.internal.cast.i7
    public final int a() {
            r3 = this;
            boolean r0 = r3.m()
            java.lang.String r1 = "serialized size must be non-negative, was "
            if (r0 == 0) goto L2d
            com.google.android.gms.internal.cast.o7 r0 = com.google.android.gms.internal.cast.o7.f53234c
            java.lang.Class r2 = r3.getClass()
            com.google.android.gms.internal.cast.r7 r0 = r0.a(r2)
            int r3 = r0.d(r3)
            if (r3 < 0) goto L19
            return r3
        L19:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = java.lang.String.valueOf(r3)
            int r2 = r2.length()
            int r2 = r2 + 42
            java.lang.String r3 = J3.C1358q.b(r2, r3, r1)
            r0.<init>(r3)
            throw r0
        L2d:
            int r0 = r3.zzb
            r2 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 & r2
            if (r0 == r2) goto L36
            return r0
        L36:
            com.google.android.gms.internal.cast.o7 r0 = com.google.android.gms.internal.cast.o7.f53234c
            java.lang.Class r2 = r3.getClass()
            com.google.android.gms.internal.cast.r7 r0 = r0.a(r2)
            int r0 = r0.d(r3)
            if (r0 < 0) goto L4f
            int r1 = r3.zzb
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            r1 = r1 | r0
            r3.zzb = r1
            return r0
        L4f:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r2 = java.lang.String.valueOf(r0)
            int r2 = r2.length()
            int r2 = r2 + 42
            java.lang.String r0 = J3.C1358q.b(r2, r0, r1)
            r3.<init>(r0)
            throw r3
    }

    @Override // com.google.android.gms.internal.cast.i7
    public final /* synthetic */ com.google.android.gms.internal.cast.H6 b() {
            r2 = this;
            r0 = 5
            r1 = 0
            java.lang.Object r2 = r2.l(r0, r1)
            com.google.android.gms.internal.cast.H6 r2 = (com.google.android.gms.internal.cast.H6) r2
            return r2
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4431j6
    public final int d(com.google.android.gms.internal.cast.r7 r4) {
            r3 = this;
            boolean r0 = r3.m()
            java.lang.String r1 = "serialized size must be non-negative, was "
            if (r0 == 0) goto L23
            int r3 = r4.d(r3)
            if (r3 < 0) goto Lf
            return r3
        Lf:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = java.lang.String.valueOf(r3)
            int r0 = r0.length()
            int r0 = r0 + 42
            java.lang.String r3 = J3.C1358q.b(r0, r3, r1)
            r4.<init>(r3)
            throw r4
        L23:
            int r0 = r3.zzb
            r2 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 & r2
            if (r0 != r2) goto L4e
            int r4 = r4.d(r3)
            if (r4 < 0) goto L3a
            int r0 = r3.zzb
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            r0 = r0 | r4
            r3.zzb = r0
            return r4
        L3a:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = java.lang.String.valueOf(r4)
            int r0 = r0.length()
            int r0 = r0 + 42
            java.lang.String r4 = J3.C1358q.b(r0, r4, r1)
            r3.<init>(r4)
            throw r3
        L4e:
            return r0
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
            com.google.android.gms.internal.cast.o7 r1 = com.google.android.gms.internal.cast.o7.f53234c
            com.google.android.gms.internal.cast.r7 r0 = r1.a(r0)
            com.google.android.gms.internal.cast.K6 r3 = (com.google.android.gms.internal.cast.K6) r3
            boolean r2 = r0.b(r2, r3)
            return r2
    }

    public final com.google.android.gms.internal.cast.H6 f() {
            r2 = this;
            r0 = 5
            r1 = 0
            java.lang.Object r2 = r2.l(r0, r1)
            com.google.android.gms.internal.cast.H6 r2 = (com.google.android.gms.internal.cast.H6) r2
            return r2
    }

    public final void g() {
            r2 = this;
            int r0 = r2.zzb
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            r1 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 | r1
            r2.zzb = r0
            return
    }

    public final void h(com.google.android.gms.internal.cast.C4510t6 r3) throws java.io.IOException {
            r2 = this;
            com.google.android.gms.internal.cast.o7 r0 = com.google.android.gms.internal.cast.o7.f53234c
            java.lang.Class r1 = r2.getClass()
            com.google.android.gms.internal.cast.r7 r0 = r0.a(r1)
            com.google.android.gms.internal.cast.w6 r1 = r3.f53349c
            if (r1 == 0) goto Lf
            goto L14
        Lf:
            com.google.android.gms.internal.cast.w6 r1 = new com.google.android.gms.internal.cast.w6
            r1.<init>(r3)
        L14:
            r0.f(r2, r1)
            return
    }

    public final int hashCode() {
            r2 = this;
            boolean r0 = r2.m()
            if (r0 != 0) goto L1b
            int r0 = r2.zza
            if (r0 != 0) goto L1a
            com.google.android.gms.internal.cast.o7 r0 = com.google.android.gms.internal.cast.o7.f53234c
            java.lang.Class r1 = r2.getClass()
            com.google.android.gms.internal.cast.r7 r0 = r0.a(r1)
            int r0 = r0.e(r2)
            r2.zza = r0
        L1a:
            return r0
        L1b:
            com.google.android.gms.internal.cast.o7 r0 = com.google.android.gms.internal.cast.o7.f53234c
            java.lang.Class r1 = r2.getClass()
            com.google.android.gms.internal.cast.r7 r0 = r0.a(r1)
            int r2 = r0.e(r2)
            return r2
    }

    public abstract java.lang.Object l(int r1, com.google.android.gms.internal.cast.K6 r2);

    public final boolean m() {
            r1 = this;
            int r1 = r1.zzb
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    public final void n() {
            r2 = this;
            int r0 = r2.zzb
            r1 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 & r1
            r2.zzb = r0
            return
    }

    @Override // com.google.android.gms.internal.cast.j7
    public final /* synthetic */ com.google.android.gms.internal.cast.K6 o() {
            r2 = this;
            r0 = 6
            r1 = 0
            java.lang.Object r2 = r2.l(r0, r1)
            com.google.android.gms.internal.cast.K6 r2 = (com.google.android.gms.internal.cast.K6) r2
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = super.toString()
            char[] r1 = com.google.android.gms.internal.cast.k7.f53184a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "# "
            r1.append(r2)
            r1.append(r0)
            r0 = 0
            com.google.android.gms.internal.cast.k7.b(r3, r1, r0)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
