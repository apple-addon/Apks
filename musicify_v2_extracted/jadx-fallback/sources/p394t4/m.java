package p394t4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f76031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f76032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z3.M.a f76033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f76034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f76035e;

    public m(boolean r8, java.lang.String r9, int r10, byte[] r11, int r12, int r13, byte[] r14) {
            r7 = this;
            r0 = 2
            r7.<init>()
            r1 = 0
            r2 = 1
            if (r10 != 0) goto La
            r3 = r2
            goto Lb
        La:
            r3 = r1
        Lb:
            if (r14 != 0) goto Lf
            r4 = r2
            goto L10
        Lf:
            r4 = r1
        L10:
            r3 = r3 ^ r4
            F3.m.n(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "TrackEncryptionBox() isEncrypted: "
            r3.<init>(r4)
            r3.append(r8)
            java.lang.String r4 = " schemeType: "
            r3.append(r4)
            r3.append(r9)
            java.lang.String r4 = " perSampleIvSize: "
            r3.append(r4)
            r3.append(r10)
            java.lang.String r4 = " keyIdSize: "
            r3.append(r4)
            int r4 = r11.length
            java.lang.String r5 = " defaultEncryptedBlocks: "
            java.lang.String r6 = " defaultClearBlocks: "
            I3.C1283d.f(r3, r4, r5, r12, r6)
            r3.append(r13)
            java.lang.String r4 = " defaultInitializationVector: "
            r3.append(r4)
            if (r14 == 0) goto L4a
            java.lang.String r4 = C3.d0.c0(r14)
            goto L4c
        L4a:
            java.lang.String r4 = "-1"
        L4c:
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            C3.C1005x.b(r3)
            r7.f76031a = r8
            r7.f76032b = r9
            r7.f76034d = r10
            r7.f76035e = r14
            Z3.M$a r8 = new Z3.M$a
            if (r9 != 0) goto L64
        L62:
            r0 = r2
            goto Lb2
        L64:
            r10 = -1
            int r14 = r9.hashCode()
            switch(r14) {
                case 3046605: goto L8f;
                case 3046671: goto L84;
                case 3049879: goto L79;
                case 3049895: goto L6e;
                default: goto L6c;
            }
        L6c:
            r1 = r10
            goto L98
        L6e:
            java.lang.String r14 = "cens"
            boolean r14 = r9.equals(r14)
            if (r14 != 0) goto L77
            goto L6c
        L77:
            r1 = 3
            goto L98
        L79:
            java.lang.String r14 = "cenc"
            boolean r14 = r9.equals(r14)
            if (r14 != 0) goto L82
            goto L6c
        L82:
            r1 = r0
            goto L98
        L84:
            java.lang.String r14 = "cbcs"
            boolean r14 = r9.equals(r14)
            if (r14 != 0) goto L8d
            goto L6c
        L8d:
            r1 = r2
            goto L98
        L8f:
            java.lang.String r14 = "cbc1"
            boolean r14 = r9.equals(r14)
            if (r14 != 0) goto L98
            goto L6c
        L98:
            switch(r1) {
                case 0: goto Lb2;
                case 1: goto Lb2;
                case 2: goto L62;
                case 3: goto L62;
                default: goto L9b;
            }
        L9b:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r14 = "Unsupported protection scheme type '"
            r10.<init>(r14)
            r10.append(r9)
            java.lang.String r9 = "'. Assuming AES-CTR crypto mode."
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            C3.C1005x.g(r9)
            goto L62
        Lb2:
            r8.<init>(r0, r11, r12, r13)
            r7.f76033c = r8
            return
    }
}
