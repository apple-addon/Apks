package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m7 implements com.google.android.gms.internal.cast.r7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.i7 f53210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.B1 f53211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f53212c;

    public m7(com.google.android.gms.internal.cast.B1 r2, com.google.android.gms.internal.cast.i7 r3) {
            r1 = this;
            com.google.android.gms.internal.cast.z6 r0 = com.google.android.gms.internal.cast.A6.f52867a
            r1.<init>()
            r1.f53211b = r2
            boolean r2 = r3 instanceof com.google.android.gms.internal.cast.I6
            r1.f53212c = r2
            r1.f53210a = r3
            return
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final com.google.android.gms.internal.cast.K6 a() {
            r2 = this;
            com.google.android.gms.internal.cast.i7 r2 = r2.f53210a
            boolean r0 = r2 instanceof com.google.android.gms.internal.cast.K6
            if (r0 == 0) goto L11
            com.google.android.gms.internal.cast.K6 r2 = (com.google.android.gms.internal.cast.K6) r2
            r0 = 4
            r1 = 0
            java.lang.Object r2 = r2.l(r0, r1)
            com.google.android.gms.internal.cast.K6 r2 = (com.google.android.gms.internal.cast.K6) r2
            return r2
        L11:
            com.google.android.gms.internal.cast.H6 r2 = r2.b()
            com.google.android.gms.internal.cast.K6 r2 = r2.f()
            return r2
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final boolean b(com.google.android.gms.internal.cast.K6 r3, com.google.android.gms.internal.cast.K6 r4) {
            r2 = this;
            com.google.android.gms.internal.cast.d r0 = r3.zzc
            com.google.android.gms.internal.cast.d r1 = r4.zzc
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lc
            r2 = 0
            return r2
        Lc:
            boolean r2 = r2.f53212c
            if (r2 == 0) goto L1d
            com.google.android.gms.internal.cast.I6 r3 = (com.google.android.gms.internal.cast.I6) r3
            com.google.android.gms.internal.cast.C6 r2 = r3.zzb
            com.google.android.gms.internal.cast.I6 r4 = (com.google.android.gms.internal.cast.I6) r4
            com.google.android.gms.internal.cast.C6 r3 = r4.zzb
            boolean r2 = r2.equals(r3)
            return r2
        L1d:
            r2 = 1
            return r2
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final void c(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            com.google.android.gms.internal.cast.s7.b(r1, r2)
            boolean r0 = r0.f53212c
            if (r0 == 0) goto L1a
            com.google.android.gms.internal.cast.z6 r0 = com.google.android.gms.internal.cast.A6.f52867a
            com.google.android.gms.internal.cast.I6 r2 = (com.google.android.gms.internal.cast.I6) r2
            com.google.android.gms.internal.cast.C6 r0 = r2.zzb
            com.google.android.gms.internal.cast.t7 r0 = r0.f52878a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L16
            goto L1a
        L16:
            com.google.android.gms.internal.cast.I6 r1 = (com.google.android.gms.internal.cast.I6) r1
            r0 = 0
            throw r0
        L1a:
            return
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final int d(com.google.android.gms.internal.cast.K6 r5) {
            r4 = this;
            com.google.android.gms.internal.cast.d r0 = r5.zzc
            int r1 = r0.f53098c
            r2 = -1
            r3 = 0
            if (r1 != r2) goto Lb
            r0.f53098c = r3
            r1 = r3
        Lb:
            boolean r4 = r4.f53212c
            if (r4 == 0) goto L3b
            com.google.android.gms.internal.cast.I6 r5 = (com.google.android.gms.internal.cast.I6) r5
            com.google.android.gms.internal.cast.C6 r4 = r5.zzb
            com.google.android.gms.internal.cast.t7 r4 = r4.f52878a
            int r5 = r4.f53369b
            r0 = 0
            if (r5 > 0) goto L33
            java.util.Set r4 = r4.c()
            java.util.Iterator r4 = r4.iterator()
            boolean r5 = r4.hasNext()
            if (r5 != 0) goto L29
            goto L3b
        L29:
            java.lang.Object r4 = r4.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            com.google.android.gms.internal.cast.C6.e(r4)
            throw r0
        L33:
            com.google.android.gms.internal.cast.u7 r4 = r4.b(r3)
            com.google.android.gms.internal.cast.C6.e(r4)
            throw r0
        L3b:
            return r1
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final int e(com.google.android.gms.internal.cast.K6 r2) {
            r1 = this;
            com.google.android.gms.internal.cast.d r0 = r2.zzc
            r0.getClass()
            boolean r1 = r1.f53212c
            if (r1 == 0) goto L18
            com.google.android.gms.internal.cast.I6 r2 = (com.google.android.gms.internal.cast.I6) r2
            com.google.android.gms.internal.cast.C6 r1 = r2.zzb
            com.google.android.gms.internal.cast.t7 r1 = r1.f52878a
            int r1 = r1.hashCode()
            r2 = 26870523(0x19a02fb, float:5.657494E-38)
            int r1 = r1 + r2
            return r1
        L18:
            r1 = 506991(0x7bc6f, float:7.10446E-40)
            return r1
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final void f(java.lang.Object r1, com.google.android.gms.internal.cast.C4534w6 r2) throws java.io.IOException {
            r0 = this;
            r0 = r1
            com.google.android.gms.internal.cast.I6 r0 = (com.google.android.gms.internal.cast.I6) r0
            com.google.android.gms.internal.cast.C6 r0 = r0.zzb
            java.util.Iterator r0 = r0.b()
            boolean r2 = r0.hasNext()
            if (r2 != 0) goto L17
            com.google.android.gms.internal.cast.K6 r1 = (com.google.android.gms.internal.cast.K6) r1
            com.google.android.gms.internal.cast.d r0 = r1.zzc
            r0.getClass()
            return
        L17:
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getKey()
            com.google.android.gms.internal.cast.B6 r0 = (com.google.android.gms.internal.cast.B6) r0
            r0.c()
            r0 = 0
            throw r0
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final boolean g(java.lang.Object r1) {
            r0 = this;
            com.google.android.gms.internal.cast.I6 r1 = (com.google.android.gms.internal.cast.I6) r1
            com.google.android.gms.internal.cast.C6 r0 = r1.zzb
            r0.c()
            r0 = 1
            return r0
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final void h(java.lang.Object r2) {
            r1 = this;
            com.google.android.gms.internal.cast.B1 r1 = r1.f53211b
            r1.getClass()
            r1 = r2
            com.google.android.gms.internal.cast.K6 r1 = (com.google.android.gms.internal.cast.K6) r1
            com.google.android.gms.internal.cast.d r1 = r1.zzc
            boolean r0 = r1.f53099d
            if (r0 == 0) goto L11
            r0 = 0
            r1.f53099d = r0
        L11:
            com.google.android.gms.internal.cast.z6 r1 = com.google.android.gms.internal.cast.A6.f52867a
            com.google.android.gms.internal.cast.I6 r2 = (com.google.android.gms.internal.cast.I6) r2
            com.google.android.gms.internal.cast.C6 r1 = r2.zzb
            r1.a()
            return
    }
}
