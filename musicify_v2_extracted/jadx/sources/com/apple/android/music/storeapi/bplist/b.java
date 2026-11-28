package com.apple.android.music.storeapi.bplist;

import J3.r;
import com.google.android.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f50561a = Logger.getLogger("BPlistParser");

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50562a;

        static {
            int[] iArr = new int[d.values().length];
            f50562a = iArr;
            try {
                iArr[d.kCFBinaryPlistMarkerNull.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f50562a[d.kCFBinaryPlistMarkerInt.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f50562a[d.kCFBinaryPlistMarkerReal.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f50562a[d.kCFBinaryPlistMarkerDate.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f50562a[d.kCFBinaryPlistMarkerData.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f50562a[d.kCFBinaryPlistMarkerASCIIString.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f50562a[d.kCFBinaryPlistMarkerUnicode16String.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f50562a[d.kCFBinaryPlistMarkerUID.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f50562a[d.kCFBinaryPlistMarkerArray.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f50562a[d.kCFBinaryPlistMarkerSet.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f50562a[d.kCFBinaryPlistMarkerDict.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f50562a[d.kCFBinaryPlistMarkerFalse.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f50562a[d.kCFBinaryPlistMarkerTrue.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f50562a[d.kCFBinaryPlistMarkerFill.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    public static boolean a(byte[] bArr) {
        try {
            return d(0, bArr) == 1651534953 && (d(4, bArr) & (-256)) == 1936994304;
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:208:0x0472  */
    /* JADX WARN: Code duplicated, block: B:211:0x0477  */
    /* JADX WARN: Code duplicated, block: B:216:0x048a  */
    /* JADX WARN: Code duplicated, block: B:225:0x049d  */
    /* JADX WARN: Code duplicated, block: B:226:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:241:0x047a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v29, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v42, types: [com.apple.android.music.storeapi.bplist.a$a] */
    /* JADX WARN: Type inference failed for: r5v43, types: [com.apple.android.music.storeapi.bplist.a$e] */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46, types: [com.apple.android.music.storeapi.bplist.a$b] */
    /* JADX WARN: Type inference failed for: r5v48, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v81 */
    /* JADX WARN: Type inference failed for: r5v82 */
    /* JADX WARN: Type inference failed for: r5v83 */
    public static com.apple.android.music.storeapi.bplist.a b(byte[] bArr) throws IOException {
        ArrayList arrayList;
        d dVar;
        ArrayList arrayList2;
        int i10;
        int i11;
        d dVar2;
        ?? l;
        Object date;
        ?? CopyOfRange;
        String str;
        long jD;
        long jD2;
        long jD3;
        boolean[] zArr;
        int size;
        com.apple.android.music.storeapi.bplist.a aVar;
        int i12;
        Object obj;
        byte[] byteArray = bArr;
        if (!a(byteArray)) {
            Inflater inflater = new Inflater(true);
            inflater.setInput(byteArray);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(byteArray.length * 2);
                try {
                    byte[] bArr2 = new byte[C.ROLE_FLAG_HAS_CHAPTER_TRACK];
                    while (!inflater.finished()) {
                        try {
                            int iInflate = inflater.inflate(bArr2);
                            if (iInflate == 0) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, 0, iInflate);
                        } catch (DataFormatException e10) {
                            throw new IOException(e10);
                        }
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    inflater.end();
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                inflater.end();
                throw th4;
            }
        }
        int length = byteArray.length;
        if (!a(byteArray)) {
            throw new IOException("Cannot parse binary property list.  Data does not start with 'bplist00' magic.");
        }
        c(length - 27, byteArray);
        long jC = c(length - 26, byteArray);
        long jC2 = c(length - 25, byteArray);
        long jE = e(length - 24, byteArray);
        e(length - 16, byteArray);
        long jE2 = e(length - 8, byteArray);
        com.apple.android.music.storeapi.bplist.a.d dVar3 = com.apple.android.music.storeapi.bplist.a.f50555c;
        com.apple.android.music.storeapi.bplist.a.c cVar = com.apple.android.music.storeapi.bplist.a.f50554b;
        Logger logger = f50561a;
        if (jE < 1) {
            logger.log(Level.SEVERE, "numObjects < 1");
        } else if (jE2 < 9) {
            logger.log(Level.SEVERE, "offsetTableOffset < 9");
        } else if (jC < 1) {
            logger.log(Level.SEVERE, "offsetIntSize < 1");
        } else if (jC2 < 1) {
            logger.log(Level.SEVERE, "objectRefSize < 1");
        } else {
            if (jE2 >= 1) {
                int i13 = 1;
                int i14 = (int) jC;
                int i15 = 2;
                int i16 = (int) ((((long) i14) * jE) + jE2 + 32);
                if (length != i16) {
                    logger.log(Level.SEVERE, r.d(i16, length, "bytes read do not correspond to the expected: ", " got: "));
                } else {
                    int i17 = (int) jE;
                    ArrayList arrayList3 = new ArrayList(i17);
                    for (int i18 = 0; i18 < jE; i18++) {
                        if (jC == 1) {
                            arrayList3.add(Long.valueOf(c((int) (((long) (i18 * i14)) + jE2), byteArray)));
                        } else if (jC == 2) {
                            arrayList3.add(Long.valueOf(f((int) (((long) (i18 * i14)) + jE2), byteArray)));
                        } else if (jC == 4) {
                            arrayList3.add(Long.valueOf(d((int) (((long) (i18 * i14)) + jE2), byteArray)));
                        } else {
                            arrayList3.add(Long.valueOf(e((int) (((long) (i18 * i14)) + jE2), byteArray)));
                        }
                    }
                    arrayList = new ArrayList(i17);
                    int i19 = 0;
                    while (i19 < arrayList3.size()) {
                        int iIntValue = ((Long) arrayList3.get(i19)).intValue();
                        int iC = (int) c(iIntValue, byteArray);
                        int i20 = iC & 240;
                        if (i20 > -1) {
                            d[] dVarArrValues = d.values();
                            int i21 = 0;
                            while (true) {
                                if (i21 < dVarArrValues.length) {
                                    dVar = dVarArrValues[i21];
                                    if (dVar._value != i20) {
                                        i21++;
                                    }
                                } else {
                                    dVar = null;
                                }
                            }
                        } else {
                            dVar = null;
                        }
                        if (dVar != null) {
                            int i22 = iC & 15;
                            long j10 = i22;
                            arrayList2 = arrayList3;
                            int i23 = iIntValue + 1;
                            i10 = i19;
                            char c10 = '\b';
                            if (!dVar._fixedLength && j10 == 15) {
                                int iC2 = (int) c(i23, byteArray);
                                int i24 = iIntValue + 2;
                                if ((iC2 & 240) != d.kCFBinaryPlistMarkerInt._value) {
                                    throw new IOException("variableLengthInt: Illegal marker " + Integer.toBinaryString(iC));
                                }
                                int i25 = i13 << (iC2 & 15);
                                int i26 = i25 + i24;
                                if (i26 > byteArray.length) {
                                    StringBuilder sbD = A.e.d("variableLengthInt: Illegal count ", i25, " for marker: ", iC, " of type: ");
                                    sbD.append(dVar);
                                    throw new IOException(sbD.toString());
                                }
                                i23 = i24;
                                long jC3 = 0;
                                while (i23 < i26) {
                                    jC3 = (jC3 << 8) | c(i23, byteArray);
                                    i23++;
                                }
                                j10 = jC3;
                            }
                            int[] iArr = a.f50562a;
                            switch (iArr[dVar.ordinal()]) {
                                case 1:
                                    arrayList = arrayList;
                                    i11 = i15;
                                    if (iC > -1) {
                                        d[] dVarArrValues2 = d.values();
                                        int i27 = 0;
                                        while (true) {
                                            if (i27 < dVarArrValues2.length) {
                                                dVar2 = dVarArrValues2[i27];
                                                if (dVar2._value != iC) {
                                                    i27++;
                                                }
                                            } else {
                                                dVar2 = null;
                                            }
                                        }
                                    } else {
                                        dVar2 = null;
                                    }
                                    if (dVar2 == null) {
                                        throw new IOException(F9.c.a(iC, "parsePrimitive: illegal primitive "));
                                    }
                                    int i28 = iArr[dVar2.ordinal()];
                                    if (i28 != i13) {
                                        switch (i28) {
                                            case 12:
                                                l = Boolean.FALSE;
                                                break;
                                            case 13:
                                                l = Boolean.TRUE;
                                                break;
                                            case 14:
                                                l = cVar;
                                                break;
                                            default:
                                                throw new IOException(F9.c.a(iC, "parsePrimitive: illegal primitive "));
                                        }
                                    } else {
                                        l = dVar3;
                                    }
                                    arrayList.add(l);
                                    i19 = i10 + 1;
                                    i15 = i11;
                                    arrayList = arrayList;
                                    arrayList3 = arrayList2;
                                    i13 = 1;
                                    break;
                                    break;
                                case 2:
                                    i11 = i15;
                                    int i29 = i13 << i22;
                                    if (i29 > 8) {
                                        throw new IllegalArgumentException(F9.c.a(i29, "parseInt: unsupported byte count:"));
                                    }
                                    long j11 = 0;
                                    int i30 = 0;
                                    while (i30 < i29) {
                                        char c11 = c10;
                                        j11 = (j11 << c11) | (((long) byteArray[i23 + i30]) & 255);
                                        i30++;
                                        arrayList = arrayList;
                                        c10 = c11;
                                    }
                                    arrayList = arrayList;
                                    l = new Long(j11);
                                    arrayList.add(l);
                                    i19 = i10 + 1;
                                    i15 = i11;
                                    arrayList = arrayList;
                                    arrayList3 = arrayList2;
                                    i13 = 1;
                                    break;
                                    break;
                                case 3:
                                    i11 = i15;
                                    if (i22 == i11) {
                                        l = Double.valueOf(Float.intBitsToFloat((int) d(i23, byteArray)));
                                    } else {
                                        if (i22 != 3) {
                                            throw new IllegalArgumentException(F9.c.a(i22, "parseReal: unsupported byte count:"));
                                        }
                                        l = Double.valueOf(Double.longBitsToDouble(e(i23, byteArray)));
                                    }
                                    arrayList = arrayList;
                                    arrayList.add(l);
                                    i19 = i10 + 1;
                                    i15 = i11;
                                    arrayList = arrayList;
                                    arrayList3 = arrayList2;
                                    i13 = 1;
                                    break;
                                case 4:
                                    double dLongBitsToDouble = Double.longBitsToDouble(e(i23, byteArray));
                                    date = new Date((long) ((9.783072E8d + dLongBitsToDouble) * 1000.0d));
                                    logger.log(Level.FINE, "parseDate double=" + dLongBitsToDouble + " long date=" + ((long) dLongBitsToDouble) + " converted=" + date);
                                    CopyOfRange = date;
                                    l = CopyOfRange;
                                    i11 = i15;
                                    arrayList.add(l);
                                    i19 = i10 + 1;
                                    i15 = i11;
                                    arrayList = arrayList;
                                    arrayList3 = arrayList2;
                                    i13 = 1;
                                    break;
                                case 5:
                                    CopyOfRange = Arrays.copyOfRange(byteArray, i23, ((int) j10) + i23);
                                    l = CopyOfRange;
                                    i11 = i15;
                                    arrayList.add(l);
                                    i19 = i10 + 1;
                                    i15 = i11;
                                    arrayList = arrayList;
                                    arrayList3 = arrayList2;
                                    i13 = 1;
                                    break;
                                case 6:
                                    int i31 = (int) j10;
                                    Charset charsetForName = Charset.forName(C.UTF8_NAME);
                                    if (Charset.isSupported("ASCII")) {
                                        charsetForName = Charset.forName("ASCII");
                                    }
                                    str = new String(byteArray, i23, i31, charsetForName);
                                    l = str;
                                    i11 = i15;
                                    arrayList.add(l);
                                    i19 = i10 + 1;
                                    i15 = i11;
                                    arrayList = arrayList;
                                    arrayList3 = arrayList2;
                                    i13 = 1;
                                    break;
                                case 7:
                                    int i32 = (int) j10;
                                    Charset charsetForName2 = Charset.forName(C.UTF8_NAME);
                                    if (Charset.isSupported("UTF-16BE")) {
                                        charsetForName2 = Charset.forName("UTF-16BE");
                                    }
                                    str = new String(byteArray, i23, i32 * 2, charsetForName2);
                                    l = str;
                                    i11 = i15;
                                    arrayList.add(l);
                                    i19 = i10 + 1;
                                    i15 = i11;
                                    arrayList = arrayList;
                                    arrayList3 = arrayList2;
                                    i13 = 1;
                                    break;
                                case 8:
                                    int i33 = i22 + 1;
                                    int i34 = 0;
                                    for (int i35 = 0; i35 < i33; i35++) {
                                        i34 = (i34 << 8) | (byteArray[i23 + i35] & 255);
                                    }
                                    date = new f(i34);
                                    CopyOfRange = date;
                                    l = CopyOfRange;
                                    i11 = i15;
                                    arrayList.add(l);
                                    i19 = i10 + 1;
                                    i15 = i11;
                                    arrayList = arrayList;
                                    arrayList3 = arrayList2;
                                    i13 = 1;
                                    break;
                                case 9:
                                    int i36 = (int) j10;
                                    CopyOfRange = new com.apple.android.music.storeapi.bplist.a.C0612a(i36);
                                    int i37 = (int) jC2;
                                    for (int i38 = 0; i38 < i36; i38++) {
                                        CopyOfRange.f50557a[i38] = (int) (jC2 == 1 ? c((i38 * i37) + i23, byteArray) : jC2 == 2 ? f((i38 * i37) + i23, byteArray) : d((i38 * i37) + i23, byteArray));
                                    }
                                    l = CopyOfRange;
                                    i11 = i15;
                                    arrayList.add(l);
                                    i19 = i10 + 1;
                                    i15 = i11;
                                    arrayList = arrayList;
                                    arrayList3 = arrayList2;
                                    i13 = 1;
                                    break;
                                case 10:
                                    int i39 = (int) j10;
                                    CopyOfRange = new com.apple.android.music.storeapi.bplist.a.e(i39);
                                    int i40 = (int) jC2;
                                    for (int i41 = 0; i41 < i39; i41++) {
                                        if (jC2 == 1) {
                                            jD = c((i41 * i40) + i23, byteArray);
                                        } else if (jC2 == 2) {
                                            jD = f((i41 * i40) + i23, byteArray);
                                        } else {
                                            jD = jC2 == 4 ? d((i41 * i40) + i23, byteArray) : e((i41 * i40) + i23, byteArray);
                                        }
                                        CopyOfRange.f50560a[i41] = (int) jD;
                                    }
                                    l = CopyOfRange;
                                    i11 = i15;
                                    arrayList.add(l);
                                    i19 = i10 + 1;
                                    i15 = i11;
                                    arrayList = arrayList;
                                    arrayList3 = arrayList2;
                                    i13 = 1;
                                    break;
                                case 11:
                                    int i42 = (int) j10;
                                    CopyOfRange = new com.apple.android.music.storeapi.bplist.a.b(i42);
                                    int i43 = (int) jC2;
                                    for (int i44 = 0; i44 < i42; i44++) {
                                        if (jC2 == 1) {
                                            jD3 = c((i44 * i43) + i23, byteArray);
                                        } else if (jC2 == 2) {
                                            jD3 = f((i44 * i43) + i23, byteArray);
                                        } else {
                                            jD3 = jC2 == 4 ? d((i44 * i43) + i23, byteArray) : e((i44 * i43) + i23, byteArray);
                                        }
                                        CopyOfRange.f50558a[i44] = (int) jD3;
                                    }
                                    int i45 = (i42 * i43) + i23;
                                    for (int i46 = 0; i46 < i42; i46++) {
                                        if (jC2 == 1) {
                                            jD2 = c((i46 * i43) + i45, byteArray);
                                        } else if (jC2 == 2) {
                                            jD2 = f((i46 * i43) + i45, byteArray);
                                        } else {
                                            jD2 = jC2 == 4 ? d((i46 * i43) + i45, byteArray) : e((i46 * i43) + i45, byteArray);
                                        }
                                        CopyOfRange.f50559b[i46] = (int) jD2;
                                    }
                                    l = CopyOfRange;
                                    i11 = i15;
                                    arrayList.add(l);
                                    i19 = i10 + 1;
                                    i15 = i11;
                                    arrayList = arrayList;
                                    arrayList3 = arrayList2;
                                    i13 = 1;
                                    break;
                                default:
                                    logger.log(Level.WARNING, "Failed to translate binary plist marker " + dVar);
                                    break;
                            }
                        } else {
                            logger.log(Level.WARNING, "Failed to translate binary plist marker " + iC);
                            arrayList2 = arrayList3;
                            i10 = i19;
                        }
                        arrayList = arrayList;
                        i11 = i15;
                        l = 0;
                        arrayList.add(l);
                        i19 = i10 + 1;
                        i15 = i11;
                        arrayList = arrayList;
                        arrayList3 = arrayList2;
                        i13 = 1;
                    }
                }
                zArr = new boolean[arrayList.size()];
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (zArr[size]) {
                        g(size, arrayList, zArr);
                    }
                }
                aVar = new com.apple.android.music.storeapi.bplist.a(0);
                for (i12 = 0; i12 < arrayList.size(); i12++) {
                    if ((i12 != 0 || !zArr[i12]) && (obj = arrayList.get(i12)) != null && obj != cVar) {
                        if (obj == dVar3) {
                            aVar.a(null);
                        } else {
                            aVar.a(obj);
                        }
                    }
                }
                return aVar;
            }
            logger.log(Level.SEVERE, "offsetTableOffset < 1");
        }
        arrayList = null;
        zArr = new boolean[arrayList.size()];
        while (size >= 0) {
            if (zArr[size]) {
                g(size, arrayList, zArr);
            }
        }
        aVar = new com.apple.android.music.storeapi.bplist.a(0);
        while (i12 < arrayList.size()) {
            if (i12 != 0) {
                if (obj == dVar3) {
                    aVar.a(null);
                } else {
                    aVar.a(obj);
                }
            } else if (obj == dVar3) {
                aVar.a(null);
            } else {
                aVar.a(obj);
            }
        }
        return aVar;
    }

    public static long c(int i10, byte[] bArr) throws IOException {
        if (i10 + 1 <= bArr.length) {
            return ((long) bArr[i10]) & 255;
        }
        throw new EOFException(F9.c.a(i10, "Premature end of file starting at byte index "));
    }

    public static long d(int i10, byte[] bArr) throws IOException {
        if (i10 + 4 > bArr.length) {
            throw new EOFException(F9.c.a(i10, "Premature end of file starting at byte index "));
        }
        return (((long) bArr[i10 + 3]) & 255) | ((((long) bArr[i10]) & 255) << 24) | ((((long) bArr[i10 + 1]) & 255) << 16) | ((((long) bArr[i10 + 2]) & 255) << 8);
    }

    public static long e(int i10, byte[] bArr) throws IOException {
        if (i10 + 8 > bArr.length) {
            throw new EOFException(F9.c.a(i10, "Premature end of file starting at byte index "));
        }
        return (d(i10 + 4, bArr) & 4294967295L) | (d(i10, bArr) << 32);
    }

    public static long f(int i10, byte[] bArr) throws IOException {
        if (i10 + 2 > bArr.length) {
            throw new EOFException(F9.c.a(i10, "Premature end of file starting at byte index "));
        }
        return (((long) bArr[i10 + 1]) & 255) | ((((long) bArr[i10]) & 255) << 8);
    }

    public static Object g(int i10, ArrayList arrayList, boolean[] zArr) {
        Object obj = arrayList.get(i10);
        com.apple.android.music.storeapi.bplist.a.d dVar = com.apple.android.music.storeapi.bplist.a.f50555c;
        if (obj == dVar) {
            arrayList.set(i10, null);
            return null;
        }
        int i11 = 0;
        if (obj instanceof com.apple.android.music.storeapi.bplist.a.C0612a) {
            com.apple.android.music.storeapi.bplist.a.C0612a c0612a = (com.apple.android.music.storeapi.bplist.a.C0612a) obj;
            int length = c0612a.f50557a.length;
            ArrayList arrayList2 = new ArrayList(length);
            arrayList.set(i10, arrayList2);
            while (i11 < length) {
                int i12 = c0612a.f50557a[i11];
                Object objG = g(i12, arrayList, zArr);
                zArr[i12] = true;
                arrayList.set(i12, objG);
                arrayList2.add(objG);
                i11++;
            }
            return arrayList2;
        }
        if (obj instanceof com.apple.android.music.storeapi.bplist.a.e) {
            com.apple.android.music.storeapi.bplist.a.e eVar = (com.apple.android.music.storeapi.bplist.a.e) obj;
            int length2 = eVar.f50560a.length;
            LinkedHashSet linkedHashSet = new LinkedHashSet(length2);
            arrayList.set(i10, linkedHashSet);
            while (i11 < length2) {
                int i13 = eVar.f50560a[i11];
                Object objG2 = g(i13, arrayList, zArr);
                zArr[i13] = true;
                arrayList.set(i13, objG2);
                linkedHashSet.add(objG2);
                i11++;
            }
            return linkedHashSet;
        }
        if (!(obj instanceof com.apple.android.music.storeapi.bplist.a.b)) {
            return obj;
        }
        com.apple.android.music.storeapi.bplist.a.b bVar = (com.apple.android.music.storeapi.bplist.a.b) obj;
        int length3 = bVar.f50558a.length;
        LinkedHashMap linkedHashMap = new LinkedHashMap(length3);
        arrayList.set(i10, linkedHashMap);
        while (i11 < length3) {
            int i14 = bVar.f50558a[i11];
            int i15 = bVar.f50559b[i11];
            Object objG3 = g(i14, arrayList, zArr);
            zArr[i14] = true;
            arrayList.set(i14, objG3);
            Object objG4 = g(i15, arrayList, zArr);
            zArr[i15] = true;
            arrayList.set(i15, objG4);
            if (objG3 == null || objG3 == dVar) {
                f50561a.log(Level.WARNING, "key cannot be null, ignoring dictionary entry: key[" + i14 + "]=" + objG3 + ", value[" + i15 + "]=" + objG4);
            } else {
                linkedHashMap.put(objG3, objG4);
            }
            i11++;
        }
        return linkedHashMap;
    }
}
