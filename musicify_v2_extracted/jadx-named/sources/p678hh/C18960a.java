package p678hh;

import com.apple.android.music.playback.C13449BR;
import gh.C18771a;
import gh.C18772b;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import p096E8.C1038i;
import p195J3.C2491c;
import p195J3.C2495e;
import p295O1.C4303q;
import p624eh.EnumC18304a;
import p624eh.EnumC18305b;
import p646fh.C18470a;
import p646fh.C18471b;
import p646fh.C18474e;
import p646fh.EnumC18472c;
import p697ih.C19215c;
import p697ih.EnumC19213a;
import p697ih.EnumC19214b;
import p718jh.C19563a;
import p718jh.C19564b;
import p718jh.C19565c;
import p718jh.C19566d;
import p718jh.C19567e;

/* JADX INFO: renamed from: hh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18960a {
    /* JADX WARN: Code duplicated, block: B:327:0x073b  */
    /* JADX WARN: Code duplicated, block: B:401:0x0814  */
    /* JADX WARN: Code duplicated, block: B:442:0x088e  */
    /* JADX WARN: Code duplicated, block: B:443:0x0892  */
    /* JADX WARN: Code duplicated, block: B:599:0x0895 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static C18471b m25155a(String str, EnumC18304a enumC18304a, int i10, int i11, EnumMap enumMap) throws C1038i {
        EnumC19214b enumC19214b;
        C19215c c19215cM25596a;
        int i12;
        C19215c c19215c;
        C18470a c18470a;
        EnumC18472c enumC18472cM24624a;
        int i13;
        byte[][] bArr;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        char c10;
        C18772b c18772b;
        C18772b c18772b2;
        int i18;
        char c11;
        C18772b c18772b3;
        int i19 = 8;
        int i20 = 3;
        int i21 = 4;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (enumC18304a != EnumC18304a.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got " + enumC18304a);
        }
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i10 + 'x' + i11);
        }
        EnumC19213a enumC19213aValueOf = EnumC19213a.L;
        EnumC18305b enumC18305b = EnumC18305b.ERROR_CORRECTION;
        if (enumMap.containsKey(enumC18305b)) {
            enumC19213aValueOf = EnumC19213a.valueOf(enumMap.get(enumC18305b).toString());
        }
        EnumC18305b enumC18305b2 = EnumC18305b.MARGIN;
        int i22 = enumMap.containsKey(enumC18305b2) ? Integer.parseInt(enumMap.get(enumC18305b2).toString()) : 4;
        int[] iArr = C19565c.f62838a;
        EnumC18305b enumC18305b3 = EnumC18305b.GS1_FORMAT;
        boolean z14 = enumMap.containsKey(enumC18305b3) && Boolean.parseBoolean(enumMap.get(enumC18305b3).toString());
        EnumC18305b enumC18305b4 = EnumC18305b.QR_COMPACT;
        boolean z15 = enumMap.containsKey(enumC18305b4) && Boolean.parseBoolean(enumMap.get(enumC18305b4).toString());
        EnumC18305b enumC18305b5 = EnumC18305b.CHARACTER_SET;
        boolean zContainsKey = enumMap.containsKey(enumC18305b5);
        int i23 = 2;
        Object obj = C19565c.f62839b;
        Charset charsetForName = zContainsKey ? Charset.forName(enumMap.get(enumC18305b5).toString()) : obj;
        int i24 = 1;
        if (z15) {
            if (charsetForName.equals(obj)) {
                charsetForName = null;
            }
            C19567e c19567e = new C19567e(str, charsetForName, z14, enumC19213aValueOf);
            C19215c[] c19215cArr = {C19567e.m25956e(C19567e.d.SMALL), C19567e.m25956e(C19567e.d.MEDIUM), C19567e.m25956e(C19567e.d.LARGE)};
            C19567e.c[] cVarArr = {c19567e.m25958d(c19215cArr[0]), c19567e.m25958d(c19215cArr[1]), c19567e.m25958d(c19215cArr[2])};
            int i25 = 0;
            int i26 = Integer.MAX_VALUE;
            int i27 = -1;
            while (i25 < i20) {
                int i28 = i20;
                C19567e.c cVar = cVarArr[i25];
                int iM25959a = cVar.m25959a(cVar.f62858b);
                if (C19565c.m25947c(iM25959a, c19215cArr[i25], c19567e.f62848d) && iM25959a < i26) {
                    i26 = iM25959a;
                    i27 = i25;
                }
                i25++;
                i20 = i28;
            }
            if (i27 < 0) {
                throw new C1038i("Data too big for any version");
            }
            C19567e.c cVar2 = cVarArr[i27];
            c18470a = new C18470a();
            for (C19567e.c.a aVar : cVar2.f62857a) {
                EnumC19214b enumC19214b2 = aVar.f62860a;
                c18470a.m24620b(enumC19214b2.m25594a(), 4);
                C19567e.c cVar3 = C19567e.c.this;
                int i29 = aVar.f62863d;
                if (i29 > 0) {
                    c18470a.m24620b(aVar.m25960a(), enumC19214b2.m25595e(cVar3.f62858b));
                }
                EnumC19214b enumC19214b3 = EnumC19214b.ECI;
                int i30 = aVar.f62862c;
                if (enumC19214b2 == enumC19214b3) {
                    c18470a.m24620b(EnumC18472c.m24624a(C19567e.this.f62847c.f59713a[i30].charset()).m24626g(), 8);
                } else if (i29 > 0) {
                    String str2 = C19567e.this.f62845a;
                    int i31 = aVar.f62861b;
                    C19565c.m25945a(str2.substring(i31, i29 + i31), enumC19214b2, c18470a, C19567e.this.f62847c.f59713a[i30].charset());
                }
            }
            c19215c = cVar2.f62858b;
            i12 = 8;
        } else {
            if (C18474e.f59716b.equals(charsetForName) && C19565c.m25946b(str)) {
                enumC19214b = EnumC19214b.KANJI;
            } else {
                int i32 = 0;
                boolean z16 = false;
                boolean z17 = false;
                while (true) {
                    if (i32 >= str.length()) {
                        if (!z16) {
                            if (!z17) {
                                enumC19214b = EnumC19214b.BYTE;
                                break;
                            }
                            enumC19214b = EnumC19214b.NUMERIC;
                            break;
                        }
                        enumC19214b = EnumC19214b.ALPHANUMERIC;
                        break;
                    }
                    char cCharAt = str.charAt(i32);
                    if (cCharAt < '0' || cCharAt > '9') {
                        if ((cCharAt < '`' ? C19565c.f62838a[cCharAt] : -1) == -1) {
                            enumC19214b = EnumC19214b.BYTE;
                            break;
                        }
                        z16 = true;
                    } else {
                        z17 = true;
                    }
                    i32++;
                }
            }
            C18470a c18470a2 = new C18470a();
            EnumC19214b enumC19214b4 = EnumC19214b.BYTE;
            if (enumC19214b == enumC19214b4 && zContainsKey && (enumC18472cM24624a = EnumC18472c.m24624a(charsetForName)) != null) {
                c18470a2.m24620b(EnumC19214b.ECI.m25594a(), 4);
                c18470a2.m24620b(enumC18472cM24624a.m24626g(), 8);
            }
            if (z14) {
                c18470a2.m24620b(EnumC19214b.FNC1_FIRST_POSITION.m25594a(), 4);
            }
            c18470a2.m24620b(enumC19214b.m25594a(), 4);
            C18470a c18470a3 = new C18470a();
            C19565c.m25945a(str, enumC19214b, c18470a3, charsetForName);
            EnumC18305b enumC18305b6 = EnumC18305b.QR_VERSION;
            if (enumMap.containsKey(enumC18305b6)) {
                c19215cM25596a = C19215c.m25596a(Integer.parseInt(enumMap.get(enumC18305b6).toString()));
                if (!C19565c.m25947c(enumC19214b.m25595e(c19215cM25596a) + c18470a2.f59707b + c18470a3.f59707b, c19215cM25596a, enumC19213aValueOf)) {
                    throw new C1038i("Data too big for requested version");
                }
            } else {
                int iM25595e = enumC19214b.m25595e(C19215c.m25596a(1)) + c18470a2.f59707b + c18470a3.f59707b;
                int i33 = 1;
                while (true) {
                    if (i33 > 40) {
                        throw new C1038i("Data too big");
                    }
                    C19215c c19215cM25596a2 = C19215c.m25596a(i33);
                    if (C19565c.m25947c(iM25595e, c19215cM25596a2, enumC19213aValueOf)) {
                        int iM25595e2 = enumC19214b.m25595e(c19215cM25596a2) + c18470a2.f59707b + c18470a3.f59707b;
                        int i34 = 1;
                        int i35 = 40;
                        while (true) {
                            if (i34 > i35) {
                                throw new C1038i("Data too big");
                            }
                            C19215c c19215cM25596a3 = C19215c.m25596a(i34);
                            if (C19565c.m25947c(iM25595e2, c19215cM25596a3, enumC19213aValueOf)) {
                                c19215cM25596a = c19215cM25596a3;
                                break;
                            }
                            i34++;
                            i35 = 40;
                            i21 = i21;
                            i19 = 8;
                        }
                    } else {
                        i33++;
                        i21 = i21;
                        i19 = 8;
                    }
                }
            }
            C18470a c18470a4 = new C18470a();
            int i36 = c18470a2.f59707b;
            c18470a4.m24621c(c18470a4.f59707b + i36);
            int i37 = 0;
            while (i37 < i36) {
                c18470a4.m24619a(c18470a2.m24622e(i37));
                i37++;
                i19 = i19;
            }
            i12 = i19;
            int iM24623f = enumC19214b == enumC19214b4 ? c18470a3.m24623f() : str.length();
            int iM25595e3 = enumC19214b.m25595e(c19215cM25596a);
            int i38 = 1 << iM25595e3;
            if (iM24623f >= i38) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(iM24623f);
                sb2.append(" is bigger than ");
                sb2.append(i38 - 1);
                throw new C1038i(sb2.toString());
            }
            c18470a4.m24620b(iM24623f, iM25595e3);
            int i39 = c18470a3.f59707b;
            c18470a4.m24621c(c18470a4.f59707b + i39);
            for (int i40 = 0; i40 < i39; i40++) {
                c18470a4.m24619a(c18470a3.m24622e(i40));
            }
            c19215c = c19215cM25596a;
            c18470a = c18470a4;
        }
        C19215c.b bVar = c19215c.f61461b[enumC19213aValueOf.ordinal()];
        int i41 = 0;
        for (C19215c.a aVar2 : bVar.f61466b) {
            i41 += aVar2.f61463a;
        }
        int i42 = i41 * bVar.f61465a;
        int i43 = c19215c.f61462c;
        int i44 = i43 - i42;
        int i45 = i44 * 8;
        if (c18470a.f59707b > i45) {
            throw new C1038i("data bits cannot fit in the QR Code" + c18470a.f59707b + " > " + i45);
        }
        for (int i46 = 0; i46 < i21 && c18470a.f59707b < i45; i46++) {
            c18470a.m24619a(false);
        }
        boolean z18 = false;
        int i47 = c18470a.f59707b & 7;
        if (i47 > 0) {
            for (int i48 = i12; i47 < i48; i48 = 8) {
                c18470a.m24619a(z18);
                i47++;
                z18 = false;
            }
        }
        int iM24623f2 = i44 - c18470a.m24623f();
        for (int i49 = 0; i49 < iM24623f2; i49++) {
            c18470a.m24620b((i49 & 1) == 0 ? C13449BR.isLive : 17, 8);
        }
        if (c18470a.f59707b != i45) {
            throw new C1038i("Bits size does not equal capacity");
        }
        int i50 = 0;
        for (C19215c.a aVar3 : bVar.f61466b) {
            i50 += aVar3.f61463a;
        }
        if (c18470a.m24623f() != i44) {
            throw new C1038i("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i50);
        int iMax = 0;
        int i51 = 0;
        int i52 = 0;
        int iMax2 = 0;
        while (i51 < i50) {
            int i53 = i22;
            int i54 = i24;
            int[] iArr2 = new int[i54];
            int[] iArr3 = new int[i54];
            if (i51 >= i50) {
                throw new C1038i("Block ID too large");
            }
            int i55 = i43 % i50;
            int i56 = i50 - i55;
            int i57 = i43 / i50;
            int i58 = i44 / i50;
            int i59 = i58 + 1;
            int i60 = i57 - i58;
            int i61 = (i57 + 1) - i59;
            if (i60 != i61) {
                throw new C1038i("EC bytes mismatch");
            }
            if (i50 != i56 + i55) {
                throw new C1038i("RS blocks mismatch");
            }
            if (i43 != ((i59 + i61) * i55) + ((i58 + i60) * i56)) {
                throw new C1038i("Total bytes mismatch");
            }
            if (i51 < i56) {
                c10 = 0;
                iArr2[0] = i58;
                iArr3[0] = i60;
            } else {
                c10 = 0;
                iArr2[0] = i59;
                iArr3[0] = i61;
            }
            int i62 = iArr2[c10];
            byte[] bArr2 = new byte[i62];
            int i63 = i52 * 8;
            int i64 = 0;
            while (i64 < i62) {
                int i65 = i51;
                int i66 = i50;
                int i67 = i64;
                int i68 = i63;
                int i69 = 0;
                for (int i70 = 0; i70 < 8; i70++) {
                    if (c18470a.m24622e(i68)) {
                        i69 = (1 << (7 - i70)) | i69;
                    }
                    i68++;
                }
                bArr2[i67] = (byte) i69;
                i63 = i68;
                i50 = i66;
                i51 = i65;
                i64 = i67 + 1;
            }
            int i71 = i51;
            int i72 = i50;
            int i73 = iArr3[0];
            int i74 = i62 + i73;
            int[] iArr4 = new int[i74];
            int i75 = 0;
            while (i75 < i62) {
                iArr4[i75] = bArr2[i75] & 255;
                i75++;
                i74 = i74;
            }
            int i76 = i74;
            C18771a c18771a = C18771a.f60413g;
            ArrayList arrayList2 = new ArrayList();
            C18470a c18470a5 = c18470a;
            EnumC19213a enumC19213a = enumC19213aValueOf;
            arrayList2.add(new C18772b(c18771a, new int[]{1}));
            if (i73 == 0) {
                throw new IllegalArgumentException("No error correction bytes");
            }
            int i77 = i76 - i73;
            if (i77 <= 0) {
                throw new IllegalArgumentException("No data bytes provided");
            }
            if (i73 >= arrayList2.size()) {
                C18772b c18772b4 = (C18772b) C2491c.m3973b(1, arrayList2);
                int i78 = 1;
                int size = arrayList2.size();
                while (size <= i73) {
                    int i79 = size;
                    C19215c c19215c2 = c19215c;
                    int i80 = i78;
                    int[] iArr5 = {i80, c18771a.f60414a[(size - 1) + c18771a.f60419f]};
                    if (iArr5[0] == 0) {
                        i18 = i43;
                        int i81 = i23;
                        int i82 = i80;
                        while (i82 < i81 && iArr5[i82] == 0) {
                            i82++;
                        }
                        if (i82 == i81) {
                            iArr5 = new int[]{0};
                            c11 = 0;
                        } else {
                            int i83 = 2 - i82;
                            int[] iArr6 = new int[i83];
                            c11 = 0;
                            System.arraycopy(iArr5, i82, iArr6, 0, i83);
                            iArr5 = iArr6;
                        }
                    } else {
                        i18 = i43;
                        c11 = 0;
                    }
                    c18772b4.getClass();
                    C18772b c18772b5 = c18772b4;
                    C18771a c18771a2 = c18772b5.f60420a;
                    if (!c18771a2.equals(c18771a)) {
                        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
                    }
                    if (c18772b5.m24902c() || iArr5[c11] == 0) {
                        c18772b3 = c18771a2.f60416c;
                    } else {
                        int[] iArr7 = c18772b5.f60421b;
                        int length = iArr7.length;
                        int length2 = iArr5.length;
                        int[] iArr8 = new int[(length + length2) - 1];
                        int[] iArr9 = iArr5;
                        int i84 = 0;
                        while (i84 < length) {
                            int i85 = i84;
                            int i86 = iArr7[i85];
                            int i87 = length;
                            int i88 = 0;
                            while (i88 < length2) {
                                int i89 = i85 + i88;
                                int i90 = i88;
                                iArr8[i89] = iArr8[i89] ^ c18771a2.m24899a(i86, iArr9[i90]);
                                i88 = i90 + 1;
                            }
                            i84 = i85 + 1;
                            length = i87;
                        }
                        c18772b3 = new C18772b(c18771a2, iArr8);
                    }
                    arrayList2.add(c18772b3);
                    size = i79 + 1;
                    c18772b4 = c18772b3;
                    c19215c = c19215c2;
                    i43 = i18;
                    i44 = i44;
                    i52 = i52;
                    i23 = 2;
                    i78 = 1;
                }
            }
            C19215c c19215c3 = c19215c;
            int i91 = i43;
            int i92 = i44;
            int i93 = i52;
            C18772b c18772b6 = (C18772b) arrayList2.get(i73);
            int[] iArr10 = new int[i77];
            System.arraycopy(iArr4, 0, iArr10, 0, i77);
            if (i77 == 0) {
                throw new IllegalArgumentException();
            }
            if (i77 > 1 && iArr10[0] == 0) {
                int i94 = 1;
                while (i94 < i77 && iArr10[i94] == 0) {
                    i94++;
                }
                if (i94 == i77) {
                    iArr10 = new int[]{0};
                } else {
                    int i95 = i77 - i94;
                    int[] iArr11 = new int[i95];
                    System.arraycopy(iArr10, i94, iArr11, 0, i95);
                    iArr10 = iArr11;
                }
            }
            if (i73 < 0) {
                throw new IllegalArgumentException();
            }
            int length3 = iArr10.length;
            int[] iArr12 = new int[length3 + i73];
            int i96 = 0;
            while (i96 < length3) {
                iArr12[i96] = c18771a.m24899a(iArr10[i96], 1);
                i96++;
                i77 = i77;
            }
            int i97 = i77;
            C18772b c18772b7 = new C18772b(c18771a, iArr12);
            if (!c18771a.equals(c18772b6.f60420a)) {
                throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
            }
            if (c18772b6.m24902c()) {
                throw new IllegalArgumentException("Divide by 0");
            }
            int iM24901b = c18772b6.m24901b();
            int[] iArr13 = c18772b6.f60421b;
            int i98 = iArr13[(iArr13.length - 1) - iM24901b];
            if (i98 == 0) {
                throw new ArithmeticException();
            }
            int i99 = c18771a.f60414a[(c18771a.f60417d - c18771a.f60415b[i98]) - 1];
            C18772b c18772b8 = c18771a.f60416c;
            C18772b c18772bM24900a = c18772b8;
            while (c18772b7.m24901b() >= c18772b6.m24901b() && !c18772b7.m24902c()) {
                int iM24901b2 = c18772b7.m24901b() - c18772b6.m24901b();
                int iM24901b3 = c18772b7.m24901b();
                C18772b c18772b9 = c18772b8;
                int[] iArr14 = c18772b7.f60421b;
                int iM24899a = c18771a.m24899a(iArr14[(iArr14.length - 1) - iM24901b3], i99);
                if (iM24901b2 < 0) {
                    throw new IllegalArgumentException();
                }
                C18771a c18771a3 = c18772b6.f60420a;
                if (iM24899a == 0) {
                    c18772b = c18771a3.f60416c;
                } else {
                    int length4 = iArr13.length;
                    int[] iArr15 = new int[length4 + iM24901b2];
                    int i100 = 0;
                    while (i100 < length4) {
                        int i101 = i100;
                        iArr15[i101] = c18771a3.m24899a(iArr13[i101], iM24899a);
                        i100 = i101 + 1;
                    }
                    c18772b = new C18772b(c18771a3, iArr15);
                }
                if (iM24901b2 < 0) {
                    throw new IllegalArgumentException();
                }
                if (iM24899a == 0) {
                    c18772b2 = c18772b9;
                } else {
                    int[] iArr16 = new int[iM24901b2 + 1];
                    iArr16[0] = iM24899a;
                    c18772b2 = new C18772b(c18771a, iArr16);
                }
                c18772bM24900a = c18772bM24900a.m24900a(c18772b2);
                c18772b7 = c18772b7.m24900a(c18772b);
                c18772b8 = c18772b9;
                c18772b6 = c18772b6;
                i99 = i99;
            }
            int[] iArr17 = new C18772b[]{c18772bM24900a, c18772b7}[1].f60421b;
            int length5 = i73 - iArr17.length;
            for (int i102 = 0; i102 < length5; i102++) {
                iArr4[i97 + i102] = 0;
            }
            System.arraycopy(iArr17, 0, iArr4, i97 + length5, iArr17.length);
            byte[] bArr3 = new byte[i73];
            for (int i103 = 0; i103 < i73; i103++) {
                bArr3[i103] = (byte) iArr4[i62 + i103];
            }
            arrayList.add(new C19563a(bArr2, bArr3));
            iMax2 = Math.max(iMax2, i62);
            iMax = Math.max(iMax, i73);
            i52 = i93 + iArr2[0];
            i51 = i71 + 1;
            i22 = i53;
            i50 = i72;
            c19215c = c19215c3;
            c18470a = c18470a5;
            enumC19213aValueOf = enumC19213a;
            i43 = i91;
            i44 = i92;
            i23 = 2;
            i24 = 1;
        }
        C19215c c19215c4 = c19215c;
        EnumC19213a enumC19213a2 = enumC19213aValueOf;
        int i104 = i43;
        int i105 = i22;
        if (i44 != i52) {
            throw new C1038i("Data bytes does not match offset");
        }
        C18470a c18470a6 = new C18470a();
        for (int i106 = 0; i106 < iMax2; i106++) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] bArr4 = ((C19563a) it.next()).f62833a;
                if (i106 < bArr4.length) {
                    c18470a6.m24620b(bArr4[i106], 8);
                }
            }
        }
        for (int i107 = 0; i107 < iMax; i107++) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] bArr5 = ((C19563a) it2.next()).f62834b;
                if (i107 < bArr5.length) {
                    c18470a6.m24620b(bArr5[i107], 8);
                }
            }
        }
        if (i104 != c18470a6.m24623f()) {
            StringBuilder sbM3981c = C2495e.m3981c(i104, "Interleaving error: ", " and ");
            sbM3981c.append(c18470a6.m24623f());
            sbM3981c.append(" differ.");
            throw new C1038i(sbM3981c.toString());
        }
        int i108 = (c19215c4.f61460a * 4) + 17;
        C19564b c19564b = new C19564b(i108, i108);
        EnumC18305b enumC18305b7 = EnumC18305b.QR_MASK_PATTERN;
        if (enumMap.containsKey(enumC18305b7)) {
            i13 = Integer.parseInt(enumMap.get(enumC18305b7).toString());
            if (!(i13 >= 0 && i13 < 8)) {
                i13 = -1;
            }
        } else {
            i13 = -1;
        }
        int i109 = c19564b.f62836b;
        int i110 = c19564b.f62837c;
        if (i13 == -1) {
            i13 = -1;
            int i111 = Integer.MAX_VALUE;
            int i112 = 0;
            while (i112 < 8) {
                EnumC19213a enumC19213a3 = enumC19213a2;
                C19566d.m25948a(c18470a6, enumC19213a3, c19215c4, i112, c19564b);
                boolean z19 = true;
                int iM6507f = C4303q.m6507f(c19564b, false) + C4303q.m6507f(c19564b, true);
                int i113 = 0;
                int i114 = 0;
                while (true) {
                    int i115 = i110 - 1;
                    bArr = c19564b.f62835a;
                    if (i113 >= i115) {
                        break;
                    }
                    byte[] bArr6 = bArr[i113];
                    int i116 = 0;
                    while (i116 < i109 - 1) {
                        byte b10 = bArr6[i116];
                        int i117 = i116 + 1;
                        int i118 = i113;
                        if (b10 == bArr6[i117]) {
                            byte[] bArr7 = bArr[i118 + 1];
                            if (b10 == bArr7[i116] && b10 == bArr7[i117]) {
                                i114++;
                            }
                        }
                        i116 = i117;
                        i113 = i118;
                    }
                    i113++;
                    z19 = true;
                }
                int i119 = (i114 * 3) + iM6507f;
                int i120 = 0;
                int i121 = 0;
                while (i120 < i110) {
                    int i122 = 0;
                    while (i122 < i109) {
                        byte[] bArr8 = bArr[i120];
                        int i123 = i122 + 6;
                        int i124 = i121;
                        if (i123 < i109) {
                            i14 = i119;
                            if (bArr8[i122] == 1 && bArr8[i122 + 1] == 0 && bArr8[i122 + 2] == 1 && bArr8[i122 + 3] == 1 && bArr8[i122 + 4] == 1 && bArr8[i122 + 5] == 0 && bArr8[i123] == 1) {
                                int i125 = i122 - 4;
                                if (i125 < 0 || bArr8.length < i122) {
                                    z12 = false;
                                    break;
                                }
                                while (true) {
                                    if (i125 >= i122) {
                                        z12 = true;
                                        break;
                                    }
                                    if (bArr8[i125] == 1) {
                                        z12 = false;
                                        break;
                                    }
                                    i125++;
                                }
                                if (!z12) {
                                    int i126 = i122 + 7;
                                    int i127 = i122 + 11;
                                    if (i126 >= 0 && bArr8.length >= i127) {
                                        while (true) {
                                            if (i126 >= i127) {
                                                z13 = true;
                                                break;
                                            }
                                            int i128 = i126;
                                            if (bArr8[i126] != 1) {
                                                i126 = i128 + 1;
                                            }
                                        }
                                        if (z13) {
                                        }
                                    }
                                    z13 = false;
                                    if (z13) {
                                    }
                                }
                                i121 = i124 + 1;
                            }
                            i15 = i120 + 6;
                            if (i15 < i110) {
                                i16 = i120;
                                i17 = 1;
                            } else if (bArr[i120][i122] != 1 && bArr[i120 + 1][i122] == 0 && bArr[i120 + 2][i122] == 1 && bArr[i120 + 3][i122] == 1 && bArr[i120 + 4][i122] == 1 && bArr[i120 + 5][i122] == 0 && bArr[i15][i122] == 1) {
                                int i129 = i120 - 4;
                                if (i129 < 0 || bArr.length < i120) {
                                    z10 = false;
                                    break;
                                }
                                while (true) {
                                    if (i129 >= i120) {
                                        z10 = true;
                                        break;
                                    }
                                    if (bArr[i129][i122] == 1) {
                                        z10 = false;
                                        break;
                                    }
                                    i129++;
                                }
                                if (z10) {
                                    i16 = i120;
                                    i17 = 1;
                                } else {
                                    int i130 = i120 + 7;
                                    int i131 = i120 + 11;
                                    if (i130 < 0 || bArr.length < i131) {
                                        i16 = i120;
                                        i17 = 1;
                                    } else {
                                        while (true) {
                                            if (i130 >= i131) {
                                                i16 = i120;
                                                i17 = 1;
                                                z11 = true;
                                                break;
                                            }
                                            i16 = i120;
                                            i17 = 1;
                                            if (bArr[i130][i122] != 1) {
                                                i130++;
                                                i120 = i16;
                                            }
                                        }
                                        if (z11) {
                                        }
                                    }
                                    z11 = false;
                                    if (z11) {
                                    }
                                }
                                i121 += i17;
                            } else {
                                i16 = i120;
                                i17 = 1;
                            }
                            i122 += i17;
                            i119 = i14;
                            i120 = i16;
                        } else {
                            i14 = i119;
                        }
                        i121 = i124;
                        i15 = i120 + 6;
                        if (i15 < i110) {
                            i16 = i120;
                            i17 = 1;
                        } else if (bArr[i120][i122] != 1) {
                            i16 = i120;
                            i17 = 1;
                        } else {
                            i16 = i120;
                            i17 = 1;
                        }
                        i122 += i17;
                        i119 = i14;
                        i120 = i16;
                    }
                    i120++;
                    i121 = i121;
                }
                int i132 = (i121 * 40) + i119;
                int i133 = 0;
                int i134 = 0;
                while (i133 < i110) {
                    byte[] bArr9 = bArr[i133];
                    int i135 = 0;
                    while (i135 < i109) {
                        int i136 = i133;
                        if (bArr9[i135] == 1) {
                            i134++;
                        }
                        i135++;
                        i133 = i136;
                    }
                    i133++;
                }
                int i137 = i110 * i109;
                int iAbs = (((Math.abs((i134 * 2) - i137) * 10) / i137) * 10) + i132;
                if (iAbs < i111) {
                    i111 = iAbs;
                    i13 = i112;
                }
                i112++;
                enumC19213a2 = enumC19213a3;
            }
        }
        C19566d.m25948a(c18470a6, enumC19213a2, c19215c4, i13, c19564b);
        int i138 = i105 * 2;
        int i139 = i109 + i138;
        int i140 = i138 + i110;
        int iMax3 = Math.max(i10, i139);
        int iMax4 = Math.max(i11, i140);
        int iMin = Math.min(iMax3 / i139, iMax4 / i140);
        int i141 = (iMax3 - (i109 * iMin)) / 2;
        int i142 = (iMax4 - (i110 * iMin)) / 2;
        C18471b c18471b = new C18471b();
        if (iMax3 < 1 || iMax4 < 1) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        c18471b.f59708a = iMax3;
        c18471b.f59709b = iMax4;
        int i143 = (iMax3 + 31) / 32;
        c18471b.f59710c = i143;
        c18471b.f59711d = new int[i143 * iMax4];
        int i144 = 0;
        while (i144 < i110) {
            int i145 = i141;
            int i146 = 0;
            while (i146 < i109) {
                if (c19564b.m25943a(i146, i144) == 1) {
                    if (i142 < 0 || i145 < 0) {
                        throw new IllegalArgumentException("Left and top must be nonnegative");
                    }
                    if (iMin < 1 || iMin < 1) {
                        throw new IllegalArgumentException("Height and width must be at least 1");
                    }
                    int i147 = i145 + iMin;
                    int i148 = i142 + iMin;
                    if (i148 > c18471b.f59709b || i147 > c18471b.f59708a) {
                        throw new IllegalArgumentException("The region must fit inside the matrix");
                    }
                    for (int i149 = i142; i149 < i148; i149++) {
                        int i150 = c18471b.f59710c * i149;
                        int i151 = i145;
                        while (i151 < i147) {
                            int i152 = (i151 / 32) + i150;
                            int i153 = iMin;
                            int[] iArr18 = c18471b.f59711d;
                            iArr18[i152] = iArr18[i152] | (1 << (i151 & 31));
                            i151++;
                            iMin = i153;
                        }
                    }
                }
                int i154 = iMin;
                i146++;
                i145 += i154;
                iMin = i154;
            }
            i144++;
            i142 += iMin;
        }
        return c18471b;
    }
}
