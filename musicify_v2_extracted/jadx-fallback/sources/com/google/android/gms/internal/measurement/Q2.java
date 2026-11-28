package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.Q2;
import com.google.android.gms.internal.measurement.R2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Q2<MessageType extends com.google.android.gms.internal.measurement.Q2<MessageType, BuilderType>, BuilderType extends com.google.android.gms.internal.measurement.R2<MessageType, BuilderType>> implements com.google.android.gms.internal.measurement.T3 {
    protected int zza;

    public Q2() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.zza = r0
            return
    }

    public static <T> void g(java.lang.Iterable<T> r8, java.util.List<? super T> r9) {
            r0 = 1
            java.nio.charset.Charset r1 = com.google.android.gms.internal.measurement.C4709v3.f53901a
            r8.getClass()
            boolean r1 = r8 instanceof com.google.android.gms.internal.measurement.I3
            r2 = 0
            if (r1 == 0) goto L66
            com.google.android.gms.internal.measurement.I3 r8 = (com.google.android.gms.internal.measurement.I3) r8
            java.util.List r8 = r8.m537a()
            r1 = r9
            com.google.android.gms.internal.measurement.I3 r1 = (com.google.android.gms.internal.measurement.I3) r1
            int r9 = r9.size()
            java.util.Iterator r8 = r8.iterator()
        L1c:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto Lfa
            java.lang.Object r3 = r8.next()
            if (r3 != 0) goto L48
            int r8 = r1.size()
            int r8 = r8 - r9
            java.lang.String r2 = "Element at index "
            java.lang.String r3 = " is null."
            java.lang.String r8 = J3.C1358q.d(r8, r2, r3)
            int r2 = r1.size()
            int r2 = r2 - r0
        L3a:
            if (r2 < r9) goto L42
            r1.remove(r2)
            int r2 = r2 + (-1)
            goto L3a
        L42:
            java.lang.NullPointerException r9 = new java.lang.NullPointerException
            r9.<init>(r8)
            throw r9
        L48:
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.X2
            if (r4 == 0) goto L52
            com.google.android.gms.internal.measurement.X2 r3 = (com.google.android.gms.internal.measurement.X2) r3
            r1.m538a()
            goto L1c
        L52:
            boolean r4 = r3 instanceof byte[]
            if (r4 == 0) goto L60
            byte[] r3 = (byte[]) r3
            int r4 = r3.length
            com.google.android.gms.internal.measurement.X2.g(r3, r2, r4)
            r1.m538a()
            goto L1c
        L60:
            java.lang.String r3 = (java.lang.String) r3
            r1.add(r3)
            goto L1c
        L66:
            boolean r1 = r8 instanceof com.google.android.gms.internal.measurement.InterfaceC4571b4
            if (r1 == 0) goto L70
            java.util.Collection r8 = (java.util.Collection) r8
            r9.addAll(r8)
            return
        L70:
            boolean r1 = r8 instanceof java.util.Collection
            if (r1 == 0) goto Lbe
            r1 = r8
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            boolean r3 = r9 instanceof java.util.ArrayList
            if (r3 == 0) goto L8b
            r3 = r9
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r4 = r9.size()
            int r4 = r4 + r1
            r3.ensureCapacity(r4)
            goto Lbe
        L8b:
            boolean r3 = r9 instanceof com.google.android.gms.internal.measurement.C4578c4
            if (r3 == 0) goto Lbe
            r3 = r9
            com.google.android.gms.internal.measurement.c4 r3 = (com.google.android.gms.internal.measurement.C4578c4) r3
            r4 = r9
            com.google.android.gms.internal.measurement.c4 r4 = (com.google.android.gms.internal.measurement.C4578c4) r4
            int r4 = r4.f53704c
            int r4 = r4 + r1
            E[] r1 = r3.f53703b
            int r5 = r1.length
            if (r4 > r5) goto L9e
            goto Lbe
        L9e:
            int r5 = r1.length
            r6 = 10
            if (r5 != 0) goto Lac
            int r1 = java.lang.Math.max(r4, r6)
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r3.f53703b = r1
            goto Lbe
        Lac:
            int r1 = r1.length
        Lad:
            if (r1 >= r4) goto Lb6
            r5 = 3
            r7 = 2
            int r1 = J3.C1346k.a(r1, r5, r7, r0, r6)
            goto Lad
        Lb6:
            E[] r4 = r3.f53703b
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r4, r1)
            r3.f53703b = r1
        Lbe:
            int r1 = r9.size()
            boolean r3 = r8 instanceof java.util.List
            r4 = 0
            if (r3 == 0) goto Le2
            boolean r3 = r8 instanceof java.util.RandomAccess
            if (r3 == 0) goto Le2
            java.util.List r8 = (java.util.List) r8
            int r3 = r8.size()
        Ld1:
            if (r2 >= r3) goto Lfa
            java.lang.Object r5 = r8.get(r2)
            if (r5 == 0) goto Lde
            r9.add(r5)
            int r2 = r2 + r0
            goto Ld1
        Lde:
            com.google.android.gms.internal.measurement.R2.g(r1, r9)
            throw r4
        Le2:
            java.util.Iterator r8 = r8.iterator()
        Le6:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Lfa
            java.lang.Object r0 = r8.next()
            if (r0 == 0) goto Lf6
            r9.add(r0)
            goto Le6
        Lf6:
            com.google.android.gms.internal.measurement.R2.g(r1, r9)
            throw r4
        Lfa:
            return
    }

    public int d(com.google.android.gms.internal.measurement.InterfaceC4599f4 r3) {
            r2 = this;
            int r0 = r2.i()
            r1 = -1
            if (r0 != r1) goto Lf
            int r3 = r3.e(r2)
            r2.h(r3)
            return r3
        Lf:
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.T3
    public final com.google.android.gms.internal.measurement.C4577c3 e() {
            r4 = this;
            r0 = r4
            com.google.android.gms.internal.measurement.t3 r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r0     // Catch: java.io.IOException -> L2d
            r1 = 0
            int r0 = r0.d(r1)     // Catch: java.io.IOException -> L2d
            com.google.android.gms.internal.measurement.c3 r1 = com.google.android.gms.internal.measurement.X2.f53652b     // Catch: java.io.IOException -> L2d
            byte[] r1 = new byte[r0]     // Catch: java.io.IOException -> L2d
            java.util.logging.Logger r2 = com.google.android.gms.internal.measurement.AbstractC4591e3.f53722c     // Catch: java.io.IOException -> L2d
            com.google.android.gms.internal.measurement.e3$a r2 = new com.google.android.gms.internal.measurement.e3$a     // Catch: java.io.IOException -> L2d
            r2.<init>(r1, r0)     // Catch: java.io.IOException -> L2d
            r0 = r4
            com.google.android.gms.internal.measurement.t3 r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r0     // Catch: java.io.IOException -> L2d
            r0.f(r2)     // Catch: java.io.IOException -> L2d
            int r0 = r2.o1()     // Catch: java.io.IOException -> L2d
            if (r0 != 0) goto L25
            com.google.android.gms.internal.measurement.c3 r0 = new com.google.android.gms.internal.measurement.c3     // Catch: java.io.IOException -> L2d
            r0.<init>(r1)     // Catch: java.io.IOException -> L2d
            return r0
        L25:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.io.IOException -> L2d
            java.lang.String r1 = "Did not write as much data as expected."
            r0.<init>(r1)     // Catch: java.io.IOException -> L2d
            throw r0     // Catch: java.io.IOException -> L2d
        L2d:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            java.lang.String r2 = "Serializing "
            java.lang.String r3 = " to a ByteString threw an IOException (should never happen)."
            java.lang.String r4 = F9.j.c(r2, r4, r3)
            r1.<init>(r4, r0)
            throw r1
    }

    public void h(int r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public int i() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public final byte[] j() {
            r4 = this;
            r0 = r4
            com.google.android.gms.internal.measurement.t3 r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r0     // Catch: java.io.IOException -> L26
            r1 = 0
            int r0 = r0.d(r1)     // Catch: java.io.IOException -> L26
            byte[] r1 = new byte[r0]     // Catch: java.io.IOException -> L26
            java.util.logging.Logger r2 = com.google.android.gms.internal.measurement.AbstractC4591e3.f53722c     // Catch: java.io.IOException -> L26
            com.google.android.gms.internal.measurement.e3$a r2 = new com.google.android.gms.internal.measurement.e3$a     // Catch: java.io.IOException -> L26
            r2.<init>(r1, r0)     // Catch: java.io.IOException -> L26
            r0 = r4
            com.google.android.gms.internal.measurement.t3 r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r0     // Catch: java.io.IOException -> L26
            r0.f(r2)     // Catch: java.io.IOException -> L26
            int r0 = r2.o1()     // Catch: java.io.IOException -> L26
            if (r0 != 0) goto L1e
            return r1
        L1e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.io.IOException -> L26
            java.lang.String r1 = "Did not write as much data as expected."
            r0.<init>(r1)     // Catch: java.io.IOException -> L26
            throw r0     // Catch: java.io.IOException -> L26
        L26:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            java.lang.String r2 = "Serializing "
            java.lang.String r3 = " to a byte array threw an IOException (should never happen)."
            java.lang.String r4 = F9.j.c(r2, r4, r3)
            r1.<init>(r4, r0)
            throw r1
    }
}
