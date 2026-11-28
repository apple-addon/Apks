package org.bytedeco.javacpp.tools;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class DocTag {
    Pattern pattern;
    String replacement;
    static String[][] docTagsStr = {new String[]{"\\\\", "\\\\"}, new String[]{"@", "{@literal @}"}, new String[]{"(?s)f\\[(.*?)[@\\\\]f\\]", "<pre>{@code \\\\[$1\\\\]}</pre>"}, new String[]{"(?s)f\\{([^\\}]*)\\}\\s*\\{(.*?)[@\\\\]f\\}", "<pre>{@code \\\\begin{$1}$2\\\\end{$1}}</pre>"}, new String[]{"(?s)f\\$(.*?)[@\\\\]f\\$", "{@code $1}"}, new String[]{"authors?\\b", "@author"}, new String[]{"deprecated\\b", "@deprecated"}, new String[]{"(?:exception|throws?)\\b", "@throws"}, new String[]{"param\\s*(\\[[a-z,\\s]+\\])\\s+([a-zA-Z\\$_]+)", "@param $2 $1"}, new String[]{"param\\b", "@param"}, new String[]{"(?:returns?|result)\\b", "@return"}, new String[]{"(?:see|sa)\\b", "@see"}, new String[]{"since\\b", "@since"}, new String[]{"version\\b", "@version"}};
    static DocTag[] docTags = new DocTag[14];

    static {
        int i10 = 0;
        while (true) {
            String[][] strArr = docTagsStr;
            if (i10 >= strArr.length) {
                return;
            }
            DocTag[] docTagArr = docTags;
            String[] strArr2 = strArr[i10];
            docTagArr[i10] = new DocTag(strArr2[0], strArr2[1]);
            i10++;
        }
    }

    public DocTag(String str, String str2) {
        this.pattern = Pattern.compile(str);
        this.replacement = str2;
    }
}
