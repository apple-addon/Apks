package com.apple.android.music.foothill.impl;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Integer f43102a;

    public final S8.a a(long r8) {
            r7 = this;
            org.bytedeco.javacpp.BytePointer r3 = new org.bytedeco.javacpp.BytePointer
            r3.<init>()
            org.bytedeco.javacpp.IntPointer r4 = new org.bytedeco.javacpp.IntPointer
            r7 = 1
            int[] r0 = new int[]{r7}
            r4.<init>(r0)
            org.bytedeco.javacpp.BytePointer r5 = new org.bytedeco.javacpp.BytePointer
            r5.<init>()
            org.bytedeco.javacpp.IntPointer r6 = new org.bytedeco.javacpp.IntPointer
            int[] r7 = new int[]{r7}
            r6.<init>(r7)
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r0 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            r1 = r8
            int r7 = r0.ADIOTPRequest(r1, r3, r4, r5, r6)
            H1.a.n(r7)
            S8.a r7 = new S8.a
            int r8 = r4.get()
            long r8 = (long) r8
            byte[] r8 = Pb.e.f(r3, r8)
            int r9 = r6.get()
            long r1 = (long) r9
            byte[] r9 = Pb.e.f(r5, r1)
            r7.<init>(r8, r9)
            r0.ADIStorageDispose(r3)
            r0.ADIStorageDispose(r5)
            return r7
    }

    public final void b(byte[] r7, byte[] r8) {
            r6 = this;
            java.lang.Integer r6 = r6.f43102a
            if (r6 == 0) goto L16
            int r1 = r6.intValue()
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r0 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            int r3 = r7.length
            int r5 = r8.length
            r2 = r7
            r4 = r8
            int r6 = r0.ADIProvisioningEnd(r1, r2, r3, r4, r5)
            H1.a.n(r6)
            return
        L16:
            R8.a r6 = R8.a.SessionInvalid
            r7 = 0
            H1.a.m(r6, r7)
            throw r7
    }

    public final void c(long r1) {
            r0 = this;
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r0 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            int r0 = r0.ADIProvisioningErase(r1)
            H1.a.n(r0)
            return
    }

    public final void d() {
            r2 = this;
            java.lang.Integer r0 = r2.f43102a
            if (r0 == 0) goto L14
            int r0 = r0.intValue()
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r1 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            int r0 = r1.ADIProvisioningSessionDestroy(r0)
            H1.a.n(r0)
            r0 = 0
            r2.f43102a = r0
        L14:
            return
    }

    public final byte[] e(long r9, byte[] r11) {
            r8 = this;
            org.bytedeco.javacpp.BytePointer r5 = new org.bytedeco.javacpp.BytePointer
            r5.<init>()
            org.bytedeco.javacpp.IntPointer r6 = new org.bytedeco.javacpp.IntPointer
            r0 = 1
            int[] r1 = new int[]{r0}
            r6.<init>(r1)
            org.bytedeco.javacpp.IntPointer r7 = new org.bytedeco.javacpp.IntPointer
            int[] r0 = new int[]{r0}
            r7.<init>(r0)
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r0 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            int r4 = r11.length
            r1 = r9
            r3 = r11
            int r9 = r0.ADIProvisioningStart(r1, r3, r4, r5, r6, r7)
            H1.a.n(r9)
            int r9 = r7.get()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r8.f43102a = r9
            int r8 = r6.get()
            long r8 = (long) r8
            byte[] r8 = Pb.e.f(r5, r8)
            r0.ADIStorageDispose(r5)
            return r8
    }
}
