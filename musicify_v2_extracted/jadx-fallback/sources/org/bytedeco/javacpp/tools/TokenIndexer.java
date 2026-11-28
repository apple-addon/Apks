package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class TokenIndexer {
    org.bytedeco.javacpp.tools.Token[] array;
    int counter;
    int index;
    org.bytedeco.javacpp.tools.InfoMap infoMap;
    final boolean isCFile;
    boolean raw;

    public TokenIndexer(org.bytedeco.javacpp.tools.InfoMap r2, org.bytedeco.javacpp.tools.Token[] r3, boolean r4) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.raw = r0
            r1.index = r0
            r1.counter = r0
            r1.infoMap = r2
            r1.array = r3
            r1.isCFile = r4
            return
    }

    public org.bytedeco.javacpp.tools.Token[] expand(org.bytedeco.javacpp.tools.Token[] r25, int r26, java.util.HashSet<java.lang.String> r27) {
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            r3 = r27
            int r4 = r1.length
            if (r2 >= r4) goto L377
            org.bytedeco.javacpp.tools.InfoMap r4 = r0.infoMap
            r5 = r1[r2]
            java.lang.String r5 = r5.value
            boolean r4 = r4.containsKey(r5)
            if (r4 == 0) goto L377
            r4 = r1[r2]
            java.lang.String r4 = r4.value
            boolean r4 = r3.contains(r4)
            if (r4 != 0) goto L377
            r4 = r1[r2]
            java.lang.String r4 = r4.value
            r3.add(r4)
            org.bytedeco.javacpp.tools.InfoMap r4 = r0.infoMap
            r5 = r1[r2]
            java.lang.String r5 = r5.value
            java.util.List r4 = r4.get(r5)
            java.util.Iterator r4 = r4.iterator()
            r6 = 0
        L37:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L4b
            java.lang.Object r7 = r4.next()
            org.bytedeco.javacpp.tools.Info r7 = (org.bytedeco.javacpp.tools.Info) r7
            if (r7 == 0) goto L37
            java.lang.String r8 = r7.cppText
            if (r8 == 0) goto L37
            r6 = r7
            goto L37
        L4b:
            if (r6 == 0) goto L377
            java.lang.String r4 = r6.cppText
            if (r4 == 0) goto L377
            org.bytedeco.javacpp.tools.Tokenizer r7 = new org.bytedeco.javacpp.tools.Tokenizer     // Catch: java.io.IOException -> L370
            r8 = r1[r2]     // Catch: java.io.IOException -> L370
            java.io.File r9 = r8.file     // Catch: java.io.IOException -> L370
            int r8 = r8.lineNumber     // Catch: java.io.IOException -> L370
            r7.<init>(r4, r9, r8)     // Catch: java.io.IOException -> L370
            org.bytedeco.javacpp.tools.Token r4 = r7.nextToken()     // Catch: java.io.IOException -> L370
            r8 = 35
            java.lang.Character r8 = java.lang.Character.valueOf(r8)     // Catch: java.io.IOException -> L370
            java.lang.Object[] r8 = new java.lang.Object[]{r8}     // Catch: java.io.IOException -> L370
            boolean r4 = r4.match(r8)     // Catch: java.io.IOException -> L370
            if (r4 == 0) goto L377
            org.bytedeco.javacpp.tools.Token r4 = r7.nextToken()     // Catch: java.io.IOException -> L370
            org.bytedeco.javacpp.tools.Token r8 = org.bytedeco.javacpp.tools.Token.DEFINE     // Catch: java.io.IOException -> L370
            java.lang.Object[] r8 = new java.lang.Object[]{r8}     // Catch: java.io.IOException -> L370
            boolean r4 = r4.match(r8)     // Catch: java.io.IOException -> L370
            if (r4 == 0) goto L377
            org.bytedeco.javacpp.tools.Token r4 = r7.nextToken()     // Catch: java.io.IOException -> L370
            java.lang.String[] r8 = r6.cppNames     // Catch: java.io.IOException -> L370
            r9 = 0
            r8 = r8[r9]     // Catch: java.io.IOException -> L370
            java.lang.Object[] r8 = new java.lang.Object[]{r8}     // Catch: java.io.IOException -> L370
            boolean r4 = r4.match(r8)     // Catch: java.io.IOException -> L370
            if (r4 != 0) goto L95
            goto L377
        L95:
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.io.IOException -> L370
            r4.<init>()     // Catch: java.io.IOException -> L370
            r8 = r9
        L9b:
            if (r8 >= r2) goto La5
            r10 = r1[r8]     // Catch: java.io.IOException -> L370
            r4.add(r10)     // Catch: java.io.IOException -> L370
            int r8 = r8 + 1
            goto L9b
        La5:
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.io.IOException -> L370
            r8.<init>()     // Catch: java.io.IOException -> L370
            org.bytedeco.javacpp.tools.Token r10 = r7.nextToken()     // Catch: java.io.IOException -> L370
            java.lang.String[] r6 = r6.cppNames     // Catch: java.io.IOException -> L370
            r6 = r6[r9]     // Catch: java.io.IOException -> L370
            java.lang.String r11 = "__COUNTER__"
            boolean r6 = r6.equals(r11)     // Catch: java.io.IOException -> L370
            if (r6 == 0) goto Lc6
            int r6 = r0.counter     // Catch: java.io.IOException -> L370
            int r11 = r6 + 1
            r0.counter = r11     // Catch: java.io.IOException -> L370
            java.lang.String r6 = java.lang.Integer.toString(r6)     // Catch: java.io.IOException -> L370
            r10.value = r6     // Catch: java.io.IOException -> L370
        Lc6:
            r6 = r1[r2]     // Catch: java.io.IOException -> L370
            java.lang.String r6 = r6.value     // Catch: java.io.IOException -> L370
            r11 = 40
            java.lang.Character r12 = java.lang.Character.valueOf(r11)     // Catch: java.io.IOException -> L370
            java.lang.Object[] r12 = new java.lang.Object[]{r12}     // Catch: java.io.IOException -> L370
            boolean r12 = r10.match(r12)     // Catch: java.io.IOException -> L370
            if (r12 == 0) goto L25c
            org.bytedeco.javacpp.tools.Token r10 = r7.nextToken()     // Catch: java.io.IOException -> L370
            r12 = r9
        Ldf:
            boolean r15 = r10.isEmpty()     // Catch: java.io.IOException -> L370
            r16 = 41
            if (r15 != 0) goto L127
            r15 = 5
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)     // Catch: java.io.IOException -> L370
            java.lang.Object[] r15 = new java.lang.Object[]{r15}     // Catch: java.io.IOException -> L370
            boolean r15 = r10.match(r15)     // Catch: java.io.IOException -> L370
            if (r15 == 0) goto Lfc
            java.lang.String r10 = r10.value     // Catch: java.io.IOException -> L370
            r8.add(r10)     // Catch: java.io.IOException -> L370
            goto L122
        Lfc:
            java.lang.String r15 = "..."
            java.lang.Object[] r15 = new java.lang.Object[]{r15}     // Catch: java.io.IOException -> L370
            boolean r15 = r10.match(r15)     // Catch: java.io.IOException -> L370
            if (r15 == 0) goto L10f
            java.lang.String r10 = "__VA_ARGS__"
            r8.add(r10)     // Catch: java.io.IOException -> L370
            r12 = 1
            goto L122
        L10f:
            java.lang.Character r15 = java.lang.Character.valueOf(r16)     // Catch: java.io.IOException -> L370
            java.lang.Object[] r15 = new java.lang.Object[]{r15}     // Catch: java.io.IOException -> L370
            boolean r10 = r10.match(r15)     // Catch: java.io.IOException -> L370
            if (r10 == 0) goto L122
            org.bytedeco.javacpp.tools.Token r10 = r7.nextToken()     // Catch: java.io.IOException -> L370
            goto L127
        L122:
            org.bytedeco.javacpp.tools.Token r10 = r7.nextToken()     // Catch: java.io.IOException -> L370
            goto Ldf
        L127:
            int r15 = r2 + 1
            int r17 = r8.size()     // Catch: java.io.IOException -> L370
            if (r17 <= 0) goto L146
            int r5 = r1.length     // Catch: java.io.IOException -> L370
            if (r15 >= r5) goto L377
            r5 = r1[r15]     // Catch: java.io.IOException -> L370
            java.lang.Character r18 = java.lang.Character.valueOf(r11)     // Catch: java.io.IOException -> L370
            r19 = r11
            java.lang.Object[] r11 = new java.lang.Object[]{r18}     // Catch: java.io.IOException -> L370
            boolean r5 = r5.match(r11)     // Catch: java.io.IOException -> L370
            if (r5 != 0) goto L148
            goto L377
        L146:
            r19 = r11
        L148:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L370
            r5.<init>()     // Catch: java.io.IOException -> L370
            r5.append(r6)     // Catch: java.io.IOException -> L370
            r6 = r1[r15]     // Catch: java.io.IOException -> L370
            java.lang.String r6 = r6.spacing     // Catch: java.io.IOException -> L370
            r5.append(r6)     // Catch: java.io.IOException -> L370
            r6 = r1[r15]     // Catch: java.io.IOException -> L370
            r5.append(r6)     // Catch: java.io.IOException -> L370
            java.lang.String r5 = r5.toString()     // Catch: java.io.IOException -> L370
            int r6 = r8.size()     // Catch: java.io.IOException -> L370
            java.util.List[] r11 = new java.util.List[r6]     // Catch: java.io.IOException -> L370
            int r15 = r2 + 2
            r13 = r9
            r18 = r13
            r20 = 44
            r21 = 1
        L16f:
            int r14 = r1.length     // Catch: java.io.IOException -> L370
            if (r15 >= r14) goto L21a
            r14 = r1[r15]     // Catch: java.io.IOException -> L370
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L370
            r9.<init>()     // Catch: java.io.IOException -> L370
            r9.append(r5)     // Catch: java.io.IOException -> L370
            java.lang.String r5 = r14.spacing     // Catch: java.io.IOException -> L370
            r9.append(r5)     // Catch: java.io.IOException -> L370
            r9.append(r14)     // Catch: java.io.IOException -> L370
            java.lang.String r5 = r9.toString()     // Catch: java.io.IOException -> L370
            if (r18 != 0) goto L19a
            java.lang.Character r9 = java.lang.Character.valueOf(r16)     // Catch: java.io.IOException -> L370
            java.lang.Object[] r9 = new java.lang.Object[]{r9}     // Catch: java.io.IOException -> L370
            boolean r9 = r14.match(r9)     // Catch: java.io.IOException -> L370
            if (r9 == 0) goto L19a
            goto L21a
        L19a:
            if (r18 != 0) goto L1b5
            java.lang.Character r9 = java.lang.Character.valueOf(r20)     // Catch: java.io.IOException -> L370
            java.lang.Object[] r9 = new java.lang.Object[]{r9}     // Catch: java.io.IOException -> L370
            boolean r9 = r14.match(r9)     // Catch: java.io.IOException -> L370
            if (r9 == 0) goto L1b5
            if (r12 == 0) goto L1b0
            int r9 = r13 + 1
            if (r9 >= r6) goto L1b5
        L1b0:
            int r13 = r13 + 1
            r23 = r5
            goto L211
        L1b5:
            java.lang.Character r9 = java.lang.Character.valueOf(r19)     // Catch: java.io.IOException -> L370
            r22 = 91
            java.lang.Character r2 = java.lang.Character.valueOf(r22)     // Catch: java.io.IOException -> L370
            r22 = 123(0x7b, float:1.72E-43)
            r23 = r5
            java.lang.Character r5 = java.lang.Character.valueOf(r22)     // Catch: java.io.IOException -> L370
            java.lang.Object[] r2 = new java.lang.Object[]{r9, r2, r5}     // Catch: java.io.IOException -> L370
            boolean r2 = r14.match(r2)     // Catch: java.io.IOException -> L370
            if (r2 == 0) goto L1d4
            int r18 = r18 + 1
            goto L1ff
        L1d4:
            java.lang.Character r2 = java.lang.Character.valueOf(r16)     // Catch: java.io.IOException -> L370
            r5 = 93
            java.lang.Character r5 = java.lang.Character.valueOf(r5)     // Catch: java.io.IOException -> L370
            r9 = 125(0x7d, float:1.75E-43)
            java.lang.Character r9 = java.lang.Character.valueOf(r9)     // Catch: java.io.IOException -> L370
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r5, r9}     // Catch: java.io.IOException -> L370
            boolean r2 = r14.match(r2)     // Catch: java.io.IOException -> L370
            if (r2 == 0) goto L1f1
            int r18 = r18 + (-1)
            goto L1ff
        L1f1:
            java.lang.String r2 = "]]"
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.io.IOException -> L370
            boolean r2 = r14.match(r2)     // Catch: java.io.IOException -> L370
            if (r2 == 0) goto L1ff
            int r18 = r18 + (-2)
        L1ff:
            if (r13 >= r6) goto L211
            r2 = r11[r13]     // Catch: java.io.IOException -> L370
            if (r2 != 0) goto L20c
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.io.IOException -> L370
            r2.<init>()     // Catch: java.io.IOException -> L370
            r11[r13] = r2     // Catch: java.io.IOException -> L370
        L20c:
            r2 = r11[r13]     // Catch: java.io.IOException -> L370
            r2.add(r14)     // Catch: java.io.IOException -> L370
        L211:
            int r15 = r15 + 1
            r2 = r26
            r5 = r23
            r9 = 0
            goto L16f
        L21a:
            r2 = 0
        L21b:
            if (r2 >= r6) goto L259
            r9 = r11[r2]     // Catch: java.io.IOException -> L370
            if (r9 != 0) goto L22c
            r12 = 0
            org.bytedeco.javacpp.tools.Token[] r9 = new org.bytedeco.javacpp.tools.Token[r12]     // Catch: java.io.IOException -> L370
            java.util.List r9 = java.util.Arrays.asList(r9)     // Catch: java.io.IOException -> L370
            r11[r2] = r9     // Catch: java.io.IOException -> L370
        L22a:
            r12 = 0
            goto L256
        L22c:
            org.bytedeco.javacpp.tools.InfoMap r12 = r0.infoMap     // Catch: java.io.IOException -> L370
            r13 = 0
            java.lang.Object r9 = r9.get(r13)     // Catch: java.io.IOException -> L370
            org.bytedeco.javacpp.tools.Token r9 = (org.bytedeco.javacpp.tools.Token) r9     // Catch: java.io.IOException -> L370
            java.lang.String r9 = r9.value     // Catch: java.io.IOException -> L370
            boolean r9 = r12.containsKey(r9)     // Catch: java.io.IOException -> L370
            if (r9 == 0) goto L22a
            r9 = r11[r2]     // Catch: java.io.IOException -> L370
            int r12 = r9.size()     // Catch: java.io.IOException -> L370
            org.bytedeco.javacpp.tools.Token[] r12 = new org.bytedeco.javacpp.tools.Token[r12]     // Catch: java.io.IOException -> L370
            java.lang.Object[] r9 = r9.toArray(r12)     // Catch: java.io.IOException -> L370
            org.bytedeco.javacpp.tools.Token[] r9 = (org.bytedeco.javacpp.tools.Token[]) r9     // Catch: java.io.IOException -> L370
            r12 = 0
            org.bytedeco.javacpp.tools.Token[] r9 = r0.expand(r9, r12, r3)     // Catch: java.io.IOException -> L370
            java.util.List r9 = java.util.Arrays.asList(r9)     // Catch: java.io.IOException -> L370
            r11[r2] = r9     // Catch: java.io.IOException -> L370
        L256:
            int r2 = r2 + 1
            goto L21b
        L259:
            r12 = 0
            r6 = r5
            goto L264
        L25c:
            r12 = r9
            r20 = 44
            r21 = 1
            r15 = r26
            r11 = 0
        L264:
            int r2 = r4.size()     // Catch: java.io.IOException -> L370
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.infoMap     // Catch: java.io.IOException -> L370
            org.bytedeco.javacpp.tools.Info r0 = r0.getFirst(r6)     // Catch: java.io.IOException -> L370
        L26e:
            if (r0 == 0) goto L274
            boolean r3 = r0.skip     // Catch: java.io.IOException -> L370
            if (r3 != 0) goto L2d5
        L274:
            boolean r3 = r10.isEmpty()     // Catch: java.io.IOException -> L370
            if (r3 != 0) goto L2d5
            r3 = r12
        L27b:
            int r5 = r8.size()     // Catch: java.io.IOException -> L370
            if (r3 >= r5) goto L2c5
            java.lang.Object r5 = r8.get(r3)     // Catch: java.io.IOException -> L370
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.io.IOException -> L370
            java.lang.String r6 = r10.value     // Catch: java.io.IOException -> L370
            boolean r5 = r5.equals(r6)     // Catch: java.io.IOException -> L370
            if (r5 == 0) goto L2c2
            java.lang.String r5 = r10.spacing     // Catch: java.io.IOException -> L370
            r3 = r11[r3]     // Catch: java.io.IOException -> L370
            java.util.Iterator r3 = r3.iterator()     // Catch: java.io.IOException -> L370
        L297:
            boolean r6 = r3.hasNext()     // Catch: java.io.IOException -> L370
            if (r6 == 0) goto L2d0
            java.lang.Object r6 = r3.next()     // Catch: java.io.IOException -> L370
            org.bytedeco.javacpp.tools.Token r6 = (org.bytedeco.javacpp.tools.Token) r6     // Catch: java.io.IOException -> L370
            org.bytedeco.javacpp.tools.Token r9 = new org.bytedeco.javacpp.tools.Token     // Catch: java.io.IOException -> L370
            r9.<init>(r6)     // Catch: java.io.IOException -> L370
            if (r5 == 0) goto L2bd
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L370
            r6.<init>()     // Catch: java.io.IOException -> L370
            java.lang.String r10 = r9.spacing     // Catch: java.io.IOException -> L370
            r6.append(r10)     // Catch: java.io.IOException -> L370
            r6.append(r5)     // Catch: java.io.IOException -> L370
            java.lang.String r5 = r6.toString()     // Catch: java.io.IOException -> L370
            r9.spacing = r5     // Catch: java.io.IOException -> L370
        L2bd:
            r4.add(r9)     // Catch: java.io.IOException -> L370
            r5 = 0
            goto L297
        L2c2:
            int r3 = r3 + 1
            goto L27b
        L2c5:
            int r3 = r10.type     // Catch: java.io.IOException -> L370
            r5 = -1
            if (r3 != r5) goto L2cd
            r3 = 4
            r10.type = r3     // Catch: java.io.IOException -> L370
        L2cd:
            r4.add(r10)     // Catch: java.io.IOException -> L370
        L2d0:
            org.bytedeco.javacpp.tools.Token r10 = r7.nextToken()     // Catch: java.io.IOException -> L370
            goto L26e
        L2d5:
            r3 = r2
        L2d6:
            int r5 = r4.size()     // Catch: java.io.IOException -> L370
            if (r3 >= r5) goto L33e
            java.lang.Object r5 = r4.get(r3)     // Catch: java.io.IOException -> L370
            org.bytedeco.javacpp.tools.Token r5 = (org.bytedeco.javacpp.tools.Token) r5     // Catch: java.io.IOException -> L370
            java.lang.String r6 = "##"
            java.lang.Object[] r6 = new java.lang.Object[]{r6}     // Catch: java.io.IOException -> L370
            boolean r5 = r5.match(r6)     // Catch: java.io.IOException -> L370
            if (r5 == 0) goto L33b
            if (r3 <= 0) goto L338
            int r5 = r3 + 1
            int r6 = r4.size()     // Catch: java.io.IOException -> L370
            if (r5 >= r6) goto L338
            int r6 = r3 + (-1)
            java.lang.Object r7 = r4.get(r6)     // Catch: java.io.IOException -> L370
            org.bytedeco.javacpp.tools.Token r7 = (org.bytedeco.javacpp.tools.Token) r7     // Catch: java.io.IOException -> L370
            java.lang.Character r8 = java.lang.Character.valueOf(r20)     // Catch: java.io.IOException -> L370
            java.lang.Object[] r8 = new java.lang.Object[]{r8}     // Catch: java.io.IOException -> L370
            boolean r7 = r7.match(r8)     // Catch: java.io.IOException -> L370
            if (r7 != 0) goto L338
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L370
            r7.<init>()     // Catch: java.io.IOException -> L370
            java.lang.Object r6 = r4.get(r6)     // Catch: java.io.IOException -> L370
            org.bytedeco.javacpp.tools.Token r6 = (org.bytedeco.javacpp.tools.Token) r6     // Catch: java.io.IOException -> L370
            java.lang.String r8 = r6.value     // Catch: java.io.IOException -> L370
            r7.append(r8)     // Catch: java.io.IOException -> L370
            java.lang.Object r5 = r4.get(r5)     // Catch: java.io.IOException -> L370
            org.bytedeco.javacpp.tools.Token r5 = (org.bytedeco.javacpp.tools.Token) r5     // Catch: java.io.IOException -> L370
            java.lang.String r5 = r5.value     // Catch: java.io.IOException -> L370
            r7.append(r5)     // Catch: java.io.IOException -> L370
            java.lang.String r5 = r7.toString()     // Catch: java.io.IOException -> L370
            r6.value = r5     // Catch: java.io.IOException -> L370
            r4.remove(r3)     // Catch: java.io.IOException -> L370
            r4.remove(r3)     // Catch: java.io.IOException -> L370
            int r3 = r3 + (-1)
            goto L33b
        L338:
            r4.remove(r3)     // Catch: java.io.IOException -> L370
        L33b:
            int r3 = r3 + 1
            goto L2d6
        L33e:
            int r15 = r15 + 1
        L340:
            int r3 = r1.length     // Catch: java.io.IOException -> L370
            if (r15 >= r3) goto L34b
            r3 = r1[r15]     // Catch: java.io.IOException -> L370
            r4.add(r3)     // Catch: java.io.IOException -> L370
            int r15 = r15 + 1
            goto L340
        L34b:
            if (r0 == 0) goto L351
            boolean r0 = r0.skip     // Catch: java.io.IOException -> L370
            if (r0 != 0) goto L363
        L351:
            int r0 = r4.size()     // Catch: java.io.IOException -> L370
            if (r2 >= r0) goto L363
            java.lang.Object r0 = r4.get(r2)     // Catch: java.io.IOException -> L370
            org.bytedeco.javacpp.tools.Token r0 = (org.bytedeco.javacpp.tools.Token) r0     // Catch: java.io.IOException -> L370
            r1 = r1[r26]     // Catch: java.io.IOException -> L370
            java.lang.String r1 = r1.spacing     // Catch: java.io.IOException -> L370
            r0.spacing = r1     // Catch: java.io.IOException -> L370
        L363:
            int r0 = r4.size()     // Catch: java.io.IOException -> L370
            org.bytedeco.javacpp.tools.Token[] r0 = new org.bytedeco.javacpp.tools.Token[r0]     // Catch: java.io.IOException -> L370
            java.lang.Object[] r0 = r4.toArray(r0)     // Catch: java.io.IOException -> L370
            org.bytedeco.javacpp.tools.Token[] r0 = (org.bytedeco.javacpp.tools.Token[]) r0     // Catch: java.io.IOException -> L370
            return r0
        L370:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L377:
            return r1
    }

    public org.bytedeco.javacpp.tools.Token[] filter(org.bytedeco.javacpp.tools.Token[] r23, int r24) {
            r22 = this;
            r0 = r23
            r1 = r24
            int r2 = r1 + 1
            int r3 = r0.length
            if (r2 >= r3) goto L1f9
            r3 = r0[r1]
            r4 = 35
            java.lang.Character r5 = java.lang.Character.valueOf(r4)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            boolean r3 = r3.match(r5)
            if (r3 == 0) goto L1f9
            r2 = r0[r2]
            org.bytedeco.javacpp.tools.Token r3 = org.bytedeco.javacpp.tools.Token.IF
            org.bytedeco.javacpp.tools.Token r5 = org.bytedeco.javacpp.tools.Token.IFDEF
            org.bytedeco.javacpp.tools.Token r6 = org.bytedeco.javacpp.tools.Token.IFNDEF
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r5, r6}
            boolean r2 = r2.match(r3)
            if (r2 == 0) goto L1f9
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r5 = 0
        L33:
            if (r5 >= r1) goto L3d
            r6 = r0[r5]
            r2.add(r6)
            int r5 = r5 + 1
            goto L33
        L3d:
            r6 = 1
            r8 = r6
            r7 = 0
            r9 = 0
            r10 = 0
        L42:
            int r11 = r0.length
            if (r1 >= r11) goto L1e2
            r11 = r0[r1]
            java.lang.String r11 = r11.spacing
            r12 = 10
            int r13 = r11.lastIndexOf(r12)
            int r13 = r13 + r6
            r14 = r0[r1]
            java.lang.Character r15 = java.lang.Character.valueOf(r4)
            java.lang.Object[] r15 = new java.lang.Object[]{r15}
            boolean r14 = r14.match(r15)
            if (r14 == 0) goto La5
            int r14 = r1 + 1
            r15 = r0[r14]
            org.bytedeco.javacpp.tools.Token r4 = org.bytedeco.javacpp.tools.Token.IF
            org.bytedeco.javacpp.tools.Token r5 = org.bytedeco.javacpp.tools.Token.IFDEF
            org.bytedeco.javacpp.tools.Token r12 = org.bytedeco.javacpp.tools.Token.IFNDEF
            java.lang.Object[] r3 = new java.lang.Object[]{r4, r5, r12}
            boolean r3 = r15.match(r3)
            if (r3 == 0) goto L76
            int r7 = r7 + 1
        L76:
            if (r7 != r6) goto L93
            r3 = r0[r14]
            org.bytedeco.javacpp.tools.Token r19 = org.bytedeco.javacpp.tools.Token.ELIF
            org.bytedeco.javacpp.tools.Token r20 = org.bytedeco.javacpp.tools.Token.ELSE
            org.bytedeco.javacpp.tools.Token r21 = org.bytedeco.javacpp.tools.Token.ENDIF
            r16 = r4
            r17 = r5
            r18 = r12
            java.lang.Object[] r4 = new java.lang.Object[]{r16, r17, r18, r19, r20, r21}
            boolean r3 = r3.match(r4)
            if (r3 == 0) goto L93
            r3 = r0[r14]
            goto L94
        L93:
            r3 = 0
        L94:
            r4 = r0[r14]
            org.bytedeco.javacpp.tools.Token r5 = org.bytedeco.javacpp.tools.Token.ENDIF
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            boolean r4 = r4.match(r5)
            if (r4 == 0) goto La6
            int r7 = r7 + (-1)
            goto La6
        La5:
            r3 = 0
        La6:
            if (r3 == 0) goto L1c6
            int r1 = r1 + 2
            org.bytedeco.javacpp.tools.Token r4 = new org.bytedeco.javacpp.tools.Token
            r4.<init>()
            r5 = 4
            r4.type = r5
            r12 = 0
            java.lang.String r14 = r11.substring(r12, r13)
            r4.spacing = r14
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "// "
            r14.<init>(r15)
            java.lang.String r11 = r11.substring(r13)
            r14.append(r11)
            java.lang.String r11 = "#"
            r14.append(r11)
            java.lang.String r11 = r3.spacing
            r14.append(r11)
            r14.append(r3)
            java.lang.String r11 = r14.toString()
            r4.value = r11
            r2.add(r4)
            java.lang.String r11 = ""
        Ldf:
            int r13 = r0.length
            if (r1 >= r13) goto L15a
            r13 = r0[r1]
            java.lang.String r13 = r13.spacing
            r14 = 10
            int r13 = r13.indexOf(r14)
            if (r13 < 0) goto Lef
            goto L15a
        Lef:
            r13 = r0[r1]
            java.lang.Integer r15 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r15 = new java.lang.Object[]{r15}
            boolean r13 = r13.match(r15)
            if (r13 != 0) goto L113
            java.lang.StringBuilder r11 = G3.f.c(r11)
            r13 = r0[r1]
            java.lang.String r13 = r13.spacing
            r11.append(r13)
            r13 = r0[r1]
            r11.append(r13)
            java.lang.String r11 = r11.toString()
        L113:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r15 = r4.value
            r13.append(r15)
            r15 = r0[r1]
            java.lang.String r5 = "\n"
            java.lang.Object[] r6 = new java.lang.Object[]{r5}
            boolean r6 = r15.match(r6)
            java.lang.String r15 = "\n// "
            if (r6 == 0) goto L12e
            goto L14b
        L12e:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r12 = r0[r1]
            java.lang.String r12 = r12.spacing
            r6.append(r12)
            r12 = r0[r1]
            java.lang.String r12 = r12.toString()
            java.lang.String r5 = r12.replaceAll(r5, r15)
            r6.append(r5)
            java.lang.String r15 = r6.toString()
        L14b:
            r13.append(r15)
            java.lang.String r5 = r13.toString()
            r4.value = r5
            int r1 = r1 + 1
            r5 = 4
            r6 = 1
            r12 = 0
            goto Ldf
        L15a:
            org.bytedeco.javacpp.tools.Token r4 = org.bytedeco.javacpp.tools.Token.IF
            org.bytedeco.javacpp.tools.Token r5 = org.bytedeco.javacpp.tools.Token.IFDEF
            org.bytedeco.javacpp.tools.Token r6 = org.bytedeco.javacpp.tools.Token.IFNDEF
            org.bytedeco.javacpp.tools.Token r12 = org.bytedeco.javacpp.tools.Token.ELIF
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5, r6, r12}
            boolean r4 = r3.match(r4)
            if (r4 == 0) goto L1a4
            if (r10 == 0) goto L175
            if (r9 != 0) goto L171
            goto L175
        L171:
            r8 = 0
        L172:
            r4 = r22
            goto L177
        L175:
            r8 = 1
            goto L172
        L177:
            org.bytedeco.javacpp.tools.InfoMap r5 = r4.infoMap
            org.bytedeco.javacpp.tools.Info r10 = r5.getFirst(r11)
            if (r10 == 0) goto L195
            java.lang.Object[] r5 = new java.lang.Object[]{r6}
            boolean r3 = r3.match(r5)
            if (r3 == 0) goto L191
            boolean r3 = r10.define
            if (r3 != 0) goto L18f
        L18d:
            r8 = 1
            goto L1d5
        L18f:
            r8 = 0
            goto L1d5
        L191:
            boolean r3 = r10.define
            r8 = r3
            goto L1d5
        L195:
            java.lang.String r3 = r11.trim()     // Catch: java.lang.NumberFormatException -> L1d5
            java.lang.Integer r3 = java.lang.Integer.decode(r3)     // Catch: java.lang.NumberFormatException -> L1d5
            int r3 = r3.intValue()     // Catch: java.lang.NumberFormatException -> L1d5
            if (r3 == 0) goto L18f
            goto L18d
        L1a4:
            r4 = r22
            org.bytedeco.javacpp.tools.Token r5 = org.bytedeco.javacpp.tools.Token.ELSE
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            boolean r5 = r3.match(r5)
            if (r5 == 0) goto L1b7
            if (r10 == 0) goto L18d
            if (r8 != 0) goto L18f
            goto L18d
        L1b7:
            org.bytedeco.javacpp.tools.Token r5 = org.bytedeco.javacpp.tools.Token.ENDIF
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            boolean r3 = r3.match(r5)
            if (r3 == 0) goto L1d5
            if (r7 != 0) goto L1d5
            goto L1e2
        L1c6:
            r4 = r22
            if (r8 == 0) goto L1d3
            int r3 = r1 + 1
            r1 = r0[r1]
            r2.add(r1)
            r1 = r3
            goto L1d5
        L1d3:
            int r1 = r1 + 1
        L1d5:
            if (r8 != 0) goto L1dc
            if (r9 == 0) goto L1da
            goto L1dc
        L1da:
            r9 = 0
            goto L1dd
        L1dc:
            r9 = 1
        L1dd:
            r4 = 35
            r6 = 1
            goto L42
        L1e2:
            int r3 = r0.length
            if (r1 >= r3) goto L1ed
            r3 = r0[r1]
            r2.add(r3)
            int r1 = r1 + 1
            goto L1e2
        L1ed:
            int r0 = r2.size()
            org.bytedeco.javacpp.tools.Token[] r0 = new org.bytedeco.javacpp.tools.Token[r0]
            java.lang.Object[] r0 = r2.toArray(r0)
            org.bytedeco.javacpp.tools.Token[] r0 = (org.bytedeco.javacpp.tools.Token[]) r0
        L1f9:
            return r0
    }

    public org.bytedeco.javacpp.tools.Token get() {
            r1 = this;
            r0 = 0
            org.bytedeco.javacpp.tools.Token r1 = r1.get(r0)
            return r1
    }

    public org.bytedeco.javacpp.tools.Token get(int r3) {
            r2 = this;
            boolean r0 = r2.raw
            if (r0 == 0) goto L8
            int r0 = r2.index
            int r0 = r0 + r3
            goto Le
        L8:
            int r0 = r2.index
            int r0 = r2.preprocess(r0, r3)
        Le:
            org.bytedeco.javacpp.tools.Token[] r3 = r2.array
            int r1 = r3.length
            if (r0 >= r1) goto L16
            r2 = r3[r0]
            return r2
        L16:
            int r0 = r3.length
            int r0 = r0 + (-1)
            r3 = r3[r0]
            org.bytedeco.javacpp.tools.Token r0 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r1 = new java.lang.Object[]{r0}
            boolean r3 = r3.match(r1)
            if (r3 == 0) goto L2f
            org.bytedeco.javacpp.tools.Token[] r2 = r2.array
            int r3 = r2.length
            int r3 = r3 + (-1)
            r2 = r2[r3]
            return r2
        L2f:
            return r0
    }

    public org.bytedeco.javacpp.tools.Token next() {
            r4 = this;
            boolean r0 = r4.raw
            r1 = 1
            if (r0 == 0) goto L9
            int r0 = r4.index
            int r0 = r0 + r1
            goto Lf
        L9:
            int r0 = r4.index
            int r0 = r4.preprocess(r0, r1)
        Lf:
            r4.index = r0
            org.bytedeco.javacpp.tools.Token[] r2 = r4.array
            int r3 = r2.length
            if (r0 >= r3) goto L19
            r4 = r2[r0]
            return r4
        L19:
            int r0 = r2.length
            int r0 = r0 - r1
            r0 = r2[r0]
            org.bytedeco.javacpp.tools.Token r2 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r3 = new java.lang.Object[]{r2}
            boolean r0 = r0.match(r3)
            if (r0 == 0) goto L30
            org.bytedeco.javacpp.tools.Token[] r4 = r4.array
            int r0 = r4.length
            int r0 = r0 - r1
            r4 = r4[r0]
            return r4
        L30:
            return r2
    }

    public int preprocess(int r5, int r6) {
            r4 = this;
        L0:
            org.bytedeco.javacpp.tools.Token[] r0 = r4.array
            int r0 = r0.length
            r1 = 0
            if (r5 >= r0) goto L37
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r2 = r1
        Lc:
            org.bytedeco.javacpp.tools.Token[] r3 = r4.array
            if (r2 == r3) goto L1e
            org.bytedeco.javacpp.tools.Token[] r2 = r4.filter(r3, r5)
            r4.array = r2
            org.bytedeco.javacpp.tools.Token[] r2 = r4.expand(r2, r5, r0)
            r4.array = r2
            r2 = r3
            goto Lc
        L1e:
            r0 = r3[r5]
            r2 = 4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            boolean r0 = r0.match(r2)
            if (r0 != 0) goto L34
            int r6 = r6 + (-1)
            if (r6 >= 0) goto L34
            goto L37
        L34:
            int r5 = r5 + 1
            goto L0
        L37:
            java.util.HashSet r6 = new java.util.HashSet
            r6.<init>()
        L3c:
            org.bytedeco.javacpp.tools.Token[] r0 = r4.array
            if (r1 == r0) goto L4e
            org.bytedeco.javacpp.tools.Token[] r1 = r4.filter(r0, r5)
            r4.array = r1
            org.bytedeco.javacpp.tools.Token[] r1 = r4.expand(r1, r5, r6)
            r4.array = r1
            r1 = r0
            goto L3c
        L4e:
            return r5
    }
}
