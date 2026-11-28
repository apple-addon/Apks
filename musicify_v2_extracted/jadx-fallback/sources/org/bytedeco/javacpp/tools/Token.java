package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class Token implements java.lang.Comparable<org.bytedeco.javacpp.tools.Token> {
    static final org.bytedeco.javacpp.tools.Token AUTO = null;
    static final org.bytedeco.javacpp.tools.Token CLASS = null;
    static final int COMMENT = 4;
    static final org.bytedeco.javacpp.tools.Token CONST = null;
    static final org.bytedeco.javacpp.tools.Token CONSTEXPR = null;
    static final org.bytedeco.javacpp.tools.Token DECLTYPE = null;
    static final org.bytedeco.javacpp.tools.Token DEFAULT = null;
    static final org.bytedeco.javacpp.tools.Token DEFINE = null;
    static final org.bytedeco.javacpp.tools.Token DELETE = null;
    static final org.bytedeco.javacpp.tools.Token ELIF = null;
    static final org.bytedeco.javacpp.tools.Token ELSE = null;
    static final org.bytedeco.javacpp.tools.Token ENDIF = null;
    static final org.bytedeco.javacpp.tools.Token ENUM = null;
    static final org.bytedeco.javacpp.tools.Token EOF = null;
    static final org.bytedeco.javacpp.tools.Token EXPLICIT = null;
    static final org.bytedeco.javacpp.tools.Token EXTERN = null;
    static final org.bytedeco.javacpp.tools.Token FINAL = null;
    static final int FLOAT = 2;
    static final org.bytedeco.javacpp.tools.Token FRIEND = null;
    static final int IDENTIFIER = 5;
    static final org.bytedeco.javacpp.tools.Token IF = null;
    static final org.bytedeco.javacpp.tools.Token IFDEF = null;
    static final org.bytedeco.javacpp.tools.Token IFNDEF = null;
    static final org.bytedeco.javacpp.tools.Token INLINE = null;
    static final int INTEGER = 1;
    static final org.bytedeco.javacpp.tools.Token INTERFACE = null;
    static final org.bytedeco.javacpp.tools.Token MUTABLE = null;
    static final org.bytedeco.javacpp.tools.Token NAMESPACE = null;
    static final org.bytedeco.javacpp.tools.Token NEW = null;
    static final org.bytedeco.javacpp.tools.Token OPERATOR = null;
    static final org.bytedeco.javacpp.tools.Token OVERRIDE = null;
    static final org.bytedeco.javacpp.tools.Token PRIVATE = null;
    static final org.bytedeco.javacpp.tools.Token PROTECTED = null;
    static final org.bytedeco.javacpp.tools.Token PUBLIC = null;
    static final org.bytedeco.javacpp.tools.Token REGISTER = null;
    static final org.bytedeco.javacpp.tools.Token STATIC = null;
    static final int STRING = 3;
    static final org.bytedeco.javacpp.tools.Token STRUCT = null;
    static final int SYMBOL = 6;
    static final org.bytedeco.javacpp.tools.Token TEMPLATE = null;
    static final org.bytedeco.javacpp.tools.Token THREAD_LOCAL = null;
    static final org.bytedeco.javacpp.tools.Token TYPEDEF = null;
    static final org.bytedeco.javacpp.tools.Token TYPENAME = null;
    static final org.bytedeco.javacpp.tools.Token UNDEF = null;
    static final org.bytedeco.javacpp.tools.Token UNION = null;
    static final org.bytedeco.javacpp.tools.Token USING = null;
    static final org.bytedeco.javacpp.tools.Token VIRTUAL = null;
    static final org.bytedeco.javacpp.tools.Token VOLATILE = null;
    static final org.bytedeco.javacpp.tools.Token __CONST = null;
    static final org.bytedeco.javacpp.tools.Token __INTERFACE = null;
    java.io.File file;
    int lineNumber;
    java.lang.String spacing;
    java.lang.String text;
    int type;
    java.lang.String value;

    static {
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            r1 = -1
            java.lang.String r2 = "EOF"
            r0.<init>(r1, r2)
            org.bytedeco.javacpp.tools.Token.EOF = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "auto"
            r2 = 5
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.AUTO = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "const"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.CONST = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "__const"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.__CONST = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "constexpr"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.CONSTEXPR = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "decltype"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.DECLTYPE = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "default"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.DEFAULT = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "define"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.DEFINE = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "if"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.IF = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "ifdef"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.IFDEF = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "ifndef"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.IFNDEF = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "elif"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.ELIF = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "else"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.ELSE = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "endif"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.ENDIF = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "undef"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.UNDEF = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "enum"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.ENUM = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "explicit"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.EXPLICIT = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "extern"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.EXTERN = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "final"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.FINAL = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "friend"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.FRIEND = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "inline"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.INLINE = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "static"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.STATIC = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "class"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.CLASS = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "interface"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.INTERFACE = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "__interface"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.__INTERFACE = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "mutable"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.MUTABLE = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "struct"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.STRUCT = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "union"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.UNION = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "template"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.TEMPLATE = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "typedef"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.TYPEDEF = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "typename"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.TYPENAME = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "using"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.USING = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "namespace"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.NAMESPACE = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "new"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.NEW = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "delete"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.DELETE = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "operator"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.OPERATOR = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "override"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.OVERRIDE = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "private"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.PRIVATE = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "protected"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.PROTECTED = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "public"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.PUBLIC = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "register"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.REGISTER = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "thread_local"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.THREAD_LOCAL = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "virtual"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.VIRTUAL = r0
            org.bytedeco.javacpp.tools.Token r0 = new org.bytedeco.javacpp.tools.Token
            java.lang.String r1 = "volatile"
            r0.<init>(r2, r1)
            org.bytedeco.javacpp.tools.Token.VOLATILE = r0
            return
    }

    public Token() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.file = r0
            r1.text = r0
            r0 = 0
            r1.lineNumber = r0
            r0 = -1
            r1.type = r0
            java.lang.String r0 = ""
            r1.spacing = r0
            r1.value = r0
            return
    }

    public Token(int r2, java.lang.String r3) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.file = r0
            r1.text = r0
            r0 = 0
            r1.lineNumber = r0
            java.lang.String r0 = ""
            r1.spacing = r0
            r1.type = r2
            r1.value = r3
            return
    }

    public Token(org.bytedeco.javacpp.tools.Token r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.file = r0
            r1.text = r0
            r0 = 0
            r1.lineNumber = r0
            r0 = -1
            r1.type = r0
            java.lang.String r0 = ""
            r1.spacing = r0
            r1.value = r0
            java.io.File r0 = r2.file
            r1.file = r0
            java.lang.String r0 = r2.text
            r1.text = r0
            int r0 = r2.lineNumber
            r1.lineNumber = r0
            int r0 = r2.type
            r1.type = r0
            java.lang.String r0 = r2.spacing
            r1.spacing = r0
            java.lang.String r2 = r2.value
            r1.value = r2
            return
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(org.bytedeco.javacpp.tools.Token r1) {
            r0 = this;
            org.bytedeco.javacpp.tools.Token r1 = (org.bytedeco.javacpp.tools.Token) r1
            int r0 = r0.compareTo2(r1)
            return r0
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(org.bytedeco.javacpp.tools.Token r1) {
            r0 = this;
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = r1.toString()
            int r0 = r0.compareTo(r1)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 != 0) goto L8
            return r1
        L8:
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<java.lang.Integer> r3 = java.lang.Integer.class
            if (r2 != r3) goto L1c
            int r4 = r4.type
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            if (r4 != r5) goto L1b
            return r0
        L1b:
            return r1
        L1c:
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<java.lang.Character> r3 = java.lang.Character.class
            if (r2 != r3) goto L30
            int r4 = r4.type
            java.lang.Character r5 = (java.lang.Character) r5
            char r5 = r5.charValue()
            if (r4 != r5) goto L2f
            return r0
        L2f:
            return r1
        L30:
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            if (r2 != r3) goto L3f
            java.lang.String r4 = r4.value
            boolean r4 = r5.equals(r4)
            return r4
        L3f:
            java.lang.Class r2 = r5.getClass()
            java.lang.Class r3 = r4.getClass()
            if (r2 != r3) goto L64
            org.bytedeco.javacpp.tools.Token r5 = (org.bytedeco.javacpp.tools.Token) r5
            int r2 = r4.type
            int r3 = r5.type
            if (r2 != r3) goto L64
            java.lang.String r4 = r4.value
            if (r4 != 0) goto L59
            java.lang.String r2 = r5.value
            if (r2 == 0) goto L63
        L59:
            if (r4 == 0) goto L64
            java.lang.String r5 = r5.value
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L64
        L63:
            return r0
        L64:
            return r1
    }

    public org.bytedeco.javacpp.tools.Token expect(java.lang.Object... r5) throws org.bytedeco.javacpp.tools.ParserException {
            r4 = this;
            boolean r5 = r4.match(r5)
            if (r5 != 0) goto L4b
            org.bytedeco.javacpp.tools.ParserException r5 = new org.bytedeco.javacpp.tools.ParserException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.io.File r1 = r4.file
            r0.append(r1)
            java.lang.String r1 = ":"
            r0.append(r1)
            int r2 = r4.lineNumber
            r0.append(r2)
            r0.append(r1)
            java.lang.String r1 = r4.text
            if (r1 == 0) goto L33
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "\""
            r1.<init>(r2)
            java.lang.String r2 = r4.text
            java.lang.String r3 = "\": "
            java.lang.String r1 = J3.B.a(r1, r2, r3)
            goto L35
        L33:
            java.lang.String r1 = ""
        L35:
            r0.append(r1)
            java.lang.String r1 = "Unexpected token '"
            r0.append(r1)
            java.lang.String r4 = r4.toString()
            java.lang.String r1 = "'"
            java.lang.String r4 = J3.B.a(r0, r4, r1)
            r5.<init>(r4)
            throw r5
        L4b:
            return r4
    }

    public int hashCode() {
            r0 = this;
            int r0 = r0.type
            return r0
    }

    public boolean isEmpty() {
            r2 = this;
            int r0 = r2.type
            r1 = -1
            if (r0 != r1) goto Lf
            java.lang.String r2 = r2.spacing
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto Lf
            r2 = 1
            return r2
        Lf:
            r2 = 0
            return r2
    }

    public boolean match(java.lang.Object... r6) {
            r5 = this;
            int r0 = r6.length
            r1 = 0
            r2 = r1
            r3 = r2
        L4:
            if (r2 >= r0) goto L17
            r4 = r6[r2]
            if (r3 != 0) goto L13
            boolean r3 = r5.equals(r4)
            if (r3 == 0) goto L11
            goto L13
        L11:
            r3 = r1
            goto L14
        L13:
            r3 = 1
        L14:
            int r2 = r2 + 1
            goto L4
        L17:
            return r3
    }

    public java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = r1.value
            if (r0 == 0) goto Ld
            int r0 = r0.length()
            if (r0 <= 0) goto Ld
            java.lang.String r1 = r1.value
            return r1
        Ld:
            int r1 = r1.type
            char r1 = (char) r1
            java.lang.String r1 = java.lang.String.valueOf(r1)
            return r1
    }
}
