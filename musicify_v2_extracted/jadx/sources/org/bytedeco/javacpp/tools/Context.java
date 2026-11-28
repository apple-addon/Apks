package org.bytedeco.javacpp.tools;

import A.e;
import H.C1151a;
import J3.B;
import J3.C1334e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class Context {
    String baseType;
    boolean beanify;
    String constBaseName;
    String constName;
    String cppName;
    boolean immutable;
    boolean inaccessible;
    InfoMap infoMap;
    String javaName;
    String namespace;
    Map<String, String> namespaceMap;
    boolean objectify;
    TemplateMap templateMap;
    boolean upcast;
    List<String> usingList;
    Declarator variable;
    boolean virtualize;

    public Context() {
        this.namespace = null;
        this.baseType = null;
        this.cppName = null;
        this.javaName = null;
        this.constName = null;
        this.constBaseName = null;
        this.immutable = false;
        this.inaccessible = false;
        this.beanify = false;
        this.objectify = false;
        this.upcast = false;
        this.virtualize = false;
        this.variable = null;
        this.infoMap = null;
        this.templateMap = null;
        this.usingList = null;
        this.namespaceMap = null;
        this.usingList = new ArrayList();
        this.namespaceMap = new HashMap();
    }

    public String[] qualify(String str) {
        return qualify(str, null);
    }

    public String shorten(String str) {
        if (this.javaName != null) {
            String strF = C1151a.f(new StringBuilder(), this.javaName, '.');
            int i10 = 0;
            for (int i11 = 0; i11 < str.length() && i11 < strF.length() && str.charAt(i11) == strF.charAt(i11); i11++) {
                if (str.charAt(i11) == '.') {
                    i10 = i11;
                }
            }
            if (i10 > 0) {
                return str.substring(i10 + 1);
            }
        }
        return str;
    }

    public String[] qualify(String str, String str2) {
        char c10;
        String strSubstring;
        String strSubstring2;
        String strReplaceAll = str;
        if (strReplaceAll == null || strReplaceAll.length() == 0) {
            return new String[0];
        }
        char c11 = 2;
        if (strReplaceAll.startsWith("::")) {
            return new String[]{strReplaceAll.substring(2)};
        }
        for (Map.Entry<String, String> entry : this.namespaceMap.entrySet()) {
            strReplaceAll = strReplaceAll.replaceAll(B.a(new StringBuilder(), entry.getKey(), "::"), entry.getValue() + "::");
        }
        ArrayList arrayList = new ArrayList();
        String str3 = this.namespace;
        if (str3 == null) {
            str3 = "";
        }
        String strNormalize = this.infoMap.normalize(strReplaceAll, false, true);
        while (str3 != null) {
            String strA = str3.length() > 0 ? C1334e.a(str3, "::", strReplaceAll) : strReplaceAll;
            if (str2 != null && strA.endsWith(str2)) {
                strA = strA.substring(0, strA.length() - str2.length());
            }
            TemplateMap templateMap = this.templateMap;
            if (strA.endsWith(">")) {
                c10 = c11;
                break;
            }
            while (true) {
                if (templateMap == null) {
                    c10 = c11;
                    break;
                }
                String name = templateMap.getName();
                if (str2 != null && name != null && name.endsWith(str2)) {
                    name = name.substring(0, name.length() - str2.length());
                }
                if (strA.equals(name)) {
                    String string = "<";
                    String str4 = "";
                    for (Type type : templateMap.values()) {
                        char c12 = c11;
                        if (type != null) {
                            StringBuilder sbE = e.e(string, str4);
                            sbE.append(type.cppName);
                            str4 = ",";
                            string = sbE.toString();
                        }
                        c11 = c12;
                    }
                    c10 = c11;
                    StringBuilder sbE2 = e.e(strA, string);
                    sbE2.append(string.endsWith(">") ? " >" : ">");
                    sbE2.append(str2 != null ? str2 : "");
                    arrayList.add(sbE2.toString());
                    break;
                }
                templateMap = templateMap.parent;
            }
            arrayList.add(strA);
            for (String str5 : this.usingList) {
                int iLastIndexOf = str5.lastIndexOf("::") + 2;
                if (str3.length() > 0) {
                    StringBuilder sbE3 = e.e(str3, "::");
                    sbE3.append(str5.substring(0, iLastIndexOf));
                    strSubstring2 = sbE3.toString();
                } else {
                    strSubstring2 = str5.substring(0, iLastIndexOf);
                }
                String strSubstring3 = str5.substring(iLastIndexOf);
                if (strSubstring3.length() == 0 || strNormalize.equals(strSubstring3)) {
                    arrayList.add(strSubstring2 + strReplaceAll);
                }
            }
            String strNormalize2 = this.infoMap.normalize(str3, false, true);
            int iLastIndexOf2 = strNormalize2.lastIndexOf("::");
            if (iLastIndexOf2 >= 0) {
                strSubstring = strNormalize2.substring(0, iLastIndexOf2);
            } else {
                if (strNormalize2.length() > 0) {
                    str3 = "";
                } else {
                    strSubstring = null;
                }
                c11 = c10;
            }
            str3 = strSubstring;
            c11 = c10;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public Context(Context context) {
        this.namespace = null;
        this.baseType = null;
        this.cppName = null;
        this.javaName = null;
        this.constName = null;
        this.constBaseName = null;
        this.immutable = false;
        this.inaccessible = false;
        this.beanify = false;
        this.objectify = false;
        this.upcast = false;
        this.virtualize = false;
        this.variable = null;
        this.infoMap = null;
        this.templateMap = null;
        this.usingList = null;
        this.namespaceMap = null;
        this.namespace = context.namespace;
        this.baseType = context.baseType;
        this.cppName = context.cppName;
        this.javaName = context.javaName;
        this.constName = context.constName;
        this.constBaseName = context.constBaseName;
        this.immutable = context.immutable;
        this.inaccessible = context.inaccessible;
        this.beanify = context.beanify;
        this.objectify = context.objectify;
        this.upcast = context.upcast;
        this.virtualize = context.virtualize;
        this.variable = context.variable;
        this.infoMap = context.infoMap;
        this.templateMap = context.templateMap;
        this.usingList = context.usingList;
        this.namespaceMap = context.namespaceMap;
    }
}
