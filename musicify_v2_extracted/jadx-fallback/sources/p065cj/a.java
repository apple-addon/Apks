package p065cj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    static {
            java.lang.String r0 = "kotlin.jvm.serialization.use8to7"
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: java.lang.SecurityException -> L7
            goto L8
        L7:
            r0 = 0
        L8:
            java.lang.String r1 = "true"
            r1.equals(r0)
            return
    }

    public static byte[] a(java.lang.String[] r13) {
            r0 = 7
            if (r13 == 0) goto Ld4
            int r1 = r13.length
            r2 = 0
            r3 = 1
            if (r1 <= 0) goto L69
            r1 = r13[r2]
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L69
            r1 = r13[r2]
            char r1 = r1.charAt(r2)
            if (r1 != 0) goto L56
            java.lang.Object r13 = r13.clone()
            java.lang.String[] r13 = (java.lang.String[]) r13
            r0 = r13[r2]
            java.lang.String r0 = r0.substring(r3)
            r13[r2] = r0
            int r0 = r13.length
            r1 = r2
            r3 = r1
        L29:
            if (r1 >= r0) goto L35
            r4 = r13[r1]
            int r4 = r4.length()
            int r3 = r3 + r4
            int r1 = r1 + 1
            goto L29
        L35:
            byte[] r0 = new byte[r3]
            int r1 = r13.length
            r3 = r2
            r4 = r3
        L3a:
            if (r3 >= r1) goto L55
            r5 = r13[r3]
            int r6 = r5.length()
            r7 = r2
        L43:
            if (r7 >= r6) goto L52
            int r8 = r4 + 1
            char r9 = r5.charAt(r7)
            byte r9 = (byte) r9
            r0[r4] = r9
            int r7 = r7 + 1
            r4 = r8
            goto L43
        L52:
            int r3 = r3 + 1
            goto L3a
        L55:
            return r0
        L56:
            r4 = 65535(0xffff, float:9.1834E-41)
            if (r1 != r4) goto L69
            java.lang.Object r13 = r13.clone()
            java.lang.String[] r13 = (java.lang.String[]) r13
            r1 = r13[r2]
            java.lang.String r1 = r1.substring(r3)
            r13[r2] = r1
        L69:
            int r1 = r13.length
            r4 = r2
            r5 = r4
        L6c:
            if (r4 >= r1) goto L78
            r6 = r13[r4]
            int r6 = r6.length()
            int r5 = r5 + r6
            int r4 = r4 + 1
            goto L6c
        L78:
            byte[] r1 = new byte[r5]
            int r4 = r13.length
            r6 = r2
            r7 = r6
        L7d:
            if (r6 >= r4) goto L98
            r8 = r13[r6]
            int r9 = r8.length()
            r10 = r2
        L86:
            if (r10 >= r9) goto L95
            int r11 = r7 + 1
            char r12 = r8.charAt(r10)
            byte r12 = (byte) r12
            r1[r7] = r12
            int r10 = r10 + 1
            r7 = r11
            goto L86
        L95:
            int r6 = r6 + 1
            goto L7d
        L98:
            r13 = r2
        L99:
            if (r13 >= r5) goto La7
            r4 = r1[r13]
            int r4 = r4 + 127
            r4 = r4 & 127(0x7f, float:1.78E-43)
            byte r4 = (byte) r4
            r1[r13] = r4
            int r13 = r13 + 1
            goto L99
        La7:
            int r5 = r5 * r0
            int r5 = r5 / 8
            byte[] r13 = new byte[r5]
            r0 = r2
            r4 = r0
            r6 = r4
        Laf:
            if (r0 >= r5) goto Ld3
            r7 = r1[r4]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r7 = r7 >>> r6
            int r8 = r4 + 1
            r9 = r1[r8]
            int r10 = r6 + 1
            int r11 = r3 << r10
            int r11 = r11 - r3
            r9 = r9 & r11
            int r11 = 7 - r6
            int r9 = r9 << r11
            int r7 = r7 + r9
            byte r7 = (byte) r7
            r13[r0] = r7
            r7 = 6
            if (r6 != r7) goto Lce
            int r4 = r4 + 2
            r6 = r2
            goto Ld0
        Lce:
            r4 = r8
            r6 = r10
        Ld0:
            int r0 = r0 + 1
            goto Laf
        Ld3:
            return r13
        Ld4:
            r13 = 3
            r1 = 1
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            r3 = 2
            java.lang.Object[] r13 = new java.lang.Object[r13]
            java.lang.String r4 = "kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/BitEncoding"
            r5 = 0
            java.lang.String r6 = "data"
            r13[r5] = r6
            java.lang.String r5 = "encodeBytes"
            java.lang.String r6 = "encode8to7"
            java.lang.String r7 = "splitBytesToStringArray"
            java.lang.String r8 = "decodeBytes"
            java.lang.String r9 = "dropMarker"
            java.lang.String r10 = "combineStringArrayIntoBytes"
            java.lang.String r11 = "decode7to8"
            r13[r1] = r4
            switch(r0) {
                case 1: goto L10e;
                case 2: goto L10c;
                case 3: goto L10e;
                case 4: goto L107;
                case 5: goto L104;
                case 6: goto L10e;
                case 7: goto L101;
                case 8: goto L10e;
                case 9: goto Lfe;
                case 10: goto L10e;
                case 11: goto Lfb;
                case 12: goto L10e;
                case 13: goto Lf8;
                case 14: goto L10e;
                default: goto Lf5;
            }
        Lf5:
            r13[r3] = r5
            goto L10e
        Lf8:
            r13[r3] = r11
            goto L10e
        Lfb:
            r13[r3] = r10
            goto L10e
        Lfe:
            r13[r3] = r9
            goto L10e
        L101:
            r13[r3] = r8
            goto L10e
        L104:
            r13[r3] = r7
            goto L10e
        L107:
            java.lang.String r0 = "addModuloByte"
            r13[r3] = r0
            goto L10e
        L10c:
            r13[r3] = r6
        L10e:
            java.lang.String r13 = java.lang.String.format(r2, r13)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r13)
            throw r0
    }
}
