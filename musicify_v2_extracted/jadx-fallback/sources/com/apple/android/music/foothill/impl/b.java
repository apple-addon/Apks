package com.apple.android.music.foothill.impl;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p139g7.d f43103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p104ee.j f43104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f43105c;

    public b(java.lang.String r1, p139g7.d r2, p104ee.j r3) {
            r0 = this;
            java.lang.String r1 = "connector"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "fpdiConnector"
            kotlin.jvm.internal.l.g(r3, r1)
            r0.<init>()
            r0.f43103a = r2
            r0.f43104b = r3
            java.lang.Class<com.apple.android.music.foothill.impl.b> r1 = com.apple.android.music.foothill.impl.b.class
            java.lang.String r1 = r1.getSimpleName()
            r0.f43105c = r1
            return
    }

    public final byte[] a(com.apple.android.music.foothill.javanative.FPDIInterface.FPDIContextRef r7, byte[] r8) {
            r6 = this;
            java.lang.String r6 = "session"
            kotlin.jvm.internal.l.g(r7, r6)
            org.bytedeco.javacpp.BytePointer r4 = new org.bytedeco.javacpp.BytePointer
            r4.<init>()
            org.bytedeco.javacpp.IntPointer r5 = new org.bytedeco.javacpp.IntPointer
            r6 = 1
            int[] r6 = new int[]{r6}
            r5.<init>(r6)
            com.apple.android.music.foothill.javanative.FPDIInterface$Companion r0 = com.apple.android.music.foothill.javanative.FPDIInterface.f43123a
            int r3 = r8.length
            r1 = r7
            r2 = r8
            int r6 = r0.FPDISign(r1, r2, r3, r4, r5)
            H1.a.n(r6)
            int r6 = r5.get()
            long r6 = (long) r6
            byte[] r6 = Pb.e.f(r4, r6)
            r0.FPDIDataDestroy(r4)
            return r6
    }
}
