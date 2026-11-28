package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class Parser {
    java.util.Map<java.lang.String, java.util.Map<org.bytedeco.javacpp.tools.Type, java.lang.Boolean>> downcasts;
    final java.lang.String encoding;
    org.bytedeco.javacpp.tools.InfoMap infoMap;
    org.bytedeco.javacpp.tools.InfoMap leafInfoMap;
    java.lang.String lineSeparator;
    final org.bytedeco.javacpp.tools.Logger logger;
    java.util.Set<java.lang.String> polymorphicClasses;
    final java.util.Properties properties;
    org.bytedeco.javacpp.tools.TokenIndexer tokens;
    java.util.Set<java.lang.String> upcasts;

    public Parser(org.bytedeco.javacpp.tools.Logger r2, java.util.Properties r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0, r0)
            return
    }

    public Parser(org.bytedeco.javacpp.tools.Logger r2, java.util.Properties r3, java.lang.String r4, java.lang.String r5) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.infoMap = r0
            r1.leafInfoMap = r0
            r1.tokens = r0
            r1.lineSeparator = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.upcasts = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.downcasts = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.polymorphicClasses = r0
            r1.logger = r2
            r1.properties = r3
            r1.encoding = r4
            r1.lineSeparator = r5
            return
    }

    public Parser(org.bytedeco.javacpp.tools.Parser r6, java.lang.String r7) {
            r5 = this;
            r5.<init>()
            r0 = 0
            r5.infoMap = r0
            r5.leafInfoMap = r0
            r5.tokens = r0
            r5.lineSeparator = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r5.upcasts = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r5.downcasts = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r5.polymorphicClasses = r0
            org.bytedeco.javacpp.tools.Logger r0 = r6.logger
            r5.logger = r0
            java.util.Properties r0 = r6.properties
            r5.properties = r0
            java.lang.String r0 = r6.encoding
            r5.encoding = r0
            org.bytedeco.javacpp.tools.InfoMap r0 = r6.infoMap
            r5.infoMap = r0
            java.util.Set<java.lang.String> r0 = r6.upcasts
            r5.upcasts = r0
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r6.tokens
            if (r0 == 0) goto L3e
            org.bytedeco.javacpp.tools.Token r0 = r0.get()
            goto L40
        L3e:
            org.bytedeco.javacpp.tools.Token r0 = org.bytedeco.javacpp.tools.Token.EOF
        L40:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = new org.bytedeco.javacpp.tools.TokenIndexer
            org.bytedeco.javacpp.tools.InfoMap r2 = r5.infoMap
            org.bytedeco.javacpp.tools.Tokenizer r3 = new org.bytedeco.javacpp.tools.Tokenizer
            java.io.File r4 = r0.file
            int r0 = r0.lineNumber
            r3.<init>(r7, r4, r0)
            org.bytedeco.javacpp.tools.Token[] r7 = r3.tokenize()
            r0 = 0
            r1.<init>(r2, r7, r0)
            r5.tokens = r1
            java.lang.String r6 = r6.lineSeparator
            r5.lineSeparator = r6
            return
    }

    public static java.lang.String constructorName(java.lang.String r3) {
            java.lang.String r0 = org.bytedeco.javacpp.tools.Templates.strip(r3)
            java.lang.String r1 = "::"
            int r2 = r0.lastIndexOf(r1)
            if (r2 < 0) goto L12
            int r2 = r2 + 2
            java.lang.String r0 = r0.substring(r2)
        L12:
            java.lang.String r3 = J3.C1334e.a(r3, r1, r0)
            return r3
    }

    public static java.lang.String desugarVarargs(java.lang.String r3) {
            java.lang.String r0 = r3.trim()
            java.lang.String r1 = "..."
            boolean r0 = r0.endsWith(r1)
            if (r0 == 0) goto L2c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.trim()
            int r3 = r3.length()
            int r3 = r3 + (-3)
            r2 = 0
            java.lang.String r3 = r1.substring(r2, r3)
            r0.append(r3)
            java.lang.String r3 = "[]"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
        L2c:
            return r3
    }

    public static java.lang.String filterJavaAnnotations(java.lang.String r1) {
            java.lang.String r0 = "@Deprecated"
            boolean r1 = r1.contains(r0)
            if (r1 == 0) goto Lb
            java.lang.String r1 = "@Deprecated "
            return r1
        Lb:
            java.lang.String r1 = ""
            return r1
    }

    public static java.lang.String incorporateConstAnnotation(java.lang.String r9, int r10, boolean r11) {
            java.lang.String r0 = "@Const"
            int r0 = r9.indexOf(r0)
            int r1 = r0 + 1
            java.lang.String r2 = "@"
            int r1 = r9.indexOf(r2, r1)
            r2 = -1
            if (r1 != r2) goto L15
            int r1 = r9.length()
        L15:
            r2 = 0
            java.lang.String r3 = r9.substring(r2, r0)
            java.lang.String r0 = r9.substring(r0, r1)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = " "
            r4.<init>(r5)
            java.lang.String r9 = r9.substring(r1)
            r4.append(r9)
            java.lang.String r9 = r4.toString()
            java.lang.String r1 = "(true|false)"
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
            java.util.regex.Matcher r0 = r1.matcher(r0)
            r1 = 3
            boolean[] r1 = new boolean[r1]
            r4 = 1
            r1[r2] = r4
            r1[r4] = r2
            r5 = 2
            r1[r5] = r2
            r6 = r2
        L46:
            boolean r7 = r0.find()
            if (r7 == 0) goto L5a
            int r7 = r6 + 1
            java.lang.String r8 = r0.group(r4)
            boolean r8 = java.lang.Boolean.parseBoolean(r8)
            r1[r6] = r8
            r6 = r7
            goto L46
        L5a:
            r1[r10] = r11
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "@Const({"
            r10.<init>(r11)
            boolean r11 = r1[r2]
            r10.append(r11)
            java.lang.String r11 = ", "
            r10.append(r11)
            boolean r0 = r1[r4]
            r10.append(r0)
            r10.append(r11)
            boolean r11 = r1[r5]
            java.lang.String r0 = "})"
            java.lang.String r10 = J3.C1340h.b(r10, r11, r0)
            java.lang.String r9 = J3.C1334e.a(r3, r10, r9)
            return r9
    }

    private java.lang.String operator(org.bytedeco.javacpp.tools.Context r8) throws org.bytedeco.javacpp.tools.ParserException {
            r7 = this;
            org.bytedeco.javacpp.tools.TokenIndexer r8 = r7.tokens
            org.bytedeco.javacpp.tools.Token r8 = r8.get()
            java.lang.String r8 = r8.toString()
            int r0 = r8.length()
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r7.tokens
            r1.next()
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r7.tokens
            int r2 = r1.index
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            java.lang.String r3 = ""
        L1d:
            r4 = 40
            java.lang.Character r4 = java.lang.Character.valueOf(r4)
            r5 = 59
            java.lang.Character r5 = java.lang.Character.valueOf(r5)
            org.bytedeco.javacpp.tools.Token r6 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5, r6}
            boolean r4 = r1.match(r4)
            if (r4 != 0) goto L4b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            r4.append(r1)
            java.lang.String r3 = r4.toString()
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r7.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.next()
            goto L1d
        L4b:
            java.lang.String r1 = org.bytedeco.javacpp.tools.Templates.strip(r3)
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r7.tokens
            r3.index = r2
            org.bytedeco.javacpp.tools.Token r2 = r3.get()
        L57:
            int r3 = r1.length()
            int r4 = r8.length()
            int r4 = r4 - r0
            if (r3 <= r4) goto L78
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r8)
            r3.append(r2)
            java.lang.String r8 = r3.toString()
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r7.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.next()
            goto L57
        L78:
            return r8
    }

    public static java.lang.String removeAnnotations(java.lang.String r1) {
            r0 = 32
            int r0 = r1.lastIndexOf(r0)
            int r0 = r0 + 1
            java.lang.String r1 = r1.substring(r0)
            return r1
    }

    public static java.lang.String[] removeDuplicates(java.lang.String[] r2) {
            if (r2 == 0) goto L18
            int r0 = r2.length
            r1 = 1
            if (r0 <= r1) goto L18
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            java.util.List r2 = java.util.Arrays.asList(r2)
            r0.<init>(r2)
            r2 = 0
            java.lang.String[] r2 = new java.lang.String[r2]
            java.lang.Object[] r2 = r0.toArray(r2)
            java.lang.String[] r2 = (java.lang.String[]) r2
        L18:
            return r2
    }

    public static java.lang.String upcastMethodName(java.lang.String r3) {
            r0 = 46
            int r0 = r3.lastIndexOf(r0)
            r1 = 1
            int r0 = r0 + r1
            java.lang.String r3 = r3.substring(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "as"
            r0.<init>(r2)
            r2 = 0
            char r2 = r3.charAt(r2)
            char r2 = java.lang.Character.toUpperCase(r2)
            r0.append(r2)
            java.lang.String r3 = r3.substring(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    public void addDowncast(java.lang.String r3, org.bytedeco.javacpp.tools.Type r4, boolean r5) {
            r2 = this;
            java.util.Map<java.lang.String, java.util.Map<org.bytedeco.javacpp.tools.Type, java.lang.Boolean>> r0 = r2.downcasts
            java.lang.Object r0 = r0.get(r3)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L15
            java.util.Map<java.lang.String, java.util.Map<org.bytedeco.javacpp.tools.Type, java.lang.Boolean>> r2 = r2.downcasts
            java.util.HashMap r0 = new java.util.HashMap
            r1 = 1
            r0.<init>(r1)
            r2.put(r3, r0)
        L15:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r5)
            r0.put(r4, r2)
            return
    }

    public org.bytedeco.javacpp.tools.Attribute attribute() {
            r1 = this;
            r0 = 0
            org.bytedeco.javacpp.tools.Attribute r1 = r1.attribute(r0)
            return r1
    }

    public org.bytedeco.javacpp.tools.Attribute attribute(boolean r15) {
            r14 = this;
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r14.tokens
            org.bytedeco.javacpp.tools.Token r0 = r0.get()
            java.lang.String r1 = "[["
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            boolean r0 = r0.match(r1)
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L1c
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r14.tokens
            r0.next()
            r0 = r2
            goto L4a
        L1c:
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r14.tokens
            org.bytedeco.javacpp.tools.Token r0 = r0.get()
            r4 = 5
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            boolean r0 = r0.match(r4)
            if (r0 == 0) goto L1b1
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r14.tokens
            org.bytedeco.javacpp.tools.Token r0 = r0.get(r2)
            r4 = 60
            java.lang.Character r4 = java.lang.Character.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            boolean r0 = r0.match(r4)
            if (r0 == 0) goto L49
            goto L1b1
        L49:
            r0 = r3
        L4a:
            org.bytedeco.javacpp.tools.Attribute r4 = new org.bytedeco.javacpp.tools.Attribute
            r4.<init>()
            org.bytedeco.javacpp.tools.InfoMap r5 = r14.infoMap
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r14.tokens
            org.bytedeco.javacpp.tools.Token r6 = r6.get()
            java.lang.String r6 = r6.value
            r4.cppName = r6
            org.bytedeco.javacpp.tools.Info r5 = r5.getFirst(r6)
            java.lang.String r6 = r4.cppName
            java.lang.String r7 = "__attribute__"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L76
            java.lang.String r6 = r4.cppName
            java.lang.String r7 = "alignas"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L74
            goto L76
        L74:
            r6 = r3
            goto L77
        L76:
            r6 = r2
        L77:
            if (r5 == 0) goto L8b
            java.lang.String[] r7 = r5.annotations
            if (r7 == 0) goto L8b
            java.lang.String[] r7 = r5.javaNames
            if (r7 != 0) goto L8b
            java.lang.String[] r7 = r5.valueTypes
            if (r7 != 0) goto L8b
            java.lang.String[] r7 = r5.pointerTypes
            if (r7 != 0) goto L8b
            r7 = r2
            goto L8c
        L8b:
            r7 = r3
        L8c:
            r4.annotation = r7
            java.lang.String r8 = " "
            if (r7 == 0) goto Laa
            java.lang.String[] r7 = r5.annotations
            int r9 = r7.length
            r10 = r3
        L96:
            if (r10 >= r9) goto Laa
            r11 = r7[r10]
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = r4.javaName
            java.lang.String r11 = F9.k.c(r12, r13, r11, r8)
            r4.javaName = r11
            int r10 = r10 + 1
            goto L96
        Laa:
            if (r0 != 0) goto Lb5
            if (r15 == 0) goto Lb5
            boolean r15 = r4.annotation
            if (r15 != 0) goto Lb5
            if (r6 != 0) goto Lb5
            return r1
        Lb5:
            org.bytedeco.javacpp.tools.TokenIndexer r15 = r14.tokens
            org.bytedeco.javacpp.tools.Token r15 = r15.next()
            r1 = 40
            java.lang.Character r7 = java.lang.Character.valueOf(r1)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            boolean r15 = r15.match(r7)
            org.bytedeco.javacpp.tools.TokenIndexer r7 = r14.tokens
            org.bytedeco.javacpp.tools.Token r7 = r7.get()
            java.lang.String r9 = "]]"
            java.lang.Object[] r10 = new java.lang.Object[]{r9}
            boolean r7 = r7.match(r10)
            if (r7 == 0) goto Le1
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r14.tokens
            r0.next()
            r0 = r3
        Le1:
            if (r0 != 0) goto Le7
            if (r15 != 0) goto Le7
            goto L1b0
        Le7:
            if (r6 == 0) goto L10d
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r10 = r4.cppName
            r7.append(r10)
            org.bytedeco.javacpp.tools.TokenIndexer r10 = r14.tokens
            org.bytedeco.javacpp.tools.Token r10 = r10.get()
            java.lang.String r10 = r10.spacing
            r7.append(r10)
            org.bytedeco.javacpp.tools.TokenIndexer r10 = r14.tokens
            org.bytedeco.javacpp.tools.Token r10 = r10.get()
            r7.append(r10)
            java.lang.String r7 = r7.toString()
            r4.cppName = r7
        L10d:
            org.bytedeco.javacpp.tools.TokenIndexer r7 = r14.tokens
            org.bytedeco.javacpp.tools.Token r7 = r7.next()
            org.bytedeco.javacpp.tools.Token r10 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            boolean r10 = r7.match(r10)
            if (r10 != 0) goto L189
            if (r0 != 0) goto L123
            if (r15 <= 0) goto L189
        L123:
            java.lang.Character r10 = java.lang.Character.valueOf(r1)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            boolean r10 = r7.match(r10)
            if (r10 == 0) goto L134
            int r15 = r15 + 1
            goto L16e
        L134:
            r10 = 41
            java.lang.Character r10 = java.lang.Character.valueOf(r10)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            boolean r10 = r7.match(r10)
            if (r10 == 0) goto L147
            int r15 = r15 + (-1)
            goto L16e
        L147:
            java.lang.Object[] r10 = new java.lang.Object[]{r9}
            boolean r10 = r7.match(r10)
            if (r10 == 0) goto L153
            r0 = r3
            goto L16e
        L153:
            if (r5 == 0) goto L159
            boolean r10 = r5.skip
            if (r10 != 0) goto L16e
        L159:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = r4.arguments
            r10.append(r11)
            java.lang.String r11 = r7.value
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r4.arguments = r10
        L16e:
            if (r6 == 0) goto L10d
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = r4.cppName
            r10.append(r11)
            java.lang.String r11 = r7.spacing
            r10.append(r11)
            r10.append(r7)
            java.lang.String r7 = r10.toString()
            r4.cppName = r7
            goto L10d
        L189:
            if (r6 == 0) goto L1b0
            r4.annotation = r2
            org.bytedeco.javacpp.tools.InfoMap r14 = r14.infoMap
            java.lang.String r15 = r4.cppName
            org.bytedeco.javacpp.tools.Info r14 = r14.getFirst(r15)
            if (r14 == 0) goto L1b0
            java.lang.String[] r14 = r14.annotations
            if (r14 == 0) goto L1b0
            int r15 = r14.length
        L19c:
            if (r3 >= r15) goto L1b0
            r0 = r14[r3]
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r4.javaName
            java.lang.String r0 = F9.k.c(r1, r2, r0, r8)
            r4.javaName = r0
            int r3 = r3 + 1
            goto L19c
        L1b0:
            return r4
        L1b1:
            return r1
    }

    public java.lang.String body() throws org.bytedeco.javacpp.tools.ParserException {
            r10 = this;
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r10.tokens
            org.bytedeco.javacpp.tools.Token r0 = r0.get()
            r1 = 123(0x7b, float:1.72E-43)
            java.lang.Character r1 = java.lang.Character.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[]{r1}
            boolean r0 = r0.match(r2)
            r2 = 0
            if (r0 != 0) goto L18
            return r2
        L18:
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r10.tokens
            org.bytedeco.javacpp.tools.Token r0 = r0.next()
            r3 = 0
            r4 = 1
            java.lang.String r5 = ""
            r7 = r3
            r6 = r4
        L24:
            org.bytedeco.javacpp.tools.Token r8 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            boolean r8 = r0.match(r8)
            if (r8 != 0) goto La7
            if (r6 <= 0) goto La7
        L32:
            org.bytedeco.javacpp.tools.TokenIndexer r8 = r10.tokens
            org.bytedeco.javacpp.tools.Token r8 = r8.get()
            r9 = 35
            java.lang.Character r9 = java.lang.Character.valueOf(r9)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            boolean r8 = r8.match(r9)
            if (r8 == 0) goto L52
            r10.macro(r2, r2)
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r10.tokens
            org.bytedeco.javacpp.tools.Token r0 = r0.get()
            goto L32
        L52:
            java.lang.Object[] r8 = new java.lang.Object[]{r1}
            boolean r8 = r0.match(r8)
            if (r8 == 0) goto L63
            if (r7 == 0) goto L60
            r7 = r3
            goto L75
        L60:
            int r6 = r6 + 1
            goto L75
        L63:
            r8 = 125(0x7d, float:1.75E-43)
            java.lang.Character r8 = java.lang.Character.valueOf(r8)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            boolean r8 = r0.match(r8)
            if (r8 == 0) goto L75
            int r6 = r6 + (-1)
        L75:
            if (r6 != 0) goto L8c
            org.bytedeco.javacpp.tools.TokenIndexer r8 = r10.tokens
            org.bytedeco.javacpp.tools.Token r8 = r8.get(r4)
            java.lang.String r9 = "catch"
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            boolean r8 = r8.match(r9)
            if (r8 == 0) goto L8c
            int r6 = r6 + 1
            r7 = r4
        L8c:
            if (r6 <= 0) goto L9f
            java.lang.StringBuilder r5 = G3.f.c(r5)
            java.lang.String r8 = r0.spacing
            r5.append(r8)
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            r5 = r0
        L9f:
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r10.tokens
            org.bytedeco.javacpp.tools.Token r0 = r0.next()
            goto L24
        La7:
            return r5
    }

    public java.lang.String commentAfter() {
            r16 = this;
            r0 = r16
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            r2 = 1
            r1.raw = r2
        L7:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            int r3 = r1.index
            r4 = -1
            r5 = 4
            if (r3 <= 0) goto L29
            org.bytedeco.javacpp.tools.Token r1 = r1.get(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r1 = r1.match(r3)
            if (r1 == 0) goto L29
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            int r3 = r1.index
            int r3 = r3 - r2
            r1.index = r3
            goto L7
        L29:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            java.lang.String r6 = ""
            r9 = r4
            r8 = r6
            r7 = 0
        L34:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            boolean r10 = r1.match(r10)
            java.lang.String r11 = "*/"
            if (r10 == 0) goto L133
            java.lang.String r10 = r1.value
            java.lang.String r1 = r1.spacing
            r12 = 10
            int r13 = r1.lastIndexOf(r12)
            int r13 = r13 + r2
            java.lang.String r14 = "/**"
            boolean r15 = r10.startsWith(r14)
            java.lang.String r2 = "//!"
            java.lang.String r4 = "///"
            if (r15 != 0) goto L6f
            java.lang.String r15 = "/*!"
            boolean r15 = r10.startsWith(r15)
            if (r15 != 0) goto L6f
            boolean r15 = r10.startsWith(r4)
            if (r15 != 0) goto L6f
            boolean r15 = r10.startsWith(r2)
            if (r15 == 0) goto L129
        L6f:
            int r15 = r10.length()
            r3 = 3
            if (r15 <= r3) goto L80
            char r3 = r10.charAt(r3)
            r15 = 60
            if (r3 == r15) goto L80
            goto L129
        L80:
            int r3 = r10.length()
            if (r3 <= r5) goto Le7
            boolean r3 = r10.startsWith(r4)
            if (r3 != 0) goto L92
            boolean r2 = r10.startsWith(r2)
            if (r2 == 0) goto Le7
        L92:
            java.lang.String r2 = r8.trim()
            int r3 = r2.indexOf(r12)
        L9a:
            java.lang.String r4 = "/*"
            boolean r7 = r2.startsWith(r4)
            if (r7 != 0) goto Lbb
            if (r3 <= 0) goto Lbb
            int r3 = r3 + 1
            int r4 = r2.length()
            if (r3 >= r4) goto Lb5
            java.lang.String r2 = r2.substring(r3)
            java.lang.String r2 = r2.trim()
            goto Lb6
        Lb5:
            r2 = r6
        Lb6:
            int r3 = r2.indexOf(r12)
            goto L9a
        Lbb:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            int r7 = r8.length()
            if (r7 == 0) goto Ld6
            boolean r7 = r8.contains(r11)
            if (r7 != 0) goto Ld6
            boolean r2 = r2.startsWith(r4)
            if (r2 != 0) goto Ld3
            goto Ld6
        Ld3:
            java.lang.String r2 = " * "
            goto Ld7
        Ld6:
            r2 = r14
        Ld7:
            r3.append(r2)
            java.lang.String r2 = r10.substring(r5)
            r3.append(r2)
            java.lang.String r10 = r3.toString()
            r7 = 1
            goto Lfd
        Le7:
            int r2 = r10.length()
            if (r2 <= r5) goto Lfd
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r14)
            java.lang.String r3 = r10.substring(r5)
            r2.append(r3)
            java.lang.String r10 = r2.toString()
        Lfd:
            if (r9 >= 0) goto L109
            boolean r2 = r10.startsWith(r14)
            if (r2 == 0) goto L109
            int r9 = r8.length()
        L109:
            java.lang.StringBuilder r2 = G3.f.c(r8)
            r3 = 0
            java.lang.String r1 = r1.substring(r3, r13)
            r2.append(r1)
            r2.append(r10)
            java.lang.String r8 = r2.toString()
            if (r9 < 0) goto L129
            boolean r1 = r8.endsWith(r11)
            if (r1 == 0) goto L129
            java.lang.String r8 = r0.commentDoc(r8, r9)
            r9 = -1
        L129:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.next()
            r2 = 1
            r4 = -1
            goto L34
        L133:
            if (r7 == 0) goto L141
            boolean r1 = r8.endsWith(r11)
            if (r1 != 0) goto L141
            java.lang.String r1 = " */"
            java.lang.String r8 = r8.concat(r1)
        L141:
            int r1 = r8.length()
            if (r1 <= 0) goto L14d
            java.lang.String r1 = "\n"
            java.lang.String r8 = r8.concat(r1)
        L14d:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            r3 = 0
            r1.raw = r3
            java.lang.String r0 = r0.commentDoc(r8, r9)
            return r0
    }

    public java.lang.String commentBefore() {
            r16 = this;
            r0 = r16
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            r2 = 1
            r1.raw = r2
        L7:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            int r3 = r1.index
            r4 = 4
            r5 = -1
            if (r3 <= 0) goto L29
            org.bytedeco.javacpp.tools.Token r1 = r1.get(r5)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r1 = r1.match(r3)
            if (r1 == 0) goto L29
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            int r3 = r1.index
            int r3 = r3 - r2
            r1.index = r3
            goto L7
        L29:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            r3 = 0
            java.lang.String r6 = ""
            r7 = r3
            r9 = r5
            r8 = r6
        L35:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            boolean r10 = r1.match(r10)
            java.lang.String r11 = " */"
            java.lang.String r12 = "*/"
            if (r10 == 0) goto L162
            java.lang.String r10 = r1.value
            java.lang.String r13 = "/**"
            boolean r14 = r10.startsWith(r13)
            java.lang.String r15 = "//!"
            java.lang.String r2 = "///"
            if (r14 != 0) goto L79
            java.lang.String r14 = "/*!"
            boolean r14 = r10.startsWith(r14)
            if (r14 != 0) goto L79
            boolean r14 = r10.startsWith(r2)
            if (r14 != 0) goto L79
            boolean r14 = r10.startsWith(r15)
            if (r14 == 0) goto L6a
            goto L79
        L6a:
            if (r7 == 0) goto L135
            boolean r2 = r8.endsWith(r12)
            if (r2 != 0) goto L135
            java.lang.String r8 = r8.concat(r11)
            r7 = r3
            goto L135
        L79:
            java.lang.String r11 = "//"
            boolean r11 = r10.startsWith(r11)
            if (r11 == 0) goto L8f
            boolean r11 = r10.contains(r12)
            if (r11 == 0) goto L8f
            if (r9 < 0) goto L8f
            java.lang.String r11 = "* /"
            java.lang.String r10 = r10.replace(r12, r11)
        L8f:
            int r11 = r10.length()
            r14 = 3
            if (r11 <= r14) goto La0
            char r11 = r10.charAt(r14)
            r4 = 60
            if (r11 != r4) goto La0
            goto L158
        La0:
            int r4 = r10.length()
            if (r4 < r14) goto L119
            boolean r4 = r10.startsWith(r2)
            if (r4 != 0) goto Lb2
            boolean r4 = r10.startsWith(r15)
            if (r4 == 0) goto L119
        Lb2:
            java.lang.String r4 = "////"
            boolean r4 = r10.startsWith(r4)
            if (r4 != 0) goto L119
            java.lang.String r4 = "///*"
            boolean r4 = r10.startsWith(r4)
            if (r4 != 0) goto L119
            java.lang.String r2 = r8.trim()
            r4 = 10
            int r7 = r2.indexOf(r4)
        Lcc:
            java.lang.String r11 = "/*"
            boolean r15 = r2.startsWith(r11)
            if (r15 != 0) goto Led
            if (r7 <= 0) goto Led
            int r7 = r7 + 1
            int r11 = r2.length()
            if (r7 >= r11) goto Le7
            java.lang.String r2 = r2.substring(r7)
            java.lang.String r2 = r2.trim()
            goto Le8
        Le7:
            r2 = r6
        Le8:
            int r7 = r2.indexOf(r4)
            goto Lcc
        Led:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r7 = r8.length()
            if (r7 == 0) goto L108
            boolean r7 = r8.contains(r12)
            if (r7 != 0) goto L108
            boolean r2 = r2.startsWith(r11)
            if (r2 != 0) goto L105
            goto L108
        L105:
            java.lang.String r2 = " * "
            goto L109
        L108:
            r2 = r13
        L109:
            r4.append(r2)
            java.lang.String r2 = r10.substring(r14)
            r4.append(r2)
            java.lang.String r10 = r4.toString()
            r7 = 1
            goto L135
        L119:
            int r4 = r10.length()
            if (r4 <= r14) goto L135
            boolean r2 = r10.startsWith(r2)
            if (r2 != 0) goto L135
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r13)
            java.lang.String r4 = r10.substring(r14)
            r2.append(r4)
            java.lang.String r10 = r2.toString()
        L135:
            if (r9 >= 0) goto L141
            boolean r2 = r10.startsWith(r13)
            if (r2 == 0) goto L141
            int r9 = r8.length()
        L141:
            java.lang.StringBuilder r2 = G3.f.c(r8)
            java.lang.String r1 = r1.spacing
            java.lang.String r8 = J3.B.a(r2, r1, r10)
            if (r9 < 0) goto L158
            boolean r1 = r8.endsWith(r12)
            if (r1 == 0) goto L158
            java.lang.String r8 = r0.commentDoc(r8, r9)
            r9 = r5
        L158:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.next()
            r2 = 1
            r4 = 4
            goto L35
        L162:
            if (r7 == 0) goto L16e
            boolean r1 = r8.endsWith(r12)
            if (r1 != 0) goto L16e
            java.lang.String r8 = r8.concat(r11)
        L16e:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            r1.raw = r3
            java.lang.String r0 = r0.commentDoc(r8, r9)
            return r0
    }

    public java.lang.String commentDoc(java.lang.String r13, int r14) {
            r12 = this;
            if (r14 < 0) goto L1d9
            int r12 = r13.length()
            if (r14 <= r12) goto La
            goto L1d9
        La:
            java.lang.String r12 = "/**"
            int r14 = r13.indexOf(r12, r14)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r13)
        L15:
            int r13 = r0.length()
            if (r14 >= r13) goto L1d4
            char r13 = r0.charAt(r14)
            int r1 = r14 + 1
            java.lang.String r2 = r0.substring(r1)
            java.lang.String r3 = "<pre>{@code"
            r4 = 96
            java.lang.String r5 = "}</pre>"
            java.lang.String r6 = " "
            java.lang.String r7 = ""
            r8 = 1
            if (r13 != r4) goto L67
            java.lang.String r9 = "``"
            boolean r9 = r2.startsWith(r9)
            if (r9 == 0) goto L67
            int r9 = r0.length()
            int r9 = r9 - r14
            r10 = 3
            if (r9 <= r10) goto L67
            int r13 = r14 + 3
            char r1 = r0.charAt(r13)
            boolean r1 = java.lang.Character.isWhitespace(r1)
            if (r1 == 0) goto L4f
            r6 = r7
        L4f:
            java.lang.String r1 = r3.concat(r6)
            r0.replace(r14, r13, r1)
            java.lang.String r13 = "```"
            int r14 = r0.indexOf(r13, r14)
            if (r14 >= 0) goto L60
            goto L1d4
        L60:
            int r13 = r14 + 3
            r0.replace(r14, r13, r5)
            goto L1d1
        L67:
            if (r13 != r4) goto L81
            java.lang.String r13 = "{@code "
            r0.replace(r14, r1, r13)
            java.lang.String r13 = "`"
            int r14 = r0.indexOf(r13, r14)
            if (r14 >= 0) goto L78
            goto L1d4
        L78:
            int r13 = r14 + 1
            java.lang.String r1 = "}"
            r0.replace(r14, r13, r1)
            goto L1d1
        L81:
            r4 = 64
            r9 = 92
            if (r13 == r9) goto L89
            if (r13 != r4) goto Lc5
        L89:
            java.lang.String r10 = "code"
            boolean r10 = r2.startsWith(r10)
            if (r10 == 0) goto Lc5
            int r1 = r14 + 5
            char r2 = r0.charAt(r1)
            boolean r2 = java.lang.Character.isWhitespace(r2)
            if (r2 == 0) goto L9e
            r6 = r7
        L9e:
            java.lang.String r2 = r3.concat(r6)
            r0.replace(r14, r1, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r13)
            java.lang.String r13 = "endcode"
            r1.append(r13)
            java.lang.String r13 = r1.toString()
            int r14 = r0.indexOf(r13, r14)
            if (r14 >= 0) goto Lbe
            goto L1d4
        Lbe:
            int r13 = r14 + 8
            r0.replace(r14, r13, r5)
            goto L1d1
        Lc5:
            if (r13 == r9) goto Lc9
            if (r13 != r4) goto L107
        Lc9:
            java.lang.String r3 = "verbatim"
            boolean r3 = r2.startsWith(r3)
            if (r3 == 0) goto L107
            int r1 = r14 + 9
            char r2 = r0.charAt(r1)
            boolean r2 = java.lang.Character.isWhitespace(r2)
            if (r2 == 0) goto Lde
            r6 = r7
        Lde:
            java.lang.String r2 = "<pre>{@literal"
            java.lang.String r2 = r2.concat(r6)
            r0.replace(r14, r1, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r13)
            java.lang.String r13 = "endverbatim"
            r1.append(r13)
            java.lang.String r13 = r1.toString()
            int r14 = r0.indexOf(r13, r14)
            if (r14 >= 0) goto L100
            goto L1d4
        L100:
            int r13 = r14 + 12
            r0.replace(r14, r13, r5)
            goto L1d1
        L107:
            r3 = 10
            r5 = 0
            if (r13 != r3) goto L15f
            int r6 = r2.length()
            if (r6 <= 0) goto L15f
            char r6 = r2.charAt(r5)
            if (r6 != r3) goto L15f
        L118:
            int r13 = r2.length()
            if (r5 >= r13) goto L127
            char r13 = r2.charAt(r5)
            if (r13 != r3) goto L127
            int r5 = r5 + 1
            goto L118
        L127:
            int r13 = r2.length()
            if (r5 >= r13) goto L149
            char r13 = r2.charAt(r5)
            boolean r13 = java.lang.Character.isWhitespace(r13)
            if (r13 == 0) goto L149
            java.lang.StringBuilder r13 = G3.f.c(r7)
            char r3 = r2.charAt(r5)
            r13.append(r3)
            java.lang.String r7 = r13.toString()
            int r5 = r5 + 1
            goto L127
        L149:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r7)
            java.lang.String r2 = "<p>"
            r13.append(r2)
            java.lang.String r13 = r13.toString()
            r0.insert(r1, r13)
            goto L1d1
        L15f:
            if (r13 == r9) goto L177
            if (r13 != r4) goto L164
            goto L177
        L164:
            r1 = 42
            if (r13 != r1) goto L1d1
            char r13 = r2.charAt(r5)
            r1 = 47
            if (r13 != r1) goto L1d1
            int r14 = r0.indexOf(r12, r14)
            if (r14 >= 0) goto L1d1
            goto L1d4
        L177:
            org.bytedeco.javacpp.tools.DocTag[] r13 = org.bytedeco.javacpp.tools.DocTag.docTags
            int r3 = r13.length
            r6 = r5
        L17b:
            if (r6 >= r3) goto L1cc
            r7 = r13[r6]
            java.util.regex.Pattern r10 = r7.pattern
            java.util.regex.Matcher r10 = r10.matcher(r2)
            boolean r11 = r10.lookingAt()
            if (r11 == 0) goto L1c9
            java.lang.StringBuffer r13 = new java.lang.StringBuffer
            r13.<init>()
            java.lang.String r2 = r7.replacement
            r10.appendReplacement(r13, r2)
            char r2 = r13.charAt(r5)
            if (r2 != r4) goto L1b0
            int r2 = r10.end()
            int r2 = r2 + r14
            int r2 = r2 + r8
            char r2 = r0.charAt(r2)
            boolean r2 = java.lang.Character.isWhitespace(r2)
            if (r2 != 0) goto L1b0
            r2 = 32
            r13.append(r2)
        L1b0:
            int r2 = r10.start()
            int r2 = r2 + r14
            int r3 = r10.end()
            int r3 = r3 + r1
            java.lang.String r1 = r13.toString()
            r0.replace(r2, r3, r1)
            int r13 = r13.length()
            int r13 = r13 - r8
            int r14 = r14 + r13
            r5 = r8
            goto L1cc
        L1c9:
            int r6 = r6 + 1
            goto L17b
        L1cc:
            if (r5 != 0) goto L1d1
            r0.setCharAt(r14, r9)
        L1d1:
            int r14 = r14 + r8
            goto L15
        L1d4:
            java.lang.String r12 = r0.toString()
            return r12
        L1d9:
            return r13
    }

    public void containers(org.bytedeco.javacpp.tools.Context r52, org.bytedeco.javacpp.tools.DeclarationList r53) throws org.bytedeco.javacpp.tools.ParserException {
            r51 = this;
            r0 = r51
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            org.bytedeco.javacpp.tools.InfoMap r3 = r0.infoMap
            java.lang.String r4 = "basic/containers"
            java.util.List r3 = r3.get(r4)
            java.util.Iterator r3 = r3.iterator()
        L13:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L29
            java.lang.Object r4 = r3.next()
            org.bytedeco.javacpp.tools.Info r4 = (org.bytedeco.javacpp.tools.Info) r4
            java.lang.String[] r4 = r4.cppTypes
            java.util.List r4 = java.util.Arrays.asList(r4)
            r2.addAll(r4)
            goto L13
        L29:
            java.util.Iterator r2 = r2.iterator()
        L2d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L12ba
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r4.<init>()
            org.bytedeco.javacpp.tools.InfoMap r5 = r0.leafInfoMap
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "const "
            r6.<init>(r7)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            java.util.List r5 = r5.get(r6)
            r4.addAll(r5)
            org.bytedeco.javacpp.tools.InfoMap r5 = r0.leafInfoMap
            java.util.List r5 = r5.get(r3)
            r4.addAll(r5)
            java.util.Iterator r4 = r4.iterator()
        L62:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L12b4
            java.lang.Object r5 = r4.next()
            org.bytedeco.javacpp.tools.Info r5 = (org.bytedeco.javacpp.tools.Info) r5
            org.bytedeco.javacpp.tools.Declaration r6 = new org.bytedeco.javacpp.tools.Declaration
            r6.<init>()
            r8 = 0
            if (r5 == 0) goto L88
            boolean r9 = r5.skip
            if (r9 != 0) goto L88
            boolean r9 = r5.define
            if (r9 == 0) goto L88
            java.lang.String[] r9 = r5.cppNames
            r9 = r9[r8]
            boolean r9 = r9.contains(r3)
            if (r9 != 0) goto L94
        L88:
            r1 = r53
            r27 = r2
            r45 = r3
            r28 = r4
            r22 = r7
            goto L1299
        L94:
            java.lang.String r9 = r3.toLowerCase()
            java.lang.String r10 = "optional"
            boolean r9 = r9.endsWith(r10)
            java.lang.String r10 = "pair"
            java.lang.String r11 = "function"
            java.lang.String r12 = "tuple"
            if (r9 != 0) goto Ld3
            java.lang.String r9 = r3.toLowerCase()
            java.lang.String r14 = "variant"
            boolean r9 = r9.endsWith(r14)
            if (r9 != 0) goto Ld3
            java.lang.String r9 = r3.toLowerCase()
            boolean r9 = r9.endsWith(r12)
            if (r9 != 0) goto Ld3
            java.lang.String r9 = r3.toLowerCase()
            boolean r9 = r9.endsWith(r11)
            if (r9 != 0) goto Ld3
            java.lang.String r9 = r3.toLowerCase()
            boolean r9 = r9.endsWith(r10)
            if (r9 == 0) goto Ld1
            goto Ld3
        Ld1:
            r9 = 1
            goto Ld4
        Ld3:
            r9 = r8
        Ld4:
            java.lang.String r14 = r3.toLowerCase()
            java.lang.String r15 = "string"
            boolean r14 = r14.endsWith(r15)
            java.lang.String[] r15 = r5.cppNames
            r15 = r15[r8]
            boolean r15 = r15.startsWith(r7)
            r16 = r15 ^ 1
            r17 = r8
            org.bytedeco.javacpp.tools.Parser r8 = new org.bytedeco.javacpp.tools.Parser
            r18 = 1
            java.lang.String[] r13 = r5.cppNames
            r13 = r13[r17]
            r8.<init>(r0, r13)
            r13 = r52
            org.bytedeco.javacpp.tools.Type r8 = r8.type(r13)
            r27 = r2
            org.bytedeco.javacpp.tools.Type[] r2 = r8.arguments
            if (r2 == 0) goto L1291
            r28 = r4
            int r4 = r2.length
            if (r4 == 0) goto L128b
            r4 = r2[r17]
            if (r4 == 0) goto L128b
            int r4 = r2.length
            int r4 = r4 + (-1)
            r4 = r2[r4]
            if (r4 != 0) goto L117
        L111:
            r2 = r27
            r4 = r28
            goto L62
        L117:
            int r4 = r2.length
            r19 = r2
            java.lang.String r2 = "long"
            r20 = r9
            r9 = r18
            if (r4 <= r9) goto L135
            r4 = r19[r9]
            java.lang.String r4 = r4.javaName
            int r4 = r4.length()
            if (r4 <= 0) goto L135
            org.bytedeco.javacpp.tools.Type[] r4 = r8.arguments
            r16 = r4[r17]
            r4 = r4[r9]
            r19 = r17
            goto L158
        L135:
            org.bytedeco.javacpp.tools.Type[] r4 = r8.arguments
            int r4 = r4.length
            if (r4 != r9) goto L13c
            r4 = r9
            goto L13e
        L13c:
            r4 = r17
        L13e:
            r4 = r16 & r4
            r16 = r4
            org.bytedeco.javacpp.tools.Type r4 = new org.bytedeco.javacpp.tools.Type
            r4.<init>()
            r4.value = r9
            java.lang.String r9 = "size_t"
            r4.cppName = r9
            r4.javaName = r2
            org.bytedeco.javacpp.tools.Type[] r9 = r8.arguments
            r9 = r9[r17]
            r19 = r16
            r16 = r4
            r4 = r9
        L158:
            java.lang.String r9 = r4.javaName
            r21 = r9
            java.lang.String r9 = ""
            java.lang.String r22 = "iterator"
            java.lang.String r23 = "first"
            java.lang.String r24 = "second"
            if (r21 == 0) goto L25e
            int r21 = r21.length()
            if (r21 == 0) goto L25e
            java.lang.String r13 = r3.toLowerCase()
            r29 = r14
            java.lang.String r14 = "bitset"
            boolean r13 = r13.endsWith(r14)
            if (r13 == 0) goto L17c
            goto L260
        L17c:
            java.lang.String r13 = r3.toLowerCase()
            java.lang.String r14 = "dict"
            boolean r13 = r13.endsWith(r14)
            if (r13 == 0) goto L1a9
            java.lang.String r11 = "(function = \"operator []\")"
            java.lang.String r22 = "Iterator"
            java.lang.String r23 = "key()"
            java.lang.String r24 = "value()"
            r14 = r11
            r34 = r15
            r12 = r16
            r16 = r17
            r31 = r16
            r30 = r19
            r33 = r30
            r11 = r20
            r13 = r22
            r15 = r23
            r35 = r24
            r32 = 1
            goto L274
        L1a9:
            java.lang.String r13 = r3.toLowerCase()
            java.lang.String r14 = "list"
            boolean r13 = r13.endsWith(r14)
            java.lang.String r14 = "(function = \"at\")"
            if (r13 != 0) goto L222
            java.lang.String r13 = r3.toLowerCase()
            r21 = r14
            java.lang.String r14 = "optional"
            boolean r13 = r13.endsWith(r14)
            if (r13 != 0) goto L224
            java.lang.String r13 = r3.toLowerCase()
            java.lang.String r14 = "variant"
            boolean r13 = r13.endsWith(r14)
            if (r13 != 0) goto L224
            java.lang.String r13 = r3.toLowerCase()
            boolean r13 = r13.endsWith(r12)
            if (r13 != 0) goto L224
            java.lang.String r13 = r3.toLowerCase()
            boolean r13 = r13.endsWith(r11)
            if (r13 != 0) goto L224
            java.lang.String r13 = r3.toLowerCase()
            java.lang.String r14 = "set"
            boolean r13 = r13.endsWith(r14)
            if (r13 == 0) goto L1f2
            goto L224
        L1f2:
            if (r15 != 0) goto L20f
            if (r19 != 0) goto L20f
            r14 = r9
            r34 = r15
            r12 = r16
            r16 = r17
            r31 = r16
            r32 = r31
            r30 = r19
            r33 = r30
        L205:
            r11 = r20
        L207:
            r13 = r22
            r15 = r23
            r35 = r24
            goto L274
        L20f:
            r34 = r15
            r12 = r16
            r16 = r17
            r31 = r16
            r32 = r31
            r30 = r19
            r33 = r30
            r11 = r20
            r14 = r21
            goto L207
        L222:
            r21 = r14
        L224:
            org.bytedeco.javacpp.tools.Type[] r13 = r8.arguments
            int r13 = r13.length
            r14 = 1
            if (r13 <= r14) goto L22c
            r4 = r16
        L22c:
            java.lang.String r13 = r3.toLowerCase()
            java.lang.String r14 = "list"
            boolean r13 = r13.endsWith(r14)
            java.lang.String r14 = r3.toLowerCase()
            boolean r12 = r14.endsWith(r12)
            java.lang.String r14 = r3.toLowerCase()
            boolean r11 = r14.endsWith(r11)
            r16 = r11
            r31 = r12
            r33 = r13
            r34 = r15
            r30 = r17
            r32 = r30
            r11 = r20
            r14 = r21
            r13 = r22
            r15 = r23
            r35 = r24
            r12 = 0
            goto L274
        L25e:
            r29 = r14
        L260:
            java.lang.String r11 = "boolean"
            r4.javaName = r11
            r14 = r9
            r34 = r15
            r12 = r16
            r16 = r17
            r30 = r16
            r31 = r30
            r32 = r31
            r33 = r19
            goto L205
        L274:
            java.lang.String r1 = r4.cppName
            boolean r1 = r1.startsWith(r3)
            if (r1 == 0) goto L29d
            org.bytedeco.javacpp.tools.InfoMap r1 = r0.leafInfoMap
            r36 = r15
            java.lang.String r15 = r4.cppName
            r37 = r13
            r13 = r17
            java.util.List r1 = r1.get(r15, r13)
            int r1 = r1.size()
            if (r1 != 0) goto L2a3
            int r11 = r11 + 1
            org.bytedeco.javacpp.tools.Type[] r1 = r4.arguments
            r4 = r1[r13]
            r17 = r13
            r15 = r36
            r13 = r37
            goto L274
        L29d:
            r37 = r13
            r36 = r15
            r13 = r17
        L2a3:
            java.lang.String r1 = r4.cppName
            java.lang.String r15 = "<"
            int r1 = r1.indexOf(r15)
            java.lang.String r15 = r3.toLowerCase()
            boolean r15 = r15.endsWith(r10)
            if (r15 == 0) goto L2be
            org.bytedeco.javacpp.tools.Type[] r1 = r8.arguments
            r10 = r1[r13]
            r18 = 1
            r1 = r1[r18]
            goto L2dd
        L2be:
            r18 = 1
            if (r11 <= 0) goto L2db
            if (r1 < 0) goto L2db
            java.lang.String r15 = r4.cppName
            java.lang.String r1 = r15.substring(r13, r1)
            java.lang.String r1 = r1.toLowerCase()
            boolean r1 = r1.endsWith(r10)
            if (r1 == 0) goto L2db
            org.bytedeco.javacpp.tools.Type[] r1 = r4.arguments
            r10 = r1[r13]
            r1 = r1[r18]
            goto L2dd
        L2db:
            r1 = 0
            r10 = 0
        L2dd:
            java.lang.String r13 = "\n"
            if (r16 == 0) goto L374
            java.lang.String r15 = r4.cppName
            r38 = r3
            r3 = 40
            int r3 = r15.indexOf(r3)
            org.bytedeco.javacpp.tools.InfoMap r15 = r0.infoMap
            r39 = r14
            java.lang.String r14 = r4.cppName
            r40 = r2
            r2 = 0
            org.bytedeco.javacpp.tools.Info r14 = r15.getFirst(r14, r2)
            if (r14 == 0) goto L308
            java.lang.String[] r14 = r14.pointerTypes
            if (r14 == 0) goto L308
            int r15 = r14.length
            if (r15 <= 0) goto L308
            r15 = r14[r2]
            r4.javaName = r15
            r4.javaNames = r14
            goto L30d
        L308:
            r4.javaName = r9
            r2 = 0
            r4.javaNames = r2
        L30d:
            org.bytedeco.javacpp.tools.Parser r2 = new org.bytedeco.javacpp.tools.Parser
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "typedef "
            r14.<init>(r15)
            java.lang.String r15 = r4.cppName
            r41 = r9
            r9 = 0
            java.lang.String r15 = r15.substring(r9, r3)
            r14.append(r15)
            java.lang.String r9 = "(*"
            r14.append(r9)
            java.lang.String r9 = r4.javaName
            r14.append(r9)
            java.lang.String r9 = ")"
            r14.append(r9)
            java.lang.String r9 = r4.cppName
            java.lang.String r3 = r9.substring(r3)
            r14.append(r3)
            java.lang.String r3 = r14.toString()
            r2.<init>(r0, r3)
            java.lang.String r3 = r8.javaName
            r25 = 0
            r26 = 1
            r22 = -1
            r23 = 0
            r24 = 0
            r20 = r52
            r19 = r2
            r21 = r3
            org.bytedeco.javacpp.tools.Declarator r2 = r19.declarator(r20, r21, r22, r23, r24, r25, r26)
            org.bytedeco.javacpp.tools.Type r3 = r2.type
            java.lang.String r3 = r3.javaName
            r4.javaName = r3
            org.bytedeco.javacpp.tools.Declaration r3 = r2.definition
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r13)
            org.bytedeco.javacpp.tools.Declaration r14 = r2.definition
            java.lang.String r14 = r14.text
            r9.append(r14)
            java.lang.String r9 = r9.toString()
            r3.text = r9
            r6.declarator = r2
            goto L37c
        L374:
            r40 = r2
            r38 = r3
            r41 = r9
            r39 = r14
        L37c:
            java.util.ArrayList r2 = new java.util.ArrayList
            org.bytedeco.javacpp.tools.Type[] r3 = r8.arguments
            int r3 = r3.length
            r9 = 4
            int r3 = r3 + r9
            r2.<init>(r3)
            org.bytedeco.javacpp.tools.Type[] r3 = new org.bytedeco.javacpp.tools.Type[]{r10, r1, r12, r4}
            java.util.List r3 = java.util.Arrays.asList(r3)
            r2.addAll(r3)
            org.bytedeco.javacpp.tools.Type[] r3 = r8.arguments
            java.util.List r3 = java.util.Arrays.asList(r3)
            r2.addAll(r3)
            java.util.Iterator r2 = r2.iterator()
        L39e:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L468
            java.lang.Object r3 = r2.next()
            org.bytedeco.javacpp.tools.Type r3 = (org.bytedeco.javacpp.tools.Type) r3
            if (r3 != 0) goto L3ad
            goto L39e
        L3ad:
            java.lang.String r14 = r3.annotations
            if (r14 == 0) goto L3b7
            int r14 = r14.length()
            if (r14 != 0) goto L3de
        L3b7:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            boolean r15 = r3.constValue
            if (r15 == 0) goto L3c3
            java.lang.String r15 = "@Const "
            goto L3c5
        L3c3:
            r15 = r41
        L3c5:
            r14.append(r15)
            int r15 = r3.indirections
            if (r15 != 0) goto L3d3
            boolean r15 = r3.value
            if (r15 != 0) goto L3d3
            java.lang.String r15 = "@ByRef "
            goto L3d5
        L3d3:
            r15 = r41
        L3d5:
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            r3.annotations = r14
        L3de:
            org.bytedeco.javacpp.tools.InfoMap r14 = r0.infoMap
            java.lang.String r15 = r3.cppName
            org.bytedeco.javacpp.tools.Info r14 = r14.getFirst(r15)
            if (r14 == 0) goto L465
            boolean r14 = r14.cast
            if (r14 == 0) goto L465
            java.lang.String r14 = r3.annotations
            java.lang.String r15 = "@Cast"
            boolean r14 = r14.contains(r15)
            if (r14 != 0) goto L465
            java.lang.String r14 = r3.javaName
            java.lang.String r15 = "@Cast"
            boolean r14 = r14.contains(r15)
            if (r14 != 0) goto L465
            java.lang.String r14 = r3.cppName
            boolean r15 = r3.constValue
            if (r15 == 0) goto L410
            boolean r15 = r14.startsWith(r7)
            if (r15 != 0) goto L410
            java.lang.String r14 = r7.concat(r14)
        L410:
            int r15 = r3.indirections
            if (r15 <= 0) goto L422
            r15 = 0
        L415:
            int r9 = r3.indirections
            if (r15 >= r9) goto L42c
            java.lang.String r9 = "*"
            java.lang.String r14 = A.c.d(r14, r9)
            int r15 = r15 + 1
            goto L415
        L422:
            boolean r9 = r3.value
            if (r9 != 0) goto L42c
            java.lang.String r9 = "*"
            java.lang.String r14 = A.c.d(r14, r9)
        L42c:
            boolean r9 = r3.reference
            if (r9 == 0) goto L436
            java.lang.String r9 = "&"
            java.lang.String r14 = A.c.d(r14, r9)
        L436:
            boolean r9 = r3.rvalue
            if (r9 == 0) goto L440
            java.lang.String r9 = "&&"
            java.lang.String r14 = A.c.d(r14, r9)
        L440:
            boolean r9 = r3.constPointer
            if (r9 == 0) goto L452
            java.lang.String r9 = " const"
            boolean r9 = r14.endsWith(r9)
            if (r9 != 0) goto L452
            java.lang.String r9 = " const"
            java.lang.String r14 = r14.concat(r9)
        L452:
            java.lang.String r9 = "@Cast(\""
            java.lang.String r15 = "\") "
            java.lang.StringBuilder r9 = H.C1151a.h(r9, r14, r15)
            java.lang.String r14 = r3.annotations
            r9.append(r14)
            java.lang.String r9 = r9.toString()
            r3.annotations = r9
        L465:
            r9 = 4
            goto L39e
        L468:
            r3 = r41
            r2 = 0
        L46b:
            int r9 = r11 + (-1)
            if (r2 >= r9) goto L478
            java.lang.String r9 = "[]"
            java.lang.String r3 = A.c.d(r3, r9)
            int r2 = r2 + 1
            goto L46b
        L478:
            java.lang.String r2 = r8.javaName
            r9 = 32
            int r2 = r2.lastIndexOf(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r14 = r8.annotations
            r9.append(r14)
            java.lang.String r14 = r8.javaName
            r18 = 1
            int r2 = r2 + 1
            r15 = 0
            java.lang.String r14 = r14.substring(r15, r2)
            r9.append(r14)
            java.lang.String r9 = r9.toString()
            r8.annotations = r9
            java.lang.String r9 = r8.javaName
            java.lang.String r2 = r9.substring(r2)
            r8.javaName = r2
            org.bytedeco.javacpp.tools.Type r9 = new org.bytedeco.javacpp.tools.Type
            r9.<init>(r2)
            r6.type = r9
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r9 = r6.text
            r2.append(r9)
            if (r11 != 0) goto L4bc
            java.lang.String r9 = "\n@NoOffset "
            goto L4bd
        L4bc:
            r9 = r13
        L4bd:
            r2.append(r9)
            java.lang.String r9 = "@Name(\""
            r2.append(r9)
            java.lang.String r9 = r8.cppName
            r2.append(r9)
            java.lang.String r9 = "\") public static class "
            r2.append(r9)
            java.lang.String r9 = r8.javaName
            r2.append(r9)
            java.lang.String r9 = " extends Pointer {\n    static { Loader.load(); }\n    /** Pointer cast constructor. Invokes {@link Pointer#Pointer(Pointer)}. */\n    public "
            r2.append(r9)
            java.lang.String r9 = r8.javaName
            java.lang.String r14 = "(Pointer p) { super(p); }\n"
            java.lang.String r2 = J3.B.a(r2, r9, r14)
            r6.text = r2
            boolean r2 = r5.purify
            java.lang.String r14 = "("
            java.lang.String r15 = ");\n"
            java.lang.String r9 = ", "
            r21 = r2
            java.lang.String r2 = "    public "
            if (r34 != 0) goto L5b1
            if (r21 != 0) goto L5b1
            if (r11 == 0) goto L50a
            r22 = r7
            org.bytedeco.javacpp.tools.Type[] r7 = r8.arguments
            int r7 = r7.length
            r23 = r5
            r5 = 1
            if (r7 != r5) goto L502
            if (r12 == 0) goto L502
            goto L50e
        L502:
            r25 = r1
        L504:
            r26 = r10
            r24 = r13
            goto L5b9
        L50a:
            r23 = r5
            r22 = r7
        L50e:
            if (r10 == 0) goto L502
            if (r1 == 0) goto L502
            java.lang.String[] r5 = r10.javaNames
            if (r5 == 0) goto L51d
            java.lang.String[] r5 = removeDuplicates(r5)
            r17 = 0
            goto L527
        L51d:
            r5 = 1
            java.lang.String[] r7 = new java.lang.String[r5]
            java.lang.String r5 = r10.javaName
            r17 = 0
            r7[r17] = r5
            r5 = r7
        L527:
            java.lang.String[] r7 = r1.javaNames
            if (r7 == 0) goto L530
            java.lang.String[] r7 = removeDuplicates(r7)
            goto L538
        L530:
            r7 = 1
            java.lang.String[] r0 = new java.lang.String[r7]
            java.lang.String r7 = r1.javaName
            r0[r17] = r7
            r7 = r0
        L538:
            java.lang.StringBuilder r0 = G3.f.c(r3)
            if (r11 <= 0) goto L547
            java.lang.String r24 = "[]"
            r50 = r24
            r24 = r13
            r13 = r50
            goto L54b
        L547:
            r24 = r13
            r13 = r41
        L54b:
            r0.append(r13)
            java.lang.String r0 = r0.toString()
            r25 = r1
            r13 = 0
        L555:
            int r1 = r5.length
            if (r13 < r1) goto L564
            int r1 = r7.length
            if (r13 >= r1) goto L55c
            goto L564
        L55c:
            r42 = r3
            r26 = r10
            r10 = r40
            goto L72e
        L564:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r26 = r10
            java.lang.String r10 = r6.text
            r1.append(r10)
            r1.append(r2)
            java.lang.String r10 = r8.javaName
            r1.append(r10)
            r1.append(r14)
            int r10 = r5.length
            r18 = 1
            int r10 = r10 + (-1)
            int r10 = java.lang.Math.min(r13, r10)
            r10 = r5[r10]
            r42 = r5
            java.lang.String r5 = " firstValue, "
            T1.a.a(r1, r10, r0, r5)
            int r5 = r7.length
            int r5 = r5 + (-1)
            int r5 = java.lang.Math.min(r13, r5)
            r5 = r7[r5]
            java.lang.String r10 = " secondValue) { this("
            T1.a.a(r1, r5, r0, r10)
            if (r11 <= 0) goto L5a0
            java.lang.String r5 = "Math.min(firstValue.length, secondValue.length)"
            goto L5a2
        L5a0:
            r5 = r41
        L5a2:
            java.lang.String r10 = "); put(firstValue, secondValue); }\n"
            java.lang.String r1 = J3.B.a(r1, r5, r10)
            r6.text = r1
            int r13 = r13 + 1
            r10 = r26
            r5 = r42
            goto L555
        L5b1:
            r25 = r1
            r23 = r5
            r22 = r7
            goto L504
        L5b9:
            if (r30 == 0) goto L64c
            if (r21 != 0) goto L64c
            if (r26 != 0) goto L64c
            if (r25 != 0) goto L64c
            java.lang.String[] r0 = r4.javaNames
            if (r0 == 0) goto L5ca
            java.lang.String[] r0 = removeDuplicates(r0)
            goto L5d3
        L5ca:
            r5 = 1
            java.lang.String[] r0 = new java.lang.String[r5]
            java.lang.String r1 = r4.javaName
            r17 = 0
            r0[r17] = r1
        L5d3:
            int r1 = r0.length
            r5 = 0
        L5d5:
            if (r5 >= r1) goto L646
            r7 = r0[r5]
            r10 = 2
            if (r11 >= r10) goto L60d
            java.lang.String r10 = "int"
            boolean r10 = r7.equals(r10)
            if (r10 != 0) goto L60d
            r10 = r40
            boolean r13 = r7.equals(r10)
            if (r13 != 0) goto L608
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r40 = r0
            java.lang.String r0 = r6.text
            r13.append(r0)
            r13.append(r2)
            java.lang.String r0 = r8.javaName
            r42 = r1
            java.lang.String r1 = " value) { this(1); put(0, value); }\n"
            java.lang.String r0 = I3.C1283d.e(r13, r0, r14, r7, r1)
            r6.text = r0
            goto L613
        L608:
            r40 = r0
            r42 = r1
            goto L613
        L60d:
            r42 = r1
            r10 = r40
            r40 = r0
        L613:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r6.text
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = r8.javaName
            r0.append(r1)
            r0.append(r14)
            java.lang.String r1 = desugarVarargs(r7)
            r0.append(r1)
            r0.append(r3)
            java.lang.String r1 = " ... array) { this(array.length); put(array); }\n"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r6.text = r0
            int r5 = r5 + 1
            r0 = r40
            r1 = r42
            r40 = r10
            goto L5d5
        L646:
            r10 = r40
        L648:
            r42 = r3
            goto L72e
        L64c:
            r10 = r40
            if (r12 != 0) goto L648
            if (r11 != 0) goto L648
            if (r34 != 0) goto L648
            if (r21 != 0) goto L648
            org.bytedeco.javacpp.tools.Type[] r0 = r8.arguments
            int r1 = r0.length
            r40 = r0
            r42 = r3
            r0 = r41
            r3 = r0
            r13 = r3
            r5 = 0
            r7 = 0
        L663:
            if (r5 >= r1) goto L710
            r43 = r1
            r1 = r40[r5]
            if (r31 == 0) goto L6a3
            java.lang.StringBuilder r13 = A.e.e(r13, r3)
            r44 = r5
            java.lang.String r5 = r1.annotations
            r13.append(r5)
            java.lang.String r1 = r1.javaName
            r13.append(r1)
            java.lang.String r1 = " value"
            r13.append(r1)
            r13.append(r7)
            java.lang.String r13 = r13.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = "value"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = r1.toString()
            int r7 = r7 + 1
            r3 = r9
            goto L70a
        L6a3:
            r44 = r5
            java.lang.String[] r5 = r1.javaNames
            if (r5 == 0) goto L6b1
            java.lang.String[] r1 = removeDuplicates(r5)
            r45 = r3
            r5 = 1
            goto L6bd
        L6b1:
            r45 = r3
            r5 = 1
            java.lang.String[] r3 = new java.lang.String[r5]
            java.lang.String r1 = r1.javaName
            r17 = 0
            r3[r17] = r1
            r1 = r3
        L6bd:
            int r3 = r1.length
            r18 = r5
            r5 = 0
        L6c1:
            if (r5 >= r3) goto L706
            r46 = r1
            r1 = r46[r5]
            r47 = r3
            r3 = 32
            int r3 = r1.indexOf(r3)
            int r3 = r3 + 1
            java.lang.String r3 = r1.substring(r3)
            r48 = r5
            java.lang.String r5 = "Pointer"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L6f9
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = r6.text
            r3.append(r5)
            r3.append(r2)
            java.lang.String r5 = r8.javaName
            r49 = r7
            java.lang.String r7 = " value) { this(); put(value); }\n"
            java.lang.String r1 = I3.C1283d.e(r3, r5, r14, r1, r7)
            r6.text = r1
            goto L6fb
        L6f9:
            r49 = r7
        L6fb:
            int r5 = r48 + 1
            r1 = r46
            r3 = r47
            r7 = r49
            r18 = 1
            goto L6c1
        L706:
            r49 = r7
            r3 = r45
        L70a:
            int r5 = r44 + 1
            r1 = r43
            goto L663
        L710:
            if (r31 == 0) goto L72e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r6.text
            r1.append(r3)
            r1.append(r2)
            java.lang.String r3 = r8.javaName
            java.lang.String r5 = ") { allocate("
            G4.A.c(r1, r3, r14, r13, r5)
            java.lang.String r3 = "); }\n    private native void allocate("
            java.lang.String r0 = I3.C1283d.e(r1, r0, r3, r13, r15)
            r6.text = r0
        L72e:
            if (r21 != 0) goto L7d3
            if (r29 == 0) goto L763
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ", ("
            r0.<init>(r1)
            java.lang.String r1 = r4.javaName
            java.lang.String r1 = removeAnnotations(r1)
            r0.append(r1)
            java.lang.String r1 = ")0"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r9)
            java.lang.String r3 = r4.javaName
            java.lang.String r3 = removeAnnotations(r3)
            r1.append(r3)
            java.lang.String r3 = " value"
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            goto L766
        L763:
            r0 = r41
            r1 = r0
        L766:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = r6.text
            r3.append(r5)
            r3.append(r2)
            java.lang.String r5 = r8.javaName
            r3.append(r5)
            java.lang.String r5 = "()       { allocate();  }\n"
            r3.append(r5)
            if (r30 != 0) goto L782
            r0 = r41
            goto L791
        L782:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r2)
            java.lang.String r7 = r8.javaName
            java.lang.String r13 = "(long n) { allocate(n"
            java.lang.String r14 = "); }\n"
            java.lang.String r0 = I3.C1283d.e(r5, r7, r13, r0, r14)
        L791:
            r3.append(r0)
            java.lang.String r0 = "    private native void allocate();\n"
            r3.append(r0)
            if (r30 != 0) goto L79e
            r0 = r41
            goto L7a4
        L79e:
            java.lang.String r0 = "    private native void allocate(@Cast(\"size_t\") long n"
            java.lang.String r0 = F9.j.c(r0, r1, r15)
        L7a4:
            r3.append(r0)
            if (r34 == 0) goto L7ac
            java.lang.String r0 = "\n\n"
            goto L7ca
        L7ac:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "    public native @Name(\"operator =\") @ByRef "
            r0.<init>(r1)
            java.lang.String r1 = r8.javaName
            r0.append(r1)
            java.lang.String r1 = " put(@ByRef "
            r0.append(r1)
            java.lang.String r1 = r8.annotations
            r0.append(r1)
            java.lang.String r1 = r8.javaName
            java.lang.String r5 = " x);\n\n"
            java.lang.String r0 = J3.B.a(r0, r1, r5)
        L7ca:
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r6.text = r0
        L7d3:
            r0 = 0
        L7d4:
            if (r0 >= r11) goto L87c
            if (r0 <= 0) goto L7f2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "@Index("
            r1.<init>(r3)
            r5 = 1
            if (r0 <= r5) goto L7e9
            java.lang.String r3 = "value = "
            java.lang.String r3 = J3.C1358q.d(r0, r3, r9)
            goto L7eb
        L7e9:
            r3 = r41
        L7eb:
            java.lang.String r5 = "function = \"at\") "
            java.lang.String r1 = J3.B.a(r1, r3, r5)
            goto L7f4
        L7f2:
            r1 = r41
        L7f4:
            r5 = r41
            r7 = r5
            r13 = r7
            r3 = 0
        L7f9:
            if (r12 == 0) goto L834
            if (r3 >= r0) goto L834
            java.lang.StringBuilder r5 = A.e.e(r5, r13)
            java.lang.String r14 = r12.annotations
            r5.append(r14)
            java.lang.String r14 = r12.javaName
            r5.append(r14)
            java.lang.String r14 = " "
            r5.append(r14)
            int r14 = r3 + 105
            char r14 = (char) r14
            r5.append(r14)
            java.lang.String r5 = r5.toString()
            r21 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r7)
            r0.append(r13)
            r0.append(r14)
            java.lang.String r7 = r0.toString()
            int r3 = r3 + 1
            r13 = r9
            r0 = r21
            goto L7f9
        L834:
            r21 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = r6.text
            java.lang.String r14 = "    public boolean empty("
            r29 = r4
            java.lang.String r4 = ") { return size("
            G4.A.c(r0, r3, r14, r5, r4)
            java.lang.String r3 = ") == 0; }\n    public native "
            java.lang.String r4 = "long size("
            G4.A.c(r0, r7, r3, r1, r4)
            r0.append(r5)
            r0.append(r15)
            if (r30 != 0) goto L858
            r1 = r41
            goto L86d
        L858:
            java.lang.String r3 = "    public void clear("
            java.lang.String r4 = ") { resize("
            java.lang.StringBuilder r3 = A6.m.b(r3, r5, r4, r7, r13)
            java.lang.String r4 = "0); }\n    public native "
            java.lang.String r7 = "void resize("
            G4.A.c(r3, r4, r1, r7, r5)
            java.lang.String r1 = "@Cast(\"size_t\") long n);\n"
            java.lang.String r1 = J3.B.a(r3, r13, r1)
        L86d:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r6.text = r0
            int r0 = r21 + 1
            r4 = r29
            goto L7d4
        L87c:
            r29 = r4
            r1 = r41
            r3 = r1
            r0 = 0
        L882:
            if (r12 == 0) goto L8a7
            if (r0 >= r11) goto L8a7
            java.lang.StringBuilder r1 = A.e.e(r1, r3)
            java.lang.String r3 = r12.annotations
            r1.append(r3)
            java.lang.String r3 = r12.javaName
            r1.append(r3)
            java.lang.String r3 = " "
            r1.append(r3)
            int r3 = r0 + 105
            char r3 = (char) r3
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            int r0 = r0 + 1
            r3 = r9
            goto L882
        L8a7:
            java.lang.String r0 = "}\n"
            java.lang.String r4 = "array"
            java.lang.String r5 = " public native "
            java.lang.String r7 = " put("
            if (r11 == 0) goto L8c2
            if (r12 == 0) goto L8b4
            goto L8c2
        L8b4:
            r40 = r0
            r21 = r9
            r0 = r26
            r9 = r39
            r26 = r4
            r4 = r25
            goto L9df
        L8c2:
            if (r26 == 0) goto L8b4
            if (r25 == 0) goto L8b4
            if (r11 != 0) goto L8cb
            java.lang.String r10 = "@MemberGetter "
            goto L8e4
        L8cb:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r13 = "@Index("
            r10.<init>(r13)
            r14 = 1
            if (r11 <= r14) goto L8dc
            java.lang.String r13 = "value = "
            java.lang.String r13 = J3.C1358q.d(r11, r13, r9)
            goto L8de
        L8dc:
            r13 = r41
        L8de:
            java.lang.String r14 = "function = \"at\") "
            java.lang.String r10 = J3.B.a(r10, r13, r14)
        L8e4:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = r6.text
            r21 = r9
            java.lang.String r9 = "\n    "
            r40 = r0
            java.lang.String r0 = "public native "
            G4.A.c(r13, r14, r9, r10, r0)
            r0 = r26
            java.lang.String r9 = r0.annotations
            r13.append(r9)
            java.lang.String r9 = r0.javaName
            java.lang.String r14 = " first("
            r26 = r4
            java.lang.String r4 = "); public native "
            G4.A.c(r13, r9, r14, r1, r4)
            java.lang.String r4 = r8.javaName
            java.lang.String r9 = " first("
            G4.A.c(r13, r4, r9, r1, r3)
            java.lang.String r4 = r0.javaName
            java.lang.String r4 = removeAnnotations(r4)
            r13.append(r4)
            java.lang.String r4 = " first);\n    "
            r13.append(r4)
            r13.append(r10)
            java.lang.String r4 = "public native "
            r13.append(r4)
            r4 = r25
            java.lang.String r9 = r4.annotations
            r13.append(r9)
            java.lang.String r9 = r4.javaName
            java.lang.String r10 = " second("
            java.lang.String r14 = ");  public native "
            G4.A.c(r13, r9, r10, r1, r14)
            java.lang.String r9 = r8.javaName
            java.lang.String r10 = " second("
            G4.A.c(r13, r9, r10, r1, r3)
            java.lang.String r9 = r4.javaName
            java.lang.String r9 = removeAnnotations(r9)
            r13.append(r9)
            java.lang.String r9 = " second);\n"
            r13.append(r9)
            java.lang.String r9 = r13.toString()
            r6.text = r9
            java.lang.String[] r9 = r0.javaNames
            java.lang.String[] r9 = removeDuplicates(r9)
            r0.javaNames = r9
            java.lang.String[] r9 = r4.javaNames
            java.lang.String[] r9 = removeDuplicates(r9)
            r4.javaNames = r9
            r9 = 1
        L961:
            if (r34 != 0) goto L996
            java.lang.String[] r10 = r0.javaNames
            if (r10 == 0) goto L996
            int r10 = r10.length
            if (r9 >= r10) goto L996
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r13 = r6.text
            java.lang.String r14 = "    @MemberSetter @Index"
            r25 = r9
            r9 = r39
            G4.A.c(r10, r13, r14, r9, r5)
            java.lang.String r13 = r8.javaName
            java.lang.String r14 = " first("
            G4.A.c(r10, r13, r14, r1, r3)
            java.lang.String r13 = r0.annotations
            r10.append(r13)
            java.lang.String[] r13 = r0.javaNames
            r13 = r13[r25]
            java.lang.String r14 = " first);\n"
            java.lang.String r10 = J3.B.a(r10, r13, r14)
            r6.text = r10
            int r10 = r25 + 1
            r9 = r10
            goto L961
        L996:
            r9 = r39
            r10 = 1
        L999:
            if (r34 != 0) goto L9cb
            java.lang.String[] r13 = r4.javaNames
            if (r13 == 0) goto L9cb
            int r13 = r13.length
            if (r10 >= r13) goto L9cb
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = r6.text
            r25 = r10
            java.lang.String r10 = "    @MemberSetter @Index"
            G4.A.c(r13, r14, r10, r9, r5)
            java.lang.String r10 = r8.javaName
            java.lang.String r14 = " second("
            G4.A.c(r13, r10, r14, r1, r3)
            java.lang.String r10 = r4.annotations
            r13.append(r10)
            java.lang.String[] r10 = r4.javaNames
            r10 = r10[r25]
            java.lang.String r14 = " second);\n"
            java.lang.String r10 = J3.B.a(r13, r10, r14)
            r6.text = r10
            int r10 = r25 + 1
            goto L999
        L9cb:
            r39 = r0
            r31 = r2
            r25 = r4
            r32 = r24
            r9 = r26
            r26 = r29
            r45 = r38
            r4 = r40
            r29 = r12
            goto Leeb
        L9df:
            java.lang.String r13 = " value);\n"
            if (r12 == 0) goto Laba
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r25 = r4
            java.lang.String r4 = r6.text
            r39 = r0
            r0 = r24
            java.lang.String r4 = J3.B.a(r14, r4, r0)
            r6.text = r4
            r14 = 1
            if (r11 != r14) goto La35
            java.lang.String r4 = r12.javaName
            boolean r4 = r4.equals(r10)
            if (r4 == 0) goto La35
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r14 = r6.text
            r4.append(r14)
            r4.append(r2)
            r24 = r10
            r14 = r29
            java.lang.String r10 = r14.javaName
            java.lang.String r10 = removeAnnotations(r10)
            r4.append(r10)
            java.lang.String r10 = " front() { return get(0); }\n    public "
            r4.append(r10)
            java.lang.String r10 = r14.javaName
            java.lang.String r10 = removeAnnotations(r10)
            r4.append(r10)
            java.lang.String r10 = " back() { return get(size() - 1); }\n"
            r4.append(r10)
            java.lang.String r4 = r4.toString()
            r6.text = r4
            goto La39
        La35:
            r24 = r10
            r14 = r29
        La39:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r10 = r6.text
            r29 = r12
            java.lang.String r12 = "    @Index"
            G4.A.c(r4, r10, r12, r9, r5)
            java.lang.String r10 = r14.annotations
            r4.append(r10)
            java.lang.String r10 = r14.javaName
            java.lang.String r12 = " get("
            java.lang.String r4 = I3.C1283d.e(r4, r10, r12, r1, r15)
            r6.text = r4
            if (r34 != 0) goto La7e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r10 = r6.text
            r4.append(r10)
            java.lang.String r10 = "    public native "
            r4.append(r10)
            java.lang.String r10 = r8.javaName
            G4.A.c(r4, r10, r7, r1, r3)
            java.lang.String r10 = r14.javaName
            java.lang.String r10 = removeAnnotations(r10)
            r4.append(r10)
            r4.append(r13)
            java.lang.String r4 = r4.toString()
            r6.text = r4
        La7e:
            java.lang.String[] r4 = r14.javaNames
            java.lang.String[] r4 = removeDuplicates(r4)
            r14.javaNames = r4
            r4 = 1
        La87:
            if (r34 != 0) goto Lab5
            java.lang.String[] r10 = r14.javaNames
            if (r10 == 0) goto Lab5
            int r10 = r10.length
            if (r4 >= r10) goto Lab5
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r12 = r6.text
            r31 = r4
            java.lang.String r4 = "    @ValueSetter @Index"
            G4.A.c(r10, r12, r4, r9, r5)
            java.lang.String r4 = r8.javaName
            G4.A.c(r10, r4, r7, r1, r3)
            java.lang.String r4 = r14.annotations
            r10.append(r4)
            java.lang.String[] r4 = r14.javaNames
            r4 = r4[r31]
            java.lang.String r4 = J3.B.a(r10, r4, r13)
            r6.text = r4
            int r4 = r31 + 1
            goto La87
        Lab5:
            r45 = r38
            r5 = 1
            goto Lbd3
        Laba:
            r39 = r0
            r25 = r4
            r0 = r24
            r14 = r29
            r24 = r10
            r29 = r12
            if (r11 != 0) goto Lab5
            if (r16 != 0) goto Lab5
            org.bytedeco.javacpp.tools.Type[] r1 = r8.arguments
            int r3 = r1.length
            r4 = 0
            r5 = 0
        Lacf:
            if (r4 >= r3) goto Lab5
            r9 = r1[r4]
            org.bytedeco.javacpp.tools.Type[] r10 = r8.arguments
            int r10 = r10.length
            r12 = 1
            if (r10 != r12) goto Lb02
            if (r31 != 0) goto Lb02
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r12 = r6.text
            r10.append(r12)
            java.lang.String r12 = "    public native boolean has_value();\n    public native void reset();\n    public native @Name(\"value\") "
            r10.append(r12)
            java.lang.String r12 = r9.annotations
            r10.append(r12)
            java.lang.String r12 = r9.javaName
            r43 = r1
            java.lang.String r1 = " get();\n"
            java.lang.String r1 = J3.B.a(r10, r12, r1)
            r6.text = r1
            r44 = r4
            r45 = r38
            r38 = r3
            goto Lb62
        Lb02:
            r43 = r1
            java.lang.String r1 = "::"
            r10 = r38
            int r1 = r10.lastIndexOf(r1)
            r12 = 0
            java.lang.String r1 = r10.substring(r12, r1)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r38 = r3
            java.lang.String r3 = r6.text
            r12.append(r3)
            r12.append(r2)
            java.lang.String r3 = r9.annotations
            r12.append(r3)
            java.lang.String r3 = r9.javaName
            r44 = r4
            java.lang.String r4 = " get"
            r45 = r10
            java.lang.String r10 = "() { return get"
            J3.B.e(r12, r3, r4, r5, r10)
            r12.append(r5)
            java.lang.String r3 = "(this); }\n    @Namespace @Name(\""
            r12.append(r3)
            r12.append(r1)
            java.lang.String r1 = "::get<"
            r12.append(r1)
            r12.append(r5)
            java.lang.String r1 = ">\") public static native "
            r12.append(r1)
            java.lang.String r1 = r9.annotations
            r12.append(r1)
            java.lang.String r1 = r9.javaName
            java.lang.String r3 = " get"
            java.lang.String r4 = "(@ByRef "
            J3.B.e(r12, r1, r3, r5, r4)
            java.lang.String r1 = r8.javaName
            java.lang.String r3 = " container);\n"
            java.lang.String r1 = J3.B.a(r12, r1, r3)
            r6.text = r1
        Lb62:
            if (r34 != 0) goto Lb8a
            if (r31 != 0) goto Lb8a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r6.text
            r1.append(r3)
            java.lang.String r3 = "    @ValueSetter public native "
            r1.append(r3)
            java.lang.String r3 = r8.javaName
            r1.append(r3)
            r1.append(r7)
            java.lang.String r3 = r9.annotations
            r1.append(r3)
            java.lang.String r3 = r9.javaName
            java.lang.String r1 = J3.B.a(r1, r3, r13)
            r6.text = r1
        Lb8a:
            java.lang.String[] r1 = r9.javaNames
            java.lang.String[] r1 = removeDuplicates(r1)
            r9.javaNames = r1
            r1 = 1
        Lb93:
            if (r34 != 0) goto Lbc7
            if (r31 != 0) goto Lbc7
            java.lang.String[] r3 = r9.javaNames
            if (r3 == 0) goto Lbc7
            int r3 = r3.length
            if (r1 >= r3) goto Lbc7
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r6.text
            r3.append(r4)
            java.lang.String r4 = "    @ValueSetter public native "
            r3.append(r4)
            java.lang.String r4 = r8.javaName
            r3.append(r4)
            r3.append(r7)
            java.lang.String r4 = r9.annotations
            r3.append(r4)
            java.lang.String[] r4 = r9.javaNames
            r4 = r4[r1]
            java.lang.String r3 = J3.B.a(r3, r4, r13)
            r6.text = r3
            int r1 = r1 + 1
            goto Lb93
        Lbc7:
            int r5 = r5 + 1
            int r4 = r44 + 1
            r3 = r38
            r1 = r43
            r38 = r45
            goto Lacf
        Lbd3:
            if (r11 != r5) goto Ld89
            java.lang.String r1 = r45.toLowerCase()
            java.lang.String r3 = "bitset"
            boolean r1 = r1.endsWith(r3)
            if (r1 != 0) goto Ld89
            org.bytedeco.javacpp.tools.Type[] r1 = r8.arguments
            int r3 = r1.length
            if (r3 < r5) goto Ld89
            int r3 = r1.length
            int r3 = r3 - r5
            r1 = r1[r3]
            java.lang.String r1 = r1.javaName
            int r1 = r1.length()
            if (r1 <= 0) goto Ld89
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r6.text
            java.lang.String r1 = J3.B.a(r1, r3, r0)
            r6.text = r1
            r12 = r29
            if (r29 == 0) goto Lc13
            java.lang.String r1 = r12.javaName
            r10 = r24
            boolean r1 = r1.equals(r10)
            if (r1 != 0) goto Lc34
            org.bytedeco.javacpp.tools.Type[] r1 = r8.arguments
            int r1 = r1.length
            r5 = 1
            if (r1 != r5) goto Lc34
        Lc13:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r6.text
            r1.append(r3)
            r1.append(r2)
            java.lang.String r3 = r14.javaName
            java.lang.String r3 = removeAnnotations(r3)
            r1.append(r3)
            java.lang.String r3 = " front() { try (Iterator it = begin()) { return it.get(); } }\n"
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r6.text = r1
        Lc34:
            if (r34 != 0) goto Lc96
            if (r33 == 0) goto Lc57
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r6.text
            r1.append(r3)
            java.lang.String r3 = "    public native @ByVal Iterator insert(@ByVal Iterator pos, "
            r1.append(r3)
            java.lang.String r3 = r14.annotations
            r1.append(r3)
            java.lang.String r3 = r14.javaName
            java.lang.String r4 = " value);\n    public native @ByVal Iterator erase(@ByVal Iterator pos);\n"
            java.lang.String r1 = J3.B.a(r1, r3, r4)
            r6.text = r1
            goto Lc96
        Lc57:
            if (r12 != 0) goto Lc85
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r6.text
            r1.append(r3)
            java.lang.String r3 = "    public native void insert("
            r1.append(r3)
            java.lang.String r3 = r14.annotations
            r1.append(r3)
            java.lang.String r3 = r14.javaName
            r1.append(r3)
            java.lang.String r3 = " value);\n    public native void erase("
            r1.append(r3)
            java.lang.String r3 = r14.annotations
            r1.append(r3)
            java.lang.String r3 = r14.javaName
            java.lang.String r1 = J3.B.a(r1, r3, r13)
            r6.text = r1
            goto Lc96
        Lc85:
            if (r32 != 0) goto Lc96
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r6.text
            java.lang.String r4 = "    public native void erase(@ByVal Iterator pos);\n"
            java.lang.String r1 = J3.B.a(r1, r3, r4)
            r6.text = r1
        Lc96:
            if (r12 == 0) goto Lcbf
            java.lang.String r1 = r12.annotations
            java.lang.String r3 = "@Const"
            boolean r1 = r1.contains(r3)
            if (r1 != 0) goto Lcbf
            java.lang.String r1 = r12.annotations
            java.lang.String r3 = "@Cast"
            boolean r1 = r1.contains(r3)
            if (r1 != 0) goto Lcbf
            boolean r1 = r12.value
            if (r1 != 0) goto Lcbf
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r12.annotations
            java.lang.String r4 = "@Const "
            java.lang.String r1 = J3.B.a(r1, r3, r4)
            r12.annotations = r1
        Lcbf:
            java.lang.String r1 = r14.annotations
            java.lang.String r3 = "@Const"
            boolean r1 = r1.contains(r3)
            if (r1 != 0) goto Lcdc
            boolean r1 = r14.value
            if (r1 != 0) goto Lcdc
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r14.annotations
            java.lang.String r4 = "@Const "
            java.lang.String r1 = J3.B.a(r1, r3, r4)
            r14.annotations = r1
        Lcdc:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r6.text
            java.lang.String r4 = "    public native @ByVal Iterator begin();\n    public native @ByVal Iterator end();\n    @NoOffset @Name(\""
            java.lang.String r5 = "\") public static class Iterator extends Pointer {\n        public Iterator(Pointer p) { super(p); }\n        public Iterator() { }\n\n        public native @Name(\"operator ++\") @ByRef Iterator increment();\n        public native @Name(\"operator ==\") boolean equals(@ByRef Iterator it);\n"
            r9 = r37
            G4.A.c(r1, r3, r4, r9, r5)
            org.bytedeco.javacpp.tools.Type[] r3 = r8.arguments
            int r3 = r3.length
            r5 = 1
            if (r3 <= r5) goto Ld1c
            if (r12 == 0) goto Ld1c
            java.lang.String r3 = "        public native @Name(\"operator *()."
            java.lang.String r4 = "\") @MemberGetter "
            r5 = r36
            java.lang.StringBuilder r3 = H.C1151a.h(r3, r5, r4)
            java.lang.String r4 = r12.annotations
            r3.append(r4)
            java.lang.String r4 = r12.javaName
            java.lang.String r5 = " first();\n        public native @Name(\"operator *()."
            java.lang.String r10 = "\") @MemberGetter "
            r13 = r35
            G4.A.c(r3, r4, r5, r13, r10)
            java.lang.String r4 = r14.annotations
            r3.append(r4)
            java.lang.String r4 = r14.javaName
            java.lang.String r5 = " second();\n"
            java.lang.String r3 = J3.B.a(r3, r4, r5)
            goto Ld30
        Ld1c:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "        public native @Name(\"operator *\") "
            r3.<init>(r4)
            java.lang.String r4 = r14.annotations
            r3.append(r4)
            java.lang.String r4 = r14.javaName
            java.lang.String r5 = " get();\n"
            java.lang.String r3 = J3.B.a(r3, r4, r5)
        Ld30:
            java.lang.String r4 = "    }\n"
            java.lang.String r1 = J3.B.a(r1, r3, r4)
            r6.text = r1
            r1 = r51
            org.bytedeco.javacpp.tools.InfoMap r3 = r1.infoMap
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r8.cppName
            r4.append(r5)
            java.lang.String r5 = "::"
            r4.append(r5)
            r4.append(r9)
            java.lang.String r4 = r4.toString()
            org.bytedeco.javacpp.tools.Info r3 = r3.getFirst(r4)
            if (r3 != 0) goto Ld8d
            org.bytedeco.javacpp.tools.InfoMap r3 = r1.infoMap
            org.bytedeco.javacpp.tools.Info r4 = new org.bytedeco.javacpp.tools.Info
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r10 = r8.cppName
            java.lang.String r13 = "::"
            java.lang.String r5 = F9.k.c(r5, r10, r13, r9)
            java.lang.String[] r5 = new java.lang.String[]{r5}
            r4.<init>(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r9 = r8.javaName
            java.lang.String r10 = ".Iterator"
            java.lang.String r5 = J3.B.a(r5, r9, r10)
            java.lang.String[] r5 = new java.lang.String[]{r5}
            org.bytedeco.javacpp.tools.Info r4 = r4.pointerTypes(r5)
            r3.put(r4)
            goto Ld8d
        Ld89:
            r1 = r51
            r12 = r29
        Ld8d:
            if (r30 == 0) goto Ledf
            java.lang.String r3 = r14.javaName
            java.lang.String r3 = removeAnnotations(r3)
            r14.javaName = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r6.text
            r3.append(r4)
            java.lang.String r4 = "\n    public "
            r3.append(r4)
            java.lang.String r4 = r14.javaName
            java.lang.String r5 = "[] get() {\n"
            r9 = r42
            java.lang.String r3 = F9.k.c(r3, r4, r9, r5)
            r6.text = r3
            java.lang.String r3 = "        "
            r13 = r9
            r1 = r41
            r5 = r1
            r10 = r5
            r4 = 0
        Ldba:
            if (r4 >= r11) goto Le85
            r24 = r4
            int r4 = r24 + 105
            char r4 = (char) r4
            r29 = r12
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r42 = r9
            java.lang.String r9 = r6.text
            r12.append(r9)
            r12.append(r3)
            if (r24 != 0) goto Lde6
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r31 = r2
            java.lang.String r2 = r14.javaName
            r32 = r0
            java.lang.String r0 = "[] "
            java.lang.String r0 = F9.k.c(r9, r2, r13, r0)
            goto Ldec
        Lde6:
            r32 = r0
            r31 = r2
            r0 = r41
        Ldec:
            java.lang.String r2 = " = new "
            r9 = r26
            G4.A.c(r12, r0, r9, r5, r2)
            java.lang.String r0 = r14.javaName
            java.lang.String r2 = "[size("
            r26 = r14
            java.lang.String r14 = ") < Integer.MAX_VALUE ? (int)size("
            G4.A.c(r12, r0, r2, r10, r14)
            java.lang.String r0 = ") : Integer.MAX_VALUE]"
            java.lang.String r2 = ";\n"
            G4.A.c(r12, r10, r0, r13, r2)
            r12.append(r3)
            java.lang.String r0 = "for (int "
            r12.append(r0)
            r12.append(r4)
            java.lang.String r0 = " = 0; "
            r12.append(r0)
            r12.append(r4)
            java.lang.String r0 = " < array"
            r12.append(r0)
            r12.append(r5)
            java.lang.String r0 = ".length; "
            r12.append(r0)
            r12.append(r4)
            java.lang.String r0 = "++) {\n"
            r12.append(r0)
            java.lang.String r0 = r12.toString()
            r6.text = r0
            java.lang.String r0 = "    "
            java.lang.String r3 = A.c.d(r3, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r2 = "["
            r0.append(r2)
            r0.append(r4)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r5 = r0.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r10)
            r0.append(r1)
            r0.append(r4)
            java.lang.String r10 = r0.toString()
            int r0 = r13.length()
            r1 = 2
            if (r0 >= r1) goto Le6e
            r13 = r41
            goto Le73
        Le6e:
            java.lang.String r0 = r13.substring(r1)
            r13 = r0
        Le73:
            int r4 = r24 + 1
            r1 = r21
            r14 = r26
            r12 = r29
            r2 = r31
            r0 = r32
            r26 = r9
            r9 = r42
            goto Ldba
        Le85:
            r32 = r0
            r31 = r2
            r42 = r9
            r29 = r12
            r9 = r26
            r26 = r14
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r6.text
            G4.A.c(r0, r1, r3, r9, r5)
            java.lang.String r1 = " = get("
            java.lang.String r0 = F9.k.c(r0, r1, r10, r15)
            r6.text = r0
            r0 = 0
        Lea4:
            if (r0 >= r11) goto Lebd
            r1 = 4
            java.lang.String r3 = r3.substring(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r6.text
            r4 = r40
            java.lang.String r1 = F9.k.c(r1, r2, r3, r4)
            r6.text = r1
            int r0 = r0 + 1
            goto Lea4
        Lebd:
            r4 = r40
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r6.text
            r0.append(r1)
            java.lang.String r1 = "        return array;\n    }\n    @Override public String toString() {\n        return java.util.Arrays."
            r0.append(r1)
            r1 = 2
            if (r11 >= r1) goto Led4
            java.lang.String r1 = "toString"
            goto Led6
        Led4:
            java.lang.String r1 = "deepToString"
        Led6:
            java.lang.String r2 = "(get());\n    }\n"
            java.lang.String r0 = J3.B.a(r0, r1, r2)
            r6.text = r0
            goto Leeb
        Ledf:
            r32 = r0
            r31 = r2
            r29 = r12
            r9 = r26
            r4 = r40
            r26 = r14
        Leeb:
            if (r34 != 0) goto Lef8
            if (r11 == 0) goto Lefe
            org.bytedeco.javacpp.tools.Type[] r0 = r8.arguments
            int r0 = r0.length
            r5 = 1
            if (r0 != r5) goto Lef8
            if (r29 == 0) goto Lef8
            goto Lefe
        Lef8:
            r2 = r25
            r0 = r39
            goto L106a
        Lefe:
            if (r39 == 0) goto Lef8
            if (r25 == 0) goto Lef8
            r0 = r39
            java.lang.String[] r1 = r0.javaNames
            if (r1 == 0) goto Lf13
            java.lang.String[] r0 = removeDuplicates(r1)
            r1 = r0
            r5 = 1
            r17 = 0
        Lf10:
            r2 = r25
            goto Lf1d
        Lf13:
            r5 = 1
            java.lang.String[] r1 = new java.lang.String[r5]
            java.lang.String r0 = r0.javaName
            r17 = 0
            r1[r17] = r0
            goto Lf10
        Lf1d:
            java.lang.String[] r0 = r2.javaNames
            if (r0 == 0) goto Lf27
            java.lang.String[] r0 = removeDuplicates(r0)
        Lf25:
            r3 = r0
            goto Lf2e
        Lf27:
            java.lang.String[] r0 = new java.lang.String[r5]
            java.lang.String r2 = r2.javaName
            r0[r17] = r2
            goto Lf25
        Lf2e:
            java.lang.StringBuilder r0 = G3.f.c(r42)
            if (r11 <= 0) goto Lf37
            java.lang.String r2 = "[]"
            goto Lf39
        Lf37:
            r2 = r41
        Lf39:
            r0.append(r2)
            java.lang.String r5 = r0.toString()
            r0 = 0
        Lf41:
            int r2 = r1.length
            if (r0 < r2) goto Lf4e
            int r2 = r3.length
            if (r0 >= r2) goto Lf48
            goto Lf4e
        Lf48:
            r14 = r26
        Lf4a:
            r12 = r32
            goto L11fb
        Lf4e:
            int r2 = r1.length
            r18 = 1
            int r2 = r2 + (-1)
            int r2 = java.lang.Math.min(r0, r2)
            r2 = r1[r2]
            int r9 = r3.length
            int r9 = r9 + (-1)
            int r9 = java.lang.Math.min(r0, r9)
            r9 = r3[r9]
            java.lang.String r2 = removeAnnotations(r2)
            java.lang.String r9 = removeAnnotations(r9)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r12 = r6.text
            r10.append(r12)
            java.lang.String r12 = "\n    public "
            r10.append(r12)
            java.lang.String r12 = r8.javaName
            G4.A.c(r10, r12, r7, r2, r5)
            java.lang.String r2 = " firstValue, "
            java.lang.String r12 = " secondValue) {\n"
            java.lang.String r2 = I3.C1283d.e(r10, r2, r9, r5, r12)
            r6.text = r2
            java.lang.String r2 = "        "
            r10 = r41
            r12 = r10
            r13 = r12
            r9 = 0
        Lf8f:
            if (r9 >= r11) goto L101b
            int r14 = r9 + 105
            char r14 = (char) r14
            r20 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r24 = r1
            java.lang.String r1 = r6.text
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = "for (int "
            r0.append(r1)
            r0.append(r14)
            java.lang.String r1 = " = 0; "
            r0.append(r1)
            r0.append(r14)
            java.lang.String r1 = " < firstValue"
            r0.append(r1)
            r0.append(r13)
            java.lang.String r1 = ".length && "
            r0.append(r1)
            r0.append(r14)
            java.lang.String r1 = " < secondValue"
            r0.append(r1)
            r0.append(r13)
            java.lang.String r1 = ".length; "
            r0.append(r1)
            r0.append(r14)
            java.lang.String r1 = "++) {\n"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r6.text = r0
            java.lang.String r0 = "    "
            java.lang.String r2 = A.c.d(r2, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r13)
            java.lang.String r1 = "["
            r0.append(r1)
            r0.append(r14)
            java.lang.String r1 = "]"
            r0.append(r1)
            java.lang.String r13 = r0.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r10)
            r0.append(r12)
            r0.append(r14)
            java.lang.String r10 = r0.toString()
            int r9 = r9 + 1
            r0 = r20
            r12 = r21
            r1 = r24
            goto Lf8f
        L101b:
            r20 = r0
            r24 = r1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r6.text
            java.lang.String r9 = "first("
            G4.A.c(r0, r1, r2, r9, r10)
            java.lang.String r1 = "firstValue"
            G4.A.c(r0, r12, r1, r13, r15)
            java.lang.String r1 = "second("
            G4.A.c(r0, r2, r1, r10, r12)
            java.lang.String r1 = "secondValue"
            java.lang.String r0 = F9.k.c(r0, r1, r13, r15)
            r6.text = r0
            r0 = 0
        L103e:
            if (r0 >= r11) goto L1055
            r1 = 4
            java.lang.String r2 = r2.substring(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r9 = r6.text
            java.lang.String r1 = F9.k.c(r1, r9, r2, r4)
            r6.text = r1
            int r0 = r0 + 1
            goto L103e
        L1055:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r6.text
            java.lang.String r2 = "        return this;\n    }\n"
            java.lang.String r0 = J3.B.a(r0, r1, r2)
            r6.text = r0
            int r0 = r20 + 1
            r1 = r24
            goto Lf41
        L106a:
            if (r30 == 0) goto Lf48
            if (r0 != 0) goto Lf48
            if (r2 != 0) goto Lf48
            r14 = r26
            java.lang.String[] r0 = r14.javaNames
            if (r0 == 0) goto L107c
            java.lang.String[] r0 = removeDuplicates(r0)
            r5 = 1
            goto L1085
        L107c:
            r5 = 1
            java.lang.String[] r0 = new java.lang.String[r5]
            java.lang.String r1 = r14.javaName
            r17 = 0
            r0[r17] = r1
        L1085:
            int r1 = r0.length
            r13 = 0
        L1087:
            if (r13 >= r1) goto Lf4a
            r2 = r0[r13]
            java.lang.String r2 = removeAnnotations(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r10 = r6.text
            r12 = r32
            java.lang.String r3 = J3.B.a(r3, r10, r12)
            r6.text = r3
            r10 = 2
            if (r11 >= r10) goto L10e3
            if (r5 == 0) goto L10bc
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = r6.text
            java.lang.String r10 = " pop_back() {\n        long size = size();\n        "
            r18 = r0
            r0 = r31
            G4.A.c(r3, r5, r0, r2, r10)
            java.lang.String r5 = " value = get(size - 1);\n        resize(size - 1);\n        return value;\n    }\n"
            java.lang.String r3 = J3.B.a(r3, r2, r5)
            r6.text = r3
            goto L10c0
        L10bc:
            r18 = r0
            r0 = r31
        L10c0:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = r6.text
            r3.append(r5)
            r3.append(r0)
            java.lang.String r5 = r8.javaName
            java.lang.String r10 = " push_back("
            r24 = r1
            java.lang.String r1 = " value) {\n        long size = size();\n        resize(size + 1);\n        return put(size, value);\n    }\n    public "
            G4.A.c(r3, r5, r10, r2, r1)
            java.lang.String r1 = r8.javaName
            java.lang.String r5 = " value) {\n        if (size() != 1) { resize(1); }\n        return put(0, value);\n    }\n"
            java.lang.String r1 = I3.C1283d.e(r3, r1, r7, r2, r5)
            r6.text = r1
            goto L10e9
        L10e3:
            r18 = r0
            r24 = r1
            r0 = r31
        L10e9:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r6.text
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = r8.javaName
            r1.append(r3)
            r1.append(r7)
            java.lang.String r2 = desugarVarargs(r2)
            r1.append(r2)
            r3 = r42
            r1.append(r3)
            java.lang.String r2 = " ... array) {\n"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r6.text = r1
            java.lang.String r1 = "        "
            r31 = r0
            r0 = r41
            r5 = r0
            r10 = r5
            r2 = 0
        L111e:
            if (r2 >= r11) goto L11ae
            r25 = r2
            int r2 = r25 + 105
            char r2 = (char) r2
            r42 = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r26 = r7
            java.lang.String r7 = r6.text
            r29 = r13
            java.lang.String r13 = "if (size("
            G4.A.c(r3, r7, r1, r13, r5)
            java.lang.String r7 = ") != array"
            java.lang.String r13 = ".length) { resize("
            G4.A.c(r3, r7, r0, r13, r5)
            java.lang.String r7 = ".length); }\n"
            G4.A.c(r3, r10, r9, r0, r7)
            r3.append(r1)
            java.lang.String r7 = "for (int "
            r3.append(r7)
            r3.append(r2)
            java.lang.String r7 = " = 0; "
            r3.append(r7)
            r3.append(r2)
            java.lang.String r7 = " < array"
            r3.append(r7)
            r3.append(r0)
            java.lang.String r7 = ".length; "
            r3.append(r7)
            r3.append(r2)
            java.lang.String r7 = "++) {\n"
            r3.append(r7)
            java.lang.String r3 = r3.toString()
            r6.text = r3
            java.lang.String r3 = "    "
            java.lang.String r1 = A.c.d(r1, r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            java.lang.String r0 = "["
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = "]"
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r5)
            r3.append(r10)
            r3.append(r2)
            java.lang.String r5 = r3.toString()
            int r2 = r25 + 1
            r10 = r21
            r7 = r26
            r13 = r29
            r3 = r42
            goto L111e
        L11ae:
            r42 = r3
            r26 = r7
            r29 = r13
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r6.text
            java.lang.String r7 = "put("
            G4.A.c(r2, r3, r1, r7, r5)
            java.lang.String r0 = I3.C1283d.e(r2, r10, r9, r0, r15)
            r6.text = r0
            r13 = 0
        L11c7:
            if (r13 >= r11) goto L11de
            r0 = 4
            java.lang.String r1 = r1.substring(r0)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r6.text
            java.lang.String r2 = F9.k.c(r2, r3, r1, r4)
            r6.text = r2
            int r13 = r13 + 1
            goto L11c7
        L11de:
            r0 = 4
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r6.text
            java.lang.String r3 = "        return this;\n    }\n"
            java.lang.String r1 = J3.B.a(r1, r2, r3)
            r6.text = r1
            int r13 = r29 + 1
            r32 = r12
            r0 = r18
            r1 = r24
            r7 = r26
            r5 = 0
            goto L1087
        L11fb:
            if (r16 == 0) goto L1247
            org.bytedeco.javacpp.tools.Declarator r0 = r6.declarator
            if (r0 == 0) goto L1247
            org.bytedeco.javacpp.tools.Declaration r0 = r0.definition
            org.bytedeco.javacpp.tools.Declarator r0 = r0.declarator
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r6.text
            r1.append(r2)
            java.lang.String r2 = "    public native @Name(\"operator =\") @ByRef "
            r1.append(r2)
            java.lang.String r2 = r8.javaName
            r1.append(r2)
            java.lang.String r2 = " put(@ByRef "
            r1.append(r2)
            java.lang.String r2 = r14.javaName
            r1.append(r2)
            java.lang.String r2 = " value);\n    public native @Name(\"operator ()\") "
            r1.append(r2)
            org.bytedeco.javacpp.tools.Type r2 = r0.type
            java.lang.String r2 = r2.annotations
            r1.append(r2)
            org.bytedeco.javacpp.tools.Type r2 = r0.type
            java.lang.String r2 = r2.javaName
            r1.append(r2)
            java.lang.String r2 = " call"
            r1.append(r2)
            org.bytedeco.javacpp.tools.Parameters r0 = r0.parameters
            java.lang.String r0 = r0.list
            java.lang.String r2 = ";\n"
            java.lang.String r0 = J3.B.a(r1, r0, r2)
            r6.text = r0
        L1247:
            r5 = r23
            java.lang.String r0 = r5.javaText
            if (r0 == 0) goto L126d
            java.lang.String r0 = "\n    "
            r1 = r53
            r1.spacing = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = r6.text
            r0.append(r2)
            java.lang.String r2 = r5.javaText
            java.lang.String r2 = r1.rescan(r2)
            java.lang.String r0 = J3.B.a(r0, r2, r12)
            r6.text = r0
            r2 = 0
            r1.spacing = r2
            goto L126f
        L126d:
            r1 = r53
        L126f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = r6.text
            java.lang.String r0 = J3.B.a(r0, r2, r4)
            r6.text = r0
            r1.add(r6)
        L127f:
            r0 = r51
            r7 = r22
            r2 = r27
            r4 = r28
            r3 = r45
            goto L62
        L128b:
            r1 = r53
            r0 = r51
            goto L111
        L1291:
            r1 = r53
            r0 = r51
            r2 = r27
            goto L62
        L1299:
            if (r5 == 0) goto L127f
            java.lang.String r0 = r5.javaText
            if (r0 == 0) goto L127f
            org.bytedeco.javacpp.tools.Type r0 = new org.bytedeco.javacpp.tools.Type
            java.lang.String[] r2 = r5.pointerTypes
            r17 = 0
            r2 = r2[r17]
            r0.<init>(r2)
            r6.type = r0
            java.lang.String r0 = r5.javaText
            r6.text = r0
            r1.add(r6)
            goto L127f
        L12b4:
            r1 = r53
            r0 = r51
            goto L2d
        L12ba:
            return
    }

    public void declarations(org.bytedeco.javacpp.tools.Context r18, org.bytedeco.javacpp.tools.DeclarationList r19) throws org.bytedeco.javacpp.tools.ParserException {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.get()
        Lc:
            org.bytedeco.javacpp.tools.Token r4 = org.bytedeco.javacpp.tools.Token.EOF
            r5 = 125(0x7d, float:1.75E-43)
            java.lang.Character r5 = java.lang.Character.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r4, r5}
            boolean r5 = r3.match(r5)
            java.lang.String r6 = ""
            r7 = 1
            if (r5 != 0) goto L285
            org.bytedeco.javacpp.tools.Token r4 = org.bytedeco.javacpp.tools.Token.PRIVATE
            org.bytedeco.javacpp.tools.Token r5 = org.bytedeco.javacpp.tools.Token.PROTECTED
            org.bytedeco.javacpp.tools.Token r8 = org.bytedeco.javacpp.tools.Token.PUBLIC
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5, r8}
            boolean r4 = r3.match(r4)
            if (r4 == 0) goto L5e
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.get(r7)
            r5 = 58
            java.lang.Character r5 = java.lang.Character.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            boolean r4 = r4.match(r5)
            if (r4 == 0) goto L5e
            java.lang.Object[] r4 = new java.lang.Object[]{r8}
            boolean r3 = r3.match(r4)
            r3 = r3 ^ r7
            r1.inaccessible = r3
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            r3.next()
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            r3.next()
            goto L27b
        L5e:
            java.lang.String r3 = r0.commentBefore()
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.get()
            java.lang.String r5 = r4.spacing
            org.bytedeco.javacpp.tools.TemplateMap r8 = r17.template(r18)
            if (r8 == 0) goto L80
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.get()
            r4.spacing = r5
            org.bytedeco.javacpp.tools.Context r5 = new org.bytedeco.javacpp.tools.Context
            r5.<init>(r1)
            r5.templateMap = r8
            goto L81
        L80:
            r5 = r1
        L81:
            org.bytedeco.javacpp.tools.Declaration r9 = new org.bytedeco.javacpp.tools.Declaration
            r9.<init>()
            if (r3 == 0) goto L99
            int r10 = r3.length()
            if (r10 <= 0) goto L99
            boolean r10 = r5.inaccessible
            r9.inaccessible = r10
            r9.text = r3
            r9.comment = r7
            r2.add(r9)
        L99:
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            int r3 = r3.index
            org.bytedeco.javacpp.tools.InfoMap r7 = r0.infoMap
            r2.infoMap = r7
            r2.context = r5
            r2.templateMap = r8
            r7 = 0
            r2.infoIterator = r7
            r2.spacing = r7
        Laa:
            java.lang.String r9 = "const "
            r10 = 0
            if (r8 == 0) goto L155
            java.util.ListIterator<org.bytedeco.javacpp.tools.Info> r11 = r2.infoIterator
            if (r11 == 0) goto L155
            java.lang.Object r11 = r11.next()
            org.bytedeco.javacpp.tools.Info r11 = (org.bytedeco.javacpp.tools.Info) r11
            if (r11 != 0) goto Lbd
            goto L26b
        Lbd:
            org.bytedeco.javacpp.tools.Parser r12 = new org.bytedeco.javacpp.tools.Parser
            java.lang.String[] r11 = r11.cppNames
            r11 = r11[r10]
            r12.<init>(r0, r11)
            org.bytedeco.javacpp.tools.Type r11 = r12.type(r1)
            org.bytedeco.javacpp.tools.Type[] r12 = r11.arguments
            if (r12 == 0) goto L26b
            int r12 = r12.length
            int r13 = r8.size()
            if (r12 <= r13) goto Ld7
            goto L26b
        Ld7:
            java.util.Set r12 = r8.entrySet()
            java.util.Iterator r12 = r12.iterator()
            r13 = r10
        Le0:
            boolean r14 = r12.hasNext()
            if (r14 == 0) goto L150
            java.lang.Object r14 = r12.next()
            java.util.Map$Entry r14 = (java.util.Map.Entry) r14
            r14.setValue(r7)
            org.bytedeco.javacpp.tools.Type[] r15 = r11.arguments
            int r7 = r15.length
            if (r13 >= r7) goto L148
            int r7 = r13 + 1
            r13 = r15[r13]
            java.lang.String r15 = r13.cppName
            r16 = r10
            boolean r10 = r13.constValue
            if (r10 == 0) goto L10a
            boolean r10 = r15.startsWith(r9)
            if (r10 != 0) goto L10a
            java.lang.String r15 = r9.concat(r15)
        L10a:
            int r10 = r13.indirections
            if (r10 <= 0) goto L11d
            r10 = r16
        L110:
            int r1 = r13.indirections
            if (r10 >= r1) goto L11d
            java.lang.String r1 = "*"
            java.lang.String r15 = A.c.d(r15, r1)
            int r10 = r10 + 1
            goto L110
        L11d:
            boolean r1 = r13.reference
            if (r1 == 0) goto L127
            java.lang.String r1 = "&"
            java.lang.String r15 = A.c.d(r15, r1)
        L127:
            boolean r1 = r13.rvalue
            if (r1 == 0) goto L131
            java.lang.String r1 = "&&"
            java.lang.String r15 = A.c.d(r15, r1)
        L131:
            boolean r1 = r13.constPointer
            if (r1 == 0) goto L141
            java.lang.String r1 = " const"
            boolean r10 = r15.endsWith(r1)
            if (r10 != 0) goto L141
            java.lang.String r15 = r15.concat(r1)
        L141:
            r13.cppName = r15
            r14.setValue(r13)
            r13 = r7
            goto L14a
        L148:
            r16 = r10
        L14a:
            r1 = r18
            r10 = r16
            r7 = 0
            goto Le0
        L150:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            r1.index = r3
            goto L198
        L155:
            r16 = r10
            java.util.ListIterator<org.bytedeco.javacpp.tools.Info> r1 = r2.infoIterator
            if (r1 == 0) goto L198
            java.lang.Object r1 = r1.next()
            org.bytedeco.javacpp.tools.Info r1 = (org.bytedeco.javacpp.tools.Info) r1
            if (r1 != 0) goto L165
            goto L26b
        L165:
            java.lang.String[] r7 = r1.cppNames
            if (r7 == 0) goto L194
            int r10 = r7.length
            if (r10 <= 0) goto L194
            r7 = r7[r16]
            boolean r7 = r7.startsWith(r9)
            if (r7 == 0) goto L194
            java.lang.String[] r7 = r1.pointerTypes
            if (r7 == 0) goto L194
            int r7 = r7.length
            if (r7 <= 0) goto L194
            org.bytedeco.javacpp.tools.Context r7 = new org.bytedeco.javacpp.tools.Context
            r7.<init>(r5)
            java.lang.String[] r5 = r1.pointerTypes
            r5 = r5[r16]
            java.lang.String r5 = removeAnnotations(r5)
            r7.constName = r5
            java.lang.String r1 = r1.base
            if (r1 == 0) goto L18f
            goto L191
        L18f:
            java.lang.String r1 = "Pointer"
        L191:
            r7.constBaseName = r1
            r5 = r7
        L194:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            r1.index = r3
        L198:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            r7 = 59
            java.lang.Character r9 = java.lang.Character.valueOf(r7)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            boolean r1 = r1.match(r9)
            if (r1 != 0) goto L23f
            boolean r1 = r0.macro(r5, r2)
            if (r1 != 0) goto L23f
            boolean r1 = r0.extern(r5, r2)
            if (r1 != 0) goto L23f
            boolean r1 = r0.namespace(r5, r2)
            if (r1 != 0) goto L23f
            boolean r1 = r0.enumeration(r5, r2)
            if (r1 != 0) goto L23f
            boolean r1 = r0.group(r5, r2)
            if (r1 != 0) goto L23f
            boolean r1 = r0.typedef(r5, r2)
            if (r1 != 0) goto L23f
            boolean r1 = r0.using(r5, r2)
            if (r1 != 0) goto L23f
            boolean r1 = r0.function(r5, r2)
            if (r1 != 0) goto L23f
            boolean r1 = r0.variable(r5, r2)
            if (r1 != 0) goto L23f
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            java.lang.String r1 = r1.spacing
            org.bytedeco.javacpp.tools.Attribute r9 = r0.attribute()
            if (r9 == 0) goto L1fb
            org.bytedeco.javacpp.tools.TokenIndexer r9 = r0.tokens
            org.bytedeco.javacpp.tools.Token r9 = r9.get()
            r9.spacing = r1
            goto L23f
        L1fb:
            org.bytedeco.javacpp.tools.ParserException r0 = new org.bytedeco.javacpp.tools.ParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.io.File r2 = r4.file
            r1.append(r2)
            java.lang.String r2 = ":"
            r1.append(r2)
            int r3 = r4.lineNumber
            r1.append(r3)
            r1.append(r2)
            java.lang.String r2 = r4.text
            if (r2 == 0) goto L227
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "\""
            r2.<init>(r3)
            java.lang.String r3 = r4.text
            java.lang.String r5 = "\": "
            java.lang.String r6 = J3.B.a(r2, r3, r5)
        L227:
            r1.append(r6)
            java.lang.String r2 = "Could not parse declaration at '"
            r1.append(r2)
            r1.append(r4)
            java.lang.String r2 = "'"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L23f:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            java.lang.Character r9 = java.lang.Character.valueOf(r7)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            boolean r1 = r1.match(r9)
            if (r1 == 0) goto L26b
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            org.bytedeco.javacpp.tools.Token r9 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            boolean r1 = r1.match(r9)
            if (r1 != 0) goto L26b
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            r1.next()
            goto L23f
        L26b:
            java.util.ListIterator<org.bytedeco.javacpp.tools.Info> r1 = r2.infoIterator
            if (r1 == 0) goto L27b
            boolean r1 = r1.hasNext()
            if (r1 != 0) goto L276
            goto L27b
        L276:
            r1 = r18
            r7 = 0
            goto Laa
        L27b:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r3 = r1.get()
            r1 = r18
            goto Lc
        L285:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r0.commentBefore()
            r1.append(r3)
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.get()
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            boolean r3 = r3.match(r4)
            if (r3 == 0) goto L2a9
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r0.tokens
            org.bytedeco.javacpp.tools.Token r0 = r0.get()
            java.lang.String r6 = r0.spacing
        L2a9:
            r1.append(r6)
            java.lang.String r0 = r1.toString()
            org.bytedeco.javacpp.tools.Declaration r1 = new org.bytedeco.javacpp.tools.Declaration
            r1.<init>()
            int r3 = r0.length()
            if (r3 <= 0) goto L2c2
            r1.text = r0
            r1.comment = r7
            r2.add(r1)
        L2c2:
            return
    }

    public org.bytedeco.javacpp.tools.Declarator declarator(org.bytedeco.javacpp.tools.Context r39, java.lang.String r40, int r41, boolean r42, int r43, boolean r44, boolean r45) throws org.bytedeco.javacpp.tools.ParserException {
            r38 = this;
            r0 = r38
            r1 = r39
            r4 = r43
            org.bytedeco.javacpp.tools.TokenIndexer r5 = r0.tokens
            org.bytedeco.javacpp.tools.Token r5 = r5.get()
            org.bytedeco.javacpp.tools.Token r6 = org.bytedeco.javacpp.tools.Token.TYPEDEF
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            boolean r5 = r5.match(r6)
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            org.bytedeco.javacpp.tools.Token r6 = r6.get()
            org.bytedeco.javacpp.tools.Token r7 = org.bytedeco.javacpp.tools.Token.USING
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            boolean r6 = r6.match(r7)
            r7 = 5
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            if (r6 == 0) goto L54
            if (r40 == 0) goto L54
            org.bytedeco.javacpp.tools.TokenIndexer r8 = r0.tokens
            org.bytedeco.javacpp.tools.Token r8 = r8.next()
            java.lang.Object[] r9 = new java.lang.Object[]{r7}
            r8.expect(r9)
            org.bytedeco.javacpp.tools.TokenIndexer r8 = r0.tokens
            org.bytedeco.javacpp.tools.Token r8 = r8.next()
            r9 = 61
            java.lang.Character r9 = java.lang.Character.valueOf(r9)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            r8.expect(r9)
            org.bytedeco.javacpp.tools.TokenIndexer r8 = r0.tokens
            r8.next()
        L54:
            org.bytedeco.javacpp.tools.Declarator r8 = new org.bytedeco.javacpp.tools.Declarator
            r8.<init>()
            org.bytedeco.javacpp.tools.Type r9 = r38.type(r39)
            r10 = 0
            if (r9 != 0) goto L61
            return r10
        L61:
            boolean r11 = r9.typedef
            r5 = r5 | r11
            org.bytedeco.javacpp.tools.TokenIndexer r11 = r0.tokens
            org.bytedeco.javacpp.tools.Token r11 = r11.get()
            r13 = 0
            r14 = 0
        L6c:
            r16 = 91
            r17 = r10
            if (r13 >= r4) goto L102
            org.bytedeco.javacpp.tools.Token r18 = org.bytedeco.javacpp.tools.Token.EOF
            r19 = 40
            java.lang.Object[] r10 = new java.lang.Object[]{r18}
            boolean r10 = r11.match(r10)
            if (r10 != 0) goto Lff
            java.lang.Character r10 = java.lang.Character.valueOf(r19)
            r18 = 41
            java.lang.Character r15 = java.lang.Character.valueOf(r16)
            r16 = 123(0x7b, float:1.72E-43)
            java.lang.Character r12 = java.lang.Character.valueOf(r16)
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r15, r12}
            boolean r10 = r11.match(r10)
            if (r10 == 0) goto L9d
            int r14 = r14 + 1
            goto Lf5
        L9d:
            java.lang.Character r10 = java.lang.Character.valueOf(r18)
            r12 = 93
            java.lang.Character r12 = java.lang.Character.valueOf(r12)
            r15 = 125(0x7d, float:1.75E-43)
            java.lang.Character r15 = java.lang.Character.valueOf(r15)
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r12, r15}
            boolean r10 = r11.match(r10)
            if (r10 == 0) goto Lba
            int r14 = r14 + (-1)
            goto Lf5
        Lba:
            java.lang.String r10 = "]]"
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            boolean r10 = r11.match(r10)
            if (r10 == 0) goto Lc9
            int r14 = r14 + (-2)
            goto Lf5
        Lc9:
            if (r14 <= 0) goto Lcc
            goto Lf5
        Lcc:
            r10 = 44
            java.lang.Character r10 = java.lang.Character.valueOf(r10)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            boolean r10 = r11.match(r10)
            if (r10 == 0) goto Ldf
            int r13 = r13 + 1
            goto Lf5
        Ldf:
            r10 = 59
            java.lang.Character r10 = java.lang.Character.valueOf(r10)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            boolean r10 = r11.match(r10)
            if (r10 == 0) goto Lf5
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r0.tokens
            r0.next()
            return r17
        Lf5:
            org.bytedeco.javacpp.tools.TokenIndexer r10 = r0.tokens
            org.bytedeco.javacpp.tools.Token r11 = r10.next()
            r10 = r17
            goto L6c
        Lff:
            r18 = 41
            goto L105
        L102:
            r19 = 40
            goto Lff
        L105:
            java.lang.String r10 = r9.cppName
            java.lang.String r11 = "*"
            if (r4 != 0) goto L120
            int r12 = r9.indirections
            if (r12 <= 0) goto L120
            int r13 = r8.indirections
            int r13 = r13 + r12
            r8.indirections = r13
            r12 = 0
        L115:
            int r13 = r9.indirections
            if (r12 >= r13) goto L120
            java.lang.String r10 = A.c.d(r10, r11)
            int r12 = r12 + 1
            goto L115
        L120:
            boolean r12 = r9.constValue
            java.lang.String r13 = "const "
            if (r12 == 0) goto L12a
            java.lang.String r10 = A.b.e(r13, r10)
        L12a:
            boolean r12 = r9.constPointer
            r14 = 1
            if (r12 == 0) goto L131
            r8.constPointer = r14
        L131:
            java.lang.String r12 = "&"
            if (r4 != 0) goto L13f
            boolean r15 = r9.reference
            if (r15 == 0) goto L13f
            r8.reference = r14
            java.lang.String r10 = A.c.d(r10, r12)
        L13f:
            java.lang.String r15 = "&&"
            if (r4 != 0) goto L14d
            boolean r4 = r9.rvalue
            if (r4 == 0) goto L14d
            r8.rvalue = r14
            java.lang.String r10 = A.c.d(r10, r15)
        L14d:
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.get()
        L153:
            org.bytedeco.javacpp.tools.Token r21 = org.bytedeco.javacpp.tools.Token.EOF
            r22 = r14
            java.lang.Object[] r14 = new java.lang.Object[]{r21}
            boolean r14 = r4.match(r14)
            r21 = r5
            r5 = 42
            if (r14 != 0) goto L1d2
            java.lang.Character r14 = java.lang.Character.valueOf(r5)
            java.lang.Object[] r14 = new java.lang.Object[]{r14}
            boolean r14 = r4.match(r14)
            if (r14 == 0) goto L17c
            int r5 = r8.indirections
            int r5 = r5 + 1
            r8.indirections = r5
        L179:
            r23 = r6
            goto L1b7
        L17c:
            r14 = 38
            java.lang.Character r14 = java.lang.Character.valueOf(r14)
            java.lang.Object[] r14 = new java.lang.Object[]{r14}
            boolean r14 = r4.match(r14)
            if (r14 == 0) goto L191
            r14 = r22
            r8.reference = r14
            goto L179
        L191:
            r43 = r5
            r14 = r22
            java.lang.Object[] r5 = new java.lang.Object[]{r15}
            boolean r5 = r4.match(r5)
            if (r5 == 0) goto L1a2
            r8.rvalue = r14
            goto L179
        L1a2:
            org.bytedeco.javacpp.tools.Token r5 = org.bytedeco.javacpp.tools.Token.CONST
            org.bytedeco.javacpp.tools.Token r14 = org.bytedeco.javacpp.tools.Token.__CONST
            r23 = r6
            org.bytedeco.javacpp.tools.Token r6 = org.bytedeco.javacpp.tools.Token.CONSTEXPR
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r14, r6}
            boolean r5 = r4.match(r5)
            if (r5 == 0) goto L1d6
            r14 = 1
            r8.constPointer = r14
        L1b7:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r10)
            r5.append(r4)
            java.lang.String r10 = r5.toString()
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.next()
            r5 = r21
            r6 = r23
            r14 = 1
            goto L153
        L1d2:
            r43 = r5
            r23 = r6
        L1d6:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            org.bytedeco.javacpp.tools.Attribute[] r5 = r9.attributes
            if (r5 == 0) goto L1e6
            java.util.List r5 = java.util.Arrays.asList(r5)
            r4.addAll(r5)
        L1e6:
            org.bytedeco.javacpp.tools.TokenIndexer r5 = r0.tokens
            int r5 = r5.index
            org.bytedeco.javacpp.tools.Attribute r6 = r0.attribute()
        L1ee:
            if (r6 == 0) goto L215
            boolean r14 = r6.annotation
            if (r14 == 0) goto L215
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r14 = r9.annotations
            r5.append(r14)
            java.lang.String r14 = r6.javaName
            r5.append(r14)
            java.lang.String r5 = r5.toString()
            r9.annotations = r5
            r4.add(r6)
            org.bytedeco.javacpp.tools.TokenIndexer r5 = r0.tokens
            int r5 = r5.index
            org.bytedeco.javacpp.tools.Attribute r6 = r0.attribute()
            goto L1ee
        L215:
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            r6.index = r5
            java.util.Iterator r5 = r4.iterator()
            r6 = r17
        L21f:
            boolean r14 = r5.hasNext()
            r24 = r5
            java.lang.String r5 = ""
            if (r14 == 0) goto L284
            java.lang.Object r14 = r24.next()
            org.bytedeco.javacpp.tools.Attribute r14 = (org.bytedeco.javacpp.tools.Attribute) r14
            r25 = r6
            java.lang.String r6 = r14.javaName
            r26 = r15
            if (r6 == 0) goto L270
            java.lang.String r15 = "@Name "
            boolean r6 = r6.contains(r15)
            if (r6 == 0) goto L270
            java.lang.String r6 = r14.arguments
            int r6 = r6.length()
            if (r6 <= 0) goto L270
            java.lang.String r6 = r14.arguments
            r15 = 0
            char r6 = r6.charAt(r15)
            boolean r6 = java.lang.Character.isJavaIdentifierStart(r6)
            if (r6 == 0) goto L270
            java.lang.String r6 = r14.arguments
            char[] r6 = r6.toCharArray()
            int r15 = r6.length
            r25 = r6
            r6 = 0
        L25e:
            if (r6 >= r15) goto L26e
            char r27 = r25[r6]
            boolean r27 = java.lang.Character.isJavaIdentifierPart(r27)
            if (r27 != 0) goto L26b
            r6 = r17
            goto L272
        L26b:
            int r6 = r6 + 1
            goto L25e
        L26e:
            r6 = r14
            goto L272
        L270:
            r6 = r25
        L272:
            if (r6 == 0) goto L27f
            java.lang.String r14 = r9.annotations
            java.lang.String r15 = "@Name "
            java.lang.String r14 = r14.replace(r15, r5)
            r9.annotations = r14
            goto L288
        L27f:
            r5 = r24
            r15 = r26
            goto L21f
        L284:
            r25 = r6
            r26 = r15
        L288:
            r15 = 0
        L289:
            org.bytedeco.javacpp.tools.TokenIndexer r14 = r0.tokens
            org.bytedeco.javacpp.tools.Token r14 = r14.get()
            java.lang.Character r24 = java.lang.Character.valueOf(r19)
            r25 = r15
            java.lang.Object[] r15 = new java.lang.Object[]{r24}
            boolean r14 = r14.match(r15)
            if (r14 == 0) goto L2bc
            org.bytedeco.javacpp.tools.TokenIndexer r14 = r0.tokens
            r15 = 1
            org.bytedeco.javacpp.tools.Token r14 = r14.get(r15)
            java.lang.Character r15 = java.lang.Character.valueOf(r19)
            java.lang.Object[] r15 = new java.lang.Object[]{r15}
            boolean r14 = r14.match(r15)
            if (r14 == 0) goto L2bc
            org.bytedeco.javacpp.tools.TokenIndexer r14 = r0.tokens
            r14.next()
            int r15 = r25 + 1
            goto L289
        L2bc:
            r14 = 256(0x100, float:3.59E-43)
            int[] r14 = new int[r14]
            r8.cppName = r5
            org.bytedeco.javacpp.tools.Declaration r15 = new org.bytedeco.javacpp.tools.Declaration
            r15.<init>()
            java.util.Iterator r24 = r4.iterator()
            r27 = r17
        L2cd:
            boolean r28 = r24.hasNext()
            if (r28 == 0) goto L2fa
            java.lang.Object r28 = r24.next()
            r29 = r14
            r14 = r28
            org.bytedeco.javacpp.tools.Attribute r14 = (org.bytedeco.javacpp.tools.Attribute) r14
            r28 = r6
            boolean r6 = r14.annotation
            if (r6 == 0) goto L2f5
            java.lang.String r6 = r14.javaName
            int r6 = r6.length()
            if (r6 != 0) goto L2f5
            java.lang.String r6 = r14.arguments
            int r6 = r6.length()
            if (r6 != 0) goto L2f5
            r27 = r14
        L2f5:
            r6 = r28
            r14 = r29
            goto L2cd
        L2fa:
            r28 = r6
            r29 = r14
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            org.bytedeco.javacpp.tools.Token r6 = r6.get()
            java.lang.Character r14 = java.lang.Character.valueOf(r19)
            java.lang.Object[] r14 = new java.lang.Object[]{r14}
            boolean r6 = r6.match(r14)
            java.lang.String r14 = " "
            r24 = r6
            java.lang.String r6 = "\") "
            r31 = r12
            java.lang.String r12 = "::"
            r32 = r13
            if (r24 == 0) goto L35e
            r24 = -1
            if (r23 == 0) goto L377
            org.bytedeco.javacpp.tools.TokenIndexer r13 = r0.tokens
            r3 = 1
            org.bytedeco.javacpp.tools.Token r13 = r13.get(r3)
            java.lang.Character r3 = java.lang.Character.valueOf(r43)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r3 = r13.match(r3)
            if (r3 != 0) goto L377
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            r13 = 2
            org.bytedeco.javacpp.tools.Token r3 = r3.get(r13)
            java.lang.Object[] r13 = new java.lang.Object[]{r12}
            boolean r3 = r3.match(r13)
            if (r3 == 0) goto L360
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            r13 = 3
            org.bytedeco.javacpp.tools.Token r3 = r3.get(r13)
            java.lang.Character r13 = java.lang.Character.valueOf(r43)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            boolean r3 = r3.match(r13)
            if (r3 != 0) goto L377
            goto L360
        L35e:
            r24 = -1
        L360:
            if (r21 == 0) goto L52a
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            r13 = 1
            org.bytedeco.javacpp.tools.Token r3 = r3.get(r13)
            java.lang.Character r13 = java.lang.Character.valueOf(r19)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            boolean r3 = r3.match(r13)
            if (r3 == 0) goto L52a
        L377:
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.get()
            java.lang.Character r13 = java.lang.Character.valueOf(r19)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            boolean r3 = r3.match(r13)
            if (r3 == 0) goto L390
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            r3.next()
        L390:
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.get()
            r13 = r27
            r33 = 0
            r27 = r17
        L39c:
            org.bytedeco.javacpp.tools.Token r34 = org.bytedeco.javacpp.tools.Token.EOF
            r35 = r11
            java.lang.Object[] r11 = new java.lang.Object[]{r34}
            boolean r11 = r3.match(r11)
            if (r11 != 0) goto L50a
            org.bytedeco.javacpp.tools.Token r11 = org.bytedeco.javacpp.tools.Token.CONST
            r34 = r10
            org.bytedeco.javacpp.tools.Token r10 = org.bytedeco.javacpp.tools.Token.__CONST
            org.bytedeco.javacpp.tools.Token r2 = org.bytedeco.javacpp.tools.Token.CONSTEXPR
            java.lang.Object[] r2 = new java.lang.Object[]{r11, r10, r2}
            boolean r2 = r3.match(r2)
            if (r2 == 0) goto L3c3
            r2 = 1
            r8.constPointer = r2
        L3bf:
            r37 = r4
            goto L4f7
        L3c3:
            java.lang.Object[] r2 = new java.lang.Object[]{r7, r12}
            boolean r2 = r3.match(r2)
            if (r2 == 0) goto L410
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            int r2 = r2.index
            org.bytedeco.javacpp.tools.Attribute r10 = r0.attribute()
            if (r10 == 0) goto L3f8
            boolean r11 = r10.annotation
            if (r11 == 0) goto L3f8
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r9.annotations
            r2.append(r3)
            java.lang.String r3 = r10.javaName
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r9.annotations = r2
            r4.add(r10)
            r37 = r4
            r13 = r10
            goto L4fc
        L3f8:
            org.bytedeco.javacpp.tools.TokenIndexer r10 = r0.tokens
            r10.index = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r10 = r8.cppName
            r2.append(r10)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r8.cppName = r2
            goto L3bf
        L410:
            java.lang.Character r2 = java.lang.Character.valueOf(r43)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            boolean r2 = r3.match(r2)
            if (r2 == 0) goto L4a4
            int r33 = r33 + 1
            java.lang.String r2 = r8.cppName
            boolean r2 = r2.endsWith(r12)
            if (r2 == 0) goto L477
            java.lang.String r2 = r8.cppName
            r3 = 0
            r10 = 2
            java.lang.String r2 = J3.F.c(r10, r3, r2)
            r8.cppName = r2
            java.lang.String[] r2 = r1.qualify(r2)
            int r10 = r2.length
            r11 = r3
        L438:
            if (r11 >= r10) goto L45d
            r36 = r2
            r2 = r36[r11]
            r37 = r4
            org.bytedeco.javacpp.tools.InfoMap r4 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r27 = r4.getFirst(r2, r3)
            if (r27 == 0) goto L44b
            r8.cppName = r2
            goto L45f
        L44b:
            org.bytedeco.javacpp.tools.InfoMap r3 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r3 = r3.getFirst(r2)
            if (r3 == 0) goto L455
            r8.cppName = r2
        L455:
            int r11 = r11 + 1
            r2 = r36
            r4 = r37
            r3 = 0
            goto L438
        L45d:
            r37 = r4
        L45f:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r15.text
            r2.append(r3)
            java.lang.String r3 = "@Namespace(\""
            r2.append(r3)
            java.lang.String r3 = r8.cppName
            java.lang.String r2 = J3.B.a(r2, r3, r6)
            r15.text = r2
            goto L4a1
        L477:
            r37 = r4
            if (r13 != 0) goto L483
            java.lang.String r2 = r8.cppName
            int r2 = r2.length()
            if (r2 <= 0) goto L4a1
        L483:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r15.text
            r2.append(r3)
            java.lang.String r3 = "@Convention(\""
            r2.append(r3)
            if (r13 == 0) goto L497
            java.lang.String r3 = r13.cppName
            goto L499
        L497:
            java.lang.String r3 = r8.cppName
        L499:
            java.lang.String r2 = J3.B.a(r2, r3, r6)
            r15.text = r2
            r13 = r17
        L4a1:
            r8.cppName = r5
            goto L4f7
        L4a4:
            r37 = r4
            java.lang.Character r2 = java.lang.Character.valueOf(r16)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            boolean r2 = r3.match(r2)
            if (r2 == 0) goto L4e4
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r3 = 1
            org.bytedeco.javacpp.tools.Token r2 = r2.get(r3)
            int r4 = r8.indices     // Catch: java.lang.NumberFormatException -> L4df
            int r10 = r4 + 1
            r8.indices = r10     // Catch: java.lang.NumberFormatException -> L4df
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.NumberFormatException -> L4df
            java.lang.Object[] r3 = new java.lang.Object[]{r10}     // Catch: java.lang.NumberFormatException -> L4df
            boolean r3 = r2.match(r3)     // Catch: java.lang.NumberFormatException -> L4df
            if (r3 == 0) goto L4da
            java.lang.String r2 = r2.value     // Catch: java.lang.NumberFormatException -> L4df
            java.lang.Integer r2 = java.lang.Integer.decode(r2)     // Catch: java.lang.NumberFormatException -> L4df
            int r2 = r2.intValue()     // Catch: java.lang.NumberFormatException -> L4df
            goto L4dc
        L4da:
            r2 = r24
        L4dc:
            r29[r4] = r2     // Catch: java.lang.NumberFormatException -> L4df
            goto L4f7
        L4df:
            int r2 = r8.indices
            r29[r2] = r24
            goto L4f7
        L4e4:
            java.lang.Character r2 = java.lang.Character.valueOf(r19)
            java.lang.Character r4 = java.lang.Character.valueOf(r18)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r4}
            boolean r2 = r3.match(r2)
            if (r2 == 0) goto L4f7
            goto L50c
        L4f7:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r2.next()
        L4fc:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r3 = r2.get()
            r10 = r34
            r11 = r35
            r4 = r37
            goto L39c
        L50a:
            r34 = r10
        L50c:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            java.lang.Character r3 = java.lang.Character.valueOf(r18)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r2 = r2.match(r3)
            if (r2 == 0) goto L525
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r2.next()
        L525:
            r2 = r27
            r10 = 0
            goto L73a
        L52a:
            r34 = r10
            r35 = r11
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            java.lang.Object[] r3 = new java.lang.Object[]{r7, r12}
            boolean r2 = r2.match(r3)
            if (r2 == 0) goto L733
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            r3 = r17
            r4 = 0
            r10 = 0
        L548:
            org.bytedeco.javacpp.tools.Token r11 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            boolean r11 = r2.match(r11)
            if (r11 != 0) goto L66d
            java.lang.String r11 = r8.cppName
            int r11 = r11.length()
            r13 = 1
            if (r11 <= r13) goto L5f8
            java.lang.Character r11 = java.lang.Character.valueOf(r43)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            boolean r11 = r2.match(r11)
            if (r11 == 0) goto L5f8
            java.lang.String r2 = r8.cppName
            r10 = 0
            r13 = 2
            java.lang.String r2 = J3.F.c(r13, r10, r2)
            r8.cppName = r2
            java.lang.String[] r2 = r1.qualify(r2)
            int r11 = r2.length
            r13 = r10
        L57b:
            if (r13 >= r11) goto L59e
            r3 = r2[r13]
            r33 = r2
            org.bytedeco.javacpp.tools.InfoMap r2 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r2 = r2.getFirst(r3, r10)
            if (r2 == 0) goto L58d
            r8.cppName = r3
            r3 = r2
            goto L59e
        L58d:
            org.bytedeco.javacpp.tools.InfoMap r10 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r10 = r10.getFirst(r3)
            if (r10 == 0) goto L597
            r8.cppName = r3
        L597:
            int r13 = r13 + 1
            r3 = r2
            r2 = r33
            r10 = 0
            goto L57b
        L59e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r10 = r15.text
            r2.append(r10)
            java.lang.String r10 = "@Namespace(\""
            r2.append(r10)
            java.lang.String r10 = r8.cppName
            java.lang.String r2 = J3.B.a(r2, r10, r6)
            r15.text = r2
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
        L5bb:
            org.bytedeco.javacpp.tools.Token r10 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            boolean r10 = r2.match(r10)
            if (r10 != 0) goto L5de
            java.lang.Character r10 = java.lang.Character.valueOf(r43)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            boolean r10 = r2.match(r10)
            if (r10 == 0) goto L5de
            int r4 = r4 + 1
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.next()
            goto L5bb
        L5de:
            java.lang.Object[] r10 = new java.lang.Object[]{r7}
            boolean r10 = r2.match(r10)
            if (r10 == 0) goto L5ed
            java.lang.String r2 = r2.toString()
            goto L5ee
        L5ed:
            r2 = r5
        L5ee:
            r8.cppName = r2
            if (r3 == 0) goto L5f4
            r2 = 1
            goto L5f5
        L5f4:
            r2 = 0
        L5f5:
            r10 = r2
            goto L724
        L5f8:
            java.lang.Object[] r11 = new java.lang.Object[]{r12}
            boolean r11 = r2.match(r11)
            if (r11 == 0) goto L619
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r13 = r8.cppName
            r11.append(r13)
            r11.append(r2)
            java.lang.String r2 = r11.toString()
            r8.cppName = r2
        L615:
            r33 = r3
            goto L722
        L619:
            org.bytedeco.javacpp.tools.Token r11 = org.bytedeco.javacpp.tools.Token.OPERATOR
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            boolean r11 = r2.match(r11)
            if (r11 == 0) goto L671
            r13 = 1
            r8.operator = r13
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get(r13)
            java.lang.Object[] r11 = new java.lang.Object[]{r7}
            boolean r2 = r2.match(r11)
            if (r2 == 0) goto L64c
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get(r13)
            org.bytedeco.javacpp.tools.Token r11 = org.bytedeco.javacpp.tools.Token.NEW
            org.bytedeco.javacpp.tools.Token r13 = org.bytedeco.javacpp.tools.Token.DELETE
            java.lang.Object[] r11 = new java.lang.Object[]{r11, r13}
            boolean r2 = r2.match(r11)
            if (r2 == 0) goto L615
        L64c:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r2.next()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r11 = r8.cppName
            r2.append(r11)
            java.lang.String r11 = "operator "
            r2.append(r11)
            java.lang.String r11 = r38.operator(r39)
            r2.append(r11)
            java.lang.String r2 = r2.toString()
            r8.cppName = r2
        L66d:
            r33 = r3
            goto L72c
        L671:
            r11 = 60
            java.lang.Character r11 = java.lang.Character.valueOf(r11)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            boolean r11 = r2.match(r11)
            if (r11 == 0) goto L6f3
            org.bytedeco.javacpp.tools.Type[] r2 = r38.templateArguments(r39)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r13 = r8.cppName
            r33 = r3
            java.lang.String r3 = "<"
            java.lang.String r3 = J3.B.a(r11, r13, r3)
            r8.cppName = r3
            r3 = 0
        L697:
            int r11 = r2.length
            if (r3 >= r11) goto L6cc
            if (r3 <= 0) goto L6ae
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r13 = r8.cppName
            r36 = r2
            java.lang.String r2 = ","
            java.lang.String r2 = J3.B.a(r11, r13, r2)
            r8.cppName = r2
            goto L6b0
        L6ae:
            r36 = r2
        L6b0:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r11 = r8.cppName
            r2.append(r11)
            r11 = r36[r3]
            java.lang.String r11 = r11.cppName
            r2.append(r11)
            java.lang.String r2 = r2.toString()
            r8.cppName = r2
            int r3 = r3 + 1
            r2 = r36
            goto L697
        L6cc:
            java.lang.String r2 = r8.cppName
            java.lang.String r3 = ">"
            boolean r2 = r2.endsWith(r3)
            if (r2 == 0) goto L6e3
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r8.cppName
            java.lang.String r2 = J3.B.a(r2, r3, r14)
            r8.cppName = r2
        L6e3:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r8.cppName
            java.lang.String r11 = ">"
            java.lang.String r2 = J3.B.a(r2, r3, r11)
            r8.cppName = r2
            goto L722
        L6f3:
            r33 = r3
            java.lang.Object[] r3 = new java.lang.Object[]{r7}
            boolean r3 = r2.match(r3)
            if (r3 == 0) goto L72c
            java.lang.String r3 = r8.cppName
            int r3 = r3.length()
            if (r3 == 0) goto L70f
            java.lang.String r3 = r8.cppName
            boolean r3 = r3.endsWith(r12)
            if (r3 == 0) goto L72c
        L70f:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r11 = r8.cppName
            r3.append(r11)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r8.cppName = r2
        L722:
            r3 = r33
        L724:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.next()
            goto L548
        L72c:
            r13 = r27
            r2 = r33
            r33 = r4
            goto L73a
        L733:
            r2 = r17
            r13 = r27
            r10 = 0
            r33 = 0
        L73a:
            java.lang.String r3 = r8.cppName
            int r3 = r3.length()
            if (r3 != 0) goto L747
            r3 = r40
            r8.cppName = r3
            goto L749
        L747:
            r3 = r40
        L749:
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.get()
            r11 = 0
        L750:
            org.bytedeco.javacpp.tools.Token r27 = org.bytedeco.javacpp.tools.Token.EOF
            r36 = r10
            java.lang.Object[] r10 = new java.lang.Object[]{r27}
            boolean r10 = r4.match(r10)
            if (r10 != 0) goto L7c0
            if (r11 != 0) goto L7a1
            java.lang.Character r10 = java.lang.Character.valueOf(r16)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            boolean r10 = r4.match(r10)
            if (r10 == 0) goto L7a1
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            r10 = 1
            org.bytedeco.javacpp.tools.Token r4 = r4.get(r10)
            int r11 = r8.indices     // Catch: java.lang.NumberFormatException -> L79b
            r22 = r10
            int r10 = r11 + 1
            r8.indices = r10     // Catch: java.lang.NumberFormatException -> L79b
            java.lang.Integer r10 = java.lang.Integer.valueOf(r22)     // Catch: java.lang.NumberFormatException -> L79b
            java.lang.Object[] r10 = new java.lang.Object[]{r10}     // Catch: java.lang.NumberFormatException -> L79b
            boolean r10 = r4.match(r10)     // Catch: java.lang.NumberFormatException -> L79b
            if (r10 == 0) goto L796
            java.lang.String r4 = r4.value     // Catch: java.lang.NumberFormatException -> L79b
            java.lang.Integer r4 = java.lang.Integer.decode(r4)     // Catch: java.lang.NumberFormatException -> L79b
            int r4 = r4.intValue()     // Catch: java.lang.NumberFormatException -> L79b
            goto L798
        L796:
            r4 = r24
        L798:
            r29[r11] = r4     // Catch: java.lang.NumberFormatException -> L79b
            goto L79f
        L79b:
            int r4 = r8.indices
            r29[r4] = r24
        L79f:
            r11 = 1
            goto L7b7
        L7a1:
            if (r11 != 0) goto L7a4
            goto L7c0
        L7a4:
            if (r11 == 0) goto L7b7
            r10 = 93
            java.lang.Character r10 = java.lang.Character.valueOf(r10)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            boolean r4 = r4.match(r10)
            if (r4 == 0) goto L7b7
            r11 = 0
        L7b7:
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.next()
            r10 = r36
            goto L750
        L7c0:
            r4 = r33
        L7c2:
            int r10 = r8.indices
            if (r10 <= 0) goto L7d1
            if (r4 <= 0) goto L7d1
            int r11 = r10 + 1
            r8.indices = r11
            r29[r10] = r24
            int r4 = r4 + (-1)
            goto L7c2
        L7d1:
            if (r44 == 0) goto L836
            if (r10 <= 0) goto L836
            int r10 = r8.indirections
            r22 = 1
            int r10 = r10 + 1
            r8.indirections = r10
            r11 = r5
            r27 = r12
            r10 = 1
        L7e1:
            int r12 = r8.indices
            if (r10 >= r12) goto L7ff
            r12 = r29[r10]
            if (r12 <= 0) goto L7fa
            java.lang.String r12 = "["
            java.lang.StringBuilder r11 = A.e.e(r11, r12)
            r12 = r29[r10]
            r33 = r10
            java.lang.String r10 = "]"
            java.lang.String r11 = G8.m.b(r12, r10, r11)
            goto L7fc
        L7fa:
            r33 = r10
        L7fc:
            int r10 = r33 + 1
            goto L7e1
        L7ff:
            boolean r10 = r11.isEmpty()
            if (r10 != 0) goto L82d
            r20 = 0
            r10 = r29[r20]
            r12 = r24
            if (r10 == r12) goto L81e
            java.lang.String r10 = "(* /*["
            r12 = r34
            java.lang.StringBuilder r10 = A.e.e(r12, r10)
            r12 = r29[r20]
            java.lang.String r3 = "]*/ )"
            java.lang.String r3 = G8.m.b(r12, r3, r10)
            goto L826
        L81e:
            r12 = r34
            java.lang.String r3 = "(*)"
            java.lang.String r3 = A.c.d(r12, r3)
        L826:
            java.lang.String r10 = A.c.d(r3, r11)
            r3 = r35
            goto L83d
        L82d:
            r12 = r34
            r3 = r35
            java.lang.String r10 = A.c.d(r12, r3)
            goto L83d
        L836:
            r27 = r12
            r12 = r34
            r3 = r35
            r10 = r12
        L83d:
            if (r45 == 0) goto L862
            int r11 = r8.indirections
            boolean r12 = r9.anonymous
            r33 = r12
            r22 = 1
            r12 = r33 ^ 1
            if (r11 <= r12) goto L862
            int r12 = r8.indices
            r33 = r11
            int r11 = r12 + 1
            r8.indices = r11
            r24 = -1
            r29[r12] = r24
            int r11 = r33 + (-1)
            r8.indirections = r11
            r12 = r22
            r11 = 0
            java.lang.String r10 = J3.F.c(r12, r11, r10)
        L862:
            org.bytedeco.javacpp.tools.TokenIndexer r11 = r0.tokens
            org.bytedeco.javacpp.tools.Token r11 = r11.get()
            r12 = 58
            java.lang.Character r12 = java.lang.Character.valueOf(r12)
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            boolean r11 = r11.match(r12)
            if (r11 == 0) goto L8c0
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = r9.annotations
            r33 = r10
            java.lang.String r10 = "@NoOffset "
            java.lang.String r10 = J3.B.a(r11, r12, r10)
            r9.annotations = r10
            org.bytedeco.javacpp.tools.TokenIndexer r10 = r0.tokens
            org.bytedeco.javacpp.tools.Token r10 = r10.next()
            r22 = 1
            java.lang.Integer r11 = java.lang.Integer.valueOf(r22)
            java.lang.Object[] r11 = new java.lang.Object[]{r11, r7}
            r10.expect(r11)
            org.bytedeco.javacpp.tools.TokenIndexer r10 = r0.tokens
            org.bytedeco.javacpp.tools.Token r10 = r10.next()
            r11 = 44
            java.lang.Character r11 = java.lang.Character.valueOf(r11)
            r12 = 59
            java.lang.Character r12 = java.lang.Character.valueOf(r12)
            java.lang.Object[] r11 = new java.lang.Object[]{r11, r12}
            r10.expect(r11)
            java.lang.String r10 = r8.cppName
            if (r10 != 0) goto L8bb
            r8.cppName = r5
        L8bb:
            r10 = r41
            r11 = r42
            goto L8c3
        L8c0:
            r33 = r10
            goto L8bb
        L8c3:
            org.bytedeco.javacpp.tools.Parameters r11 = r0.parameters(r1, r10, r11)
            r8.parameters = r11
            java.lang.String r11 = r9.cppName
            java.lang.String r12 = "void"
            boolean r11 = r11.equals(r12)
            if (r11 == 0) goto L910
            r12 = 1
            if (r4 != r12) goto L911
            if (r21 != 0) goto L911
            org.bytedeco.javacpp.tools.TokenIndexer r11 = r0.tokens
            org.bytedeco.javacpp.tools.Token r11 = r11.get(r12)
            java.lang.Character r12 = java.lang.Character.valueOf(r19)
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            boolean r11 = r11.match(r12)
            if (r11 == 0) goto L910
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.next()
            java.lang.Character r11 = java.lang.Character.valueOf(r19)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            r4.expect(r11)
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.next()
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            r4.expect(r7)
            r38.type(r39)
            r4 = 0
        L90e:
            r12 = 1
            goto L962
        L910:
            r12 = 1
        L911:
            if (r4 != r12) goto L962
            if (r21 != 0) goto L962
            org.bytedeco.javacpp.tools.TokenIndexer r11 = r0.tokens
            org.bytedeco.javacpp.tools.Token r11 = r11.get(r12)
            java.lang.Character r12 = java.lang.Character.valueOf(r16)
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            boolean r11 = r11.match(r12)
            if (r11 == 0) goto L90e
            org.bytedeco.javacpp.tools.TokenIndexer r11 = r0.tokens
            org.bytedeco.javacpp.tools.Token r11 = r11.next()
            java.lang.Character r12 = java.lang.Character.valueOf(r16)
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            r11.expect(r12)
            org.bytedeco.javacpp.tools.TokenIndexer r11 = r0.tokens
            org.bytedeco.javacpp.tools.Token r11 = r11.next()
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            r11.expect(r7)
            org.bytedeco.javacpp.tools.TokenIndexer r7 = r0.tokens
            org.bytedeco.javacpp.tools.Token r7 = r7.next()
            r11 = 93
            java.lang.Character r11 = java.lang.Character.valueOf(r11)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            r7.expect(r11)
            int r7 = r8.indirections
            r12 = 1
            int r7 = r7 + r12
            r8.indirections = r7
            int r4 = r4 + (-1)
        L962:
            if (r44 == 0) goto L96a
            int r7 = r8.indices
            if (r7 <= r12) goto L96a
            r7 = 1
            goto L96b
        L96a:
            r7 = 0
        L96b:
            org.bytedeco.javacpp.tools.InfoMap r11 = r0.infoMap
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r42 = r7
            r7 = r32
            r12.<init>(r7)
            java.lang.String r10 = r9.cppName
            r12.append(r10)
            java.lang.String r10 = r12.toString()
            r12 = 0
            org.bytedeco.javacpp.tools.Info r10 = r11.getFirst(r10, r12)
            boolean r11 = r9.constValue
            if (r11 == 0) goto L997
            int r11 = r8.indirections
            if (r11 == 0) goto L993
            r12 = 2
            if (r11 >= r12) goto L997
            boolean r11 = r8.reference
            if (r11 != 0) goto L997
        L993:
            r16 = r4
            r11 = r10
            goto L9a2
        L997:
            org.bytedeco.javacpp.tools.InfoMap r11 = r0.infoMap
            java.lang.String r12 = r9.cppName
            r16 = r4
            r4 = 0
            org.bytedeco.javacpp.tools.Info r11 = r11.getFirst(r12, r4)
        L9a2:
            java.lang.String r4 = " const"
            if (r21 == 0) goto L9b3
            org.bytedeco.javacpp.tools.Parameters r12 = r8.parameters
            if (r12 == 0) goto L9ab
            goto L9b3
        L9ab:
            r35 = r5
            r44 = r11
        L9af:
            r5 = r26
            goto Lae7
        L9b3:
            if (r10 == 0) goto L9bc
            java.lang.String[] r10 = r10.cppTypes
            if (r10 == 0) goto L9ab
            int r10 = r10.length
            if (r10 <= 0) goto L9ab
        L9bc:
            if (r11 == 0) goto L9c5
            java.lang.String[] r10 = r11.cppTypes
            if (r10 == 0) goto L9ab
            int r10 = r10.length
            if (r10 <= 0) goto L9ab
        L9c5:
            if (r11 == 0) goto L9d7
            org.bytedeco.javacpp.tools.Parser r10 = new org.bytedeco.javacpp.tools.Parser
            java.lang.String[] r12 = r11.cppTypes
            r20 = 0
            r12 = r12[r20]
            r10.<init>(r0, r12)
            org.bytedeco.javacpp.tools.Type r10 = r10.type(r1)
            goto L9d8
        L9d7:
            r10 = r9
        L9d8:
            org.bytedeco.javacpp.tools.InfoMap r12 = r0.infoMap
            r44 = r11
            java.lang.String r11 = r10.cppName
            java.util.List r11 = r12.get(r11)
            java.util.Iterator r11 = r11.iterator()
        L9e6:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto Lae3
            java.lang.Object r12 = r11.next()
            org.bytedeco.javacpp.tools.Info r12 = (org.bytedeco.javacpp.tools.Info) r12
            r32 = r11
            org.bytedeco.javacpp.tools.Type[] r11 = r10.arguments
            r34 = r10
            if (r11 == 0) goto Lad5
            java.lang.String[] r10 = r12.annotations
            if (r10 == 0) goto Lad5
            r20 = 0
            r10 = r11[r20]
            boolean r11 = r10.constPointer
            r9.constPointer = r11
            boolean r11 = r10.constValue
            r9.constValue = r11
            boolean r11 = r10.simple
            r9.simple = r11
            int r11 = r10.indirections
            r9.indirections = r11
            boolean r11 = r10.reference
            r9.reference = r11
            boolean r11 = r10.rvalue
            r9.rvalue = r11
            boolean r11 = r10.value
            r9.value = r11
            java.lang.String r11 = r10.annotations
            r9.annotations = r11
            java.lang.String r11 = r10.cppName
            r9.cppName = r11
            java.lang.String r10 = r10.javaName
            r9.javaName = r10
            r10 = 1
            r8.indirections = r10
            r10 = 0
            r8.reference = r10
            r8.rvalue = r10
            boolean r10 = r1.virtualize
            if (r10 == 0) goto La38
            r10 = 1
            goto La3c
        La38:
            r10 = r42
            r33 = r17
        La3c:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r42 = r10
            java.lang.String r10 = r9.cppName
            java.lang.String r10 = J3.B.a(r11, r10, r3)
            boolean r11 = r9.constValue
            if (r11 == 0) goto La57
            boolean r11 = r10.startsWith(r7)
            if (r11 != 0) goto La57
            java.lang.String r10 = r7.concat(r10)
        La57:
            int r11 = r9.indirections
            if (r11 <= 0) goto La72
            r44 = r10
            int r10 = r8.indirections
            int r10 = r10 + r11
            r8.indirections = r10
            r10 = r44
            r35 = r5
            r11 = 0
        La67:
            int r5 = r9.indirections
            if (r11 >= r5) goto La76
            java.lang.String r10 = A.c.d(r10, r3)
            int r11 = r11 + 1
            goto La67
        La72:
            r35 = r5
            r44 = r10
        La76:
            boolean r5 = r9.reference
            if (r5 == 0) goto La84
            r5 = 1
            r8.reference = r5
            r11 = r31
            java.lang.String r10 = A.c.d(r10, r11)
            goto La85
        La84:
            r5 = 1
        La85:
            boolean r11 = r9.rvalue
            if (r11 == 0) goto La92
            r8.rvalue = r5
            r5 = r26
            java.lang.String r10 = A.c.d(r10, r5)
            goto La94
        La92:
            r5 = r26
        La94:
            boolean r11 = r9.constPointer
            if (r11 == 0) goto Laa2
            boolean r11 = r10.endsWith(r4)
            if (r11 != 0) goto Laa2
            java.lang.String r10 = r10.concat(r4)
        Laa2:
            java.lang.String[] r11 = r12.annotations
            int r12 = r11.length
            r44 = r10
            r10 = 0
        Laa8:
            if (r10 >= r12) goto Lac6
            r26 = r10
            r10 = r11[r26]
            r32 = r11
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r34 = r12
            java.lang.String r12 = r9.annotations
            java.lang.String r10 = F9.k.c(r11, r12, r10, r14)
            r9.annotations = r10
            int r10 = r26 + 1
            r11 = r32
            r12 = r34
            goto Laa8
        Lac6:
            org.bytedeco.javacpp.tools.InfoMap r10 = r0.infoMap
            java.lang.String r11 = r9.cppName
            r12 = 0
            org.bytedeco.javacpp.tools.Info r11 = r10.getFirst(r11, r12)
            r12 = r11
            r10 = r33
            r11 = r44
            goto Laed
        Lad5:
            r35 = r5
            r5 = r26
            r26 = r5
            r11 = r32
            r10 = r34
            r5 = r35
            goto L9e6
        Lae3:
            r35 = r5
            goto L9af
        Lae7:
            r12 = r44
            r10 = r17
            r11 = r33
        Laed:
            if (r23 == 0) goto Laf6
            if (r40 == 0) goto Laf2
            goto Laf6
        Laf2:
            r44 = r4
            goto Lb86
        Laf6:
            if (r12 == 0) goto Laf2
            r44 = r4
            boolean r4 = r12.enumerate
            if (r4 != 0) goto Lb02
            java.lang.String[] r4 = r12.valueTypes
            if (r4 == 0) goto Lb1d
        Lb02:
            boolean r4 = r9.constValue
            if (r4 == 0) goto Lb0e
            int r4 = r8.indirections
            if (r4 != 0) goto Lb0e
            boolean r4 = r8.reference
            if (r4 != 0) goto Lb1a
        Lb0e:
            int r4 = r8.indirections
            if (r4 != 0) goto Lb16
            boolean r4 = r8.reference
            if (r4 == 0) goto Lb1a
        Lb16:
            java.lang.String[] r4 = r12.pointerTypes
            if (r4 != 0) goto Lb1d
        Lb1a:
            r26 = 1
            goto Lb1f
        Lb1d:
            r26 = 0
        Lb1f:
            java.lang.String[] r4 = r12.cppNames
            r20 = 0
            r4 = r4[r20]
            boolean r4 = r4.startsWith(r7)
            if (r4 == 0) goto Lb31
            boolean r4 = r12.define
            if (r4 != 0) goto Lb31
            r4 = 1
            goto Lb32
        Lb31:
            r4 = 0
        Lb32:
            if (r26 == 0) goto Lb3e
            r32 = r4
            java.lang.String[] r4 = r12.valueTypes
            if (r4 == 0) goto Lb3c
            int r4 = r4.length
            goto Lb45
        Lb3c:
            r4 = 1
            goto Lb45
        Lb3e:
            r32 = r4
            java.lang.String[] r4 = r12.pointerTypes
            if (r4 == 0) goto Lb3c
            int r4 = r4.length
        Lb45:
            if (r41 >= 0) goto Lb4b
            r34 = r4
            r4 = 0
            goto Lb51
        Lb4b:
            int r33 = r41 % r4
            r34 = r4
            r4 = r33
        Lb51:
            r8.infoNumber = r4
            if (r26 == 0) goto Lb61
            r33 = r4
            java.lang.String[] r4 = r12.valueTypes
            if (r4 == 0) goto Lb5e
            r4 = r4[r33]
            goto Lb6c
        Lb5e:
            java.lang.String r4 = r9.javaName
            goto Lb6c
        Lb61:
            r33 = r4
            java.lang.String[] r4 = r12.pointerTypes
            if (r4 == 0) goto Lb6a
            r4 = r4[r33]
            goto Lb6c
        Lb6a:
            java.lang.String r4 = r9.javaName
        Lb6c:
            r9.javaName = r4
            java.lang.String r4 = r1.shorten(r4)
            r9.javaName = r4
            boolean r12 = r12.cast
            if (r12 == 0) goto Lb82
            java.lang.String r12 = r9.cppName
            boolean r4 = r12.equals(r4)
            if (r4 != 0) goto Lb82
            r4 = 1
            goto Lb83
        Lb82:
            r4 = 0
        Lb83:
            r4 = r42 | r4
            goto Lb8e
        Lb86:
            r4 = r42
            r26 = 0
            r32 = 0
            r34 = 1
        Lb8e:
            if (r26 == 0) goto Lb9b
            boolean r12 = r1.virtualize
            if (r12 == 0) goto Lb95
            goto Lb9b
        Lb95:
            r33 = r13
            r37 = r15
            goto Lcc5
        Lb9b:
            if (r26 != 0) goto Lbc9
            int r12 = r8.indirections
            if (r12 != 0) goto Lbc9
            boolean r12 = r8.reference
            if (r12 != 0) goto Lbc9
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r42 = r4
            java.lang.String r4 = r9.annotations
            r12.append(r4)
            boolean r4 = r8.rvalue
            if (r4 == 0) goto Lbb8
            java.lang.String r4 = "@ByRef(true) "
            goto Lbba
        Lbb8:
            java.lang.String r4 = "@ByVal "
        Lbba:
            r12.append(r4)
            java.lang.String r4 = r12.toString()
            r9.annotations = r4
            r33 = r13
        Lbc5:
            r37 = r15
            goto Lc9f
        Lbc9:
            r42 = r4
            int r4 = r8.indirections
            java.lang.String r12 = "@ByPtrRef "
            r33 = r4
            java.lang.String r4 = "@ByPtrPtr "
            if (r33 != 0) goto Lbfc
            r33 = r13
            boolean r13 = r8.reference
            if (r13 == 0) goto Lbfe
            java.lang.String r13 = r9.javaName
            boolean r13 = r13.contains(r4)
            if (r13 == 0) goto Lbec
            java.lang.String r13 = r9.javaName
            java.lang.String r4 = r13.replace(r4, r12)
            r9.javaName = r4
            goto Lbc5
        Lbec:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r12 = r9.annotations
            java.lang.String r13 = "@ByRef "
            java.lang.String r4 = J3.B.a(r4, r12, r13)
            r9.annotations = r4
            goto Lbc5
        Lbfc:
            r33 = r13
        Lbfe:
            java.lang.String r13 = r9.javaName
            boolean r13 = r13.contains(r12)
            if (r13 != 0) goto Lc20
            int r13 = r8.indirections
            r37 = r15
            r15 = 1
            if (r13 != r15) goto Lc22
            boolean r13 = r8.reference
            if (r13 == 0) goto Lc22
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r13 = r9.annotations
            java.lang.String r4 = J3.B.a(r4, r13, r12)
            r9.annotations = r4
            goto Lc9f
        Lc20:
            r37 = r15
        Lc22:
            java.lang.String r13 = r9.javaName
            boolean r13 = r13.contains(r4)
            if (r13 != 0) goto Lc57
            int r13 = r8.indirections
            r15 = 2
            if (r13 != r15) goto Lc57
            boolean r13 = r8.reference
            if (r13 != 0) goto Lc57
            if (r41 >= 0) goto Lc3f
            java.lang.String r13 = r9.javaName
            java.lang.String r15 = "PointerPointer"
            boolean r13 = r13.equals(r15)
            if (r13 == 0) goto Lc57
        Lc3f:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = r9.annotations
            java.lang.String r4 = J3.B.a(r12, r13, r4)
            r9.annotations = r4
            java.lang.String r4 = r9.cppName
            java.lang.String r12 = "void"
            boolean r4 = r4.equals(r12)
            r4 = r42 | r4
            goto Lca1
        Lc57:
            int r13 = r8.indirections
            r15 = 2
            if (r13 < r15) goto Lc9f
            int r13 = r8.infoNumber
            int r13 = r13 + r34
            r8.infoNumber = r13
            java.lang.String r13 = r9.javaName
            boolean r12 = r13.contains(r12)
            if (r12 != 0) goto Lc8a
            boolean r12 = r8.reference
            if (r12 == 0) goto Lc6f
            goto Lc8a
        Lc6f:
            java.lang.String r12 = r9.javaName
            boolean r12 = r12.contains(r4)
            if (r12 != 0) goto Lc7c
            int r12 = r8.indirections
            r13 = 3
            if (r12 < r13) goto Lc99
        Lc7c:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = r9.annotations
            java.lang.String r4 = J3.B.a(r12, r13, r4)
            r9.annotations = r4
            goto Lc99
        Lc8a:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r12 = r9.annotations
            java.lang.String r13 = "@ByRef "
            java.lang.String r4 = J3.B.a(r4, r12, r13)
            r9.annotations = r4
        Lc99:
            java.lang.String r4 = "PointerPointer"
            r9.javaName = r4
            r4 = 1
            goto Lca1
        Lc9f:
            r4 = r42
        Lca1:
            if (r4 != 0) goto Lcc5
            java.lang.String r12 = r9.javaName
            java.lang.String r13 = "@Cast"
            boolean r12 = r12.contains(r13)
            if (r12 != 0) goto Lcc5
            boolean r12 = r9.constValue
            if (r12 == 0) goto Lcc5
            if (r32 != 0) goto Lcc5
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "@Const "
            r12.<init>(r13)
            java.lang.String r13 = r9.annotations
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            r9.annotations = r12
        Lcc5:
            java.lang.String r12 = "@Cast(\""
            if (r4 != 0) goto Lce3
            if (r26 == 0) goto Ld64
            boolean r4 = r8.rvalue
            if (r4 == 0) goto Ld64
            java.lang.String r4 = r9.annotations
            java.lang.String r13 = "@"
            boolean r4 = r4.contains(r13)
            if (r4 != 0) goto Ld64
            java.lang.String r4 = r9.javaName
            java.lang.String r13 = "@"
            boolean r4 = r4.contains(r13)
            if (r4 != 0) goto Ld64
        Lce3:
            int r4 = r8.indirections
            if (r4 != 0) goto Lcf3
            boolean r4 = r8.reference
            if (r4 == 0) goto Lcf3
            r4 = 38
            r13 = r43
            java.lang.String r11 = r11.replace(r4, r13)
        Lcf3:
            if (r26 != 0) goto Ld01
            int r4 = r8.indirections
            if (r4 != 0) goto Ld01
            boolean r4 = r8.rvalue
            if (r4 == 0) goto Ld01
            java.lang.String r11 = r11.replace(r5, r3)
        Ld01:
            if (r26 == 0) goto Ld11
            boolean r4 = r9.constValue
            if (r4 == 0) goto Ld11
            boolean r4 = r8.reference
            if (r4 == 0) goto Ld11
            r13 = 1
            r15 = 0
            java.lang.String r11 = J3.F.c(r13, r15, r11)
        Ld11:
            boolean r4 = r9.constValue
            if (r4 == 0) goto Ld1f
            boolean r4 = r11.startsWith(r7)
            if (r4 != 0) goto Ld1f
            java.lang.String r11 = r7.concat(r11)
        Ld1f:
            if (r10 == 0) goto Ld37
            java.lang.String r4 = "@Cast({\""
            java.lang.String r13 = "\", \""
            java.lang.String r15 = "\"}) "
            java.lang.StringBuilder r4 = A6.m.b(r4, r11, r13, r10, r15)
            java.lang.String r10 = r9.annotations
            r4.append(r10)
            java.lang.String r4 = r4.toString()
            r9.annotations = r4
            goto Ld64
        Ld37:
            if (r26 != 0) goto Ld55
            int r4 = r8.indirections
            if (r4 != 0) goto Ld55
            boolean r4 = r8.reference
            if (r4 != 0) goto Ld55
            boolean r4 = r8.rvalue
            if (r4 != 0) goto Ld55
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r10 = r9.annotations
            java.lang.String r13 = "*\") "
            java.lang.String r4 = I3.C1283d.e(r4, r10, r12, r11, r13)
            r9.annotations = r4
            goto Ld64
        Ld55:
            java.lang.StringBuilder r4 = H.C1151a.h(r12, r11, r6)
            java.lang.String r10 = r9.annotations
            r4.append(r10)
            java.lang.String r4 = r4.toString()
            r9.annotations = r4
        Ld64:
            r4 = r28
            if (r28 == 0) goto Ld6b
            java.lang.String r10 = r4.arguments
            goto Ld6d
        Ld6b:
            java.lang.String r10 = r8.cppName
        Ld6d:
            r8.javaName = r10
            if (r40 != 0) goto Lda5
            java.lang.String r10 = r8.cppName
            java.lang.String[] r10 = r1.qualify(r10)
            int r11 = r10.length
            r13 = r17
            r15 = 0
        Ld7b:
            if (r15 >= r11) goto Lda2
            r13 = r10[r15]
            r28 = r4
            org.bytedeco.javacpp.tools.InfoMap r4 = r0.infoMap
            r42 = r10
            r10 = 0
            org.bytedeco.javacpp.tools.Info r4 = r4.getFirst(r13, r10)
            if (r4 == 0) goto Ld90
            r8.cppName = r13
            r13 = r4
            goto Lda9
        Ld90:
            org.bytedeco.javacpp.tools.InfoMap r10 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r10 = r10.getFirst(r13)
            if (r10 == 0) goto Ld9a
            r8.cppName = r13
        Ld9a:
            int r15 = r15 + 1
            r10 = r42
            r13 = r4
            r4 = r28
            goto Ld7b
        Lda2:
            r28 = r4
            goto Lda9
        Lda5:
            r28 = r4
            r13 = r17
        Lda9:
            if (r36 == 0) goto Ldb2
            java.lang.String[] r4 = r2.pointerTypes
            r20 = 0
            r4 = r4[r20]
            goto Ldb4
        Ldb2:
            java.lang.String r4 = r8.javaName
        Ldb4:
            if (r28 != 0) goto Lde6
            if (r40 != 0) goto Lde6
            if (r13 == 0) goto Lde6
            java.lang.String[] r10 = r13.javaNames
            if (r10 == 0) goto Lde6
            int r10 = r10.length
            if (r10 <= 0) goto Lde6
            boolean r10 = r8.operator
            if (r10 != 0) goto Ldde
            java.lang.String[] r10 = r13.cppNames
            r20 = 0
            r10 = r10[r20]
            boolean r10 = org.bytedeco.javacpp.tools.Templates.notExists(r10)
            if (r10 != 0) goto Lde0
            java.lang.String r10 = r8.cppName
            java.lang.String[] r11 = r13.cppNames
            r11 = r11[r20]
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto Lde6
            goto Lde0
        Ldde:
            r20 = 0
        Lde0:
            java.lang.String[] r10 = r13.javaNames
            r10 = r10[r20]
            r8.javaName = r10
        Lde6:
            if (r13 == 0) goto Le15
            java.lang.String[] r10 = r13.annotations
            if (r10 == 0) goto Le15
            int r11 = r10.length
            r13 = 0
        Ldee:
            if (r13 >= r11) goto Le15
            r15 = r10[r13]
            r26 = r10
            java.lang.String r10 = r9.annotations
            boolean r10 = r10.contains(r15)
            if (r10 != 0) goto Le0c
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r28 = r11
            java.lang.String r11 = r9.annotations
            java.lang.String r10 = F9.k.c(r10, r11, r15, r14)
            r9.annotations = r10
            goto Le0e
        Le0c:
            r28 = r11
        Le0e:
            int r13 = r13 + 1
            r10 = r26
            r11 = r28
            goto Ldee
        Le15:
            r8.type = r9
            java.lang.String r10 = r8.javaName
            r8.signature = r10
            org.bytedeco.javacpp.tools.Parameters r10 = r8.parameters
            if (r10 != 0) goto Le25
            if (r36 == 0) goto Le22
            goto Le25
        Le22:
            r3 = r6
            goto L122c
        Le25:
            if (r10 == 0) goto Le31
            int r11 = r8.infoNumber
            int r10 = r10.infoNumber
            int r10 = java.lang.Math.max(r11, r10)
            r8.infoNumber = r10
        Le31:
            org.bytedeco.javacpp.tools.Parameters r10 = r8.parameters
            if (r10 == 0) goto Le53
            if (r16 != 0) goto Le53
            if (r23 != 0) goto Le53
            if (r21 != 0) goto Le53
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r8.signature
            r2.append(r3)
            org.bytedeco.javacpp.tools.Parameters r3 = r8.parameters
            java.lang.String r3 = r3.signature
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r8.signature = r2
            goto Le22
        Le53:
            if (r33 == 0) goto Le71
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r11 = r37
            java.lang.String r13 = r11.text
            r10.append(r13)
            java.lang.String r13 = "@Convention(\""
            r10.append(r13)
            r13 = r33
            java.lang.String r13 = r13.cppName
            java.lang.String r10 = J3.B.a(r10, r13, r6)
            r11.text = r10
            goto Le73
        Le71:
            r11 = r37
        Le73:
            org.bytedeco.javacpp.tools.Type r10 = r8.type
            if (r10 == 0) goto Lec7
            java.lang.String r13 = r10.cppName
            boolean r10 = r10.constValue
            if (r10 == 0) goto Le87
            boolean r10 = r13.startsWith(r7)
            if (r10 != 0) goto Le87
            java.lang.String r13 = r7.concat(r13)
        Le87:
            r10 = 0
        Le88:
            int r15 = r8.indirections
            if (r10 >= r15) goto Le93
            java.lang.String r13 = A.c.d(r13, r3)
            int r10 = r10 + 1
            goto Le88
        Le93:
            boolean r10 = r8.reference
            if (r10 == 0) goto Le9e
            r10 = r31
            java.lang.String r13 = A.c.d(r13, r10)
            goto Lea0
        Le9e:
            r10 = r31
        Lea0:
            boolean r15 = r8.rvalue
            if (r15 == 0) goto Lea8
            java.lang.String r13 = A.c.d(r13, r5)
        Lea8:
            org.bytedeco.javacpp.tools.Type r15 = r8.type
            boolean r15 = r15.constPointer
            if (r15 == 0) goto Lebd
            r15 = r44
            boolean r23 = r13.endsWith(r15)
            if (r23 != 0) goto Leba
            java.lang.String r13 = r13.concat(r15)
        Leba:
            r1 = r35
            goto Lec0
        Lebd:
            r15 = r44
            goto Leba
        Lec0:
            java.lang.String r13 = A.b.e(r1, r13)
            r35 = r1
            goto Led0
        Lec7:
            r15 = r44
            r10 = r31
            r1 = r35
            r13 = r1
            r35 = r13
        Led0:
            java.lang.String r1 = " (*)("
            java.lang.String r1 = A.c.d(r13, r1)
            org.bytedeco.javacpp.tools.Parameters r13 = r8.parameters
            if (r13 == 0) goto Lf51
            org.bytedeco.javacpp.tools.Declarator[] r13 = r13.declarators
            r42 = r1
            int r1 = r13.length
            r43 = r6
            r44 = r12
            r23 = r13
            r12 = r35
            r6 = 0
            r13 = r42
        Leea:
            if (r6 >= r1) goto Lf4d
            r26 = r1
            r1 = r23[r6]
            if (r1 == 0) goto Lf3e
            r28 = r6
            org.bytedeco.javacpp.tools.Type r6 = r1.type
            r31 = r2
            java.lang.String r2 = r6.cppName
            boolean r6 = r6.constValue
            if (r6 == 0) goto Lf08
            boolean r6 = r2.startsWith(r7)
            if (r6 != 0) goto Lf08
            java.lang.String r2 = r7.concat(r2)
        Lf08:
            r32 = r7
            r6 = 0
        Lf0b:
            int r7 = r1.indirections
            if (r6 >= r7) goto Lf16
            java.lang.String r2 = A.c.d(r2, r3)
            int r6 = r6 + 1
            goto Lf0b
        Lf16:
            boolean r6 = r1.reference
            if (r6 == 0) goto Lf1e
            java.lang.String r2 = A.c.d(r2, r10)
        Lf1e:
            boolean r6 = r1.rvalue
            if (r6 == 0) goto Lf26
            java.lang.String r2 = A.c.d(r2, r5)
        Lf26:
            org.bytedeco.javacpp.tools.Type r1 = r1.type
            boolean r1 = r1.constPointer
            if (r1 == 0) goto Lf36
            boolean r1 = r2.endsWith(r15)
            if (r1 != 0) goto Lf36
            java.lang.String r2 = r2.concat(r15)
        Lf36:
            java.lang.String r1 = J3.C1334e.a(r13, r12, r2)
            java.lang.String r12 = ", "
            r13 = r1
            goto Lf44
        Lf3e:
            r31 = r2
            r28 = r6
            r32 = r7
        Lf44:
            int r6 = r28 + 1
            r1 = r26
            r2 = r31
            r7 = r32
            goto Leea
        Lf4d:
            r1 = r13
        Lf4e:
            r31 = r2
            goto Lf58
        Lf51:
            r42 = r1
            r43 = r6
            r44 = r12
            goto Lf4e
        Lf58:
            org.bytedeco.javacpp.tools.InfoMap r2 = r0.infoMap
            java.lang.String r5 = ")"
            java.lang.String r1 = A.c.d(r1, r5)
            org.bytedeco.javacpp.tools.Info r2 = r2.getFirst(r1)
            if (r2 != 0) goto Lf6e
            org.bytedeco.javacpp.tools.InfoMap r2 = r0.infoMap
            java.lang.String r5 = r8.cppName
            org.bytedeco.javacpp.tools.Info r2 = r2.getFirst(r5)
        Lf6e:
            if (r4 == 0) goto Lf8e
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r10 = 0
            char r6 = r4.charAt(r10)
            char r6 = java.lang.Character.toUpperCase(r6)
            r5.append(r6)
            r12 = 1
            java.lang.String r6 = r4.substring(r12)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            goto Lf90
        Lf8e:
            r5 = r17
        Lf90:
            if (r2 == 0) goto Lfa4
            java.lang.String[] r6 = r2.pointerTypes
            if (r6 == 0) goto Lfa4
            int r7 = r6.length
            if (r7 <= 0) goto Lfa4
            if (r41 >= 0) goto Lf9d
            r4 = 0
            goto Lfa0
        Lf9d:
            int r4 = r6.length
            int r4 = r41 % r4
        Lfa0:
            r4 = r6[r4]
            goto L1013
        Lfa4:
            if (r21 == 0) goto Lfb3
            if (r4 == 0) goto Lfb3
            int r6 = r4.length()
            if (r6 <= 0) goto Lfb3
            r6 = r40
            if (r4 == r6) goto Lfb3
            goto L1013
        Lfb3:
            org.bytedeco.javacpp.tools.Parameters r4 = r8.parameters
            if (r4 == 0) goto Lfcf
            java.lang.String r4 = r4.signature
            int r4 = r4.length()
            if (r4 <= 0) goto Lfcf
            java.lang.StringBuilder r4 = G3.f.c(r5)
            org.bytedeco.javacpp.tools.Parameters r5 = r8.parameters
            java.lang.String r5 = r5.signature
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            goto L1013
        Lfcf:
            java.lang.String r4 = r9.javaName
            java.lang.String r6 = "void"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L1012
            java.lang.String r4 = r9.javaName
            java.lang.String r4 = r4.trim()
            r6 = 32
            int r6 = r4.lastIndexOf(r6)
            r12 = 1
            if (r6 <= 0) goto Lfed
            int r6 = r6 + r12
            java.lang.String r4 = r4.substring(r6)
        Lfed:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r10 = 0
            char r7 = r4.charAt(r10)
            char r7 = java.lang.Character.toUpperCase(r7)
            r6.append(r7)
            java.lang.String r4 = r4.substring(r12)
            r6.append(r4)
            java.lang.String r4 = "_"
            r6.append(r4)
            r6.append(r5)
            java.lang.String r4 = r6.toString()
            goto L1013
        L1012:
            r4 = r5
        L1013:
            if (r2 == 0) goto L102f
            java.lang.String[] r5 = r2.annotations
            if (r5 == 0) goto L102f
            int r6 = r5.length
            r7 = 0
        L101b:
            if (r7 >= r6) goto L102f
            r10 = r5[r7]
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = r11.text
            java.lang.String r10 = F9.k.c(r12, r13, r10, r14)
            r11.text = r10
            int r7 = r7 + 1
            goto L101b
        L102f:
            if (r4 != 0) goto L1033
            java.lang.String r4 = "null"
        L1033:
            java.lang.String r4 = removeAnnotations(r4)
            java.lang.String r5 = "Pointer"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L1188
            java.lang.String r5 = "long"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L1188
            org.bytedeco.javacpp.tools.Type r5 = new org.bytedeco.javacpp.tools.Type
            r5.<init>(r4)
            r11.type = r5
            org.bytedeco.javacpp.tools.InfoMap r5 = r0.infoMap
            java.lang.String r6 = "function/pointers"
            java.util.List r5 = r5.get(r6)
            java.util.Iterator r5 = r5.iterator()
        L105a:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L1082
            java.lang.Object r6 = r5.next()
            org.bytedeco.javacpp.tools.Info r6 = (org.bytedeco.javacpp.tools.Info) r6
            if (r6 == 0) goto L105a
            java.lang.String[] r6 = r6.annotations
            if (r6 == 0) goto L105a
            int r7 = r6.length
            r10 = 0
        L106e:
            if (r10 >= r7) goto L105a
            r12 = r6[r10]
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r15 = r11.text
            java.lang.String r12 = F9.k.c(r13, r15, r12, r14)
            r11.text = r12
            int r10 = r10 + 1
            goto L106e
        L1082:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r11.text
            r5.append(r6)
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            org.bytedeco.javacpp.tools.Token r6 = r6.get()
            org.bytedeco.javacpp.tools.Token r7 = org.bytedeco.javacpp.tools.Token.CONST
            org.bytedeco.javacpp.tools.Token r10 = org.bytedeco.javacpp.tools.Token.__CONST
            org.bytedeco.javacpp.tools.Token r12 = org.bytedeco.javacpp.tools.Token.CONSTEXPR
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r10, r12}
            boolean r6 = r6.match(r7)
            if (r6 == 0) goto L10a5
            java.lang.String r6 = "@Const "
            goto L10a7
        L10a5:
            r6 = r35
        L10a7:
            java.lang.String r7 = "public static class "
            java.lang.String r10 = " extends FunctionPointer {\n    static { Loader.load(); }\n    /** Pointer cast constructor. Invokes {@link Pointer#Pointer(Pointer)}. */\n    public    "
            G4.A.c(r5, r6, r7, r4, r10)
            r5.append(r4)
            java.lang.String r6 = "(Pointer p) { super(p); }\n"
            r5.append(r6)
            if (r31 == 0) goto L10bb
            r6 = r35
            goto L10c3
        L10bb:
            java.lang.String r6 = "    protected "
            java.lang.String r7 = "() { allocate(); }\n    private native void allocate();\n"
            java.lang.String r6 = F9.j.c(r6, r4, r7)
        L10c3:
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r11.text = r5
            if (r36 == 0) goto L1117
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r11.text
            r5.append(r6)
            java.lang.String r6 = "    public native "
            r5.append(r6)
            java.lang.String r6 = r9.annotations
            r5.append(r6)
            java.lang.String r6 = r9.javaName
            r5.append(r6)
            java.lang.String r6 = " get("
            r5.append(r6)
            r6 = r31
            java.lang.String[] r7 = r6.pointerTypes
            r20 = 0
            r7 = r7[r20]
            java.lang.String r10 = " o);\n    public native "
            java.lang.String r12 = " put("
            G4.A.c(r5, r7, r10, r4, r12)
            java.lang.String[] r6 = r6.pointerTypes
            r6 = r6[r20]
            r5.append(r6)
            java.lang.String r6 = " o, "
            r5.append(r6)
            java.lang.String r6 = r9.annotations
            r5.append(r6)
            java.lang.String r6 = r9.javaName
            java.lang.String r7 = " v);\n}\n"
            java.lang.String r5 = J3.B.a(r5, r6, r7)
            r11.text = r5
            goto L1188
        L1117:
            r6 = r31
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = r11.text
            r5.append(r7)
            java.lang.String r7 = "    public native "
            r5.append(r7)
            java.lang.String r7 = r9.annotations
            r5.append(r7)
            java.lang.String r7 = r9.javaName
            r5.append(r7)
            java.lang.String r7 = " call"
            r5.append(r7)
            if (r6 == 0) goto L117c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r10 = "("
            r7.<init>(r10)
            java.lang.String[] r6 = r6.pointerTypes
            r20 = 0
            r6 = r6[r20]
            r7.append(r6)
            java.lang.String r6 = " o"
            r7.append(r6)
            org.bytedeco.javacpp.tools.Parameters r6 = r8.parameters
            java.lang.String r6 = r6.list
            r12 = 1
            char r6 = r6.charAt(r12)
            r10 = r18
            if (r6 != r10) goto L115e
            java.lang.String r6 = ")"
            goto L1174
        L115e:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r10 = ", "
            r6.<init>(r10)
            org.bytedeco.javacpp.tools.Parameters r10 = r8.parameters
            java.lang.String r10 = r10.list
            java.lang.String r10 = r10.substring(r12)
            r6.append(r10)
            java.lang.String r6 = r6.toString()
        L1174:
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            goto L1180
        L117c:
            org.bytedeco.javacpp.tools.Parameters r6 = r8.parameters
            java.lang.String r6 = r6.list
        L1180:
            java.lang.String r7 = ";\n}\n"
            java.lang.String r5 = J3.B.a(r5, r6, r7)
            r11.text = r5
        L1188:
            r11.signature = r4
            org.bytedeco.javacpp.tools.Declarator r5 = new org.bytedeco.javacpp.tools.Declarator
            r5.<init>()
            r11.declarator = r5
            org.bytedeco.javacpp.tools.Type r6 = new org.bytedeco.javacpp.tools.Type
            java.lang.String r7 = r9.javaName
            r6.<init>(r7)
            r5.type = r6
            org.bytedeco.javacpp.tools.Declarator r5 = r11.declarator
            org.bytedeco.javacpp.tools.Parameters r6 = r8.parameters
            r5.parameters = r6
            if (r2 == 0) goto L11b6
            java.lang.String r5 = r2.javaText
            if (r5 == 0) goto L11b6
            r11.text = r5
            r11.signature = r5
            r5 = r17
            r11.declarator = r5
            boolean r5 = r2.define
            r22 = 1
            r5 = r5 ^ 1
            r11.custom = r5
        L11b6:
            if (r2 == 0) goto L11c0
            boolean r5 = r2.skip
            if (r5 != 0) goto L11bd
            goto L11c0
        L11bd:
            r5 = r16
            goto L11c3
        L11c0:
            r8.definition = r11
            goto L11bd
        L11c3:
            r8.indirections = r5
            r12 = 1
            if (r45 == 0) goto L11d7
            if (r5 <= r12) goto L11d7
            int r6 = r8.indices
            int r7 = r6 + 1
            r8.indices = r7
            r24 = -1
            r29[r6] = r24
            int r5 = r5 - r12
            r8.indirections = r5
        L11d7:
            if (r36 != 0) goto L11dc
            r5 = 0
            r8.parameters = r5
        L11dc:
            int r5 = r8.indirections
            if (r5 <= r12) goto L1210
            r5 = r19
            int r2 = r1.indexOf(r5)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r5 = r44
            r4.<init>(r5)
            int r2 = r2 + r12
            r10 = 0
            java.lang.String r5 = r1.substring(r10, r2)
            r4.append(r5)
            r4.append(r3)
            java.lang.String r1 = r1.substring(r2)
            r4.append(r1)
            r3 = r43
            r4.append(r3)
            java.lang.String r1 = r4.toString()
            r9.annotations = r1
            java.lang.String r1 = "PointerPointer"
            r9.javaName = r1
            goto L122c
        L1210:
            r3 = r43
            r5 = r44
            if (r2 == 0) goto L121f
            boolean r2 = r2.cast
            if (r2 == 0) goto L121f
            java.lang.String r5 = F9.j.c(r5, r1, r3)
            goto L1228
        L121f:
            boolean r1 = r8.constPointer
            if (r1 == 0) goto L1226
            java.lang.String r5 = "@Const "
            goto L1228
        L1226:
            r5 = r35
        L1228:
            r9.annotations = r5
            r9.javaName = r4
        L122c:
            java.lang.String r1 = r8.cppName
            if (r1 == 0) goto L128e
            r2 = r39
            java.lang.String r4 = r2.namespace
            if (r4 == 0) goto L1260
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r2.namespace
            r4.append(r5)
            r5 = r27
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            boolean r4 = r1.startsWith(r4)
            if (r4 == 0) goto L1262
            java.lang.String r1 = r8.cppName
            java.lang.String r4 = r2.namespace
            int r4 = r4.length()
            r30 = 2
            int r4 = r4 + 2
            java.lang.String r1 = r1.substring(r4)
            goto L1262
        L1260:
            r5 = r27
        L1262:
            java.lang.String r4 = org.bytedeco.javacpp.tools.Templates.strip(r1)
            org.bytedeco.javacpp.tools.Type r6 = r8.type
            boolean r6 = r6.friend
            if (r6 == 0) goto L126d
            r1 = r4
        L126d:
            java.lang.String r6 = r8.javaName
            boolean r6 = r1.equals(r6)
            if (r6 != 0) goto L128e
            boolean r4 = r4.contains(r5)
            if (r4 == 0) goto L127f
            java.lang.String r2 = r2.javaName
            if (r2 != 0) goto L128e
        L127f:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = r9.annotations
            java.lang.String r5 = "@Name(\""
            java.lang.String r1 = I3.C1283d.e(r2, r4, r5, r1, r3)
            r9.annotations = r1
        L128e:
            r15 = r25
        L1290:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            r18 = 41
            java.lang.Character r2 = java.lang.Character.valueOf(r18)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            boolean r1 = r1.match(r2)
            if (r1 == 0) goto L12b0
            if (r15 <= 0) goto L12b0
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            r1.next()
            int r15 = r15 + (-1)
            goto L1290
        L12b0:
            return r8
    }

    public java.lang.String downcast(org.bytedeco.javacpp.tools.Type r6, org.bytedeco.javacpp.tools.Type r7, boolean r8) {
            r5 = this;
            java.lang.String r0 = ""
            if (r8 == 0) goto L12
            java.util.Set<java.lang.String> r8 = r5.polymorphicClasses
            java.lang.String r1 = r7.javaName
            boolean r8 = r8.contains(r1)
            if (r8 == 0) goto L11
            java.lang.String r8 = "dynamic"
            goto L14
        L11:
            return r0
        L12:
            java.lang.String r8 = "static"
        L14:
            org.bytedeco.javacpp.tools.InfoMap r5 = r5.infoMap
            java.lang.String r1 = r7.cppName
            java.lang.String r1 = constructorName(r1)
            org.bytedeco.javacpp.tools.Info r5 = r5.getFirst(r1)
            if (r5 == 0) goto L3d
            java.lang.String[] r5 = r5.annotations
            if (r5 == 0) goto L3d
            int r1 = r5.length
            r2 = 0
        L28:
            if (r2 >= r1) goto L3d
            r3 = r5[r2]
            java.lang.String r4 = "@Name"
            boolean r4 = r3.startsWith(r4)
            if (r4 != 0) goto L3a
            java.lang.String r4 = " "
            java.lang.String r0 = J3.C1334e.a(r0, r3, r4)
        L3a:
            int r2 = r2 + 1
            goto L28
        L3d:
            java.lang.String r5 = r6.javaName
            r1 = 46
            int r1 = r5.lastIndexOf(r1)
            int r1 = r1 + 1
            java.lang.String r5 = r5.substring(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "    /** Downcast constructor. */\n    "
            r1.<init>(r2)
            java.lang.String r2 = filterJavaAnnotations(r0)
            r1.append(r2)
            java.lang.String r2 = "public "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r5 = "("
            r1.append(r5)
            java.lang.String r5 = r7.javaName
            java.lang.String r2 = " pointer) { super((Pointer)null); allocate(pointer); }\n"
            java.lang.String r5 = J3.B.a(r1, r5, r2)
            boolean r1 = r0.isEmpty()
            java.lang.String r2 = " pointer);\n"
            if (r1 == 0) goto L9c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r5 = "    @Namespace private native @Name(\""
            r0.append(r5)
            r0.append(r8)
            java.lang.String r5 = "_cast<"
            r0.append(r5)
            java.lang.String r5 = r6.cppName
            r0.append(r5)
            java.lang.String r5 = "*>\") void allocate("
            r0.append(r5)
            java.lang.String r5 = r7.javaName
            java.lang.String r5 = J3.B.a(r0, r5, r2)
            return r5
        L9c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r5)
            java.lang.String r5 = "    @Namespace private native "
            r1.append(r5)
            r1.append(r0)
            java.lang.String r5 = "@Name(\"SHARED_PTR_NAMESPACE::"
            r1.append(r5)
            r1.append(r8)
            java.lang.String r5 = "_pointer_cast<"
            r1.append(r5)
            java.lang.String r5 = r6.cppName
            r1.append(r5)
            java.lang.String r5 = ", "
            r1.append(r5)
            java.lang.String r5 = r7.cppName
            java.lang.String r6 = ">\") void allocate("
            T1.a.a(r1, r5, r6, r0)
            java.lang.String r5 = r7.javaName
            java.lang.String r5 = J3.B.a(r1, r5, r2)
            return r5
    }

    public boolean enumeration(org.bytedeco.javacpp.tools.Context r52, org.bytedeco.javacpp.tools.DeclarationList r53) throws org.bytedeco.javacpp.tools.ParserException {
            r51 = this;
            r0 = r51
            r1 = r52
            r2 = r53
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            int r4 = r3.index
            org.bytedeco.javacpp.tools.Token r3 = r3.get()
            java.lang.String r3 = r3.spacing
            org.bytedeco.javacpp.tools.TokenIndexer r5 = r0.tokens
            org.bytedeco.javacpp.tools.Token r5 = r5.get()
            org.bytedeco.javacpp.tools.Token r6 = org.bytedeco.javacpp.tools.Token.TYPEDEF
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            boolean r5 = r5.match(r6)
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            org.bytedeco.javacpp.tools.Token r6 = r6.get()
        L26:
            org.bytedeco.javacpp.tools.Token r7 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            boolean r7 = r6.match(r7)
            if (r7 != 0) goto Lae6
            org.bytedeco.javacpp.tools.Token r7 = org.bytedeco.javacpp.tools.Token.ENUM
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            boolean r7 = r6.match(r7)
            r9 = 5
            if (r7 == 0) goto Lac1
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            r7 = 1
            org.bytedeco.javacpp.tools.Token r6 = r6.get(r7)
            org.bytedeco.javacpp.tools.Token r10 = org.bytedeco.javacpp.tools.Token.CLASS
            org.bytedeco.javacpp.tools.Token r11 = org.bytedeco.javacpp.tools.Token.STRUCT
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r11}
            boolean r6 = r6.match(r10)
            if (r6 == 0) goto L6a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r10 = "enum "
            r6.<init>(r10)
            org.bytedeco.javacpp.tools.TokenIndexer r10 = r0.tokens
            org.bytedeco.javacpp.tools.Token r10 = r10.next()
            r6.append(r10)
            java.lang.String r6 = r6.toString()
            r10 = r7
            goto L6d
        L6a:
            java.lang.String r6 = "enum"
            r10 = 0
        L6d:
            r11 = 123(0x7b, float:1.72E-43)
            if (r5 == 0) goto L9f
            org.bytedeco.javacpp.tools.TokenIndexer r12 = r0.tokens
            org.bytedeco.javacpp.tools.Token r12 = r12.get(r7)
            java.lang.Character r13 = java.lang.Character.valueOf(r11)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            boolean r12 = r12.match(r13)
            if (r12 != 0) goto L9f
            org.bytedeco.javacpp.tools.TokenIndexer r12 = r0.tokens
            r13 = 2
            org.bytedeco.javacpp.tools.Token r12 = r12.get(r13)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            boolean r12 = r12.match(r13)
            if (r12 == 0) goto L9f
            org.bytedeco.javacpp.tools.TokenIndexer r12 = r0.tokens
            r12.next()
        L9f:
            java.util.HashMap r12 = new java.util.HashMap
            r12.<init>()
            org.bytedeco.javacpp.tools.TokenIndexer r13 = r0.tokens
            org.bytedeco.javacpp.tools.Token r13 = r13.next()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r9)
            java.lang.Character r15 = java.lang.Character.valueOf(r11)
            r16 = 58
            r17 = r9
            java.lang.Character r9 = java.lang.Character.valueOf(r16)
            r18 = 59
            r19 = r11
            java.lang.Character r11 = java.lang.Character.valueOf(r18)
            java.lang.Object[] r9 = new java.lang.Object[]{r14, r15, r9, r11}
            org.bytedeco.javacpp.tools.Token r9 = r13.expect(r9)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r17)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            boolean r11 = r9.match(r11)
            java.lang.String r13 = ""
            if (r11 == 0) goto Lfd
            org.bytedeco.javacpp.tools.Attribute r9 = r0.attribute(r7)
        Lde:
            if (r9 == 0) goto Le9
            boolean r9 = r9.annotation
            if (r9 == 0) goto Le9
            org.bytedeco.javacpp.tools.Attribute r9 = r0.attribute(r7)
            goto Lde
        Le9:
            org.bytedeco.javacpp.tools.TokenIndexer r9 = r0.tokens
            org.bytedeco.javacpp.tools.Token r9 = r9.get()
            java.lang.String r9 = r9.value
            org.bytedeco.javacpp.tools.TokenIndexer r11 = r0.tokens
            org.bytedeco.javacpp.tools.Token r11 = r11.next()
            r50 = r11
            r11 = r9
            r9 = r50
            goto Lfe
        Lfd:
            r11 = r13
        Lfe:
            java.lang.Character r14 = java.lang.Character.valueOf(r16)
            java.lang.Object[] r14 = new java.lang.Object[]{r14}
            boolean r14 = r9.match(r14)
            java.lang.String r15 = "public static final "
            if (r14 == 0) goto L130
            org.bytedeco.javacpp.tools.TokenIndexer r9 = r0.tokens
            r9.next()
            org.bytedeco.javacpp.tools.Type r9 = r51.type(r52)
            java.lang.String r14 = r9.cppName
            java.lang.String r9 = r9.javaName
            java.lang.String r16 = A.b.e(r15, r9)
            r20 = 0
            org.bytedeco.javacpp.tools.TokenIndexer r8 = r0.tokens
            org.bytedeco.javacpp.tools.Token r8 = r8.get()
            r21 = r9
            r9 = r8
            r8 = r14
            r14 = r21
        L12d:
            r21 = r7
            goto L138
        L130:
            r20 = 0
            java.lang.String r14 = "int"
            java.lang.String r16 = "public static final int"
            r8 = r14
            goto L12d
        L138:
            java.lang.String r7 = "@Namespace(\""
            r22 = r5
            java.lang.String r5 = "@Name(\""
            r23 = r8
            java.lang.String r8 = "("
            r24 = r10
            java.lang.String r10 = ";"
            r25 = r6
            java.lang.String r6 = "\") "
            r26 = r10
            java.lang.String r10 = "::"
            r27 = r3
            java.lang.String r3 = " "
            if (r22 != 0) goto L17a
            java.lang.Character r28 = java.lang.Character.valueOf(r18)
            r29 = r12
            java.lang.Object[] r12 = new java.lang.Object[]{r28}
            boolean r12 = r9.match(r12)
            if (r12 == 0) goto L17c
            r34 = r3
            r9 = r13
            r12 = r9
            r42 = r12
            r28 = r20
            r36 = r5
            r38 = r6
            r35 = r7
            r41 = r10
            r39 = r11
            r15 = r14
            r3 = r0
            goto L73a
        L17a:
            r29 = r12
        L17c:
            java.lang.Character r12 = java.lang.Character.valueOf(r19)
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            boolean r9 = r9.match(r12)
            if (r9 != 0) goto L18f
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r0.tokens
            r0.index = r4
            return r20
        L18f:
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.next()
            r9 = r13
            r12 = r9
            r31 = r12
            r32 = r31
            r33 = r32
            r28 = r20
            r30 = r28
        L1a1:
            r34 = r8
            org.bytedeco.javacpp.tools.Token r8 = org.bytedeco.javacpp.tools.Token.EOF
            r35 = 125(0x7d, float:1.75E-43)
            r36 = r3
            java.lang.Character r3 = java.lang.Character.valueOf(r35)
            java.lang.Object[] r3 = new java.lang.Object[]{r8, r3}
            boolean r3 = r4.match(r3)
            if (r3 != 0) goto L722
            java.lang.String r3 = r0.commentBefore()
            boolean r8 = r51.macro(r52, r53)
            r37 = r8
            java.lang.String r8 = ","
            if (r37 == 0) goto L22a
            int r4 = r2.size()
            int r4 = r4 + (-1)
            java.lang.Object r4 = r2.remove(r4)
            org.bytedeco.javacpp.tools.Declaration r4 = (org.bytedeco.javacpp.tools.Declaration) r4
            java.lang.StringBuilder r3 = A.e.e(r12, r3)
            java.lang.String r12 = r4.text
            r3.append(r12)
            java.lang.String r12 = r3.toString()
            boolean r3 = r9.equals(r8)
            if (r3 == 0) goto L212
            java.lang.String r3 = r4.text
            java.lang.String r3 = r3.trim()
            java.lang.String r4 = "//"
            boolean r3 = r3.startsWith(r4)
            if (r3 != 0) goto L212
            java.lang.String r3 = A.b.e(r15, r14)
            r16 = r3
            r38 = r6
            r35 = r7
            r41 = r10
            r39 = r11
            r42 = r13
            r44 = r15
            r9 = r26
            r8 = r34
            r34 = r36
            r3 = r0
            r36 = r5
            r15 = r14
            r0 = r29
            goto L6fe
        L212:
            r3 = r0
            r38 = r6
            r35 = r7
            r41 = r10
            r39 = r11
            r42 = r13
            r44 = r15
            r0 = r29
            r8 = r34
            r34 = r36
            r36 = r5
            r15 = r14
            goto L6fe
        L22a:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            r37 = r4
            java.lang.String r4 = r2.value
            if (r4 == 0) goto L6e8
            int r38 = r4.length()
            if (r38 != 0) goto L25a
            r3 = r0
        L23d:
            r38 = r6
            r35 = r7
            r45 = r9
            r41 = r10
            r39 = r11
            r42 = r13
            r44 = r15
            r0 = r29
            r1 = r31
            r2 = r32
            r8 = r34
            r34 = r36
            r36 = r5
            r15 = r14
            goto L6ec
        L25a:
            if (r24 == 0) goto L267
            java.lang.String r37 = J3.C1334e.a(r11, r10, r4)
            r38 = r4
            r4 = r37
        L264:
            r39 = r11
            goto L26a
        L267:
            r38 = r4
            goto L264
        L26a:
            java.lang.String r11 = r1.namespace
            if (r11 == 0) goto L27c
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r40 = r2
            java.lang.String r2 = r1.namespace
            java.lang.String r4 = F9.k.c(r11, r2, r10, r4)
            goto L27e
        L27c:
            r40 = r2
        L27e:
            org.bytedeco.javacpp.tools.InfoMap r2 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r2 = r2.getFirst(r4)
            if (r2 == 0) goto L297
            java.lang.String[] r11 = r2.javaNames
            if (r11 == 0) goto L297
            r37 = r2
            int r2 = r11.length
            if (r2 <= 0) goto L299
            r2 = r11[r20]
            r41 = r10
            r10 = r2
            r2 = r37
            goto L2bc
        L297:
            r37 = r2
        L299:
            if (r37 != 0) goto L2b7
            org.bytedeco.javacpp.tools.InfoMap r2 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r11 = new org.bytedeco.javacpp.tools.Info
            r41 = r10
            java.lang.String[] r10 = new java.lang.String[]{r4}
            r11.<init>(r10)
            org.bytedeco.javacpp.tools.Info r10 = r11.cppText(r13)
            org.bytedeco.javacpp.tools.Info r10 = r10.translate()
            r2.put(r10)
            r2 = r10
        L2b4:
            r10 = r38
            goto L2bc
        L2b7:
            r41 = r10
            r2 = r37
            goto L2b4
        L2bc:
            org.bytedeco.javacpp.tools.TokenIndexer r11 = r0.tokens
            r11.next()
            r11 = r21
            org.bytedeco.javacpp.tools.Attribute r21 = r0.attribute(r11)
            r38 = r13
            r11 = r21
        L2cb:
            r42 = r13
            if (r11 == 0) goto L2e9
            boolean r13 = r11.annotation
            if (r13 == 0) goto L2e9
            java.lang.StringBuilder r13 = G3.f.c(r38)
            java.lang.String r11 = r11.javaName
            r13.append(r11)
            java.lang.String r38 = r13.toString()
            r11 = 1
            org.bytedeco.javacpp.tools.Attribute r13 = r0.attribute(r11)
            r11 = r13
            r13 = r42
            goto L2cb
        L2e9:
            org.bytedeco.javacpp.tools.TokenIndexer r11 = r0.tokens
            org.bytedeco.javacpp.tools.Token r11 = r11.get()
            r13 = 61
            java.lang.Character r13 = java.lang.Character.valueOf(r13)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            boolean r11 = r11.match(r13)
            r37 = 44
            java.lang.String r13 = "\n"
            if (r11 == 0) goto L4e7
            org.bytedeco.javacpp.tools.TokenIndexer r11 = r0.tokens
            org.bytedeco.javacpp.tools.Token r11 = r11.get()
            java.lang.String r11 = r11.spacing
            int r30 = r11.length()
            r43 = r3
            r44 = r15
            if (r30 <= 0) goto L324
            r3 = r20
            char r15 = r11.charAt(r3)
            r3 = 32
            if (r15 != r3) goto L324
            r3 = 1
            java.lang.String r11 = r11.substring(r3)
        L324:
            org.bytedeco.javacpp.tools.Token r3 = new org.bytedeco.javacpp.tools.Token
            r3.<init>()
            if (r2 == 0) goto L334
            boolean r15 = r2.translate
            if (r15 == 0) goto L330
            goto L334
        L330:
            r15 = 0
        L331:
            r30 = r3
            goto L336
        L334:
            r15 = 1
            goto L331
        L336:
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.next()
            r33 = r30
            r30 = r15
            r15 = r33
            r46 = r11
            r33 = r28
            r45 = r42
            r28 = 0
        L34a:
            org.bytedeco.javacpp.tools.Token r11 = org.bytedeco.javacpp.tools.Token.EOF
            r47 = 35
            r48 = r15
            java.lang.Character r15 = java.lang.Character.valueOf(r47)
            r47 = r14
            java.lang.Character r14 = java.lang.Character.valueOf(r37)
            r49 = r13
            java.lang.Character r13 = java.lang.Character.valueOf(r35)
            java.lang.Object[] r11 = new java.lang.Object[]{r11, r15, r14, r13}
            boolean r11 = r3.match(r11)
            if (r11 == 0) goto L36c
            if (r28 <= 0) goto L37d
        L36c:
            r11 = r36
            r36 = r4
            r4 = r11
            r13 = r38
            r11 = r45
            r15 = r47
            r14 = r49
            r21 = 1
            goto L440
        L37d:
            java.lang.String r3 = r45.trim()     // Catch: java.lang.NumberFormatException -> L39a
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L39a
            r13 = r3
            r35 = r7
            r3 = r16
            r4 = r36
            r7 = r42
            r11 = r46
            r15 = r47
            r14 = r49
            r36 = r5
        L396:
            r5 = r38
            goto L502
        L39a:
            if (r30 == 0) goto L3c7
            r11 = r45
            java.lang.String r3 = r0.translate(r11)
            int r4 = r3.length()
            if (r4 <= 0) goto L3b6
            r4 = 0
            char r11 = r3.charAt(r4)
            r4 = 32
            if (r11 != r4) goto L3b6
            r11 = 1
            java.lang.String r3 = r3.substring(r11)
        L3b6:
            r35 = r7
            r4 = r36
            r11 = r46
            r15 = r47
            r14 = r49
            r13 = 0
            r7 = r3
            r36 = r5
            r3 = r16
            goto L396
        L3c7:
            boolean r3 = r9.equals(r8)
            if (r3 == 0) goto L3cf
            r9 = r26
        L3cf:
            boolean r3 = r10.equals(r4)
            if (r3 != 0) goto L3de
            r13 = r38
            java.lang.String r38 = I3.C1283d.d(r13, r5, r4, r6)
        L3db:
            r13 = r38
            goto L3f3
        L3de:
            r13 = r38
            java.lang.String r3 = r1.namespace
            if (r3 == 0) goto L3f3
            java.lang.String r3 = r1.javaName
            if (r3 != 0) goto L3f3
            java.lang.StringBuilder r3 = A.e.e(r13, r7)
            java.lang.String r4 = r1.namespace
            java.lang.String r38 = J3.B.a(r3, r4, r6)
            goto L3db
        L3f3:
            if (r2 == 0) goto L403
            boolean r3 = r2.skip
            if (r3 != 0) goto L3fa
            goto L403
        L3fa:
            r11 = r36
            r15 = r47
            r14 = r49
        L400:
            r3 = r44
            goto L426
        L403:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r12)
            r14 = r49
            r3.append(r14)
            r3.append(r13)
            java.lang.String r4 = "public static native @MemberGetter "
            r3.append(r4)
            r15 = r47
            r3.append(r15)
            java.lang.String r4 = "();\n"
            r11 = r36
            java.lang.String r12 = F9.k.c(r3, r11, r10, r4)
            goto L400
        L426:
            java.lang.String r16 = A.b.e(r3, r15)
            java.lang.String r4 = "()"
            java.lang.String r4 = r10.concat(r4)
            r44 = r3
            r36 = r5
            r35 = r7
            r5 = r13
            r3 = r16
            r13 = 0
            r7 = r4
            r4 = r11
            r11 = r46
            goto L502
        L440:
            java.lang.Integer r38 = java.lang.Integer.valueOf(r21)
            r45 = r9
            java.lang.Object[] r9 = new java.lang.Object[]{r38}
            boolean r9 = r3.match(r9)
            if (r9 == 0) goto L45f
            java.lang.String r9 = r3.value
            r38 = r11
            java.lang.String r11 = "L"
            boolean r9 = r9.endsWith(r11)
            if (r9 == 0) goto L461
            r33 = 1
            goto L461
        L45f:
            r38 = r11
        L461:
            java.lang.StringBuilder r9 = G3.f.c(r38)
            java.lang.String r11 = r3.spacing
            r9.append(r11)
            r9.append(r3)
            java.lang.String r9 = r9.toString()
            r11 = 40
            java.lang.Character r11 = java.lang.Character.valueOf(r11)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            boolean r11 = r3.match(r11)
            if (r11 == 0) goto L484
            int r28 = r28 + 1
            goto L496
        L484:
            r11 = 41
            java.lang.Character r11 = java.lang.Character.valueOf(r11)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            boolean r11 = r3.match(r11)
            if (r11 == 0) goto L496
            int r28 = r28 + (-1)
        L496:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r17)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            r38 = r9
            r9 = r48
            boolean r9 = r9.match(r11)
            if (r9 == 0) goto L4b8
            r9 = 40
            java.lang.Character r9 = java.lang.Character.valueOf(r9)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            boolean r9 = r3.match(r9)
            if (r9 != 0) goto L4ca
        L4b8:
            java.lang.Character r9 = java.lang.Character.valueOf(r19)
            java.lang.Character r11 = java.lang.Character.valueOf(r35)
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r11}
            boolean r9 = r3.match(r9)
            if (r9 == 0) goto L4cc
        L4ca:
            r30 = 0
        L4cc:
            org.bytedeco.javacpp.tools.TokenIndexer r9 = r0.tokens
            org.bytedeco.javacpp.tools.Token r9 = r9.next()
            r50 = r15
            r15 = r3
            r3 = r9
            r9 = r45
            r45 = r38
            r38 = r13
            r13 = r14
            r14 = r50
            r50 = r36
            r36 = r4
            r4 = r50
            goto L34a
        L4e7:
            r43 = r3
            r45 = r9
            r44 = r15
            r4 = r36
            r15 = r14
            r14 = r13
            r13 = r38
            r36 = r5
            r35 = r7
            r5 = r13
            r3 = r16
            r13 = r30
            r7 = r33
            r11 = r42
            r33 = r28
        L502:
            int r16 = r12.length()
            if (r16 <= 0) goto L520
            boolean r16 = r12.endsWith(r14)
            if (r16 != 0) goto L520
            int r16 = r3.length()
            if (r16 <= 0) goto L520
            r38 = r6
            r6 = r43
            java.lang.String r6 = J3.C1334e.a(r12, r6, r14)
            r12 = r6
            r6 = r42
            goto L524
        L520:
            r38 = r6
            r6 = r43
        L524:
            java.lang.String r14 = I3.C1283d.d(r9, r12, r3, r6)
            java.lang.String r6 = A.c.d(r9, r6)
            java.lang.String r16 = r0.commentAfter()
            int r28 = r16.length()
            if (r28 != 0) goto L55c
            r28 = r3
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.get()
            java.lang.Character r30 = java.lang.Character.valueOf(r37)
            r37 = r9
            java.lang.Object[] r9 = new java.lang.Object[]{r30}
            boolean r3 = r3.match(r9)
            if (r3 == 0) goto L557
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            r3.next()
            java.lang.String r16 = r0.commentAfter()
        L557:
            r3 = r16
            r9 = r40
            goto L561
        L55c:
            r28 = r3
            r37 = r9
            goto L557
        L561:
            java.lang.String r9 = r9.spacing
            int r16 = r3.length()
            if (r16 <= 0) goto L580
            java.lang.String r14 = J3.C1334e.a(r14, r9, r3)
            java.lang.String r6 = J3.C1334e.a(r6, r9, r3)
            r3 = 10
            int r3 = r9.lastIndexOf(r3)
            if (r3 < 0) goto L580
            int r3 = r3 + 1
            java.lang.String r3 = r9.substring(r3)
            r9 = r3
        L580:
            int r3 = r9.length()
            if (r3 != 0) goto L58d
            boolean r3 = r14.endsWith(r8)
            if (r3 != 0) goto L58d
            r9 = r4
        L58d:
            java.lang.String r3 = "byte"
            boolean r3 = r15.equals(r3)
            if (r3 != 0) goto L5a7
            java.lang.String r3 = "short"
            boolean r3 = r15.equals(r3)
            if (r3 == 0) goto L59e
            goto L5a7
        L59e:
            r40 = r8
            r8 = r34
            r3 = r42
        L5a4:
            r16 = r12
            goto L5b2
        L5a7:
            java.lang.String r3 = ")("
            r40 = r8
            r8 = r34
            java.lang.String r3 = F9.j.c(r8, r15, r3)
            goto L5a4
        L5b2:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r14)
            r12.append(r9)
            r12.append(r5)
            r12.append(r10)
            r12.append(r11)
            java.lang.String r14 = " = "
            java.lang.String r12 = F9.k.c(r12, r14, r3, r7)
            java.util.Set r14 = r29.keySet()
            java.util.Iterator r14 = r14.iterator()
            r30 = r14
            r14 = r7
        L5d7:
            boolean r34 = r30.hasNext()
            if (r34 == 0) goto L60b
            java.lang.Object r34 = r30.next()
            r1 = r34
            java.lang.String r1 = (java.lang.String) r1
            r34 = r4
            java.lang.String r4 = "\\b"
            java.lang.String r0 = "\\b"
            java.lang.String r0 = F9.j.c(r4, r1, r0)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r1)
            java.lang.String r1 = ".value"
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            java.lang.String r14 = r14.replaceAll(r0, r1)
            r0 = r51
            r1 = r52
            r4 = r34
            goto L5d7
        L60b:
            r34 = r4
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r6)
            r0.append(r9)
            r0.append(r5)
            r0.append(r10)
            r0.append(r11)
            java.lang.String r0 = F9.k.c(r0, r8, r3, r14)
            java.lang.String r1 = r7.trim()
            int r1 = r1.length()
            if (r1 <= 0) goto L65a
            if (r13 <= 0) goto L678
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r12)
            java.lang.String r4 = " + "
            r1.append(r4)
            r1.append(r13)
            java.lang.String r12 = r1.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " + "
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = r1.toString()
            goto L678
        L65a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r12)
            r1.append(r13)
            java.lang.String r12 = r1.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = r1.toString()
        L678:
            java.lang.String r1 = "boolean"
            boolean r1 = r15.equals(r1)
            if (r1 == 0) goto L69e
            java.lang.String r1 = "true"
            boolean r1 = r7.equals(r1)
            if (r1 != 0) goto L690
            java.lang.String r1 = "false"
            boolean r1 = r7.equals(r1)
            if (r1 == 0) goto L692
        L690:
            if (r13 <= 0) goto L69e
        L692:
            java.lang.String r1 = " != 0"
            java.lang.String r12 = A.c.d(r12, r1)
            java.lang.String r1 = " != 0"
            java.lang.String r0 = A.c.d(r0, r1)
        L69e:
            int r1 = r3.length()
            java.lang.String r3 = ")"
            if (r1 <= 0) goto L6ae
            java.lang.String r12 = A.c.d(r12, r3)
            java.lang.String r0 = A.c.d(r0, r3)
        L6ae:
            int r13 = r13 + 1
            if (r2 == 0) goto L6b6
            boolean r1 = r2.skip
            if (r1 != 0) goto L6b9
        L6b6:
            r1 = r31
            goto L6ca
        L6b9:
            r3 = r51
            r30 = r13
            r12 = r16
            r16 = r28
            r0 = r29
            r28 = r33
            r9 = r37
        L6c7:
            r33 = r7
            goto L6fe
        L6ca:
            java.lang.String r9 = A.c.d(r1, r12)
            r2 = r32
            java.lang.String r32 = J3.C1334e.a(r2, r0, r3)
            r0 = r29
            r0.put(r10, r12)
            r3 = r51
            r31 = r9
            r30 = r13
            r28 = r33
            r9 = r40
            r12 = r42
            r16 = r12
            goto L6c7
        L6e8:
            r3 = r51
            goto L23d
        L6ec:
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r3.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.next()
            r5 = r37
            java.lang.String r5 = r5.spacing
            r4.spacing = r5
            r31 = r1
            r32 = r2
            r9 = r45
        L6fe:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r3.tokens
            org.bytedeco.javacpp.tools.Token r4 = r1.get()
            r1 = r52
            r2 = r53
            r29 = r0
            r0 = r3
            r14 = r15
            r3 = r34
            r7 = r35
            r5 = r36
            r6 = r38
            r11 = r39
            r10 = r41
            r13 = r42
            r15 = r44
            r20 = 0
            r21 = 1
            goto L1a1
        L722:
            r42 = r13
            r1 = r31
            r2 = r32
            r8 = r34
            r34 = r36
            r9 = r1
            r13 = r2
            r3 = r0
            r38 = r6
            r35 = r7
            r41 = r10
            r39 = r11
            r15 = r14
            r36 = r5
        L73a:
            if (r28 == 0) goto L755
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r4 = r34
            r0.<init>(r4)
            r0.append(r15)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = " long"
            java.lang.String r9 = r9.replace(r0, r1)
            java.lang.String r0 = "long long"
            java.lang.String r14 = "long"
            goto L75a
        L755:
            r4 = r34
            r14 = r15
            r0 = r23
        L75a:
            java.lang.String r1 = r3.commentBefore()
            org.bytedeco.javacpp.tools.Declaration r2 = new org.bytedeco.javacpp.tools.Declaration
            r2.<init>()
            org.bytedeco.javacpp.tools.TokenIndexer r5 = r3.tokens
            org.bytedeco.javacpp.tools.Token r5 = r5.get()
            r11 = r39
        L76b:
            java.lang.Character r6 = java.lang.Character.valueOf(r18)
            org.bytedeco.javacpp.tools.Token r7 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r7}
            boolean r6 = r5.match(r6)
            if (r6 != 0) goto L839
            r6 = 0
        L77c:
            r7 = 42
            java.lang.Character r7 = java.lang.Character.valueOf(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            boolean r7 = r5.match(r7)
            if (r7 == 0) goto L795
            int r6 = r6 + 1
            org.bytedeco.javacpp.tools.TokenIndexer r5 = r3.tokens
            org.bytedeco.javacpp.tools.Token r5 = r5.next()
            goto L77c
        L795:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r17)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            boolean r7 = r5.match(r7)
            if (r7 == 0) goto L827
            java.lang.String r5 = r5.value
            if (r22 == 0) goto L7a9
            if (r6 == 0) goto L7b8
        L7a9:
            if (r11 == 0) goto L7b8
            int r7 = r11.length()
            if (r7 != 0) goto L7b2
            goto L7b8
        L7b2:
            r7 = r11
            r11 = r5
            r5 = r7
        L7b5:
            r7 = r52
            goto L7c4
        L7b8:
            if (r11 == 0) goto L7c1
            int r7 = r11.length()
            if (r7 <= 0) goto L7c1
            goto L7b5
        L7c1:
            r7 = r52
            r11 = r5
        L7c4:
            java.lang.String r10 = r7.namespace
            if (r10 == 0) goto L7d8
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r15 = r7.namespace
            r16 = r6
            r6 = r41
            java.lang.String r11 = F9.k.c(r10, r15, r6, r11)
            goto L7dc
        L7d8:
            r16 = r6
            r6 = r41
        L7dc:
            org.bytedeco.javacpp.tools.InfoMap r10 = r3.infoMap
            org.bytedeco.javacpp.tools.Info r10 = r10.getFirst(r0)
            if (r16 <= 0) goto L80d
            org.bytedeco.javacpp.tools.InfoMap r15 = r3.infoMap
            r16 = r0
            org.bytedeco.javacpp.tools.Info r0 = new org.bytedeco.javacpp.tools.Info
            r0.<init>(r10)
            org.bytedeco.javacpp.tools.Info r0 = r0.cast()
            java.lang.String[] r11 = new java.lang.String[]{r11}
            org.bytedeco.javacpp.tools.Info r0 = r0.cppNames(r11)
            java.lang.String[] r10 = r10.pointerTypes
            org.bytedeco.javacpp.tools.Info r0 = r0.valueTypes(r10)
            java.lang.String r10 = "PointerPointer"
            java.lang.String[] r10 = new java.lang.String[]{r10}
            org.bytedeco.javacpp.tools.Info r0 = r0.pointerTypes(r10)
            r15.put(r0)
            goto L825
        L80d:
            r16 = r0
            org.bytedeco.javacpp.tools.InfoMap r0 = r3.infoMap
            org.bytedeco.javacpp.tools.Info r15 = new org.bytedeco.javacpp.tools.Info
            r15.<init>(r10)
            org.bytedeco.javacpp.tools.Info r10 = r15.cast()
            java.lang.String[] r11 = new java.lang.String[]{r11}
            org.bytedeco.javacpp.tools.Info r10 = r10.cppNames(r11)
            r0.put(r10)
        L825:
            r11 = r5
            goto L82d
        L827:
            r7 = r52
            r16 = r0
            r6 = r41
        L82d:
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r3.tokens
            org.bytedeco.javacpp.tools.Token r5 = r0.next()
            r41 = r6
            r0 = r16
            goto L76b
        L839:
            r7 = r52
            r16 = r0
            r6 = r41
            java.lang.String r0 = r7.namespace
            if (r0 == 0) goto L84f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r10 = r7.namespace
            java.lang.String r0 = F9.k.c(r0, r10, r6, r11)
            goto L850
        L84f:
            r0 = r11
        L850:
            org.bytedeco.javacpp.tools.InfoMap r10 = r3.infoMap
            org.bytedeco.javacpp.tools.Info r10 = r10.getFirst(r0)
            org.bytedeco.javacpp.tools.InfoMap r15 = r3.infoMap
            r19 = r11
            r11 = 0
            org.bytedeco.javacpp.tools.Info r11 = r15.getFirst(r11)
            if (r10 == 0) goto L864
            boolean r11 = r10.enumerate
            goto L86a
        L864:
            if (r11 == 0) goto L869
            boolean r11 = r11.enumerate
            goto L86a
        L869:
            r11 = 0
        L86a:
            if (r10 == 0) goto L878
            boolean r15 = r10.skip
            if (r15 == 0) goto L878
            r15 = r27
            r2.text = r15
        L874:
            r0 = r53
            goto Lab6
        L878:
            r15 = r27
            r17 = r11
            if (r10 == 0) goto L8b0
            java.lang.String[] r11 = r10.cppTypes
            r23 = r12
            if (r11 == 0) goto L8ac
            int r12 = r11.length
            if (r12 <= 0) goto L8ac
            r20 = 0
            r11 = r11[r20]
            org.bytedeco.javacpp.tools.InfoMap r12 = r3.infoMap
            org.bytedeco.javacpp.tools.Info r12 = r12.getFirst(r11)
            java.lang.String[] r12 = r12.valueTypes
            r12 = r12[r20]
            java.lang.String r14 = A.b.e(r4, r14)
            r16 = r11
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r4)
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            java.lang.String r9 = r9.replace(r14, r11)
            r14 = r12
        L8ac:
            r11 = r9
            r9 = r16
            goto L8b3
        L8b0:
            r23 = r12
            goto L8ac
        L8b3:
            r12 = 10
            int r12 = r15.lastIndexOf(r12)
            if (r12 >= 0) goto L8bd
            r12 = r15
            goto L8c5
        L8bd:
            r21 = 1
            int r12 = r12 + 1
            java.lang.String r12 = r15.substring(r12)
        L8c5:
            if (r10 == 0) goto L8d5
            java.lang.String[] r10 = r10.valueTypes
            if (r10 == 0) goto L8d5
            r16 = r11
            int r11 = r10.length
            if (r11 <= 0) goto L8d7
            r20 = 0
            r11 = r10[r20]
            goto L8d9
        L8d5:
            r16 = r11
        L8d7:
            r11 = r19
        L8d9:
            if (r17 == 0) goto La54
            if (r11 == 0) goto La54
            int r10 = r11.length()
            if (r10 <= 0) goto La54
            boolean r10 = r11.equals(r14)
            if (r10 != 0) goto La54
            int r10 = r16.length()
            if (r10 <= 0) goto La54
            int r10 = r13.length()
            if (r10 <= 0) goto La54
            r4 = 46
            int r4 = r11.lastIndexOf(r4)
            r21 = 1
            int r4 = r4 + 1
            java.lang.String r4 = r11.substring(r4)
            java.lang.String r10 = r7.namespace
            if (r10 == 0) goto L915
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r17 = r11
            java.lang.String r11 = r7.namespace
            java.lang.String r6 = F9.k.c(r10, r11, r6, r4)
            goto L918
        L915:
            r17 = r11
            r6 = r4
        L918:
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L927
            r6 = r36
            r10 = r38
            java.lang.String r6 = F9.j.c(r6, r0, r10)
            goto L941
        L927:
            r10 = r38
            java.lang.String r6 = r7.namespace
            if (r6 == 0) goto L93f
            java.lang.String r6 = r7.javaName
            if (r6 != 0) goto L93f
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r11 = r35
            r6.<init>(r11)
            java.lang.String r11 = r7.namespace
            java.lang.String r6 = J3.B.a(r6, r11, r10)
            goto L941
        L93f:
            r6 = r42
        L941:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r7 = r2.text
            r19 = r0
            java.lang.String r0 = "public enum "
            G4.A.c(r11, r7, r15, r6, r0)
            r11.append(r4)
            java.lang.String r0 = " {"
            r11.append(r0)
            r11.append(r13)
            java.lang.Character r0 = java.lang.Character.valueOf(r18)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            org.bytedeco.javacpp.tools.Token r0 = r5.expect(r0)
            java.lang.String r0 = r0.spacing
            r11.append(r0)
            r0 = r26
            r11.append(r0)
            int r0 = r1.length()
            if (r0 <= 0) goto L984
            r0 = 0
            char r5 = r1.charAt(r0)
            r0 = 32
            if (r5 != r0) goto L984
            r0 = 1
            java.lang.String r1 = r1.substring(r0)
        L984:
            java.lang.String r0 = "\n\n"
            java.lang.String r5 = "    public final "
            G4.A.c(r11, r1, r0, r12, r5)
            java.lang.String r0 = " value;\n"
            java.lang.String r1 = "    private "
            G4.A.c(r11, r14, r0, r12, r1)
            java.lang.String r0 = " v) { this.value = v; }\n"
            G4.A.c(r11, r4, r8, r14, r0)
            java.lang.String r0 = "    private "
            G4.A.c(r11, r12, r0, r4, r8)
            java.lang.String r0 = " e) { this.value = e.value; }\n"
            java.lang.String r1 = "    public "
            G4.A.c(r11, r4, r0, r12, r1)
            java.lang.String r0 = " intern() { for ("
            java.lang.String r1 = " e : values()) if (e.value == value) return e; return this; }\n"
            G4.A.c(r11, r4, r0, r4, r1)
            java.lang.String r0 = "    @Override public String toString() { return intern().name(); }\n"
            java.lang.String r1 = "}"
            java.lang.String r0 = I3.C1283d.e(r11, r12, r0, r12, r1)
            r2.text = r0
            org.bytedeco.javacpp.tools.Info r0 = new org.bytedeco.javacpp.tools.Info
            org.bytedeco.javacpp.tools.InfoMap r1 = r3.infoMap
            org.bytedeco.javacpp.tools.Info r1 = r1.getFirst(r9)
            r0.<init>(r1)
            java.lang.String[] r1 = new java.lang.String[]{r19}
            org.bytedeco.javacpp.tools.Info r0 = r0.cppNames(r1)
            java.lang.String[] r1 = r0.valueTypes
            int r4 = r1.length
            r21 = 1
            int r4 = r4 + 1
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r4)
            java.lang.String[] r1 = (java.lang.String[]) r1
            r0.valueTypes = r1
            r11 = 1
        L9d7:
            java.lang.String[] r1 = r0.valueTypes
            int r4 = r1.length
            if (r11 >= r4) goto L9f6
            java.lang.String r4 = "@Cast(\""
            r6 = r19
            java.lang.StringBuilder r4 = H.C1151a.h(r4, r6, r10)
            java.lang.String[] r5 = r0.valueTypes
            int r7 = r11 + (-1)
            r5 = r5[r7]
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r1[r11] = r4
            int r11 = r11 + 1
            goto L9d7
        L9f6:
            r7 = r52
            r6 = r19
            java.lang.String r4 = r7.javaName
            if (r4 == 0) goto La16
            int r4 = r4.length()
            if (r4 <= 0) goto La16
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r7.javaName
            java.lang.String r7 = "."
            r11 = r17
            java.lang.String r11 = F9.k.c(r4, r5, r7, r11)
        La13:
            r20 = 0
            goto La19
        La16:
            r11 = r17
            goto La13
        La19:
            r1[r20] = r11
            java.lang.String[] r1 = r0.pointerTypes
            int r4 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r4)
            java.lang.String[] r1 = (java.lang.String[]) r1
            r0.pointerTypes = r1
            r1 = 0
        La27:
            java.lang.String[] r4 = r0.pointerTypes
            int r5 = r4.length
            if (r1 >= r5) goto La44
            java.lang.String r5 = "@Cast(\""
            java.lang.String r7 = "*\") "
            java.lang.StringBuilder r5 = H.C1151a.h(r5, r6, r7)
            java.lang.String[] r7 = r0.pointerTypes
            r7 = r7[r1]
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            r4[r1] = r5
            int r1 = r1 + 1
            goto La27
        La44:
            org.bytedeco.javacpp.tools.InfoMap r1 = r3.infoMap
            r4 = 0
            org.bytedeco.javacpp.tools.Info r0 = r0.cast(r4)
            org.bytedeco.javacpp.tools.Info r0 = r0.enumerate()
            r1.put(r0)
            goto L874
        La54:
            r6 = r0
            r0 = r26
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = r2.text
            java.lang.String r10 = "/** "
            r11 = r25
            G4.A.c(r7, r8, r15, r10, r11)
            java.lang.String r8 = " */\n"
            G4.A.c(r7, r4, r6, r8, r12)
            r4 = r16
            r7.append(r4)
            java.lang.Character r4 = java.lang.Character.valueOf(r18)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            org.bytedeco.javacpp.tools.Token r4 = r5.expect(r4)
            java.lang.String r4 = r4.spacing
            java.lang.String r0 = J3.B.a(r7, r4, r0)
            r2.text = r0
            int r0 = r6.length()
            if (r0 <= 0) goto Laa5
            org.bytedeco.javacpp.tools.InfoMap r0 = r3.infoMap
            org.bytedeco.javacpp.tools.Info r0 = r0.getFirst(r9)
            org.bytedeco.javacpp.tools.InfoMap r4 = r3.infoMap
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            r5.<init>(r0)
            org.bytedeco.javacpp.tools.Info r0 = r5.cast()
            java.lang.String[] r5 = new java.lang.String[]{r6}
            org.bytedeco.javacpp.tools.Info r0 = r0.cppNames(r5)
            r4.put(r0)
        Laa5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = r2.text
            r13 = r23
            java.lang.String r0 = F9.k.c(r0, r4, r13, r1)
            r2.text = r0
            goto L874
        Lab6:
            r0.add(r2)
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r3.tokens
            r0.next()
            r21 = 1
            return r21
        Lac1:
            r7 = r1
            r15 = r3
            r22 = r5
            r17 = r9
            r3 = r0
            r0 = r2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r17)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            boolean r1 = r6.match(r1)
            if (r1 != 0) goto Lad8
            goto Lae7
        Lad8:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r3.tokens
            org.bytedeco.javacpp.tools.Token r6 = r1.next()
            r2 = r0
            r0 = r3
            r1 = r7
            r3 = r15
            r5 = r22
            goto L26
        Lae6:
            r3 = r0
        Lae7:
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r3.tokens
            r0.index = r4
            r20 = 0
            return r20
    }

    public boolean extern(org.bytedeco.javacpp.tools.Context r7, org.bytedeco.javacpp.tools.DeclarationList r8) throws org.bytedeco.javacpp.tools.ParserException {
            r6 = this;
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r6.tokens
            org.bytedeco.javacpp.tools.Token r0 = r0.get()
            org.bytedeco.javacpp.tools.Token r1 = org.bytedeco.javacpp.tools.Token.EXTERN
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            boolean r0 = r0.match(r1)
            if (r0 == 0) goto L8d
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r6.tokens
            r1 = 1
            org.bytedeco.javacpp.tools.Token r0 = r0.get(r1)
            r2 = 3
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            boolean r0 = r0.match(r2)
            if (r0 != 0) goto L29
            goto L8d
        L29:
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r6.tokens
            org.bytedeco.javacpp.tools.Token r0 = r0.get()
            java.lang.String r0 = r0.spacing
            org.bytedeco.javacpp.tools.Declaration r2 = new org.bytedeco.javacpp.tools.Declaration
            r2.<init>()
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r6.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.next()
            java.lang.String r4 = "\"C\""
            java.lang.String r5 = "\"C++\""
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5}
            r3.expect(r4)
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r6.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.next()
            r4 = 123(0x7b, float:1.72E-43)
            java.lang.Character r4 = java.lang.Character.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            boolean r3 = r3.match(r4)
            if (r3 != 0) goto L69
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r6.tokens
            org.bytedeco.javacpp.tools.Token r6 = r6.get()
            r6.spacing = r0
            r8.add(r2)
            return r1
        L69:
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r6.tokens
            r0.next()
            r6.declarations(r7, r8)
            org.bytedeco.javacpp.tools.TokenIndexer r7 = r6.tokens
            org.bytedeco.javacpp.tools.Token r7 = r7.get()
            r0 = 125(0x7d, float:1.75E-43)
            java.lang.Character r0 = java.lang.Character.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r7.expect(r0)
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r6.tokens
            r6.next()
            r8.add(r2)
            return r1
        L8d:
            r6 = 0
            return r6
    }

    public boolean function(org.bytedeco.javacpp.tools.Context r51, org.bytedeco.javacpp.tools.DeclarationList r52) throws org.bytedeco.javacpp.tools.ParserException {
            r50 = this;
            r0 = r50
            r1 = r51
            r8 = r52
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            int r9 = r2.index
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            java.lang.String r10 = r2.spacing
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            int r11 = r2.index
            org.bytedeco.javacpp.tools.Type r2 = r50.type(r51)
            r12 = 0
            org.bytedeco.javacpp.tools.Parameters r13 = r0.parameters(r1, r12, r12)
            org.bytedeco.javacpp.tools.Declarator r3 = new org.bytedeco.javacpp.tools.Declarator
            r3.<init>()
            org.bytedeco.javacpp.tools.Declaration r14 = new org.bytedeco.javacpp.tools.Declaration
            r14.<init>()
            java.lang.String r4 = r2.javaName
            int r4 = r4.length()
            if (r4 != 0) goto L34
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r0.tokens
            r0.index = r9
            return r12
        L34:
            java.lang.String r4 = r1.javaName
            r15 = 62
            r16 = 44
            r17 = 5
            r18 = 41
            r19 = 40
            r20 = 58
            r21 = 59
            r22 = 123(0x7b, float:1.72E-43)
            r5 = 1
            if (r4 != 0) goto L16a
            boolean r4 = r2.operator
            if (r4 != 0) goto L16a
            if (r13 == 0) goto L16a
        L4f:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            java.lang.Character r3 = java.lang.Character.valueOf(r20)
            java.lang.Character r4 = java.lang.Character.valueOf(r22)
            java.lang.Character r6 = java.lang.Character.valueOf(r21)
            org.bytedeco.javacpp.tools.Token r7 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r6, r7}
            boolean r2 = r2.match(r3)
            if (r2 != 0) goto L73
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r2.next()
            goto L4f
        L73:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            org.bytedeco.javacpp.tools.Token r3 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r2 = r2.match(r3)
            if (r2 != 0) goto L8b
            org.bytedeco.javacpp.tools.Attribute r2 = r0.attribute()
            if (r2 != 0) goto L73
        L8b:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            java.lang.Character r3 = java.lang.Character.valueOf(r20)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r2 = r2.match(r3)
            if (r2 == 0) goto L114
        L9f:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.next()
            org.bytedeco.javacpp.tools.Token r3 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r3 = r2.match(r3)
            if (r3 != 0) goto L114
            java.lang.Character r3 = java.lang.Character.valueOf(r19)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r3 = r2.match(r3)
            if (r3 == 0) goto Lc2
            int r12 = r12 + 1
            goto Ld2
        Lc2:
            java.lang.Character r3 = java.lang.Character.valueOf(r18)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r3 = r2.match(r3)
            if (r3 == 0) goto Ld2
            int r12 = r12 + (-1)
        Ld2:
            if (r12 != 0) goto L104
            java.lang.Integer r3 = java.lang.Integer.valueOf(r17)
            java.lang.Character r4 = java.lang.Character.valueOf(r16)
            java.lang.Character r6 = java.lang.Character.valueOf(r15)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r6}
            boolean r3 = r2.match(r3)
            if (r3 != 0) goto L104
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.get(r5)
            java.lang.Character r4 = java.lang.Character.valueOf(r22)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            boolean r3 = r3.match(r4)
            if (r3 == 0) goto L104
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r2.next()
            goto L114
        L104:
            if (r12 != 0) goto L9f
            java.lang.Character r3 = java.lang.Character.valueOf(r21)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r2 = r2.match(r3)
            if (r2 == 0) goto L9f
        L114:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            java.lang.String r3 = "->"
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r2 = r2.match(r3)
            if (r2 == 0) goto L12e
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r2.next()
            r50.type(r51)
        L12e:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            java.lang.Character r2 = java.lang.Character.valueOf(r22)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            boolean r1 = r1.match(r2)
            if (r1 == 0) goto L146
            r0.body()
            goto L162
        L146:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            java.lang.Character r2 = java.lang.Character.valueOf(r21)
            org.bytedeco.javacpp.tools.Token r3 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            boolean r1 = r1.match(r2)
            if (r1 != 0) goto L162
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            r1.next()
            goto L146
        L162:
            r14.text = r10
            r14.function = r5
            r8.add(r14)
            return r5
        L16a:
            boolean r4 = r2.constructor
            java.lang.String r6 = "&"
            java.lang.String r7 = "*"
            r23 = r15
            java.lang.String r15 = "const "
            java.lang.String r12 = ""
            if (r4 != 0) goto L180
            boolean r4 = r2.destructor
            if (r4 != 0) goto L180
            boolean r4 = r2.operator
            if (r4 == 0) goto L1ef
        L180:
            if (r13 == 0) goto L1ef
            r3.type = r2
            r3.parameters = r13
            java.lang.String r4 = r2.cppName
            r3.cppName = r4
            java.lang.String r4 = r2.javaName
            java.lang.String r4 = removeAnnotations(r4)
            r3.javaName = r4
            boolean r4 = r2.operator
            if (r4 == 0) goto L1d0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "operator "
            r4.<init>(r5)
            org.bytedeco.javacpp.tools.Type r5 = r3.type
            boolean r5 = r5.constValue
            if (r5 == 0) goto L1a5
            r5 = r15
            goto L1a6
        L1a5:
            r5 = r12
        L1a6:
            r4.append(r5)
            org.bytedeco.javacpp.tools.Type r5 = r3.type
            java.lang.String r5 = r5.cppName
            r4.append(r5)
            org.bytedeco.javacpp.tools.Type r5 = r3.type
            int r1 = r5.indirections
            if (r1 <= 0) goto L1b8
            r1 = r7
            goto L1bf
        L1b8:
            boolean r1 = r5.reference
            if (r1 == 0) goto L1be
            r1 = r6
            goto L1bf
        L1be:
            r1 = r12
        L1bf:
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r3.cppName = r1
            java.lang.String r1 = r3.javaName
            java.lang.String r1 = upcastMethodName(r1)
            r3.javaName = r1
        L1d0:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = r3.javaName
            r1.append(r4)
            java.lang.String r4 = r13.signature
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r3.signature = r1
            r1 = r51
            r28 = r6
            r29 = r7
            r27 = r13
            r13 = 1
            goto L20f
        L1ef:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            r1.index = r11
            r1 = r6
            r6 = 0
            r2 = r7
            r7 = 0
            r3 = r2
            r2 = 0
            r4 = r3
            r3 = -1
            r5 = r4
            r4 = 0
            r26 = r5
            r5 = 0
            r28 = r1
            r27 = r13
            r29 = r26
            r13 = 1
            r1 = r51
            org.bytedeco.javacpp.tools.Declarator r3 = r0.declarator(r1, r2, r3, r4, r5, r6, r7)
            org.bytedeco.javacpp.tools.Type r2 = r3.type
        L20f:
            java.lang.String r4 = r3.cppName
            if (r4 == 0) goto Leb6
            java.lang.String r4 = r2.javaName
            int r4 = r4.length()
            if (r4 == 0) goto Leb6
            org.bytedeco.javacpp.tools.Parameters r4 = r3.parameters
            if (r4 != 0) goto L221
            goto Leb6
        L221:
            java.lang.String r4 = r3.cppName
            java.util.List r4 = org.bytedeco.javacpp.tools.Templates.splitNamespace(r4)
            int r4 = r4.size()
            if (r4 <= r13) goto L22f
            r5 = r13
            goto L230
        L22f:
            r5 = 0
        L230:
            java.lang.String r4 = r1.namespace
            java.lang.String r9 = "::"
            if (r4 == 0) goto L258
            if (r5 != 0) goto L258
            boolean r4 = r2.constructor
            if (r4 != 0) goto L258
            boolean r4 = r2.destructor
            if (r4 != 0) goto L258
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r1.namespace
            r4.append(r5)
            r4.append(r9)
            java.lang.String r5 = r3.cppName
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.cppName = r4
        L258:
            org.bytedeco.javacpp.tools.TemplateMap r4 = r8.templateMap
            if (r4 == 0) goto L261
            java.lang.String r4 = r4.toString()
            goto L262
        L261:
            r4 = r12
        L262:
            java.lang.String r5 = r3.cppName
            java.lang.String r6 = ">"
            boolean r6 = r5.endsWith(r6)
            if (r6 != 0) goto L270
            java.lang.String r5 = A.c.d(r5, r4)
        L270:
            org.bytedeco.javacpp.tools.Parameters r6 = r3.parameters
            java.lang.String r7 = ", "
            r25 = r7
            java.lang.String r7 = "("
            r26 = r7
            if (r6 == 0) goto L3b8
            org.bytedeco.javacpp.tools.Declarator[] r6 = r6.declarators
            int r13 = r6.length
            r31 = r6
            r32 = r10
            r10 = r12
            r6 = r26
            r8 = r6
            r7 = 0
        L288:
            if (r7 >= r13) goto L329
            r33 = r7
            r7 = r31[r33]
            if (r7 == 0) goto L311
            r34 = r13
            org.bytedeco.javacpp.tools.Type r13 = r7.type
            r35 = r12
            java.lang.String r12 = r13.cppName
            boolean r13 = r13.constValue
            if (r13 == 0) goto L2a9
            boolean r13 = r12.startsWith(r15)
            if (r13 != 0) goto L2a9
            java.lang.String r13 = r15.concat(r12)
            r36 = r12
            goto L2ac
        L2a9:
            r13 = r12
            r36 = r13
        L2ac:
            int r12 = r7.indirections
            r38 = r11
            r37 = r15
            if (r12 <= 0) goto L2cb
            r12 = r36
            r15 = 0
        L2b7:
            int r11 = r7.indirections
            if (r15 >= r11) goto L2c8
            r11 = r29
            java.lang.String r13 = A.c.d(r13, r11)
            java.lang.String r12 = A.c.d(r12, r11)
            int r15 = r15 + 1
            goto L2b7
        L2c8:
            r11 = r29
            goto L2ce
        L2cb:
            r12 = r36
            goto L2c8
        L2ce:
            boolean r15 = r7.reference
            if (r15 == 0) goto L2df
            r15 = r28
            java.lang.String r13 = A.c.d(r13, r15)
            java.lang.String r12 = A.c.d(r12, r15)
        L2dc:
            r29 = r11
            goto L2e2
        L2df:
            r15 = r28
            goto L2dc
        L2e2:
            boolean r11 = r7.rvalue
            if (r11 == 0) goto L2f2
            java.lang.String r11 = "&&"
            java.lang.String r13 = A.c.d(r13, r11)
            java.lang.String r11 = "&&"
            java.lang.String r12 = A.c.d(r12, r11)
        L2f2:
            org.bytedeco.javacpp.tools.Type r7 = r7.type
            boolean r7 = r7.constPointer
            if (r7 == 0) goto L306
            java.lang.String r7 = " const"
            boolean r7 = r13.endsWith(r7)
            if (r7 != 0) goto L306
            java.lang.String r7 = " const"
            java.lang.String r13 = r13.concat(r7)
        L306:
            java.lang.String r6 = J3.C1334e.a(r6, r10, r13)
            java.lang.String r8 = J3.C1334e.a(r8, r10, r12)
            r10 = r25
            goto L31b
        L311:
            r38 = r11
            r35 = r12
            r34 = r13
            r37 = r15
            r15 = r28
        L31b:
            int r7 = r33 + 1
            r28 = r15
            r13 = r34
            r12 = r35
            r15 = r37
            r11 = r38
            goto L288
        L329:
            r38 = r11
            r35 = r12
            r37 = r15
            r15 = r28
            java.lang.String r7 = ")"
            java.lang.String r6 = A.c.d(r6, r7)
            java.lang.String r7 = ")"
            java.lang.String r7 = A.c.d(r8, r7)
            java.lang.String r5 = A.c.d(r5, r6)
            org.bytedeco.javacpp.tools.InfoMap r8 = r0.infoMap
            r10 = 0
            org.bytedeco.javacpp.tools.Info r8 = r8.getFirst(r5, r10)
            if (r8 != 0) goto L3b4
            java.lang.String r10 = r3.cppName
            java.lang.String r11 = ">"
            boolean r11 = r10.endsWith(r11)
            if (r11 != 0) goto L358
            java.lang.String r10 = A.c.d(r10, r4)
        L358:
            org.bytedeco.javacpp.tools.InfoMap r11 = r0.infoMap
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r10)
            r12.append(r7)
            java.lang.String r12 = r12.toString()
            r13 = 0
            org.bytedeco.javacpp.tools.Info r11 = r11.getFirst(r12, r13)
            if (r11 != 0) goto L3af
            java.lang.String r12 = r3.cppName
            boolean r10 = r10.equals(r12)
            if (r10 != 0) goto L3af
            org.bytedeco.javacpp.tools.InfoMap r10 = r0.infoMap
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = r3.cppName
            r11.append(r12)
            r11.append(r6)
            java.lang.String r11 = r11.toString()
            r13 = 0
            org.bytedeco.javacpp.tools.Info r10 = r10.getFirst(r11, r13)
            if (r10 != 0) goto L3a9
            org.bytedeco.javacpp.tools.InfoMap r10 = r0.infoMap
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = r3.cppName
            r11.append(r12)
            r11.append(r7)
            java.lang.String r11 = r11.toString()
            org.bytedeco.javacpp.tools.Info r10 = r10.getFirst(r11, r13)
        L3a9:
            r49 = r8
            r8 = r6
            r6 = r49
            goto L3c7
        L3af:
            r10 = r8
            r8 = r6
            r6 = r10
            r10 = r11
            goto L3c7
        L3b4:
            r10 = r8
            r8 = r6
            r6 = r10
            goto L3c7
        L3b8:
            r32 = r10
            r38 = r11
            r35 = r12
            r37 = r15
            r15 = r28
            r7 = r35
            r8 = r7
            r6 = 0
            r10 = 0
        L3c7:
            if (r10 != 0) goto L46d
            boolean r11 = r2.constructor
            if (r11 == 0) goto L410
            java.lang.String r5 = r3.cppName
            java.lang.String r5 = constructorName(r5)
            java.lang.String r6 = J3.C1334e.a(r5, r4, r8)
            org.bytedeco.javacpp.tools.InfoMap r10 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r10 = r10.getFirst(r6)
            if (r10 != 0) goto L40e
            org.bytedeco.javacpp.tools.InfoMap r10 = r0.infoMap
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r5)
            r11.append(r4)
            r11.append(r7)
            java.lang.String r7 = r11.toString()
            org.bytedeco.javacpp.tools.Info r10 = r10.getFirst(r7)
            if (r10 != 0) goto L40e
            org.bytedeco.javacpp.tools.InfoMap r7 = r0.infoMap
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r5)
            r10.append(r4)
            java.lang.String r5 = r10.toString()
            org.bytedeco.javacpp.tools.Info r10 = r7.getFirst(r5)
        L40e:
            r5 = r6
            r6 = r10
        L410:
            if (r10 != 0) goto L436
            org.bytedeco.javacpp.tools.InfoMap r7 = r0.infoMap
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = r3.cppName
            r10.append(r11)
            java.lang.String r11 = r3.cppName
            java.lang.String r12 = ">"
            boolean r11 = r11.endsWith(r12)
            if (r11 == 0) goto L42a
            r4 = r35
        L42a:
            r10.append(r4)
            java.lang.String r4 = r10.toString()
            org.bytedeco.javacpp.tools.Info r4 = r7.getFirst(r4)
            r10 = r4
        L436:
            boolean r4 = r2.constructor
            if (r4 != 0) goto L46d
            boolean r4 = r2.destructor
            if (r4 != 0) goto L46d
            boolean r4 = r2.operator
            if (r4 != 0) goto L46d
            org.bytedeco.javacpp.tools.TemplateMap r4 = r1.templateMap
            if (r4 == 0) goto L44c
            boolean r4 = r4.full()
            if (r4 == 0) goto L46d
        L44c:
            org.bytedeco.javacpp.tools.InfoMap r4 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r7 = new org.bytedeco.javacpp.tools.Info
            if (r10 == 0) goto L463
            r7.<init>(r10)
            java.lang.String[] r11 = new java.lang.String[]{r5}
            org.bytedeco.javacpp.tools.Info r7 = r7.cppNames(r11)
            r11 = 0
            org.bytedeco.javacpp.tools.Info r7 = r7.javaNames(r11)
            goto L46a
        L463:
            java.lang.String[] r11 = new java.lang.String[]{r5}
            r7.<init>(r11)
        L46a:
            r4.put(r7)
        L46d:
            r11 = r6
            r12 = r10
            r10 = r5
            java.lang.String r4 = r3.cppName
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r1.namespace
            r5.append(r6)
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            boolean r5 = r4.startsWith(r5)
            r13 = 2
            if (r5 == 0) goto L497
            java.lang.String r4 = r3.cppName
            java.lang.String r5 = r1.namespace
            int r5 = r5.length()
            int r5 = r5 + r13
            java.lang.String r4 = r4.substring(r5)
        L497:
            java.util.List r4 = org.bytedeco.javacpp.tools.Templates.splitNamespace(r4)
            int r4 = r4.size()
            r5 = 1
            if (r4 <= r5) goto L4a4
            r5 = 1
            goto L4a5
        L4a4:
            r5 = 0
        L4a5:
            org.bytedeco.javacpp.tools.InfoMap r4 = r0.infoMap
            r6 = 0
            org.bytedeco.javacpp.tools.Info r4 = r4.getFirst(r6)
            if (r12 == 0) goto L4b1
            boolean r4 = r12.friendly
            goto L4b7
        L4b1:
            if (r4 == 0) goto L4b6
            boolean r4 = r4.friendly
            goto L4b7
        L4b6:
            r4 = 0
        L4b7:
            boolean r7 = r2.friend
            if (r7 == 0) goto L4c4
            if (r4 == 0) goto L4be
            goto L4c4
        L4be:
            r8 = r52
            r6 = r32
            goto Ld90
        L4c4:
            org.bytedeco.javacpp.tools.TokenIndexer r7 = r0.tokens
            org.bytedeco.javacpp.tools.Token r7 = r7.get()
            java.lang.String r28 = "&&"
            java.lang.Object[] r6 = new java.lang.Object[]{r28}
            boolean r6 = r7.match(r6)
            if (r6 != 0) goto L4be
            java.lang.String r6 = r1.javaName
            if (r6 != 0) goto L4dc
            if (r5 != 0) goto L4be
        L4dc:
            if (r12 == 0) goto L4e3
            boolean r5 = r12.skip
            if (r5 == 0) goto L4e3
            goto L4be
        L4e3:
            boolean r5 = r2.friend
            if (r5 == 0) goto L4ea
            java.lang.String r5 = "private static native @Namespace "
            goto L51c
        L4ea:
            boolean r5 = r2.staticMember
            if (r5 != 0) goto L4f4
            if (r6 != 0) goto L4f1
            goto L4f4
        L4f1:
            java.lang.String r5 = "public native "
            goto L51c
        L4f4:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "public "
            r5.<init>(r6)
            if (r12 == 0) goto L501
            boolean r6 = r12.objectify
            if (r6 != 0) goto L505
        L501:
            boolean r6 = r1.objectify
            if (r6 == 0) goto L508
        L505:
            r6 = r35
            goto L50a
        L508:
            java.lang.String r6 = "static "
        L50a:
            java.lang.String r7 = "native "
            java.lang.String r5 = J3.B.a(r5, r6, r7)
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            boolean r6 = r6.isCFile
            if (r6 == 0) goto L51c
            java.lang.String r6 = "@NoException "
            java.lang.String r5 = A.b.e(r6, r5)
        L51c:
            org.bytedeco.javacpp.tools.Type r2 = r0.functionAfter(r1, r14, r3, r2)
            org.bytedeco.javacpp.tools.Context r3 = new org.bytedeco.javacpp.tools.Context
            r3.<init>(r1)
            boolean r1 = r3.virtualize
            if (r1 == 0) goto L52d
            boolean r1 = r2.virtual
            if (r1 != 0) goto L537
        L52d:
            if (r12 == 0) goto L539
            boolean r1 = r12.virtualize
            if (r1 == 0) goto L539
            boolean r1 = r2.constructor
            if (r1 != 0) goto L539
        L537:
            r1 = 1
            goto L53a
        L539:
            r1 = 0
        L53a:
            r3.virtualize = r1
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            r1 = -2
            r31 = r4
            r33 = r27
            r28 = 1
            r27 = r5
        L54a:
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r1 >= r4) goto Ld87
            org.bytedeco.javacpp.tools.Declaration r4 = new org.bytedeco.javacpp.tools.Declaration
            r4.<init>()
            org.bytedeco.javacpp.tools.TokenIndexer r5 = r0.tokens
            r6 = r38
            r5.index = r6
            if (r12 == 0) goto L560
            boolean r5 = r12.skipDefaults
            if (r5 != 0) goto L566
        L560:
            int r5 = r1 % 2
            if (r5 == 0) goto L566
            r5 = 1
            goto L567
        L566:
            r5 = 0
        L567:
            boolean r7 = r2.constructor
            if (r7 != 0) goto L57e
            boolean r7 = r2.destructor
            if (r7 != 0) goto L57e
            boolean r2 = r2.operator
            if (r2 == 0) goto L574
            goto L57e
        L574:
            r36 = r1
            r38 = r3
            r39 = r4
            r34 = r13
            goto L6f8
        L57e:
            if (r33 == 0) goto L574
            org.bytedeco.javacpp.tools.Type r2 = r0.type(r3)
            int r7 = r1 / 2
            org.bytedeco.javacpp.tools.Parameters r7 = r0.parameters(r3, r7, r5)
            r34 = r13
            org.bytedeco.javacpp.tools.Declarator r13 = new org.bytedeco.javacpp.tools.Declarator
            r13.<init>()
            r13.type = r2
            r13.parameters = r7
            r36 = r1
            java.lang.String r1 = r2.cppName
            r13.cppName = r1
            java.lang.String r1 = r2.javaName
            java.lang.String r1 = removeAnnotations(r1)
            r13.javaName = r1
            boolean r1 = r2.operator
            if (r1 == 0) goto L5ea
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r51 = r2
            java.lang.String r2 = "operator "
            r1.<init>(r2)
            org.bytedeco.javacpp.tools.Type r2 = r13.type
            boolean r2 = r2.constValue
            if (r2 == 0) goto L5b9
            r2 = r37
            goto L5bb
        L5b9:
            r2 = r35
        L5bb:
            r1.append(r2)
            org.bytedeco.javacpp.tools.Type r2 = r13.type
            java.lang.String r2 = r2.cppName
            r1.append(r2)
            org.bytedeco.javacpp.tools.Type r2 = r13.type
            r38 = r3
            int r3 = r2.indirections
            if (r3 <= 0) goto L5d0
            r2 = r29
            goto L5d8
        L5d0:
            boolean r2 = r2.reference
            if (r2 == 0) goto L5d6
            r2 = r15
            goto L5d8
        L5d6:
            r2 = r35
        L5d8:
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r13.cppName = r1
            java.lang.String r1 = r13.javaName
            java.lang.String r1 = upcastMethodName(r1)
            r13.javaName = r1
            goto L5ee
        L5ea:
            r51 = r2
            r38 = r3
        L5ee:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r13.javaName
            r1.append(r2)
            java.lang.String r2 = r7.signature
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r13.signature = r1
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
        L609:
            org.bytedeco.javacpp.tools.Token r2 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            boolean r1 = r1.match(r2)
            if (r1 != 0) goto L647
            org.bytedeco.javacpp.tools.Attribute r1 = r0.attribute()
            if (r1 == 0) goto L639
            boolean r2 = r1.annotation
            if (r2 == 0) goto L639
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            org.bytedeco.javacpp.tools.Type r3 = r13.type
            r39 = r4
            java.lang.String r4 = r3.annotations
            r2.append(r4)
            java.lang.String r1 = r1.javaName
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r3.annotations = r1
            goto L63e
        L639:
            r39 = r4
            if (r1 != 0) goto L63e
            goto L649
        L63e:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            r4 = r39
            goto L609
        L647:
            r39 = r4
        L649:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            java.lang.Character r2 = java.lang.Character.valueOf(r20)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            boolean r1 = r1.match(r2)
            if (r1 == 0) goto L6e2
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.next()
            r2 = 0
        L664:
            org.bytedeco.javacpp.tools.Token r3 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r3 = r1.match(r3)
            if (r3 != 0) goto L6e2
            java.lang.Character r3 = java.lang.Character.valueOf(r19)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r3 = r1.match(r3)
            if (r3 == 0) goto L681
            int r2 = r2 + 1
            goto L691
        L681:
            java.lang.Character r3 = java.lang.Character.valueOf(r18)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r3 = r1.match(r3)
            if (r3 == 0) goto L691
            int r2 = r2 + (-1)
        L691:
            if (r2 != 0) goto L6c6
            java.lang.Integer r3 = java.lang.Integer.valueOf(r17)
            java.lang.Character r4 = java.lang.Character.valueOf(r16)
            r33 = r2
            java.lang.Character r2 = java.lang.Character.valueOf(r23)
            java.lang.Object[] r2 = new java.lang.Object[]{r3, r4, r2}
            boolean r2 = r1.match(r2)
            if (r2 != 0) goto L6c8
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r3 = 1
            org.bytedeco.javacpp.tools.Token r2 = r2.get(r3)
            java.lang.Character r3 = java.lang.Character.valueOf(r22)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r2 = r2.match(r3)
            if (r2 == 0) goto L6c8
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            r1.next()
            goto L6e2
        L6c6:
            r33 = r2
        L6c8:
            if (r33 != 0) goto L6d9
            java.lang.Character r2 = java.lang.Character.valueOf(r21)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            boolean r1 = r1.match(r2)
            if (r1 == 0) goto L6d9
            goto L6e2
        L6d9:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.next()
            r2 = r33
            goto L664
        L6e2:
            r1 = r25
            r25 = r15
            r15 = r1
            r2 = r51
            r3 = r13
            r51 = r14
            r13 = r26
            r1 = r38
            r14 = r39
            r26 = r5
            r38 = r6
            goto L78c
        L6f8:
            int r3 = r36 / 2
            if (r12 == 0) goto L700
            boolean r1 = r12.skipDefaults
            if (r1 != 0) goto L707
        L700:
            int r1 = r36 % 2
            if (r1 == 0) goto L707
            r4 = 1
        L705:
            r1 = r6
            goto L709
        L707:
            r4 = 0
            goto L705
        L709:
            r6 = 0
            r7 = 0
            r2 = 0
            r13 = r5
            r5 = 0
            r51 = r38
            r38 = r1
            r1 = r51
            r51 = r26
            r26 = r13
            r13 = r51
            r51 = r25
            r25 = r15
            r15 = r51
            r51 = r14
            r14 = r39
            org.bytedeco.javacpp.tools.Declarator r2 = r0.declarator(r1, r2, r3, r4, r5, r6, r7)
            org.bytedeco.javacpp.tools.Type r3 = r2.type
            java.lang.String r4 = r2.cppName
            java.util.List r4 = org.bytedeco.javacpp.tools.Templates.splitNamespace(r4)
            int r4 = r4.size()
            r5 = 1
            if (r4 <= r5) goto L739
            r5 = 1
            goto L73a
        L739:
            r5 = 0
        L73a:
            java.lang.String r4 = r1.namespace
            if (r4 == 0) goto L758
            if (r5 != 0) goto L758
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r1.namespace
            r4.append(r5)
            r4.append(r9)
            java.lang.String r5 = r2.cppName
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r2.cppName = r4
        L758:
            java.lang.String r4 = r2.cppName
            java.lang.String[] r4 = r1.qualify(r4, r8)
            int r5 = r4.length
            r6 = 0
        L760:
            if (r6 >= r5) goto L785
            r7 = r4[r6]
            r39 = r3
            org.bytedeco.javacpp.tools.InfoMap r3 = r0.infoMap
            r40 = r4
            r4 = 0
            org.bytedeco.javacpp.tools.Info r3 = r3.getFirst(r7, r4)
            if (r3 == 0) goto L774
            r2.cppName = r7
            goto L787
        L774:
            org.bytedeco.javacpp.tools.InfoMap r3 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r3 = r3.getFirst(r7)
            if (r3 == 0) goto L77e
            r2.cppName = r7
        L77e:
            int r6 = r6 + 1
            r3 = r39
            r4 = r40
            goto L760
        L785:
            r39 = r3
        L787:
            r3 = r2
            r7 = r33
            r2 = r39
        L78c:
            java.lang.String r4 = r3.cppName
            java.lang.String r5 = r1.namespace
            if (r5 == 0) goto L7b7
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r1.namespace
            r5.append(r6)
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            boolean r5 = r4.startsWith(r5)
            if (r5 == 0) goto L7b7
            java.lang.String r4 = r3.cppName
            java.lang.String r5 = r1.namespace
            int r5 = r5.length()
            int r5 = r5 + 2
            java.lang.String r4 = r4.substring(r5)
        L7b7:
            boolean r5 = r4.endsWith(r8)
            if (r5 == 0) goto L7cc
            int r5 = r4.length()
            int r6 = r8.length()
            int r5 = r5 - r6
            r6 = 0
            java.lang.String r4 = r4.substring(r6, r5)
            goto L7cd
        L7cc:
            r6 = 0
        L7cd:
            java.lang.String r5 = "\") "
            if (r11 == 0) goto L835
            r24 = r6
            java.lang.String[] r6 = r11.javaNames
            if (r6 == 0) goto L835
            r33 = r8
            int r8 = r6.length
            if (r8 <= 0) goto L80e
            r6 = r6[r24]
            r3.javaName = r6
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r8 = r3.javaName
            r6.append(r8)
            org.bytedeco.javacpp.tools.Parameters r8 = r3.parameters
            java.lang.String r8 = r8.signature
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            r3.signature = r6
            java.lang.String r6 = org.bytedeco.javacpp.tools.Templates.strip(r4)
            java.lang.String r8 = r3.javaName
            boolean r8 = r4.equals(r8)
            if (r8 != 0) goto L80e
            boolean r6 = r6.contains(r9)
            if (r6 == 0) goto L815
            java.lang.String r6 = r1.javaName
            if (r6 != 0) goto L80e
            goto L815
        L80e:
            r39 = r9
            r9 = r35
            r35 = r10
            goto L838
        L815:
            java.lang.String r6 = r2.annotations
            java.lang.String r8 = "@Name\\(.*\\) "
            r39 = r9
            r9 = r35
            java.lang.String r6 = r6.replaceAll(r8, r9)
            r2.annotations = r6
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r8 = r2.annotations
            r35 = r10
            java.lang.String r10 = "@Name(\""
            java.lang.String r6 = I3.C1283d.e(r6, r8, r10, r4, r5)
            r2.annotations = r6
            goto L838
        L835:
            r33 = r8
            goto L80e
        L838:
            org.bytedeco.javacpp.tools.Type r2 = r0.functionAfter(r1, r14, r3, r2)
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            org.bytedeco.javacpp.tools.Token r6 = r6.get()
            java.lang.Character r8 = java.lang.Character.valueOf(r22)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            boolean r6 = r6.match(r8)
            if (r6 == 0) goto L85b
            r0.body()
            r8 = r52
            r40 = r12
            r6 = r32
            goto L8cd
        L85b:
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            org.bytedeco.javacpp.tools.Token r6 = r6.get()
            r8 = 61
            java.lang.Character r8 = java.lang.Character.valueOf(r8)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            boolean r6 = r6.match(r8)
            if (r6 == 0) goto L8c2
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            org.bytedeco.javacpp.tools.Token r6 = r6.next()
            org.bytedeco.javacpp.tools.Token r8 = org.bytedeco.javacpp.tools.Token.DELETE
            org.bytedeco.javacpp.tools.Token r10 = org.bytedeco.javacpp.tools.Token.DEFAULT
            r40 = r12
            java.lang.String r12 = "0"
            java.lang.Object[] r10 = new java.lang.Object[]{r12, r8, r10}
            org.bytedeco.javacpp.tools.Token r6 = r6.expect(r10)
            java.lang.String r10 = "0"
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            boolean r10 = r6.match(r10)
            if (r10 == 0) goto L89b
            r10 = 1
            r14.abstractMember = r10
        L896:
            r8 = r52
            r6 = r32
            goto L8b0
        L89b:
            r10 = 1
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            boolean r6 = r6.match(r8)
            if (r6 == 0) goto L896
            r6 = r32
            r14.text = r6
            r8 = r52
            r8.add(r14)
            return r10
        L8b0:
            org.bytedeco.javacpp.tools.TokenIndexer r10 = r0.tokens
            org.bytedeco.javacpp.tools.Token r10 = r10.next()
            java.lang.Character r12 = java.lang.Character.valueOf(r21)
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            r10.expect(r12)
            goto L8c8
        L8c2:
            r8 = r52
            r40 = r12
            r6 = r32
        L8c8:
            org.bytedeco.javacpp.tools.TokenIndexer r10 = r0.tokens
            r10.next()
        L8cd:
            boolean r10 = r2.friend
            java.lang.String r12 = " "
            if (r10 == 0) goto L9d7
            if (r31 == 0) goto L9d7
            org.bytedeco.javacpp.tools.Parameters r10 = r3.parameters
            org.bytedeco.javacpp.tools.Declarator[] r10 = r10.declarators
            r32 = r9
            java.lang.String r9 = r3.javaName
            r41 = r9
            int r9 = r10.length
            r43 = r4
            r42 = r10
            r44 = r32
            r45 = r44
            r10 = r41
            r4 = 0
            r41 = 0
        L8ed:
            if (r4 >= r9) goto L980
            r46 = r4
            r4 = r42[r46]
            int r47 = r44.length()
            if (r47 <= 0) goto L904
            r47 = r9
            r9 = r44
            java.lang.String r44 = r9.concat(r15)
        L901:
            r9 = r44
            goto L907
        L904:
            r47 = r9
            goto L901
        L907:
            r44 = r7
            if (r41 != 0) goto L922
            org.bytedeco.javacpp.tools.Type r7 = r4.type
            java.lang.String r7 = r7.cppName
            r48 = r11
            java.lang.String r11 = r1.cppName
            boolean r7 = r7.equals(r11)
            if (r7 == 0) goto L924
            java.lang.String r4 = "this"
            java.lang.String r4 = A.c.d(r9, r4)
            r41 = 1
            goto L972
        L922:
            r48 = r11
        L924:
            int r7 = r45.length()
            if (r7 <= 0) goto L931
            r7 = r45
            java.lang.String r45 = r7.concat(r15)
            goto L933
        L931:
            r7 = r45
        L933:
            java.lang.StringBuilder r7 = G3.f.c(r45)
            org.bytedeco.javacpp.tools.Type r11 = r4.type
            java.lang.String r11 = r11.javaName
            r7.append(r11)
            r7.append(r12)
            java.lang.String r11 = r4.javaName
            r7.append(r11)
            java.lang.String r45 = r7.toString()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r10)
            r10 = 95
            r7.append(r10)
            org.bytedeco.javacpp.tools.Type r10 = r4.type
            java.lang.String r10 = r10.signature()
            r7.append(r10)
            java.lang.String r7 = r7.toString()
            java.lang.StringBuilder r9 = G3.f.c(r9)
            java.lang.String r4 = r4.javaName
            r9.append(r4)
            java.lang.String r4 = r9.toString()
            r10 = r7
        L972:
            int r7 = r46 + 1
            r9 = r44
            r44 = r4
            r4 = r7
            r7 = r9
            r9 = r47
            r11 = r48
            goto L8ed
        L980:
            r48 = r11
            r9 = r44
            r44 = r7
            r7 = r45
            if (r41 == 0) goto L9d1
            org.bytedeco.javacpp.tools.Declaration r4 = new org.bytedeco.javacpp.tools.Declaration
            r4.<init>()
            r4.signature = r10
            r4.declarator = r3
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "public "
            r10.<init>(r11)
            org.bytedeco.javacpp.tools.Type r11 = r3.type
            java.lang.String r11 = r11.javaName
            java.lang.String r11 = desugarVarargs(r11)
            r10.append(r11)
            r10.append(r12)
            java.lang.String r11 = r3.javaName
            r41 = r15
            java.lang.String r15 = ") { "
            G4.A.c(r10, r11, r13, r7, r15)
            org.bytedeco.javacpp.tools.Type r7 = r3.type
            java.lang.String r7 = r7.javaName
            java.lang.String r11 = "void"
            boolean r7 = r7.equals(r11)
            if (r7 == 0) goto L9c0
            r7 = r32
            goto L9c2
        L9c0:
            java.lang.String r7 = "return "
        L9c2:
            r10.append(r7)
            java.lang.String r7 = r3.javaName
            java.lang.String r11 = "); }\n"
            java.lang.String r7 = I3.C1283d.e(r10, r7, r13, r9, r11)
            r4.text = r7
            r7 = r4
            goto L9e2
        L9d1:
            r41 = r15
            r7 = 0
            r31 = 0
            goto L9e2
        L9d7:
            r43 = r4
            r44 = r7
            r32 = r9
            r48 = r11
            r41 = r15
            r7 = 0
        L9e2:
            boolean r4 = r2.friend
            if (r4 == 0) goto L9e8
            if (r31 == 0) goto L9f0
        L9e8:
            boolean r4 = r14.constMember
            if (r4 != 0) goto L9f7
            java.lang.String r9 = r1.constName
            if (r9 == 0) goto L9f7
        L9f0:
            r14.text = r6
            r8.add(r14)
            r10 = 1
            return r10
        L9f7:
            r10 = 1
            if (r4 == 0) goto La25
            boolean r4 = r1.virtualize
            if (r4 == 0) goto La25
            java.lang.String r4 = r2.annotations
            java.lang.String r9 = "@Const"
            boolean r4 = r4.contains(r9)
            if (r4 == 0) goto La13
            java.lang.String r4 = r2.annotations
            r9 = r34
            java.lang.String r4 = incorporateConstAnnotation(r4, r9, r10)
            r2.annotations = r4
            goto La27
        La13:
            r9 = r34
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r10 = r2.annotations
            java.lang.String r11 = "@Const({false, false, true}) "
            java.lang.String r4 = J3.B.a(r4, r10, r11)
            r2.annotations = r4
            goto La27
        La25:
            r9 = r34
        La27:
            boolean r4 = r2.staticMember
            if (r4 != 0) goto La36
            boolean r4 = r2.friend
            if (r4 != 0) goto La36
            java.lang.String r4 = r1.javaName
            if (r4 != 0) goto La34
            goto La36
        La34:
            r4 = 0
            goto La37
        La36:
            r4 = 1
        La37:
            boolean r10 = r2.constructor
            if (r10 != 0) goto La43
            if (r4 != 0) goto La43
            boolean r11 = r1.upcast
            if (r11 == 0) goto La43
            r11 = 1
            goto La44
        La43:
            r11 = 0
        La44:
            if (r10 != 0) goto La6c
            org.bytedeco.javacpp.tools.Parameters r10 = r3.parameters
            org.bytedeco.javacpp.tools.Declarator[] r10 = r10.declarators
            int r15 = r10.length
            r34 = r11
            r11 = 0
        La4e:
            if (r11 >= r15) goto La6a
            r9 = r10[r11]
            r45 = r4
            if (r9 == 0) goto La64
            java.util.Set<java.lang.String> r4 = r0.upcasts
            org.bytedeco.javacpp.tools.Type r9 = r9.type
            java.lang.String r9 = r9.javaName
            boolean r4 = r4.contains(r9)
            r4 = r34 | r4
            r34 = r4
        La64:
            int r11 = r11 + 1
            r4 = r45
            r9 = 2
            goto La4e
        La6a:
            r11 = r34
        La6c:
            r45 = r4
            boolean r4 = r1.virtualize
            if (r4 == 0) goto Labf
            java.lang.String r4 = r2.annotations
            java.lang.String r9 = "@Virtual"
            boolean r4 = r4.contains(r9)
            if (r4 != 0) goto Labf
            if (r11 == 0) goto La9c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r9 = "@Virtual"
            r4.<init>(r9)
            boolean r9 = r14.abstractMember
            if (r9 == 0) goto La8c
            java.lang.String r9 = "(value = true, "
            goto La8d
        La8c:
            r9 = r13
        La8d:
            r4.append(r9)
            java.lang.String r9 = "method = \""
            r4.append(r9)
            java.lang.String r9 = r3.javaName
            java.lang.String r4 = J3.B.a(r4, r9, r5)
            goto Laaa
        La9c:
            boolean r4 = r14.abstractMember
            if (r4 == 0) goto Laa3
            java.lang.String r4 = "(true) "
            goto Laa4
        Laa3:
            r4 = r12
        Laa4:
            java.lang.String r9 = "@Virtual"
            java.lang.String r4 = r9.concat(r4)
        Laaa:
            java.lang.StringBuilder r4 = G3.f.c(r4)
            boolean r9 = r1.inaccessible
            if (r9 == 0) goto Lab5
            java.lang.String r9 = "protected native "
            goto Lab7
        Lab5:
            java.lang.String r9 = "public native "
        Lab7:
            r4.append(r9)
            java.lang.String r4 = r4.toString()
            goto Lac1
        Labf:
            r4 = r27
        Lac1:
            r14.declarator = r3
            java.lang.String r9 = r1.namespace
            if (r9 == 0) goto Lae2
            java.lang.String r9 = r1.javaName
            if (r9 != 0) goto Lae2
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = r14.text
            r9.append(r10)
            java.lang.String r10 = "@Namespace(\""
            r9.append(r10)
            java.lang.String r10 = r1.namespace
            java.lang.String r9 = J3.B.a(r9, r10, r5)
            r14.text = r9
        Lae2:
            if (r48 == 0) goto Lb17
            r9 = r48
            java.lang.String[] r10 = r9.annotations
            if (r10 == 0) goto Lb1a
            int r15 = r10.length
            r48 = r9
            r9 = 0
        Laee:
            if (r9 >= r15) goto Lb17
            r27 = r9
            r9 = r10[r27]
            r34 = r10
            java.lang.String r10 = r2.annotations
            boolean r10 = r10.contains(r9)
            if (r10 != 0) goto Lb0e
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r46 = r11
            java.lang.String r11 = r2.annotations
            java.lang.String r9 = F9.k.c(r10, r11, r9, r12)
            r2.annotations = r9
            goto Lb10
        Lb0e:
            r46 = r11
        Lb10:
            int r9 = r27 + 1
            r10 = r34
            r11 = r46
            goto Laee
        Lb17:
            r46 = r11
            goto Lb1d
        Lb1a:
            r48 = r9
            goto Lb17
        Lb1d:
            boolean r9 = r2.constructor
            if (r9 == 0) goto Lb76
            if (r44 == 0) goto Lb76
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r9 = r14.text
            r5.append(r9)
            java.lang.String r9 = r2.annotations
            java.lang.String r9 = filterJavaAnnotations(r9)
            r5.append(r9)
            java.lang.String r9 = "public "
            r5.append(r9)
            java.lang.String r9 = r1.javaName
            java.lang.String r9 = r1.shorten(r9)
            r5.append(r9)
            org.bytedeco.javacpp.tools.Parameters r9 = r3.parameters
            java.lang.String r9 = r9.list
            r5.append(r9)
            java.lang.String r9 = " { super((Pointer)null); allocate"
            r5.append(r9)
            r9 = r44
            java.lang.String r10 = r9.names
            r5.append(r10)
            java.lang.String r10 = "; }\n"
            r5.append(r10)
            java.lang.String r10 = r2.annotations
            r5.append(r10)
            java.lang.String r10 = "private native void allocate"
            r5.append(r10)
            org.bytedeco.javacpp.tools.Parameters r10 = r3.parameters
            java.lang.String r10 = r10.list
            java.lang.String r11 = ";\n"
            java.lang.String r5 = J3.B.a(r5, r10, r11)
            r14.text = r5
            r27 = r4
            goto Lcbd
        Lb76:
            r9 = r44
            if (r46 == 0) goto Lc84
            java.lang.String r10 = r2.annotations
            java.lang.String r11 = "@Name"
            boolean r10 = r10.contains(r11)
            if (r10 != 0) goto Lb98
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = r2.annotations
            java.lang.String r15 = "@Name(\""
            r44 = r9
            r9 = r43
            java.lang.String r5 = I3.C1283d.e(r10, r11, r15, r9, r5)
            r2.annotations = r5
            goto Lb9a
        Lb98:
            r44 = r9
        Lb9a:
            java.lang.String r5 = "\\b(private|protected|public)\\b"
            java.util.regex.Pattern r5 = java.util.regex.Pattern.compile(r5)
            java.util.regex.Matcher r5 = r5.matcher(r4)
            java.lang.String r9 = "private"
            java.lang.String r9 = r5.replaceFirst(r9)
            r10 = 1
            java.lang.String r5 = r5.group(r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            org.bytedeco.javacpp.tools.Parameters r11 = r3.parameters
            org.bytedeco.javacpp.tools.Declarator[] r11 = r11.declarators
            int r15 = r11.length
            r27 = r4
            r4 = 0
        Lbbc:
            if (r4 >= r15) goto Lbea
            r34 = r4
            r4 = r11[r34]
            int r43 = r10.length()
            if (r43 <= 0) goto Lbd0
            r43 = r9
            r9 = r41
            r10.append(r9)
            goto Lbd2
        Lbd0:
            r43 = r9
        Lbd2:
            org.bytedeco.javacpp.tools.Type r9 = r4.type
            java.lang.String r9 = r9.javaName
            java.lang.String r9 = removeAnnotations(r9)
            r10.append(r9)
            r10.append(r12)
            java.lang.String r4 = r4.javaName
            r10.append(r4)
            int r4 = r34 + 1
            r9 = r43
            goto Lbbc
        Lbea:
            r43 = r9
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r9 = r14.text
            T1.a.a(r4, r9, r5, r12)
            if (r45 == 0) goto Lbfb
            java.lang.String r5 = "static "
            goto Lbfd
        Lbfb:
            r5 = r32
        Lbfd:
            r4.append(r5)
            java.lang.String r5 = r2.javaName
            java.lang.String r5 = removeAnnotations(r5)
            java.lang.String r5 = desugarVarargs(r5)
            r4.append(r5)
            r4.append(r12)
            java.lang.String r5 = r3.javaName
            r4.append(r5)
            r4.append(r13)
            r4.append(r10)
            java.lang.String r5 = ") { "
            r4.append(r5)
            java.lang.String r5 = r2.javaName
            java.lang.String r9 = "void"
            boolean r5 = r5.equals(r9)
            if (r5 == 0) goto Lc2d
            r5 = r32
            goto Lc2f
        Lc2d:
            java.lang.String r5 = "return "
        Lc2f:
            r4.append(r5)
            boolean r5 = r1.upcast
            if (r5 == 0) goto Lc50
            if (r45 != 0) goto Lc50
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r9 = r1.javaName
            java.lang.String r9 = upcastMethodName(r9)
            r5.append(r9)
            java.lang.String r9 = "()."
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            goto Lc52
        Lc50:
            r5 = r32
        Lc52:
            r4.append(r5)
            java.lang.String r5 = "_"
            r4.append(r5)
            java.lang.String r5 = r3.javaName
            r4.append(r5)
            org.bytedeco.javacpp.tools.Parameters r5 = r3.parameters
            java.lang.String r5 = r5.names
            if (r5 != 0) goto Lc67
            java.lang.String r5 = "()"
        Lc67:
            java.lang.String r9 = "; }\n"
            java.lang.String r4 = J3.B.a(r4, r5, r9)
            r14.text = r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "_"
            r4.<init>(r5)
            java.lang.String r5 = r3.javaName
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.javaName = r4
            r9 = r43
            goto Lc8a
        Lc84:
            r27 = r4
            r44 = r9
            r9 = r27
        Lc8a:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r14.text
            r4.append(r5)
            r4.append(r9)
            java.lang.String r5 = r2.annotations
            r4.append(r5)
            java.lang.String r5 = r2.javaName
            java.lang.String r5 = desugarVarargs(r5)
            java.lang.String r5 = r1.shorten(r5)
            r4.append(r5)
            r4.append(r12)
            java.lang.String r5 = r3.javaName
            r4.append(r5)
            org.bytedeco.javacpp.tools.Parameters r5 = r3.parameters
            java.lang.String r5 = r5.list
            java.lang.String r9 = ";\n"
            java.lang.String r4 = J3.B.a(r4, r5, r9)
            r14.text = r4
        Lcbd:
            java.lang.String r4 = r3.signature
            r14.signature = r4
            if (r26 == 0) goto Lcd0
            java.lang.String r4 = r14.text
            java.lang.String r5 = "@Override "
            r9 = r32
            java.lang.String r4 = r4.replaceAll(r5, r9)
            r14.text = r4
            goto Lcd2
        Lcd0:
            r9 = r32
        Lcd2:
            r10 = r40
            if (r40 == 0) goto Lcec
            java.lang.String r4 = r10.javaText
            if (r4 == 0) goto Lcec
            if (r28 == 0) goto Lce9
            r14.text = r4
            r14.signature = r4
            boolean r4 = r10.define
            r30 = 1
            r4 = r4 ^ 1
            r14.custom = r4
            goto Lcec
        Lce9:
            r6 = 0
            goto Ld8b
        Lcec:
            java.lang.String r4 = r0.commentAfter()
            if (r28 == 0) goto Ld03
            r8.spacing = r6
            java.lang.StringBuilder r4 = G3.f.c(r4)
            java.lang.String r5 = r14.text
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r14.text = r4
        Ld03:
            r5 = 1
            r14.function = r5
            java.util.Iterator r4 = r51.iterator()
            r5 = 0
        Ld0b:
            boolean r11 = r4.hasNext()
            if (r11 == 0) goto Ld21
            java.lang.Object r11 = r4.next()
            org.bytedeco.javacpp.tools.Declarator r11 = (org.bytedeco.javacpp.tools.Declarator) r11
            java.lang.String r12 = r3.signature
            java.lang.String r11 = r11.signature
            boolean r11 = r12.equals(r11)
            r5 = r5 | r11
            goto Ld0b
        Ld21:
            java.lang.String r4 = r3.javaName
            int r4 = r4.length()
            if (r4 <= 0) goto Ld38
            if (r5 != 0) goto Ld38
            boolean r4 = r2.destructor
            if (r4 == 0) goto Ld35
            if (r10 == 0) goto Ld38
            java.lang.String r4 = r10.javaText
            if (r4 == 0) goto Ld38
        Ld35:
            r4 = r35
            goto Ld3b
        Ld38:
            r4 = r35
            goto Ld50
        Ld3b:
            boolean r5 = r8.add(r14, r4)
            if (r5 == 0) goto Ld48
            if (r7 == 0) goto Ld46
            r8.add(r7)
        Ld46:
            r28 = 0
        Ld48:
            boolean r5 = r1.virtualize
            if (r5 == 0) goto Ld4d
            goto Lce9
        Ld4d:
            r5 = r51
            goto Ld67
        Ld50:
            if (r5 == 0) goto Ld4d
            int r5 = r36 / 2
            if (r5 <= 0) goto Ld4d
            int r7 = r36 % 2
            if (r7 != 0) goto Ld4d
            int r7 = r3.infoNumber
            org.bytedeco.javacpp.tools.Parameters r11 = r3.parameters
            int r11 = r11.infoNumber
            int r7 = java.lang.Math.max(r7, r11)
            if (r5 <= r7) goto Ld4d
            goto Lce9
        Ld67:
            r5.add(r3)
            int r3 = r36 + 1
            r8 = r3
            r3 = r1
            r1 = r8
            r14 = r5
            r32 = r6
            r35 = r9
            r12 = r10
            r26 = r13
            r15 = r25
            r8 = r33
            r9 = r39
            r25 = r41
            r33 = r44
            r11 = r48
            r13 = 2
            r10 = r4
            goto L54a
        Ld87:
            r8 = r52
            goto Lce9
        Ld8b:
            r8.spacing = r6
            r30 = 1
            return r30
        Ld90:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            java.lang.Character r3 = java.lang.Character.valueOf(r20)
            java.lang.Character r4 = java.lang.Character.valueOf(r22)
            java.lang.Character r5 = java.lang.Character.valueOf(r21)
            org.bytedeco.javacpp.tools.Token r7 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r5, r7}
            boolean r2 = r2.match(r3)
            if (r2 != 0) goto Ldb4
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r2.next()
            goto Ld90
        Ldb4:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            org.bytedeco.javacpp.tools.Token r3 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r2 = r2.match(r3)
            if (r2 != 0) goto Ldcc
            org.bytedeco.javacpp.tools.Attribute r2 = r0.attribute()
            if (r2 != 0) goto Ldb4
        Ldcc:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            java.lang.Character r3 = java.lang.Character.valueOf(r20)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r2 = r2.match(r3)
            if (r2 == 0) goto Le5f
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.next()
            r12 = 0
        Lde7:
            org.bytedeco.javacpp.tools.Token r3 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r3 = r2.match(r3)
            if (r3 != 0) goto Le5f
            java.lang.Character r3 = java.lang.Character.valueOf(r19)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r3 = r2.match(r3)
            if (r3 == 0) goto Le04
            int r12 = r12 + 1
            goto Le14
        Le04:
            java.lang.Character r3 = java.lang.Character.valueOf(r18)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r3 = r2.match(r3)
            if (r3 == 0) goto Le14
            int r12 = r12 + (-1)
        Le14:
            if (r12 != 0) goto Le47
            java.lang.Integer r3 = java.lang.Integer.valueOf(r17)
            java.lang.Character r4 = java.lang.Character.valueOf(r16)
            java.lang.Character r5 = java.lang.Character.valueOf(r23)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r5}
            boolean r3 = r2.match(r3)
            if (r3 != 0) goto Le47
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            r5 = 1
            org.bytedeco.javacpp.tools.Token r3 = r3.get(r5)
            java.lang.Character r4 = java.lang.Character.valueOf(r22)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            boolean r3 = r3.match(r4)
            if (r3 == 0) goto Le47
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r2.next()
            goto Le5f
        Le47:
            if (r12 != 0) goto Le58
            java.lang.Character r3 = java.lang.Character.valueOf(r21)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r2 = r2.match(r3)
            if (r2 == 0) goto Le58
            goto Le5f
        Le58:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.next()
            goto Lde7
        Le5f:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            java.lang.String r3 = "->"
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r2 = r2.match(r3)
            if (r2 == 0) goto Le79
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r2.next()
            r50.type(r51)
        Le79:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            java.lang.Character r2 = java.lang.Character.valueOf(r22)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            boolean r1 = r1.match(r2)
            if (r1 == 0) goto Le91
            r0.body()
            goto Lead
        Le91:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            java.lang.Character r2 = java.lang.Character.valueOf(r21)
            org.bytedeco.javacpp.tools.Token r3 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            boolean r1 = r1.match(r2)
            if (r1 != 0) goto Lead
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            r1.next()
            goto Le91
        Lead:
            r14.text = r6
            r5 = 1
            r14.function = r5
            r8.add(r14)
            return r5
        Leb6:
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r0.tokens
            r0.index = r9
            r24 = 0
            return r24
    }

    public org.bytedeco.javacpp.tools.Type functionAfter(org.bytedeco.javacpp.tools.Context r5, org.bytedeco.javacpp.tools.Declaration r6, org.bytedeco.javacpp.tools.Declarator r7, org.bytedeco.javacpp.tools.Type r8) throws org.bytedeco.javacpp.tools.ParserException {
            r4 = this;
        L0:
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r4.tokens
            org.bytedeco.javacpp.tools.Token r0 = r0.get()
            org.bytedeco.javacpp.tools.Token r1 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            boolean r1 = r0.match(r1)
            if (r1 != 0) goto L81
            org.bytedeco.javacpp.tools.Token r1 = org.bytedeco.javacpp.tools.Token.CONST
            org.bytedeco.javacpp.tools.Token r2 = org.bytedeco.javacpp.tools.Token.__CONST
            org.bytedeco.javacpp.tools.Token r3 = org.bytedeco.javacpp.tools.Token.CONSTEXPR
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3}
            boolean r1 = r0.match(r1)
            r2 = 1
            if (r1 == 0) goto L2c
            r6.constMember = r2
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r4.tokens
            org.bytedeco.javacpp.tools.Token r0 = r0.next()
            goto L3a
        L2c:
            org.bytedeco.javacpp.tools.Token r1 = org.bytedeco.javacpp.tools.Token.OVERRIDE
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            boolean r1 = r0.match(r1)
            if (r1 == 0) goto L3a
            r8.virtual = r2
        L3a:
            r1 = 38
            java.lang.Character r1 = java.lang.Character.valueOf(r1)
            java.lang.String r2 = "&&"
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            boolean r1 = r0.match(r1)
            if (r1 != 0) goto L58
            org.bytedeco.javacpp.tools.Token r1 = org.bytedeco.javacpp.tools.Token.VOLATILE
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            boolean r0 = r0.match(r1)
            if (r0 == 0) goto L5d
        L58:
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r4.tokens
            r0.next()
        L5d:
            org.bytedeco.javacpp.tools.Attribute r0 = r4.attribute()
            if (r0 == 0) goto L7f
            boolean r1 = r0.annotation
            if (r1 == 0) goto L7f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            org.bytedeco.javacpp.tools.Type r2 = r7.type
            java.lang.String r3 = r2.annotations
            r1.append(r3)
            java.lang.String r0 = r0.javaName
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r2.annotations = r0
            goto L0
        L7f:
            if (r0 != 0) goto L0
        L81:
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r4.tokens
            org.bytedeco.javacpp.tools.Token r6 = r6.get()
            java.lang.String r7 = "->"
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            boolean r6 = r6.match(r7)
            if (r6 == 0) goto L9d
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r4.tokens
            r6.next()
            org.bytedeco.javacpp.tools.Type r4 = r4.type(r5)
            return r4
        L9d:
            return r8
    }

    public boolean group(org.bytedeco.javacpp.tools.Context r54, org.bytedeco.javacpp.tools.DeclarationList r55) throws org.bytedeco.javacpp.tools.ParserException {
            r53 = this;
            r0 = r53
            r1 = r54
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            int r3 = r2.index
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            java.lang.String r9 = r2.spacing
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            org.bytedeco.javacpp.tools.Token r4 = org.bytedeco.javacpp.tools.Token.TYPEDEF
            java.lang.Object[] r5 = new java.lang.Object[]{r4}
            boolean r2 = r2.match(r5)
            r11 = 1
            if (r2 != 0) goto L34
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get(r11)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            boolean r2 = r2.match(r4)
            if (r2 == 0) goto L32
            goto L34
        L32:
            r2 = 0
            goto L35
        L34:
            r2 = r11
        L35:
            org.bytedeco.javacpp.tools.Context r12 = new org.bytedeco.javacpp.tools.Context
            r12.<init>(r1)
            org.bytedeco.javacpp.tools.Token r4 = org.bytedeco.javacpp.tools.Token.CLASS
            org.bytedeco.javacpp.tools.Token r5 = org.bytedeco.javacpp.tools.Token.INTERFACE
            org.bytedeco.javacpp.tools.Token r6 = org.bytedeco.javacpp.tools.Token.__INTERFACE
            org.bytedeco.javacpp.tools.Token r7 = org.bytedeco.javacpp.tools.Token.STRUCT
            org.bytedeco.javacpp.tools.Token r13 = org.bytedeco.javacpp.tools.Token.UNION
            org.bytedeco.javacpp.tools.Token[] r13 = new org.bytedeco.javacpp.tools.Token[]{r4, r5, r6, r7, r13}
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.get()
            r5 = 0
        L4f:
            org.bytedeco.javacpp.tools.Token r6 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            boolean r6 = r4.match(r6)
            r14 = 5
            if (r6 != 0) goto La4
            boolean r6 = r4.match(r13)
            if (r6 == 0) goto L71
            org.bytedeco.javacpp.tools.Token r6 = org.bytedeco.javacpp.tools.Token.CLASS
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            boolean r4 = r4.match(r6)
            r12.inaccessible = r4
            r15 = r5
            r4 = r11
            goto La6
        L71:
            org.bytedeco.javacpp.tools.Token r6 = org.bytedeco.javacpp.tools.Token.FRIEND
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            boolean r6 = r4.match(r6)
            if (r6 == 0) goto L8e
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.get(r11)
            boolean r4 = r4.match(r13)
            if (r4 != 0) goto L8c
            r4 = r11
            r15 = r4
            goto La6
        L8c:
            r5 = r11
            goto L9d
        L8e:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r14)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            boolean r4 = r4.match(r6)
            if (r4 != 0) goto L9d
            goto La4
        L9d:
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.next()
            goto L4f
        La4:
            r15 = r5
            r4 = 0
        La6:
            if (r4 == 0) goto Lc6
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.next()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r14)
            r6 = 123(0x7b, float:1.72E-43)
            java.lang.Character r7 = java.lang.Character.valueOf(r6)
            r16 = r14
            java.lang.String r14 = "::"
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r7, r14}
            boolean r4 = r4.match(r5)
            if (r4 != 0) goto Lc9
        Lc6:
            r1 = r0
            goto L103e
        Lc9:
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.get()
            java.lang.Character r5 = java.lang.Character.valueOf(r6)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            boolean r4 = r4.match(r5)
            r5 = 2
            r17 = 59
            if (r4 != 0) goto L123
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.get(r11)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r16)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            boolean r4 = r4.match(r7)
            if (r4 == 0) goto L123
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.get(r11)
            org.bytedeco.javacpp.tools.Token r7 = org.bytedeco.javacpp.tools.Token.FINAL
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            boolean r4 = r4.match(r7)
            if (r4 != 0) goto L123
            if (r15 != 0) goto L123
            if (r2 != 0) goto L11e
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.get(r5)
            java.lang.Character r7 = java.lang.Character.valueOf(r17)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            boolean r4 = r4.match(r7)
            if (r4 != 0) goto L123
        L11e:
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            r4.next()
        L123:
            org.bytedeco.javacpp.tools.Type r4 = r0.type(r1, r11)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r18 = r2
            org.bytedeco.javacpp.tools.Declaration r2 = new org.bytedeco.javacpp.tools.Declaration
            r2.<init>()
            java.lang.String r5 = r4.annotations
            r2.text = r5
            java.lang.String r5 = r4.javaName
            r20 = r6
            if (r18 != 0) goto L149
            java.lang.String r6 = r4.cppName
            int r6 = r6.length()
            if (r6 != 0) goto L149
            r6 = r11
        L146:
            r21 = 0
            goto L14b
        L149:
            r6 = 0
            goto L146
        L14b:
            java.lang.String r10 = r4.cppName
            int r10 = r10.length()
            r22 = 44
            if (r10 <= 0) goto L215
            org.bytedeco.javacpp.tools.TokenIndexer r10 = r0.tokens
            org.bytedeco.javacpp.tools.Token r10 = r10.get()
            r23 = 58
            java.lang.Character r23 = java.lang.Character.valueOf(r23)
            r24 = r11
            java.lang.Object[] r11 = new java.lang.Object[]{r23}
            boolean r10 = r10.match(r11)
            if (r10 == 0) goto L210
            boolean r10 = r12.inaccessible
            r10 = r10 ^ 1
            org.bytedeco.javacpp.tools.TokenIndexer r11 = r0.tokens
            org.bytedeco.javacpp.tools.Token r11 = r11.next()
            r1 = r21
            r23 = r1
        L17b:
            org.bytedeco.javacpp.tools.Token r25 = org.bytedeco.javacpp.tools.Token.EOF
            r26 = r5
            java.lang.Object[] r5 = new java.lang.Object[]{r25}
            boolean r5 = r11.match(r5)
            if (r5 != 0) goto L20d
            org.bytedeco.javacpp.tools.Token r5 = org.bytedeco.javacpp.tools.Token.VIRTUAL
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            boolean r5 = r11.match(r5)
            if (r5 == 0) goto L19a
            r25 = r6
            r1 = r24
            goto L201
        L19a:
            org.bytedeco.javacpp.tools.Token r5 = org.bytedeco.javacpp.tools.Token.PRIVATE
            r25 = r6
            org.bytedeco.javacpp.tools.Token r6 = org.bytedeco.javacpp.tools.Token.PROTECTED
            r27 = r10
            org.bytedeco.javacpp.tools.Token r10 = org.bytedeco.javacpp.tools.Token.PUBLIC
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6, r10}
            boolean r5 = r11.match(r5)
            if (r5 == 0) goto L1b8
            java.lang.Object[] r5 = new java.lang.Object[]{r10}
            boolean r5 = r11.match(r5)
            r10 = r5
            goto L201
        L1b8:
            org.bytedeco.javacpp.tools.Type r5 = r53.type(r54)
            r5.virtual = r1
            org.bytedeco.javacpp.tools.InfoMap r1 = r0.infoMap
            java.lang.String r6 = r5.cppName
            org.bytedeco.javacpp.tools.Info r1 = r1.getFirst(r6)
            if (r1 == 0) goto L1ce
            boolean r1 = r1.skip
            if (r1 == 0) goto L1ce
            r23 = r24
        L1ce:
            if (r27 == 0) goto L1d3
            r7.add(r5)
        L1d3:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            java.lang.Character r5 = java.lang.Character.valueOf(r22)
            java.lang.Character r6 = java.lang.Character.valueOf(r20)
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}
            org.bytedeco.javacpp.tools.Token r1 = r1.expect(r5)
            java.lang.Character r5 = java.lang.Character.valueOf(r20)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            boolean r1 = r1.match(r5)
            if (r1 == 0) goto L1fa
        L1f7:
            r10 = r24
            goto L21c
        L1fa:
            boolean r1 = r12.inaccessible
            r1 = r1 ^ 1
            r10 = r1
            r1 = r21
        L201:
            org.bytedeco.javacpp.tools.TokenIndexer r5 = r0.tokens
            org.bytedeco.javacpp.tools.Token r11 = r5.next()
            r6 = r25
            r5 = r26
            goto L17b
        L20d:
            r25 = r6
            goto L1f7
        L210:
            r26 = r5
            r25 = r6
            goto L218
        L215:
            r24 = r11
            goto L210
        L218:
            r10 = r21
            r23 = r10
        L21c:
            if (r18 == 0) goto L239
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            r5 = 40
            java.lang.Character r5 = java.lang.Character.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            boolean r1 = r1.match(r5)
            if (r1 == 0) goto L239
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r0.tokens
            r0.index = r3
            return r21
        L239:
            if (r18 == 0) goto L25b
            int r1 = r4.indirections
            if (r1 <= 0) goto L25b
        L23f:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            java.lang.Character r5 = java.lang.Character.valueOf(r17)
            org.bytedeco.javacpp.tools.Token r6 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}
            boolean r1 = r1.match(r5)
            if (r1 != 0) goto L25b
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            r1.next()
            goto L23f
        L25b:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            java.lang.Character r5 = java.lang.Character.valueOf(r20)
            java.lang.Character r6 = java.lang.Character.valueOf(r22)
            java.lang.Character r11 = java.lang.Character.valueOf(r17)
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6, r11}
            boolean r1 = r1.match(r5)
            if (r1 != 0) goto L27c
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r0.tokens
            r0.index = r3
            return r21
        L27c:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            int r11 = r1.index
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r3 = r4.cppName
            java.lang.String r5 = r0.body()
            if (r5 == 0) goto L298
            int r5 = r5.length()
            if (r5 <= 0) goto L298
            r5 = r24
            r22 = r5
            goto L29c
        L298:
            r22 = r21
            r5 = r24
        L29c:
            org.bytedeco.javacpp.tools.Attribute r6 = r0.attribute(r5)
        L2a0:
            if (r6 == 0) goto L2c5
            boolean r5 = r6.annotation
            if (r5 == 0) goto L2c5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r27 = r1
            java.lang.String r1 = r4.annotations
            r5.append(r1)
            java.lang.String r1 = r6.javaName
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            r4.annotations = r1
            r5 = 1
            org.bytedeco.javacpp.tools.Attribute r6 = r0.attribute(r5)
            r1 = r27
            goto L2a0
        L2c5:
            r27 = r1
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            java.lang.Character r5 = java.lang.Character.valueOf(r17)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            boolean r1 = r1.match(r5)
            java.lang.String r6 = " "
            if (r1 != 0) goto L4b2
            if (r18 == 0) goto L400
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
        L2e5:
            java.lang.Character r5 = java.lang.Character.valueOf(r17)
            r28 = r7
            org.bytedeco.javacpp.tools.Token r7 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r7}
            boolean r5 = r1.match(r5)
            if (r5 != 0) goto L3ca
            r5 = r21
        L2f9:
            r7 = 42
            java.lang.Character r7 = java.lang.Character.valueOf(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            boolean r7 = r1.match(r7)
            if (r7 == 0) goto L312
            int r5 = r5 + 1
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.next()
            goto L2f9
        L312:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r16)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            boolean r7 = r1.match(r7)
            if (r7 == 0) goto L348
            java.lang.String r7 = r1.value
            if (r5 <= 0) goto L34e
            org.bytedeco.javacpp.tools.InfoMap r1 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            java.lang.String[] r7 = new java.lang.String[]{r7}
            r5.<init>(r7)
            org.bytedeco.javacpp.tools.Info r5 = r5.cast()
            java.lang.String[] r7 = new java.lang.String[]{r26}
            org.bytedeco.javacpp.tools.Info r5 = r5.valueTypes(r7)
            java.lang.String r7 = "PointerPointer"
            java.lang.String[] r7 = new java.lang.String[]{r7}
            org.bytedeco.javacpp.tools.Info r5 = r5.pointerTypes(r7)
            r1.put(r5)
        L348:
            r29 = r3
            r32 = r4
            goto L3bc
        L34e:
            java.lang.String r5 = r4.cppName
            boolean r5 = r5.equals(r3)
            if (r5 == 0) goto L395
            java.lang.String r1 = r1.value
            r4.cppName = r1
            r4.javaName = r1
            org.bytedeco.javacpp.tools.InfoMap r5 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r5 = r5.getFirst(r1)
            if (r5 == 0) goto L38d
            java.lang.String[] r5 = r5.annotations
            if (r5 == 0) goto L38d
            r26 = r1
            int r1 = r5.length
            r29 = r3
            r3 = r21
        L36f:
            if (r3 >= r1) goto L397
            r30 = r1
            r1 = r5[r3]
            r31 = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r32 = r4
            java.lang.String r4 = r2.text
            java.lang.String r1 = F9.k.c(r3, r4, r1, r6)
            r2.text = r1
            int r3 = r31 + 1
            r1 = r30
            r4 = r32
            goto L36f
        L38d:
            r26 = r1
            r29 = r3
            goto L397
        L392:
            r1 = r26
            goto L39a
        L395:
            r29 = r3
        L397:
            r32 = r4
            goto L392
        L39a:
            boolean r3 = r7.equals(r1)
            if (r3 != 0) goto L3ba
            org.bytedeco.javacpp.tools.InfoMap r3 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r4 = new org.bytedeco.javacpp.tools.Info
            java.lang.String[] r5 = new java.lang.String[]{r7}
            r4.<init>(r5)
            org.bytedeco.javacpp.tools.Info r4 = r4.cast()
            java.lang.String[] r5 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r4 = r4.pointerTypes(r5)
            r3.put(r4)
        L3ba:
            r26 = r1
        L3bc:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.next()
            r7 = r28
            r3 = r29
            r4 = r32
            goto L2e5
        L3ca:
            r29 = r3
            r32 = r4
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r2.text
            r3.append(r4)
            java.lang.String r1 = r1.spacing
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.text = r1
            r1 = r54
            r34 = r6
            r33 = r10
            r18 = r13
            r6 = r25
            r5 = r26
            r10 = r29
            r13 = r32
            r8 = 10
            r19 = 2
            r29 = r12
            r12 = r27
            r27 = r15
            r15 = r2
            goto L4ca
        L400:
            r29 = r3
            r32 = r4
            r28 = r7
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            int r1 = r1.index
            r24 = 1
            int r1 = r1 + (-1)
        L40e:
            if (r1 < 0) goto L423
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            r4 = r21
            int r3 = r3.preprocess(r1, r4)
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            int r4 = r4.index
            if (r3 != r4) goto L423
            int r1 = r1 + (-1)
            r21 = 0
            goto L40e
        L423:
            r5 = 0
        L424:
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r5 >= r3) goto L478
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            r3.index = r1
            r3 = r6
            r6 = 0
            r7 = 1
            r4 = r2
            r2 = 0
            r30 = r3
            r3 = -1
            r31 = r4
            r4 = 0
            r33 = r10
            r18 = r13
            r10 = r29
            r34 = r30
            r13 = r32
            r8 = 10
            r19 = 2
            r30 = r1
            r29 = r12
            r12 = r27
            r1 = r54
            r27 = r15
            r15 = r31
            org.bytedeco.javacpp.tools.Declarator r2 = r0.declarator(r1, r2, r3, r4, r5, r6, r7)
            if (r2 == 0) goto L48f
            java.lang.String r3 = r2.cppName
            if (r3 != 0) goto L45d
            goto L48f
        L45d:
            r12.add(r2)
            int r5 = r5 + 1
            r32 = r13
            r2 = r15
            r13 = r18
            r15 = r27
            r1 = r30
            r6 = r34
            r25 = 1
            r27 = r12
            r12 = r29
            r29 = r10
            r10 = r33
            goto L424
        L478:
            r1 = r54
            r34 = r6
            r33 = r10
            r18 = r13
            r10 = r29
            r13 = r32
            r8 = 10
            r19 = 2
            r29 = r12
            r12 = r27
            r27 = r15
            r15 = r2
        L48f:
            int r2 = r9.lastIndexOf(r8)
            if (r2 < 0) goto L4ad
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r15.text
            r3.append(r4)
            r4 = 0
            java.lang.String r2 = r9.substring(r4, r2)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r15.text = r2
        L4ad:
            r6 = r25
            r5 = r26
            goto L4ca
        L4b2:
            r1 = r54
            r34 = r6
            r28 = r7
            r33 = r10
            r29 = r12
            r18 = r13
            r12 = r27
            r8 = 10
            r19 = 2
            r10 = r3
            r13 = r4
            r27 = r15
            r15 = r2
            goto L4ad
        L4ca:
            java.lang.String r2 = r13.cppName
            java.util.List r2 = org.bytedeco.javacpp.tools.Templates.splitNamespace(r2)
            int r2 = r2.size()
            r3 = 1
            if (r2 <= r3) goto L4d9
            r2 = 1
            goto L4da
        L4d9:
            r2 = 0
        L4da:
            java.lang.String r3 = r1.namespace
            if (r3 == 0) goto L504
            if (r2 != 0) goto L504
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r1.namespace
            r2.append(r3)
            r2.append(r14)
            java.lang.String r3 = r13.cppName
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r13.cppName = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r1.namespace
            java.lang.String r3 = F9.k.c(r2, r3, r14, r10)
            goto L505
        L504:
            r3 = r10
        L505:
            org.bytedeco.javacpp.tools.InfoMap r2 = r0.infoMap
            java.lang.String r4 = r13.cppName
            org.bytedeco.javacpp.tools.Info r2 = r2.getFirst(r4)
            java.lang.String r4 = ""
            if (r2 == 0) goto L515
            java.lang.String r7 = r2.base
            if (r7 != 0) goto L517
        L515:
            if (r23 != 0) goto L51d
        L517:
            if (r2 == 0) goto L523
            boolean r7 = r2.skip
            if (r7 == 0) goto L523
        L51d:
            r8 = r55
            r24 = 1
            goto L1038
        L523:
            java.lang.String r7 = "."
            if (r2 == 0) goto L542
            java.lang.String[] r10 = r2.pointerTypes
            if (r10 == 0) goto L542
            int r8 = r10.length
            if (r8 <= 0) goto L542
            java.lang.String r5 = r1.constName
            if (r5 == 0) goto L533
            goto L53b
        L533:
            r21 = 0
            r5 = r10[r21]
            java.lang.String r5 = removeAnnotations(r5)
        L53b:
            r13.javaName = r5
            java.lang.String r5 = r1.shorten(r5)
            goto L589
        L542:
            if (r2 != 0) goto L589
            if (r27 != 0) goto L589
            java.lang.String r2 = r13.javaName
            int r2 = r2.length()
            if (r2 <= 0) goto L56a
            java.lang.String r2 = r1.javaName
            if (r2 == 0) goto L56a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r8 = r1.javaName
            r2.append(r8)
            r2.append(r7)
            java.lang.String r8 = r13.javaName
            r2.append(r8)
            java.lang.String r2 = r2.toString()
            r13.javaName = r2
        L56a:
            org.bytedeco.javacpp.tools.InfoMap r2 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r8 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r10 = r13.cppName
            java.lang.String r10 = org.bytedeco.javacpp.tools.Templates.strip(r10)
            java.lang.String[] r10 = new java.lang.String[]{r10}
            r8.<init>(r10)
            java.lang.String r10 = r13.javaName
            java.lang.String[] r10 = new java.lang.String[]{r10}
            org.bytedeco.javacpp.tools.Info r8 = r8.pointerTypes(r10)
            r2.put(r8)
            r2 = r8
        L589:
            java.util.Iterator r8 = r28.iterator()
        L58d:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L5f2
            java.lang.Object r10 = r8.next()
            org.bytedeco.javacpp.tools.Type r10 = (org.bytedeco.javacpp.tools.Type) r10
            r25 = r6
            java.util.Map<java.lang.String, java.util.Map<org.bytedeco.javacpp.tools.Type, java.lang.Boolean>> r6 = r0.downcasts
            r26 = r8
            java.lang.String r8 = r10.cppName
            java.lang.Object r6 = r6.get(r8)
            java.util.Map r6 = (java.util.Map) r6
            if (r6 == 0) goto L5e9
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L5b1:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L5e9
            java.lang.Object r8 = r6.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            r30 = r6
            java.lang.String r6 = r13.cppName
            java.lang.Object r31 = r8.getKey()
            r32 = r8
            r8 = r31
            org.bytedeco.javacpp.tools.Type r8 = (org.bytedeco.javacpp.tools.Type) r8
            r31 = r12
            boolean r12 = r10.virtual
            if (r12 != 0) goto L5e0
            java.lang.Object r12 = r32.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L5de
            goto L5e0
        L5de:
            r12 = 0
            goto L5e1
        L5e0:
            r12 = 1
        L5e1:
            r0.addDowncast(r6, r8, r12)
            r6 = r30
            r12 = r31
            goto L5b1
        L5e9:
            r31 = r12
            r6 = r25
            r8 = r26
            r12 = r31
            goto L58d
        L5f2:
            r25 = r6
            r31 = r12
            org.bytedeco.javacpp.tools.Type r6 = new org.bytedeco.javacpp.tools.Type
            java.lang.String r8 = "Pointer"
            r6.<init>(r8)
            java.util.Iterator r10 = r28.iterator()
            r12 = 0
        L602:
            boolean r26 = r10.hasNext()
            if (r26 == 0) goto L688
            java.lang.Object r26 = r10.next()
            r30 = r6
            r6 = r26
            org.bytedeco.javacpp.tools.Type r6 = (org.bytedeco.javacpp.tools.Type) r6
            r26 = r10
            org.bytedeco.javacpp.tools.InfoMap r10 = r0.infoMap
            r32 = r12
            java.lang.String r12 = r6.cppName
            org.bytedeco.javacpp.tools.Info r10 = r10.getFirst(r12)
            java.util.Set<java.lang.String> r12 = r0.polymorphicClasses
            r35 = r3
            java.lang.String r3 = r6.javaName
            boolean r3 = r12.contains(r3)
            r12 = r32 | r3
            if (r3 == 0) goto L66c
            boolean r3 = r6.virtual
            if (r3 == 0) goto L66c
            java.util.Set<java.lang.String> r3 = r0.upcasts
            r32 = r12
            java.lang.String r12 = r6.javaName
            boolean r3 = r3.contains(r12)
            if (r3 != 0) goto L669
            org.bytedeco.javacpp.tools.Logger r3 = r0.logger
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r36 = r9
            java.lang.String r9 = r13.cppName
            r12.append(r9)
            java.lang.String r9 = " virtually inherits from polymorphic class "
            r12.append(r9)
            java.lang.String r9 = r6.cppName
            r12.append(r9)
            java.lang.String r9 = ". Consider adding an upcast Info on "
            r12.append(r9)
            java.lang.String r9 = r6.cppName
            r12.append(r9)
            r12.append(r7)
            java.lang.String r9 = r12.toString()
            r3.warn(r9)
            goto L670
        L669:
            r36 = r9
            goto L670
        L66c:
            r36 = r9
            r32 = r12
        L670:
            if (r10 == 0) goto L682
            boolean r3 = r10.flatten
            if (r3 != 0) goto L677
            goto L682
        L677:
            r10 = r26
            r6 = r30
            r12 = r32
            r3 = r35
            r9 = r36
            goto L602
        L682:
            r26.remove()
            r12 = r32
            goto L690
        L688:
            r35 = r3
            r30 = r6
            r36 = r9
            r32 = r12
        L690:
            boolean r3 = r28.isEmpty()
            if (r3 != 0) goto L6ea
            java.util.Iterator r3 = r28.iterator()
            r9 = r4
        L69b:
            boolean r10 = r3.hasNext()
            if (r10 == 0) goto L6e5
            java.lang.Object r10 = r3.next()
            org.bytedeco.javacpp.tools.Type r10 = (org.bytedeco.javacpp.tools.Type) r10
            r26 = r3
            org.bytedeco.javacpp.tools.InfoMap r3 = r0.infoMap
            r30 = r9
            java.lang.String r9 = r10.cppName
            org.bytedeco.javacpp.tools.Info r3 = r3.getFirst(r9)
            java.lang.String r9 = r10.javaName
            boolean r9 = r9.equals(r8)
            if (r9 != 0) goto L6c2
            if (r3 == 0) goto L6c5
            boolean r3 = r3.skip
            if (r3 != 0) goto L6c2
            goto L6c5
        L6c2:
            r32 = r12
            goto L6de
        L6c5:
            java.lang.StringBuilder r3 = G3.f.c(r30)
            r32 = r12
            r9 = 0
            java.lang.String r12 = r0.upcast(r13, r10, r9)
            r3.append(r12)
            java.lang.String r3 = r3.toString()
            java.lang.String r12 = r10.cppName
            r0.addDowncast(r12, r10, r9)
            r9 = r3
            goto L6e0
        L6de:
            r9 = r30
        L6e0:
            r3 = r26
            r12 = r32
            goto L69b
        L6e5:
            r30 = r9
        L6e7:
            r32 = r12
            goto L6ec
        L6ea:
            r9 = r4
            goto L6e7
        L6ec:
            java.util.Set<java.lang.String> r3 = r0.upcasts
            java.lang.String r10 = r13.javaName
            boolean r3 = r3.contains(r10)
            if (r3 == 0) goto L719
            java.lang.String r3 = "    public "
            java.lang.StringBuilder r3 = A.e.e(r9, r3)
            java.lang.String r9 = r13.javaName
            r3.append(r9)
            r10 = r34
            r3.append(r10)
            java.lang.String r9 = r13.javaName
            java.lang.String r9 = upcastMethodName(r9)
            r3.append(r9)
            java.lang.String r9 = "() { return this; }\n"
            r3.append(r9)
            java.lang.String r9 = r3.toString()
            goto L71b
        L719:
            r10 = r34
        L71b:
            java.util.Set<java.lang.String> r3 = r0.upcasts
            java.lang.String r12 = r6.javaName
            boolean r3 = r3.contains(r12)
            if (r3 == 0) goto L73c
            java.lang.StringBuilder r3 = G3.f.c(r9)
            r9 = 1
            java.lang.String r12 = r0.upcast(r13, r6, r9)
            r3.append(r12)
            java.lang.String r9 = r3.toString()
            java.lang.String r3 = r6.cppName
            r12 = 0
            r0.addDowncast(r3, r6, r12)
            goto L761
        L73c:
            r12 = 0
            java.util.Set<java.lang.String> r3 = r0.polymorphicClasses
            java.lang.String r12 = r6.javaName
            boolean r3 = r3.contains(r12)
            if (r3 == 0) goto L761
            boolean r3 = r6.virtual
            if (r3 == 0) goto L761
            java.lang.StringBuilder r3 = G3.f.c(r9)
            r9 = 0
            java.lang.String r12 = r0.upcast(r13, r6, r9)
            r3.append(r12)
            java.lang.String r3 = r3.toString()
            java.lang.String r12 = r6.cppName
            r0.addDowncast(r12, r6, r9)
            r9 = r3
        L761:
            java.lang.String r3 = r13.javaName
            r15.signature = r3
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            r3.index = r11
            r3 = 46
            int r11 = r5.lastIndexOf(r3)
            r24 = 1
            int r11 = r11 + 1
            java.lang.String r11 = r5.substring(r11)
            java.lang.String r12 = r1.namespace
            if (r12 == 0) goto L787
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r3 = r1.namespace
            java.lang.String r3 = F9.k.c(r12, r3, r14, r5)
            goto L788
        L787:
            r3 = r5
        L788:
            java.lang.String r12 = r13.cppName
            r30 = r16
            r16 = r11
            r11 = r30
            r30 = r9
            r9 = 0
        L793:
            if (r9 >= r11) goto L7d6
            r11 = r18[r9]
            if (r2 == 0) goto L7c8
            r37 = r9
            java.lang.String[] r9 = r2.cppNames
            r21 = 0
            r9 = r9[r21]
            r38 = r14
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r39 = r7
            java.lang.String r7 = r11.value
            r14.append(r7)
            r14.append(r10)
            java.lang.String r7 = r14.toString()
            boolean r7 = r9.startsWith(r7)
            if (r7 == 0) goto L7ce
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r9 = r11.value
            java.lang.String r12 = F9.k.c(r7, r9, r10, r12)
            goto L7da
        L7c8:
            r39 = r7
            r37 = r9
            r38 = r14
        L7ce:
            int r9 = r37 + 1
            r14 = r38
            r7 = r39
            r11 = 5
            goto L793
        L7d6:
            r39 = r7
            r38 = r14
        L7da:
            int r7 = r5.length()
            java.lang.String r9 = " extends "
            java.lang.String r11 = "@Namespace(\""
            java.lang.String r14 = "@Name(\""
            r18 = r7
            java.lang.String r7 = "\") "
            if (r18 <= 0) goto L8c2
            if (r22 != 0) goto L8c2
            org.bytedeco.javacpp.tools.TokenIndexer r10 = r0.tokens
            org.bytedeco.javacpp.tools.Token r10 = r10.get()
            java.lang.Character r16 = java.lang.Character.valueOf(r17)
            r18 = r13
            java.lang.Object[] r13 = new java.lang.Object[]{r16}
            boolean r10 = r10.match(r13)
            if (r10 != 0) goto L80c
            org.bytedeco.javacpp.tools.TokenIndexer r10 = r0.tokens
            r10.next()
            org.bytedeco.javacpp.tools.TokenIndexer r10 = r0.tokens
            r10.next()
        L80c:
            org.bytedeco.javacpp.tools.TokenIndexer r10 = r0.tokens
            r10.next()
            if (r27 == 0) goto L81d
            r15.text = r4
            r13 = r55
            r13.add(r15)
            r24 = 1
            return r24
        L81d:
            r13 = r55
            if (r2 == 0) goto L82d
            java.lang.String r2 = r2.base
            if (r2 == 0) goto L82d
            java.lang.String r4 = r1.constName
            if (r4 == 0) goto L82b
            java.lang.String r2 = r1.constBaseName
        L82b:
            r6.javaName = r2
        L82d:
            boolean r2 = r5.equals(r8)
            if (r2 == 0) goto L836
            r24 = 1
            return r24
        L836:
            boolean r2 = r3.equals(r12)
            if (r2 != 0) goto L863
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r15.text
            r2.append(r3)
            r2.append(r14)
            java.lang.String r3 = r1.javaName
            if (r3 == 0) goto L85c
            java.lang.String r1 = r1.namespace
            if (r1 != 0) goto L852
            goto L85c
        L852:
            int r1 = r1.length()
            int r1 = r1 + 2
            java.lang.String r12 = r12.substring(r1)
        L85c:
            java.lang.String r1 = J3.B.a(r2, r12, r7)
            r15.text = r1
            goto L880
        L863:
            java.lang.String r2 = r1.namespace
            if (r2 == 0) goto L880
            java.lang.String r2 = r1.javaName
            if (r2 != 0) goto L880
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r15.text
            r2.append(r3)
            r2.append(r11)
            java.lang.String r1 = r1.namespace
            java.lang.String r1 = J3.B.a(r2, r1, r7)
            r15.text = r1
        L880:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r15.text
            java.lang.String r3 = "@Opaque public static class "
            G4.A.c(r1, r2, r3, r5, r9)
            java.lang.String r2 = r6.javaName
            java.lang.String r3 = " {\n    /** Empty constructor. Calls {@code super((Pointer)null)}. */\n    public "
            java.lang.String r4 = "() { super((Pointer)null); }\n    /** Pointer cast constructor. Invokes {@link Pointer#Pointer(Pointer)}. */\n    public "
            G4.A.c(r1, r2, r3, r5, r4)
            java.lang.String r2 = "(Pointer p) { super(p); }\n}"
            java.lang.String r1 = J3.B.a(r1, r5, r2)
            r15.text = r1
            r5 = r18
            r15.type = r5
            r5 = 1
            r15.incomplete = r5
            java.lang.String r0 = r0.commentAfter()
            java.lang.StringBuilder r0 = G3.f.c(r0)
            java.lang.String r1 = r15.text
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r15.text = r0
            r0 = r36
            r13.spacing = r0
            r13.add(r15)
            r0 = 0
            r13.spacing = r0
            return r5
        L8c2:
            r5 = r13
            r40 = r36
            r13 = r55
            org.bytedeco.javacpp.tools.TokenIndexer r13 = r0.tokens
            org.bytedeco.javacpp.tools.Token r13 = r13.get()
            java.lang.Character r18 = java.lang.Character.valueOf(r20)
            r22 = r9
            java.lang.Object[] r9 = new java.lang.Object[]{r18}
            boolean r9 = r13.match(r9)
            if (r9 == 0) goto L8e2
            org.bytedeco.javacpp.tools.TokenIndexer r9 = r0.tokens
            r9.next()
        L8e2:
            java.lang.String r9 = r5.cppName
            int r9 = r9.length()
            if (r9 <= 0) goto L8f5
            java.lang.String r9 = r5.cppName
            r13 = r29
            r13.namespace = r9
            r9 = r35
            r13.cppName = r9
            goto L8f9
        L8f5:
            r13 = r29
            r9 = r35
        L8f9:
            r35 = r9
            if (r25 != 0) goto L901
            java.lang.String r9 = r5.javaName
            r13.javaName = r9
        L901:
            if (r2 == 0) goto L920
            boolean r9 = r2.virtualize
            if (r9 == 0) goto L90d
            r9 = 1
            r13.virtualize = r9
        L90a:
            r18 = r5
            goto L90f
        L90d:
            r9 = 1
            goto L90a
        L90f:
            boolean r5 = r2.immutable
            if (r5 == 0) goto L915
            r13.immutable = r9
        L915:
            boolean r5 = r2.beanify
            if (r5 == 0) goto L91b
            r13.beanify = r9
        L91b:
            boolean r5 = r2.upcast
            r13.upcast = r5
            goto L922
        L920:
            r18 = r5
        L922:
            java.lang.String r5 = r6.cppName
            r13.baseType = r5
            org.bytedeco.javacpp.tools.DeclarationList r5 = new org.bytedeco.javacpp.tools.DeclarationList
            r5.<init>()
            int r9 = r31.size()
            r27 = r9
            java.lang.String r9 = "_"
            if (r27 != 0) goto L944
            r0.declarations(r13, r5)
        L938:
            r37 = r3
            r29 = r7
            r31 = r11
            r41 = r12
            r36 = r14
            goto L9ef
        L944:
            java.util.Iterator r27 = r31.iterator()
        L948:
            boolean r29 = r27.hasNext()
            if (r29 == 0) goto L938
            java.lang.Object r29 = r27.next()
            r31 = r11
            r11 = r29
            org.bytedeco.javacpp.tools.Declarator r11 = (org.bytedeco.javacpp.tools.Declarator) r11
            r29 = r7
            org.bytedeco.javacpp.tools.Declarator r7 = r1.variable
            if (r7 == 0) goto L9d4
            int r7 = r7.indices
            r36 = r14
            if (r7 <= 0) goto L999
            int r14 = r11.indices
            if (r14 != 0) goto L999
            r11.indices = r7
            org.bytedeco.javacpp.tools.Type r7 = r11.type
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r37 = r3
            java.lang.String r3 = r11.cppName
            r41 = r12
            r12 = r39
            java.lang.String r3 = J3.B.a(r14, r3, r12)
            r7.cppName = r3
            org.bytedeco.javacpp.tools.Type r3 = r11.type
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r14 = r11.javaName
            java.lang.String r7 = J3.B.a(r7, r14, r9)
            r3.javaName = r7
            org.bytedeco.javacpp.tools.Declarator r3 = r1.variable
            java.lang.String r7 = r3.cppName
            r11.cppName = r7
            java.lang.String r3 = r3.javaName
            r11.javaName = r3
            goto L9dc
        L999:
            r37 = r3
            r41 = r12
            r12 = r39
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            org.bytedeco.javacpp.tools.Declarator r7 = r1.variable
            java.lang.String r7 = r7.cppName
            r3.append(r7)
            r3.append(r12)
            java.lang.String r7 = r11.cppName
            r3.append(r7)
            java.lang.String r3 = r3.toString()
            r11.cppName = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            org.bytedeco.javacpp.tools.Declarator r7 = r1.variable
            java.lang.String r7 = r7.javaName
            r3.append(r7)
            r3.append(r9)
            java.lang.String r7 = r11.javaName
            r3.append(r7)
            java.lang.String r3 = r3.toString()
            r11.javaName = r3
            goto L9dc
        L9d4:
            r37 = r3
            r41 = r12
            r36 = r14
            r12 = r39
        L9dc:
            r13.variable = r11
            r0.declarations(r13, r5)
            r39 = r12
            r7 = r29
            r11 = r31
            r14 = r36
            r3 = r37
            r12 = r41
            goto L948
        L9ef:
            if (r2 == 0) goto L9fb
            boolean r3 = r2.purify
            if (r3 == 0) goto L9fb
            boolean r3 = r13.virtualize
            if (r3 != 0) goto L9fb
            r3 = 1
            goto L9fc
        L9fb:
            r3 = 0
        L9fc:
            java.lang.String r7 = constructorName(r35)
            org.bytedeco.javacpp.tools.InfoMap r11 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r11 = r11.getFirst(r7)
            java.util.Iterator r12 = r5.iterator()
            r45 = r4
            r42 = r32
            r14 = 0
            r27 = 0
            r32 = 0
            r35 = 0
            r39 = 0
            r43 = 1
            r44 = 1
        La1b:
            boolean r46 = r12.hasNext()
            r47 = r3
            java.lang.String r3 = "\n"
            if (r46 == 0) goto Lc4b
            java.lang.Object r46 = r12.next()
            r48 = r5
            r5 = r46
            org.bytedeco.javacpp.tools.Declaration r5 = (org.bytedeco.javacpp.tools.Declaration) r5
            r46 = r7
            org.bytedeco.javacpp.tools.Declarator r7 = r5.declarator
            r49 = r12
            if (r7 == 0) goto La41
            org.bytedeco.javacpp.tools.Type r12 = r7.type
            if (r12 == 0) goto La41
            boolean r12 = r12.virtual
            if (r12 == 0) goto La41
            r12 = 1
            goto La42
        La41:
            r12 = 0
        La42:
            r42 = r42 | r12
            if (r7 == 0) goto Lb59
            org.bytedeco.javacpp.tools.Type r12 = r7.type
            if (r12 == 0) goto Lb59
            boolean r12 = r12.using
            if (r12 == 0) goto Lb59
            java.lang.String r12 = r15.text
            if (r12 == 0) goto Lb59
            java.lang.String r7 = r5.text
            java.lang.String r12 = "private native void allocate();"
            boolean r7 = r7.contains(r12)
            r7 = r27 | r7
            java.lang.String r12 = r5.text
            r27 = r7
            java.lang.String r7 = "private native void allocate(long"
            boolean r7 = r12.contains(r7)
            r7 = r32 | r7
            java.lang.String r12 = r5.text
            r32 = r7
            java.lang.String r7 = "private native void allocate(Pointer"
            boolean r7 = r12.contains(r7)
            r7 = r35 | r7
            java.lang.String r12 = r5.text
            r35 = r7
            java.lang.String r7 = "private native void allocate("
            boolean r7 = r12.contains(r7)
            r12 = 1
            r7 = r7 ^ r12
            r7 = r44 & r7
            org.bytedeco.javacpp.tools.Declarator r12 = r5.declarator
            org.bytedeco.javacpp.tools.Type r12 = r12.type
            java.lang.String r12 = r12.cppName
            r44 = r7
            java.util.List r7 = org.bytedeco.javacpp.tools.Templates.splitNamespace(r12)
            int r50 = r12.length()
            r51 = r14
            r14 = 1
            java.lang.Object r7 = J3.C1366x.b(r14, r7)
            java.lang.String r7 = (java.lang.String) r7
            int r7 = r7.length()
            int r50 = r50 - r7
            int r7 = r50 + (-2)
            r14 = 0
            java.lang.String r7 = r12.substring(r14, r7)
            java.lang.String r12 = r6.cppName
            java.lang.String r12 = org.bytedeco.javacpp.tools.Templates.strip(r12)
            boolean r14 = org.bytedeco.javacpp.tools.Templates.notExists(r7)
            if (r14 == 0) goto Lacb
            int r14 = r12.length()
            r50 = r9
            java.lang.String r9 = r6.cppName
            int r9 = r9.length()
            if (r14 == r9) goto Lacd
            boolean r9 = r7.equals(r12)
            if (r9 == 0) goto Lacd
            java.lang.String r7 = r6.cppName
            goto Lacd
        Lacb:
            r50 = r9
        Lacd:
            org.bytedeco.javacpp.tools.InfoMap r9 = r0.infoMap
            java.util.List r9 = r9.get(r7)
            java.util.Iterator r9 = r9.iterator()
        Lad7:
            boolean r12 = r9.hasNext()
            if (r12 == 0) goto Laef
            java.lang.Object r12 = r9.next()
            org.bytedeco.javacpp.tools.Info r12 = (org.bytedeco.javacpp.tools.Info) r12
            if (r12 == 0) goto Lad7
            java.lang.String[] r12 = r12.pointerTypes
            if (r12 == 0) goto Lad7
            int r14 = r12.length
            if (r14 <= 0) goto Lad7
        Laec:
            r9 = r38
            goto Laf1
        Laef:
            r12 = 0
            goto Laec
        Laf1:
            int r14 = r7.lastIndexOf(r9)
            r38 = r9
            java.lang.StringBuilder r9 = G3.f.c(r45)
            r52 = r12
            java.lang.String r12 = r5.text
            if (r52 == 0) goto Lb20
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r10)
            r21 = 0
            r14 = r52[r21]
            r0 = 46
            int r26 = r14.lastIndexOf(r0)
            r24 = 1
            int r0 = r26 + 1
            java.lang.String r0 = r14.substring(r0)
            r7.append(r0)
            java.lang.String r0 = r7.toString()
            goto Lb39
        Lb20:
            if (r14 < 0) goto Lb35
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r10)
            int r14 = r14 + 2
            java.lang.String r7 = r7.substring(r14)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            goto Lb39
        Lb35:
            java.lang.String r0 = r10.concat(r7)
        Lb39:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r10)
            r14 = r16
            r7.append(r14)
            java.lang.String r7 = r7.toString()
            java.lang.String r0 = r12.replace(r0, r7)
            r9.append(r0)
            r9.append(r3)
            java.lang.String r45 = r9.toString()
            r5.text = r4
            goto Lc29
        Lb59:
            r50 = r9
            r51 = r14
            r14 = r16
            if (r7 == 0) goto Lc25
            org.bytedeco.javacpp.tools.Type r0 = r7.type
            if (r0 == 0) goto Lc25
            boolean r0 = r0.constructor
            if (r0 == 0) goto Lc25
            org.bytedeco.javacpp.tools.Parameters r0 = r7.parameters
            org.bytedeco.javacpp.tools.Declarator[] r0 = r0.declarators
            int r3 = r0.length
            if (r3 <= 0) goto Lb79
            r21 = 0
            r3 = r0[r21]
            org.bytedeco.javacpp.tools.Type r3 = r3.type
            java.lang.String r3 = r3.javaName
            goto Lb7a
        Lb79:
            r3 = 0
        Lb7a:
            int r7 = r0.length
            java.lang.String r9 = "long"
            r12 = 1
            if (r7 != r12) goto Lba4
            java.lang.String r7 = "int"
            boolean r7 = r3.equals(r7)
            if (r7 != 0) goto Lb9e
            boolean r7 = r3.equals(r9)
            if (r7 != 0) goto Lb9e
            java.lang.String r7 = "float"
            boolean r7 = r3.equals(r7)
            if (r7 != 0) goto Lb9e
            java.lang.String r7 = "double"
            boolean r7 = r3.equals(r7)
            if (r7 == 0) goto Lba4
        Lb9e:
            boolean r7 = r5.inaccessible
            if (r7 != 0) goto Lba4
            r7 = 1
            goto Lba5
        Lba4:
            r7 = 0
        Lba5:
            r7 = r39 | r7
            int r12 = r0.length
            if (r12 == 0) goto Lbb9
            int r12 = r0.length
            r16 = r7
            r7 = 1
            if (r12 != r7) goto Lbc1
            java.lang.String r7 = "void"
            boolean r7 = r3.equals(r7)
            if (r7 == 0) goto Lbc1
            goto Lbbb
        Lbb9:
            r16 = r7
        Lbbb:
            boolean r7 = r5.inaccessible
            if (r7 != 0) goto Lbc1
            r7 = 1
            goto Lbc2
        Lbc1:
            r7 = 0
        Lbc2:
            int r12 = r0.length
            r26 = r7
            r7 = 1
            if (r12 != r7) goto Lbd4
            boolean r9 = r3.equals(r9)
            if (r9 == 0) goto Lbd4
            boolean r9 = r5.inaccessible
            if (r9 != 0) goto Lbd4
            r9 = r7
            goto Lbd5
        Lbd4:
            r9 = 0
        Lbd5:
            int r0 = r0.length
            if (r0 != r7) goto Lbe4
            boolean r0 = r3.equals(r8)
            if (r0 == 0) goto Lbe4
            boolean r0 = r5.inaccessible
            if (r0 != 0) goto Lbe4
            r0 = 1
            goto Lbe5
        Lbe4:
            r0 = 0
        Lbe5:
            java.lang.String r3 = r5.text
            java.lang.String r7 = "private native void allocate"
            int r3 = r3.indexOf(r7)
            if (r27 == 0) goto Lbf5
            if (r26 != 0) goto Lbf2
            goto Lbf5
        Lbf2:
            r7 = r45
            goto Lc0d
        Lbf5:
            if (r32 == 0) goto Lbf9
            if (r9 != 0) goto Lbf2
        Lbf9:
            if (r35 == 0) goto Lbfd
            if (r0 != 0) goto Lbf2
        Lbfd:
            if (r3 < 0) goto Lc10
            java.lang.String r7 = r5.text
            java.lang.String r3 = r7.substring(r3)
            r7 = r45
            boolean r3 = r7.contains(r3)
            if (r3 == 0) goto Lc12
        Lc0d:
            r5.text = r4
            goto Lc12
        Lc10:
            r7 = r45
        Lc12:
            r3 = r27 | r26
            r9 = r32 | r9
            r0 = r35 | r0
            r35 = r0
            r27 = r3
            r45 = r7
            r32 = r9
            r39 = r16
            r44 = 0
            goto Lc29
        Lc25:
            r7 = r45
            r45 = r7
        Lc29:
            boolean r0 = r5.abstractMember
            r3 = r47 | r0
            boolean r7 = r5.constMember
            if (r7 == 0) goto Lc35
            if (r0 == 0) goto Lc35
            r0 = 1
            goto Lc36
        Lc35:
            r0 = 0
        Lc36:
            r43 = r43 & r0
            boolean r0 = r5.variable
            r0 = r51 | r0
            r16 = r14
            r7 = r46
            r5 = r48
            r12 = r49
            r9 = r50
            r14 = r0
            r0 = r53
            goto La1b
        Lc4b:
            r48 = r5
            r46 = r7
            r50 = r9
            r51 = r14
            r14 = r16
            r7 = r45
            if (r43 == 0) goto Lc60
            boolean r0 = r13.virtualize
            if (r0 == 0) goto Lc60
            java.lang.String r0 = "@Const public static "
            goto Lc62
        Lc60:
            java.lang.String r0 = "public static "
        Lc62:
            if (r25 != 0) goto Leaf
            r5 = r37
            r12 = r41
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto Lc99
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r8 = r15.text
            r5.append(r8)
            r8 = r36
            r5.append(r8)
            java.lang.String r8 = r1.javaName
            if (r8 == 0) goto Lc90
            java.lang.String r8 = r1.namespace
            if (r8 != 0) goto Lc86
            goto Lc90
        Lc86:
            int r8 = r8.length()
            int r8 = r8 + 2
            java.lang.String r12 = r12.substring(r8)
        Lc90:
            r8 = r29
            java.lang.String r5 = J3.B.a(r5, r12, r8)
            r15.text = r5
            goto Lcba
        Lc99:
            r8 = r29
            java.lang.String r5 = r1.namespace
            if (r5 == 0) goto Lcba
            java.lang.String r5 = r1.javaName
            if (r5 != 0) goto Lcba
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r9 = r15.text
            r5.append(r9)
            r9 = r31
            r5.append(r9)
            java.lang.String r9 = r1.namespace
            java.lang.String r5 = J3.B.a(r5, r9, r8)
            r15.text = r5
        Lcba:
            if (r44 == 0) goto Lcbe
            if (r33 == 0) goto Lccf
        Lcbe:
            if (r51 == 0) goto Lccf
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r8 = r15.text
            java.lang.String r9 = "@NoOffset "
            java.lang.String r5 = J3.B.a(r5, r8, r9)
            r15.text = r5
        Lccf:
            if (r2 == 0) goto Lcdd
            java.lang.String r5 = r2.base
            if (r5 == 0) goto Lcdd
            java.lang.String r8 = r1.constName
            if (r8 == 0) goto Lcdb
            java.lang.String r5 = r1.constBaseName
        Lcdb:
            r6.javaName = r5
        Lcdd:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r5 = r15.text
            java.lang.String r8 = "class "
            G4.A.c(r1, r5, r0, r8, r14)
            r0 = r22
            r1.append(r0)
            java.lang.String r0 = r6.javaName
            java.lang.String r5 = " {\n    static { Loader.load(); }\n"
            java.lang.String r0 = J3.B.a(r1, r0, r5)
            r15.text = r0
            if (r11 == 0) goto Ld0c
            java.lang.String[] r0 = r11.annotations
            if (r0 == 0) goto Ld0c
            int r1 = r0.length
            r8 = r4
            r5 = 0
        Ld01:
            if (r5 >= r1) goto Ld0d
            r9 = r0[r5]
            java.lang.String r8 = J3.C1334e.a(r8, r9, r10)
            int r5 = r5 + 1
            goto Ld01
        Ld0c:
            r8 = r4
        Ld0d:
            if (r44 == 0) goto Ld9a
            if (r2 == 0) goto Ld15
            boolean r0 = r2.purify
            if (r0 != 0) goto Ld9a
        Ld15:
            if (r47 == 0) goto Ld1b
            boolean r0 = r13.virtualize
            if (r0 == 0) goto Ld9a
        Ld1b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "    /** Default native constructor. */\n    "
            r0.<init>(r1)
            java.lang.String r1 = filterJavaAnnotations(r8)
            r0.append(r1)
            java.lang.String r1 = "public "
            r0.append(r1)
            r0.append(r14)
            java.lang.String r1 = "() { super((Pointer)null); allocate(); }\n"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            boolean r1 = r8.isEmpty()
            if (r1 == 0) goto Ld48
            java.lang.String r1 = "    /** Native array allocator. Access with {@link Pointer#position(long)}. */\n    public "
            java.lang.String r4 = "(long size) { super((Pointer)null); allocateArray(size); }\n"
            java.lang.String r0 = I3.C1283d.d(r0, r1, r14, r4)
        Ld48:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "    /** Pointer cast constructor. Invokes {@link Pointer#Pointer(Pointer)}. */\n    public "
            r1.append(r0)
            r1.append(r14)
            java.lang.String r0 = "(Pointer p) { super(p); }\n    "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = "private native void allocate();\n"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            boolean r1 = r8.isEmpty()
            if (r1 == 0) goto Ld97
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "    private native void allocateArray(long size);\n    @Override public "
            r1.append(r0)
            r1.append(r14)
            java.lang.String r0 = " position(long position) {\n        return ("
            r1.append(r0)
            r1.append(r14)
            java.lang.String r0 = ")super.position(position);\n    }\n    @Override public "
            java.lang.String r4 = " getPointer(long i) {\n        return new "
            G4.A.c(r1, r0, r14, r4, r14)
            java.lang.String r0 = "((Pointer)this).offsetAddress(i);\n    }\n"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
        Ld97:
            r1 = r53
            goto Ldf4
        Ld9a:
            if (r2 == 0) goto Lda0
            boolean r0 = r2.purify
            if (r0 != 0) goto Ldaa
        Lda0:
            if (r47 == 0) goto Lda6
            boolean r0 = r13.virtualize
            if (r0 == 0) goto Ldaa
        Lda6:
            java.lang.String r4 = A.b.e(r4, r7)
        Ldaa:
            if (r35 != 0) goto Ldb5
            java.lang.String r0 = "    /** Pointer cast constructor. Invokes {@link Pointer#Pointer(Pointer)}. */\n    public "
            java.lang.String r1 = "(Pointer p) { super(p); }\n"
            java.lang.String r0 = I3.C1283d.d(r4, r0, r14, r1)
            goto Ldb6
        Ldb5:
            r0 = r4
        Ldb6:
            if (r27 == 0) goto Ld97
            if (r2 == 0) goto Ldbe
            boolean r1 = r2.purify
            if (r1 != 0) goto Ld97
        Ldbe:
            if (r47 == 0) goto Ldc4
            boolean r1 = r13.virtualize
            if (r1 == 0) goto Ld97
        Ldc4:
            if (r39 != 0) goto Ld97
            boolean r1 = r8.isEmpty()
            if (r1 == 0) goto Ld97
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "    /** Native array allocator. Access with {@link Pointer#position(long)}. */\n    public "
            r1.append(r0)
            r1.append(r14)
            java.lang.String r0 = "(long size) { super((Pointer)null); allocateArray(size); }\n    private native void allocateArray(long size);\n    @Override public "
            r1.append(r0)
            r1.append(r14)
            java.lang.String r0 = " position(long position) {\n        return ("
            java.lang.String r4 = ")super.position(position);\n    }\n    @Override public "
            G4.A.c(r1, r0, r14, r4, r14)
            java.lang.String r0 = " getPointer(long i) {\n        return new "
            java.lang.String r4 = "((Pointer)this).offsetAddress(i);\n    }\n"
            java.lang.String r0 = F9.k.c(r1, r0, r14, r4)
            goto Ld97
        Ldf4:
            java.util.Map<java.lang.String, java.util.Map<org.bytedeco.javacpp.tools.Type, java.lang.Boolean>> r4 = r1.downcasts
            java.lang.String r5 = r6.cppName
            java.lang.Object r4 = r4.get(r5)
            java.util.Map r4 = (java.util.Map) r4
            if (r4 == 0) goto Le7a
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        Le08:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Le7a
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.util.Iterator r8 = r48.iterator()
        Le18:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto Le47
            java.lang.Object r9 = r8.next()
            org.bytedeco.javacpp.tools.Declaration r9 = (org.bytedeco.javacpp.tools.Declaration) r9
            r10 = r50
            java.lang.StringBuilder r12 = A.e.e(r14, r10)
            java.lang.Object r13 = r5.getKey()
            org.bytedeco.javacpp.tools.Type r13 = (org.bytedeco.javacpp.tools.Type) r13
            java.lang.String r13 = r13.javaName
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            java.lang.String r9 = r9.signature
            boolean r9 = r12.equals(r9)
            if (r9 == 0) goto Le44
            r13 = r18
            goto Le75
        Le44:
            r50 = r10
            goto Le18
        Le47:
            r10 = r50
            java.lang.StringBuilder r0 = G3.f.c(r0)
            java.lang.Object r8 = r5.getKey()
            org.bytedeco.javacpp.tools.Type r8 = (org.bytedeco.javacpp.tools.Type) r8
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto Le68
            boolean r5 = r6.virtual
            if (r5 == 0) goto Le64
            goto Le68
        Le64:
            r5 = 0
        Le65:
            r13 = r18
            goto Le6a
        Le68:
            r5 = 1
            goto Le65
        Le6a:
            java.lang.String r5 = r1.downcast(r13, r8, r5)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
        Le75:
            r50 = r10
            r18 = r13
            goto Le08
        Le7a:
            r13 = r18
            if (r2 == 0) goto Le88
            boolean r4 = r2.skipDefaults
            if (r4 != 0) goto Le83
            goto Le88
        Le83:
            r8 = r55
            r0 = r40
            goto Le96
        Le88:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r15.text
            java.lang.String r0 = J3.B.a(r4, r5, r0)
            r15.text = r0
            goto Le83
        Le96:
            r8.spacing = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = r15.text
            r9 = r30
            java.lang.String r0 = F9.k.c(r0, r4, r9, r3)
            java.lang.String r0 = r8.rescan(r0)
            r15.text = r0
            r0 = 0
            r8.spacing = r0
            goto Leb5
        Leaf:
            r1 = r53
            r8 = r55
            r13 = r18
        Leb5:
            java.util.Iterator r0 = r28.iterator()
        Leb9:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto Lf31
            java.lang.Object r3 = r0.next()
            org.bytedeco.javacpp.tools.Type r3 = (org.bytedeco.javacpp.tools.Type) r3
            org.bytedeco.javacpp.tools.InfoMap r4 = r1.infoMap
            java.lang.String r5 = r3.cppName
            org.bytedeco.javacpp.tools.Info r4 = r4.getFirst(r5)
            if (r4 == 0) goto Lf28
            boolean r5 = r4.flatten
            if (r5 == 0) goto Lf28
            java.lang.String r4 = r4.javaText
            if (r4 == 0) goto Lf28
            r5 = r20
            int r6 = r4.indexOf(r5)
            r9 = r6
            r10 = r19
            r6 = 0
        Lee1:
            if (r6 >= r10) goto Lef8
            char r12 = r4.charAt(r9)
            r14 = 10
            if (r12 != r14) goto Leee
            int r6 = r6 + 1
            goto Lef5
        Leee:
            boolean r12 = java.lang.Character.isWhitespace(r12)
            if (r12 != 0) goto Lef5
            r6 = 0
        Lef5:
            int r9 = r9 + 1
            goto Lee1
        Lef8:
            r14 = 10
            r6 = 125(0x7d, float:1.75E-43)
            int r6 = r4.lastIndexOf(r6)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r5 = r15.text
            r12.append(r5)
            java.lang.String r4 = r4.substring(r9, r6)
            java.lang.String r3 = r3.javaName
            java.lang.String r5 = r13.javaName
            java.lang.String r3 = r4.replace(r3, r5)
            r12.append(r3)
            java.lang.String r3 = r12.toString()
            r15.text = r3
            boolean r3 = r2.define
            r24 = 1
            r3 = r3 ^ 1
            r15.custom = r3
            goto Lf2c
        Lf28:
            r10 = r19
            r14 = 10
        Lf2c:
            r19 = r10
            r20 = 123(0x7b, float:1.72E-43)
            goto Leb9
        Lf31:
            if (r42 == 0) goto Lf3a
            java.util.Set<java.lang.String> r0 = r1.polymorphicClasses
            java.lang.String r3 = r13.javaName
            r0.add(r3)
        Lf3a:
            java.util.Iterator r0 = r48.iterator()
        Lf3e:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto Lfa0
            java.lang.Object r3 = r0.next()
            org.bytedeco.javacpp.tools.Declaration r3 = (org.bytedeco.javacpp.tools.Declaration) r3
            boolean r4 = r3.inaccessible
            if (r4 == 0) goto Lf58
            org.bytedeco.javacpp.tools.Declarator r4 = r3.declarator
            if (r4 == 0) goto Lf81
            org.bytedeco.javacpp.tools.Type r4 = r4.type
            boolean r4 = r4.friend
            if (r4 == 0) goto Lf81
        Lf58:
            org.bytedeco.javacpp.tools.Declarator r4 = r3.declarator
            if (r4 == 0) goto Lf6c
            org.bytedeco.javacpp.tools.Type r4 = r4.type
            if (r4 == 0) goto Lf6c
            boolean r4 = r4.constructor
            if (r4 == 0) goto Lf6c
            if (r47 == 0) goto Lf6c
            if (r2 == 0) goto Lf81
            boolean r4 = r2.virtualize
            if (r4 == 0) goto Lf81
        Lf6c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r15.text
            r4.append(r5)
            java.lang.String r5 = r3.text
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r15.text = r4
        Lf81:
            boolean r4 = r3.inaccessible
            if (r4 != 0) goto Lf3e
            org.bytedeco.javacpp.tools.Declarator r4 = r3.declarator
            if (r4 == 0) goto Lf3e
            org.bytedeco.javacpp.tools.Type r4 = r4.type
            if (r4 == 0) goto Lf3e
            boolean r4 = r4.constructor
            if (r4 == 0) goto Lf3e
            java.lang.StringBuilder r4 = G3.f.c(r7)
            java.lang.String r3 = r3.text
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r7 = r3
            goto Lf3e
        Lfa0:
            if (r11 != 0) goto Lfb0
            org.bytedeco.javacpp.tools.InfoMap r0 = r1.infoMap
            org.bytedeco.javacpp.tools.Info r11 = new org.bytedeco.javacpp.tools.Info
            java.lang.String[] r3 = new java.lang.String[]{r46}
            r11.<init>(r3)
            r0.put(r11)
        Lfb0:
            java.lang.String r0 = r11.javaText
            if (r0 != 0) goto Lfbd
            int r0 = r7.length()
            if (r0 <= 0) goto Lfbd
            r11.javaText(r7)
        Lfbd:
            if (r25 != 0) goto Lfd9
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = r15.text
            r0.append(r3)
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r1.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.get()
            java.lang.String r3 = r3.spacing
            r4 = 125(0x7d, float:1.75E-43)
            java.lang.String r0 = H.C1151a.f(r0, r3, r4)
            r15.text = r0
        Lfd9:
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r1.tokens
            org.bytedeco.javacpp.tools.Token r0 = r0.next()
            org.bytedeco.javacpp.tools.Token r3 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r3 = r0.match(r3)
            if (r3 != 0) goto L100e
            java.lang.Character r3 = java.lang.Character.valueOf(r17)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r3 = r0.match(r3)
            if (r3 == 0) goto Lfd9
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r15.text
            r3.append(r4)
            java.lang.String r0 = r0.spacing
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r15.text = r0
        L100e:
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r1.tokens
            r0.next()
            r15.type = r13
            if (r2 == 0) goto L1028
            java.lang.String r0 = r2.javaText
            if (r0 == 0) goto L1028
            r15.text = r0
            r15.signature = r0
            boolean r0 = r2.define
            r24 = 1
            r0 = r0 ^ 1
            r15.custom = r0
            goto L1032
        L1028:
            if (r2 == 0) goto L1032
            boolean r0 = r2.flatten
            if (r0 == 0) goto L1032
            java.lang.String r0 = r15.text
            r2.javaText = r0
        L1032:
            r8.add(r15)
            r24 = 1
            return r24
        L1038:
            r15.text = r4
            r8.add(r15)
            return r24
        L103e:
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r1.tokens
            r0.index = r3
            r21 = 0
            return r21
    }

    public boolean macro(org.bytedeco.javacpp.tools.Context r50, org.bytedeco.javacpp.tools.DeclarationList r51) throws org.bytedeco.javacpp.tools.ParserException {
            r49 = this;
            r0 = r49
            r1 = r51
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            int r3 = r2.index
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            r4 = 35
            java.lang.Character r4 = java.lang.Character.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            boolean r2 = r2.match(r4)
            r4 = 0
            if (r2 != 0) goto L1e
            return r4
        L1e:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r5 = 1
            r2.raw = r5
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            java.lang.String r2 = r2.spacing
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            org.bytedeco.javacpp.tools.Token r6 = r6.next()
            java.lang.String r7 = r6.spacing
            r8 = 10
            int r7 = r7.indexOf(r8)
            if (r7 < 0) goto L50
            if (r1 == 0) goto L4b
            org.bytedeco.javacpp.tools.Declaration r3 = new org.bytedeco.javacpp.tools.Declaration
            r3.<init>()
            java.lang.String r6 = "// #"
            java.lang.String r2 = A.c.d(r2, r6)
            r3.text = r2
            r1.add(r3)
        L4b:
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r0.tokens
            r0.raw = r4
            return r5
        L50:
            org.bytedeco.javacpp.tools.TokenIndexer r7 = r0.tokens
            r7.next()
            org.bytedeco.javacpp.tools.TokenIndexer r7 = r0.tokens
            int r9 = r7.index
            org.bytedeco.javacpp.tools.Token r7 = r7.get()
        L5d:
            org.bytedeco.javacpp.tools.Token r10 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            boolean r10 = r7.match(r10)
            if (r10 != 0) goto L79
            java.lang.String r7 = r7.spacing
            int r7 = r7.indexOf(r8)
            if (r7 < 0) goto L72
            goto L79
        L72:
            org.bytedeco.javacpp.tools.TokenIndexer r7 = r0.tokens
            org.bytedeco.javacpp.tools.Token r7 = r7.next()
            goto L5d
        L79:
            if (r50 != 0) goto L80
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r0.tokens
            r0.raw = r4
            return r5
        L80:
            org.bytedeco.javacpp.tools.TokenIndexer r7 = r0.tokens
            int r7 = r7.index
        L84:
            org.bytedeco.javacpp.tools.TokenIndexer r10 = r0.tokens
            r11 = -1
            org.bytedeco.javacpp.tools.Token r10 = r10.get(r11)
            r12 = 4
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            boolean r10 = r10.match(r12)
            if (r10 == 0) goto La2
            org.bytedeco.javacpp.tools.TokenIndexer r10 = r0.tokens
            int r11 = r10.index
            int r11 = r11 - r5
            r10.index = r11
            goto L84
        La2:
            org.bytedeco.javacpp.tools.TokenIndexer r10 = r0.tokens
            int r10 = r10.index
            org.bytedeco.javacpp.tools.Declaration r12 = new org.bytedeco.javacpp.tools.Declaration
            r12.<init>()
            org.bytedeco.javacpp.tools.Token r13 = org.bytedeco.javacpp.tools.Token.DEFINE
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            boolean r13 = r6.match(r13)
            java.lang.String r15 = "\n"
            if (r13 == 0) goto L698
            if (r9 >= r7) goto L698
            org.bytedeco.javacpp.tools.TokenIndexer r13 = r0.tokens
            r13.index = r9
            org.bytedeco.javacpp.tools.Token r13 = r13.get()
            java.lang.String r13 = r13.value
            org.bytedeco.javacpp.tools.TokenIndexer r11 = r0.tokens
            org.bytedeco.javacpp.tools.Token r11 = r11.next()
            r16 = 0
            java.lang.String r14 = r11.spacing
            int r14 = r14.length()
            r17 = 40
            if (r14 != 0) goto Le7
            java.lang.Character r14 = java.lang.Character.valueOf(r17)
            java.lang.Object[] r14 = new java.lang.Object[]{r14}
            boolean r11 = r11.match(r14)
            if (r11 == 0) goto Le7
            r11 = r5
            goto Le8
        Le7:
            r11 = r4
        Le8:
            org.bytedeco.javacpp.tools.InfoMap r14 = r0.infoMap
            java.util.List r14 = r14.get(r13)
            int r18 = r14.size()
            if (r18 <= 0) goto Lfa
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>(r14)
            goto L102
        Lfa:
            org.bytedeco.javacpp.tools.Info[] r8 = new org.bytedeco.javacpp.tools.Info[]{r16}
            java.util.List r8 = java.util.Arrays.asList(r8)
        L102:
            java.util.Iterator r8 = r8.iterator()
        L106:
            boolean r14 = r8.hasNext()
            if (r14 == 0) goto L11a
            java.lang.Object r14 = r8.next()
            org.bytedeco.javacpp.tools.Info r14 = (org.bytedeco.javacpp.tools.Info) r14
            r19 = r4
            if (r14 == 0) goto L125
            boolean r4 = r14.skip
            if (r4 == 0) goto L125
        L11a:
            r36 = r2
            r38 = r6
            r37 = r9
            r1 = r10
            r35 = r15
            goto L693
        L125:
            java.lang.String r4 = ""
            if (r14 != 0) goto L12f
            if (r11 != 0) goto L13c
            int r5 = r9 + 1
            if (r5 == r7) goto L13c
        L12f:
            if (r14 == 0) goto L193
            java.lang.String r5 = r14.cppText
            if (r5 != 0) goto L193
            java.lang.String[] r5 = r14.cppTypes
            if (r5 == 0) goto L193
            int r5 = r5.length
            if (r5 != 0) goto L193
        L13c:
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            java.lang.String[] r8 = new java.lang.String[]{r13}
            r5.<init>(r8)
            org.bytedeco.javacpp.tools.Info r4 = r5.cppText(r4)
            org.bytedeco.javacpp.tools.TokenIndexer r5 = r0.tokens
            r5.index = r3
            org.bytedeco.javacpp.tools.Token r3 = r5.get()
        L151:
            org.bytedeco.javacpp.tools.TokenIndexer r5 = r0.tokens
            int r5 = r5.index
            if (r5 >= r7) goto L18d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r8 = r4.cppText
            r5.append(r8)
            java.lang.Object[] r8 = new java.lang.Object[]{r15}
            boolean r8 = r3.match(r8)
            if (r8 == 0) goto L16c
            goto L17d
        L16c:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r11 = r3.spacing
            r8.append(r11)
            r8.append(r3)
            java.lang.String r3 = r8.toString()
        L17d:
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r4.cppText = r3
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.next()
            goto L151
        L18d:
            org.bytedeco.javacpp.tools.InfoMap r3 = r0.infoMap
            r3.put(r4)
            goto L11a
        L193:
            java.lang.String r5 = ";\n"
            r21 = r3
            java.lang.String r3 = "\") "
            r22 = r4
            java.lang.String r4 = "@Name(\""
            r23 = 5
            r24 = r7
            java.lang.String r7 = " "
            if (r14 == 0) goto L33a
            r25 = r8
            java.lang.String r8 = r14.cppText
            if (r8 != 0) goto L32f
            java.lang.String[] r8 = r14.cppTypes
            if (r8 == 0) goto L32f
            int r8 = r8.length
            r26 = r11
            r11 = r26 ^ 1
            if (r8 <= r11) goto L324
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r11 = -1
        L1bc:
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r11 >= r1) goto L316
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            r30 = r11
            int r11 = r9 + 2
            r1.index = r11
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            java.lang.String r11 = "("
            r36 = r2
            r35 = r15
            r15 = 1
        L1d4:
            java.lang.String r2 = ", "
            r37 = r9
            java.lang.String r9 = "arg"
            r38 = r6
            if (r26 == 0) goto L23c
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            int r6 = r6.index
            if (r6 >= r10) goto L23c
            java.lang.String[] r6 = r14.cppTypes
            int r6 = r6.length
            if (r15 >= r6) goto L23c
            java.lang.Integer r6 = java.lang.Integer.valueOf(r23)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            boolean r6 = r1.match(r6)
            if (r6 == 0) goto L21c
            java.lang.String[] r6 = r14.cppTypes
            r6 = r6[r15]
            java.lang.String r1 = r1.value
            r39 = r10
            java.lang.String r10 = "..."
            boolean r10 = r1.equals(r10)
            if (r10 == 0) goto L20b
            java.lang.String r1 = F9.c.a(r15, r9)
        L20b:
            java.lang.String r1 = I3.C1283d.d(r11, r6, r7, r1)
            int r15 = r15 + 1
            java.lang.String[] r6 = r14.cppTypes
            int r6 = r6.length
            if (r15 >= r6) goto L21a
            java.lang.String r1 = A.c.d(r1, r2)
        L21a:
            r11 = r1
            goto L22f
        L21c:
            r39 = r10
            r6 = 41
            java.lang.Character r6 = java.lang.Character.valueOf(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            boolean r1 = r1.match(r6)
            if (r1 == 0) goto L22f
            goto L23e
        L22f:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.next()
            r9 = r37
            r6 = r38
            r10 = r39
            goto L1d4
        L23c:
            r39 = r10
        L23e:
            java.lang.String[] r1 = r14.cppTypes
            int r6 = r1.length
            if (r15 >= r6) goto L25a
            r1 = r1[r15]
            java.lang.String r6 = F9.c.a(r15, r9)
            java.lang.String r1 = I3.C1283d.d(r11, r1, r7, r6)
            int r15 = r15 + 1
            java.lang.String[] r6 = r14.cppTypes
            int r6 = r6.length
            if (r15 >= r6) goto L258
            java.lang.String r1 = A.c.d(r1, r2)
        L258:
            r11 = r1
            goto L23e
        L25a:
            java.lang.String r1 = ")"
            java.lang.String r1 = A.c.d(r11, r1)
            org.bytedeco.javacpp.tools.Parser r2 = new org.bytedeco.javacpp.tools.Parser
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String[] r9 = r14.cppTypes
            r9 = r9[r19]
            java.lang.String r1 = I3.C1283d.e(r6, r9, r7, r13, r1)
            r2.<init>(r0, r1)
            r33 = 0
            r34 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r28 = r50
            r27 = r2
            org.bytedeco.javacpp.tools.Declarator r1 = r27.declarator(r28, r29, r30, r31, r32, r33, r34)
            r2 = r19
        L286:
            java.lang.String[] r6 = r14.cppNames
            int r9 = r6.length
            if (r2 >= r9) goto L2b6
            r6 = r6[r2]
            boolean r6 = r13.equals(r6)
            if (r6 == 0) goto L2b3
            java.lang.String[] r6 = r14.javaNames
            if (r6 == 0) goto L2b3
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r4)
            java.lang.String[] r9 = r14.cppNames
            r9 = r9[r19]
            r6.append(r9)
            r6.append(r3)
            java.lang.String[] r9 = r14.javaNames
            r2 = r9[r2]
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            r13 = r2
            goto L2b6
        L2b3:
            int r2 = r2 + 1
            goto L286
        L2b6:
            java.util.Iterator r2 = r8.iterator()
            r6 = r19
        L2bc:
            boolean r9 = r2.hasNext()
            if (r9 == 0) goto L2d2
            java.lang.Object r9 = r2.next()
            org.bytedeco.javacpp.tools.Declarator r9 = (org.bytedeco.javacpp.tools.Declarator) r9
            java.lang.String r10 = r1.signature
            java.lang.String r9 = r9.signature
            boolean r9 = r10.equals(r9)
            r6 = r6 | r9
            goto L2bc
        L2d2:
            if (r6 != 0) goto L300
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r6 = r12.text
            r2.append(r6)
            java.lang.String r6 = "public static native "
            r2.append(r6)
            org.bytedeco.javacpp.tools.Type r6 = r1.type
            java.lang.String r6 = r6.annotations
            r2.append(r6)
            org.bytedeco.javacpp.tools.Type r6 = r1.type
            java.lang.String r6 = r6.javaName
            T1.a.a(r2, r6, r7, r13)
            org.bytedeco.javacpp.tools.Parameters r6 = r1.parameters
            java.lang.String r6 = r6.list
            java.lang.String r2 = J3.B.a(r2, r6, r5)
            r12.text = r2
            java.lang.String r2 = r1.signature
            r12.signature = r2
            goto L305
        L300:
            if (r6 == 0) goto L305
            if (r30 <= 0) goto L305
            goto L320
        L305:
            r8.add(r1)
            int r11 = r30 + 1
            r15 = r35
            r2 = r36
            r9 = r37
            r6 = r38
            r10 = r39
            goto L1bc
        L316:
            r36 = r2
            r38 = r6
            r37 = r9
            r39 = r10
            r35 = r15
        L320:
            r1 = r39
            goto L669
        L324:
            r36 = r2
            r38 = r6
            r37 = r9
            r39 = r10
        L32c:
            r35 = r15
            goto L341
        L32f:
            r36 = r2
            r38 = r6
        L333:
            r37 = r9
            r39 = r10
            r26 = r11
            goto L32c
        L33a:
            r36 = r2
            r38 = r6
            r25 = r8
            goto L333
        L341:
            int r9 = r37 + 1
            r1 = r39
            if (r1 <= r9) goto L669
            if (r14 == 0) goto L355
            java.lang.String r2 = r14.cppText
            if (r2 != 0) goto L669
            java.lang.String[] r2 = r14.cppTypes
            if (r2 == 0) goto L355
            int r2 = r2.length
            r6 = 1
            if (r2 != r6) goto L669
        L355:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r2.index = r9
            org.bytedeco.javacpp.tools.Token r2 = new org.bytedeco.javacpp.tools.Token
            r2.<init>()
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            org.bytedeco.javacpp.tools.Token r6 = r6.get()
            r8 = r6
            r6 = r2
            r2 = r8
            r8 = 1
        L368:
            org.bytedeco.javacpp.tools.TokenIndexer r10 = r0.tokens
            int r10 = r10.index
            java.lang.String r11 = "long"
            java.lang.String r15 = "long long"
            r27 = r8
            java.lang.String r8 = "String"
            r28 = r11
            java.lang.String r11 = "L"
            java.lang.String r29 = "double"
            r30 = r15
            java.lang.String r15 = "int"
            if (r10 >= r1) goto L439
            r10 = 3
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            boolean r10 = r2.match(r10)
            if (r10 == 0) goto L396
            java.lang.String r2 = "const char*"
            java.lang.String r6 = " + "
            r10 = r8
            goto L43d
        L396:
            r10 = 2
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            boolean r10 = r2.match(r10)
            if (r10 == 0) goto L3ac
            r6 = r22
            r2 = r29
            r10 = r2
            goto L43d
        L3ac:
            r20 = 1
            java.lang.Integer r10 = java.lang.Integer.valueOf(r20)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            boolean r10 = r2.match(r10)
            if (r10 == 0) goto L3cc
            java.lang.String r10 = r2.value
            boolean r10 = r10.endsWith(r11)
            if (r10 == 0) goto L3cc
            r6 = r22
            r10 = r28
            r2 = r30
            goto L43d
        L3cc:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r23)
            r10 = 62
            java.lang.Character r10 = java.lang.Character.valueOf(r10)
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r10}
            boolean r6 = r6.match(r8)
            if (r6 == 0) goto L3f2
            java.lang.Integer r6 = java.lang.Integer.valueOf(r23)
            java.lang.Character r8 = java.lang.Character.valueOf(r17)
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r8}
            boolean r6 = r2.match(r6)
            if (r6 != 0) goto L408
        L3f2:
            r6 = 123(0x7b, float:1.72E-43)
            java.lang.Character r6 = java.lang.Character.valueOf(r6)
            r8 = 125(0x7d, float:1.75E-43)
            java.lang.Character r8 = java.lang.Character.valueOf(r8)
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r8}
            boolean r6 = r2.match(r6)
            if (r6 == 0) goto L40b
        L408:
            r8 = r19
            goto L42c
        L40b:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r23)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            boolean r6 = r2.match(r6)
            if (r6 == 0) goto L42a
            org.bytedeco.javacpp.tools.InfoMap r6 = r0.infoMap
            java.lang.String r8 = r2.value
            org.bytedeco.javacpp.tools.Info r6 = r6.getFirst(r8)
            if (r14 != 0) goto L42a
            if (r6 == 0) goto L42a
            java.lang.String[] r8 = r6.cppTypes
            if (r8 == 0) goto L42a
            r14 = r6
        L42a:
            r8 = r27
        L42c:
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            org.bytedeco.javacpp.tools.Token r6 = r6.next()
            r48 = r6
            r6 = r2
            r2 = r48
            goto L368
        L439:
            r2 = r15
            r10 = r2
            r6 = r22
        L43d:
            r23 = r2
            if (r14 == 0) goto L4d4
            java.lang.String[] r2 = r14.cppTypes
            r31 = r6
            if (r2 == 0) goto L493
            int r6 = r2.length
            if (r6 <= 0) goto L493
            org.bytedeco.javacpp.tools.Parser r6 = new org.bytedeco.javacpp.tools.Parser
            r2 = r2[r19]
            r6.<init>(r0, r2)
            r46 = 0
            r47 = 1
            r42 = 0
            r43 = -1
            r44 = 0
            r45 = 0
            r41 = r50
            r40 = r6
            org.bytedeco.javacpp.tools.Declarator r2 = r40.declarator(r41, r42, r43, r44, r45, r46, r47)
            org.bytedeco.javacpp.tools.Type r6 = r2.type
            java.lang.String r6 = r6.javaName
            boolean r6 = r6.equals(r15)
            if (r6 != 0) goto L493
            org.bytedeco.javacpp.tools.Type r6 = r2.type
            java.lang.String r6 = r6.cppName
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r23 = r6
            org.bytedeco.javacpp.tools.Type r6 = r2.type
            java.lang.String r6 = r6.annotations
            r10.append(r6)
            java.lang.String[] r6 = r14.pointerTypes
            if (r6 == 0) goto L488
            r2 = r6[r19]
            goto L48c
        L488:
            org.bytedeco.javacpp.tools.Type r2 = r2.type
            java.lang.String r2 = r2.javaName
        L48c:
            r10.append(r2)
            java.lang.String r10 = r10.toString()
        L493:
            r2 = r23
            r23 = r2
            r6 = r19
        L499:
            java.lang.String[] r2 = r14.cppNames
            r27 = r10
            int r10 = r2.length
            if (r6 >= r10) goto L4cc
            r2 = r2[r6]
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L4c7
            java.lang.String[] r2 = r14.javaNames
            if (r2 == 0) goto L4c7
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r4)
            java.lang.String[] r4 = r14.cppNames
            r4 = r4[r19]
            r2.append(r4)
            r2.append(r3)
            java.lang.String[] r3 = r14.javaNames
            r3 = r3[r6]
            r2.append(r3)
            java.lang.String r13 = r2.toString()
            goto L4cc
        L4c7:
            int r6 = r6 + 1
            r10 = r27
            goto L499
        L4cc:
            boolean r2 = r14.translate
            r3 = r2
            r10 = r27
            r2 = r23
            goto L4d8
        L4d4:
            r31 = r6
            r3 = r27
        L4d8:
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            r4.index = r9
            if (r3 == 0) goto L5d3
            org.bytedeco.javacpp.tools.Token r4 = r4.get()
            r6 = r22
        L4e4:
            org.bytedeco.javacpp.tools.TokenIndexer r9 = r0.tokens
            int r9 = r9.index
            if (r9 >= r1) goto L53d
            java.lang.StringBuilder r6 = G3.f.c(r6)
            java.lang.String r9 = r4.spacing
            r6.append(r9)
            java.lang.String r6 = r6.toString()
            boolean r9 = r10.equals(r8)
            if (r9 == 0) goto L508
            java.lang.Object[] r9 = new java.lang.Object[]{r11}
            boolean r9 = r4.match(r9)
            if (r9 == 0) goto L508
            goto L536
        L508:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r6)
            r9.append(r4)
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            int r6 = r6.index
            r20 = 1
            int r6 = r6 + 1
            if (r6 >= r1) goto L52c
            java.lang.String r4 = r4.value
            java.lang.String r4 = r4.trim()
            int r4 = r4.length()
            if (r4 <= 0) goto L52c
            r4 = r31
            goto L52e
        L52c:
            r4 = r22
        L52e:
            r9.append(r4)
            java.lang.String r4 = r9.toString()
            r6 = r4
        L536:
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.next()
            goto L4e4
        L53d:
            java.lang.String r4 = r0.translate(r6)
            boolean r6 = r10.equals(r15)
            if (r6 == 0) goto L5d0
            java.lang.String r6 = "(String)"
            boolean r6 = r4.contains(r6)
            if (r6 == 0) goto L554
            java.lang.String r15 = "const char*"
            r11 = r8
            goto L60a
        L554:
            java.lang.String r6 = "(float)"
            boolean r6 = r4.contains(r6)
            if (r6 != 0) goto L5cc
            java.lang.String r6 = "(double)"
            boolean r6 = r4.contains(r6)
            if (r6 == 0) goto L565
            goto L5cc
        L565:
            java.lang.String r6 = "(long)"
            boolean r6 = r4.contains(r6)
            if (r6 == 0) goto L573
        L56d:
            r11 = r28
            r15 = r30
            goto L60a
        L573:
            java.lang.String r6 = r4.trim()     // Catch: java.lang.NumberFormatException -> L5d0
            long r8 = java.lang.Long.parseLong(r6)     // Catch: java.lang.NumberFormatException -> L5d0
            r22 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r15 = (r8 > r22 ? 1 : (r8 == r22 ? 0 : -1))
            if (r15 <= 0) goto L5b3
            r22 = 32
            long r22 = r8 >>> r22
            r31 = 0
            int r22 = (r22 > r31 ? 1 : (r22 == r31 ? 0 : -1))
            if (r22 != 0) goto L5b3
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L5d0
            r8.<init>()     // Catch: java.lang.NumberFormatException -> L5d0
            int r9 = r4.length()     // Catch: java.lang.NumberFormatException -> L5d0
            int r15 = r6.length()     // Catch: java.lang.NumberFormatException -> L5d0
            int r9 = r9 - r15
            r15 = r19
            java.lang.String r9 = r4.substring(r15, r9)     // Catch: java.lang.NumberFormatException -> L5d0
            r8.append(r9)     // Catch: java.lang.NumberFormatException -> L5d0
            java.lang.String r9 = "(int)"
            r8.append(r9)     // Catch: java.lang.NumberFormatException -> L5d0
            r8.append(r6)     // Catch: java.lang.NumberFormatException -> L5d0
            r8.append(r11)     // Catch: java.lang.NumberFormatException -> L5d0
            java.lang.String r4 = r8.toString()     // Catch: java.lang.NumberFormatException -> L5d0
            goto L5d0
        L5b3:
            if (r15 > 0) goto L5bc
            r22 = -2147483648(0xffffffff80000000, double:NaN)
            int r6 = (r8 > r22 ? 1 : (r8 == r22 ? 0 : -1))
            if (r6 >= 0) goto L5d0
        L5bc:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L56d
            r2.<init>()     // Catch: java.lang.NumberFormatException -> L56d
            r2.append(r4)     // Catch: java.lang.NumberFormatException -> L56d
            r2.append(r11)     // Catch: java.lang.NumberFormatException -> L56d
            java.lang.String r4 = r2.toString()     // Catch: java.lang.NumberFormatException -> L56d
            goto L56d
        L5cc:
            r11 = r29
            r15 = r11
            goto L60a
        L5d0:
            r15 = r2
            r11 = r10
            goto L60a
        L5d3:
            if (r14 == 0) goto L5ef
            java.lang.String[] r4 = r14.annotations
            if (r4 == 0) goto L5ef
            int r6 = r4.length
            r8 = 0
        L5db:
            if (r8 >= r6) goto L5ef
            r9 = r4[r8]
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r15 = r12.text
            java.lang.String r9 = F9.k.c(r11, r15, r9, r7)
            r12.text = r9
            int r8 = r8 + 1
            goto L5db
        L5ef:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = r12.text
            java.lang.String r8 = "public static native @MemberGetter "
            G4.A.c(r4, r6, r8, r10, r7)
            java.lang.String r6 = "();\n"
            java.lang.String r4 = J3.B.a(r4, r13, r6)
            r12.text = r4
            java.lang.String r4 = "()"
            java.lang.String r4 = F9.j.c(r7, r13, r4)
            goto L5d0
        L60a:
            r2 = 32
            int r2 = r11.lastIndexOf(r2)
            if (r2 < 0) goto L618
            int r2 = r2 + 1
            java.lang.String r11 = r11.substring(r2)
        L618:
            int r2 = r4.length()
            if (r2 <= 0) goto L632
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r6 = r12.text
            java.lang.String r8 = "public static final "
            G4.A.c(r2, r6, r8, r11, r7)
            java.lang.String r6 = " ="
            java.lang.String r2 = I3.C1283d.e(r2, r13, r6, r4, r5)
            r12.text = r2
        L632:
            r12.signature = r13
            if (r14 == 0) goto L642
            java.lang.String[] r2 = r14.cppNames
            java.util.List r2 = java.util.Arrays.asList(r2)
            boolean r2 = r2.contains(r13)
            if (r2 != 0) goto L669
        L642:
            org.bytedeco.javacpp.tools.InfoMap r2 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r4 = new org.bytedeco.javacpp.tools.Info
            java.lang.String[] r5 = new java.lang.String[]{r13}
            r4.<init>(r5)
            r6 = 1
            org.bytedeco.javacpp.tools.Info r4 = r4.define(r6)
            java.lang.String[] r5 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r4 = r4.cppTypes(r5)
            java.lang.String[] r5 = new java.lang.String[]{r11}
            org.bytedeco.javacpp.tools.Info r4 = r4.pointerTypes(r5)
            org.bytedeco.javacpp.tools.Info r3 = r4.translate(r3)
            r2.put(r3)
        L669:
            if (r14 == 0) goto L67c
            java.lang.String r2 = r14.javaText
            if (r2 == 0) goto L67c
            r12.text = r2
            r12.signature = r2
            boolean r2 = r14.define
            r20 = 1
            r2 = r2 ^ 1
            r12.custom = r2
            goto L693
        L67c:
            r10 = r1
            r3 = r21
            r7 = r24
            r8 = r25
            r11 = r26
            r15 = r35
            r2 = r36
            r9 = r37
            r6 = r38
            r4 = 0
            r5 = 1
            r1 = r51
            goto L106
        L693:
            r4 = r37
            r3 = r38
            goto L6ee
        L698:
            r36 = r2
            r38 = r6
            r37 = r9
            r1 = r10
            r35 = r15
            r16 = 0
            org.bytedeco.javacpp.tools.Token r2 = org.bytedeco.javacpp.tools.Token.UNDEF
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = r38
            boolean r2 = r3.match(r2)
            if (r2 == 0) goto L6ec
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r4 = r37
            r2.index = r4
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            java.lang.String r2 = r2.value
            org.bytedeco.javacpp.tools.InfoMap r5 = r0.infoMap
            java.util.List r2 = r5.get(r2)
            java.util.Iterator r5 = r2.iterator()
        L6c7:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L6ee
            java.lang.Object r6 = r5.next()
            org.bytedeco.javacpp.tools.Info r6 = (org.bytedeco.javacpp.tools.Info) r6
            if (r6 == 0) goto L6da
            boolean r7 = r6.skip
            if (r7 == 0) goto L6da
            goto L6ee
        L6da:
            if (r6 == 0) goto L6c7
            java.lang.String r7 = r6.cppText
            if (r7 == 0) goto L6c7
            java.lang.String[] r7 = r6.cppTypes
            if (r7 != 0) goto L6c7
            boolean r7 = r6.define
            if (r7 != 0) goto L6c7
            r2.remove(r6)
            goto L6ee
        L6ec:
            r4 = r37
        L6ee:
            java.lang.String r2 = r12.text
            int r2 = r2.length()
            if (r2 != 0) goto L789
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r2.index = r4
            r2 = r36
            r4 = 10
            int r4 = r2.lastIndexOf(r4)
            r20 = 1
            int r4 = r4 + 1
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r12.text
            r5.append(r6)
            java.lang.String r6 = "// "
            r5.append(r6)
            java.lang.String r6 = r2.substring(r4)
            r5.append(r6)
            java.lang.String r6 = "#"
            r5.append(r6)
            java.lang.String r6 = r3.spacing
            r5.append(r6)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r12.text = r3
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.get()
        L735:
            org.bytedeco.javacpp.tools.TokenIndexer r5 = r0.tokens
            int r5 = r5.index
            if (r5 >= r1) goto L783
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r12.text
            r5.append(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r35}
            boolean r6 = r3.match(r6)
            if (r6 == 0) goto L754
            java.lang.String r3 = "\n// "
            r8 = r35
            goto L771
        L754:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = r3.spacing
            r6.append(r7)
            java.lang.String r3 = r3.toString()
            java.lang.String r7 = "\n//"
            r8 = r35
            java.lang.String r3 = r3.replace(r8, r7)
            r6.append(r3)
            java.lang.String r3 = r6.toString()
        L771:
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r12.text = r3
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.next()
            r35 = r8
            goto L735
        L783:
            r15 = 0
            java.lang.String r2 = r2.substring(r15, r4)
            goto L78b
        L789:
            r2 = r36
        L78b:
            java.lang.String r3 = r12.text
            int r3 = r3.length()
            if (r3 <= 0) goto L7aa
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            r3.index = r1
            java.lang.String r1 = r0.commentAfter()
            java.lang.StringBuilder r1 = G3.f.c(r1)
            java.lang.String r3 = r12.text
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r12.text = r1
        L7aa:
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r0.tokens
            r15 = 0
            r0.raw = r15
            if (r51 == 0) goto L7bc
            r1 = r51
            r1.spacing = r2
            r1.add(r12)
            r0 = r16
            r1.spacing = r0
        L7bc:
            r20 = 1
            return r20
    }

    public boolean namespace(org.bytedeco.javacpp.tools.Context r8, org.bytedeco.javacpp.tools.DeclarationList r9) throws org.bytedeco.javacpp.tools.ParserException {
            r7 = this;
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r7.tokens
            org.bytedeco.javacpp.tools.Token r0 = r0.get()
            org.bytedeco.javacpp.tools.Token r1 = org.bytedeco.javacpp.tools.Token.NAMESPACE
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            boolean r0 = r0.match(r1)
            if (r0 != 0) goto L14
            r7 = 0
            return r7
        L14:
            org.bytedeco.javacpp.tools.Declaration r0 = new org.bytedeco.javacpp.tools.Declaration
            r0.<init>()
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r7.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            java.lang.String r1 = r1.spacing
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r7.tokens
            r2.next()
            r2 = 0
        L27:
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r7.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.get()
            r4 = 5
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            boolean r3 = r3.match(r4)
            java.lang.String r4 = "::"
            if (r3 == 0) goto L81
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            if (r2 == 0) goto L46
            goto L48
        L46:
            java.lang.String r2 = ""
        L48:
            r3.append(r2)
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r7.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            java.lang.String r2 = r2.value
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r7.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.next()
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            boolean r3 = r3.match(r4)
            if (r3 == 0) goto L27
            java.lang.StringBuilder r2 = G3.f.c(r2)
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r7.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.get()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r7.tokens
            r3.next()
            goto L27
        L81:
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r7.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.get()
            r5 = 61
            java.lang.Character r5 = java.lang.Character.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            boolean r3 = r3.match(r5)
            r5 = 1
            if (r3 == 0) goto Ld1
            org.bytedeco.javacpp.tools.TokenIndexer r9 = r7.tokens
            org.bytedeco.javacpp.tools.Token r9 = r9.next()
            java.lang.Object[] r0 = new java.lang.Object[]{r4}
            boolean r9 = r9.match(r0)
            if (r9 == 0) goto Lad
            org.bytedeco.javacpp.tools.TokenIndexer r9 = r7.tokens
            r9.next()
        Lad:
            org.bytedeco.javacpp.tools.Type r9 = r7.type(r8)
            java.util.Map<java.lang.String, java.lang.String> r8 = r8.namespaceMap
            java.lang.String r9 = r9.cppName
            r8.put(r2, r9)
            org.bytedeco.javacpp.tools.TokenIndexer r8 = r7.tokens
            org.bytedeco.javacpp.tools.Token r8 = r8.get()
            r9 = 59
            java.lang.Character r9 = java.lang.Character.valueOf(r9)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            r8.expect(r9)
            org.bytedeco.javacpp.tools.TokenIndexer r7 = r7.tokens
            r7.next()
            return r5
        Ld1:
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r7.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.get()
            r6 = 123(0x7b, float:1.72E-43)
            java.lang.Character r6 = java.lang.Character.valueOf(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            r3.expect(r6)
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r7.tokens
            r3.next()
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r7.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.get()
            java.lang.String r3 = r3.spacing
            r6 = 10
            int r3 = r3.indexOf(r6)
            if (r3 >= 0) goto L101
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r7.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.get()
            r3.spacing = r1
        L101:
            org.bytedeco.javacpp.tools.Context r1 = new org.bytedeco.javacpp.tools.Context
            r1.<init>(r8)
            if (r2 != 0) goto L10b
            java.lang.String r2 = r1.namespace
            goto L11a
        L10b:
            java.lang.String r8 = r1.namespace
            if (r8 == 0) goto L11a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r3 = r1.namespace
            java.lang.String r2 = F9.k.c(r8, r3, r4, r2)
        L11a:
            r1.namespace = r2
            r7.declarations(r1, r9)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r1 = r0.text
            r8.append(r1)
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r7.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            r2 = 125(0x7d, float:1.75E-43)
            java.lang.Character r2 = java.lang.Character.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            org.bytedeco.javacpp.tools.Token r1 = r1.expect(r2)
            java.lang.String r1 = r1.spacing
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            r0.text = r8
            org.bytedeco.javacpp.tools.TokenIndexer r7 = r7.tokens
            r7.next()
            r9.add(r0)
            return r5
    }

    public org.bytedeco.javacpp.tools.Parameters parameters(org.bytedeco.javacpp.tools.Context r35, int r36, boolean r37) throws org.bytedeco.javacpp.tools.ParserException {
            r34 = this;
            r0 = r34
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            int r8 = r1.index
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            r2 = 40
            java.lang.Character r9 = java.lang.Character.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r9}
            boolean r1 = r1.match(r2)
            r10 = 0
            if (r1 != 0) goto L1c
            return r10
        L1c:
            org.bytedeco.javacpp.tools.Parameters r11 = new org.bytedeco.javacpp.tools.Parameters
            r11.<init>()
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.lang.String r13 = "("
            r11.list = r13
            r11.names = r13
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.next()
            r2 = -1
            r15 = r2
            r2 = 0
        L35:
            org.bytedeco.javacpp.tools.Token r3 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r3 = r1.match(r3)
            r4 = 1
            if (r3 != 0) goto L87
            java.lang.String r3 = "..."
            java.lang.Object[] r5 = new java.lang.Object[]{r3}
            boolean r5 = r1.match(r5)
            if (r5 == 0) goto L54
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.next()
        L54:
            java.lang.String r5 = r1.spacing
            r16 = 41
            java.lang.Character r6 = java.lang.Character.valueOf(r16)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            boolean r1 = r1.match(r6)
            java.lang.String r6 = ")"
            if (r1 == 0) goto L8e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r11.list
            java.lang.String r1 = F9.k.c(r1, r2, r5, r6)
            r11.list = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r11.names
            java.lang.String r1 = J3.B.a(r1, r2, r6)
            r11.names = r1
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            r1.next()
        L87:
            r1 = r35
            r17 = r10
            r3 = r12
            goto L4df
        L8e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r7 = "arg"
            r1.<init>(r7)
            r17 = r10
            int r10 = r2 + 1
            r1.append(r2)
            java.lang.String r2 = r1.toString()
            r1 = r6
            r6 = 1
            r18 = r7
            r7 = 0
            r19 = r5
            r5 = 0
            r23 = r1
            r21 = r3
            r14 = r4
            r24 = r18
            r22 = r19
            r1 = r35
            r3 = r36
            r4 = r37
            org.bytedeco.javacpp.tools.Declarator r2 = r0.declarator(r1, r2, r3, r4, r5, r6, r7)
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.get()
            r4 = 44
            java.lang.Character r5 = java.lang.Character.valueOf(r4)
            java.lang.Character r6 = java.lang.Character.valueOf(r16)
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}
            boolean r3 = r3.match(r5)
            java.lang.String r5 = ""
            if (r2 == 0) goto L32d
            if (r3 != 0) goto L32d
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            org.bytedeco.javacpp.tools.Token r6 = r6.get()
            org.bytedeco.javacpp.tools.TokenIndexer r7 = r0.tokens
            org.bytedeco.javacpp.tools.Token r7 = r7.next()
            r7.spacing = r5
            r18 = r4
            r19 = r5
            r4 = 0
        Lec:
            org.bytedeco.javacpp.tools.Token r25 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r14 = new java.lang.Object[]{r25}
            boolean r14 = r7.match(r14)
            if (r14 != 0) goto L26f
            if (r4 != 0) goto L122
            r25 = 125(0x7d, float:1.75E-43)
            java.lang.Character r14 = java.lang.Character.valueOf(r18)
            r27 = r3
            java.lang.Character r3 = java.lang.Character.valueOf(r16)
            r28 = r5
            java.lang.Character r5 = java.lang.Character.valueOf(r25)
            java.lang.Object[] r3 = new java.lang.Object[]{r14, r3, r5}
            boolean r3 = r7.match(r3)
            if (r3 == 0) goto L128
        L116:
            r29 = r6
            r30 = r9
            r33 = r10
            r31 = r12
            r5 = r19
            goto L275
        L122:
            r27 = r3
            r28 = r5
            r25 = 125(0x7d, float:1.75E-43)
        L128:
            r3 = 123(0x7b, float:1.72E-43)
            java.lang.Character r3 = java.lang.Character.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r9, r3}
            boolean r3 = r7.match(r3)
            if (r3 != 0) goto L173
            if (r4 != 0) goto L14b
            r3 = 60
            java.lang.Character r3 = java.lang.Character.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r3 = r7.match(r3)
            if (r3 == 0) goto L14b
            goto L173
        L14b:
            java.lang.Character r3 = java.lang.Character.valueOf(r16)
            java.lang.Character r5 = java.lang.Character.valueOf(r25)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r5}
            boolean r3 = r7.match(r3)
            if (r3 != 0) goto L170
            r14 = 1
            if (r4 != r14) goto L175
            r3 = 62
            java.lang.Character r3 = java.lang.Character.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r3 = r7.match(r3)
            if (r3 == 0) goto L175
        L170:
            int r4 = r4 + (-1)
            goto L175
        L173:
            int r4 = r4 + 1
        L175:
            java.lang.String r3 = r7.value
            org.bytedeco.javacpp.tools.TemplateMap r5 = r1.templateMap
            java.lang.String r14 = "::"
            if (r5 == 0) goto L1dc
            r5 = 1
            java.util.List r3 = org.bytedeco.javacpp.tools.Templates.splitNamespace(r3, r5)
            int r25 = r3.size()
            r26 = r5
            int r5 = r25 + (-1)
            r25 = r4
            r29 = r6
            r30 = r9
            r6 = r28
            r9 = r6
            r4 = 0
        L194:
            if (r4 >= r5) goto L1c6
            r31 = r12
            org.bytedeco.javacpp.tools.TemplateMap r12 = r1.templateMap
            java.lang.Object r32 = r3.get(r4)
            r33 = r10
            r10 = r32
            java.lang.String r10 = (java.lang.String) r10
            org.bytedeco.javacpp.tools.Type r10 = r12.get(r10)
            java.lang.StringBuilder r6 = A.e.e(r6, r9)
            if (r10 == 0) goto L1b1
            java.lang.String r9 = r10.cppName
            goto L1b7
        L1b1:
            java.lang.Object r9 = r3.get(r4)
            java.lang.String r9 = (java.lang.String) r9
        L1b7:
            r6.append(r9)
            java.lang.String r6 = r6.toString()
            int r4 = r4 + 1
            r9 = r14
            r12 = r31
            r10 = r33
            goto L194
        L1c6:
            r33 = r10
            r31 = r12
            java.lang.StringBuilder r4 = G3.f.c(r6)
            java.lang.Object r3 = r3.get(r5)
            java.lang.String r3 = (java.lang.String) r3
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            goto L1e6
        L1dc:
            r25 = r4
            r29 = r6
            r30 = r9
            r33 = r10
            r31 = r12
        L1e6:
            java.lang.String[] r4 = r1.qualify(r3)
            int r5 = r4.length
            r6 = 0
        L1ec:
            if (r6 >= r5) goto L207
            r9 = r4[r6]
            org.bytedeco.javacpp.tools.InfoMap r10 = r0.infoMap
            r12 = 0
            org.bytedeco.javacpp.tools.Info r10 = r10.getFirst(r9, r12)
            if (r10 == 0) goto L1fb
            r3 = r9
            goto L207
        L1fb:
            org.bytedeco.javacpp.tools.InfoMap r10 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r10 = r10.getFirst(r9)
            if (r10 == 0) goto L204
            r3 = r9
        L204:
            int r6 = r6 + 1
            goto L1ec
        L207:
            r4 = 5
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            boolean r4 = r7.match(r4)
            if (r4 == 0) goto L23f
        L216:
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            r5 = 1
            org.bytedeco.javacpp.tools.Token r4 = r4.get(r5)
            boolean r4 = r4.equals(r14)
            if (r4 == 0) goto L23f
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            r4.next()
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.next()
            java.lang.StringBuilder r3 = A.e.e(r3, r14)
            java.lang.String r5 = r4.spacing
            r3.append(r5)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            goto L216
        L23f:
            java.lang.StringBuilder r4 = G3.f.c(r19)
            java.lang.String r5 = r7.spacing
            r4.append(r5)
            if (r3 == 0) goto L251
            int r5 = r3.length()
            if (r5 <= 0) goto L251
            r7 = r3
        L251:
            r4.append(r7)
            java.lang.String r19 = r4.toString()
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            org.bytedeco.javacpp.tools.Token r7 = r3.next()
            r4 = r25
            r3 = r27
            r5 = r28
            r6 = r29
            r9 = r30
            r12 = r31
            r10 = r33
            r14 = 1
            goto Lec
        L26f:
            r27 = r3
            r28 = r5
            goto L116
        L275:
            java.lang.String[] r3 = r1.qualify(r5)
            int r4 = r3.length
            r19 = r5
            r5 = 0
        L27d:
            if (r5 >= r4) goto L298
            r6 = r3[r5]
            org.bytedeco.javacpp.tools.InfoMap r7 = r0.infoMap
            r12 = 0
            org.bytedeco.javacpp.tools.Info r7 = r7.getFirst(r6, r12)
            if (r7 == 0) goto L28b
            goto L29a
        L28b:
            org.bytedeco.javacpp.tools.InfoMap r7 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r7 = r7.getFirst(r6)
            if (r7 == 0) goto L295
            r19 = r6
        L295:
            int r5 = r5 + 1
            goto L27d
        L298:
            r6 = r19
        L29a:
            org.bytedeco.javacpp.tools.Type r3 = r2.type
            java.lang.String r3 = r3.annotations
            java.lang.String r4 = "@ByVal "
            int r4 = r3.indexOf(r4)
            if (r4 >= 0) goto L2ac
            java.lang.String r4 = "@ByRef "
            int r4 = r3.indexOf(r4)
        L2ac:
            if (r4 < 0) goto L2e1
            org.bytedeco.javacpp.tools.Type r5 = r2.type
            java.lang.String r5 = r5.cppName
            boolean r5 = r6.startsWith(r5)
            if (r5 != 0) goto L2c7
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            org.bytedeco.javacpp.tools.Type r7 = r2.type
            java.lang.String r7 = r7.cppName
            r9 = r23
            java.lang.String r6 = I3.C1283d.e(r5, r7, r13, r6, r9)
        L2c7:
            org.bytedeco.javacpp.tools.InfoMap r5 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r5 = r5.getFirst(r6)
            if (r5 == 0) goto L2e4
            boolean r5 = r5.skip
            if (r5 == 0) goto L2e4
            if (r37 == 0) goto L2e1
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r2.index = r8
            r5 = r36
            r12 = 0
            org.bytedeco.javacpp.tools.Parameters r0 = r0.parameters(r1, r5, r12)
            return r0
        L2e1:
            r5 = r36
            goto L325
        L2e4:
            r5 = r36
            java.lang.String r7 = "\""
            java.lang.String r9 = "\\\\\""
            java.lang.String r6 = r6.replaceAll(r7, r9)
            java.lang.String r7 = "\n(\\s*)"
            java.lang.String r9 = "\"\n$1 + \""
            java.lang.String r6 = r6.replaceAll(r7, r9)
            java.lang.String r7 = "\\(\\{\\}\\)"
            java.lang.String r9 = "{}"
            java.lang.String r6 = r6.replaceAll(r7, r9)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            int r4 = r4 + 6
            r12 = 0
            java.lang.String r9 = r3.substring(r12, r4)
            r7.append(r9)
            java.lang.String r9 = "(nullValue = \""
            r7.append(r9)
            r7.append(r6)
            java.lang.String r9 = "\")"
            r7.append(r9)
            java.lang.String r3 = r3.substring(r4)
            r7.append(r3)
            java.lang.String r3 = r7.toString()
        L325:
            org.bytedeco.javacpp.tools.Type r4 = r2.type
            r4.annotations = r3
            r3 = r6
            r6 = r29
            goto L33f
        L32d:
            r27 = r3
            r18 = r4
            r28 = r5
            r30 = r9
            r33 = r10
            r31 = r12
            r5 = r36
            r6 = r17
            r3 = r28
        L33f:
            if (r2 == 0) goto L352
            org.bytedeco.javacpp.tools.Type r4 = r2.type
            java.lang.String r4 = r4.javaName
            java.lang.String r7 = "void"
            boolean r4 = r4.equals(r7)
            if (r4 != 0) goto L352
            if (r27 != 0) goto L356
            if (r37 != 0) goto L352
            goto L356
        L352:
            r10 = r33
            goto L498
        L356:
            if (r15 < 0) goto L37d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r7 = r11.list
            r12 = 0
            java.lang.String r7 = r7.substring(r12, r15)
            r4.append(r7)
            java.lang.String r7 = "[]"
            r4.append(r7)
            java.lang.String r7 = r11.list
            int r15 = r15 + 3
            java.lang.String r7 = r7.substring(r15)
            r4.append(r7)
            java.lang.String r4 = r4.toString()
            r11.list = r4
        L37d:
            java.lang.String r4 = r11.list
            int r4 = r4.length()
            org.bytedeco.javacpp.tools.InfoMap r7 = r0.infoMap
            java.lang.String r9 = r2.javaName
            org.bytedeco.javacpp.tools.Info r7 = r7.getFirst(r9)
            if (r7 == 0) goto L399
            java.lang.String[] r7 = r7.javaNames
            if (r7 == 0) goto L399
            int r9 = r7.length
            if (r9 <= 0) goto L399
            r20 = 0
            r7 = r7[r20]
            goto L39b
        L399:
            java.lang.String r7 = r2.javaName
        L39b:
            int r9 = r11.infoNumber
            int r10 = r2.infoNumber
            int r9 = java.lang.Math.max(r9, r10)
            r11.infoNumber = r9
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = r11.list
            r9.append(r10)
            r10 = r33
            r14 = 1
            if (r10 <= r14) goto L3b7
            java.lang.String r12 = ","
            goto L3b9
        L3b7:
            r12 = r28
        L3b9:
            r9.append(r12)
            r12 = r22
            r9.append(r12)
            org.bytedeco.javacpp.tools.Type r12 = r2.type
            java.lang.String r12 = r12.annotations
            r9.append(r12)
            org.bytedeco.javacpp.tools.Type r12 = r2.type
            java.lang.String r12 = r12.javaName
            java.lang.String r14 = " "
            java.lang.String r9 = F9.k.c(r9, r12, r14, r7)
            r11.list = r9
            r12 = r21
            int r4 = r9.indexOf(r12, r4)
            if (r27 != 0) goto L408
            org.bytedeco.javacpp.tools.Type r9 = r2.type
            java.lang.String r9 = r9.annotations
            java.lang.String r12 = "(nullValue = "
            boolean r9 = r9.contains(r12)
            if (r9 != 0) goto L408
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r12 = r11.list
            r9.append(r12)
            java.lang.String r12 = "/*"
            r9.append(r12)
            r9.append(r6)
            r9.append(r3)
            java.lang.String r3 = "*/"
            r9.append(r3)
            java.lang.String r3 = r9.toString()
            r11.list = r3
        L408:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r6 = r11.signature
            r9 = 95
            java.lang.String r3 = H.C1151a.f(r3, r6, r9)
            r11.signature = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r6 = r11.signature
            r3.append(r6)
            org.bytedeco.javacpp.tools.Type r6 = r2.type
            java.lang.String r6 = r6.signature()
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            r11.signature = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r6 = r11.names
            r3.append(r6)
            r14 = 1
            if (r10 <= r14) goto L440
            java.lang.String r6 = ", "
            goto L442
        L440:
            r6 = r28
        L442:
            java.lang.String r3 = J3.B.a(r3, r6, r7)
            r11.names = r3
            java.util.Set<java.lang.String> r3 = r0.upcasts
            org.bytedeco.javacpp.tools.Type r6 = r2.type
            java.lang.String r6 = r6.javaName
            boolean r3 = r3.contains(r6)
            if (r3 == 0) goto L47d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r6 = r11.names
            r3.append(r6)
            r6 = 46
            r3.append(r6)
            org.bytedeco.javacpp.tools.Type r6 = r2.type
            java.lang.String r6 = r6.javaName
            java.lang.String r6 = removeAnnotations(r6)
            java.lang.String r6 = upcastMethodName(r6)
            r3.append(r6)
            java.lang.String r6 = "()"
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            r11.names = r3
        L47d:
            java.lang.String r3 = r2.javaName
            r6 = r24
            boolean r3 = r3.startsWith(r6)
            if (r3 == 0) goto L497
            java.lang.String r3 = r2.javaName     // Catch: java.lang.NumberFormatException -> L497
            r6 = 3
            java.lang.String r3 = r3.substring(r6)     // Catch: java.lang.NumberFormatException -> L497
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L497
            r26 = 1
            int r3 = r3 + 1
            r10 = r3
        L497:
            r15 = r4
        L498:
            if (r2 == 0) goto L4a1
            if (r27 != 0) goto L49e
            if (r37 != 0) goto L4a1
        L49e:
            r3 = r31
            goto L4a4
        L4a1:
            r3 = r31
            goto L4a7
        L4a4:
            r3.add(r2)
        L4a7:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            java.lang.Character r4 = java.lang.Character.valueOf(r18)
            java.lang.Character r6 = java.lang.Character.valueOf(r16)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r6}
            org.bytedeco.javacpp.tools.Token r2 = r2.expect(r4)
            java.lang.Character r4 = java.lang.Character.valueOf(r18)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            boolean r2 = r2.match(r4)
            if (r2 == 0) goto L4d0
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r2.next()
        L4d0:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            r1 = r2
            r12 = r3
            r2 = r10
            r10 = r17
            r9 = r30
            goto L35
        L4df:
            org.bytedeco.javacpp.tools.TemplateMap r1 = r1.templateMap
            if (r1 != 0) goto L518
            int r1 = r3.size()
            r14 = 1
            if (r1 != r14) goto L518
            r12 = 0
            java.lang.Object r1 = r3.get(r12)
            if (r1 == 0) goto L51a
            java.lang.Object r1 = r3.get(r12)
            org.bytedeco.javacpp.tools.Declarator r1 = (org.bytedeco.javacpp.tools.Declarator) r1
            org.bytedeco.javacpp.tools.Type r1 = r1.type
            if (r1 == 0) goto L51a
            java.lang.Object r1 = r3.get(r12)
            org.bytedeco.javacpp.tools.Declarator r1 = (org.bytedeco.javacpp.tools.Declarator) r1
            org.bytedeco.javacpp.tools.Type r1 = r1.type
            java.lang.String r1 = r1.cppName
            if (r1 == 0) goto L51a
            java.lang.Object r1 = r3.get(r12)
            org.bytedeco.javacpp.tools.Declarator r1 = (org.bytedeco.javacpp.tools.Declarator) r1
            org.bytedeco.javacpp.tools.Type r1 = r1.type
            java.lang.String r1 = r1.cppName
            int r1 = r1.length()
            if (r1 != 0) goto L518
            goto L51a
        L518:
            r12 = 0
            goto L51f
        L51a:
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r0.tokens
            r0.index = r8
            return r17
        L51f:
            org.bytedeco.javacpp.tools.Declarator[] r0 = new org.bytedeco.javacpp.tools.Declarator[r12]
            java.lang.Object[] r0 = r3.toArray(r0)
            org.bytedeco.javacpp.tools.Declarator[] r0 = (org.bytedeco.javacpp.tools.Declarator[]) r0
            r11.declarators = r0
            return r11
    }

    public void parse(org.bytedeco.javacpp.tools.Context r10, org.bytedeco.javacpp.tools.DeclarationList r11, java.lang.String[] r12, java.lang.String r13, boolean r14) throws java.io.IOException, org.bytedeco.javacpp.tools.ParserException {
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r13 == 0) goto L125
            int r1 = r13.length()
            if (r1 != 0) goto Lf
            goto L125
        Lf:
            java.lang.String r1 = "<"
            boolean r1 = r13.startsWith(r1)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L26
            java.lang.String r1 = ">"
            boolean r1 = r13.endsWith(r1)
            if (r1 == 0) goto L26
            java.lang.String r1 = J3.F.c(r2, r2, r13)
            goto L33
        L26:
            java.io.File r1 = new java.io.File
            r1.<init>(r13)
            boolean r4 = r1.exists()
            if (r4 == 0) goto L32
            r3 = r1
        L32:
            r1 = r13
        L33:
            r4 = 0
            if (r3 != 0) goto L52
            if (r12 == 0) goto L52
            int r5 = r12.length
            r6 = r4
        L3a:
            if (r6 >= r5) goto L52
            r7 = r12[r6]
            java.io.File r8 = new java.io.File
            r8.<init>(r7, r1)
            java.io.File r7 = org.bytedeco.javacpp.Loader.getCanonicalFile(r8)
            boolean r8 = r7.exists()
            if (r8 == 0) goto L4f
            r3 = r7
            goto L52
        L4f:
            int r6 = r6 + 1
            goto L3a
        L52:
            if (r3 != 0) goto L59
            java.io.File r3 = new java.io.File
            r3.<init>(r1)
        L59:
            org.bytedeco.javacpp.tools.InfoMap r12 = r9.infoMap
            java.lang.String r1 = r3.getName()
            org.bytedeco.javacpp.tools.Info r12 = r12.getFirst(r1)
            if (r12 == 0) goto L6f
            boolean r1 = r12.skip
            if (r1 == 0) goto L6f
            java.lang.String[] r1 = r12.linePatterns
            if (r1 != 0) goto L6f
            goto L125
        L6f:
            boolean r1 = r3.exists()
            if (r1 == 0) goto L10c
            org.bytedeco.javacpp.tools.Logger r1 = r9.logger
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Parsing "
            r5.<init>(r6)
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            r1.info(r5)
            org.bytedeco.javacpp.tools.Token r1 = new org.bytedeco.javacpp.tools.Token
            r1.<init>()
            r5 = 4
            r1.type = r5
            java.lang.String r6 = "\n// Parsed from "
            java.lang.String r7 = "\n\n"
            java.lang.String r13 = F9.j.c(r6, r13, r7)
            r1.value = r13
            r0.add(r1)
            org.bytedeco.javacpp.tools.Tokenizer r13 = new org.bytedeco.javacpp.tools.Tokenizer
            java.lang.String r1 = r9.encoding
            r13.<init>(r3, r1)
            if (r12 == 0) goto Laf
            java.lang.String[] r1 = r12.linePatterns
            if (r1 == 0) goto Laf
            boolean r6 = r12.skip
            r13.filterLines(r1, r6)
        Laf:
            org.bytedeco.javacpp.tools.Token r1 = r13.nextToken()
            boolean r6 = r1.isEmpty()
            if (r6 != 0) goto Lc4
            int r6 = r1.type
            r7 = -1
            if (r6 != r7) goto Lc0
            r1.type = r5
        Lc0:
            r0.add(r1)
            goto Laf
        Lc4:
            java.lang.String r1 = r9.lineSeparator
            if (r1 != 0) goto Lcc
            java.lang.String r1 = r13.lineSeparator
            r9.lineSeparator = r1
        Lcc:
            r13.close()
            org.bytedeco.javacpp.tools.Token r13 = new org.bytedeco.javacpp.tools.Token
            org.bytedeco.javacpp.tools.Token r1 = org.bytedeco.javacpp.tools.Token.EOF
            r13.<init>(r1)
            java.lang.String r1 = "\n"
            r13.spacing = r1
            r13.file = r3
            java.lang.Object r1 = J3.C1330c.b(r2, r0)
            org.bytedeco.javacpp.tools.Token r1 = (org.bytedeco.javacpp.tools.Token) r1
            int r1 = r1.lineNumber
            r13.lineNumber = r1
            r0.add(r13)
            org.bytedeco.javacpp.tools.TokenIndexer r13 = new org.bytedeco.javacpp.tools.TokenIndexer
            org.bytedeco.javacpp.tools.InfoMap r1 = r9.infoMap
            org.bytedeco.javacpp.tools.Token[] r3 = new org.bytedeco.javacpp.tools.Token[r4]
            java.lang.Object[] r0 = r0.toArray(r3)
            org.bytedeco.javacpp.tools.Token[] r0 = (org.bytedeco.javacpp.tools.Token[]) r0
            r13.<init>(r1, r0, r14)
            r9.tokens = r13
            boolean r13 = r10.objectify
            if (r12 == 0) goto L103
            boolean r12 = r12.objectify
            if (r12 == 0) goto L103
            goto L104
        L103:
            r2 = r4
        L104:
            r12 = r13 | r2
            r10.objectify = r12
            r9.declarations(r10, r11)
            return
        L10c:
            java.io.FileNotFoundException r9 = new java.io.FileNotFoundException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Could not parse \""
            r10.<init>(r11)
            r10.append(r3)
            java.lang.String r11 = "\": File does not exist"
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L125:
            return
    }

    public java.io.File[] parse(java.io.File r34, java.lang.String[] r35, java.lang.Class r36) throws java.io.IOException, org.bytedeco.javacpp.tools.ParserException {
            r33 = this;
            r1 = r33
            r0 = r34
            r7 = r36
            java.lang.String r8 = " "
            java.util.Properties r2 = r1.properties
            r9 = 1
            org.bytedeco.javacpp.ClassProperties r2 = org.bytedeco.javacpp.Loader.loadProperties(r7, r2, r9)
            java.util.Properties r3 = r1.properties
            r10 = 0
            org.bytedeco.javacpp.ClassProperties r3 = org.bytedeco.javacpp.Loader.loadProperties(r7, r3, r10)
            java.util.HashSet r11 = new java.util.HashSet
            java.lang.String r4 = "platform.exclude"
            java.util.List r4 = r2.get(r4)
            r11.<init>(r4)
            java.util.HashSet r12 = new java.util.HashSet
            java.lang.String r4 = "platform.cinclude"
            java.util.List r5 = r2.get(r4)
            r12.<init>(r5)
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.List r5 = r3.get(r4)
            r13.addAll(r5)
            java.lang.String r5 = "platform.include"
            java.util.List r6 = r3.get(r5)
            r13.addAll(r6)
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.List r4 = r2.get(r4)
            r14.addAll(r4)
            java.util.List r4 = r2.get(r5)
            r14.addAll(r4)
            java.lang.String r4 = "target"
            java.util.List r5 = r2.get(r4)
            java.lang.String r6 = "global"
            java.util.List r15 = r2.get(r6)
            java.util.List r4 = r3.get(r4)
            java.util.List r6 = r3.get(r6)
            java.lang.String r10 = "helper"
            java.util.List r3 = r3.get(r10)
            java.lang.Object r4 = J3.C1366x.b(r9, r4)
            r10 = r4
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r4 = J3.C1366x.b(r9, r6)
            java.lang.String r4 = (java.lang.String) r4
            java.util.List r6 = r2.getInheritedClasses()
            org.bytedeco.javacpp.tools.InfoMap r9 = new org.bytedeco.javacpp.tools.InfoMap
            r9.<init>()
            r1.infoMap = r9
            java.util.Iterator r6 = r6.iterator()
        L8a:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto Lcf
            java.lang.Object r9 = r6.next()
            java.lang.Class r9 = (java.lang.Class) r9
            java.lang.Object r9 = r9.newInstance()     // Catch: java.lang.Throwable -> Lc3
            org.bytedeco.javacpp.tools.InfoMapper r9 = (org.bytedeco.javacpp.tools.InfoMapper) r9     // Catch: java.lang.Throwable -> Lc3
            r17 = r6
            boolean r6 = r9 instanceof org.bytedeco.javacpp.tools.BuildEnabled     // Catch: java.lang.Throwable -> Lb6
            if (r6 == 0) goto Lb9
            r6 = r9
            org.bytedeco.javacpp.tools.BuildEnabled r6 = (org.bytedeco.javacpp.tools.BuildEnabled) r6     // Catch: java.lang.Throwable -> Lb6
            org.bytedeco.javacpp.tools.Logger r7 = r1.logger     // Catch: java.lang.Throwable -> Lb6
            r18 = r8
            java.util.Properties r8 = r1.properties     // Catch: java.lang.Throwable -> Lb3
            r19 = r14
            java.lang.String r14 = r1.encoding     // Catch: java.lang.Throwable -> Lc6
            r6.init(r7, r8, r14)     // Catch: java.lang.Throwable -> Lc6
            goto Lbd
        Lb3:
            r19 = r14
            goto Lc6
        Lb6:
            r18 = r8
            goto Lb3
        Lb9:
            r18 = r8
            r19 = r14
        Lbd:
            org.bytedeco.javacpp.tools.InfoMap r6 = r1.infoMap     // Catch: java.lang.Throwable -> Lc6
            r9.map(r6)     // Catch: java.lang.Throwable -> Lc6
            goto Lc6
        Lc3:
            r17 = r6
            goto Lb6
        Lc6:
            r7 = r36
            r6 = r17
            r8 = r18
            r14 = r19
            goto L8a
        Lcf:
            r18 = r8
            r19 = r14
            org.bytedeco.javacpp.tools.InfoMap r6 = new org.bytedeco.javacpp.tools.InfoMap
            r6.<init>()
            r1.leafInfoMap = r6
            java.lang.Object r6 = r36.newInstance()     // Catch: java.lang.Throwable -> Lf5
            org.bytedeco.javacpp.tools.InfoMapper r6 = (org.bytedeco.javacpp.tools.InfoMapper) r6     // Catch: java.lang.Throwable -> Lf5
            boolean r7 = r6 instanceof org.bytedeco.javacpp.tools.BuildEnabled     // Catch: java.lang.Throwable -> Lf5
            if (r7 == 0) goto Lf0
            r7 = r6
            org.bytedeco.javacpp.tools.BuildEnabled r7 = (org.bytedeco.javacpp.tools.BuildEnabled) r7     // Catch: java.lang.Throwable -> Lf5
            org.bytedeco.javacpp.tools.Logger r8 = r1.logger     // Catch: java.lang.Throwable -> Lf5
            java.util.Properties r9 = r1.properties     // Catch: java.lang.Throwable -> Lf5
            java.lang.String r14 = r1.encoding     // Catch: java.lang.Throwable -> Lf5
            r7.init(r8, r9, r14)     // Catch: java.lang.Throwable -> Lf5
        Lf0:
            org.bytedeco.javacpp.tools.InfoMap r7 = r1.leafInfoMap     // Catch: java.lang.Throwable -> Lf5
            r6.map(r7)     // Catch: java.lang.Throwable -> Lf5
        Lf5:
            org.bytedeco.javacpp.tools.InfoMap r6 = r1.infoMap
            org.bytedeco.javacpp.tools.InfoMap r7 = r1.leafInfoMap
            r6.putAll(r7)
            java.lang.Class<org.bytedeco.javacpp.tools.Parser> r6 = org.bytedeco.javacpp.tools.Parser.class
            java.lang.Package r6 = r6.getPackage()
            java.lang.String r6 = r6.getImplementationVersion()
            if (r6 != 0) goto L10a
            java.lang.String r6 = "unknown"
        L10a:
            r7 = 46
            int r8 = r4.lastIndexOf(r7)
            java.lang.String r9 = "// Targeted by JavaCPP version "
            java.lang.String r14 = ": DO NOT EDIT THIS FILE\n\n"
            java.lang.String r6 = F9.j.c(r9, r6, r14)
            java.lang.String r9 = "package "
            java.lang.String r14 = ";\n\n"
            java.lang.String r7 = I3.C1283d.d(r6, r9, r10, r14)
            java.lang.StringBuilder r6 = G3.f.c(r6)
            java.lang.String r20 = ""
            r21 = r11
            if (r8 < 0) goto L141
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r9)
            r22 = r12
            r9 = 0
            java.lang.String r12 = r4.substring(r9, r8)
            r11.append(r12)
            r11.append(r14)
            java.lang.String r9 = r11.toString()
            goto L145
        L141:
            r22 = r12
            r9 = r20
        L145:
            r6.append(r9)
            java.lang.String r6 = r6.toString()
            org.bytedeco.javacpp.tools.InfoMap r9 = r1.leafInfoMap
            r11 = 0
            java.util.List r9 = r9.get(r11)
            java.util.Iterator r12 = r9.iterator()
            r23 = r20
            r14 = 0
        L15a:
            boolean r24 = r12.hasNext()
            r25 = r11
            java.lang.String r11 = "import"
            r26 = r8
            java.lang.String r8 = "\n"
            if (r24 == 0) goto L197
            java.lang.Object r24 = r12.next()
            r27 = r9
            r9 = r24
            org.bytedeco.javacpp.tools.Info r9 = (org.bytedeco.javacpp.tools.Info) r9
            r24 = r12
            if (r9 == 0) goto L18e
            boolean r12 = r9.objectify
            r12 = r12 | r14
            java.lang.String r14 = r9.javaText
            if (r14 == 0) goto L18d
            boolean r11 = r14.startsWith(r11)
            if (r11 == 0) goto L18d
            java.lang.StringBuilder r11 = G3.f.c(r23)
            java.lang.String r9 = r9.javaText
            java.lang.String r23 = J3.B.a(r11, r9, r8)
        L18d:
            r14 = r12
        L18e:
            r12 = r24
            r11 = r25
            r8 = r26
            r9 = r27
            goto L15a
        L197:
            r27 = r9
            boolean r9 = r10.equals(r4)
            java.lang.String r12 = "import "
            if (r9 != 0) goto L1ad
            boolean r9 = r7.equals(r6)
            if (r9 != 0) goto L1ad
            java.lang.String r9 = ".*;\n\n"
            java.lang.String r6 = I3.C1283d.d(r6, r12, r10, r9)
        L1ad:
            java.lang.String r9 = "import java.nio.*;\nimport org.bytedeco.javacpp.*;\nimport org.bytedeco.javacpp.annotation.*;\n\n"
            r24 = r7
            r7 = r23
            java.lang.String r7 = A.c.d(r7, r9)
            r23 = r11
            r9 = 0
        L1ba:
            int r11 = r5.size()
            r28 = r13
            java.lang.String r13 = "import static "
            r29 = r2
            java.lang.String r2 = ".*;\n"
            if (r9 >= r11) goto L21c
            java.lang.Object r11 = r5.get(r9)
            boolean r11 = r10.equals(r11)
            if (r11 != 0) goto L211
            java.lang.Object r11 = r5.get(r9)
            java.lang.String r11 = (java.lang.String) r11
            r30 = r14
            java.lang.Object r14 = r15.get(r9)
            boolean r11 = r11.equals(r14)
            if (r11 == 0) goto L1f4
            java.lang.StringBuilder r7 = A.e.e(r7, r13)
            java.lang.Object r11 = r5.get(r9)
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r2 = J3.B.a(r7, r11, r2)
        L1f2:
            r7 = r2
            goto L213
        L1f4:
            java.lang.StringBuilder r7 = A.e.e(r7, r12)
            java.lang.Object r11 = r5.get(r9)
            java.lang.String r11 = (java.lang.String) r11
            r7.append(r11)
            java.lang.String r11 = ".*;\nimport static "
            r7.append(r11)
            java.lang.Object r11 = r15.get(r9)
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r2 = J3.B.a(r7, r11, r2)
            goto L1f2
        L211:
            r30 = r14
        L213:
            int r9 = r9 + 1
            r13 = r28
            r2 = r29
            r14 = r30
            goto L1ba
        L21c:
            r30 = r14
            int r5 = r5.size()
            r9 = 1
            if (r5 <= r9) goto L229
            java.lang.String r7 = A.c.d(r7, r8)
        L229:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r6)
            r5.append(r7)
            java.lang.String r6 = "public class "
            r5.append(r6)
            int r6 = r26 + 1
            java.lang.String r6 = r4.substring(r6)
            r5.append(r6)
            java.lang.String r6 = " extends "
            r5.append(r6)
            int r6 = r3.size()
            if (r6 <= 0) goto L25b
            int r6 = r28.size()
            if (r6 <= 0) goto L25b
            r9 = 0
            java.lang.Object r3 = r3.get(r9)
            java.lang.String r3 = (java.lang.String) r3
            goto L25f
        L25b:
            java.lang.String r3 = r36.getCanonicalName()
        L25f:
            java.lang.String r6 = " {\n    static { Loader.load(); }\n"
            java.lang.String r9 = J3.B.a(r5, r3, r6)
            char r3 = java.io.File.separatorChar
            r5 = 46
            java.lang.String r6 = r10.replace(r5, r3)
            java.lang.String r11 = r4.replace(r5, r3)
            java.io.File r12 = new java.io.File
            r12.<init>(r0, r6)
            java.io.File r14 = new java.io.File
            java.lang.String r15 = ".java"
            java.lang.String r5 = A.c.d(r11, r15)
            r14.<init>(r0, r5)
            org.bytedeco.javacpp.tools.Logger r0 = r1.logger
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Targeting "
            r5.<init>(r6)
            r5.append(r14)
            java.lang.String r5 = r5.toString()
            r0.info(r5)
            r5 = r2
            org.bytedeco.javacpp.tools.Context r2 = new org.bytedeco.javacpp.tools.Context
            r2.<init>()
            org.bytedeco.javacpp.tools.InfoMap r0 = r1.infoMap
            r2.infoMap = r0
            r0 = r30
            r2.objectify = r0
            int r0 = r11.lastIndexOf(r3)
            if (r0 < 0) goto L2e1
            java.lang.Object r3 = r35.clone()
            java.lang.String[] r3 = (java.lang.String[]) r3
            r34 = r2
            r26 = r4
            r2 = 0
        L2b3:
            int r4 = r3.length
            if (r2 >= r4) goto L2dc
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r30 = r2
            r2 = r3[r30]
            r4.append(r2)
            java.lang.String r2 = java.io.File.separator
            r4.append(r2)
            r35 = r3
            r2 = 0
            java.lang.String r3 = r11.substring(r2, r0)
            r4.append(r3)
            java.lang.String r2 = r4.toString()
            r35[r30] = r2
            int r2 = r30 + 1
            r3 = r35
            goto L2b3
        L2dc:
            r35 = r3
        L2de:
            r0 = r35
            goto L2e6
        L2e1:
            r34 = r2
            r26 = r4
            goto L2de
        L2e6:
            java.lang.String r2 = "platform.includepath"
            r3 = r29
            java.util.List r2 = r3.get(r2)
            java.lang.String r4 = "platform.includeresource"
            java.util.List r3 = r3.get(r4)
            java.util.Iterator r3 = r3.iterator()
        L2f8:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L31f
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            java.io.File[] r4 = org.bytedeco.javacpp.Loader.cacheResources(r4)
            int r11 = r4.length
            r35 = r3
            r3 = 0
        L30c:
            if (r3 >= r11) goto L31c
            r29 = r4[r3]
            r30 = r3
            java.lang.String r3 = org.bytedeco.javacpp.Loader.getCanonicalPath(r29)
            r2.add(r3)
            int r3 = r30 + 1
            goto L30c
        L31c:
            r3 = r35
            goto L2f8
        L31f:
            int r3 = r28.size()
            java.lang.String r11 = "Nothing targeted for "
            if (r3 != 0) goto L339
            org.bytedeco.javacpp.tools.Logger r0 = r1.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r11)
            r1.append(r14)
            java.lang.String r1 = r1.toString()
            r0.info(r1)
            return r25
        L339:
            int r3 = r2.size()
            int r4 = r0.length
            int r3 = r3 + r4
            java.lang.String[] r3 = new java.lang.String[r3]
            java.lang.Object[] r3 = r2.toArray(r3)
            r4 = r3
            java.lang.String[] r4 = (java.lang.String[]) r4
            int r2 = r2.size()
            int r3 = r0.length
            r1 = 0
            java.lang.System.arraycopy(r0, r1, r4, r2, r3)
            org.bytedeco.javacpp.tools.DeclarationList r3 = new org.bytedeco.javacpp.tools.DeclarationList
            r3.<init>()
            java.util.Iterator r29 = r19.iterator()
        L35a:
            boolean r0 = r29.hasNext()
            if (r0 == 0) goto L3d0
            java.lang.Object r0 = r29.next()
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            r2 = r28
            boolean r0 = r2.contains(r1)
            if (r0 != 0) goto L3a4
            r28 = r13
            r13 = r22
            r22 = r6
            boolean r6 = r13.contains(r1)
            r31 = r26
            r26 = r7
            r7 = r31
            r31 = r5
            r32 = r22
            r5 = r1
            r22 = r2
            r1 = r33
            r2 = r34
            r1.parse(r2, r3, r4, r5, r6)     // Catch: java.io.FileNotFoundException -> L390
            r6 = r21
            goto L3b9
        L390:
            r0 = move-exception
            r6 = r21
            boolean r5 = r6.contains(r5)
            if (r5 == 0) goto L3a3
            org.bytedeco.javacpp.tools.Logger r5 = r1.logger
            java.lang.String r0 = r0.toString()
            r5.warn(r0)
            goto L3b9
        L3a3:
            throw r0
        L3a4:
            r1 = r26
            r26 = r7
            r7 = r1
            r1 = r33
            r31 = r5
            r32 = r6
            r28 = r13
            r6 = r21
            r13 = r22
            r22 = r2
            r2 = r34
        L3b9:
            r34 = r26
            r26 = r7
            r7 = r34
            r34 = r22
            r22 = r13
            r13 = r28
            r28 = r34
            r34 = r2
            r21 = r6
            r5 = r31
            r6 = r32
            goto L35a
        L3d0:
            r1 = r26
            r26 = r7
            r7 = r1
            r1 = r28
            r28 = r13
            r13 = r22
            r22 = r1
            r1 = r33
            r2 = r34
            r31 = r5
            r32 = r6
            r6 = r21
            org.bytedeco.javacpp.tools.DeclarationList r5 = new org.bytedeco.javacpp.tools.DeclarationList
            r5.<init>(r3)
            int r0 = r22.size()
            if (r0 <= 0) goto L440
            r1.containers(r2, r5)
            java.util.Iterator r21 = r22.iterator()
        L3f9:
            boolean r0 = r21.hasNext()
            if (r0 == 0) goto L440
            java.lang.Object r0 = r21.next()
            r3 = r0
            java.lang.String r3 = (java.lang.String) r3
            r22 = r12
            r12 = r19
            boolean r0 = r12.contains(r3)
            if (r0 == 0) goto L435
            r19 = r6
            boolean r6 = r13.contains(r3)
            r29 = r5
            r5 = r3
            r3 = r29
            r29 = r12
            r12 = r19
            r1.parse(r2, r3, r4, r5, r6)     // Catch: java.io.FileNotFoundException -> L423
            goto L439
        L423:
            r0 = move-exception
            boolean r5 = r12.contains(r5)
            if (r5 == 0) goto L434
            org.bytedeco.javacpp.tools.Logger r5 = r1.logger
            java.lang.String r0 = r0.toString()
            r5.warn(r0)
            goto L439
        L434:
            throw r0
        L435:
            r3 = r5
            r29 = r12
            r12 = r6
        L439:
            r5 = r3
            r6 = r12
            r12 = r22
            r19 = r29
            goto L3f9
        L440:
            r3 = r5
            r22 = r12
            int r0 = r3.size()
            if (r0 != 0) goto L45b
            org.bytedeco.javacpp.tools.Logger r0 = r1.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r11)
            r1.append(r14)
            java.lang.String r1 = r1.toString()
            r0.info(r1)
            return r25
        L45b:
            java.io.File r0 = r14.getParentFile()
            boolean r2 = r10.equals(r7)
            if (r2 != 0) goto L468
            r22.mkdirs()
        L468:
            if (r0 == 0) goto L46d
            r0.mkdirs()
        L46d:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r2.add(r14)
            java.lang.String r4 = r1.encoding
            if (r4 == 0) goto L483
            org.bytedeco.javacpp.tools.EncodingFileWriter r4 = new org.bytedeco.javacpp.tools.EncodingFileWriter
            java.lang.String r5 = r1.encoding
            java.lang.String r6 = r1.lineSeparator
            r4.<init>(r14, r5, r6)
            goto L48a
        L483:
            org.bytedeco.javacpp.tools.EncodingFileWriter r4 = new org.bytedeco.javacpp.tools.EncodingFileWriter
            java.lang.String r5 = r1.lineSeparator
            r4.<init>(r14, r5)
        L48a:
            r4.append(r9)     // Catch: java.lang.Throwable -> L4be
            java.util.Iterator r5 = r27.iterator()     // Catch: java.lang.Throwable -> L4be
        L491:
            boolean r6 = r5.hasNext()     // Catch: java.lang.Throwable -> L4be
            if (r6 == 0) goto L4c7
            java.lang.Object r6 = r5.next()     // Catch: java.lang.Throwable -> L4be
            org.bytedeco.javacpp.tools.Info r6 = (org.bytedeco.javacpp.tools.Info) r6     // Catch: java.lang.Throwable -> L4be
            java.lang.String r9 = r6.javaText     // Catch: java.lang.Throwable -> L4be
            if (r9 == 0) goto L4c2
            r11 = r23
            boolean r9 = r9.startsWith(r11)     // Catch: java.lang.Throwable -> L4be
            if (r9 != 0) goto L4c4
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4be
            r9.<init>()     // Catch: java.lang.Throwable -> L4be
            java.lang.String r6 = r6.javaText     // Catch: java.lang.Throwable -> L4be
            r9.append(r6)     // Catch: java.lang.Throwable -> L4be
            r9.append(r8)     // Catch: java.lang.Throwable -> L4be
            java.lang.String r6 = r9.toString()     // Catch: java.lang.Throwable -> L4be
            r4.append(r6)     // Catch: java.lang.Throwable -> L4be
            goto L4c4
        L4be:
            r0 = move-exception
            r1 = r0
            goto L651
        L4c2:
            r11 = r23
        L4c4:
            r23 = r11
            goto L491
        L4c7:
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L4be
            r5 = r25
        L4cd:
            boolean r6 = r3.hasNext()     // Catch: java.lang.Throwable -> L4be
            if (r6 == 0) goto L634
            java.lang.Object r6 = r3.next()     // Catch: java.lang.Throwable -> L4be
            org.bytedeco.javacpp.tools.Declaration r6 = (org.bytedeco.javacpp.tools.Declaration) r6     // Catch: java.lang.Throwable -> L4be
            boolean r9 = r10.equals(r7)     // Catch: java.lang.Throwable -> L4be
            if (r9 != 0) goto L608
            org.bytedeco.javacpp.tools.Type r9 = r6.type     // Catch: java.lang.Throwable -> L4be
            if (r9 == 0) goto L608
            java.lang.String r9 = r9.javaName     // Catch: java.lang.Throwable -> L4be
            if (r9 == 0) goto L608
            int r9 = r9.length()     // Catch: java.lang.Throwable -> L4be
            if (r9 <= 0) goto L608
            org.bytedeco.javacpp.tools.Type r9 = r6.type     // Catch: java.lang.Throwable -> L4be
            java.lang.String r9 = r9.javaName     // Catch: java.lang.Throwable -> L4be
            r11 = 46
            int r12 = r9.lastIndexOf(r11)     // Catch: java.lang.Throwable -> L4be
            r16 = 1
            int r12 = r12 + 1
            java.lang.String r9 = r9.substring(r12)     // Catch: java.lang.Throwable -> L4be
            java.io.File r12 = new java.io.File     // Catch: java.lang.Throwable -> L4be
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4be
            r13.<init>()     // Catch: java.lang.Throwable -> L4be
            r13.append(r9)     // Catch: java.lang.Throwable -> L4be
            r13.append(r15)     // Catch: java.lang.Throwable -> L4be
            java.lang.String r13 = r13.toString()     // Catch: java.lang.Throwable -> L4be
            r14 = r22
            r12.<init>(r14, r13)     // Catch: java.lang.Throwable -> L4be
            if (r5 == 0) goto L520
            boolean r13 = r5.comment     // Catch: java.lang.Throwable -> L4be
            if (r13 != 0) goto L520
            java.lang.String r13 = r5.text     // Catch: java.lang.Throwable -> L4be
            r4.append(r13)     // Catch: java.lang.Throwable -> L4be
        L520:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4be
            r13.<init>()     // Catch: java.lang.Throwable -> L4be
            java.lang.String r11 = "\n// Targeting "
            r13.append(r11)     // Catch: java.lang.Throwable -> L4be
            java.nio.file.Path r11 = r0.toPath()     // Catch: java.lang.Throwable -> L4be
            r34 = r0
            java.nio.file.Path r0 = r12.toPath()     // Catch: java.lang.Throwable -> L4be
            java.nio.file.Path r0 = r11.relativize(r0)     // Catch: java.lang.Throwable -> L4be
            r13.append(r0)     // Catch: java.lang.Throwable -> L4be
            java.lang.String r0 = "\n\n"
            r13.append(r0)     // Catch: java.lang.Throwable -> L4be
            java.lang.String r0 = r13.toString()     // Catch: java.lang.Throwable -> L4be
            r4.append(r0)     // Catch: java.lang.Throwable -> L4be
            org.bytedeco.javacpp.tools.Logger r0 = r1.logger     // Catch: java.lang.Throwable -> L4be
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4be
            r11.<init>()     // Catch: java.lang.Throwable -> L4be
            r13 = r32
            r11.append(r13)     // Catch: java.lang.Throwable -> L4be
            r11.append(r12)     // Catch: java.lang.Throwable -> L4be
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L4be
            r0.info(r11)     // Catch: java.lang.Throwable -> L4be
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4be
            r0.<init>()     // Catch: java.lang.Throwable -> L4be
            r11 = r24
            r0.append(r11)     // Catch: java.lang.Throwable -> L4be
            r35 = r3
            r3 = r26
            r0.append(r3)     // Catch: java.lang.Throwable -> L4be
            r26 = r3
            r3 = r28
            r0.append(r3)     // Catch: java.lang.Throwable -> L4be
            r0.append(r7)     // Catch: java.lang.Throwable -> L4be
            r28 = r3
            r3 = r31
            r0.append(r3)     // Catch: java.lang.Throwable -> L4be
            if (r5 == 0) goto L58a
            r31 = r3
            boolean r3 = r5.comment     // Catch: java.lang.Throwable -> L4be
            if (r3 == 0) goto L58c
            java.lang.String r3 = r5.text     // Catch: java.lang.Throwable -> L4be
            goto L58e
        L58a:
            r31 = r3
        L58c:
            r3 = r20
        L58e:
            r0.append(r3)     // Catch: java.lang.Throwable -> L4be
            java.lang.String r3 = r6.text     // Catch: java.lang.Throwable -> L4be
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4be
            r5.<init>()     // Catch: java.lang.Throwable -> L4be
            java.lang.String r6 = "public static class "
            r5.append(r6)     // Catch: java.lang.Throwable -> L4be
            r5.append(r9)     // Catch: java.lang.Throwable -> L4be
            r6 = r18
            r5.append(r6)     // Catch: java.lang.Throwable -> L4be
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L4be
            r18 = r7
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4be
            r7.<init>()     // Catch: java.lang.Throwable -> L4be
            r19 = r10
            java.lang.String r10 = "@Properties(inherit = "
            r7.append(r10)     // Catch: java.lang.Throwable -> L4be
            java.lang.String r10 = r36.getCanonicalName()     // Catch: java.lang.Throwable -> L4be
            r7.append(r10)     // Catch: java.lang.Throwable -> L4be
            java.lang.String r10 = ".class)\npublic class "
            r7.append(r10)     // Catch: java.lang.Throwable -> L4be
            r7.append(r9)     // Catch: java.lang.Throwable -> L4be
            r7.append(r6)     // Catch: java.lang.Throwable -> L4be
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L4be
            java.lang.String r3 = r3.replace(r5, r7)     // Catch: java.lang.Throwable -> L4be
            r0.append(r3)     // Catch: java.lang.Throwable -> L4be
            r0.append(r8)     // Catch: java.lang.Throwable -> L4be
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L4be
            r2.add(r12)     // Catch: java.lang.Throwable -> L4be
            java.lang.String r3 = r1.lineSeparator     // Catch: java.lang.Throwable -> L4be
            java.lang.String r0 = r0.replace(r8, r3)     // Catch: java.lang.Throwable -> L4be
            java.lang.String r3 = "\\u"
            java.lang.String r5 = "\\u005Cu"
            java.lang.String r0 = r0.replace(r3, r5)     // Catch: java.lang.Throwable -> L4be
            java.nio.file.Path r3 = r12.toPath()     // Catch: java.lang.Throwable -> L4be
            java.lang.String r5 = r1.encoding     // Catch: java.lang.Throwable -> L4be
            if (r5 == 0) goto L5fa
            byte[] r0 = r0.getBytes(r5)     // Catch: java.lang.Throwable -> L4be
        L5f8:
            r9 = 0
            goto L5ff
        L5fa:
            byte[] r0 = r0.getBytes()     // Catch: java.lang.Throwable -> L4be
            goto L5f8
        L5ff:
            java.nio.file.OpenOption[] r5 = new java.nio.file.OpenOption[r9]     // Catch: java.lang.Throwable -> L4be
            java.nio.file.Files.write(r3, r0, r5)     // Catch: java.lang.Throwable -> L4be
            r3 = r6
            r5 = r25
            goto L622
        L608:
            r34 = r0
            r35 = r3
            r19 = r10
            r3 = r18
            r14 = r22
            r11 = r24
            r13 = r32
            r16 = 1
            r18 = r7
            if (r5 == 0) goto L621
            java.lang.String r0 = r5.text     // Catch: java.lang.Throwable -> L4be
            r4.append(r0)     // Catch: java.lang.Throwable -> L4be
        L621:
            r5 = r6
        L622:
            r0 = r34
            r24 = r11
            r32 = r13
            r22 = r14
            r7 = r18
            r10 = r19
            r18 = r3
            r3 = r35
            goto L4cd
        L634:
            if (r5 == 0) goto L63b
            java.lang.String r0 = r5.text     // Catch: java.lang.Throwable -> L4be
            r4.append(r0)     // Catch: java.lang.Throwable -> L4be
        L63b:
            java.lang.String r0 = "\n}\n"
            java.io.Writer r0 = r4.append(r0)     // Catch: java.lang.Throwable -> L4be
            r0.close()     // Catch: java.lang.Throwable -> L4be
            r4.close()
            r9 = 0
            java.io.File[] r0 = new java.io.File[r9]
            java.lang.Object[] r0 = r2.toArray(r0)
            java.io.File[] r0 = (java.io.File[]) r0
            return r0
        L651:
            r4.close()     // Catch: java.lang.Throwable -> L655
            goto L659
        L655:
            r0 = move-exception
            r1.addSuppressed(r0)
        L659:
            throw r1
    }

    public java.io.File[] parse(java.lang.String r2, java.lang.String[] r3, java.lang.Class r4) throws java.io.IOException, org.bytedeco.javacpp.tools.ParserException {
            r1 = this;
            java.io.File r0 = new java.io.File
            r0.<init>(r2)
            java.io.File[] r1 = r1.parse(r0, r3, r4)
            return r1
    }

    public org.bytedeco.javacpp.tools.TemplateMap template(org.bytedeco.javacpp.tools.Context r10) throws org.bytedeco.javacpp.tools.ParserException {
            r9 = this;
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r9.tokens
            org.bytedeco.javacpp.tools.Token r0 = r0.get()
            org.bytedeco.javacpp.tools.Token r1 = org.bytedeco.javacpp.tools.Token.TEMPLATE
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            boolean r0 = r0.match(r1)
            r1 = 0
            if (r0 != 0) goto L14
            return r1
        L14:
            org.bytedeco.javacpp.tools.TemplateMap r0 = new org.bytedeco.javacpp.tools.TemplateMap
            org.bytedeco.javacpp.tools.TemplateMap r2 = r10.templateMap
            r0.<init>(r2)
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r9.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.next()
            r3 = 60
            java.lang.Character r4 = java.lang.Character.valueOf(r3)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r2.expect(r4)
        L2e:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r9.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.next()
            org.bytedeco.javacpp.tools.Token r4 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            boolean r4 = r2.match(r4)
            if (r4 != 0) goto L194
            org.bytedeco.javacpp.tools.Token r4 = org.bytedeco.javacpp.tools.Token.CLASS
            org.bytedeco.javacpp.tools.Token r5 = org.bytedeco.javacpp.tools.Token.TYPENAME
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5}
            boolean r4 = r2.match(r4)
            r5 = 5
            if (r4 == 0) goto L9e
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r9.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.next()
            java.lang.String r6 = "..."
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            boolean r6 = r4.match(r6)
            if (r6 == 0) goto L6a
            r4 = 1
            r0.variadic = r4
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r9.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.next()
        L6a:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            boolean r5 = r4.match(r5)
            if (r5 == 0) goto L88
            java.lang.String r2 = r4.value
            org.bytedeco.javacpp.tools.Type r4 = r0.get(r2)
            r0.put(r2, r4)
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r9.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.next()
            goto Ldf
        L88:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "typename arg"
            r4.<init>(r5)
            int r5 = r0.size()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r0.put(r4, r1)
            goto Ldf
        L9e:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            boolean r4 = r2.match(r4)
            if (r4 == 0) goto Ldf
            org.bytedeco.javacpp.tools.Type r4 = r9.type(r10)
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r9.tokens
            org.bytedeco.javacpp.tools.Token r6 = r6.get()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            boolean r5 = r6.match(r5)
            if (r5 == 0) goto Ld4
            java.lang.String r2 = r6.value
            org.bytedeco.javacpp.tools.Type r4 = r0.get(r2)
            r0.put(r2, r4)
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r9.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.next()
            goto Ldf
        Ld4:
            if (r4 == 0) goto Ldf
            java.lang.String r4 = r4.cppName
            org.bytedeco.javacpp.tools.Type r5 = r0.get(r4)
            r0.put(r4, r5)
        Ldf:
            r4 = 44
            java.lang.Character r5 = java.lang.Character.valueOf(r4)
            r6 = 62
            java.lang.Character r7 = java.lang.Character.valueOf(r6)
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r7}
            boolean r5 = r2.match(r5)
            if (r5 != 0) goto L151
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r9.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            r5 = 0
        Lfc:
            org.bytedeco.javacpp.tools.Token r7 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            boolean r7 = r2.match(r7)
            if (r7 != 0) goto L151
            if (r5 != 0) goto L11d
            java.lang.Character r7 = java.lang.Character.valueOf(r4)
            java.lang.Character r8 = java.lang.Character.valueOf(r6)
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r8}
            boolean r7 = r2.match(r7)
            if (r7 == 0) goto L11d
            goto L151
        L11d:
            java.lang.Character r7 = java.lang.Character.valueOf(r3)
            r8 = 40
            java.lang.Character r8 = java.lang.Character.valueOf(r8)
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r8}
            boolean r7 = r2.match(r7)
            if (r7 == 0) goto L134
            int r5 = r5 + 1
            goto L14a
        L134:
            java.lang.Character r7 = java.lang.Character.valueOf(r6)
            r8 = 41
            java.lang.Character r8 = java.lang.Character.valueOf(r8)
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r8}
            boolean r2 = r2.match(r7)
            if (r2 == 0) goto L14a
            int r5 = r5 + (-1)
        L14a:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r9.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.next()
            goto Lfc
        L151:
            java.lang.Character r4 = java.lang.Character.valueOf(r4)
            java.lang.Character r5 = java.lang.Character.valueOf(r6)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5}
            org.bytedeco.javacpp.tools.Token r2 = r2.expect(r4)
            java.lang.Character r4 = java.lang.Character.valueOf(r6)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            boolean r2 = r2.match(r4)
            if (r2 == 0) goto L2e
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r9.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.next()
            org.bytedeco.javacpp.tools.Token r4 = org.bytedeco.javacpp.tools.Token.TEMPLATE
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            boolean r2 = r2.match(r4)
            if (r2 == 0) goto L194
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r9.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.next()
            java.lang.Character r4 = java.lang.Character.valueOf(r3)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r2.expect(r4)
            goto L2e
        L194:
            return r0
    }

    public org.bytedeco.javacpp.tools.Type[] templateArguments(org.bytedeco.javacpp.tools.Context r18) throws org.bytedeco.javacpp.tools.ParserException {
            r17 = this;
            r0 = r17
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            r2 = 60
            java.lang.Character r2 = java.lang.Character.valueOf(r2)
            java.lang.Object[] r3 = new java.lang.Object[]{r2}
            boolean r1 = r1.match(r3)
            if (r1 != 0) goto L1a
            r0 = 0
            return r0
        L1a:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L1f:
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.next()
            org.bytedeco.javacpp.tools.Token r4 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            boolean r4 = r3.match(r4)
            r5 = 0
            if (r4 != 0) goto L227
            r4 = 62
            java.lang.Character r6 = java.lang.Character.valueOf(r4)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            boolean r3 = r3.match(r6)
            if (r3 == 0) goto L44
            goto L227
        L44:
            org.bytedeco.javacpp.tools.Type r3 = r17.type(r18)
            r1.add(r3)
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            org.bytedeco.javacpp.tools.Token r6 = r6.get()
            r7 = 40
            java.lang.Character r8 = java.lang.Character.valueOf(r7)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            boolean r8 = r6.match(r8)
            java.lang.String r9 = "*"
            if (r8 == 0) goto L116
            r8 = r18
            org.bytedeco.javacpp.tools.Parameters r10 = r0.parameters(r8, r5, r5)
            if (r10 == 0) goto L113
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r11 = r3.cppName
            java.lang.String r12 = "("
            java.lang.String r6 = J3.B.a(r6, r11, r12)
            r3.cppName = r6
            org.bytedeco.javacpp.tools.Declarator[] r6 = r10.declarators
            int r10 = r6.length
            java.lang.String r11 = ""
            r12 = r5
        L80:
            if (r12 >= r10) goto Le6
            r13 = r6[r12]
            if (r13 == 0) goto Ldf
            org.bytedeco.javacpp.tools.Type r14 = r13.type
            java.lang.String r15 = r14.cppName
            boolean r14 = r14.constValue
            if (r14 == 0) goto L9a
            java.lang.String r14 = "const "
            boolean r16 = r15.startsWith(r14)
            if (r16 != 0) goto L9a
            java.lang.String r15 = r14.concat(r15)
        L9a:
            r16 = r4
            r14 = r5
        L9d:
            int r4 = r13.indirections
            if (r14 >= r4) goto La8
            java.lang.String r15 = A.c.d(r15, r9)
            int r14 = r14 + 1
            goto L9d
        La8:
            boolean r4 = r13.reference
            if (r4 == 0) goto Lb2
            java.lang.String r4 = "&"
            java.lang.String r15 = A.c.d(r15, r4)
        Lb2:
            boolean r4 = r13.rvalue
            if (r4 == 0) goto Lbc
            java.lang.String r4 = "&&"
            java.lang.String r15 = A.c.d(r15, r4)
        Lbc:
            org.bytedeco.javacpp.tools.Type r4 = r13.type
            boolean r4 = r4.constPointer
            if (r4 == 0) goto Lce
            java.lang.String r4 = " const"
            boolean r13 = r15.endsWith(r4)
            if (r13 != 0) goto Lce
            java.lang.String r15 = r15.concat(r4)
        Lce:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r13 = r3.cppName
            java.lang.String r4 = F9.k.c(r4, r13, r11, r15)
            r3.cppName = r4
            java.lang.String r4 = ","
            r11 = r4
            goto Le1
        Ldf:
            r16 = r4
        Le1:
            int r12 = r12 + 1
            r4 = r16
            goto L80
        Le6:
            r16 = r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = r3.cppName
            java.lang.String r10 = ")"
            java.lang.String r4 = J3.B.a(r4, r6, r10)
            r3.cppName = r4
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r6 = r4.get()
            java.lang.Object[] r4 = new java.lang.Object[]{r2}
            boolean r4 = r6.match(r4)
            if (r4 == 0) goto L119
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            r4.next()
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r6 = r4.get()
            goto L119
        L113:
            r16 = r4
            goto L119
        L116:
            r8 = r18
            goto L113
        L119:
            r4 = 44
            java.lang.Character r10 = java.lang.Character.valueOf(r4)
            java.lang.Character r11 = java.lang.Character.valueOf(r16)
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r11}
            boolean r10 = r6.match(r10)
            if (r10 != 0) goto L209
            if (r3 == 0) goto L209
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            org.bytedeco.javacpp.tools.Token r6 = r6.get()
            r10 = r5
        L136:
            org.bytedeco.javacpp.tools.Token r11 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            boolean r11 = r6.match(r11)
            if (r11 != 0) goto L1e4
            if (r10 != 0) goto L158
            java.lang.Character r11 = java.lang.Character.valueOf(r4)
            java.lang.Character r12 = java.lang.Character.valueOf(r16)
            java.lang.Object[] r11 = new java.lang.Object[]{r11, r12}
            boolean r11 = r6.match(r11)
            if (r11 == 0) goto L158
            goto L1e4
        L158:
            java.lang.Character r11 = java.lang.Character.valueOf(r7)
            java.lang.Object[] r11 = new java.lang.Object[]{r2, r11}
            boolean r11 = r6.match(r11)
            if (r11 == 0) goto L169
            int r10 = r10 + 1
            goto L195
        L169:
            java.lang.Character r11 = java.lang.Character.valueOf(r16)
            r12 = 41
            java.lang.Character r12 = java.lang.Character.valueOf(r12)
            java.lang.Object[] r11 = new java.lang.Object[]{r11, r12}
            boolean r11 = r6.match(r11)
            if (r11 == 0) goto L195
            int r10 = r10 + (-1)
            org.bytedeco.javacpp.tools.TokenIndexer r11 = r0.tokens
            r12 = 1
            org.bytedeco.javacpp.tools.Token r11 = r11.get(r12)
            java.lang.Object[] r12 = new java.lang.Object[]{r2}
            boolean r11 = r11.match(r12)
            if (r11 == 0) goto L195
            org.bytedeco.javacpp.tools.TokenIndexer r11 = r0.tokens
            r11.next()
        L195:
            r11 = r5
        L196:
            int r12 = r3.indirections
            if (r11 >= r12) goto L1aa
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = r3.cppName
            java.lang.String r12 = J3.B.a(r12, r13, r9)
            r3.cppName = r12
            int r11 = r11 + 1
            goto L196
        L1aa:
            r3.indirections = r5
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = r3.cppName
            r11.append(r12)
            r11.append(r6)
            java.lang.String r11 = r11.toString()
            r3.cppName = r11
            org.bytedeco.javacpp.tools.Token r11 = org.bytedeco.javacpp.tools.Token.CONST
            org.bytedeco.javacpp.tools.Token r12 = org.bytedeco.javacpp.tools.Token.__CONST
            java.lang.Object[] r11 = new java.lang.Object[]{r11, r12}
            boolean r6 = r6.match(r11)
            if (r6 == 0) goto L1dc
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r11 = r3.cppName
            java.lang.String r12 = " "
            java.lang.String r6 = J3.B.a(r6, r11, r12)
            r3.cppName = r6
        L1dc:
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            org.bytedeco.javacpp.tools.Token r6 = r6.next()
            goto L136
        L1e4:
            java.lang.String r7 = r3.cppName
            boolean r7 = r7.endsWith(r9)
            if (r7 == 0) goto L209
            java.lang.String r7 = "PointerPointer"
            r3.javaName = r7
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r9 = r3.annotations
            r7.append(r9)
            java.lang.String r9 = "@Cast(\""
            r7.append(r9)
            java.lang.String r9 = r3.cppName
            java.lang.String r10 = "*\") "
            java.lang.String r7 = J3.B.a(r7, r9, r10)
            r3.annotations = r7
        L209:
            java.lang.Character r3 = java.lang.Character.valueOf(r4)
            java.lang.Character r4 = java.lang.Character.valueOf(r16)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}
            org.bytedeco.javacpp.tools.Token r3 = r6.expect(r3)
            java.lang.Character r4 = java.lang.Character.valueOf(r16)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            boolean r3 = r3.match(r4)
            if (r3 == 0) goto L1f
        L227:
            org.bytedeco.javacpp.tools.Type[] r0 = new org.bytedeco.javacpp.tools.Type[r5]
            java.lang.Object[] r0 = r1.toArray(r0)
            org.bytedeco.javacpp.tools.Type[] r0 = (org.bytedeco.javacpp.tools.Type[]) r0
            return r0
    }

    public java.lang.String translate(java.lang.String r7) {
            r6 = this;
            org.bytedeco.javacpp.tools.InfoMap r0 = r6.infoMap
            org.bytedeco.javacpp.tools.Info r0 = r0.getFirst(r7)
            r1 = 0
            if (r0 == 0) goto L13
            java.lang.String[] r0 = r0.javaNames
            if (r0 == 0) goto L13
            int r2 = r0.length
            if (r2 <= 0) goto L13
            r6 = r0[r1]
            return r6
        L13:
            java.lang.String r0 = "::"
            int r0 = r7.lastIndexOf(r0)
            if (r0 < 0) goto L69
            org.bytedeco.javacpp.tools.InfoMap r2 = r6.infoMap
            java.lang.String r3 = r7.substring(r1, r0)
            org.bytedeco.javacpp.tools.Info r2 = r2.getFirst(r3)
            int r0 = r0 + 2
            java.lang.String r0 = r7.substring(r0)
            if (r2 == 0) goto L41
            java.lang.String[] r3 = r2.pointerTypes
            if (r3 == 0) goto L41
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String[] r2 = r2.pointerTypes
            r2 = r2[r1]
            java.lang.String r3 = "."
            java.lang.String r7 = F9.k.c(r7, r2, r3, r0)
            goto L69
        L41:
            int r2 = r0.length()
            if (r2 <= 0) goto L69
            char r2 = r0.charAt(r1)
            boolean r2 = java.lang.Character.isJavaIdentifierStart(r2)
            if (r2 == 0) goto L69
            char[] r2 = r0.toCharArray()
            int r3 = r2.length
            r4 = r1
        L57:
            if (r4 >= r3) goto L66
            char r5 = r2[r4]
            boolean r5 = java.lang.Character.isJavaIdentifierPart(r5)
            if (r5 != 0) goto L63
            r0 = 0
            goto L66
        L63:
            int r4 = r4 + 1
            goto L57
        L66:
            if (r0 == 0) goto L69
            r7 = r0
        L69:
            r0 = 40
            int r0 = r7.lastIndexOf(r0)
            r2 = 41
            int r2 = r7.indexOf(r2, r0)
            if (r0 < 0) goto Lad
            if (r0 >= r2) goto Lad
            org.bytedeco.javacpp.tools.InfoMap r6 = r6.infoMap
            int r0 = r0 + 1
            java.lang.String r3 = r7.substring(r0, r2)
            org.bytedeco.javacpp.tools.Info r6 = r6.getFirst(r3)
            if (r6 == 0) goto Lad
            java.lang.String[] r3 = r6.valueTypes
            if (r3 == 0) goto Lad
            int r3 = r3.length
            if (r3 <= 0) goto Lad
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r0 = r7.substring(r1, r0)
            r3.append(r0)
            java.lang.String[] r6 = r6.valueTypes
            r6 = r6[r1]
            r3.append(r6)
            java.lang.String r6 = r7.substring(r2)
            r3.append(r6)
            java.lang.String r6 = r3.toString()
            return r6
        Lad:
            return r7
    }

    public org.bytedeco.javacpp.tools.Type type(org.bytedeco.javacpp.tools.Context r2) throws org.bytedeco.javacpp.tools.ParserException {
            r1 = this;
            r0 = 0
            org.bytedeco.javacpp.tools.Type r1 = r1.type(r2, r0)
            return r1
    }

    public org.bytedeco.javacpp.tools.Type type(org.bytedeco.javacpp.tools.Context r46, boolean r47) throws org.bytedeco.javacpp.tools.ParserException {
            r45 = this;
            r0 = r45
            r1 = r46
            org.bytedeco.javacpp.tools.Type r2 = new org.bytedeco.javacpp.tools.Type
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        Le:
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.get()
            org.bytedeco.javacpp.tools.Token r5 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            boolean r5 = r4.match(r5)
            java.lang.String r8 = " "
            java.lang.String r9 = "&&"
            java.lang.String r10 = "&"
            java.lang.String r11 = ""
            java.lang.String r13 = "*"
            java.lang.String r14 = "const "
            java.lang.String r15 = "::"
            r16 = 41
            java.lang.String r6 = " const"
            r17 = 5
            r7 = 0
            r18 = 40
            if (r5 != 0) goto L62
            java.lang.Object[] r5 = new java.lang.Object[]{r15}
            boolean r5 = r4.match(r5)
            if (r5 == 0) goto L7b
            org.bytedeco.javacpp.tools.InfoMap r5 = r0.infoMap
            java.lang.String r12 = r2.cppName
            org.bytedeco.javacpp.tools.Info r5 = r5.getFirst(r12, r7)
            if (r5 == 0) goto L66
            java.lang.String[] r5 = r5.pointerTypes
            if (r5 == 0) goto L66
            int r5 = r5.length
            if (r5 <= 0) goto L66
            java.lang.String r5 = r2.cppName
            boolean r5 = r5.contains(r15)
            if (r5 != 0) goto L66
            java.lang.String r5 = r4.spacing
            int r5 = r5.length()
            if (r5 <= 0) goto L66
        L62:
            r28 = r6
            goto L51c
        L66:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r2.cppName
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r2.cppName = r4
            goto L4fd
        L7b:
            org.bytedeco.javacpp.tools.Token r5 = org.bytedeco.javacpp.tools.Token.DECLTYPE
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            boolean r5 = r4.match(r5)
            if (r5 == 0) goto L111
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r12 = r2.cppName
            r5.append(r12)
            java.lang.String r4 = r4.toString()
            r5.append(r4)
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.next()
            java.lang.Character r12 = java.lang.Character.valueOf(r18)
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            org.bytedeco.javacpp.tools.Token r4 = r4.expect(r12)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r2.cppName = r4
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.next()
            r5 = 1
        Lba:
            org.bytedeco.javacpp.tools.Token r12 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            boolean r12 = r4.match(r12)
            if (r12 != 0) goto L108
            java.lang.Character r12 = java.lang.Character.valueOf(r18)
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            boolean r12 = r4.match(r12)
            if (r12 == 0) goto Ld7
            int r5 = r5 + 1
            goto Le7
        Ld7:
            java.lang.Character r12 = java.lang.Character.valueOf(r16)
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            boolean r12 = r4.match(r12)
            if (r12 == 0) goto Le7
            int r5 = r5 + (-1)
        Le7:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r20 = r7
            java.lang.String r7 = r2.cppName
            r12.append(r7)
            r12.append(r4)
            java.lang.String r4 = r12.toString()
            r2.cppName = r4
            if (r5 != 0) goto Lff
            goto L10a
        Lff:
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.next()
            r7 = r20
            goto Lba
        L108:
            r20 = r7
        L10a:
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            r4.next()
            goto L62
        L111:
            r20 = r7
            r5 = 60
            java.lang.Character r7 = java.lang.Character.valueOf(r5)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            boolean r7 = r4.match(r7)
            if (r7 == 0) goto L25b
            org.bytedeco.javacpp.tools.Type[] r4 = r45.templateArguments(r46)
            r2.arguments = r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r2.cppName
            java.lang.String r7 = "<"
            java.lang.String r4 = J3.B.a(r4, r5, r7)
            r2.cppName = r4
            org.bytedeco.javacpp.tools.Type[] r4 = r2.arguments
            int r5 = r4.length
            r7 = r20
        L13d:
            if (r7 >= r5) goto L23a
            r8 = r4[r7]
            if (r8 != 0) goto L14b
            r16 = r4
            r17 = r5
            r19 = r7
            goto L22e
        L14b:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r15 = r2.cppName
            java.lang.String r11 = J3.B.a(r12, r15, r11)
            r2.cppName = r11
            org.bytedeco.javacpp.tools.InfoMap r11 = r0.infoMap
            java.lang.String r12 = r8.cppName
            org.bytedeco.javacpp.tools.Info r11 = r11.getFirst(r12)
            if (r11 == 0) goto L16c
            java.lang.String[] r11 = r11.cppTypes
            if (r11 == 0) goto L16c
            int r12 = r11.length
            if (r12 <= 0) goto L16c
            r11 = r11[r20]
            goto L16e
        L16c:
            java.lang.String r11 = r8.cppName
        L16e:
            boolean r12 = r8.constValue
            if (r12 == 0) goto L17c
            boolean r12 = r11.startsWith(r14)
            if (r12 != 0) goto L17c
            java.lang.String r11 = r14.concat(r11)
        L17c:
            r12 = r18
            int r15 = r11.indexOf(r12)
            r16 = r4
            r12 = r20
        L186:
            int r4 = r8.indirections
            if (r12 >= r4) goto L1c0
            if (r15 < 0) goto L1ae
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r17 = r5
            r19 = r7
            r5 = r20
            java.lang.String r7 = r11.substring(r5, r15)
            r4.append(r7)
            r4.append(r13)
            java.lang.String r5 = r11.substring(r15)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
        L1ac:
            r11 = r4
            goto L1b7
        L1ae:
            r17 = r5
            r19 = r7
            java.lang.String r4 = A.c.d(r11, r13)
            goto L1ac
        L1b7:
            int r12 = r12 + 1
            r5 = r17
            r7 = r19
            r20 = 0
            goto L186
        L1c0:
            r17 = r5
            r19 = r7
            boolean r4 = r8.reference
            if (r4 == 0) goto L1ea
            if (r15 < 0) goto L1e6
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r5 = 0
            java.lang.String r7 = r11.substring(r5, r15)
            r4.append(r7)
            r4.append(r10)
            java.lang.String r5 = r11.substring(r15)
            r4.append(r5)
            java.lang.String r11 = r4.toString()
            goto L1ea
        L1e6:
            java.lang.String r11 = A.c.d(r11, r10)
        L1ea:
            boolean r4 = r8.rvalue
            if (r4 == 0) goto L210
            if (r15 < 0) goto L20c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r5 = 0
            java.lang.String r7 = r11.substring(r5, r15)
            r4.append(r7)
            r4.append(r9)
            java.lang.String r5 = r11.substring(r15)
            r4.append(r5)
            java.lang.String r11 = r4.toString()
            goto L210
        L20c:
            java.lang.String r11 = A.c.d(r11, r9)
        L210:
            boolean r4 = r8.constPointer
            if (r4 == 0) goto L21e
            boolean r4 = r11.endsWith(r6)
            if (r4 != 0) goto L21e
            java.lang.String r11 = r11.concat(r6)
        L21e:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r2.cppName
            java.lang.String r4 = J3.B.a(r4, r5, r11)
            r2.cppName = r4
            java.lang.String r4 = ","
            r11 = r4
        L22e:
            int r7 = r19 + 1
            r4 = r16
            r5 = r17
            r18 = 40
            r20 = 0
            goto L13d
        L23a:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r2.cppName
            r4.append(r5)
            java.lang.String r5 = r2.cppName
            java.lang.String r6 = ">"
            boolean r5 = r5.endsWith(r6)
            if (r5 == 0) goto L250
            java.lang.String r6 = " >"
        L250:
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            r2.cppName = r4
            goto L4fd
        L25b:
            org.bytedeco.javacpp.tools.Token r7 = org.bytedeco.javacpp.tools.Token.CONST
            org.bytedeco.javacpp.tools.Token r12 = org.bytedeco.javacpp.tools.Token.__CONST
            r21 = r5
            org.bytedeco.javacpp.tools.Token r5 = org.bytedeco.javacpp.tools.Token.CONSTEXPR
            r28 = r6
            java.lang.Object[] r6 = new java.lang.Object[]{r7, r12, r5}
            boolean r6 = r4.match(r6)
            if (r6 == 0) goto L299
            java.lang.String r6 = r2.cppName
            java.lang.String r6 = org.bytedeco.javacpp.tools.Templates.strip(r6)
            java.lang.String r6 = r6.trim()
            boolean r6 = r6.contains(r8)
            if (r6 == 0) goto L283
            boolean r6 = r2.simple
            if (r6 == 0) goto L285
        L283:
            r6 = 1
            goto L289
        L285:
            r6 = 1
            r2.constPointer = r6
            goto L28b
        L289:
            r2.constValue = r6
        L28b:
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            boolean r4 = r4.match(r5)
            if (r4 == 0) goto L4fd
            r2.constExpr = r6
            goto L4fd
        L299:
            r6 = 1
            r22 = 42
            java.lang.Character r19 = java.lang.Character.valueOf(r22)
            r23 = r6
            java.lang.Object[] r6 = new java.lang.Object[]{r19}
            boolean r6 = r4.match(r6)
            if (r6 == 0) goto L2b9
            int r4 = r2.indirections
            int r4 = r4 + 1
            r2.indirections = r4
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            r4.next()
            goto L51c
        L2b9:
            r6 = 38
            java.lang.Character r19 = java.lang.Character.valueOf(r6)
            r24 = r6
            java.lang.Object[] r6 = new java.lang.Object[]{r19}
            boolean r6 = r4.match(r6)
            if (r6 == 0) goto L2d6
            r6 = r23
            r2.reference = r6
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            r4.next()
            goto L51c
        L2d6:
            java.lang.Object[] r6 = new java.lang.Object[]{r9}
            boolean r6 = r4.match(r6)
            if (r6 == 0) goto L2ea
            r6 = 1
            r2.rvalue = r6
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            r4.next()
            goto L51c
        L2ea:
            r6 = 126(0x7e, float:1.77E-43)
            java.lang.Character r6 = java.lang.Character.valueOf(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            boolean r6 = r4.match(r6)
            r26 = r5
            java.lang.String r5 = "~"
            if (r6 == 0) goto L310
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = r2.cppName
            java.lang.String r4 = J3.B.a(r4, r6, r5)
            r2.cppName = r4
            r6 = 1
            r2.destructor = r6
            goto L4fd
        L310:
            r6 = 1
            org.bytedeco.javacpp.tools.Token r19 = org.bytedeco.javacpp.tools.Token.STATIC
            java.lang.Object[] r6 = new java.lang.Object[]{r19}
            boolean r6 = r4.match(r6)
            if (r6 == 0) goto L322
            r6 = 1
            r2.staticMember = r6
            goto L4fd
        L322:
            r6 = 1
            org.bytedeco.javacpp.tools.Token r19 = org.bytedeco.javacpp.tools.Token.OPERATOR
            java.lang.Object[] r6 = new java.lang.Object[]{r19}
            boolean r6 = r4.match(r6)
            if (r6 == 0) goto L36a
            java.lang.String r4 = r2.cppName
            int r4 = r4.length()
            if (r4 != 0) goto L341
            r6 = 1
            r2.operator = r6
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            r4.next()
            goto Le
        L341:
            r6 = 1
            java.lang.String r4 = r2.cppName
            boolean r4 = r4.endsWith(r15)
            if (r4 == 0) goto L51c
            r2.operator = r6
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            r4.next()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r2.cppName
            r4.append(r5)
            java.lang.String r5 = r45.operator(r46)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r2.cppName = r4
            goto Le
        L36a:
            org.bytedeco.javacpp.tools.Token r6 = org.bytedeco.javacpp.tools.Token.USING
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            boolean r6 = r4.match(r6)
            if (r6 == 0) goto L37b
            r6 = 1
            r2.using = r6
            goto L4fd
        L37b:
            r6 = 1
            org.bytedeco.javacpp.tools.Token r19 = org.bytedeco.javacpp.tools.Token.FRIEND
            java.lang.Object[] r6 = new java.lang.Object[]{r19}
            boolean r6 = r4.match(r6)
            if (r6 == 0) goto L38d
            r6 = 1
            r2.friend = r6
            goto L4fd
        L38d:
            r6 = 1
            org.bytedeco.javacpp.tools.Token r19 = org.bytedeco.javacpp.tools.Token.TYPEDEF
            java.lang.Object[] r6 = new java.lang.Object[]{r19}
            boolean r6 = r4.match(r6)
            if (r6 == 0) goto L39f
            r6 = 1
            r2.typedef = r6
            goto L4fd
        L39f:
            r6 = 1
            org.bytedeco.javacpp.tools.Token r19 = org.bytedeco.javacpp.tools.Token.VIRTUAL
            java.lang.Object[] r6 = new java.lang.Object[]{r19}
            boolean r6 = r4.match(r6)
            if (r6 == 0) goto L3b1
            r6 = 1
            r2.virtual = r6
            goto L4fd
        L3b1:
            org.bytedeco.javacpp.tools.Token r29 = org.bytedeco.javacpp.tools.Token.ENUM
            org.bytedeco.javacpp.tools.Token r30 = org.bytedeco.javacpp.tools.Token.EXPLICIT
            org.bytedeco.javacpp.tools.Token r31 = org.bytedeco.javacpp.tools.Token.EXTERN
            org.bytedeco.javacpp.tools.Token r32 = org.bytedeco.javacpp.tools.Token.INLINE
            org.bytedeco.javacpp.tools.Token r33 = org.bytedeco.javacpp.tools.Token.CLASS
            org.bytedeco.javacpp.tools.Token r34 = org.bytedeco.javacpp.tools.Token.FINAL
            org.bytedeco.javacpp.tools.Token r35 = org.bytedeco.javacpp.tools.Token.INTERFACE
            org.bytedeco.javacpp.tools.Token r36 = org.bytedeco.javacpp.tools.Token.__INTERFACE
            org.bytedeco.javacpp.tools.Token r37 = org.bytedeco.javacpp.tools.Token.MUTABLE
            org.bytedeco.javacpp.tools.Token r38 = org.bytedeco.javacpp.tools.Token.NAMESPACE
            org.bytedeco.javacpp.tools.Token r39 = org.bytedeco.javacpp.tools.Token.STRUCT
            org.bytedeco.javacpp.tools.Token r40 = org.bytedeco.javacpp.tools.Token.UNION
            org.bytedeco.javacpp.tools.Token r41 = org.bytedeco.javacpp.tools.Token.TYPENAME
            org.bytedeco.javacpp.tools.Token r42 = org.bytedeco.javacpp.tools.Token.REGISTER
            org.bytedeco.javacpp.tools.Token r43 = org.bytedeco.javacpp.tools.Token.THREAD_LOCAL
            org.bytedeco.javacpp.tools.Token r44 = org.bytedeco.javacpp.tools.Token.VOLATILE
            java.lang.Object[] r6 = new java.lang.Object[]{r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44}
            boolean r6 = r4.match(r6)
            if (r6 == 0) goto L3e2
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            r4.next()
            goto Le
        L3e2:
            org.bytedeco.javacpp.tools.InfoMap r6 = r0.infoMap
            r23 = r7
            java.lang.String r7 = "basic/types"
            org.bytedeco.javacpp.tools.Info r6 = r6.getFirst(r7)
            java.lang.String[] r6 = r6.cppTypes
            boolean r6 = r4.match(r6)
            if (r6 == 0) goto L42c
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            r7 = 1
            org.bytedeco.javacpp.tools.Token r6 = r6.get(r7)
            java.lang.Character r7 = java.lang.Character.valueOf(r21)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            boolean r6 = r6.match(r7)
            if (r6 != 0) goto L42c
            java.lang.String r6 = r2.cppName
            int r6 = r6.length()
            if (r6 == 0) goto L415
            boolean r6 = r2.simple
            if (r6 == 0) goto L42c
        L415:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r2.cppName
            r5.append(r6)
            java.lang.String r4 = r4.value
            java.lang.String r4 = J3.B.a(r5, r4, r8)
            r2.cppName = r4
            r6 = 1
            r2.simple = r6
            goto L4fd
        L42c:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r17)
            java.lang.String r7 = "[["
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r7}
            boolean r6 = r4.match(r6)
            if (r6 == 0) goto L504
            org.bytedeco.javacpp.tools.TokenIndexer r6 = r0.tokens
            int r6 = r6.index
            r21 = r7
            org.bytedeco.javacpp.tools.Attribute r7 = r0.attribute()
            r25 = r12
            if (r7 == 0) goto L472
            boolean r12 = r7.annotation
            if (r12 != 0) goto L458
            java.lang.Object[] r12 = new java.lang.Object[]{r21}
            boolean r12 = r4.match(r12)
            if (r12 == 0) goto L472
        L458:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r2.annotations
            r4.append(r5)
            java.lang.String r5 = r7.javaName
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r2.annotations = r4
            r3.add(r7)
            goto Le
        L472:
            org.bytedeco.javacpp.tools.TokenIndexer r7 = r0.tokens
            r7.index = r6
            java.lang.String r6 = r2.cppName
            int r6 = r6.length()
            if (r6 == 0) goto L4e8
            java.lang.String r6 = r2.cppName
            boolean r6 = r6.endsWith(r15)
            if (r6 != 0) goto L4e8
            java.lang.String r6 = r2.cppName
            boolean r5 = r6.endsWith(r5)
            if (r5 == 0) goto L48f
            goto L4e8
        L48f:
            java.lang.String r5 = r2.cppName
            java.lang.String r6 = "::template"
            boolean r5 = r5.endsWith(r6)
            if (r5 == 0) goto L4b2
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r2.cppName
            r5.append(r6)
            r5.append(r8)
            java.lang.String r4 = r4.value
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r2.cppName = r4
            goto L4fd
        L4b2:
            org.bytedeco.javacpp.tools.InfoMap r4 = r0.infoMap
            org.bytedeco.javacpp.tools.TokenIndexer r5 = r0.tokens
            r6 = 1
            org.bytedeco.javacpp.tools.Token r5 = r5.get(r6)
            java.lang.String r5 = r5.value
            org.bytedeco.javacpp.tools.Info r4 = r4.getFirst(r5)
            if (r4 == 0) goto L4c7
            java.lang.String[] r4 = r4.annotations
            if (r4 != 0) goto L51c
        L4c7:
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.get(r6)
            java.lang.Character r21 = java.lang.Character.valueOf(r22)
            java.lang.Character r22 = java.lang.Character.valueOf(r24)
            r24 = r23
            java.lang.Integer r23 = java.lang.Integer.valueOf(r17)
            r27 = r34
            java.lang.Object[] r5 = new java.lang.Object[]{r21, r22, r23, r24, r25, r26, r27}
            boolean r4 = r4.match(r5)
            if (r4 != 0) goto L4fd
            goto L51c
        L4e8:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r2.cppName
            r5.append(r6)
            java.lang.String r4 = r4.value
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r2.cppName = r4
        L4fd:
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            r4.next()
            goto Le
        L504:
            r5 = 125(0x7d, float:1.75E-43)
            java.lang.Character r5 = java.lang.Character.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            boolean r4 = r4.match(r5)
            if (r4 == 0) goto L51c
            r6 = 1
            r2.anonymous = r6
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            r4.next()
        L51c:
            int r4 = r3.size()
            if (r4 <= 0) goto L52d
            r5 = 0
            org.bytedeco.javacpp.tools.Attribute[] r4 = new org.bytedeco.javacpp.tools.Attribute[r5]
            java.lang.Object[] r3 = r3.toArray(r4)
            org.bytedeco.javacpp.tools.Attribute[] r3 = (org.bytedeco.javacpp.tools.Attribute[]) r3
            r2.attributes = r3
        L52d:
            java.lang.String r3 = r2.cppName
            java.lang.String r3 = r3.trim()
            r2.cppName = r3
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.get()
            java.lang.String r4 = "..."
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            boolean r3 = r3.match(r4)
            r4 = 0
            if (r3 == 0) goto L59d
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            r1.next()
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            r18 = 40
            java.lang.Character r2 = java.lang.Character.valueOf(r18)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            boolean r1 = r1.match(r2)
            if (r1 == 0) goto L568
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r2.next()
        L568:
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            org.bytedeco.javacpp.tools.Token r2 = r2.get()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r17)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r2 = r2.match(r3)
            if (r2 == 0) goto L581
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r2.next()
        L581:
            if (r1 == 0) goto L59c
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            java.lang.Character r2 = java.lang.Character.valueOf(r16)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            boolean r1 = r1.match(r2)
            if (r1 == 0) goto L59c
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r0.tokens
            r0.next()
        L59c:
            return r4
        L59d:
            boolean r3 = r2.operator
            if (r3 == 0) goto L5d9
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.get()
        L5a7:
            org.bytedeco.javacpp.tools.Token r5 = org.bytedeco.javacpp.tools.Token.EOF
            r18 = 40
            java.lang.Character r6 = java.lang.Character.valueOf(r18)
            r7 = 59
            java.lang.Character r7 = java.lang.Character.valueOf(r7)
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6, r7}
            boolean r5 = r3.match(r5)
            if (r5 != 0) goto L5d9
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r2.cppName
            r5.append(r6)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r2.cppName = r3
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            org.bytedeco.javacpp.tools.Token r3 = r3.next()
            goto L5a7
        L5d9:
            java.lang.String r3 = r2.cppName
            boolean r3 = r3.endsWith(r13)
            if (r3 == 0) goto L5f1
            int r3 = r2.indirections
            r6 = 1
            int r3 = r3 + r6
            r2.indirections = r3
            java.lang.String r3 = r2.cppName
            r5 = 0
            java.lang.String r3 = J3.F.c(r6, r5, r3)
            r2.cppName = r3
            goto L5f3
        L5f1:
            r5 = 0
            r6 = 1
        L5f3:
            java.lang.String r3 = r2.cppName
            boolean r3 = r3.endsWith(r10)
            if (r3 == 0) goto L605
            r2.reference = r6
            java.lang.String r3 = r2.cppName
            java.lang.String r3 = J3.F.c(r6, r5, r3)
            r2.cppName = r3
        L605:
            java.lang.String r3 = r2.cppName
            boolean r3 = r3.endsWith(r9)
            r7 = 2
            if (r3 == 0) goto L618
            r2.rvalue = r6
            java.lang.String r3 = r2.cppName
            java.lang.String r3 = J3.F.c(r7, r5, r3)
            r2.cppName = r3
        L618:
            org.bytedeco.javacpp.tools.TemplateMap r3 = r1.templateMap
            if (r3 == 0) goto L6aa
            java.lang.String r3 = r2.cppName
            java.util.List r3 = org.bytedeco.javacpp.tools.Templates.splitNamespace(r3, r6)
            r2.cppName = r11
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r12 = r3.size()
            int r12 = r12 - r6
            r4 = r11
            r6 = 0
        L630:
            if (r6 >= r12) goto L67b
            org.bytedeco.javacpp.tools.TemplateMap r7 = r1.templateMap
            java.lang.Object r21 = r3.get(r6)
            r22 = r11
            r11 = r21
            java.lang.String r11 = (java.lang.String) r11
            org.bytedeco.javacpp.tools.Type r7 = r7.get(r11)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r21 = r8
            java.lang.String r8 = r2.cppName
            r11.append(r8)
            r11.append(r4)
            if (r7 == 0) goto L656
            java.lang.String r4 = r7.cppName
            goto L65c
        L656:
            java.lang.Object r4 = r3.get(r6)
            java.lang.String r4 = (java.lang.String) r4
        L65c:
            r11.append(r4)
            java.lang.String r4 = r11.toString()
            r2.cppName = r4
            if (r7 == 0) goto L672
            org.bytedeco.javacpp.tools.Type[] r4 = r7.arguments
            if (r4 == 0) goto L672
            java.util.List r4 = java.util.Arrays.asList(r4)
            r5.addAll(r4)
        L672:
            int r6 = r6 + 1
            r4 = r15
            r8 = r21
            r11 = r22
            r7 = 2
            goto L630
        L67b:
            r21 = r8
            r22 = r11
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = r2.cppName
            r4.append(r6)
            java.lang.Object r3 = r3.get(r12)
            java.lang.String r3 = (java.lang.String) r3
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.cppName = r3
            int r3 = r5.size()
            if (r3 <= 0) goto L6ae
            r3 = 0
            org.bytedeco.javacpp.tools.Type[] r4 = new org.bytedeco.javacpp.tools.Type[r3]
            java.lang.Object[] r3 = r5.toArray(r4)
            org.bytedeco.javacpp.tools.Type[] r3 = (org.bytedeco.javacpp.tools.Type[]) r3
            r2.arguments = r3
            goto L6ae
        L6aa:
            r21 = r8
            r22 = r11
        L6ae:
            java.lang.String r3 = r2.cppName
            boolean r3 = r3.startsWith(r14)
            r4 = 6
            r6 = 1
            if (r3 == 0) goto L6c2
            r2.constValue = r6
            java.lang.String r3 = r2.cppName
            java.lang.String r3 = r3.substring(r4)
            r2.cppName = r3
        L6c2:
            java.lang.String r3 = r2.cppName
            r5 = r28
            boolean r3 = r3.endsWith(r5)
            if (r3 == 0) goto L6d7
            r2.constPointer = r6
            java.lang.String r3 = r2.cppName
            r7 = 0
            java.lang.String r3 = J3.F.c(r4, r7, r3)
            r2.cppName = r3
        L6d7:
            java.lang.String r3 = r2.cppName
            boolean r3 = r3.endsWith(r13)
            if (r3 == 0) goto L6fe
            int r3 = r2.indirections
            int r3 = r3 + r6
            r2.indirections = r3
            boolean r3 = r2.reference
            if (r3 == 0) goto L6ec
            r3 = 0
            r2.constValue = r3
            goto L6f5
        L6ec:
            r3 = 0
            boolean r7 = r2.constValue
            if (r7 == 0) goto L6f5
            r2.constValue = r3
            r2.constPointer = r6
        L6f5:
            java.lang.String r7 = r2.cppName
            java.lang.String r7 = J3.F.c(r6, r3, r7)
            r2.cppName = r7
            goto L6ff
        L6fe:
            r3 = 0
        L6ff:
            java.lang.String r7 = r2.cppName
            boolean r7 = r7.endsWith(r10)
            if (r7 == 0) goto L711
            r2.reference = r6
            java.lang.String r7 = r2.cppName
            java.lang.String r7 = J3.F.c(r6, r3, r7)
            r2.cppName = r7
        L711:
            java.lang.String r7 = r2.cppName
            boolean r7 = r7.endsWith(r9)
            if (r7 == 0) goto L724
            r2.rvalue = r6
            java.lang.String r7 = r2.cppName
            r8 = 2
            java.lang.String r7 = J3.F.c(r8, r3, r7)
            r2.cppName = r7
        L724:
            java.lang.String r7 = r2.cppName
            boolean r7 = r7.endsWith(r5)
            if (r7 == 0) goto L736
            r2.constValue = r6
            java.lang.String r6 = r2.cppName
            java.lang.String r6 = J3.F.c(r4, r3, r6)
            r2.cppName = r6
        L736:
            java.lang.String r3 = r2.cppName
            java.lang.String[] r6 = r1.qualify(r3)
            if (r47 == 0) goto L76c
            int r7 = r6.length
            if (r7 <= 0) goto L76c
            boolean r3 = r2.constValue
            if (r3 == 0) goto L755
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r14)
            r7 = 0
            r8 = r6[r7]
            r3.append(r8)
            java.lang.String r3 = r3.toString()
            goto L758
        L755:
            r7 = 0
            r3 = r6[r7]
        L758:
            boolean r8 = r2.constPointer
            if (r8 == 0) goto L760
            java.lang.String r3 = A.c.d(r3, r5)
        L760:
            org.bytedeco.javacpp.tools.InfoMap r8 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r3 = r8.getFirst(r3, r7)
            r6 = r6[r7]
            r2.cppName = r6
            goto L7e4
        L76c:
            java.lang.String r7 = r1.cppName
            int r8 = r6.length
            r11 = 0
            r16 = 0
        L772:
            if (r11 >= r8) goto L7e2
            r12 = r6[r11]
            if (r7 == 0) goto L7ab
            java.lang.String r4 = org.bytedeco.javacpp.tools.Templates.strip(r7)
            r24 = r6
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r15)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            boolean r4 = r4.endsWith(r6)
            if (r4 == 0) goto L7ad
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r7)
            r4.append(r15)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            boolean r4 = r12.equals(r4)
            if (r4 == 0) goto L7ad
            r25 = r3
            goto L7da
        L7ab:
            r24 = r6
        L7ad:
            boolean r4 = r2.constValue
            if (r4 == 0) goto L7b6
            java.lang.String r4 = A.b.e(r14, r12)
            goto L7b7
        L7b6:
            r4 = r12
        L7b7:
            boolean r6 = r2.constPointer
            if (r6 == 0) goto L7bf
            java.lang.String r4 = A.c.d(r4, r5)
        L7bf:
            org.bytedeco.javacpp.tools.InfoMap r6 = r0.infoMap
            r25 = r3
            r3 = 0
            org.bytedeco.javacpp.tools.Info r6 = r6.getFirst(r4, r3)
            if (r6 == 0) goto L7ce
            r2.cppName = r12
            r3 = r6
            goto L7e4
        L7ce:
            org.bytedeco.javacpp.tools.InfoMap r3 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r3 = r3.getFirst(r4)
            if (r3 == 0) goto L7d8
            r2.cppName = r12
        L7d8:
            r16 = r6
        L7da:
            int r11 = r11 + 1
            r6 = r24
            r3 = r25
            r4 = 6
            goto L772
        L7e2:
            r3 = r16
        L7e4:
            if (r3 == 0) goto L7ff
            java.lang.String[] r4 = r3.cppTypes
            if (r4 == 0) goto L7ff
            int r6 = r4.length
            if (r6 <= 0) goto L7ff
            r20 = 0
            r4 = r4[r20]
            java.lang.String r6 = r2.cppName
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L7ff
            java.lang.String[] r4 = r3.cppTypes
            r4 = r4[r20]
            r2.cppName = r4
        L7ff:
            java.lang.String r4 = r2.cppName
            boolean r4 = r4.startsWith(r14)
            r6 = 1
            if (r4 == 0) goto L814
            r2.constValue = r6
            java.lang.String r4 = r2.cppName
            r7 = 6
            java.lang.String r4 = r4.substring(r7)
            r2.cppName = r4
            goto L815
        L814:
            r7 = 6
        L815:
            java.lang.String r4 = r2.cppName
            boolean r4 = r4.endsWith(r5)
            if (r4 == 0) goto L828
            r2.constPointer = r6
            java.lang.String r4 = r2.cppName
            r8 = 0
            java.lang.String r4 = J3.F.c(r7, r8, r4)
            r2.cppName = r4
        L828:
            java.lang.String r4 = r2.cppName
            boolean r4 = r4.endsWith(r13)
            if (r4 == 0) goto L845
            int r4 = r2.indirections
            int r4 = r4 + r6
            r2.indirections = r4
            boolean r4 = r2.reference
            r7 = 0
            if (r4 == 0) goto L83c
            r2.constValue = r7
        L83c:
            java.lang.String r4 = r2.cppName
            java.lang.String r4 = J3.F.c(r6, r7, r4)
            r2.cppName = r4
            goto L846
        L845:
            r7 = 0
        L846:
            java.lang.String r4 = r2.cppName
            boolean r4 = r4.endsWith(r10)
            if (r4 == 0) goto L858
            r2.reference = r6
            java.lang.String r4 = r2.cppName
            java.lang.String r4 = J3.F.c(r6, r7, r4)
            r2.cppName = r4
        L858:
            java.lang.String r4 = r2.cppName
            boolean r4 = r4.endsWith(r9)
            if (r4 == 0) goto L86b
            r2.rvalue = r6
            java.lang.String r4 = r2.cppName
            r8 = 2
            java.lang.String r4 = J3.F.c(r8, r7, r4)
            r2.cppName = r4
        L86b:
            java.lang.String r4 = r2.cppName
            boolean r4 = r4.endsWith(r5)
            if (r4 == 0) goto L87e
            r2.constValue = r6
            java.lang.String r4 = r2.cppName
            r5 = 6
            java.lang.String r4 = J3.F.c(r5, r7, r4)
            r2.cppName = r4
        L87e:
            java.lang.String r4 = r2.cppName
            java.util.List r4 = org.bytedeco.javacpp.tools.Templates.splitNamespace(r4)
            java.lang.String r5 = r2.cppName
            boolean r5 = org.bytedeco.javacpp.tools.Templates.notExists(r5)
            if (r5 == 0) goto L893
            java.lang.Object r4 = J3.C1366x.b(r6, r4)
            java.lang.String r4 = (java.lang.String) r4
            goto L895
        L893:
            java.lang.String r4 = r2.cppName
        L895:
            r2.javaName = r4
            if (r3 == 0) goto L8b3
            int r4 = r2.indirections
            if (r4 != 0) goto L8b6
            boolean r4 = r2.reference
            if (r4 != 0) goto L8b6
            java.lang.String[] r4 = r3.valueTypes
            if (r4 == 0) goto L8b6
            int r5 = r4.length
            if (r5 <= 0) goto L8b6
            r20 = 0
            r5 = r4[r20]
            r2.javaName = r5
            r2.javaNames = r4
            r6 = 1
            r2.value = r6
        L8b3:
            r20 = 0
            goto L8d5
        L8b6:
            java.lang.String[] r4 = r3.pointerTypes
            if (r4 == 0) goto L8c6
            int r5 = r4.length
            if (r5 <= 0) goto L8c6
            r20 = 0
            r5 = r4[r20]
            r2.javaName = r5
            r2.javaNames = r4
            goto L8d5
        L8c6:
            r20 = 0
            java.lang.String[] r4 = r3.javaNames
            if (r4 == 0) goto L8d5
            int r5 = r4.length
            if (r5 <= 0) goto L8d5
            r5 = r4[r20]
            r2.javaName = r5
            r2.javaNames = r4
        L8d5:
            boolean r4 = r2.operator
            if (r4 == 0) goto L986
            boolean r4 = r2.constValue
            if (r4 == 0) goto L8f0
            boolean r4 = r2.constExpr
            if (r4 != 0) goto L8f0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r2.annotations
            java.lang.String r6 = "@Const "
            java.lang.String r4 = J3.B.a(r4, r5, r6)
            r2.annotations = r4
        L8f0:
            int r4 = r2.indirections
            if (r4 != 0) goto L90c
            boolean r5 = r2.reference
            if (r5 != 0) goto L90c
            boolean r5 = r2.value
            if (r5 != 0) goto L90c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r2.annotations
            java.lang.String r6 = "@ByVal "
            java.lang.String r4 = J3.B.a(r4, r5, r6)
            r2.annotations = r4
            goto L925
        L90c:
            if (r4 != 0) goto L925
            boolean r4 = r2.reference
            if (r4 == 0) goto L925
            boolean r4 = r2.value
            if (r4 != 0) goto L925
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r2.annotations
            java.lang.String r6 = "@ByRef "
            java.lang.String r4 = J3.B.a(r4, r5, r6)
            r2.annotations = r4
        L925:
            if (r3 == 0) goto L94f
            boolean r4 = r3.cast
            if (r4 == 0) goto L94f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r2.annotations
            r4.append(r5)
            java.lang.String r5 = "@Cast(\""
            r4.append(r5)
            java.lang.String r5 = r2.cppName
            r4.append(r5)
            boolean r5 = r2.value
            if (r5 != 0) goto L945
            r5 = r13
            goto L947
        L945:
            r5 = r22
        L947:
            java.lang.String r6 = "\") "
            java.lang.String r4 = J3.B.a(r4, r5, r6)
            r2.annotations = r4
        L94f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r2.annotations
            r4.append(r5)
            java.lang.String r5 = "@Name(\"operator "
            r4.append(r5)
            boolean r5 = r2.constValue
            if (r5 == 0) goto L967
            boolean r5 = r2.constExpr
            if (r5 != 0) goto L967
            goto L969
        L967:
            r14 = r22
        L969:
            r4.append(r14)
            java.lang.String r5 = r2.cppName
            r4.append(r5)
            int r5 = r2.indirections
            if (r5 <= 0) goto L977
            r10 = r13
            goto L97e
        L977:
            boolean r5 = r2.reference
            if (r5 == 0) goto L97c
            goto L97e
        L97c:
            r10 = r22
        L97e:
            java.lang.String r5 = "\") "
            java.lang.String r4 = J3.B.a(r4, r10, r5)
            r2.annotations = r4
        L986:
            if (r3 == 0) goto L9a5
            java.lang.String[] r4 = r3.annotations
            if (r4 == 0) goto L9a5
            int r5 = r4.length
            r6 = r20
        L98f:
            if (r6 >= r5) goto L9a5
            r7 = r4[r6]
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = r2.annotations
            r10 = r21
            java.lang.String r7 = F9.k.c(r8, r9, r7, r10)
            r2.annotations = r7
            int r6 = r6 + 1
            goto L98f
        L9a5:
            java.lang.String r4 = r1.cppName
            if (r4 == 0) goto La31
            java.lang.String r4 = r2.javaName
            int r4 = r4.length()
            if (r4 <= 0) goto La31
            java.lang.String r4 = r2.cppName
            java.lang.String r4 = org.bytedeco.javacpp.tools.Templates.strip(r4)
            java.lang.String r5 = r1.cppName
            java.lang.String r5 = org.bytedeco.javacpp.tools.Templates.strip(r5)
            java.util.List r6 = org.bytedeco.javacpp.tools.Templates.splitNamespace(r4)
            java.util.List r7 = org.bytedeco.javacpp.tools.Templates.splitNamespace(r5)
            int r8 = r6.size()
            r9 = 1
            if (r8 != r9) goto L9d9
            int r8 = r7.size()
            if (r8 <= r9) goto L9d9
            java.lang.Object r5 = J3.C1366x.b(r9, r7)
            java.lang.String r5 = (java.lang.String) r5
            goto L9eb
        L9d9:
            int r8 = r6.size()
            if (r8 <= r9) goto L9eb
            int r7 = r7.size()
            if (r7 != r9) goto L9eb
            java.lang.Object r4 = J3.C1366x.b(r9, r6)
            java.lang.String r4 = (java.lang.String) r4
        L9eb:
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto La29
            boolean r4 = r2.destructor
            if (r4 != 0) goto La1f
            boolean r4 = r2.operator
            if (r4 != 0) goto La1f
            int r4 = r2.indirections
            if (r4 != 0) goto La1f
            boolean r4 = r2.reference
            if (r4 != 0) goto La1f
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            org.bytedeco.javacpp.tools.Token r4 = r4.get()
            r18 = 40
            java.lang.Character r5 = java.lang.Character.valueOf(r18)
            r6 = 58
            java.lang.Character r6 = java.lang.Character.valueOf(r6)
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}
            boolean r4 = r4.match(r5)
            if (r4 == 0) goto La1f
            r7 = r9
            goto La21
        La1f:
            r7 = r20
        La21:
            r2.constructor = r7
            if (r7 == 0) goto La29
            java.lang.String r4 = r1.cppName
            r2.cppName = r4
        La29:
            java.lang.String r4 = r2.javaName
            java.lang.String r1 = r1.shorten(r4)
            r2.javaName = r1
        La31:
            if (r3 == 0) goto La3e
            boolean r1 = r3.upcast
            if (r1 == 0) goto La3e
            java.util.Set<java.lang.String> r0 = r0.upcasts
            java.lang.String r1 = r2.javaName
            r0.add(r1)
        La3e:
            return r2
    }

    public boolean typedef(org.bytedeco.javacpp.tools.Context r18, org.bytedeco.javacpp.tools.DeclarationList r19) throws org.bytedeco.javacpp.tools.ParserException {
            r17 = this;
            r0 = r17
            r8 = r19
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            java.lang.String r9 = r1.spacing
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            org.bytedeco.javacpp.tools.Token r2 = org.bytedeco.javacpp.tools.Token.USING
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            boolean r1 = r1.match(r2)
            r11 = 1
            if (r1 == 0) goto L55
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get(r11)
            r2 = 5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            boolean r1 = r1.match(r2)
            if (r1 == 0) goto L55
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            r2 = 2
            org.bytedeco.javacpp.tools.Token r1 = r1.get(r2)
            r2 = 61
            java.lang.Character r2 = java.lang.Character.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            boolean r1 = r1.match(r2)
            if (r1 == 0) goto L55
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get(r11)
            java.lang.String r1 = r1.value
            r2 = r1
            goto L56
        L55:
            r2 = 0
        L56:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            org.bytedeco.javacpp.tools.Token r3 = org.bytedeco.javacpp.tools.Token.TYPEDEF
            java.lang.Object[] r4 = new java.lang.Object[]{r3}
            boolean r1 = r1.match(r4)
            r12 = 0
            if (r1 != 0) goto L7c
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get(r11)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r1 = r1.match(r3)
            if (r1 != 0) goto L7c
            if (r2 != 0) goto L7c
            return r12
        L7c:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            int r13 = r1.index
            r5 = r12
        L81:
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r5 >= r1) goto L38a
            org.bytedeco.javacpp.tools.Declaration r14 = new org.bytedeco.javacpp.tools.Declaration
            r14.<init>()
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            r1.index = r13
            r6 = 1
            r7 = 0
            r3 = -1
            r4 = 0
            r1 = r18
            org.bytedeco.javacpp.tools.Declarator r3 = r0.declarator(r1, r2, r3, r4, r5, r6, r7)
            if (r3 != 0) goto L9d
            goto L38a
        L9d:
            if (r2 == 0) goto La1
            r3.cppName = r2
        La1:
            org.bytedeco.javacpp.tools.Attribute r4 = r0.attribute()
            if (r4 != 0) goto Lac
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            r4.next()
        Lac:
            org.bytedeco.javacpp.tools.Type r4 = r3.type
            java.lang.String r4 = r4.cppName
            java.lang.String r6 = r3.cppName
            if (r6 != 0) goto Lb7
            r3.cppName = r4
            r6 = r4
        Lb7:
            java.lang.String r7 = r3.javaName
            if (r7 != 0) goto Lbf
            java.lang.String r7 = r3.cppName
            r3.javaName = r7
        Lbf:
            java.lang.String r7 = "::"
            int r15 = r6.lastIndexOf(r7)
            r16 = r12
            java.lang.String r12 = r1.namespace
            if (r12 == 0) goto Ld8
            if (r15 >= 0) goto Ld8
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r15 = r1.namespace
            java.lang.String r6 = F9.k.c(r12, r15, r7, r6)
        Ld8:
            org.bytedeco.javacpp.tools.InfoMap r7 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r7 = r7.getFirst(r6)
            org.bytedeco.javacpp.tools.Declaration r12 = r3.definition
            java.lang.String r15 = "@ByPtrPtr "
            if (r12 == 0) goto L171
            if (r2 == 0) goto Lf8
            java.lang.String r4 = r12.text
            java.lang.String r14 = r12.signature
            java.lang.String r4 = r4.replace(r14, r2)
            r12.text = r4
            org.bytedeco.javacpp.tools.Type r4 = r12.type
            r4.cppName = r2
            r4.javaName = r2
            r12.signature = r2
        Lf8:
            java.lang.String r4 = r3.javaName
            int r4 = r4.length()
            if (r4 <= 0) goto L11e
            java.lang.String r4 = r1.javaName
            if (r4 == 0) goto L11e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r14 = r1.javaName
            r4.append(r14)
            java.lang.String r14 = "."
            r4.append(r14)
            java.lang.String r14 = r3.javaName
            r4.append(r14)
            java.lang.String r4 = r4.toString()
            r3.javaName = r4
        L11e:
            if (r7 == 0) goto L128
            boolean r4 = r7.skip
            if (r4 != 0) goto L125
            goto L128
        L125:
            r14 = r12
            goto L35a
        L128:
            org.bytedeco.javacpp.tools.Info r4 = new org.bytedeco.javacpp.tools.Info
            if (r7 == 0) goto L139
            r4.<init>(r7)
            java.lang.String[] r6 = new java.lang.String[]{r6}
            org.bytedeco.javacpp.tools.Info r4 = r4.cppNames(r6)
        L137:
            r7 = r4
            goto L141
        L139:
            java.lang.String[] r6 = new java.lang.String[]{r6}
            r4.<init>(r6)
            goto L137
        L141:
            org.bytedeco.javacpp.tools.InfoMap r4 = r0.infoMap
            java.lang.String r6 = r3.javaName
            java.lang.String[] r6 = new java.lang.String[]{r6}
            org.bytedeco.javacpp.tools.Info r6 = r7.valueTypes(r6)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            int r10 = r3.indirections
            if (r10 <= 0) goto L157
            goto L159
        L157:
            java.lang.String r15 = ""
        L159:
            r14.append(r15)
            java.lang.String r3 = r3.javaName
            r14.append(r3)
            java.lang.String r3 = r14.toString()
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r6.pointerTypes(r3)
            r4.put(r3)
            goto L125
        L171:
            java.lang.String r10 = "void"
            boolean r10 = r4.equals(r10)
            if (r10 == 0) goto L234
            if (r7 == 0) goto L17f
            boolean r4 = r7.skip
            if (r4 != 0) goto L35a
        L17f:
            java.lang.String r4 = r3.javaName
            java.lang.String r10 = "Pointer"
            boolean r4 = r4.equals(r10)
            if (r4 != 0) goto L35a
            int r4 = r3.indirections
            if (r4 <= 0) goto L1db
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r10 = r14.text
            java.lang.String r12 = "@Namespace @Name(\"void\") "
            java.lang.String r4 = J3.B.a(r4, r10, r12)
            r14.text = r4
            org.bytedeco.javacpp.tools.Info r4 = new org.bytedeco.javacpp.tools.Info
            if (r7 == 0) goto L1ad
            r4.<init>(r7)
            java.lang.String[] r6 = new java.lang.String[]{r6}
            org.bytedeco.javacpp.tools.Info r4 = r4.cppNames(r6)
        L1ab:
            r7 = r4
            goto L1b5
        L1ad:
            java.lang.String[] r6 = new java.lang.String[]{r6}
            r4.<init>(r6)
            goto L1ab
        L1b5:
            org.bytedeco.javacpp.tools.InfoMap r4 = r0.infoMap
            java.lang.String r6 = r3.javaName
            java.lang.String[] r6 = new java.lang.String[]{r6}
            org.bytedeco.javacpp.tools.Info r6 = r7.valueTypes(r6)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r15)
            java.lang.String r12 = r3.javaName
            r10.append(r12)
            java.lang.String r10 = r10.toString()
            java.lang.String[] r10 = new java.lang.String[]{r10}
            org.bytedeco.javacpp.tools.Info r6 = r6.pointerTypes(r10)
            r4.put(r6)
            goto L1fc
        L1db:
            java.lang.String r4 = r1.namespace
            if (r4 == 0) goto L1fc
            java.lang.String r4 = r1.javaName
            if (r4 != 0) goto L1fc
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = r14.text
            r4.append(r6)
            java.lang.String r6 = "@Namespace(\""
            r4.append(r6)
            java.lang.String r6 = r1.namespace
            java.lang.String r10 = "\") "
            java.lang.String r4 = J3.B.a(r4, r6, r10)
            r14.text = r4
        L1fc:
            org.bytedeco.javacpp.tools.Type r4 = new org.bytedeco.javacpp.tools.Type
            java.lang.String r6 = r3.javaName
            r4.<init>(r6)
            r14.type = r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = r14.text
            r4.append(r6)
            java.lang.String r6 = "@Opaque public static class "
            r4.append(r6)
            java.lang.String r6 = r3.javaName
            r4.append(r6)
            java.lang.String r6 = " extends Pointer {\n    /** Empty constructor. Calls {@code super((Pointer)null)}. */\n    public "
            r4.append(r6)
            java.lang.String r6 = r3.javaName
            r4.append(r6)
            java.lang.String r6 = "() { super((Pointer)null); }\n    /** Pointer cast constructor. Invokes {@link Pointer#Pointer(Pointer)}. */\n    public "
            r4.append(r6)
            java.lang.String r3 = r3.javaName
            java.lang.String r6 = "(Pointer p) { super(p); }\n}"
            java.lang.String r3 = J3.B.a(r4, r3, r6)
            r14.text = r3
            goto L35a
        L234:
            org.bytedeco.javacpp.tools.InfoMap r7 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r7 = r7.getFirst(r4)
            if (r7 == 0) goto L240
            boolean r10 = r7.skip
            if (r10 != 0) goto L35a
        L240:
            if (r7 == 0) goto L250
            org.bytedeco.javacpp.tools.Info r10 = new org.bytedeco.javacpp.tools.Info
            r10.<init>(r7)
            java.lang.String[] r7 = new java.lang.String[]{r6}
            org.bytedeco.javacpp.tools.Info r7 = r10.cppNames(r7)
            goto L259
        L250:
            org.bytedeco.javacpp.tools.Info r7 = new org.bytedeco.javacpp.tools.Info
            java.lang.String[] r10 = new java.lang.String[]{r6}
            r7.<init>(r10)
        L259:
            java.lang.String[] r10 = r7.cppTypes
            if (r10 != 0) goto L2c5
            java.lang.String[] r10 = r7.annotations
            if (r10 == 0) goto L2c5
            org.bytedeco.javacpp.tools.Type r10 = r3.type
            boolean r10 = r10.constValue
            if (r10 == 0) goto L274
            java.lang.String r10 = "const "
            boolean r12 = r4.startsWith(r10)
            if (r12 != 0) goto L274
            java.lang.String r10 = r10.concat(r4)
            goto L275
        L274:
            r10 = r4
        L275:
            org.bytedeco.javacpp.tools.Type r12 = r3.type
            int r12 = r12.indirections
            if (r12 <= 0) goto L28c
            r12 = r16
        L27d:
            org.bytedeco.javacpp.tools.Type r15 = r3.type
            int r15 = r15.indirections
            if (r12 >= r15) goto L28c
            java.lang.String r15 = "*"
            java.lang.String r10 = A.c.d(r10, r15)
            int r12 = r12 + 1
            goto L27d
        L28c:
            org.bytedeco.javacpp.tools.Type r12 = r3.type
            boolean r12 = r12.reference
            if (r12 == 0) goto L298
            java.lang.String r12 = "&"
            java.lang.String r10 = A.c.d(r10, r12)
        L298:
            org.bytedeco.javacpp.tools.Type r12 = r3.type
            boolean r12 = r12.rvalue
            if (r12 == 0) goto L2a4
            java.lang.String r12 = "&&"
            java.lang.String r10 = A.c.d(r10, r12)
        L2a4:
            org.bytedeco.javacpp.tools.Type r12 = r3.type
            boolean r12 = r12.constPointer
            if (r12 == 0) goto L2b6
            java.lang.String r12 = " const"
            boolean r15 = r10.endsWith(r12)
            if (r15 != 0) goto L2b6
            java.lang.String r10 = r10.concat(r12)
        L2b6:
            java.lang.String[] r6 = new java.lang.String[]{r6, r10}
            org.bytedeco.javacpp.tools.Info r6 = r7.cppNames(r6)
            java.lang.String[] r10 = new java.lang.String[]{r10}
            r6.cppTypes(r10)
        L2c5:
            java.lang.String[] r6 = r7.valueTypes
            if (r6 != 0) goto L2e3
            int r6 = r3.indirections
            if (r6 <= 0) goto L2e3
            java.lang.String[] r6 = r7.pointerTypes
            if (r6 == 0) goto L2d2
            goto L2d6
        L2d2:
            java.lang.String[] r6 = new java.lang.String[r11]
            r6[r16] = r4
        L2d6:
            r7.valueTypes(r6)
            java.lang.String r4 = "PointerPointer"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r7.pointerTypes(r4)
            goto L2f2
        L2e3:
            java.lang.String[] r4 = r7.pointerTypes
            if (r4 != 0) goto L2f2
            org.bytedeco.javacpp.tools.Type r4 = r3.type
            java.lang.String r4 = r4.javaName
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r7.pointerTypes(r4)
        L2f2:
            java.lang.String[] r4 = r7.annotations
            if (r4 != 0) goto L355
            org.bytedeco.javacpp.tools.Type r4 = r3.type
            java.lang.String r4 = r4.annotations
            if (r4 == 0) goto L336
            int r4 = r4.length()
            if (r4 <= 0) goto L336
            org.bytedeco.javacpp.tools.Type r4 = r3.type
            java.lang.String r4 = r4.annotations
            java.lang.String r6 = "@ByVal "
            boolean r4 = r4.startsWith(r6)
            if (r4 != 0) goto L336
            org.bytedeco.javacpp.tools.Type r4 = r3.type
            java.lang.String r4 = r4.annotations
            java.lang.String r6 = "@Cast("
            boolean r4 = r4.startsWith(r6)
            if (r4 != 0) goto L336
            org.bytedeco.javacpp.tools.Type r4 = r3.type
            java.lang.String r4 = r4.annotations
            java.lang.String r6 = "@Const "
            boolean r4 = r4.startsWith(r6)
            if (r4 != 0) goto L336
            org.bytedeco.javacpp.tools.Type r3 = r3.type
            java.lang.String r3 = r3.annotations
            java.lang.String r3 = r3.trim()
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r7.annotations(r3)
            goto L355
        L336:
            java.lang.String r3 = r3.cppName
            java.lang.String[] r4 = r7.pointerTypes
            r4 = r4[r16]
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L350
            java.lang.String[] r3 = r7.pointerTypes
            r3 = r3[r16]
            java.lang.String r4 = "@Cast"
            boolean r3 = r3.contains(r4)
            if (r3 != 0) goto L350
            r3 = r11
            goto L352
        L350:
            r3 = r16
        L352:
            r7.cast(r3)
        L355:
            org.bytedeco.javacpp.tools.InfoMap r3 = r0.infoMap
            r3.put(r7)
        L35a:
            if (r7 == 0) goto L369
            java.lang.String r3 = r7.javaText
            if (r3 == 0) goto L369
            r14.text = r3
            r14.signature = r3
            boolean r3 = r7.define
            r3 = r3 ^ r11
            r14.custom = r3
        L369:
            java.lang.String r3 = r0.commentAfter()
            java.lang.StringBuilder r3 = G3.f.c(r3)
            java.lang.String r4 = r14.text
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r14.text = r3
            r8.spacing = r9
            r8.add(r14)
            r3 = 0
            r8.spacing = r3
            int r5 = r5 + 1
            r12 = r16
            goto L81
        L38a:
            return r11
    }

    public java.lang.String upcast(org.bytedeco.javacpp.tools.Type r8, org.bytedeco.javacpp.tools.Type r9, boolean r10) {
            r7 = this;
            java.lang.String r0 = r9.javaName
            java.lang.String r0 = upcastMethodName(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "    "
            r1.<init>(r2)
            java.lang.String r2 = ""
            if (r10 == 0) goto L14
            java.lang.String r10 = "@Override "
            goto L15
        L14:
            r10 = r2
        L15:
            r1.append(r10)
            java.lang.String r10 = "public "
            r1.append(r10)
            java.lang.String r10 = r9.javaName
            java.lang.String r3 = " "
            java.lang.String r4 = "() { return "
            G4.A.c(r1, r10, r3, r0, r4)
            java.lang.String r10 = "(this); }\n    @Namespace public static native "
            java.lang.String r10 = J3.B.a(r1, r0, r10)
            org.bytedeco.javacpp.tools.InfoMap r7 = r7.infoMap
            java.lang.String r1 = r9.cppName
            java.lang.String r1 = constructorName(r1)
            org.bytedeco.javacpp.tools.Info r7 = r7.getFirst(r1)
            if (r7 == 0) goto L53
            java.lang.String[] r7 = r7.annotations
            if (r7 == 0) goto L53
            int r1 = r7.length
            r4 = 0
        L40:
            if (r4 >= r1) goto L53
            r5 = r7[r4]
            java.lang.String r6 = "@Name"
            boolean r6 = r5.startsWith(r6)
            if (r6 != 0) goto L50
            java.lang.String r2 = J3.C1334e.a(r2, r5, r3)
        L50:
            int r4 = r4 + 1
            goto L40
        L53:
            boolean r7 = r2.isEmpty()
            if (r7 != 0) goto L7c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r10)
            r7.append(r2)
            java.lang.String r10 = "@Name(\"SHARED_PTR_NAMESPACE::static_pointer_cast<"
            r7.append(r10)
            java.lang.String r10 = r9.cppName
            r7.append(r10)
            java.lang.String r10 = ", "
            r7.append(r10)
            java.lang.String r10 = r8.cppName
            java.lang.String r1 = ">\") "
            java.lang.String r7 = J3.B.a(r7, r10, r1)
            goto L8a
        L7c:
            java.lang.String r7 = "@Name(\"static_cast<"
            java.lang.StringBuilder r7 = A.e.e(r10, r7)
            java.lang.String r10 = r9.cppName
            java.lang.String r1 = "*>\") "
            java.lang.String r7 = J3.B.a(r7, r10, r1)
        L8a:
            java.lang.StringBuilder r7 = G3.f.c(r7)
            java.lang.String r9 = r9.javaName
            java.lang.String r10 = "("
            G4.A.c(r7, r9, r3, r0, r10)
            r7.append(r2)
            java.lang.String r8 = r8.javaName
            java.lang.String r9 = " pointer);\n"
            java.lang.String r7 = J3.B.a(r7, r8, r9)
            return r7
    }

    public boolean using(org.bytedeco.javacpp.tools.Context r12, org.bytedeco.javacpp.tools.DeclarationList r13) throws org.bytedeco.javacpp.tools.ParserException {
            r11 = this;
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r11.tokens
            org.bytedeco.javacpp.tools.Token r0 = r0.get()
            org.bytedeco.javacpp.tools.Token r1 = org.bytedeco.javacpp.tools.Token.USING
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            boolean r0 = r0.match(r1)
            if (r0 != 0) goto L14
            r11 = 0
            return r11
        L14:
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r11.tokens
            org.bytedeco.javacpp.tools.Token r0 = r0.get()
            java.lang.String r0 = r0.spacing
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r11.tokens
            r2 = 1
            org.bytedeco.javacpp.tools.Token r1 = r1.get(r2)
            org.bytedeco.javacpp.tools.Token r3 = org.bytedeco.javacpp.tools.Token.NAMESPACE
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            boolean r1 = r1.match(r3)
            r9 = 1
            r10 = 0
            r5 = 0
            r6 = -1
            r7 = 0
            r8 = 0
            r3 = r11
            r4 = r12
            org.bytedeco.javacpp.tools.Declarator r11 = r3.declarator(r4, r5, r6, r7, r8, r9, r10)
            org.bytedeco.javacpp.tools.TokenIndexer r12 = r3.tokens
            r12.next()
            java.util.List<java.lang.String> r12 = r4.usingList
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            org.bytedeco.javacpp.tools.Type r6 = r11.type
            java.lang.String r6 = r6.cppName
            r5.append(r6)
            if (r1 == 0) goto L51
            java.lang.String r1 = "::"
            goto L53
        L51:
            java.lang.String r1 = ""
        L53:
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            r12.add(r1)
            org.bytedeco.javacpp.tools.Declaration r12 = new org.bytedeco.javacpp.tools.Declaration
            r12.<init>()
            org.bytedeco.javacpp.tools.Declaration r1 = r11.definition
            if (r1 == 0) goto L67
            r12 = r1
        L67:
            org.bytedeco.javacpp.tools.Type r1 = r11.type
            java.lang.String r1 = r1.cppName
            java.lang.String r5 = r4.baseType
            if (r5 == 0) goto L92
            java.lang.String r6 = org.bytedeco.javacpp.tools.Templates.strip(r5)
            boolean r7 = org.bytedeco.javacpp.tools.Templates.notExists(r1)
            if (r7 == 0) goto L92
            boolean r7 = r1.startsWith(r6)
            if (r7 == 0) goto L92
            java.lang.StringBuilder r5 = G3.f.c(r5)
            int r6 = r6.length()
            java.lang.String r1 = r1.substring(r6)
            r5.append(r1)
            java.lang.String r1 = r5.toString()
        L92:
            org.bytedeco.javacpp.tools.InfoMap r5 = r3.infoMap
            org.bytedeco.javacpp.tools.Info r1 = r5.getFirst(r1)
            boolean r4 = r4.inaccessible
            if (r4 != 0) goto Lad
            if (r1 == 0) goto Lad
            java.lang.String r4 = r1.javaText
            if (r4 == 0) goto Lad
            r12.text = r4
            r12.signature = r4
            r12.declarator = r11
            boolean r11 = r1.define
            r11 = r11 ^ r2
            r12.custom = r11
        Lad:
            java.lang.String r11 = r3.commentAfter()
            java.lang.StringBuilder r11 = G3.f.c(r11)
            java.lang.String r1 = r12.text
            r11.append(r1)
            java.lang.String r11 = r11.toString()
            r12.text = r11
            r13.spacing = r0
            r13.add(r12)
            r11 = 0
            r13.spacing = r11
            return r2
    }

    public boolean variable(org.bytedeco.javacpp.tools.Context r43, org.bytedeco.javacpp.tools.DeclarationList r44) throws org.bytedeco.javacpp.tools.ParserException {
            r42 = this;
            r0 = r42
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            int r9 = r1.index
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            java.lang.String r10 = r1.spacing
            r6 = 0
            r7 = 1
            r2 = 0
            r3 = -1
            r4 = 0
            r5 = 0
            r1 = r43
            org.bytedeco.javacpp.tools.Declarator r2 = r0.declarator(r1, r2, r3, r4, r5, r6, r7)
            org.bytedeco.javacpp.tools.Declaration r3 = new org.bytedeco.javacpp.tools.Declaration
            r3.<init>()
            java.lang.String r4 = r2.cppName
            java.lang.String r5 = r2.javaName
            org.bytedeco.javacpp.tools.Attribute r6 = r0.attribute()
            if (r6 == 0) goto L42
            boolean r7 = r6.annotation
            if (r7 == 0) goto L42
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            org.bytedeco.javacpp.tools.Type r11 = r2.type
            java.lang.String r12 = r11.annotations
            r7.append(r12)
            java.lang.String r6 = r6.javaName
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r11.annotations = r6
        L42:
            if (r4 == 0) goto L72b
            if (r5 == 0) goto L72b
            org.bytedeco.javacpp.tools.TokenIndexer r5 = r0.tokens
            org.bytedeco.javacpp.tools.Token r5 = r5.get()
            r6 = 40
            java.lang.Character r12 = java.lang.Character.valueOf(r6)
            r6 = 91
            java.lang.Character r13 = java.lang.Character.valueOf(r6)
            r6 = 61
            java.lang.Character r14 = java.lang.Character.valueOf(r6)
            r6 = 44
            java.lang.Character r15 = java.lang.Character.valueOf(r6)
            r6 = 58
            java.lang.Character r16 = java.lang.Character.valueOf(r6)
            r19 = 59
            java.lang.Character r17 = java.lang.Character.valueOf(r19)
            r20 = 123(0x7b, float:1.72E-43)
            java.lang.Character r18 = java.lang.Character.valueOf(r20)
            java.lang.Object[] r6 = new java.lang.Object[]{r12, r13, r14, r15, r16, r17, r18}
            boolean r5 = r5.match(r6)
            if (r5 != 0) goto L82
            goto L72b
        L82:
            org.bytedeco.javacpp.tools.Type r5 = r2.type
            boolean r5 = r5.staticMember
            java.lang.String r12 = " "
            if (r5 != 0) goto La2
            java.lang.String r5 = r1.javaName
            if (r5 == 0) goto La2
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r1.javaName
            java.lang.String r6 = r1.shorten(r6)
            java.lang.String r5 = J3.B.a(r5, r6, r12)
            java.lang.String r6 = "public native "
        L9f:
            r13 = r5
            r14 = r6
            goto La7
        La2:
            java.lang.String r6 = "public static native "
            java.lang.String r5 = "void "
            goto L9f
        La7:
            java.lang.String r15 = "::"
            int r5 = r4.lastIndexOf(r15)
            java.lang.String r6 = r1.namespace
            if (r6 == 0) goto Lbe
            if (r5 >= 0) goto Lbe
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r1.namespace
            java.lang.String r4 = F9.k.c(r5, r6, r15, r4)
        Lbe:
            org.bytedeco.javacpp.tools.InfoMap r5 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r5 = r5.getFirst(r4)
            org.bytedeco.javacpp.tools.Declarator r6 = r1.variable
            if (r6 == 0) goto Ld1
            org.bytedeco.javacpp.tools.InfoMap r7 = r0.infoMap
            java.lang.String r6 = r6.cppName
            org.bytedeco.javacpp.tools.Info r6 = r7.getFirst(r6)
            goto Ld2
        Ld1:
            r6 = 0
        Ld2:
            java.lang.String r7 = r2.cppName
            int r7 = r7.length()
            if (r7 == 0) goto Le1
            if (r5 == 0) goto Le6
            boolean r7 = r5.skip
            if (r7 != 0) goto Le1
            goto Le6
        Le1:
            r7 = r44
            r12 = r10
            goto L6d0
        Le6:
            if (r6 == 0) goto Led
            boolean r6 = r6.skip
            if (r6 == 0) goto Led
            goto Le1
        Led:
            if (r5 != 0) goto L115
            org.bytedeco.javacpp.tools.InfoMap r3 = r0.infoMap
            java.lang.String r2 = r2.cppName
            org.bytedeco.javacpp.tools.Info r2 = r3.getFirst(r2)
            org.bytedeco.javacpp.tools.InfoMap r3 = r0.infoMap
            if (r2 == 0) goto L109
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            r5.<init>(r2)
            java.lang.String[] r2 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r2 = r5.cppNames(r2)
            goto L112
        L109:
            org.bytedeco.javacpp.tools.Info r2 = new org.bytedeco.javacpp.tools.Info
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r2.<init>(r4)
        L112:
            r3.put(r2)
        L115:
            org.bytedeco.javacpp.tools.Declarator r2 = r1.variable
            r5 = 0
            r18 = 1
        L11a:
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r5 >= r3) goto L140
            org.bytedeco.javacpp.tools.Declaration r3 = new org.bytedeco.javacpp.tools.Declaration
            r3.<init>()
            org.bytedeco.javacpp.tools.TokenIndexer r4 = r0.tokens
            r4.index = r9
            r6 = 0
            r7 = 1
            r4 = r2
            r2 = 0
            r21 = r3
            r3 = -1
            r22 = r4
            r4 = 0
            r8 = r21
            r11 = r22
            org.bytedeco.javacpp.tools.Declarator r2 = r0.declarator(r1, r2, r3, r4, r5, r6, r7)
            if (r2 == 0) goto L140
            java.lang.String r3 = r2.cppName
            if (r3 != 0) goto L146
        L140:
            r7 = r44
            r1 = 1
            r2 = 0
            goto L6cd
        L146:
            r8.declarator = r2
            int r4 = r3.lastIndexOf(r15)
            java.lang.String r6 = r1.namespace
            if (r6 == 0) goto L15d
            if (r4 >= 0) goto L15d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = r1.namespace
            java.lang.String r3 = F9.k.c(r4, r6, r15, r3)
        L15d:
            org.bytedeco.javacpp.tools.InfoMap r4 = r0.infoMap
            org.bytedeco.javacpp.tools.Info r4 = r4.getFirst(r3)
            if (r4 == 0) goto L175
            boolean r6 = r4.skip
            if (r6 == 0) goto L175
            r7 = r44
            r4 = r12
            r6 = r14
            r23 = r15
            r1 = 1
            r2 = 0
            r12 = r10
            r10 = r13
            goto L6c0
        L175:
            int r6 = r3.lastIndexOf(r15)
            if (r6 < 0) goto L181
            int r6 = r6 + 2
            java.lang.String r3 = r3.substring(r6)
        L181:
            java.lang.String r6 = r2.javaName
            java.lang.String r7 = "\", \"."
            r21 = r4
            java.lang.String r4 = "@Name({\""
            r22 = r6
            java.lang.String r6 = "."
            r23 = r15
            java.lang.String r15 = "@Namespace(\""
            r24 = r10
            java.lang.String r10 = "int "
            r25 = r5
            java.lang.String r5 = " setter);"
            r26 = r9
            java.lang.String r9 = "\n"
            java.lang.String r0 = "_"
            r27 = r5
            java.lang.String r5 = "@Name(\""
            r28 = r13
            java.lang.String r13 = ", "
            r29 = r9
            java.lang.String r9 = "("
            r30 = r9
            java.lang.String r9 = "\") "
            r31 = r12
            java.lang.String r12 = ""
            r32 = r14
            if (r11 == 0) goto L1e5
            int r14 = r11.indices
            if (r14 == 0) goto L1e5
            int r14 = r2.indices
            if (r14 != 0) goto L1c0
            goto L1e5
        L1c0:
            r14 = r30
            r30 = r15
            r15 = r14
            r39 = r0
            r36 = r3
            r35 = r4
            r37 = r5
            r38 = r7
            r33 = r12
            r12 = r22
            r4 = r27
            r14 = r32
            r22 = r6
            r32 = r9
            r6 = r28
            r9 = r31
            r31 = r10
            r10 = r29
            goto L46d
        L1e5:
            r33 = r12
            r14 = 0
        L1e8:
            r34 = r0
            if (r11 == 0) goto L1f0
            int r0 = r11.indices
            if (r0 != 0) goto L1f2
        L1f0:
            int r0 = r2.indices
        L1f2:
            if (r14 >= r0) goto L20d
            if (r14 <= 0) goto L1fa
            java.lang.String r12 = A.c.d(r12, r13)
        L1fa:
            java.lang.StringBuilder r0 = A.e.e(r12, r10)
            int r12 = r14 + 105
            char r12 = (char) r12
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            int r14 = r14 + 1
            r0 = r34
            goto L1e8
        L20d:
            java.lang.String r0 = r1.namespace
            if (r0 == 0) goto L22a
            java.lang.String r0 = r1.javaName
            if (r0 != 0) goto L22a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r14 = r8.text
            r0.append(r14)
            r0.append(r15)
            java.lang.String r14 = r1.namespace
            java.lang.String r0 = J3.B.a(r0, r14, r9)
            r8.text = r0
        L22a:
            if (r11 == 0) goto L286
            java.lang.String r0 = r11.cppName
            if (r0 == 0) goto L286
            int r0 = r0.length()
            if (r0 <= 0) goto L286
            int r0 = r11.indices
            if (r0 != 0) goto L252
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r5)
            java.lang.String r14 = r11.cppName
            r0.append(r14)
            r0.append(r6)
            org.bytedeco.javacpp.tools.Type r14 = r11.type
            java.lang.String r14 = r14.cppName
            java.lang.String r0 = F9.k.c(r0, r14, r3, r9)
            r35 = r4
            goto L26b
        L252:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r4)
            java.lang.String r14 = r11.cppName
            r0.append(r14)
            r0.append(r7)
            org.bytedeco.javacpp.tools.Type r14 = r11.type
            java.lang.String r14 = r14.cppName
            r35 = r4
            java.lang.String r4 = "\"}) "
            java.lang.String r0 = F9.k.c(r0, r14, r3, r4)
        L26b:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r14 = r11.javaName
            r4.append(r14)
            r14 = r34
            r4.append(r14)
            r22 = r0
            org.bytedeco.javacpp.tools.Type r0 = r11.type
            java.lang.String r0 = r0.javaName
            java.lang.String r0 = J3.B.a(r4, r0, r3)
            r4 = r0
            goto L28e
        L286:
            r35 = r4
            r14 = r34
            r4 = r22
            r22 = r33
        L28e:
            boolean r0 = r1.beanify
            if (r0 == 0) goto L29a
            boolean r0 = r12.isEmpty()
            if (r0 == 0) goto L29a
            r0 = 1
            goto L29b
        L29a:
            r0 = 0
        L29b:
            if (r0 == 0) goto L2d4
            int r34 = r22.length()
            if (r34 != 0) goto L2a7
            java.lang.String r22 = F9.j.c(r5, r3, r9)
        L2a7:
            r34 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r36 = r3
            r37 = r5
            r3 = 0
            r5 = 1
            java.lang.String r16 = r4.substring(r3, r5)
            java.lang.String r3 = r16.toUpperCase()
            r0.append(r3)
            java.lang.String r3 = r4.substring(r5)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "get"
            java.lang.String r3 = A.b.e(r3, r0)
            r4 = r0
        L2d1:
            r0 = r22
            goto L2dd
        L2d4:
            r34 = r0
            r36 = r3
            r37 = r5
            r3 = r4
            r4 = 0
            goto L2d1
        L2dd:
            int r5 = r0.length()
            if (r5 <= 0) goto L305
            org.bytedeco.javacpp.tools.Type r5 = r2.type
            r22 = r6
            java.lang.String r6 = r5.annotations
            r38 = r7
            java.lang.String r7 = "@Name\\(.*\\) "
            r39 = r14
            r14 = r33
            java.lang.String r6 = r6.replaceAll(r7, r14)
            r5.annotations = r6
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r8.text
            java.lang.String r5 = J3.B.a(r5, r6, r0)
            r8.text = r5
            goto L30d
        L305:
            r22 = r6
            r38 = r7
            r39 = r14
            r14 = r33
        L30d:
            org.bytedeco.javacpp.tools.Type r5 = r2.type
            java.lang.String r6 = r5.annotations
            java.lang.String r7 = "@ByVal "
            r33 = r14
            java.lang.String r14 = "@ByRef "
            java.lang.String r6 = r6.replace(r7, r14)
            r5.annotations = r6
            org.bytedeco.javacpp.tools.Type r5 = r2.type
            boolean r6 = r5.constValue
            if (r6 == 0) goto L327
            int r6 = r2.indirections
            if (r6 == 0) goto L335
        L327:
            boolean r6 = r2.constPointer
            if (r6 != 0) goto L335
            boolean r5 = r5.constExpr
            if (r5 != 0) goto L335
            boolean r5 = r1.immutable
            if (r5 != 0) goto L335
            r5 = 1
            goto L336
        L335:
            r5 = 0
        L336:
            if (r5 == 0) goto L33a
            if (r34 == 0) goto L349
        L33a:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = r8.text
            java.lang.String r14 = "@MemberGetter "
            java.lang.String r6 = J3.B.a(r6, r7, r14)
            r8.text = r6
        L349:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = r8.text
            r6.append(r7)
            r14 = r32
            r6.append(r14)
            org.bytedeco.javacpp.tools.Type r7 = r2.type
            java.lang.String r7 = r7.annotations
            r6.append(r7)
            org.bytedeco.javacpp.tools.Type r7 = r2.type
            java.lang.String r7 = r7.javaName
            r32 = r30
            r30 = r15
            r15 = r32
            r32 = r9
            r9 = r31
            G4.A.c(r6, r7, r9, r3, r15)
            java.lang.String r7 = ");"
            java.lang.String r6 = J3.B.a(r6, r12, r7)
            r8.text = r6
            if (r5 == 0) goto L3e1
            int r5 = r12.length()
            if (r5 <= 0) goto L384
            java.lang.String r12 = r12.concat(r13)
        L384:
            if (r34 == 0) goto L3b7
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r8.text
            java.lang.String r7 = "@MemberSetter "
            r31 = r10
            r10 = r29
            G4.A.c(r5, r6, r10, r0, r7)
            java.lang.String r0 = "set"
            r6 = r28
            G4.A.c(r5, r14, r6, r0, r4)
            r5.append(r15)
            r5.append(r12)
            org.bytedeco.javacpp.tools.Type r0 = r2.type
            java.lang.String r0 = r0.annotations
            r5.append(r0)
            org.bytedeco.javacpp.tools.Type r0 = r2.type
            java.lang.String r0 = r0.javaName
            r4 = r27
            java.lang.String r0 = J3.B.a(r5, r0, r4)
            r8.text = r0
            goto L3e9
        L3b7:
            r31 = r10
            r4 = r27
            r6 = r28
            r10 = r29
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r5 = r8.text
            G4.A.c(r0, r5, r9, r14, r6)
            T1.a.a(r0, r3, r15, r12)
            org.bytedeco.javacpp.tools.Type r5 = r2.type
            java.lang.String r5 = r5.javaName
            java.lang.String r5 = removeAnnotations(r5)
            r0.append(r5)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            r8.text = r0
            goto L3e9
        L3e1:
            r31 = r10
            r4 = r27
            r6 = r28
            r10 = r29
        L3e9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r5 = r8.text
            java.lang.String r0 = J3.B.a(r0, r5, r10)
            r8.text = r0
            org.bytedeco.javacpp.tools.Type r0 = r2.type
            boolean r5 = r0.constValue
            if (r5 != 0) goto L404
            boolean r5 = r2.constPointer
            if (r5 != 0) goto L404
            boolean r5 = r0.constExpr
            if (r5 == 0) goto L46c
        L404:
            boolean r0 = r0.staticMember
            if (r0 == 0) goto L46c
            int r0 = r12.length()
            if (r0 != 0) goto L46c
            org.bytedeco.javacpp.tools.Type r0 = r2.type
            java.lang.String r0 = r0.javaName
            java.lang.String r0 = removeAnnotations(r0)
            java.lang.String r5 = "byte"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L456
            java.lang.String r5 = "short"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L456
            java.lang.String r5 = "int"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L456
            java.lang.String r5 = "long"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L456
            java.lang.String r5 = "float"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L456
            java.lang.String r5 = "double"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L456
            java.lang.String r5 = "char"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L456
            java.lang.String r5 = "boolean"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L46c
        L456:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = r8.text
            java.lang.String r12 = "public static final "
            G4.A.c(r5, r7, r12, r0, r9)
            java.lang.String r0 = " = "
            java.lang.String r7 = "();\n"
            java.lang.String r0 = I3.C1283d.e(r5, r3, r0, r3, r7)
            r8.text = r0
        L46c:
            r12 = r3
        L46d:
            int r0 = r2.indices
            if (r0 <= 0) goto L617
            r0 = r42
            org.bytedeco.javacpp.tools.TokenIndexer r2 = r0.tokens
            r3 = r26
            r2.index = r3
            r28 = r6
            r6 = 1
            r7 = 0
            r2 = 0
            r3 = -1
            r27 = r4
            r4 = 0
            r29 = r12
            r40 = r21
            r5 = r25
            r41 = r27
            r12 = r37
            r34 = r39
            r21 = r10
            r25 = r15
            r27 = r26
            r15 = r35
            r10 = r36
            r26 = r14
            r14 = r22
            r22 = r9
            r9 = r38
            org.bytedeco.javacpp.tools.Declarator r2 = r0.declarator(r1, r2, r3, r4, r5, r6, r7)
            r4 = r33
            r3 = 0
        L4a7:
            if (r11 != 0) goto L4ab
            r6 = 0
            goto L4ad
        L4ab:
            int r6 = r11.indices
        L4ad:
            if (r3 >= r6) goto L4ca
            if (r3 <= 0) goto L4b5
            java.lang.String r4 = A.c.d(r4, r13)
        L4b5:
            r6 = r31
            java.lang.StringBuilder r4 = A.e.e(r4, r6)
            int r7 = r3 + 105
            char r7 = (char) r7
            r4.append(r7)
            java.lang.String r4 = r4.toString()
            int r3 = r3 + 1
            r31 = r6
            goto L4a7
        L4ca:
            java.lang.String r3 = r1.namespace
            if (r3 == 0) goto L4ec
            java.lang.String r3 = r1.javaName
            if (r3 != 0) goto L4ec
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r6 = r8.text
            r3.append(r6)
            r6 = r30
            r3.append(r6)
            java.lang.String r6 = r1.namespace
            r7 = r32
            java.lang.String r3 = J3.B.a(r3, r6, r7)
            r8.text = r3
            goto L4ee
        L4ec:
            r7 = r32
        L4ee:
            if (r11 == 0) goto L562
            java.lang.String r3 = r11.cppName
            int r3 = r3.length()
            if (r3 <= 0) goto L562
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r6 = r8.text
            r3.append(r6)
            int r6 = r11.indices
            if (r6 != 0) goto L51c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r12)
            java.lang.String r9 = r11.cppName
            r6.append(r9)
            r6.append(r14)
            org.bytedeco.javacpp.tools.Type r9 = r11.type
            java.lang.String r9 = r9.cppName
            java.lang.String r6 = F9.k.c(r6, r9, r10, r7)
            goto L533
        L51c:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r15)
            java.lang.String r7 = r11.cppName
            r6.append(r7)
            r6.append(r9)
            org.bytedeco.javacpp.tools.Type r7 = r11.type
            java.lang.String r7 = r7.cppName
            java.lang.String r9 = "\"}) "
            java.lang.String r6 = F9.k.c(r6, r7, r10, r9)
        L533:
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            r8.text = r3
            org.bytedeco.javacpp.tools.Type r3 = r2.type
            java.lang.String r6 = r3.annotations
            java.lang.String r7 = "@Name\\(.*\\) "
            r14 = r33
            java.lang.String r6 = r6.replaceAll(r7, r14)
            r3.annotations = r6
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r6 = r11.javaName
            r3.append(r6)
            r14 = r34
            r3.append(r14)
            org.bytedeco.javacpp.tools.Type r6 = r11.type
            java.lang.String r6 = r6.javaName
            java.lang.String r12 = J3.B.a(r3, r6, r10)
            goto L566
        L562:
            r14 = r34
            r12 = r29
        L566:
            org.bytedeco.javacpp.tools.TokenIndexer r3 = r0.tokens
            r9 = r27
            r3.index = r9
            r6 = 0
            r7 = 0
            r3 = r2
            r2 = 0
            r10 = r3
            r3 = -1
            r33 = r4
            r4 = 0
            r15 = r10
            r10 = r33
            org.bytedeco.javacpp.tools.Declarator r2 = r0.declarator(r1, r2, r3, r4, r5, r6, r7)
            org.bytedeco.javacpp.tools.Type r3 = r15.type
            boolean r3 = r3.constValue
            if (r3 != 0) goto L597
            boolean r3 = r15.constPointer
            if (r3 != 0) goto L597
            int r3 = r2.indirections
            r4 = 2
            if (r3 < r4) goto L597
            org.bytedeco.javacpp.tools.Type r2 = r2.type
            boolean r2 = r2.constExpr
            if (r2 != 0) goto L597
            boolean r2 = r1.immutable
            if (r2 != 0) goto L597
            r2 = 1
            goto L598
        L597:
            r2 = 0
        L598:
            if (r2 != 0) goto L5a9
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r8.text
            java.lang.String r6 = "@MemberGetter "
            java.lang.String r3 = J3.B.a(r3, r4, r6)
            r8.text = r3
        L5a9:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r8.text
            r3.append(r4)
            r6 = r26
            r3.append(r6)
            org.bytedeco.javacpp.tools.Type r4 = r15.type
            java.lang.String r4 = r4.annotations
            java.lang.String r7 = "@ByVal "
            java.lang.String r1 = "@ByRef "
            java.lang.String r1 = r4.replace(r7, r1)
            r3.append(r1)
            org.bytedeco.javacpp.tools.Type r1 = r15.type
            java.lang.String r1 = r1.javaName
            r4 = r22
            r7 = r25
            G4.A.c(r3, r1, r4, r12, r7)
            java.lang.String r1 = ");"
            java.lang.String r1 = J3.B.a(r3, r10, r1)
            r8.text = r1
            if (r2 == 0) goto L604
            int r1 = r10.length()
            if (r1 <= 0) goto L5e7
            java.lang.String r1 = r10.concat(r13)
            goto L5e8
        L5e7:
            r1 = r10
        L5e8:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r8.text
            r10 = r28
            G4.A.c(r2, r3, r4, r6, r10)
            T1.a.a(r2, r12, r7, r1)
            org.bytedeco.javacpp.tools.Type r1 = r15.type
            java.lang.String r1 = r1.javaName
            r3 = r41
            java.lang.String r1 = J3.B.a(r2, r1, r3)
            r8.text = r1
            goto L606
        L604:
            r10 = r28
        L606:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r8.text
            r3 = r21
            java.lang.String r1 = J3.B.a(r1, r2, r3)
            r8.text = r1
            r2 = r15
            goto L624
        L617:
            r0 = r42
            r10 = r6
            r4 = r9
            r6 = r14
            r40 = r21
            r5 = r25
            r9 = r26
            r14 = r39
        L624:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r2.signature
            java.lang.String r1 = J3.B.a(r1, r2, r14)
            r8.signature = r1
            r1 = r40
            if (r1 == 0) goto L649
            java.lang.String r2 = r1.javaText
            if (r2 == 0) goto L649
            r8.text = r2
            r8.signature = r2
            r2 = 0
            r8.declarator = r2
            boolean r1 = r1.define
            r16 = 1
            r1 = r1 ^ 1
            r8.custom = r1
            goto L64a
        L649:
            r2 = 0
        L64a:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            r3 = 0
        L651:
            org.bytedeco.javacpp.tools.Token r7 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            boolean r7 = r1.match(r7)
            if (r7 != 0) goto L698
            java.lang.Character r7 = java.lang.Character.valueOf(r20)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            boolean r7 = r1.match(r7)
            if (r7 == 0) goto L66e
            int r3 = r3 + 1
            goto L680
        L66e:
            r7 = 125(0x7d, float:1.75E-43)
            java.lang.Character r7 = java.lang.Character.valueOf(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            boolean r7 = r1.match(r7)
            if (r7 == 0) goto L680
            int r3 = r3 + (-1)
        L680:
            if (r3 != 0) goto L691
            java.lang.Character r7 = java.lang.Character.valueOf(r19)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            boolean r1 = r1.match(r7)
            if (r1 == 0) goto L691
            goto L698
        L691:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.next()
            goto L651
        L698:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            r1.next()
            java.lang.String r1 = r0.commentAfter()
            r7 = r44
            r12 = r24
            if (r18 == 0) goto L6ba
            r7.spacing = r12
            java.lang.StringBuilder r1 = G3.f.c(r1)
            java.lang.String r3 = r8.text
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r8.text = r1
            r18 = 0
        L6ba:
            r1 = 1
            r8.variable = r1
            r7.add(r8)
        L6c0:
            int r5 = r5 + 1
            r1 = r43
            r14 = r6
            r13 = r10
            r2 = r11
            r10 = r12
            r15 = r23
            r12 = r4
            goto L11a
        L6cd:
            r7.spacing = r2
            return r1
        L6d0:
            r3.text = r12
            r7.add(r3)
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.get()
            r11 = 0
        L6dc:
            org.bytedeco.javacpp.tools.Token r2 = org.bytedeco.javacpp.tools.Token.EOF
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            boolean r2 = r1.match(r2)
            if (r2 != 0) goto L723
            java.lang.Character r2 = java.lang.Character.valueOf(r20)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            boolean r2 = r1.match(r2)
            if (r2 == 0) goto L6f9
            int r11 = r11 + 1
            goto L70b
        L6f9:
            r2 = 125(0x7d, float:1.75E-43)
            java.lang.Character r2 = java.lang.Character.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            boolean r2 = r1.match(r2)
            if (r2 == 0) goto L70b
            int r11 = r11 + (-1)
        L70b:
            if (r11 != 0) goto L71c
            java.lang.Character r2 = java.lang.Character.valueOf(r19)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            boolean r1 = r1.match(r2)
            if (r1 == 0) goto L71c
            goto L723
        L71c:
            org.bytedeco.javacpp.tools.TokenIndexer r1 = r0.tokens
            org.bytedeco.javacpp.tools.Token r1 = r1.next()
            goto L6dc
        L723:
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r0.tokens
            r0.next()
            r16 = 1
            return r16
        L72b:
            org.bytedeco.javacpp.tools.TokenIndexer r0 = r0.tokens
            r0.index = r9
            r17 = 0
            return r17
    }
}
