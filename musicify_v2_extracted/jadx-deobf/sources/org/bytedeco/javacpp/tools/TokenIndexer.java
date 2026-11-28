package org.bytedeco.javacpp.tools;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p133G3.C1491f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class TokenIndexer {
    Token[] array;
    InfoMap infoMap;
    final boolean isCFile;
    boolean raw = false;
    int index = 0;
    int counter = 0;

    public TokenIndexer(InfoMap infoMap, Token[] tokenArr, boolean z10) {
        this.infoMap = infoMap;
        this.array = tokenArr;
        this.isCFile = z10;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0338 A[Catch: IOException -> 0x0370, TryCatch #0 {IOException -> 0x0370, blocks: (B:19:0x0051, B:21:0x0070, B:23:0x0080, B:26:0x0095, B:28:0x009d, B:29:0x00a5, B:31:0x00ba, B:32:0x00c6, B:34:0x00da, B:35:0x00df, B:37:0x00e7, B:39:0x00f6, B:46:0x0122, B:40:0x00fc, B:42:0x0108, B:43:0x010f, B:45:0x011d, B:47:0x0127, B:49:0x012f, B:51:0x0132, B:55:0x0148, B:56:0x016f, B:58:0x0172, B:60:0x018a, B:64:0x019c, B:67:0x01ac, B:69:0x01b0, B:84:0x0211, B:70:0x01b5, B:72:0x01d1, B:80:0x0201, B:82:0x0205, B:83:0x020c, B:73:0x01d4, B:75:0x01ee, B:76:0x01f1, B:78:0x01fd, B:87:0x021d, B:89:0x0221, B:94:0x0256, B:91:0x022c, B:93:0x023d, B:97:0x0264, B:99:0x0270, B:122:0x02d6, B:124:0x02dc, B:127:0x02f0, B:129:0x02f8, B:131:0x030e, B:132:0x0338, B:133:0x033b, B:134:0x033e, B:135:0x0340, B:137:0x0343, B:139:0x034d, B:144:0x0363, B:141:0x0351, B:143:0x0357, B:101:0x0274, B:104:0x027b, B:106:0x0281, B:108:0x028f, B:109:0x0297, B:111:0x029d, B:113:0x02aa, B:114:0x02bd, B:120:0x02d0, B:115:0x02c2, B:116:0x02c5, B:118:0x02ca, B:119:0x02cd), top: B:150:0x0051 }] */
    public Token[] expand(Token[] tokenArr, int i10, HashSet<String> hashSet) {
        String str;
        int i11;
        char c10;
        int i12;
        List[] listArr;
        int i13;
        String str2;
        if (i10 < tokenArr.length && this.infoMap.containsKey(tokenArr[i10].value) && !hashSet.contains(tokenArr[i10].value)) {
            hashSet.add(tokenArr[i10].value);
            Info info = null;
            for (Info info2 : this.infoMap.get(tokenArr[i10].value)) {
                if (info2 != null && info2.cppText != null) {
                    info = info2;
                }
            }
            if (info != null && (str = info.cppText) != null) {
                try {
                    Token token = tokenArr[i10];
                    Tokenizer tokenizer = new Tokenizer(str, token.file, token.lineNumber);
                    if (tokenizer.nextToken().match('#') && tokenizer.nextToken().match(Token.DEFINE) && tokenizer.nextToken().match(info.cppNames[0])) {
                        ArrayList arrayList = new ArrayList();
                        for (int i14 = 0; i14 < i10; i14++) {
                            arrayList.add(tokenArr[i14]);
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Token tokenNextToken = tokenizer.nextToken();
                        if (info.cppNames[0].equals("__COUNTER__")) {
                            int i15 = this.counter;
                            this.counter = i15 + 1;
                            tokenNextToken.value = Integer.toString(i15);
                        }
                        String str3 = tokenArr[i10].value;
                        if (tokenNextToken.match('(')) {
                            tokenNextToken = tokenizer.nextToken();
                            boolean z10 = false;
                            while (!tokenNextToken.isEmpty()) {
                                if (!tokenNextToken.match(5)) {
                                    if (!tokenNextToken.match("...")) {
                                        if (tokenNextToken.match(')')) {
                                            tokenNextToken = tokenizer.nextToken();
                                            break;
                                        }
                                    } else {
                                        arrayList2.add("__VA_ARGS__");
                                        z10 = true;
                                    }
                                } else {
                                    arrayList2.add(tokenNextToken.value);
                                }
                                tokenNextToken = tokenizer.nextToken();
                            }
                            int i16 = i10 + 1;
                            if (arrayList2.size() > 0) {
                                if (i16 < tokenArr.length) {
                                    if (!tokenArr[i16].match('(')) {
                                    }
                                }
                            }
                            String str4 = str3 + tokenArr[i16].spacing + tokenArr[i16];
                            int size = arrayList2.size();
                            listArr = new List[size];
                            i12 = i10 + 2;
                            int i17 = 0;
                            int i18 = 0;
                            c10 = ',';
                            while (i12 < tokenArr.length) {
                                Token token2 = tokenArr[i12];
                                str4 = str4 + token2.spacing + token2;
                                if (i18 == 0 && token2.match(')')) {
                                    break;
                                }
                                if (i18 == 0 && token2.match(',') && (!z10 || i17 + 1 < size)) {
                                    i17++;
                                    str2 = str4;
                                } else {
                                    str2 = str4;
                                    if (token2.match('(', '[', '{')) {
                                        i18++;
                                    } else if (token2.match(')', ']', '}')) {
                                        i18--;
                                    } else if (token2.match("]]")) {
                                        i18 -= 2;
                                    }
                                    if (i17 < size) {
                                        if (listArr[i17] == null) {
                                            listArr[i17] = new ArrayList();
                                        }
                                        listArr[i17].add(token2);
                                    }
                                }
                                i12++;
                                str4 = str2;
                            }
                            for (int i19 = 0; i19 < size; i19++) {
                                List list = listArr[i19];
                                if (list == null) {
                                    listArr[i19] = Arrays.asList(new Token[0]);
                                } else {
                                    if (this.infoMap.containsKey(((Token) list.get(0)).value)) {
                                        List list2 = listArr[i19];
                                        listArr[i19] = Arrays.asList(expand((Token[]) list2.toArray(new Token[list2.size()]), 0, hashSet));
                                    }
                                }
                            }
                            i11 = 0;
                            str3 = str4;
                        } else {
                            i11 = 0;
                            c10 = ',';
                            i12 = i10;
                            listArr = null;
                        }
                        int size2 = arrayList.size();
                        Info first = this.infoMap.getFirst(str3);
                        while (true) {
                            if ((first != null && first.skip) || tokenNextToken.isEmpty()) {
                                break;
                            }
                            int i20 = i11;
                            while (true) {
                                if (i20 >= arrayList2.size()) {
                                    if (tokenNextToken.type == -1) {
                                        tokenNextToken.type = 4;
                                    }
                                    arrayList.add(tokenNextToken);
                                    break;
                                }
                                if (((String) arrayList2.get(i20)).equals(tokenNextToken.value)) {
                                    String str5 = tokenNextToken.spacing;
                                    Iterator it = listArr[i20].iterator();
                                    while (it.hasNext()) {
                                        Token token3 = new Token((Token) it.next());
                                        if (str5 != null) {
                                            token3.spacing += str5;
                                        }
                                        arrayList.add(token3);
                                        str5 = null;
                                    }
                                    break;
                                }
                                i20++;
                            }
                            tokenNextToken = tokenizer.nextToken();
                        }
                        int i21 = size2;
                        while (i21 < arrayList.size()) {
                            if (((Token) arrayList.get(i21)).match("##")) {
                                if (i21 <= 0 || (i13 = i21 + 1) >= arrayList.size()) {
                                    arrayList.remove(i21);
                                } else {
                                    int i22 = i21 - 1;
                                    if (((Token) arrayList.get(i22)).match(Character.valueOf(c10))) {
                                        arrayList.remove(i21);
                                    } else {
                                        StringBuilder sb2 = new StringBuilder();
                                        Token token4 = (Token) arrayList.get(i22);
                                        sb2.append(token4.value);
                                        sb2.append(((Token) arrayList.get(i13)).value);
                                        token4.value = sb2.toString();
                                        arrayList.remove(i21);
                                        arrayList.remove(i21);
                                        i21--;
                                    }
                                }
                            }
                            i21++;
                        }
                        for (int i23 = i12 + 1; i23 < tokenArr.length; i23++) {
                            arrayList.add(tokenArr[i23]);
                        }
                        if ((first == null || !first.skip) && size2 < arrayList.size()) {
                            ((Token) arrayList.get(size2)).spacing = tokenArr[i10].spacing;
                        }
                        return (Token[]) arrayList.toArray(new Token[arrayList.size()]);
                    }
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return tokenArr;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x018d A[PHI: r10
      0x018d: PHI (r10v4 org.bytedeco.javacpp.tools.Info) = 
      (r10v1 org.bytedeco.javacpp.tools.Info)
      (r10v1 org.bytedeco.javacpp.tools.Info)
      (r10v5 org.bytedeco.javacpp.tools.Info)
      (r10v5 org.bytedeco.javacpp.tools.Info)
     binds: [B:65:0x01b2, B:66:0x01b4, B:61:0x01a1, B:56:0x018b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x018f A[PHI: r10
      0x018f: PHI (r10v3 org.bytedeco.javacpp.tools.Info) = 
      (r10v1 org.bytedeco.javacpp.tools.Info)
      (r10v5 org.bytedeco.javacpp.tools.Info)
      (r10v5 org.bytedeco.javacpp.tools.Info)
     binds: [B:66:0x01b4, B:61:0x01a1, B:56:0x018b] A[DONT_GENERATE, DONT_INLINE]] */
    public Token[] filter(Token[] tokenArr, int i10) {
        Token token;
        int i11 = i10;
        int i12 = i11 + 1;
        if (i12 >= tokenArr.length) {
            return tokenArr;
        }
        char c10 = '#';
        if (!tokenArr[i11].match('#') || !tokenArr[i12].match(Token.f69136IF, Token.IFDEF, Token.IFNDEF)) {
            return tokenArr;
        }
        ArrayList arrayList = new ArrayList();
        for (int i13 = 0; i13 < i11; i13++) {
            arrayList.add(tokenArr[i13]);
        }
        int i14 = 1;
        boolean z10 = true;
        int i15 = 0;
        boolean z11 = false;
        Info first = null;
        while (i11 < tokenArr.length) {
            String str = tokenArr[i11].spacing;
            int iLastIndexOf = str.lastIndexOf(10) + i14;
            if (tokenArr[i11].match(Character.valueOf(c10))) {
                int i16 = i11 + 1;
                Token token2 = tokenArr[i16];
                Token token3 = Token.f69136IF;
                Token token4 = Token.IFDEF;
                Token token5 = Token.IFNDEF;
                if (token2.match(token3, token4, token5)) {
                    i15++;
                }
                token = (i15 == i14 && tokenArr[i16].match(token3, token4, token5, Token.ELIF, Token.ELSE, Token.ENDIF)) ? tokenArr[i16] : null;
                if (tokenArr[i16].match(Token.ENDIF)) {
                    i15--;
                }
            } else {
                token = null;
            }
            if (token != null) {
                i11 += 2;
                Token token6 = new Token();
                int i17 = 4;
                token6.type = 4;
                token6.spacing = str.substring(0, iLastIndexOf);
                token6.value = "// " + str.substring(iLastIndexOf) + "#" + token.spacing + token;
                arrayList.add(token6);
                String string = "";
                while (i11 < tokenArr.length && tokenArr[i11].spacing.indexOf(10) < 0) {
                    if (!tokenArr[i11].match(Integer.valueOf(i17))) {
                        StringBuilder sbM2562c = C1491f.m2562c(string);
                        sbM2562c.append(tokenArr[i11].spacing);
                        sbM2562c.append(tokenArr[i11]);
                        string = sbM2562c.toString();
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(token6.value);
                    String str2 = "\n// ";
                    if (!tokenArr[i11].match("\n")) {
                        str2 = tokenArr[i11].spacing + tokenArr[i11].toString().replaceAll("\n", "\n// ");
                    }
                    sb2.append(str2);
                    token6.value = sb2.toString();
                    i11++;
                    i17 = 4;
                }
                Token token7 = Token.f69136IF;
                Token token8 = Token.IFDEF;
                Token token9 = Token.IFNDEF;
                if (token.match(token7, token8, token9, Token.ELIF)) {
                    z10 = first == null || !z11;
                    first = this.infoMap.getFirst(string);
                    if (first == null) {
                        try {
                            if (Integer.decode(string.trim()).intValue() != 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                        } catch (NumberFormatException unused) {
                        }
                    } else if (!token.match(token9)) {
                        z10 = first.define;
                    } else if (first.define) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } else if (!token.match(Token.ELSE)) {
                    if (token.match(Token.ENDIF) && i15 == 0) {
                        break;
                    }
                } else if (first == null || !z10) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else if (z10) {
                arrayList.add(tokenArr[i11]);
                i11++;
            } else {
                i11++;
            }
            z11 = z10 || z11;
            c10 = '#';
            i14 = 1;
        }
        while (i11 < tokenArr.length) {
            arrayList.add(tokenArr[i11]);
            i11++;
        }
        return (Token[]) arrayList.toArray(new Token[arrayList.size()]);
    }

    public Token get() {
        return get(0);
    }

    public Token next() {
        int iPreprocess = this.raw ? this.index + 1 : preprocess(this.index, 1);
        this.index = iPreprocess;
        Token[] tokenArr = this.array;
        if (iPreprocess < tokenArr.length) {
            return tokenArr[iPreprocess];
        }
        Token token = tokenArr[tokenArr.length - 1];
        Token token2 = Token.EOF;
        if (!token.match(token2)) {
            return token2;
        }
        Token[] tokenArr2 = this.array;
        return tokenArr2[tokenArr2.length - 1];
    }

    public int preprocess(int i10, int i11) {
        Token[] tokenArr;
        Token[] tokenArr2;
        while (true) {
            tokenArr = null;
            if (i10 >= this.array.length) {
                break;
            }
            HashSet<String> hashSet = new HashSet<>();
            Token[] tokenArr3 = null;
            while (true) {
                tokenArr2 = this.array;
                if (tokenArr3 == tokenArr2) {
                    break;
                }
                Token[] tokenArrFilter = filter(tokenArr2, i10);
                this.array = tokenArrFilter;
                this.array = expand(tokenArrFilter, i10, hashSet);
                tokenArr3 = tokenArr2;
            }
            if (!tokenArr2[i10].match(4) && (i11 = i11 - 1) < 0) {
                break;
            }
            i10++;
        }
        HashSet<String> hashSet2 = new HashSet<>();
        while (true) {
            Token[] tokenArr4 = this.array;
            if (tokenArr == tokenArr4) {
                return i10;
            }
            Token[] tokenArrFilter2 = filter(tokenArr4, i10);
            this.array = tokenArrFilter2;
            this.array = expand(tokenArrFilter2, i10, hashSet2);
            tokenArr = tokenArr4;
        }
    }

    public Token get(int i10) {
        int iPreprocess = this.raw ? this.index + i10 : preprocess(this.index, i10);
        Token[] tokenArr = this.array;
        if (iPreprocess < tokenArr.length) {
            return tokenArr[iPreprocess];
        }
        Token token = tokenArr[tokenArr.length - 1];
        Token token2 = Token.EOF;
        if (!token.match(token2)) {
            return token2;
        }
        Token[] tokenArr2 = this.array;
        return tokenArr2[tokenArr2.length - 1];
    }
}
