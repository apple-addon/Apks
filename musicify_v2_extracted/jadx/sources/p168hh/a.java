package p168hh;

import E8.i;
import J3.C1330c;
import J3.C1334e;
import O1.q;
import com.apple.android.music.playback.BR;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import p128fh.b;
import p188ih.c;
import p209jh.d;
import p209jh.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    /* JADX WARN: Code duplicated, block: B:327:0x073b  */
    /* JADX WARN: Code duplicated, block: B:401:0x0814  */
    /* JADX WARN: Code duplicated, block: B:442:0x088e  */
    /* JADX WARN: Code duplicated, block: B:443:0x0892  */
    /* JADX WARN: Code duplicated, block: B:599:0x0895 A[SYNTHETIC] */
    public static b a(String str, p107eh.a aVar, int i10, int i11, EnumMap enumMap) throws i {
        p188ih.b bVar;
        c cVarA;
        int i12;
        c cVar;
        p128fh.a aVar2;
        p128fh.c cVarA2;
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
        p149gh.b bVar2;
        p149gh.b bVar3;
        int i18;
        char c11;
        p149gh.b bVar4;
        int i19 = 8;
        int i20 = 3;
        int i21 = 4;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (aVar != p107eh.a.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got " + aVar);
        }
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i10 + 'x' + i11);
        }
        p188ih.a aVarValueOf = p188ih.a.L;
        p107eh.b bVar5 = p107eh.b.ERROR_CORRECTION;
        if (enumMap.containsKey(bVar5)) {
            aVarValueOf = p188ih.a.valueOf(enumMap.get(bVar5).toString());
        }
        p107eh.b bVar6 = p107eh.b.MARGIN;
        int i22 = enumMap.containsKey(bVar6) ? Integer.parseInt(enumMap.get(bVar6).toString()) : 4;
        int[] iArr = p209jh.c.f61249a;
        p107eh.b bVar7 = p107eh.b.GS1_FORMAT;
        boolean z14 = enumMap.containsKey(bVar7) && Boolean.parseBoolean(enumMap.get(bVar7).toString());
        p107eh.b bVar8 = p107eh.b.QR_COMPACT;
        boolean z15 = enumMap.containsKey(bVar8) && Boolean.parseBoolean(enumMap.get(bVar8).toString());
        p107eh.b bVar9 = p107eh.b.CHARACTER_SET;
        boolean zContainsKey = enumMap.containsKey(bVar9);
        int i23 = 2;
        Object obj = p209jh.c.f61250b;
        Charset charsetForName = zContainsKey ? Charset.forName(enumMap.get(bVar9).toString()) : obj;
        int i24 = 1;
        if (z15) {
            if (charsetForName.equals(obj)) {
                charsetForName = null;
            }
            e eVar = new e(str, charsetForName, z14, aVarValueOf);
            c[] cVarArr = {e.e(e.d.SMALL), e.e(e.d.MEDIUM), e.e(e.d.LARGE)};
            e.c[] cVarArr2 = {eVar.d(cVarArr[0]), eVar.d(cVarArr[1]), eVar.d(cVarArr[2])};
            int i25 = 0;
            int i26 = Integer.MAX_VALUE;
            int i27 = -1;
            while (i25 < i20) {
                int i28 = i20;
                e.c cVar2 = cVarArr2[i25];
                int iA = cVar2.a(cVar2.f61269b);
                if (p209jh.c.c(iA, cVarArr[i25], eVar.f61259d) && iA < i26) {
                    i26 = iA;
                    i27 = i25;
                }
                i25++;
                i20 = i28;
            }
            if (i27 < 0) {
                throw new i("Data too big for any version");
            }
            e.c cVar3 = cVarArr2[i27];
            aVar2 = new p128fh.a();
            for (e.c.a aVar3 : cVar3.f61268a) {
                p188ih.b bVar10 = aVar3.f61271a;
                aVar2.b(bVar10.a(), 4);
                e.c cVar4 = e.c.this;
                int i29 = aVar3.f61274d;
                if (i29 > 0) {
                    aVar2.b(aVar3.a(), bVar10.e(cVar4.f61269b));
                }
                p188ih.b bVar11 = p188ih.b.ECI;
                int i30 = aVar3.f61273c;
                if (bVar10 == bVar11) {
                    aVar2.b(p128fh.c.a(e.this.f61258c.f58165a[i30].charset()).g(), 8);
                } else if (i29 > 0) {
                    String str2 = e.this.f61256a;
                    int i31 = aVar3.f61272b;
                    p209jh.c.a(str2.substring(i31, i29 + i31), bVar10, aVar2, e.this.f61258c.f58165a[i30].charset());
                }
            }
            cVar = cVar3.f61269b;
            i12 = 8;
        } else {
            if (p128fh.e.f58168b.equals(charsetForName) && p209jh.c.b(str)) {
                bVar = p188ih.b.KANJI;
            } else {
                int i32 = 0;
                boolean z16 = false;
                boolean z17 = false;
                while (true) {
                    if (i32 >= str.length()) {
                        if (!z16) {
                            if (!z17) {
                                bVar = p188ih.b.BYTE;
                                break;
                            }
                            bVar = p188ih.b.NUMERIC;
                            break;
                        }
                        bVar = p188ih.b.ALPHANUMERIC;
                        break;
                    }
                    char cCharAt = str.charAt(i32);
                    if (cCharAt < '0' || cCharAt > '9') {
                        if ((cCharAt < '`' ? p209jh.c.f61249a[cCharAt] : -1) == -1) {
                            bVar = p188ih.b.BYTE;
                            break;
                        }
                        z16 = true;
                    } else {
                        z17 = true;
                    }
                    i32++;
                }
            }
            p128fh.a aVar4 = new p128fh.a();
            p188ih.b bVar12 = p188ih.b.BYTE;
            if (bVar == bVar12 && zContainsKey && (cVarA2 = p128fh.c.a(charsetForName)) != null) {
                aVar4.b(p188ih.b.ECI.a(), 4);
                aVar4.b(cVarA2.g(), 8);
            }
            if (z14) {
                aVar4.b(p188ih.b.FNC1_FIRST_POSITION.a(), 4);
            }
            aVar4.b(bVar.a(), 4);
            p128fh.a aVar5 = new p128fh.a();
            p209jh.c.a(str, bVar, aVar5, charsetForName);
            p107eh.b bVar13 = p107eh.b.QR_VERSION;
            if (enumMap.containsKey(bVar13)) {
                cVarA = c.a(Integer.parseInt(enumMap.get(bVar13).toString()));
                if (!p209jh.c.c(bVar.e(cVarA) + aVar4.f58159b + aVar5.f58159b, cVarA, aVarValueOf)) {
                    throw new i("Data too big for requested version");
                }
            } else {
                int iE = bVar.e(c.a(1)) + aVar4.f58159b + aVar5.f58159b;
                int i33 = 1;
                while (true) {
                    if (i33 > 40) {
                        throw new i("Data too big");
                    }
                    c cVarA3 = c.a(i33);
                    if (p209jh.c.c(iE, cVarA3, aVarValueOf)) {
                        int iE2 = bVar.e(cVarA3) + aVar4.f58159b + aVar5.f58159b;
                        int i34 = 1;
                        int i35 = 40;
                        while (true) {
                            if (i34 > i35) {
                                throw new i("Data too big");
                            }
                            c cVarA4 = c.a(i34);
                            if (p209jh.c.c(iE2, cVarA4, aVarValueOf)) {
                                cVarA = cVarA4;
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
            p128fh.a aVar6 = new p128fh.a();
            int i36 = aVar4.f58159b;
            aVar6.c(aVar6.f58159b + i36);
            int i37 = 0;
            while (i37 < i36) {
                aVar6.a(aVar4.e(i37));
                i37++;
                i19 = i19;
            }
            i12 = i19;
            int iF = bVar == bVar12 ? aVar5.f() : str.length();
            int iE3 = bVar.e(cVarA);
            int i38 = 1 << iE3;
            if (iF >= i38) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(iF);
                sb2.append(" is bigger than ");
                sb2.append(i38 - 1);
                throw new i(sb2.toString());
            }
            aVar6.b(iF, iE3);
            int i39 = aVar5.f58159b;
            aVar6.c(aVar6.f58159b + i39);
            for (int i40 = 0; i40 < i39; i40++) {
                aVar6.a(aVar5.e(i40));
            }
            cVar = cVarA;
            aVar2 = aVar6;
        }
        c.b bVar14 = cVar.f59893b[aVarValueOf.ordinal()];
        int i41 = 0;
        for (c.a aVar7 : bVar14.f59898b) {
            i41 += aVar7.f59895a;
        }
        int i42 = i41 * bVar14.f59897a;
        int i43 = cVar.f59894c;
        int i44 = i43 - i42;
        int i45 = i44 * 8;
        if (aVar2.f58159b > i45) {
            throw new i("data bits cannot fit in the QR Code" + aVar2.f58159b + " > " + i45);
        }
        for (int i46 = 0; i46 < i21 && aVar2.f58159b < i45; i46++) {
            aVar2.a(false);
        }
        boolean z18 = false;
        int i47 = aVar2.f58159b & 7;
        if (i47 > 0) {
            for (int i48 = i12; i47 < i48; i48 = 8) {
                aVar2.a(z18);
                i47++;
                z18 = false;
            }
        }
        int iF2 = i44 - aVar2.f();
        for (int i49 = 0; i49 < iF2; i49++) {
            aVar2.b((i49 & 1) == 0 ? BR.isLive : 17, 8);
        }
        if (aVar2.f58159b != i45) {
            throw new i("Bits size does not equal capacity");
        }
        int i50 = 0;
        for (c.a aVar8 : bVar14.f59898b) {
            i50 += aVar8.f59895a;
        }
        if (aVar2.f() != i44) {
            throw new i("Number of bits and data bytes does not match");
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
                throw new i("Block ID too large");
            }
            int i55 = i43 % i50;
            int i56 = i50 - i55;
            int i57 = i43 / i50;
            int i58 = i44 / i50;
            int i59 = i58 + 1;
            int i60 = i57 - i58;
            int i61 = (i57 + 1) - i59;
            if (i60 != i61) {
                throw new i("EC bytes mismatch");
            }
            if (i50 != i56 + i55) {
                throw new i("RS blocks mismatch");
            }
            if (i43 != ((i59 + i61) * i55) + ((i58 + i60) * i56)) {
                throw new i("Total bytes mismatch");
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
                    if (aVar2.e(i68)) {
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
            p149gh.a aVar9 = p149gh.a.f58853g;
            ArrayList arrayList2 = new ArrayList();
            p128fh.a aVar10 = aVar2;
            p188ih.a aVar11 = aVarValueOf;
            arrayList2.add(new p149gh.b(aVar9, new int[]{1}));
            if (i73 == 0) {
                throw new IllegalArgumentException("No error correction bytes");
            }
            int i77 = i76 - i73;
            if (i77 <= 0) {
                throw new IllegalArgumentException("No data bytes provided");
            }
            if (i73 >= arrayList2.size()) {
                p149gh.b bVar15 = (p149gh.b) C1330c.b(1, arrayList2);
                int i78 = 1;
                int size = arrayList2.size();
                while (size <= i73) {
                    int i79 = size;
                    c cVar5 = cVar;
                    int i80 = i78;
                    int[] iArr5 = {i80, aVar9.f58854a[(size - 1) + aVar9.f58859f]};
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
                    bVar15.getClass();
                    p149gh.b bVar16 = bVar15;
                    p149gh.a aVar12 = bVar16.f58860a;
                    if (!aVar12.equals(aVar9)) {
                        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
                    }
                    if (bVar16.c() || iArr5[c11] == 0) {
                        bVar4 = aVar12.f58856c;
                    } else {
                        int[] iArr7 = bVar16.f58861b;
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
                                iArr8[i89] = iArr8[i89] ^ aVar12.a(i86, iArr9[i90]);
                                i88 = i90 + 1;
                            }
                            i84 = i85 + 1;
                            length = i87;
                        }
                        bVar4 = new p149gh.b(aVar12, iArr8);
                    }
                    arrayList2.add(bVar4);
                    size = i79 + 1;
                    bVar15 = bVar4;
                    cVar = cVar5;
                    i43 = i18;
                    i44 = i44;
                    i52 = i52;
                    i23 = 2;
                    i78 = 1;
                }
            }
            c cVar6 = cVar;
            int i91 = i43;
            int i92 = i44;
            int i93 = i52;
            p149gh.b bVar17 = (p149gh.b) arrayList2.get(i73);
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
                iArr12[i96] = aVar9.a(iArr10[i96], 1);
                i96++;
                i77 = i77;
            }
            int i97 = i77;
            p149gh.b bVar18 = new p149gh.b(aVar9, iArr12);
            if (!aVar9.equals(bVar17.f58860a)) {
                throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
            }
            if (bVar17.c()) {
                throw new IllegalArgumentException("Divide by 0");
            }
            int iB = bVar17.b();
            int[] iArr13 = bVar17.f58861b;
            int i98 = iArr13[(iArr13.length - 1) - iB];
            if (i98 == 0) {
                throw new ArithmeticException();
            }
            int i99 = aVar9.f58854a[(aVar9.f58857d - aVar9.f58855b[i98]) - 1];
            p149gh.b bVar19 = aVar9.f58856c;
            p149gh.b bVarA = bVar19;
            while (bVar18.b() >= bVar17.b() && !bVar18.c()) {
                int iB2 = bVar18.b() - bVar17.b();
                int iB3 = bVar18.b();
                p149gh.b bVar20 = bVar19;
                int[] iArr14 = bVar18.f58861b;
                int iA2 = aVar9.a(iArr14[(iArr14.length - 1) - iB3], i99);
                if (iB2 < 0) {
                    throw new IllegalArgumentException();
                }
                p149gh.a aVar13 = bVar17.f58860a;
                if (iA2 == 0) {
                    bVar2 = aVar13.f58856c;
                } else {
                    int length4 = iArr13.length;
                    int[] iArr15 = new int[length4 + iB2];
                    int i100 = 0;
                    while (i100 < length4) {
                        int i101 = i100;
                        iArr15[i101] = aVar13.a(iArr13[i101], iA2);
                        i100 = i101 + 1;
                    }
                    bVar2 = new p149gh.b(aVar13, iArr15);
                }
                if (iB2 < 0) {
                    throw new IllegalArgumentException();
                }
                if (iA2 == 0) {
                    bVar3 = bVar20;
                } else {
                    int[] iArr16 = new int[iB2 + 1];
                    iArr16[0] = iA2;
                    bVar3 = new p149gh.b(aVar9, iArr16);
                }
                bVarA = bVarA.a(bVar3);
                bVar18 = bVar18.a(bVar2);
                bVar19 = bVar20;
                bVar17 = bVar17;
                i99 = i99;
            }
            int[] iArr17 = new p149gh.b[]{bVarA, bVar18}[1].f58861b;
            int length5 = i73 - iArr17.length;
            for (int i102 = 0; i102 < length5; i102++) {
                iArr4[i97 + i102] = 0;
            }
            System.arraycopy(iArr17, 0, iArr4, i97 + length5, iArr17.length);
            byte[] bArr3 = new byte[i73];
            for (int i103 = 0; i103 < i73; i103++) {
                bArr3[i103] = (byte) iArr4[i62 + i103];
            }
            arrayList.add(new p209jh.a(bArr2, bArr3));
            iMax2 = Math.max(iMax2, i62);
            iMax = Math.max(iMax, i73);
            i52 = i93 + iArr2[0];
            i51 = i71 + 1;
            i22 = i53;
            i50 = i72;
            cVar = cVar6;
            aVar2 = aVar10;
            aVarValueOf = aVar11;
            i43 = i91;
            i44 = i92;
            i23 = 2;
            i24 = 1;
        }
        c cVar7 = cVar;
        p188ih.a aVar14 = aVarValueOf;
        int i104 = i43;
        int i105 = i22;
        if (i44 != i52) {
            throw new i("Data bytes does not match offset");
        }
        p128fh.a aVar15 = new p128fh.a();
        for (int i106 = 0; i106 < iMax2; i106++) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] bArr4 = ((p209jh.a) it.next()).f61244a;
                if (i106 < bArr4.length) {
                    aVar15.b(bArr4[i106], 8);
                }
            }
        }
        for (int i107 = 0; i107 < iMax; i107++) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] bArr5 = ((p209jh.a) it2.next()).f61245b;
                if (i107 < bArr5.length) {
                    aVar15.b(bArr5[i107], 8);
                }
            }
        }
        if (i104 != aVar15.f()) {
            StringBuilder sbC = C1334e.c(i104, "Interleaving error: ", " and ");
            sbC.append(aVar15.f());
            sbC.append(" differ.");
            throw new i(sbC.toString());
        }
        int i108 = (cVar7.f59892a * 4) + 17;
        p209jh.b bVar21 = new p209jh.b(i108, i108);
        p107eh.b bVar22 = p107eh.b.QR_MASK_PATTERN;
        if (enumMap.containsKey(bVar22)) {
            i13 = Integer.parseInt(enumMap.get(bVar22).toString());
            if (!(i13 >= 0 && i13 < 8)) {
                i13 = -1;
            }
        } else {
            i13 = -1;
        }
        int i109 = bVar21.f61247b;
        int i110 = bVar21.f61248c;
        if (i13 == -1) {
            i13 = -1;
            int i111 = Integer.MAX_VALUE;
            int i112 = 0;
            while (i112 < 8) {
                p188ih.a aVar16 = aVar14;
                d.a(aVar15, aVar16, cVar7, i112, bVar21);
                boolean z19 = true;
                int iF3 = q.f(bVar21, false) + q.f(bVar21, true);
                int i113 = 0;
                int i114 = 0;
                while (true) {
                    int i115 = i110 - 1;
                    bArr = bVar21.f61246a;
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
                int i119 = (i114 * 3) + iF3;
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
                aVar14 = aVar16;
            }
        }
        d.a(aVar15, aVar14, cVar7, i13, bVar21);
        int i138 = i105 * 2;
        int i139 = i109 + i138;
        int i140 = i138 + i110;
        int iMax3 = Math.max(i10, i139);
        int iMax4 = Math.max(i11, i140);
        int iMin = Math.min(iMax3 / i139, iMax4 / i140);
        int i141 = (iMax3 - (i109 * iMin)) / 2;
        int i142 = (iMax4 - (i110 * iMin)) / 2;
        b bVar23 = new b();
        if (iMax3 < 1 || iMax4 < 1) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        bVar23.f58160a = iMax3;
        bVar23.f58161b = iMax4;
        int i143 = (iMax3 + 31) / 32;
        bVar23.f58162c = i143;
        bVar23.f58163d = new int[i143 * iMax4];
        int i144 = 0;
        while (i144 < i110) {
            int i145 = i141;
            int i146 = 0;
            while (i146 < i109) {
                if (bVar21.a(i146, i144) == 1) {
                    if (i142 < 0 || i145 < 0) {
                        throw new IllegalArgumentException("Left and top must be nonnegative");
                    }
                    if (iMin < 1 || iMin < 1) {
                        throw new IllegalArgumentException("Height and width must be at least 1");
                    }
                    int i147 = i145 + iMin;
                    int i148 = i142 + iMin;
                    if (i148 > bVar23.f58161b || i147 > bVar23.f58160a) {
                        throw new IllegalArgumentException("The region must fit inside the matrix");
                    }
                    for (int i149 = i142; i149 < i148; i149++) {
                        int i150 = bVar23.f58162c * i149;
                        int i151 = i145;
                        while (i151 < i147) {
                            int i152 = (i151 / 32) + i150;
                            int i153 = iMin;
                            int[] iArr18 = bVar23.f58163d;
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
        return bVar23;
    }
}
