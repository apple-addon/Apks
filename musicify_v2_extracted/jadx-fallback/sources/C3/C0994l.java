package C3;

/* JADX INFO: renamed from: C3.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"InlinedApi"})
public final class C0994l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f1775a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String[] f1776b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.regex.Pattern f1777c = null;

    static {
            r0 = 4
            byte[] r0 = new byte[r0]
            r0 = {x0020: FILL_ARRAY_DATA , data: [0, 0, 0, 1} // fill-array
            C3.C0994l.f1775a = r0
            java.lang.String r0 = "B"
            java.lang.String r1 = "C"
            java.lang.String r2 = ""
            java.lang.String r3 = "A"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r0, r1}
            C3.C0994l.f1776b = r0
            java.lang.String r0 = "^\\D?(\\d+)$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            C3.C0994l.f1777c = r0
            return
    }

    public static java.lang.String a(int r2, boolean r3, int r4, int r5, int[] r6, int r7) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String[] r1 = C3.C0994l.f1776b
            r2 = r1[r2]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            if (r3 == 0) goto L13
            r3 = 72
            goto L15
        L13:
            r3 = 76
        L15:
            java.lang.Character r3 = java.lang.Character.valueOf(r3)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r4, r5, r3, r7}
            int r3 = C3.d0.f1720a
            java.util.Locale r3 = java.util.Locale.US
            java.lang.String r4 = "hvc1.%s%d.%X.%c%d"
            java.lang.String r2 = java.lang.String.format(r3, r4, r2)
            r0.<init>(r2)
            int r2 = r6.length
        L2f:
            if (r2 <= 0) goto L3a
            int r3 = r2 + (-1)
            r3 = r6[r3]
            if (r3 != 0) goto L3a
            int r2 = r2 + (-1)
            goto L2f
        L3a:
            r3 = 0
        L3b:
            if (r3 >= r2) goto L53
            r4 = r6[r3]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r5 = ".%02X"
            java.lang.String r4 = java.lang.String.format(r5, r4)
            r0.append(r4)
            int r3 = r3 + 1
            goto L3b
        L53:
            java.lang.String r2 = r0.toString()
            return r2
    }

    public static android.util.Pair<java.lang.Integer, java.lang.Integer> b(p509z3.r r35) {
            r0 = r35
            java.lang.String r1 = "07"
            java.lang.String r2 = "06"
            java.lang.String r3 = "05"
            java.lang.String r4 = "04"
            java.lang.String r5 = "03"
            java.lang.String r6 = "02"
            java.lang.String r7 = "01"
            r14 = 6
            r11 = 8
            r13 = 3
            r16 = 0
            r15 = 1
            r17 = 4
            r18 = 16
            java.lang.String r10 = r0.f86912k
            r19 = 0
            if (r10 != 0) goto L23
            goto L975
        L23:
            java.lang.String r12 = "\\."
            java.lang.String[] r10 = r10.split(r12)
            java.lang.String r12 = "video/dolby-vision"
            java.lang.String r8 = r0.f86915o
            boolean r8 = r12.equals(r8)
            r21 = 2048(0x800, float:2.87E-42)
            r22 = 4096(0x1000, float:5.74E-42)
            r23 = 512(0x200, float:7.17E-43)
            r24 = 128(0x80, float:1.8E-43)
            r25 = 64
            r26 = 32
            r27 = 256(0x100, float:3.59E-43)
            r28 = 1024(0x400, float:1.435E-42)
            java.lang.String r12 = r0.f86912k
            if (r8 == 0) goto L21c
            int r0 = r10.length
            java.lang.String r8 = "Ignoring malformed Dolby Vision codec string: "
            if (r0 >= r13) goto L4e
            C3.C0993k.g(r8, r12)
            return r19
        L4e:
            java.util.regex.Pattern r0 = C3.C0994l.f1777c
            r29 = 2
            r9 = r10[r15]
            java.util.regex.Matcher r0 = r0.matcher(r9)
            boolean r9 = r0.matches()
            if (r9 != 0) goto L62
            C3.C0993k.g(r8, r12)
            return r19
        L62:
            java.lang.String r0 = r0.group(r15)
            if (r0 != 0) goto L6c
        L68:
            r8 = r19
            goto L122
        L6c:
            int r8 = r0.hashCode()
            switch(r8) {
                case 1536: goto Ldc;
                case 1537: goto Ld3;
                case 1538: goto Lc9;
                case 1539: goto Lc0;
                case 1540: goto Lb6;
                case 1541: goto Lad;
                case 1542: goto La4;
                case 1543: goto L9b;
                case 1544: goto L90;
                case 1545: goto L83;
                case 1567: goto L76;
                default: goto L73;
            }
        L73:
            r8 = -1
            goto Le7
        L76:
            java.lang.String r8 = "10"
            boolean r8 = r0.equals(r8)
            if (r8 != 0) goto L7f
            goto L73
        L7f:
            r8 = 10
            goto Le7
        L83:
            java.lang.String r8 = "09"
            boolean r8 = r0.equals(r8)
            if (r8 != 0) goto L8c
            goto L73
        L8c:
            r8 = 9
            goto Le7
        L90:
            java.lang.String r8 = "08"
            boolean r8 = r0.equals(r8)
            if (r8 != 0) goto L99
            goto L73
        L99:
            r8 = r11
            goto Le7
        L9b:
            boolean r8 = r0.equals(r1)
            if (r8 != 0) goto La2
            goto L73
        La2:
            r8 = 7
            goto Le7
        La4:
            boolean r8 = r0.equals(r2)
            if (r8 != 0) goto Lab
            goto L73
        Lab:
            r8 = r14
            goto Le7
        Lad:
            boolean r8 = r0.equals(r3)
            if (r8 != 0) goto Lb4
            goto L73
        Lb4:
            r8 = 5
            goto Le7
        Lb6:
            boolean r8 = r0.equals(r4)
            if (r8 != 0) goto Lbd
            goto L73
        Lbd:
            r8 = r17
            goto Le7
        Lc0:
            boolean r8 = r0.equals(r5)
            if (r8 != 0) goto Lc7
            goto L73
        Lc7:
            r8 = r13
            goto Le7
        Lc9:
            boolean r8 = r0.equals(r6)
            if (r8 != 0) goto Ld0
            goto L73
        Ld0:
            r8 = r29
            goto Le7
        Ld3:
            boolean r8 = r0.equals(r7)
            if (r8 != 0) goto Lda
            goto L73
        Lda:
            r8 = r15
            goto Le7
        Ldc:
            java.lang.String r8 = "00"
            boolean r8 = r0.equals(r8)
            if (r8 != 0) goto Le5
            goto L73
        Le5:
            r8 = r16
        Le7:
            switch(r8) {
                case 0: goto L11e;
                case 1: goto L119;
                case 2: goto L114;
                case 3: goto L10f;
                case 4: goto L10a;
                case 5: goto L105;
                case 6: goto L100;
                case 7: goto Lfb;
                case 8: goto Lf6;
                case 9: goto Lf1;
                case 10: goto Lec;
                default: goto Lea;
            }
        Lea:
            goto L68
        Lec:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r28)
            goto L122
        Lf1:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r23)
            goto L122
        Lf6:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r27)
            goto L122
        Lfb:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r24)
            goto L122
        L100:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r25)
            goto L122
        L105:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r26)
            goto L122
        L10a:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r18)
            goto L122
        L10f:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r11)
            goto L122
        L114:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r17)
            goto L122
        L119:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r29)
            goto L122
        L11e:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r15)
        L122:
            if (r8 != 0) goto L12a
            java.lang.String r1 = "Unknown Dolby Vision profile string: "
            C3.C0993k.g(r1, r0)
            return r19
        L12a:
            r0 = r10[r29]
            if (r0 != 0) goto L132
        L12e:
            r1 = r19
            goto L20e
        L132:
            int r9 = r0.hashCode()
            switch(r9) {
                case 1537: goto L1bf;
                case 1538: goto L1b5;
                case 1539: goto L1ab;
                case 1540: goto L1a2;
                case 1541: goto L198;
                case 1542: goto L18f;
                case 1543: goto L186;
                case 1544: goto L17b;
                case 1545: goto L170;
                case 1567: goto L163;
                case 1568: goto L156;
                case 1569: goto L149;
                case 1570: goto L13c;
                default: goto L139;
            }
        L139:
            r9 = -1
            goto L1c9
        L13c:
            java.lang.String r1 = "13"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L145
            goto L139
        L145:
            r9 = 12
            goto L1c9
        L149:
            java.lang.String r1 = "12"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L152
            goto L139
        L152:
            r9 = 11
            goto L1c9
        L156:
            java.lang.String r1 = "11"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L15f
            goto L139
        L15f:
            r9 = 10
            goto L1c9
        L163:
            java.lang.String r1 = "10"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L16c
            goto L139
        L16c:
            r9 = 9
            goto L1c9
        L170:
            java.lang.String r1 = "09"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L179
            goto L139
        L179:
            r9 = r11
            goto L1c9
        L17b:
            java.lang.String r1 = "08"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L184
            goto L139
        L184:
            r9 = 7
            goto L1c9
        L186:
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L18d
            goto L139
        L18d:
            r9 = r14
            goto L1c9
        L18f:
            boolean r1 = r0.equals(r2)
            if (r1 != 0) goto L196
            goto L139
        L196:
            r9 = 5
            goto L1c9
        L198:
            boolean r1 = r0.equals(r3)
            if (r1 != 0) goto L19f
            goto L139
        L19f:
            r9 = r17
            goto L1c9
        L1a2:
            boolean r1 = r0.equals(r4)
            if (r1 != 0) goto L1a9
            goto L139
        L1a9:
            r9 = r13
            goto L1c9
        L1ab:
            boolean r1 = r0.equals(r5)
            if (r1 != 0) goto L1b2
            goto L139
        L1b2:
            r9 = r29
            goto L1c9
        L1b5:
            boolean r1 = r0.equals(r6)
            if (r1 != 0) goto L1bd
            goto L139
        L1bd:
            r9 = r15
            goto L1c9
        L1bf:
            boolean r1 = r0.equals(r7)
            if (r1 != 0) goto L1c7
            goto L139
        L1c7:
            r9 = r16
        L1c9:
            switch(r9) {
                case 0: goto L20a;
                case 1: goto L205;
                case 2: goto L200;
                case 3: goto L1fb;
                case 4: goto L1f6;
                case 5: goto L1f1;
                case 6: goto L1ec;
                case 7: goto L1e7;
                case 8: goto L1e2;
                case 9: goto L1dd;
                case 10: goto L1d8;
                case 11: goto L1d3;
                case 12: goto L1ce;
                default: goto L1cc;
            }
        L1cc:
            goto L12e
        L1ce:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r22)
            goto L20e
        L1d3:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r21)
            goto L20e
        L1d8:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r28)
            goto L20e
        L1dd:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r23)
            goto L20e
        L1e2:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r27)
            goto L20e
        L1e7:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r24)
            goto L20e
        L1ec:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r25)
            goto L20e
        L1f1:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r26)
            goto L20e
        L1f6:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r18)
            goto L20e
        L1fb:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r11)
            goto L20e
        L200:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r17)
            goto L20e
        L205:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r29)
            goto L20e
        L20a:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r15)
        L20e:
            if (r1 != 0) goto L216
            java.lang.String r1 = "Unknown Dolby Vision level string: "
            C3.C0993k.g(r1, r0)
            return r19
        L216:
            android.util.Pair r0 = new android.util.Pair
            r0.<init>(r8, r1)
            return r0
        L21c:
            r29 = 2
            r1 = r10[r16]
            r1.getClass()
            r2 = 20
            r4 = 1048576(0x100000, float:1.469368E-39)
            r5 = 4194304(0x400000, float:5.877472E-39)
            r6 = 131072(0x20000, float:1.83671E-40)
            r7 = 524288(0x80000, float:7.34684E-40)
            r8 = 2097152(0x200000, float:2.938736E-39)
            r9 = 30
            r30 = 16384(0x4000, float:2.2959E-41)
            r31 = 65536(0x10000, float:9.1835E-41)
            r32 = 32768(0x8000, float:4.5918E-41)
            r33 = 8192(0x2000, float:1.148E-41)
            z3.l r0 = r0.f86883E
            int r34 = r1.hashCode()
            switch(r34) {
                case 2986313: goto L2f6;
                case 3001066: goto L2e9;
                case 3004662: goto L2db;
                case 3006243: goto L2ce;
                case 3006244: goto L2c0;
                case 3199032: goto L2b3;
                case 3214780: goto L2a6;
                case 3224753: goto L297;
                case 3356560: goto L288;
                case 3475740: goto L278;
                case 3624515: goto L268;
                case 3631854: goto L258;
                case 3632040: goto L248;
                default: goto L243;
            }
        L243:
            r1 = -1
            r34 = 262144(0x40000, float:3.67342E-40)
            goto L304
        L248:
            r34 = 262144(0x40000, float:3.67342E-40)
            java.lang.String r3 = "vvi1"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L254
            goto L300
        L254:
            r1 = 12
            goto L304
        L258:
            r34 = 262144(0x40000, float:3.67342E-40)
            java.lang.String r3 = "vvc1"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L264
            goto L300
        L264:
            r1 = 11
            goto L304
        L268:
            r34 = 262144(0x40000, float:3.67342E-40)
            java.lang.String r3 = "vp09"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L274
            goto L300
        L274:
            r1 = 10
            goto L304
        L278:
            r34 = 262144(0x40000, float:3.67342E-40)
            java.lang.String r3 = "s263"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L284
            goto L300
        L284:
            r1 = 9
            goto L304
        L288:
            r34 = 262144(0x40000, float:3.67342E-40)
            java.lang.String r3 = "mp4a"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L294
            goto L300
        L294:
            r1 = r11
            goto L304
        L297:
            r34 = 262144(0x40000, float:3.67342E-40)
            java.lang.String r3 = "iamf"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L2a3
            goto L300
        L2a3:
            r1 = 7
            goto L304
        L2a6:
            r34 = 262144(0x40000, float:3.67342E-40)
            java.lang.String r3 = "hvc1"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L2b1
            goto L300
        L2b1:
            r1 = r14
            goto L304
        L2b3:
            r34 = 262144(0x40000, float:3.67342E-40)
            java.lang.String r3 = "hev1"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L2be
            goto L300
        L2be:
            r1 = 5
            goto L304
        L2c0:
            r34 = 262144(0x40000, float:3.67342E-40)
            java.lang.String r3 = "avc2"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L2cb
            goto L300
        L2cb:
            r1 = r17
            goto L304
        L2ce:
            r34 = 262144(0x40000, float:3.67342E-40)
            java.lang.String r3 = "avc1"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L2d9
            goto L300
        L2d9:
            r1 = r13
            goto L304
        L2db:
            r34 = 262144(0x40000, float:3.67342E-40)
            java.lang.String r3 = "av01"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L2e6
            goto L300
        L2e6:
            r1 = r29
            goto L304
        L2e9:
            r34 = 262144(0x40000, float:3.67342E-40)
            java.lang.String r3 = "apv1"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L2f4
            goto L300
        L2f4:
            r1 = r15
            goto L304
        L2f6:
            r34 = 262144(0x40000, float:3.67342E-40)
            java.lang.String r3 = "ac-4"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L302
        L300:
            r1 = -1
            goto L304
        L302:
            r1 = r16
        L304:
            switch(r1) {
                case 0: goto L8e1;
                case 1: goto L883;
                case 2: goto L7d0;
                case 3: goto L6ef;
                case 4: goto L6ef;
                case 5: goto L6ea;
                case 6: goto L6ea;
                case 7: goto L64f;
                case 8: goto L5e6;
                case 9: goto L5b4;
                case 10: goto L516;
                case 11: goto L309;
                case 12: goto L309;
                default: goto L307;
            }
        L307:
            goto L975
        L309:
            int r1 = r10.length
            java.lang.String r2 = "Ignoring malformed VVC codec string: "
            if (r1 >= r13) goto L312
            C3.C0993k.g(r2, r12)
            return r19
        L312:
            r1 = r10[r15]     // Catch: java.lang.NumberFormatException -> L511
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L511
            if (r1 != r15) goto L32e
            if (r0 == 0) goto L323
            int r1 = r0.f86779c
            if (r1 != r14) goto L323
            r0 = r22
            goto L334
        L323:
            if (r0 == 0) goto L32b
            int r0 = r0.f86781e
            if (r0 != r11) goto L32b
            r0 = r15
            goto L334
        L32b:
            r0 = r29
            goto L334
        L32e:
            r0 = 65
            if (r1 != r0) goto L4fd
            r0 = r17
        L334:
            r1 = r10[r29]
            if (r1 != 0) goto L33c
        L338:
            r2 = r19
            goto L4eb
        L33c:
            int r2 = r1.hashCode()
            switch(r2) {
                case 70918: goto L464;
                case 70921: goto L458;
                case 70976: goto L44b;
                case 70979: goto L43f;
                case 70982: goto L432;
                case 71013: goto L426;
                case 74609: goto L41a;
                case 74667: goto L40e;
                case 74670: goto L401;
                case 74704: goto L3f3;
                case 74728: goto L3e5;
                case 74762: goto L3d7;
                case 74765: goto L3c9;
                case 74820: goto L3bb;
                case 74823: goto L3ae;
                case 74826: goto L3a1;
                case 74857: goto L394;
                case 2193610: goto L387;
                case 2193647: goto L37a;
                case 2193705: goto L36d;
                case 2312774: goto L360;
                case 2312811: goto L353;
                case 2312869: goto L346;
                default: goto L343;
            }
        L343:
            r9 = -1
            goto L470
        L346:
            java.lang.String r2 = "L144"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L34f
            goto L343
        L34f:
            r9 = 22
            goto L470
        L353:
            java.lang.String r2 = "L128"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L35c
            goto L343
        L35c:
            r9 = 21
            goto L470
        L360:
            java.lang.String r2 = "L112"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L369
            goto L343
        L369:
            r9 = 20
            goto L470
        L36d:
            java.lang.String r2 = "H144"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L376
            goto L343
        L376:
            r9 = 19
            goto L470
        L37a:
            java.lang.String r2 = "H128"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L383
            goto L343
        L383:
            r9 = 18
            goto L470
        L387:
            java.lang.String r2 = "H112"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L390
            goto L343
        L390:
            r9 = 17
            goto L470
        L394:
            java.lang.String r2 = "L96"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L39d
            goto L343
        L39d:
            r9 = r18
            goto L470
        L3a1:
            java.lang.String r2 = "L86"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L3aa
            goto L343
        L3aa:
            r9 = 15
            goto L470
        L3ae:
            java.lang.String r2 = "L83"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L3b7
            goto L343
        L3b7:
            r9 = 14
            goto L470
        L3bb:
            java.lang.String r2 = "L80"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L3c5
            goto L343
        L3c5:
            r9 = 13
            goto L470
        L3c9:
            java.lang.String r2 = "L67"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L3d3
            goto L343
        L3d3:
            r9 = 12
            goto L470
        L3d7:
            java.lang.String r2 = "L64"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L3e1
            goto L343
        L3e1:
            r9 = 11
            goto L470
        L3e5:
            java.lang.String r2 = "L51"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L3ef
            goto L343
        L3ef:
            r9 = 10
            goto L470
        L3f3:
            java.lang.String r2 = "L48"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L3fd
            goto L343
        L3fd:
            r9 = 9
            goto L470
        L401:
            java.lang.String r2 = "L35"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L40b
            goto L343
        L40b:
            r9 = r11
            goto L470
        L40e:
            java.lang.String r2 = "L32"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L418
            goto L343
        L418:
            r9 = 7
            goto L470
        L41a:
            java.lang.String r2 = "L16"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L424
            goto L343
        L424:
            r9 = r14
            goto L470
        L426:
            java.lang.String r2 = "H96"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L430
            goto L343
        L430:
            r9 = 5
            goto L470
        L432:
            java.lang.String r2 = "H86"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L43c
            goto L343
        L43c:
            r9 = r17
            goto L470
        L43f:
            java.lang.String r2 = "H83"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L449
            goto L343
        L449:
            r9 = r13
            goto L470
        L44b:
            java.lang.String r2 = "H80"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L455
            goto L343
        L455:
            r9 = r29
            goto L470
        L458:
            java.lang.String r2 = "H67"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L462
            goto L343
        L462:
            r9 = r15
            goto L470
        L464:
            java.lang.String r2 = "H64"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L46e
            goto L343
        L46e:
            r9 = r16
        L470:
            switch(r9) {
                case 0: goto L4e7;
                case 1: goto L4e2;
                case 2: goto L4dd;
                case 3: goto L4d8;
                case 4: goto L4d3;
                case 5: goto L4ce;
                case 6: goto L4c9;
                case 7: goto L4c4;
                case 8: goto L4bf;
                case 9: goto L4ba;
                case 10: goto L4b5;
                case 11: goto L4b0;
                case 12: goto L4ab;
                case 13: goto L4a6;
                case 14: goto L4a1;
                case 15: goto L49c;
                case 16: goto L497;
                case 17: goto L492;
                case 18: goto L48d;
                case 19: goto L487;
                case 20: goto L481;
                case 21: goto L47b;
                case 22: goto L475;
                default: goto L473;
            }
        L473:
            goto L338
        L475:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            goto L4eb
        L47b:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)
            goto L4eb
        L481:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            goto L4eb
        L487:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            goto L4eb
        L48d:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            goto L4eb
        L492:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r34)
            goto L4eb
        L497:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r32)
            goto L4eb
        L49c:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r33)
            goto L4eb
        L4a1:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r21)
            goto L4eb
        L4a6:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r23)
            goto L4eb
        L4ab:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r24)
            goto L4eb
        L4b0:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r26)
            goto L4eb
        L4b5:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r18)
            goto L4eb
        L4ba:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r11)
            goto L4eb
        L4bf:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r17)
            goto L4eb
        L4c4:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r29)
            goto L4eb
        L4c9:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r15)
            goto L4eb
        L4ce:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r31)
            goto L4eb
        L4d3:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r30)
            goto L4eb
        L4d8:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r22)
            goto L4eb
        L4dd:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r28)
            goto L4eb
        L4e2:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r27)
            goto L4eb
        L4e7:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r25)
        L4eb:
            if (r2 != 0) goto L4f3
            java.lang.String r0 = "Unknown VVC level string: "
            C3.C0993k.g(r0, r1)
            return r19
        L4f3:
            android.util.Pair r1 = new android.util.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.<init>(r0, r2)
            return r1
        L4fd:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unknown VVC profile IDC: "
            r0.<init>(r1)
            r1 = r10[r15]
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.g(r0)
            return r19
        L511:
            C3.C0993k.g(r2, r12)
            goto L975
        L516:
            int r0 = r10.length
            java.lang.String r1 = "Ignoring malformed VP9 codec string: "
            if (r0 >= r13) goto L51f
            C3.C0993k.g(r1, r12)
            return r19
        L51f:
            r0 = r10[r15]     // Catch: java.lang.NumberFormatException -> L5af
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L5af
            r3 = r10[r29]     // Catch: java.lang.NumberFormatException -> L5af
            int r1 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L5af
            if (r0 == 0) goto L53f
            if (r0 == r15) goto L53d
            r3 = r29
            if (r0 == r3) goto L53a
            if (r0 == r13) goto L538
            r3 = -1
        L536:
            r4 = -1
            goto L541
        L538:
            r3 = r11
            goto L536
        L53a:
            r3 = r17
            goto L536
        L53d:
            r3 = 2
            goto L536
        L53f:
            r3 = r15
            goto L536
        L541:
            if (r3 != r4) goto L549
            java.lang.String r1 = "Unknown VP9 profile: "
            A3.f.f(r0, r1)
            return r19
        L549:
            r0 = 10
            if (r1 == r0) goto L597
            r0 = 11
            if (r1 == r0) goto L594
            if (r1 == r2) goto L591
            r0 = 21
            if (r1 == r0) goto L58f
            if (r1 == r9) goto L58c
            r0 = 31
            if (r1 == r0) goto L589
            r0 = 40
            if (r1 == r0) goto L586
            r0 = 41
            if (r1 == r0) goto L583
            r0 = 50
            if (r1 == r0) goto L580
            r0 = 51
            if (r1 == r0) goto L57d
            switch(r1) {
                case 60: goto L57a;
                case 61: goto L577;
                case 62: goto L573;
                default: goto L570;
            }
        L570:
            r4 = -1
            r8 = -1
            goto L599
        L573:
            r8 = r33
        L575:
            r4 = -1
            goto L599
        L577:
            r8 = r22
            goto L575
        L57a:
            r8 = r21
            goto L575
        L57d:
            r8 = r23
            goto L575
        L580:
            r8 = r27
            goto L575
        L583:
            r8 = r24
            goto L575
        L586:
            r8 = r25
            goto L575
        L589:
            r8 = r26
            goto L575
        L58c:
            r8 = r18
            goto L575
        L58f:
            r8 = r11
            goto L575
        L591:
            r8 = r17
            goto L575
        L594:
            r4 = -1
            r8 = 2
            goto L599
        L597:
            r8 = r15
            goto L575
        L599:
            if (r8 != r4) goto L5a1
            java.lang.String r0 = "Unknown VP9 level: "
            A3.f.f(r1, r0)
            return r19
        L5a1:
            android.util.Pair r0 = new android.util.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            r0.<init>(r1, r2)
            return r0
        L5af:
            C3.C0993k.g(r1, r12)
            goto L975
        L5b4:
            android.util.Pair r0 = new android.util.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r15)
            r0.<init>(r1, r1)
            int r1 = r10.length
            java.lang.String r2 = "Ignoring malformed H263 codec string: "
            if (r1 >= r13) goto L5c6
            C3.C0993k.g(r2, r12)
            return r0
        L5c6:
            r1 = r10[r15]     // Catch: java.lang.NumberFormatException -> L5e2
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L5e2
            r29 = 2
            r3 = r10[r29]     // Catch: java.lang.NumberFormatException -> L5e2
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L5e2
            android.util.Pair r4 = new android.util.Pair     // Catch: java.lang.NumberFormatException -> L5e2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.NumberFormatException -> L5e2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.NumberFormatException -> L5e2
            r4.<init>(r1, r3)     // Catch: java.lang.NumberFormatException -> L5e2
            return r4
        L5e2:
            C3.C0993k.g(r2, r12)
            return r0
        L5e6:
            int r0 = r10.length
            java.lang.String r1 = "Ignoring malformed MP4A codec string: "
            if (r0 == r13) goto L5ef
            C3.C0993k.g(r1, r12)
            return r19
        L5ef:
            r0 = r10[r15]     // Catch: java.lang.NumberFormatException -> L64a
            r3 = r18
            int r0 = java.lang.Integer.parseInt(r0, r3)     // Catch: java.lang.NumberFormatException -> L64a
            java.lang.String r0 = p509z3.A.e(r0)     // Catch: java.lang.NumberFormatException -> L64a
            java.lang.String r3 = "audio/mp4a-latm"
            boolean r0 = r3.equals(r0)     // Catch: java.lang.NumberFormatException -> L64a
            if (r0 == 0) goto L975
            r29 = 2
            r0 = r10[r29]     // Catch: java.lang.NumberFormatException -> L64a
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L64a
            r3 = 17
            if (r0 == r3) goto L638
            if (r0 == r2) goto L636
            r2 = 23
            if (r0 == r2) goto L636
            r2 = 29
            if (r0 == r2) goto L636
            r2 = 39
            if (r0 == r2) goto L636
            r2 = 42
            if (r0 == r2) goto L636
            switch(r0) {
                case 1: goto L634;
                case 2: goto L631;
                case 3: goto L62f;
                case 4: goto L62c;
                case 5: goto L629;
                case 6: goto L627;
                default: goto L624;
            }     // Catch: java.lang.NumberFormatException -> L64a
        L624:
            r4 = -1
            r14 = -1
            goto L63a
        L627:
            r4 = -1
            goto L63a
        L629:
            r4 = -1
            r14 = 5
            goto L63a
        L62c:
            r14 = r17
            goto L627
        L62f:
            r14 = r13
            goto L627
        L631:
            r4 = -1
            r14 = 2
            goto L63a
        L634:
            r14 = r15
            goto L627
        L636:
            r14 = r2
            goto L627
        L638:
            r14 = r3
            goto L627
        L63a:
            if (r14 == r4) goto L975
            android.util.Pair r0 = new android.util.Pair     // Catch: java.lang.NumberFormatException -> L64a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r14)     // Catch: java.lang.NumberFormatException -> L64a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r16)     // Catch: java.lang.NumberFormatException -> L64a
            r0.<init>(r2, r3)     // Catch: java.lang.NumberFormatException -> L64a
            return r0
        L64a:
            C3.C0993k.g(r1, r12)
            goto L975
        L64f:
            int r0 = r10.length
            r1 = r17
            if (r0 >= r1) goto L65a
            java.lang.String r0 = "Ignoring malformed IAMF codec string: "
            C3.C0993k.g(r0, r12)
            return r19
        L65a:
            r0 = r10[r15]     // Catch: java.lang.NumberFormatException -> L6d4
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L6d4
            r18 = 16
            int r0 = r0 + 16
            int r0 = r15 << r0
            r1 = r10[r13]
            r1.getClass()
            int r2 = r1.hashCode()
            switch(r2) {
                case 2464863: goto L699;
                case 3114792: goto L68d;
                case 3238865: goto L681;
                case 3356560: goto L675;
                default: goto L672;
            }
        L672:
            r20 = -1
            goto L6a4
        L675:
            java.lang.String r2 = "mp4a"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L67e
            goto L672
        L67e:
            r20 = r13
            goto L6a4
        L681:
            java.lang.String r2 = "ipcm"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L68a
            goto L672
        L68a:
            r20 = 2
            goto L6a4
        L68d:
            java.lang.String r2 = "fLaC"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L696
            goto L672
        L696:
            r20 = r15
            goto L6a4
        L699:
            java.lang.String r2 = "Opus"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L6a2
            goto L672
        L6a2:
            r20 = r16
        L6a4:
            switch(r20) {
                case 0: goto L6c1;
                case 1: goto L6bf;
                case 2: goto L6bd;
                case 3: goto L6bb;
                default: goto L6a7;
            }
        L6a7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Ignoring unknown codec identifier for IAMF auxiliary profile: "
            r0.<init>(r1)
            r1 = r10[r13]
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.g(r0)
            return r19
        L6bb:
            r9 = 2
            goto L6c2
        L6bd:
            r9 = r11
            goto L6c2
        L6bf:
            r9 = 4
            goto L6c2
        L6c1:
            r9 = r15
        L6c2:
            android.util.Pair r1 = new android.util.Pair
            r2 = 16777216(0x1000000, float:2.3509887E-38)
            r0 = r0 | r2
            r0 = r0 | r9
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r16)
            r1.<init>(r0, r2)
            return r1
        L6d4:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Ignoring malformed primary profile in IAMF codec string: "
            r1.<init>(r2)
            r2 = r10[r15]
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            C3.C1005x.h(r1, r0)
            goto L975
        L6ea:
            android.util.Pair r0 = c(r12, r10, r0)
            return r0
        L6ef:
            int r0 = r10.length
            java.lang.String r1 = "Ignoring malformed AVC codec string: "
            r3 = 2
            if (r0 >= r3) goto L6f9
            C3.C0993k.g(r1, r12)
            return r19
        L6f9:
            r0 = r10[r15]     // Catch: java.lang.NumberFormatException -> L7cb
            int r0 = r0.length()     // Catch: java.lang.NumberFormatException -> L7cb
            if (r0 != r14) goto L71b
            r0 = r10[r15]     // Catch: java.lang.NumberFormatException -> L7cb
            r2 = r16
            java.lang.String r0 = r0.substring(r2, r3)     // Catch: java.lang.NumberFormatException -> L7cb
            r3 = 16
            int r0 = java.lang.Integer.parseInt(r0, r3)     // Catch: java.lang.NumberFormatException -> L7cb
            r2 = r10[r15]     // Catch: java.lang.NumberFormatException -> L7cb
            r4 = 4
            java.lang.String r2 = r2.substring(r4)     // Catch: java.lang.NumberFormatException -> L7cb
            int r1 = java.lang.Integer.parseInt(r2, r3)     // Catch: java.lang.NumberFormatException -> L7cb
            goto L72e
        L71b:
            r3 = 16
            int r0 = r10.length     // Catch: java.lang.NumberFormatException -> L7cb
            if (r0 < r13) goto L7bb
            r0 = r10[r15]     // Catch: java.lang.NumberFormatException -> L7cb
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L7cb
            r29 = 2
            r2 = r10[r29]     // Catch: java.lang.NumberFormatException -> L7cb
            int r1 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> L7cb
        L72e:
            r2 = 66
            if (r0 == r2) goto L75b
            r2 = 77
            if (r0 == r2) goto L759
            r2 = 88
            if (r0 == r2) goto L757
            r2 = 100
            if (r0 == r2) goto L755
            r2 = 110(0x6e, float:1.54E-43)
            if (r0 == r2) goto L753
            r2 = 122(0x7a, float:1.71E-43)
            if (r0 == r2) goto L750
            r2 = 244(0xf4, float:3.42E-43)
            if (r0 == r2) goto L74d
            r2 = -1
        L74b:
            r4 = -1
            goto L75d
        L74d:
            r2 = r25
            goto L74b
        L750:
            r2 = r26
            goto L74b
        L753:
            r2 = r3
            goto L74b
        L755:
            r2 = r11
            goto L74b
        L757:
            r2 = 4
            goto L74b
        L759:
            r2 = 2
            goto L74b
        L75b:
            r2 = r15
            goto L74b
        L75d:
            if (r2 != r4) goto L765
            java.lang.String r1 = "Unknown AVC profile: "
            A3.f.f(r0, r1)
            return r19
        L765:
            switch(r1) {
                case 10: goto L7a3;
                case 11: goto L7a0;
                case 12: goto L79e;
                case 13: goto L79c;
                default: goto L768;
            }
        L768:
            switch(r1) {
                case 20: goto L799;
                case 21: goto L796;
                case 22: goto L793;
                default: goto L76b;
            }
        L76b:
            switch(r1) {
                case 30: goto L790;
                case 31: goto L78d;
                case 32: goto L78a;
                default: goto L76e;
            }
        L76e:
            switch(r1) {
                case 40: goto L787;
                case 41: goto L784;
                case 42: goto L781;
                default: goto L771;
            }
        L771:
            switch(r1) {
                case 50: goto L77e;
                case 51: goto L77b;
                case 52: goto L777;
                default: goto L774;
            }
        L774:
            r4 = -1
            r8 = -1
            goto L7a5
        L777:
            r8 = r31
        L779:
            r4 = -1
            goto L7a5
        L77b:
            r8 = r32
            goto L779
        L77e:
            r8 = r30
            goto L779
        L781:
            r8 = r33
            goto L779
        L784:
            r8 = r22
            goto L779
        L787:
            r8 = r21
            goto L779
        L78a:
            r8 = r28
            goto L779
        L78d:
            r8 = r23
            goto L779
        L790:
            r8 = r27
            goto L779
        L793:
            r8 = r24
            goto L779
        L796:
            r8 = r25
            goto L779
        L799:
            r8 = r26
            goto L779
        L79c:
            r8 = r3
            goto L779
        L79e:
            r8 = r11
            goto L779
        L7a0:
            r4 = -1
            r8 = 4
            goto L7a5
        L7a3:
            r8 = r15
            goto L779
        L7a5:
            if (r8 != r4) goto L7ad
            java.lang.String r0 = "Unknown AVC level: "
            A3.f.f(r1, r0)
            return r19
        L7ad:
            android.util.Pair r0 = new android.util.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            r0.<init>(r1, r2)
            return r0
        L7bb:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L7cb
            r0.<init>(r1)     // Catch: java.lang.NumberFormatException -> L7cb
            r0.append(r12)     // Catch: java.lang.NumberFormatException -> L7cb
            java.lang.String r0 = r0.toString()     // Catch: java.lang.NumberFormatException -> L7cb
            C3.C1005x.g(r0)     // Catch: java.lang.NumberFormatException -> L7cb
            return r19
        L7cb:
            C3.C0993k.g(r1, r12)
            goto L975
        L7d0:
            r3 = r18
            int r1 = r10.length
            java.lang.String r2 = "Ignoring malformed AV1 codec string: "
            r9 = 4
            if (r1 >= r9) goto L7dc
            C3.C0993k.g(r2, r12)
            return r19
        L7dc:
            r1 = r10[r15]     // Catch: java.lang.NumberFormatException -> L87e
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L87e
            r9 = 2
            r3 = r10[r9]     // Catch: java.lang.NumberFormatException -> L87e
            r4 = 0
            java.lang.String r3 = r3.substring(r4, r9)     // Catch: java.lang.NumberFormatException -> L87e
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L87e
            r4 = r10[r13]     // Catch: java.lang.NumberFormatException -> L87e
            int r2 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.NumberFormatException -> L87e
            if (r1 == 0) goto L7fc
            java.lang.String r0 = "Unknown AV1 profile: "
            A3.f.f(r1, r0)
            return r19
        L7fc:
            if (r2 == r11) goto L808
            r1 = 10
            if (r2 == r1) goto L808
            java.lang.String r0 = "Unknown AV1 bit depth: "
            A3.f.f(r2, r0)
            return r19
        L808:
            if (r2 != r11) goto L80c
            r0 = r15
            goto L81d
        L80c:
            if (r0 == 0) goto L81c
            byte[] r1 = r0.f86780d
            if (r1 != 0) goto L819
            int r0 = r0.f86779c
            r1 = 7
            if (r0 == r1) goto L819
            if (r0 != r14) goto L81c
        L819:
            r0 = r22
            goto L81d
        L81c:
            r0 = 2
        L81d:
            switch(r3) {
                case 0: goto L866;
                case 1: goto L863;
                case 2: goto L860;
                case 3: goto L85e;
                case 4: goto L85a;
                case 5: goto L857;
                case 6: goto L854;
                case 7: goto L851;
                case 8: goto L84e;
                case 9: goto L84b;
                case 10: goto L848;
                case 11: goto L845;
                case 12: goto L842;
                case 13: goto L83f;
                case 14: goto L83c;
                case 15: goto L839;
                case 16: goto L836;
                case 17: goto L834;
                case 18: goto L831;
                case 19: goto L82f;
                case 20: goto L82b;
                case 21: goto L826;
                case 22: goto L829;
                case 23: goto L824;
                default: goto L820;
            }
        L820:
            r4 = -1
            r8 = -1
            goto L868
        L824:
            r8 = 8388608(0x800000, float:1.1754944E-38)
        L826:
            r4 = -1
            goto L868
        L829:
            r8 = r5
            goto L826
        L82b:
            r4 = -1
            r8 = 1048576(0x100000, float:1.469368E-39)
            goto L868
        L82f:
            r8 = r7
            goto L826
        L831:
            r8 = r34
            goto L826
        L834:
            r8 = r6
            goto L826
        L836:
            r8 = r31
            goto L826
        L839:
            r8 = r32
            goto L826
        L83c:
            r8 = r30
            goto L826
        L83f:
            r8 = r33
            goto L826
        L842:
            r8 = r22
            goto L826
        L845:
            r8 = r21
            goto L826
        L848:
            r8 = r28
            goto L826
        L84b:
            r8 = r23
            goto L826
        L84e:
            r8 = r27
            goto L826
        L851:
            r8 = r24
            goto L826
        L854:
            r8 = r25
            goto L826
        L857:
            r8 = r26
            goto L826
        L85a:
            r4 = -1
            r8 = 16
            goto L868
        L85e:
            r8 = r11
            goto L826
        L860:
            r4 = -1
            r8 = 4
            goto L868
        L863:
            r4 = -1
            r8 = 2
            goto L868
        L866:
            r8 = r15
            goto L826
        L868:
            if (r8 != r4) goto L870
            java.lang.String r0 = "Unknown AV1 level: "
            A3.f.f(r3, r0)
            return r19
        L870:
            android.util.Pair r1 = new android.util.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            r1.<init>(r0, r2)
            return r1
        L87e:
            C3.C0993k.g(r2, r12)
            goto L975
        L883:
            int r0 = r10.length
            java.lang.String r1 = "Ignoring malformed APV codec string: "
            r4 = 4
            if (r0 >= r4) goto L88d
            C3.C0993k.g(r1, r12)
            return r19
        L88d:
            r0 = r10[r15]     // Catch: java.lang.NumberFormatException -> L8cf
            java.lang.String r0 = r0.substring(r4)     // Catch: java.lang.NumberFormatException -> L8cf
            java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L8cf
            r29 = 2
            r0 = r10[r29]     // Catch: java.lang.NumberFormatException -> L8cf
            java.lang.String r0 = r0.substring(r4)     // Catch: java.lang.NumberFormatException -> L8cf
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L8cf
            r2 = r10[r13]     // Catch: java.lang.NumberFormatException -> L8cf
            java.lang.String r2 = r2.substring(r4)     // Catch: java.lang.NumberFormatException -> L8cf
            int r1 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> L8cf
            int r2 = r0 / 30
            r29 = 2
            int r2 = r2 * 2
            int r0 = r0 % r9
            if (r0 != 0) goto L8b9
            r20 = -1
            int r2 = r2 + (-1)
        L8b9:
            int r2 = r2 - r15
            int r0 = r27 << r2
            int r1 = r15 << r1
            r0 = r0 | r1
            android.util.Pair r1 = new android.util.Pair
            r16 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r16)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.<init>(r2, r0)
            return r1
        L8cf:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            r2.append(r12)
            java.lang.String r1 = r2.toString()
            C3.C1005x.h(r1, r0)
            goto L975
        L8e1:
            int r0 = r10.length
            java.lang.String r1 = "Ignoring malformed AC-4 codec string: "
            r4 = 4
            if (r0 == r4) goto L8eb
            C3.C0993k.g(r1, r12)
            return r19
        L8eb:
            r0 = r10[r15]     // Catch: java.lang.NumberFormatException -> L972
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L972
            r3 = 2
            r2 = r10[r3]     // Catch: java.lang.NumberFormatException -> L972
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> L972
            r4 = r10[r13]     // Catch: java.lang.NumberFormatException -> L972
            int r1 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.NumberFormatException -> L972
            if (r0 == 0) goto L91b
            if (r0 == r15) goto L911
            if (r0 == r3) goto L905
            goto L920
        L905:
            if (r2 != r15) goto L90b
            r4 = 1026(0x402, float:1.438E-42)
        L909:
            r3 = -1
            goto L922
        L90b:
            if (r2 != r3) goto L920
            r3 = 1028(0x404, float:1.44E-42)
        L90f:
            r4 = r3
            goto L909
        L911:
            if (r2 != 0) goto L916
            r3 = 513(0x201, float:7.19E-43)
            goto L90f
        L916:
            if (r2 != r15) goto L920
            r3 = 514(0x202, float:7.2E-43)
            goto L90f
        L91b:
            if (r2 != 0) goto L920
            r3 = 257(0x101, float:3.6E-43)
            goto L90f
        L920:
            r3 = -1
            r4 = -1
        L922:
            if (r4 != r3) goto L93e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Unknown AC-4 profile: "
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r0 = "."
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = r1.toString()
            C3.C1005x.g(r0)
            return r19
        L93e:
            if (r1 == 0) goto L95a
            if (r1 == r15) goto L957
            r3 = 2
            if (r1 == r3) goto L954
            if (r1 == r13) goto L951
            r9 = 4
            if (r1 == r9) goto L94d
            r3 = -1
            r8 = -1
            goto L95c
        L94d:
            r3 = -1
            r8 = 16
            goto L95c
        L951:
            r8 = r11
        L952:
            r3 = -1
            goto L95c
        L954:
            r9 = 4
            r8 = r9
            goto L952
        L957:
            r3 = 2
            r8 = r3
            goto L952
        L95a:
            r8 = r15
            goto L952
        L95c:
            if (r8 != r3) goto L964
            java.lang.String r0 = "Unknown AC-4 level: "
            A3.f.f(r1, r0)
            return r19
        L964:
            android.util.Pair r0 = new android.util.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            r0.<init>(r1, r2)
            return r0
        L972:
            C3.C0993k.g(r1, r12)
        L975:
            return r19
    }

    public static android.util.Pair<java.lang.Integer, java.lang.Integer> c(java.lang.String r11, java.lang.String[] r12, p509z3.C7049l r13) {
            r0 = 16
            r1 = 8
            r2 = 3
            r3 = 6
            r4 = 2
            r5 = 1
            int r6 = r12.length
            java.lang.String r7 = "Ignoring malformed HEVC codec string: "
            r8 = 0
            r9 = 4
            if (r6 >= r9) goto L13
            C3.C0993k.g(r7, r11)
            return r8
        L13:
            r6 = r12[r5]
            java.util.regex.Pattern r10 = C3.C0994l.f1777c
            java.util.regex.Matcher r6 = r10.matcher(r6)
            boolean r10 = r6.matches()
            if (r10 != 0) goto L25
            C3.C0993k.g(r7, r11)
            return r8
        L25:
            java.lang.String r11 = r6.group(r5)
            java.lang.String r6 = "1"
            boolean r6 = r6.equals(r11)
            r7 = 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L35
            r11 = r5
            goto L50
        L35:
            java.lang.String r6 = "2"
            boolean r6 = r6.equals(r11)
            if (r6 == 0) goto L47
            if (r13 == 0) goto L45
            int r11 = r13.f86779c
            if (r11 != r3) goto L45
            r11 = r7
            goto L50
        L45:
            r11 = r4
            goto L50
        L47:
            java.lang.String r13 = "6"
            boolean r13 = r13.equals(r11)
            if (r13 == 0) goto L27b
            r11 = r3
        L50:
            r12 = r12[r2]
            if (r12 != 0) goto L57
        L54:
            r13 = r8
            goto L269
        L57:
            r13 = -1
            int r6 = r12.hashCode()
            switch(r6) {
                case 70821: goto L1a5;
                case 70914: goto L199;
                case 70917: goto L18d;
                case 71007: goto L183;
                case 71010: goto L177;
                case 74665: goto L16b;
                case 74758: goto L15f;
                case 74761: goto L153;
                case 74851: goto L146;
                case 74854: goto L138;
                case 2193639: goto L12a;
                case 2193642: goto L11c;
                case 2193732: goto L10e;
                case 2193735: goto L100;
                case 2193738: goto Lf2;
                case 2193825: goto Le4;
                case 2193828: goto Ld7;
                case 2193831: goto Lca;
                case 2312803: goto Lbd;
                case 2312806: goto Lb0;
                case 2312896: goto La3;
                case 2312899: goto L96;
                case 2312902: goto L89;
                case 2312989: goto L7c;
                case 2312992: goto L6f;
                case 2312995: goto L62;
                default: goto L5f;
            }
        L5f:
            r2 = r13
            goto L1b0
        L62:
            java.lang.String r2 = "L186"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L6b
            goto L5f
        L6b:
            r2 = 25
            goto L1b0
        L6f:
            java.lang.String r2 = "L183"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L78
            goto L5f
        L78:
            r2 = 24
            goto L1b0
        L7c:
            java.lang.String r2 = "L180"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L85
            goto L5f
        L85:
            r2 = 23
            goto L1b0
        L89:
            java.lang.String r2 = "L156"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L92
            goto L5f
        L92:
            r2 = 22
            goto L1b0
        L96:
            java.lang.String r2 = "L153"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L9f
            goto L5f
        L9f:
            r2 = 21
            goto L1b0
        La3:
            java.lang.String r2 = "L150"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto Lac
            goto L5f
        Lac:
            r2 = 20
            goto L1b0
        Lb0:
            java.lang.String r2 = "L123"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto Lb9
            goto L5f
        Lb9:
            r2 = 19
            goto L1b0
        Lbd:
            java.lang.String r2 = "L120"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto Lc6
            goto L5f
        Lc6:
            r2 = 18
            goto L1b0
        Lca:
            java.lang.String r2 = "H186"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto Ld3
            goto L5f
        Ld3:
            r2 = 17
            goto L1b0
        Ld7:
            java.lang.String r2 = "H183"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto Le1
            goto L5f
        Le1:
            r2 = r0
            goto L1b0
        Le4:
            java.lang.String r2 = "H180"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto Lee
            goto L5f
        Lee:
            r2 = 15
            goto L1b0
        Lf2:
            java.lang.String r2 = "H156"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto Lfc
            goto L5f
        Lfc:
            r2 = 14
            goto L1b0
        L100:
            java.lang.String r2 = "H153"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L10a
            goto L5f
        L10a:
            r2 = 13
            goto L1b0
        L10e:
            java.lang.String r2 = "H150"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L118
            goto L5f
        L118:
            r2 = 12
            goto L1b0
        L11c:
            java.lang.String r2 = "H123"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L126
            goto L5f
        L126:
            r2 = 11
            goto L1b0
        L12a:
            java.lang.String r2 = "H120"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L134
            goto L5f
        L134:
            r2 = 10
            goto L1b0
        L138:
            java.lang.String r2 = "L93"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L142
            goto L5f
        L142:
            r2 = 9
            goto L1b0
        L146:
            java.lang.String r2 = "L90"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L150
            goto L5f
        L150:
            r2 = r1
            goto L1b0
        L153:
            java.lang.String r2 = "L63"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L15d
            goto L5f
        L15d:
            r2 = 7
            goto L1b0
        L15f:
            java.lang.String r2 = "L60"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L169
            goto L5f
        L169:
            r2 = r3
            goto L1b0
        L16b:
            java.lang.String r2 = "L30"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L175
            goto L5f
        L175:
            r2 = 5
            goto L1b0
        L177:
            java.lang.String r2 = "H93"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L181
            goto L5f
        L181:
            r2 = r9
            goto L1b0
        L183:
            java.lang.String r3 = "H90"
            boolean r3 = r12.equals(r3)
            if (r3 != 0) goto L1b0
            goto L5f
        L18d:
            java.lang.String r2 = "H63"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L197
            goto L5f
        L197:
            r2 = r4
            goto L1b0
        L199:
            java.lang.String r2 = "H60"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L1a3
            goto L5f
        L1a3:
            r2 = r5
            goto L1b0
        L1a5:
            java.lang.String r2 = "H30"
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L1af
            goto L5f
        L1af:
            r2 = 0
        L1b0:
            switch(r2) {
                case 0: goto L265;
                case 1: goto L260;
                case 2: goto L259;
                case 3: goto L252;
                case 4: goto L24b;
                case 5: goto L246;
                case 6: goto L241;
                case 7: goto L23c;
                case 8: goto L235;
                case 9: goto L22e;
                case 10: goto L227;
                case 11: goto L220;
                case 12: goto L218;
                case 13: goto L211;
                case 14: goto L20a;
                case 15: goto L203;
                case 16: goto L1fb;
                case 17: goto L1f3;
                case 18: goto L1eb;
                case 19: goto L1e5;
                case 20: goto L1dd;
                case 21: goto L1d5;
                case 22: goto L1cd;
                case 23: goto L1c5;
                case 24: goto L1bd;
                case 25: goto L1b5;
                default: goto L1b3;
            }
        L1b3:
            goto L54
        L1b5:
            r13 = 16777216(0x1000000, float:2.3509887E-38)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L1bd:
            r13 = 4194304(0x400000, float:5.877472E-39)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L1c5:
            r13 = 1048576(0x100000, float:1.469368E-39)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L1cd:
            r13 = 262144(0x40000, float:3.67342E-40)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L1d5:
            r13 = 65536(0x10000, float:9.1835E-41)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L1dd:
            r13 = 16384(0x4000, float:2.2959E-41)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L1e5:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r7)
            goto L269
        L1eb:
            r13 = 1024(0x400, float:1.435E-42)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L1f3:
            r13 = 33554432(0x2000000, float:9.403955E-38)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L1fb:
            r13 = 8388608(0x800000, float:1.1754944E-38)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L203:
            r13 = 2097152(0x200000, float:2.938736E-39)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L20a:
            r13 = 524288(0x80000, float:7.34684E-40)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L211:
            r13 = 131072(0x20000, float:1.83671E-40)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L218:
            r13 = 32768(0x8000, float:4.5918E-41)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L220:
            r13 = 8192(0x2000, float:1.148E-41)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L227:
            r13 = 2048(0x800, float:2.87E-42)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L22e:
            r13 = 256(0x100, float:3.59E-43)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L235:
            r13 = 64
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L23c:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r0)
            goto L269
        L241:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r9)
            goto L269
        L246:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r5)
            goto L269
        L24b:
            r13 = 512(0x200, float:7.17E-43)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L252:
            r13 = 128(0x80, float:1.8E-43)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L259:
            r13 = 32
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L269
        L260:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r1)
            goto L269
        L265:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r4)
        L269:
            if (r13 != 0) goto L271
            java.lang.String r11 = "Unknown HEVC level string: "
            C3.C0993k.g(r11, r12)
            return r8
        L271:
            android.util.Pair r12 = new android.util.Pair
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r12.<init>(r11, r13)
            return r12
        L27b:
            java.lang.String r12 = "Unknown HEVC profile string: "
            C3.C0993k.g(r12, r11)
            return r8
    }
}
