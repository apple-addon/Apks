package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class Templates {
    static final java.util.regex.Pattern templatePattern = null;

    static {
            java.lang.String r0 = "<[^<>=]*>"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            org.bytedeco.javacpp.tools.Templates.templatePattern = r0
            return
    }

    public Templates() {
            r0 = this;
            r0.<init>()
            return
    }

    public static boolean notExists(java.lang.String r1) {
            java.lang.String r0 = strip(r1)
            int r0 = r0.length()
            int r1 = r1.length()
            if (r0 != r1) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    public static java.util.List<java.lang.String> splitNamespace(java.lang.String r1) {
            r0 = 0
            java.util.List r1 = splitNamespace(r1, r0)
            return r1
    }

    public static java.util.List<java.lang.String> splitNamespace(java.lang.String r8, boolean r9) {
            r0 = r8
        L1:
            java.util.regex.Pattern r1 = org.bytedeco.javacpp.tools.Templates.templatePattern
            java.util.regex.Matcher r1 = r1.matcher(r0)
            boolean r2 = r1.find()
            r3 = 0
            if (r2 == 0) goto L46
            int r2 = r1.end()
            int r4 = r1.start()
            int r2 = r2 - r4
            char[] r2 = new char[r2]
            r4 = 46
            java.util.Arrays.fill(r2, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r5 = r1.start()
            java.lang.String r3 = r0.substring(r3, r5)
            r4.append(r3)
            java.lang.String r3 = new java.lang.String
            r3.<init>(r2)
            r4.append(r3)
            int r1 = r1.end()
            java.lang.String r0 = r0.substring(r1)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            goto L1
        L46:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 41
            int r4 = r0.lastIndexOf(r2)
            if (r4 <= 0) goto L6d
            int r4 = r4 + (-1)
            r5 = 1
        L56:
            if (r4 < 0) goto L6d
            char r6 = r0.charAt(r4)
            if (r6 != r2) goto L61
            int r5 = r5 + 1
            goto L6a
        L61:
            r7 = 40
            if (r6 != r7) goto L6a
            int r5 = r5 + (-1)
            if (r5 != 0) goto L6a
            goto L6d
        L6a:
            int r4 = r4 + (-1)
            goto L56
        L6d:
            java.lang.String r2 = "::"
            int r2 = r0.indexOf(r2, r3)
            if (r2 < 0) goto L84
            if (r2 < r4) goto L7a
            r5 = -1
            if (r4 != r5) goto L84
        L7a:
            java.lang.String r3 = r8.substring(r3, r2)
            r1.add(r3)
            int r3 = r2 + 2
            goto L6d
        L84:
            if (r4 < 0) goto L92
            java.lang.String r0 = r8.substring(r3, r4)
            r1.add(r0)
            java.lang.String r8 = r8.substring(r4)
            goto L9b
        L92:
            java.lang.String r8 = r8.substring(r3)
            r1.add(r8)
            java.lang.String r8 = ""
        L9b:
            if (r9 == 0) goto La0
            r1.add(r8)
        La0:
            return r1
    }

    public static java.lang.String strip(java.lang.String r1) {
        L0:
            java.util.regex.Pattern r0 = org.bytedeco.javacpp.tools.Templates.templatePattern
            java.util.regex.Matcher r1 = r0.matcher(r1)
            java.lang.String r0 = ""
            java.lang.String r0 = r1.replaceFirst(r0)
            boolean r1 = r1.hitEnd()
            if (r1 == 0) goto L13
            return r0
        L13:
            r1 = r0
            goto L0
    }
}
