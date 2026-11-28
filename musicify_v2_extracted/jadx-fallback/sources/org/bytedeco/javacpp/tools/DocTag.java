package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class DocTag {
    static org.bytedeco.javacpp.tools.DocTag[] docTags;
    static java.lang.String[][] docTagsStr;
    java.util.regex.Pattern pattern;
    java.lang.String replacement;

    static {
            java.lang.String r0 = "\\\\"
            java.lang.String[] r1 = new java.lang.String[]{r0, r0}
            java.lang.String r0 = "@"
            java.lang.String r2 = "{@literal @}"
            java.lang.String[] r2 = new java.lang.String[]{r0, r2}
            java.lang.String r0 = "(?s)f\\[(.*?)[@\\\\]f\\]"
            java.lang.String r3 = "<pre>{@code \\\\[$1\\\\]}</pre>"
            java.lang.String[] r3 = new java.lang.String[]{r0, r3}
            java.lang.String r0 = "(?s)f\\{([^\\}]*)\\}\\s*\\{(.*?)[@\\\\]f\\}"
            java.lang.String r4 = "<pre>{@code \\\\begin{$1}$2\\\\end{$1}}</pre>"
            java.lang.String[] r4 = new java.lang.String[]{r0, r4}
            java.lang.String r0 = "(?s)f\\$(.*?)[@\\\\]f\\$"
            java.lang.String r5 = "{@code $1}"
            java.lang.String[] r5 = new java.lang.String[]{r0, r5}
            java.lang.String r0 = "authors?\\b"
            java.lang.String r6 = "@author"
            java.lang.String[] r6 = new java.lang.String[]{r0, r6}
            java.lang.String r0 = "deprecated\\b"
            java.lang.String r7 = "@deprecated"
            java.lang.String[] r7 = new java.lang.String[]{r0, r7}
            java.lang.String r0 = "(?:exception|throws?)\\b"
            java.lang.String r8 = "@throws"
            java.lang.String[] r8 = new java.lang.String[]{r0, r8}
            java.lang.String r0 = "param\\s*(\\[[a-z,\\s]+\\])\\s+([a-zA-Z\\$_]+)"
            java.lang.String r9 = "@param $2 $1"
            java.lang.String[] r9 = new java.lang.String[]{r0, r9}
            java.lang.String r0 = "param\\b"
            java.lang.String r10 = "@param"
            java.lang.String[] r10 = new java.lang.String[]{r0, r10}
            java.lang.String r0 = "(?:returns?|result)\\b"
            java.lang.String r11 = "@return"
            java.lang.String[] r11 = new java.lang.String[]{r0, r11}
            java.lang.String r0 = "(?:see|sa)\\b"
            java.lang.String r12 = "@see"
            java.lang.String[] r12 = new java.lang.String[]{r0, r12}
            java.lang.String r0 = "since\\b"
            java.lang.String r13 = "@since"
            java.lang.String[] r13 = new java.lang.String[]{r0, r13}
            java.lang.String r0 = "version\\b"
            java.lang.String r14 = "@version"
            java.lang.String[] r14 = new java.lang.String[]{r0, r14}
            java.lang.String[][] r0 = new java.lang.String[][]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14}
            org.bytedeco.javacpp.tools.DocTag.docTagsStr = r0
            r0 = 14
            org.bytedeco.javacpp.tools.DocTag[] r0 = new org.bytedeco.javacpp.tools.DocTag[r0]
            org.bytedeco.javacpp.tools.DocTag.docTags = r0
            r0 = 0
            r1 = r0
        L7c:
            java.lang.String[][] r2 = org.bytedeco.javacpp.tools.DocTag.docTagsStr
            int r3 = r2.length
            if (r1 >= r3) goto L94
            org.bytedeco.javacpp.tools.DocTag[] r3 = org.bytedeco.javacpp.tools.DocTag.docTags
            org.bytedeco.javacpp.tools.DocTag r4 = new org.bytedeco.javacpp.tools.DocTag
            r2 = r2[r1]
            r5 = r2[r0]
            r6 = 1
            r2 = r2[r6]
            r4.<init>(r5, r2)
            r3[r1] = r4
            int r1 = r1 + 1
            goto L7c
        L94:
            return
    }

    public DocTag(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
            r0.pattern = r1
            r0.replacement = r2
            return
    }
}
