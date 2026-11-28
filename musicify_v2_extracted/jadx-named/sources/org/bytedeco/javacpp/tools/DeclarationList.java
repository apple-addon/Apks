package org.bytedeco.javacpp.tools;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class DeclarationList extends ArrayList<Declaration> {
    Context context;
    ListIterator<Info> infoIterator;
    InfoMap infoMap;
    DeclarationList inherited;
    String spacing;
    TemplateMap templateMap;

    public DeclarationList() {
        this.infoMap = null;
        this.context = null;
        this.templateMap = null;
        this.infoIterator = null;
        this.spacing = null;
        this.inherited = null;
    }

    public String rescan(String str) {
        if (this.spacing == null) {
            return str;
        }
        Scanner scanner = new Scanner(str);
        String str2 = "";
        while (scanner.hasNextLine()) {
            try {
                str2 = str2 + this.spacing + scanner.nextLine();
                int iLastIndexOf = this.spacing.lastIndexOf(10);
                this.spacing = iLastIndexOf >= 0 ? this.spacing.substring(iLastIndexOf) : "\n";
            } catch (Throwable th2) {
                try {
                    scanner.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        scanner.close();
        return str2;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Declaration declaration) {
        return add(declaration, (String) null);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0142  */
    /* JADX WARN: Code duplicated, block: B:107:0x0150  */
    /* JADX WARN: Code duplicated, block: B:109:0x0156  */
    /* JADX WARN: Code duplicated, block: B:111:0x015c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0160  */
    /* JADX WARN: Code duplicated, block: B:127:0x0182  */
    /* JADX WARN: Code duplicated, block: B:131:0x018f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:132:0x0190  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:137:0x01af  */
    /* JADX WARN: Code duplicated, block: B:156:0x01df  */
    /* JADX WARN: Code duplicated, block: B:158:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:169:0x0204  */
    /* JADX WARN: Code duplicated, block: B:173:0x020f  */
    /* JADX WARN: Code duplicated, block: B:177:0x021c  */
    /* JADX WARN: Code duplicated, block: B:201:0x025a  */
    /* JADX WARN: Code duplicated, block: B:204:0x0264  */
    /* JADX WARN: Code duplicated, block: B:226:0x017b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x019f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x0287 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x01d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x0224 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x0216 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x0272 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x025e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0132  */
    /* JADX WARN: Instruction removed from duplicated block: B:109:0x0156, please report this as an issue */
    public boolean add(Declaration declaration, String str) {
        boolean z10;
        Type type;
        String str2;
        String strSubstring;
        String strSubstring2;
        InfoMap infoMap;
        Type type2;
        ArrayList arrayList;
        ListIterator listIterator;
        boolean z11;
        Declaration declaration2;
        Context context;
        ListIterator<Declaration> listIterator2;
        boolean z12;
        DeclarationList declarationList;
        ListIterator<Declaration> listIterator3;
        Declaration next;
        Declaration next2;
        String str3;
        boolean z13;
        Declarator declarator;
        Type type3;
        Declarator declarator2;
        Parameters parameters;
        Declarator[] declaratorArr;
        Declaration declaration3;
        Declaration declaration4;
        Declarator declarator3;
        Type type4;
        Info first;
        Parameters parameters2;
        int i10;
        Type type5;
        Info first2;
        Type type6;
        String strConstructorName;
        TemplateMap templateMap = this.templateMap;
        if (templateMap != null && templateMap.empty() && !declaration.custom && ((type6 = declaration.type) != null || declaration.declarator != null)) {
            if (this.infoIterator == null) {
                TemplateMap templateMap2 = this.templateMap;
                templateMap2.type = type6;
                Declarator declarator4 = declaration.declarator;
                templateMap2.declarator = declarator4;
                if (declarator4 != null) {
                    strConstructorName = declarator4.type.constructor ? Parser.constructorName(declarator4.cppName) : declarator4.cppName;
                } else {
                    strConstructorName = type6.cppName;
                }
                String[] strArr = {str, strConstructorName};
                for (int i11 = 0; i11 < 2; i11++) {
                    String str4 = strArr[i11];
                    if (str4 != null) {
                        List<Info> list = this.infoMap.get(str4);
                        boolean z14 = false;
                        for (Info info : list) {
                            String[] strArr2 = info.javaNames;
                            z14 |= (strArr2 != null && strArr2.length > 0) || info.define;
                        }
                        if (!declaration.function || z14) {
                            this.infoIterator = list.size() > 0 ? new ArrayList(list).listIterator() : null;
                            break;
                        }
                    }
                }
            }
        } else {
            InfoMap infoMap2 = this.infoMap;
            if (infoMap2 != null && !declaration.incomplete && (type = declaration.type) != null && (str2 = type.cppName) != null && this.infoIterator == null) {
                List<Info> list2 = infoMap2.get(str2);
                List<Info> list3 = this.infoMap.get("const " + declaration.type.cppName);
                if (list2 != null && list3 != null && !list2.equals(list3)) {
                    Iterator<Info> it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            strSubstring = null;
                            break;
                        }
                        String[] strArr3 = it.next().pointerTypes;
                        if (strArr3 != null && strArr3.length > 0) {
                            String str5 = strArr3[0];
                            strSubstring = str5.substring(str5.lastIndexOf(" ") + 1);
                            break;
                        }
                    }
                    Iterator<Info> it2 = list3.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            strSubstring2 = null;
                            break;
                        }
                        String[] strArr4 = it2.next().pointerTypes;
                        if (strArr4 != null && strArr4.length > 0) {
                            String str6 = strArr4[0];
                            strSubstring2 = str6.substring(str6.lastIndexOf(" ") + 1);
                            break;
                        }
                    }
                } else {
                    strSubstring = null;
                    strSubstring2 = null;
                }
                if (strSubstring2 != null && strSubstring != null && !strSubstring2.equals(strSubstring)) {
                    list2.addAll(list3);
                    this.infoIterator = list2.size() > 0 ? list2.listIterator() : null;
                }
                infoMap = this.infoMap;
                if (infoMap != null && (declarator3 = declaration.declarator) != null && (type4 = declarator3.type) != null) {
                    first = infoMap.getFirst(type4.cppName);
                    if (first == null && first.skip && first.valueTypes == null && first.pointerTypes == null) {
                        z10 = false;
                        break;
                    }
                    parameters2 = declaration.declarator.parameters;
                    if (parameters2 != null) {
                        for (Declarator declarator5 : parameters2.declarators) {
                            if (declarator5 == null && (type5 = declarator5.type) != null && (first2 = this.infoMap.getFirst(type5.cppName)) != null && first2.skip && first2.valueTypes == null && first2.pointerTypes == null) {
                                z10 = false;
                                break;
                            }
                        }
                    }
                }
                type2 = declaration.type;
                if (type2 != null && type2.javaName.equals("Pointer")) {
                    z10 = false;
                }
                if (!z10) {
                    return false;
                }
                arrayList = new ArrayList();
                listIterator = arrayList.listIterator();
                listIterator.add(declaration);
                listIterator.previous();
                while (listIterator.hasNext()) {
                    declarator2 = ((Declaration) listIterator.next()).declarator;
                    if (declarator2 != null && (declaration4 = declarator2.definition) != null) {
                        listIterator.add(declaration4);
                        listIterator.previous();
                    }
                    if (declarator2 == null && (parameters = declarator2.parameters) != null && (declaratorArr = parameters.declarators) != null) {
                        for (Declarator declarator6 : declaratorArr) {
                            if (declarator6 != null && (declaration3 = declarator6.definition) != null) {
                                listIterator.add(declaration3);
                                listIterator.previous();
                            }
                        }
                    }
                }
                z11 = false;
                while (!arrayList.isEmpty()) {
                    declaration2 = (Declaration) arrayList.remove(arrayList.size() - 1);
                    context = this.context;
                    if (context != null) {
                        if (context.inaccessible || (context.virtualize && (declarator = declaration2.declarator) != null && (type3 = declarator.type) != null && type3.virtual)) {
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                        declaration2.inaccessible = z13;
                    }
                    if (declaration2.text.length() == 0) {
                        declaration2.inaccessible = true;
                    }
                    listIterator2 = listIterator();
                    z12 = false;
                    while (listIterator2.hasNext()) {
                        next2 = listIterator2.next();
                        if (next2 == null && (str3 = next2.signature) != null && str3.length() > 0 && next2.signature.equals(declaration2.signature)) {
                            if ((!next2.constMember || declaration2.constMember) && ((!next2.inaccessible || declaration2.inaccessible) && (!next2.incomplete || declaration2.incomplete))) {
                                z12 = true;
                            } else {
                                listIterator2.remove();
                            }
                        }
                    }
                    declarationList = this.inherited;
                    if (declarationList != null) {
                        listIterator3 = declarationList.listIterator();
                        while (listIterator3.hasNext()) {
                            next = listIterator3.next();
                            if (next.signature.length() <= 0 && next.signature.equals(declaration2.signature) && !next.incomplete && declaration2.incomplete) {
                                z12 = true;
                                break;
                            }
                        }
                    }
                    if (!z12) {
                        declaration2.text = rescan(declaration2.text);
                        super.add(declaration2);
                        z11 = true;
                    }
                }
                return z11;
            }
            z10 = true;
            infoMap = this.infoMap;
            if (infoMap != null) {
                first = infoMap.getFirst(type4.cppName);
                if (first == null) {
                    parameters2 = declaration.declarator.parameters;
                    if (parameters2 != null) {
                        while (i10 < r1) {
                            if (declarator5 == null) {
                            }
                        }
                    }
                } else {
                    parameters2 = declaration.declarator.parameters;
                    if (parameters2 != null) {
                        while (i10 < r1) {
                            if (declarator5 == null) {
                            }
                        }
                    }
                }
            }
            type2 = declaration.type;
            if (type2 != null) {
                z10 = false;
            }
            if (!z10) {
                return false;
            }
            arrayList = new ArrayList();
            listIterator = arrayList.listIterator();
            listIterator.add(declaration);
            listIterator.previous();
            while (listIterator.hasNext()) {
                declarator2 = ((Declaration) listIterator.next()).declarator;
                if (declarator2 != null) {
                    listIterator.add(declaration4);
                    listIterator.previous();
                }
                if (declarator2 == null) {
                }
            }
            z11 = false;
            while (!arrayList.isEmpty()) {
                declaration2 = (Declaration) arrayList.remove(arrayList.size() - 1);
                context = this.context;
                if (context != null) {
                    if (context.inaccessible) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    declaration2.inaccessible = z13;
                }
                if (declaration2.text.length() == 0) {
                    declaration2.inaccessible = true;
                }
                listIterator2 = listIterator();
                z12 = false;
                while (listIterator2.hasNext()) {
                    next2 = listIterator2.next();
                    if (next2 == null) {
                    }
                }
                declarationList = this.inherited;
                if (declarationList != null) {
                    listIterator3 = declarationList.listIterator();
                    while (listIterator3.hasNext()) {
                        next = listIterator3.next();
                        if (next.signature.length() <= 0) {
                        }
                    }
                }
                if (!z12) {
                    declaration2.text = rescan(declaration2.text);
                    super.add(declaration2);
                    z11 = true;
                }
            }
            return z11;
        }
        z10 = false;
        infoMap = this.infoMap;
        if (infoMap != null) {
            first = infoMap.getFirst(type4.cppName);
            if (first == null) {
                parameters2 = declaration.declarator.parameters;
                if (parameters2 != null) {
                    while (i10 < r1) {
                        if (declarator5 == null) {
                        }
                    }
                }
            } else {
                parameters2 = declaration.declarator.parameters;
                if (parameters2 != null) {
                    while (i10 < r1) {
                        if (declarator5 == null) {
                        }
                    }
                }
            }
        }
        type2 = declaration.type;
        if (type2 != null) {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        arrayList = new ArrayList();
        listIterator = arrayList.listIterator();
        listIterator.add(declaration);
        listIterator.previous();
        while (listIterator.hasNext()) {
            declarator2 = ((Declaration) listIterator.next()).declarator;
            if (declarator2 != null) {
                listIterator.add(declaration4);
                listIterator.previous();
            }
            if (declarator2 == null) {
            }
        }
        z11 = false;
        while (!arrayList.isEmpty()) {
            declaration2 = (Declaration) arrayList.remove(arrayList.size() - 1);
            context = this.context;
            if (context != null) {
                if (context.inaccessible) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                declaration2.inaccessible = z13;
            }
            if (declaration2.text.length() == 0) {
                declaration2.inaccessible = true;
            }
            listIterator2 = listIterator();
            z12 = false;
            while (listIterator2.hasNext()) {
                next2 = listIterator2.next();
                if (next2 == null) {
                }
            }
            declarationList = this.inherited;
            if (declarationList != null) {
                listIterator3 = declarationList.listIterator();
                while (listIterator3.hasNext()) {
                    next = listIterator3.next();
                    if (next.signature.length() <= 0) {
                    }
                }
            }
            if (!z12) {
                declaration2.text = rescan(declaration2.text);
                super.add(declaration2);
                z11 = true;
            }
        }
        return z11;
    }

    public DeclarationList(DeclarationList declarationList) {
        this.infoMap = null;
        this.context = null;
        this.templateMap = null;
        this.infoIterator = null;
        this.spacing = null;
        this.inherited = declarationList;
    }
}
