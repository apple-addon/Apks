package com.apple.android.music.foothill.impl;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p139g7.d f43108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.foothill.javanative.FPSAPContextRef f43109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.foothill.javanative.FairPlayHWInfo f43110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f43111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.Integer f43112e;

    public e(java.lang.String r1, p139g7.d r2) {
            r0 = this;
            java.lang.String r1 = "connector"
            kotlin.jvm.internal.l.g(r2, r1)
            r0.<init>()
            r0.f43108a = r2
            r0.f()
            return
    }

    public final java.util.ArrayList a() {
            r7 = this;
            int r7 = r7.h()
            com.apple.android.music.foothill.javanative.FPSubscriptionInfo r0 = new com.apple.android.music.foothill.javanative.FPSubscriptionInfo
            r0.<init>()
            org.bytedeco.javacpp.IntPointer r1 = new org.bytedeco.javacpp.IntPointer
            r2 = 0
            int[] r3 = new int[]{r2}
            r1.<init>(r3)
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r3 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion
            int r3 = r3.FairPlayGetSubscriptionStatus(r7, r0, r1)
            H1.a.n(r3)
            boolean r3 = r0.isNull()
            if (r3 != 0) goto L61
            int r7 = r1.get()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L2b:
            java.lang.String r3 = "null cannot be cast to non-null type com.apple.android.music.foothill.javanative.FPSubscriptionInfo"
            if (r2 >= r7) goto L4c
            long r4 = (long) r2
            org.bytedeco.javacpp.Pointer r4 = r0.position(r4)
            kotlin.jvm.internal.l.e(r4, r3)
            com.apple.android.music.foothill.javanative.FPSubscriptionInfo r4 = (com.apple.android.music.foothill.javanative.FPSubscriptionInfo) r4
            S8.f r3 = new S8.f
            long r5 = r4.getAccountID()
            int r4 = r4.getState()
            r3.<init>(r5, r4)
            r1.add(r3)
            int r2 = r2 + 1
            goto L2b
        L4c:
            r4 = 0
            org.bytedeco.javacpp.Pointer r7 = r0.position(r4)
            kotlin.jvm.internal.l.e(r7, r3)
            com.apple.android.music.foothill.javanative.FPSubscriptionInfo r7 = (com.apple.android.music.foothill.javanative.FPSubscriptionInfo) r7
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r7 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion
            int r7 = r7.FairPlayDisposeStorage(r0)
            H1.a.n(r7)
            return r1
        L61:
            R8.a r0 = R8.a.Failed
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "FairPlayGetSubscriptionStatus returned null ("
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r7 = ")"
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            H1.a.m(r0, r7)
            r7 = 0
            throw r7
    }

    public final java.lang.Integer b() {
            r3 = this;
            java.lang.Integer r0 = r3.f43112e
            r1 = 0
            if (r0 == 0) goto L15
            int r0 = r0.intValue()
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r2 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion
            int r2 = r2.FairPlayIsValidContext(r0)
            if (r2 != 0) goto L15
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L15:
            if (r1 == 0) goto L20
            int r3 = r1.intValue()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            return r3
        L20:
            r3.c()
            java.lang.Integer r3 = r3.f43112e
            return r3
    }

    public final void c() {
            r5 = this;
            com.apple.android.music.foothill.javanative.FairPlayHWInfo r0 = new com.apple.android.music.foothill.javanative.FairPlayHWInfo
            r0.<init>()
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r1 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion
            int r2 = r1.FairPlayGetGUID(r0)
            H1.a.n(r2)
            g7.d r2 = r5.f43108a
            java.io.File r2 = r2.b()
            java.lang.String r2 = r2.getAbsolutePath()
            org.bytedeco.javacpp.IntPointer r3 = new org.bytedeco.javacpp.IntPointer
            r4 = 1
            int[] r4 = new int[]{r4}
            r3.<init>(r4)
            kotlin.jvm.internal.l.d(r2)
            r4 = 0
            int r1 = r1.FairPlayInitContext(r4, r0, r2, r3)
            H1.a.n(r1)
            r0.deallocate()
            int r0 = r3.get()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5.f43112e = r0
            return
    }

    public final void d(byte[] r8) {
            r7 = this;
            java.lang.String r0 = "bytes"
            kotlin.jvm.internal.l.g(r8, r0)
            com.apple.android.music.foothill.javanative.FPDeleteContentInfo r5 = new com.apple.android.music.foothill.javanative.FPDeleteContentInfo
            r5.<init>()
            org.bytedeco.javacpp.IntPointer r6 = new org.bytedeco.javacpp.IntPointer
            r0 = 1
            int[] r0 = new int[]{r0}
            r6.<init>(r0)
            int r2 = r7.h()
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r1 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion
            int r4 = r8.length
            r3 = r8
            int r7 = r1.FairPlayImportKeybagWithContentDeletion(r2, r3, r4, r5, r6)
            H1.a.n(r7)
            boolean r7 = r5.isNull()
            if (r7 != 0) goto L30
            int r7 = r1.FairPlayDisposeStorage(r5)
            H1.a.n(r7)
        L30:
            r1.FairPlayDisposeStorage(r5)
            return
    }

    public final java.util.List<S8.f> e(byte[] r8) {
            r7 = this;
            int r1 = r7.h()
            com.apple.android.music.foothill.javanative.FPSubscriptionInfo r4 = new com.apple.android.music.foothill.javanative.FPSubscriptionInfo
            r4.<init>()
            org.bytedeco.javacpp.IntPointer r5 = new org.bytedeco.javacpp.IntPointer
            r7 = 0
            int[] r0 = new int[]{r7}
            r5.<init>(r0)
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r0 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion
            int r3 = r8.length
            r2 = r8
            int r8 = r0.FairPlayImportSubscriptionBag(r1, r2, r3, r4, r5)
            H1.a.n(r8)
            boolean r8 = r4.isNull()
            if (r8 == 0) goto L27
            bi.x r7 = p042bi.x.f36258a
            return r7
        L27:
            int r8 = r5.get()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L30:
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.foothill.javanative.FPSubscriptionInfo"
            if (r7 >= r8) goto L51
            long r2 = (long) r7
            org.bytedeco.javacpp.Pointer r2 = r4.position(r2)
            kotlin.jvm.internal.l.e(r2, r1)
            com.apple.android.music.foothill.javanative.FPSubscriptionInfo r2 = (com.apple.android.music.foothill.javanative.FPSubscriptionInfo) r2
            S8.f r1 = new S8.f
            long r5 = r2.getAccountID()
            int r2 = r2.getState()
            r1.<init>(r5, r2)
            r0.add(r1)
            int r7 = r7 + 1
            goto L30
        L51:
            r7 = 0
            org.bytedeco.javacpp.Pointer r7 = r4.position(r7)
            kotlin.jvm.internal.l.e(r7, r1)
            com.apple.android.music.foothill.javanative.FPSubscriptionInfo r7 = (com.apple.android.music.foothill.javanative.FPSubscriptionInfo) r7
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r7 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion
            int r7 = r7.FairPlayDisposeStorage(r4)
            H1.a.n(r7)
            r0.size()
            java.util.Iterator r7 = r0.iterator()
        L6c:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L85
            java.lang.Object r8 = r7.next()
            S8.f r8 = (S8.f) r8
            long r1 = r8.f19184a
            int r8 = r8.f19185b
            if (r8 != 0) goto L7f
            goto L6c
        L7f:
            r1 = 1
            if (r8 != r1) goto L83
            goto L6c
        L83:
            r1 = 2
            goto L6c
        L85:
            return r0
    }

    public final void f() {
            r3 = this;
            com.apple.android.music.foothill.javanative.FairPlayHWInfo r0 = new com.apple.android.music.foothill.javanative.FairPlayHWInfo
            r0.<init>()
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r1 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion
            int r2 = r1.FairPlayGetGUID(r0)
            H1.a.n(r2)
            com.apple.android.music.foothill.javanative.FPSAPContextRef r2 = new com.apple.android.music.foothill.javanative.FPSAPContextRef
            r2.<init>()
            int r1 = r1.FairPlaySAPInit(r2, r0)
            H1.a.n(r1)
            r3.f43110c = r0
            r3.f43109b = r2
            r3.c()
            return
    }

    public final byte[] g(int r9, long r10) {
            r8 = this;
            int r1 = r8.h()
            org.bytedeco.javacpp.BytePointer r6 = new org.bytedeco.javacpp.BytePointer
            r6.<init>()
            org.bytedeco.javacpp.IntPointer r7 = new org.bytedeco.javacpp.IntPointer
            r8 = 1
            int[] r8 = new int[]{r8}
            r7.<init>(r8)
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r0 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion
            r4 = 0
            r5 = r9
            r2 = r10
            int r8 = r0.FairPlayGenerateKeybagRequestWithTransactionType(r1, r2, r4, r5, r6, r7)
            H1.a.n(r8)
            int r8 = r7.get()
            long r8 = (long) r8
            byte[] r8 = Pb.e.f(r6, r8)
            java.lang.Object r8 = r8.clone()
            byte[] r8 = (byte[]) r8
            r0.FairPlayDisposeStorage(r6)
            return r8
    }

    public final int h() {
            r6 = this;
            java.lang.Integer r6 = r6.b()
            if (r6 == 0) goto Lb
            int r6 = r6.intValue()
            return r6
        Lb:
            R8.b r0 = new R8.b
            R8.a r1 = R8.a.Failed
            r3 = 0
            r4 = 0
            java.lang.String r2 = "Can not create a context identifier."
            r5 = 12
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
    }

    public final byte[] i(byte[] r8) {
            r7 = this;
            java.lang.String r0 = "dataToSign"
            kotlin.jvm.internal.l.g(r8, r0)
            org.bytedeco.javacpp.BytePointer r5 = new org.bytedeco.javacpp.BytePointer
            r5.<init>()
            org.bytedeco.javacpp.IntPointer r6 = new org.bytedeco.javacpp.IntPointer
            r0 = 1
            int[] r0 = new int[]{r0}
            r6.<init>(r0)
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r1 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion
            com.apple.android.music.foothill.javanative.FPSAPContextRef r2 = r7.f43109b
            int r4 = r8.length
            r3 = r8
            int r7 = r1.FairPlaySAPSign(r2, r3, r4, r5, r6)
            H1.a.n(r7)
            int r7 = r6.get()
            long r7 = (long) r7
            byte[] r7 = Pb.e.f(r5, r7)
            r1.FairPlayDisposeStorage(r5)
            return r7
    }

    public final byte[] j(long r10, byte[] r12, int r13) {
            r9 = this;
            int r1 = r9.h()
            org.bytedeco.javacpp.BytePointer r7 = new org.bytedeco.javacpp.BytePointer
            r7.<init>()
            org.bytedeco.javacpp.IntPointer r8 = new org.bytedeco.javacpp.IntPointer
            r9 = 0
            int[] r9 = new int[]{r9}
            r8.<init>(r9)
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r0 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion
            int r6 = r12.length
            r2 = r10
            r5 = r12
            r4 = r13
            int r9 = r0.FairPlayGenerateSubscriptionBagRequest(r1, r2, r4, r5, r6, r7, r8)
            H1.a.n(r9)
            r7.capacity()
            int r9 = r8.get()
            long r9 = (long) r9
            byte[] r9 = Pb.e.f(r7, r9)
            java.lang.Object r9 = r9.clone()
            byte[] r9 = (byte[]) r9
            r0.FairPlayDisposeStorage(r7)
            return r9
    }
}
