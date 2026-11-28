package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class Tokenizer implements java.io.Closeable {
    java.lang.StringBuilder buffer;
    java.io.File file;
    int lastChar;
    int lineNumber;
    java.lang.String lineSeparator;
    java.io.Reader reader;
    java.lang.String text;

    public Tokenizer(java.io.File r2) throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public Tokenizer(java.io.File r4, java.lang.String r5) throws java.io.IOException {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.file = r0
            r3.text = r0
            r3.reader = r0
            r3.lineSeparator = r0
            r0 = -1
            r3.lastChar = r0
            r0 = 1
            r3.lineNumber = r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r3.buffer = r1
            r3.file = r4
            java.io.FileInputStream r1 = new java.io.FileInputStream
            r1.<init>(r4)
            java.io.BufferedReader r4 = new java.io.BufferedReader
            java.io.InputStreamReader r2 = new java.io.InputStreamReader
            if (r5 == 0) goto L2a
            r2.<init>(r1, r5)
            goto L2d
        L2a:
            r2.<init>(r1)
        L2d:
            r4.<init>(r2)
            r3.reader = r4
            r4.mark(r0)
            java.io.Reader r4 = r3.reader
            int r4 = r4.read()
            r5 = 65279(0xfeff, float:9.1475E-41)
            if (r4 == r5) goto L45
            java.io.Reader r3 = r3.reader
            r3.reset()
        L45:
            return
    }

    public Tokenizer(java.io.Reader r2, java.io.File r3, int r4) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.file = r0
            r1.text = r0
            r1.reader = r0
            r1.lineSeparator = r0
            r0 = -1
            r1.lastChar = r0
            r0 = 1
            r1.lineNumber = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1.buffer = r0
            r1.reader = r2
            r1.file = r3
            r1.lineNumber = r4
            return
    }

    public Tokenizer(java.lang.String r2, java.io.File r3, int r4) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.file = r0
            r1.text = r0
            r1.reader = r0
            r1.lineSeparator = r0
            r0 = -1
            r1.lastChar = r0
            r0 = 1
            r1.lineNumber = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1.buffer = r0
            r1.text = r2
            java.io.StringReader r0 = new java.io.StringReader
            r0.<init>(r2)
            r1.reader = r0
            r1.file = r3
            r1.lineNumber = r4
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
            r0 = this;
            java.io.Reader r0 = r0.reader
            r0.close()
            return
    }

    public void filterLines(java.lang.String[] r8, boolean r9) throws java.io.IOException {
            r7 = this;
            if (r8 != 0) goto L3
            return
        L3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.io.Reader r1 = r7.reader
            boolean r2 = r1 instanceof java.io.BufferedReader
            if (r2 == 0) goto L11
            java.io.BufferedReader r1 = (java.io.BufferedReader) r1
            goto L18
        L11:
            java.io.BufferedReader r1 = new java.io.BufferedReader
            java.io.Reader r2 = r7.reader
            r1.<init>(r2)
        L18:
            java.lang.String r2 = r1.readLine()
            if (r2 == 0) goto L62
            r3 = 0
        L1f:
            int r4 = r8.length
            if (r3 >= r4) goto L2d
            r4 = r8[r3]
            boolean r4 = r2.matches(r4)
            if (r4 != 0) goto L2d
            int r3 = r3 + 2
            goto L1f
        L2d:
            int r4 = r8.length
            java.lang.String r5 = "\n"
            if (r3 >= r4) goto L58
            if (r9 != 0) goto L3b
            java.lang.String r2 = r2.concat(r5)
            r0.append(r2)
        L3b:
            int r2 = r3 + 1
            int r4 = r8.length
            if (r2 >= r4) goto L18
            java.lang.String r4 = r1.readLine()
            if (r4 == 0) goto L18
            if (r9 != 0) goto L4f
            java.lang.String r6 = r4.concat(r5)
            r0.append(r6)
        L4f:
            r2 = r8[r2]
            boolean r2 = r4.matches(r2)
            if (r2 == 0) goto L3b
            goto L18
        L58:
            if (r9 == 0) goto L18
            java.lang.String r2 = r2.concat(r5)
            r0.append(r2)
            goto L18
        L62:
            java.io.Reader r8 = r7.reader
            r8.close()
            java.io.StringReader r8 = new java.io.StringReader
            java.lang.String r9 = r0.toString()
            r8.<init>(r9)
            r7.reader = r8
            return
    }

    public org.bytedeco.javacpp.tools.Token nextToken() throws java.io.IOException {
            r19 = this;
            r0 = r19
            org.bytedeco.javacpp.tools.Token r1 = new org.bytedeco.javacpp.tools.Token
            r1.<init>()
            int r2 = r0.readChar()
            java.lang.StringBuilder r3 = r0.buffer
            r4 = 0
            r3.setLength(r4)
            boolean r3 = java.lang.Character.isWhitespace(r2)
            r5 = -1
            if (r3 == 0) goto L31
            java.lang.StringBuilder r3 = r0.buffer
            char r2 = (char) r2
            r3.append(r2)
        L1e:
            int r2 = r0.readChar()
            if (r2 == r5) goto L31
            boolean r3 = java.lang.Character.isWhitespace(r2)
            if (r3 == 0) goto L31
            java.lang.StringBuilder r3 = r0.buffer
            char r2 = (char) r2
            r3.append(r2)
            goto L1e
        L31:
            java.io.File r3 = r0.file
            r1.file = r3
            java.lang.String r3 = r0.text
            r1.text = r3
            int r3 = r0.lineNumber
            r1.lineNumber = r3
            java.lang.StringBuilder r3 = r0.buffer
            java.lang.String r3 = r3.toString()
            r1.spacing = r3
            java.lang.StringBuilder r3 = r0.buffer
            r3.setLength(r4)
            boolean r3 = java.lang.Character.isLetter(r2)
            r6 = 95
            if (r3 != 0) goto L378
            if (r2 != r6) goto L56
            goto L378
        L56:
            boolean r3 = java.lang.Character.isDigit(r2)
            r6 = 3
            r7 = 43
            r8 = 120(0x78, float:1.68E-43)
            r9 = 45
            r10 = 46
            r11 = 6
            r12 = 1
            if (r3 != 0) goto L225
            if (r2 == r10) goto L225
            if (r2 == r9) goto L225
            if (r2 != r7) goto L6f
            goto L225
        L6f:
            r3 = 39
            r7 = 92
            if (r2 != r3) goto Lce
            r1.type = r12
            int r2 = r0.readChar()
            if (r2 != r7) goto L97
            int r2 = r0.readChar()
            if (r2 != r8) goto L8b
            java.lang.StringBuilder r6 = r0.buffer
            r8 = 48
            r6.append(r8)
            goto L9d
        L8b:
            java.lang.StringBuilder r4 = r0.buffer
            r4.append(r3)
            java.lang.StringBuilder r4 = r0.buffer
            r4.append(r7)
        L95:
            r4 = r12
            goto L9d
        L97:
            java.lang.StringBuilder r4 = r0.buffer
            r4.append(r3)
            goto L95
        L9d:
            java.lang.StringBuilder r6 = r0.buffer
            char r2 = (char) r2
            r6.append(r2)
        La3:
            int r2 = r0.readChar()
            if (r2 == r5) goto Lbe
            if (r2 == r3) goto Lbe
            java.lang.StringBuilder r6 = r0.buffer
            char r8 = (char) r2
            r6.append(r8)
            if (r2 != r7) goto La3
            int r2 = r0.readChar()
            java.lang.StringBuilder r6 = r0.buffer
            char r2 = (char) r2
            r6.append(r2)
            goto La3
        Lbe:
            if (r4 == 0) goto Lc5
            java.lang.StringBuilder r2 = r0.buffer
            r2.append(r3)
        Lc5:
            java.lang.StringBuilder r0 = r0.buffer
            java.lang.String r0 = r0.toString()
            r1.value = r0
            return r1
        Lce:
            r3 = 34
            if (r2 != r3) goto L102
            r1.type = r6
            java.lang.StringBuilder r2 = r0.buffer
            r2.append(r3)
        Ld9:
            int r2 = r0.readChar()
            if (r2 == r5) goto Lf4
            if (r2 == r3) goto Lf4
            java.lang.StringBuilder r4 = r0.buffer
            char r6 = (char) r2
            r4.append(r6)
            if (r2 != r7) goto Ld9
            int r2 = r0.readChar()
            java.lang.StringBuilder r4 = r0.buffer
            char r2 = (char) r2
            r4.append(r2)
            goto Ld9
        Lf4:
            java.lang.StringBuilder r2 = r0.buffer
            r2.append(r3)
            java.lang.StringBuilder r0 = r0.buffer
            java.lang.String r0 = r0.toString()
            r1.value = r0
            return r1
        L102:
            r3 = 10
            r6 = 4
            r8 = 47
            if (r2 != r8) goto L169
            int r2 = r0.readChar()
            if (r2 != r8) goto L136
            r1.type = r6
            java.lang.StringBuilder r2 = r0.buffer
            r2.append(r8)
            r2.append(r8)
        L119:
            int r2 = r0.readChar()
            if (r2 == r5) goto L12b
            if (r4 == r7) goto L123
            if (r2 == r3) goto L12b
        L123:
            java.lang.StringBuilder r4 = r0.buffer
            char r6 = (char) r2
            r4.append(r6)
            r4 = r2
            goto L119
        L12b:
            java.lang.StringBuilder r3 = r0.buffer
            java.lang.String r3 = r3.toString()
            r1.value = r3
            r0.lastChar = r2
            return r1
        L136:
            r3 = 42
            if (r2 != r3) goto L164
            r1.type = r6
            java.lang.StringBuilder r2 = r0.buffer
            r2.append(r8)
            r2.append(r3)
        L144:
            int r2 = r0.readChar()
            if (r2 == r5) goto L156
            if (r4 != r3) goto L14e
            if (r2 == r8) goto L156
        L14e:
            java.lang.StringBuilder r4 = r0.buffer
            char r6 = (char) r2
            r4.append(r6)
            r4 = r2
            goto L144
        L156:
            java.lang.StringBuilder r2 = r0.buffer
            r2.append(r8)
            java.lang.StringBuilder r0 = r0.buffer
            java.lang.String r0 = r0.toString()
            r1.value = r0
            return r1
        L164:
            r0.lastChar = r2
            r1.type = r8
            return r1
        L169:
            r4 = 58
            if (r2 != r4) goto L181
            int r3 = r0.readChar()
            r4 = 58
            if (r3 != r4) goto L17c
            r1.type = r11
            java.lang.String r0 = "::"
            r1.value = r0
            return r1
        L17c:
            r1.type = r2
            r0.lastChar = r3
            return r1
        L181:
            r4 = 38
            if (r2 != r4) goto L199
            int r3 = r0.readChar()
            r4 = 38
            if (r3 != r4) goto L194
            r1.type = r11
            java.lang.String r0 = "&&"
            r1.value = r0
            return r1
        L194:
            r1.type = r2
            r0.lastChar = r3
            return r1
        L199:
            r4 = 35
            if (r2 != r4) goto L1b1
            int r3 = r0.readChar()
            r4 = 35
            if (r3 != r4) goto L1ac
            r1.type = r11
            java.lang.String r0 = "##"
            r1.value = r0
            return r1
        L1ac:
            r1.type = r2
            r0.lastChar = r3
            return r1
        L1b1:
            r4 = 91
            if (r2 != r4) goto L1c9
            int r3 = r0.readChar()
            r4 = 91
            if (r3 != r4) goto L1c4
            r1.type = r11
            java.lang.String r0 = "[["
            r1.value = r0
            return r1
        L1c4:
            r1.type = r2
            r0.lastChar = r3
            return r1
        L1c9:
            r4 = 93
            if (r2 != r4) goto L1e1
            int r3 = r0.readChar()
            r4 = 93
            if (r3 != r4) goto L1dc
            r1.type = r11
            java.lang.String r0 = "]]"
            r1.value = r0
            return r1
        L1dc:
            r1.type = r2
            r0.lastChar = r3
            return r1
        L1e1:
            r4 = 60
            if (r2 != r4) goto L1f9
            int r3 = r0.readChar()
            r4 = 61
            if (r3 != r4) goto L1f4
            r1.type = r11
            java.lang.String r0 = "<="
            r1.value = r0
            return r1
        L1f4:
            r1.type = r2
            r0.lastChar = r3
            return r1
        L1f9:
            r4 = 62
            if (r2 != r4) goto L211
            int r3 = r0.readChar()
            r4 = 61
            if (r3 != r4) goto L20c
            r1.type = r11
            java.lang.String r0 = ">="
            r1.value = r0
            return r1
        L20c:
            r1.type = r2
            r0.lastChar = r3
            return r1
        L211:
            if (r2 != r7) goto L222
            int r4 = r0.readChar()
            if (r4 != r3) goto L220
            r1.type = r6
            java.lang.String r0 = "\n"
            r1.value = r0
            return r1
        L220:
            r0.lastChar = r4
        L222:
            r1.type = r2
            return r1
        L225:
            if (r2 != r10) goto L240
            int r3 = r0.readChar()
            if (r3 != r10) goto L23d
            int r3 = r0.readChar()
            if (r3 != r10) goto L23a
            r1.type = r11
            java.lang.String r0 = "..."
            r1.value = r0
            return r1
        L23a:
            r0.lastChar = r3
            goto L253
        L23d:
            r0.lastChar = r3
            goto L253
        L240:
            if (r2 != r9) goto L253
            int r3 = r0.readChar()
            r13 = 62
            if (r3 != r13) goto L251
            r1.type = r11
            java.lang.String r0 = "->"
            r1.value = r0
            return r1
        L251:
            r0.lastChar = r3
        L253:
            if (r2 != r10) goto L257
            r11 = 2
            goto L258
        L257:
            r11 = r12
        L258:
            r1.type = r11
            java.lang.StringBuilder r11 = r0.buffer
            char r2 = (char) r2
            r11.append(r2)
            r2 = r4
            r11 = r2
            r13 = r11
            r14 = r13
            r15 = r14
        L265:
            int r4 = r0.readChar()
            r17 = r6
            r6 = 76
            if (r4 == r5) goto L2e1
            boolean r18 = java.lang.Character.isDigit(r4)
            r5 = 85
            r12 = 117(0x75, float:1.64E-43)
            r3 = 108(0x6c, float:1.51E-43)
            if (r18 != 0) goto L2a7
            if (r4 == r10) goto L2a7
            if (r4 == r9) goto L2a7
            if (r4 == r7) goto L2a7
            r7 = 97
            if (r4 < r7) goto L289
            r7 = 102(0x66, float:1.43E-43)
            if (r4 <= r7) goto L2a7
        L289:
            r7 = 105(0x69, float:1.47E-43)
            if (r4 == r7) goto L2a7
            if (r4 == r3) goto L2a7
            if (r4 == r12) goto L2a7
            if (r4 == r8) goto L2a7
            r7 = 65
            if (r4 < r7) goto L29b
            r7 = 70
            if (r4 <= r7) goto L2a7
        L29b:
            r7 = 73
            if (r4 == r7) goto L2a7
            if (r4 == r6) goto L2a7
            if (r4 == r5) goto L2a7
            r7 = 88
            if (r4 != r7) goto L2e1
        L2a7:
            if (r4 == r10) goto L2c8
            r2 = 69
            if (r4 == r2) goto L2c6
            if (r4 == r6) goto L2c4
            if (r4 == r5) goto L2c2
            r2 = 88
            if (r4 == r2) goto L2c0
            r2 = 101(0x65, float:1.42E-43)
            if (r4 == r2) goto L2c6
            if (r4 == r3) goto L2c4
            if (r4 == r12) goto L2c2
            if (r4 == r8) goto L2c0
            goto L2cb
        L2c0:
            r15 = 1
            goto L2cb
        L2c2:
            r14 = 1
            goto L2cb
        L2c4:
            r13 = 1
            goto L2cb
        L2c6:
            r11 = 1
            goto L2cb
        L2c8:
            r2 = 2
            r1.type = r2
        L2cb:
            if (r4 == r3) goto L2d9
            if (r4 == r6) goto L2d9
            if (r4 == r12) goto L2d9
            if (r4 == r5) goto L2d9
            java.lang.StringBuilder r2 = r0.buffer
            char r3 = (char) r4
            r2.append(r3)
        L2d9:
            r2 = r4
            r6 = r17
            r5 = -1
            r7 = 43
            r12 = 1
            goto L265
        L2e1:
            if (r15 != 0) goto L2f0
            if (r11 != 0) goto L2ed
            r3 = 102(0x66, float:1.43E-43)
            if (r2 == r3) goto L2ed
            r3 = 70
            if (r2 != r3) goto L2f0
        L2ed:
            r2 = 2
            r1.type = r2
        L2f0:
            int r2 = r1.type
            r3 = 1
            if (r2 != r3) goto L33d
            if (r13 != 0) goto L33d
            java.lang.StringBuilder r2 = r0.buffer     // Catch: java.lang.NumberFormatException -> L332
            java.lang.String r2 = r2.toString()     // Catch: java.lang.NumberFormatException -> L332
            java.lang.Long r2 = java.lang.Long.decode(r2)     // Catch: java.lang.NumberFormatException -> L332
            long r2 = r2.longValue()     // Catch: java.lang.NumberFormatException -> L332
            r5 = 16
            long r7 = r2 >> r5
            r9 = 0
            int r5 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r5 == 0) goto L318
            r9 = -1
            int r5 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r5 != 0) goto L316
            goto L318
        L316:
            r5 = 0
            goto L319
        L318:
            r5 = 1
        L319:
            r7 = 32
            long r2 = r2 >> r7
            r7 = 0
            int r7 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r7 == 0) goto L32b
            r7 = -1
            int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r2 == 0) goto L32b
            r16 = 1
            goto L32d
        L32b:
            r16 = 0
        L32d:
            r13 = r16
            r16 = r5
            goto L33f
        L332:
            java.lang.StringBuilder r2 = r0.buffer
            int r2 = r2.length()
            r3 = 16
            if (r2 < r3) goto L33d
            r13 = 1
        L33d:
            r16 = 0
        L33f:
            java.lang.StringBuilder r2 = r0.buffer
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "i64"
            boolean r2 = r2.endsWith(r3)
            if (r2 == 0) goto L35a
            java.lang.StringBuilder r2 = r0.buffer
            int r3 = r2.length()
            int r3 = r3 + (-3)
            r2.setLength(r3)
            r3 = 1
            goto L35b
        L35a:
            r3 = r13
        L35b:
            int r2 = r1.type
            r5 = 1
            if (r2 != r5) goto L36d
            if (r3 != 0) goto L368
            if (r14 == 0) goto L36d
            if (r15 != 0) goto L36d
            if (r16 != 0) goto L36d
        L368:
            java.lang.StringBuilder r2 = r0.buffer
            r2.append(r6)
        L36d:
            java.lang.StringBuilder r2 = r0.buffer
            java.lang.String r2 = r2.toString()
            r1.value = r2
            r0.lastChar = r4
            return r1
        L378:
            r3 = 5
            r1.type = r3
            java.lang.StringBuilder r3 = r0.buffer
            char r2 = (char) r2
            r3.append(r2)
        L381:
            int r2 = r0.readChar()
            r3 = -1
            if (r2 == r3) goto L39d
            boolean r4 = java.lang.Character.isDigit(r2)
            if (r4 != 0) goto L396
            boolean r4 = java.lang.Character.isLetter(r2)
            if (r4 != 0) goto L396
            if (r2 != r6) goto L39d
        L396:
            java.lang.StringBuilder r4 = r0.buffer
            char r2 = (char) r2
            r4.append(r2)
            goto L381
        L39d:
            java.lang.StringBuilder r3 = r0.buffer
            java.lang.String r3 = r3.toString()
            r1.value = r3
            r0.lastChar = r2
            return r1
    }

    public int readChar() throws java.io.IOException {
            r5 = this;
            int r0 = r5.lastChar
            r1 = -1
            if (r0 == r1) goto L8
            r5.lastChar = r1
            return r0
        L8:
            java.io.Reader r0 = r5.reader
            int r0 = r0.read()
            r2 = 10
            r3 = 13
            if (r0 == r3) goto L18
            if (r0 != r2) goto L17
            goto L18
        L17:
            return r0
        L18:
            java.lang.String r4 = r5.text
            if (r4 != 0) goto L22
            int r4 = r5.lineNumber
            int r4 = r4 + 1
            r5.lineNumber = r4
        L22:
            if (r0 != r3) goto L2a
            java.io.Reader r1 = r5.reader
            int r1 = r1.read()
        L2a:
            java.lang.String r4 = r5.lineSeparator
            if (r4 != 0) goto L3e
            if (r0 != r3) goto L35
            if (r1 != r2) goto L35
            java.lang.String r0 = "\r\n"
            goto L3c
        L35:
            if (r0 != r3) goto L3a
            java.lang.String r0 = "\r"
            goto L3c
        L3a:
            java.lang.String r0 = "\n"
        L3c:
            r5.lineSeparator = r0
        L3e:
            if (r1 == r2) goto L42
            r5.lastChar = r1
        L42:
            return r2
    }

    public org.bytedeco.javacpp.tools.Token[] tokenize() {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            org.bytedeco.javacpp.tools.Token r1 = r3.nextToken()     // Catch: java.io.IOException -> L20
            boolean r2 = r1.isEmpty()     // Catch: java.io.IOException -> L20
            if (r2 != 0) goto L13
            r0.add(r1)     // Catch: java.io.IOException -> L20
            goto L5
        L13:
            int r3 = r0.size()
            org.bytedeco.javacpp.tools.Token[] r3 = new org.bytedeco.javacpp.tools.Token[r3]
            java.lang.Object[] r3 = r0.toArray(r3)
            org.bytedeco.javacpp.tools.Token[] r3 = (org.bytedeco.javacpp.tools.Token[]) r3
            return r3
        L20:
            r3 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r3)
            throw r0
    }
}
