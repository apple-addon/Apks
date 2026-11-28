package p367rh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends p367rh.c implements p367rh.h {
    @Override // p367rh.h
    public final byte[] a(byte[] r3) {
            r2 = this;
            byte[] r2 = r2.c(r3)     // Catch: p307oh.g -> L5 java.security.SignatureException -> L1e java.security.InvalidKeyException -> L37
            return r2
        L5:
            r2 = move-exception
            wh.c r3 = new wh.c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unable to convert signature to JOSE format. "
            r0.<init>(r1)
            java.lang.String r1 = r2.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3.<init>(r0, r2)
            throw r3
        L1e:
            r2 = move-exception
            wh.c r3 = new wh.c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unable to calculate signature using Elliptic Curve PrivateKey. "
            r0.<init>(r1)
            java.lang.String r1 = r2.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3.<init>(r0, r2)
            throw r3
        L37:
            r2 = move-exception
            wh.c r3 = new wh.c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid Elliptic Curve PrivateKey. "
            r0.<init>(r1)
            java.lang.String r1 = r2.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3.<init>(r0, r2)
            throw r3
    }

    public final byte[] c(byte[] r11) throws java.security.InvalidKeyException, java.security.SignatureException, p307oh.g {
            r10 = this;
            java.security.Key r0 = r10.f75147b
            java.security.PrivateKey r0 = (java.security.PrivateKey) r0
            java.security.Signature r1 = r10.b()
            r1.initSign(r0)
            r1.update(r11)
            byte[] r11 = r1.sign()
            int[] r0 = rh.c.a.f75144a
            oh.h r10 = r10.f75146a
            int r1 = r10.ordinal()
            r0 = r0[r1]
            r1 = 3
            r2 = 1
            r3 = 2
            if (r0 == r2) goto L43
            if (r0 == r3) goto L40
            if (r0 != r1) goto L28
            r10 = 132(0x84, float:1.85E-43)
            goto L45
        L28:
            oh.g r11 = new oh.g
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported Algorithm: "
            r0.<init>(r1)
            java.lang.String r10 = r10.name()
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            r11.<init>(r10)
            throw r11
        L40:
            r10 = 96
            goto L45
        L43:
            r10 = 64
        L45:
            int r0 = r11.length
            r4 = 8
            java.lang.String r5 = "Invalid ECDSA signature format"
            if (r0 < r4) goto Lc2
            r0 = 0
            r0 = r11[r0]
            r4 = 48
            if (r0 != r4) goto Lc2
            r0 = r11[r2]
            if (r0 <= 0) goto L59
            r1 = r3
            goto L5d
        L59:
            r2 = -127(0xffffffffffffff81, float:NaN)
            if (r0 != r2) goto Lbc
        L5d:
            int r0 = r1 + 1
            r0 = r11[r0]
            r2 = r0
        L62:
            if (r2 <= 0) goto L6f
            int r4 = r1 + 2
            int r4 = r4 + r0
            int r4 = r4 - r2
            r4 = r11[r4]
            if (r4 != 0) goto L6f
            int r2 = r2 + (-1)
            goto L62
        L6f:
            int r4 = r1 + 2
            int r4 = r4 + r0
            int r6 = r4 + 1
            r6 = r11[r6]
            r7 = r6
        L77:
            if (r7 <= 0) goto L84
            int r8 = r4 + 2
            int r8 = r8 + r6
            int r8 = r8 - r7
            r8 = r11[r8]
            if (r8 != 0) goto L84
            int r7 = r7 + (-1)
            goto L77
        L84:
            int r8 = java.lang.Math.max(r2, r7)
            int r10 = r10 / r3
            int r10 = java.lang.Math.max(r8, r10)
            int r8 = r1 + (-1)
            r8 = r11[r8]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r9 = r11.length
            int r9 = r9 - r1
            if (r8 != r9) goto Lb6
            int r0 = r0 + 4
            int r0 = r0 + r6
            if (r8 != r0) goto Lb6
            r0 = r11[r1]
            if (r0 != r3) goto Lb6
            r0 = r11[r4]
            if (r0 != r3) goto Lb6
            int r0 = r10 * 2
            byte[] r1 = new byte[r0]
            int r5 = r4 - r2
            int r10 = r10 - r2
            java.lang.System.arraycopy(r11, r5, r1, r10, r2)
            int r4 = r4 + r3
            int r4 = r4 + r6
            int r4 = r4 - r7
            int r0 = r0 - r7
            java.lang.System.arraycopy(r11, r4, r1, r0, r7)
            return r1
        Lb6:
            oh.g r10 = new oh.g
            r10.<init>(r5)
            throw r10
        Lbc:
            oh.g r10 = new oh.g
            r10.<init>(r5)
            throw r10
        Lc2:
            oh.g r10 = new oh.g
            r10.<init>(r5)
            throw r10
    }
}
