package com.google.android.exoplayer2.appleextersion;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AppCryptoInfo {
    public byte[] data1;
    public byte[] data2;
    public boolean persistentKey;
    public int protectionType;

    public AppCryptoInfo() {
            r0 = this;
            r0.<init>()
            r0.reset()
            return
    }

    public AppCryptoInfo(com.google.android.exoplayer2.appleextersion.AppCryptoInfo r3) {
            r2 = this;
            r2.<init>()
            byte[] r0 = r3.data1
            r1 = 0
            if (r0 == 0) goto Lf
            java.lang.Object r0 = r0.clone()
            byte[] r0 = (byte[]) r0
            goto L10
        Lf:
            r0 = r1
        L10:
            r2.data1 = r0
            byte[] r0 = r3.data2
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r0.clone()
            r1 = r0
            byte[] r1 = (byte[]) r1
        L1d:
            r2.data2 = r1
            int r0 = r3.protectionType
            r2.protectionType = r0
            boolean r3 = r3.persistentKey
            r2.persistentKey = r3
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.google.android.exoplayer2.appleextersion.AppCryptoInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r5 = (com.google.android.exoplayer2.appleextersion.AppCryptoInfo) r5
            byte[] r1 = r4.data1
            byte[] r3 = r5.data1
            boolean r1 = java.util.Arrays.equals(r1, r3)
            if (r1 == 0) goto L2d
            byte[] r1 = r4.data2
            byte[] r3 = r5.data2
            boolean r1 = java.util.Arrays.equals(r1, r3)
            if (r1 == 0) goto L2d
            int r1 = r4.protectionType
            int r3 = r5.protectionType
            if (r1 != r3) goto L2d
            boolean r4 = r4.persistentKey
            boolean r5 = r5.persistentKey
            if (r4 != r5) goto L2d
            return r0
        L2d:
            return r2
    }

    public boolean hasValidKeys() {
            r3 = this;
            byte[] r0 = r3.data1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lb
            int r0 = r0.length
            if (r0 <= 0) goto Lb
            r0 = r2
            goto Lc
        Lb:
            r0 = r1
        Lc:
            byte[] r3 = r3.data2
            if (r3 == 0) goto L15
            int r3 = r3.length
            if (r3 <= 0) goto L15
            r3 = r2
            goto L16
        L15:
            r3 = r1
        L16:
            if (r0 != 0) goto L1c
            if (r3 == 0) goto L1b
            goto L1c
        L1b:
            return r1
        L1c:
            return r2
    }

    public int hashCode() {
            r2 = this;
            byte[] r0 = r2.data1
            int r0 = java.util.Arrays.hashCode(r0)
            int r0 = r0 * 31
            byte[] r1 = r2.data2
            int r1 = java.util.Arrays.hashCode(r1)
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r0 = r2.protectionType
            int r1 = r1 + r0
            int r1 = r1 * 31
            boolean r2 = r2.persistentKey
            r2 = r2 ^ 1
            int r1 = r1 + r2
            return r1
    }

    public void reset() {
            r1 = this;
            r0 = 0
            r1.data1 = r0
            r1.data2 = r0
            r0 = 1
            r1.protectionType = r0
            r0 = 0
            r1.persistentKey = r0
            return
    }
}
