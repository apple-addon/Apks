package org.bytedeco.javacpp.tools;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class Templates {
    static final Pattern templatePattern = Pattern.compile("<[^<>=]*>");

    public static boolean notExists(String str) {
        return strip(str).length() == str.length();
    }

    public static List<String> splitNamespace(String str) {
        return splitNamespace(str, false);
    }

    public static String strip(String str) {
        while (true) {
            Matcher matcher = templatePattern.matcher(str);
            String strReplaceFirst = matcher.replaceFirst("");
            if (matcher.hitEnd()) {
                return strReplaceFirst;
            }
            str = strReplaceFirst;
        }
    }

    public static List<String> splitNamespace(String str, boolean z10) {
        int i10;
        String strSubstring;
        String str2 = str;
        while (true) {
            Matcher matcher = templatePattern.matcher(str2);
            i10 = 0;
            if (!matcher.find()) {
                break;
            }
            char[] cArr = new char[matcher.end() - matcher.start()];
            Arrays.fill(cArr, '.');
            str2 = str2.substring(0, matcher.start()) + new String(cArr) + str2.substring(matcher.end());
        }
        ArrayList arrayList = new ArrayList();
        int iLastIndexOf = str2.lastIndexOf(41);
        if (iLastIndexOf > 0) {
            iLastIndexOf--;
            int i11 = 1;
            while (iLastIndexOf >= 0) {
                char cCharAt = str2.charAt(iLastIndexOf);
                if (cCharAt != ')') {
                    if (cCharAt == '(' && (i11 = i11 - 1) == 0) {
                        break;
                    }
                } else {
                    i11++;
                }
                iLastIndexOf--;
            }
        }
        while (true) {
            int iIndexOf = str2.indexOf("::", i10);
            if (iIndexOf < 0 || (iIndexOf >= iLastIndexOf && iLastIndexOf != -1)) {
                break;
            }
            arrayList.add(str.substring(i10, iIndexOf));
            i10 = iIndexOf + 2;
        }
        if (iLastIndexOf >= 0) {
            arrayList.add(str.substring(i10, iLastIndexOf));
            strSubstring = str.substring(iLastIndexOf);
        } else {
            arrayList.add(str.substring(i10));
            strSubstring = "";
        }
        if (z10) {
            arrayList.add(strSubstring);
        }
        return arrayList;
    }
}
