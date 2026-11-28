package com.apple.android.music.storeapi.bplist;

import com.google.android.exoplayer2.C16311C;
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
import p000A.C0004e;
import p118F9.C1357c;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.apple.android.music.storeapi.bplist.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15326b {

    /* JADX INFO: renamed from: a */
    public static final Logger f51932a = Logger.getLogger("BPlistParser");

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.bplist.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f51933a;

        static {
            int[] iArr = new int[EnumC15328d.values().length];
            f51933a = iArr;
            try {
                iArr[EnumC15328d.kCFBinaryPlistMarkerNull.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f51933a[EnumC15328d.kCFBinaryPlistMarkerInt.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f51933a[EnumC15328d.kCFBinaryPlistMarkerReal.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f51933a[EnumC15328d.kCFBinaryPlistMarkerDate.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f51933a[EnumC15328d.kCFBinaryPlistMarkerData.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f51933a[EnumC15328d.kCFBinaryPlistMarkerASCIIString.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f51933a[EnumC15328d.kCFBinaryPlistMarkerUnicode16String.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f51933a[EnumC15328d.kCFBinaryPlistMarkerUID.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f51933a[EnumC15328d.kCFBinaryPlistMarkerArray.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f51933a[EnumC15328d.kCFBinaryPlistMarkerSet.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f51933a[EnumC15328d.kCFBinaryPlistMarkerDict.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f51933a[EnumC15328d.kCFBinaryPlistMarkerFalse.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f51933a[EnumC15328d.kCFBinaryPlistMarkerTrue.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f51933a[EnumC15328d.kCFBinaryPlistMarkerFill.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m19188a(byte[] bArr) {
        try {
            return m19191d(0, bArr) == 1651534953 && (m19191d(4, bArr) & (-256)) == 1936994304;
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
    /* JADX INFO: renamed from: b */
    public static C15325a m19189b(byte[] bArr) throws IOException {
        ArrayList arrayList;
        EnumC15328d enumC15328d;
        ArrayList arrayList2;
        int i10;
        int i11;
        EnumC15328d enumC15328d2;
        ?? l;
        Object date;
        ?? CopyOfRange;
        String str;
        long jM19191d;
        long jM19191d2;
        long jM19191d3;
        boolean[] zArr;
        int size;
        C15325a c15325a;
        int i12;
        Object obj;
        byte[] byteArray = bArr;
        if (!m19188a(byteArray)) {
            Inflater inflater = new Inflater(true);
            inflater.setInput(byteArray);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(byteArray.length * 2);
                try {
                    byte[] bArr2 = new byte[C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK];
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
        if (!m19188a(byteArray)) {
            throw new IOException("Cannot parse binary property list.  Data does not start with 'bplist00' magic.");
        }
        m19190c(length - 27, byteArray);
        long jM19190c = m19190c(length - 26, byteArray);
        long jM19190c2 = m19190c(length - 25, byteArray);
        long jM19192e = m19192e(length - 24, byteArray);
        m19192e(length - 16, byteArray);
        long jM19192e2 = m19192e(length - 8, byteArray);
        C15325a.d dVar = C15325a.f51926c;
        C15325a.c cVar = C15325a.f51925b;
        Logger logger = f51932a;
        if (jM19192e < 1) {
            logger.log(Level.SEVERE, "numObjects < 1");
        } else if (jM19192e2 < 9) {
            logger.log(Level.SEVERE, "offsetTableOffset < 9");
        } else if (jM19190c < 1) {
            logger.log(Level.SEVERE, "offsetIntSize < 1");
        } else if (jM19190c2 < 1) {
            logger.log(Level.SEVERE, "objectRefSize < 1");
        } else {
            if (jM19192e2 >= 1) {
                int i13 = 1;
                int i14 = (int) jM19190c;
                int i15 = 2;
                int i16 = (int) ((((long) i14) * jM19192e) + jM19192e2 + 32);
                if (length != i16) {
                    logger.log(Level.SEVERE, C2521r.m4025d(i16, length, "bytes read do not correspond to the expected: ", " got: "));
                } else {
                    int i17 = (int) jM19192e;
                    ArrayList arrayList3 = new ArrayList(i17);
                    for (int i18 = 0; i18 < jM19192e; i18++) {
                        if (jM19190c == 1) {
                            arrayList3.add(Long.valueOf(m19190c((int) (((long) (i18 * i14)) + jM19192e2), byteArray)));
                        } else if (jM19190c == 2) {
                            arrayList3.add(Long.valueOf(m19193f((int) (((long) (i18 * i14)) + jM19192e2), byteArray)));
                        } else if (jM19190c == 4) {
                            arrayList3.add(Long.valueOf(m19191d((int) (((long) (i18 * i14)) + jM19192e2), byteArray)));
                        } else {
                            arrayList3.add(Long.valueOf(m19192e((int) (((long) (i18 * i14)) + jM19192e2), byteArray)));
                        }
                    }
                    arrayList = new ArrayList(i17);
                    int i19 = 0;
                    while (i19 < arrayList3.size()) {
                        int iIntValue = ((Long) arrayList3.get(i19)).intValue();
                        int iM19190c = (int) m19190c(iIntValue, byteArray);
                        int i20 = iM19190c & 240;
                        if (i20 > -1) {
                            EnumC15328d[] enumC15328dArrValues = EnumC15328d.values();
                            int i21 = 0;
                            while (true) {
                                if (i21 < enumC15328dArrValues.length) {
                                    enumC15328d = enumC15328dArrValues[i21];
                                    if (enumC15328d._value != i20) {
                                        i21++;
                                    }
                                } else {
                                    enumC15328d = null;
                                }
                            }
                        } else {
                            enumC15328d = null;
                        }
                        if (enumC15328d != null) {
                            int i22 = iM19190c & 15;
                            long j10 = i22;
                            arrayList2 = arrayList3;
                            int i23 = iIntValue + 1;
                            i10 = i19;
                            char c10 = '\b';
                            if (!enumC15328d._fixedLength && j10 == 15) {
                                int iM19190c2 = (int) m19190c(i23, byteArray);
                                int i24 = iIntValue + 2;
                                if ((iM19190c2 & 240) != EnumC15328d.kCFBinaryPlistMarkerInt._value) {
                                    throw new IOException("variableLengthInt: Illegal marker " + Integer.toBinaryString(iM19190c));
                                }
                                int i25 = i13 << (iM19190c2 & 15);
                                int i26 = i25 + i24;
                                if (i26 > byteArray.length) {
                                    StringBuilder sbM31d = C0004e.m31d("variableLengthInt: Illegal count ", i25, " for marker: ", iM19190c, " of type: ");
                                    sbM31d.append(enumC15328d);
                                    throw new IOException(sbM31d.toString());
                                }
                                i23 = i24;
                                long jM19190c3 = 0;
                                while (i23 < i26) {
                                    jM19190c3 = (jM19190c3 << 8) | m19190c(i23, byteArray);
                                    i23++;
                                }
                                j10 = jM19190c3;
                            }
                            int[] iArr = a.f51933a;
                            switch (iArr[enumC15328d.ordinal()]) {
                                case 1:
                                    arrayList = arrayList;
                                    i11 = i15;
                                    if (iM19190c > -1) {
                                        EnumC15328d[] enumC15328dArrValues2 = EnumC15328d.values();
                                        int i27 = 0;
                                        while (true) {
                                            if (i27 < enumC15328dArrValues2.length) {
                                                enumC15328d2 = enumC15328dArrValues2[i27];
                                                if (enumC15328d2._value != iM19190c) {
                                                    i27++;
                                                }
                                            } else {
                                                enumC15328d2 = null;
                                            }
                                        }
                                    } else {
                                        enumC15328d2 = null;
                                    }
                                    if (enumC15328d2 == null) {
                                        throw new IOException(C1357c.m2282a(iM19190c, "parsePrimitive: illegal primitive "));
                                    }
                                    int i28 = iArr[enumC15328d2.ordinal()];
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
                                                throw new IOException(C1357c.m2282a(iM19190c, "parsePrimitive: illegal primitive "));
                                        }
                                    } else {
                                        l = dVar;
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
                                        throw new IllegalArgumentException(C1357c.m2282a(i29, "parseInt: unsupported byte count:"));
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
                                        l = Double.valueOf(Float.intBitsToFloat((int) m19191d(i23, byteArray)));
                                    } else {
                                        if (i22 != 3) {
                                            throw new IllegalArgumentException(C1357c.m2282a(i22, "parseReal: unsupported byte count:"));
                                        }
                                        l = Double.valueOf(Double.longBitsToDouble(m19192e(i23, byteArray)));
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
                                    double dLongBitsToDouble = Double.longBitsToDouble(m19192e(i23, byteArray));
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
                                    Charset charsetForName = Charset.forName(C16311C.UTF8_NAME);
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
                                    Charset charsetForName2 = Charset.forName(C16311C.UTF8_NAME);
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
                                    date = new C15330f(i34);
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
                                    CopyOfRange = new C15325a.a(i36);
                                    int i37 = (int) jM19190c2;
                                    for (int i38 = 0; i38 < i36; i38++) {
                                        CopyOfRange.f51928a[i38] = (int) (jM19190c2 == 1 ? m19190c((i38 * i37) + i23, byteArray) : jM19190c2 == 2 ? m19193f((i38 * i37) + i23, byteArray) : m19191d((i38 * i37) + i23, byteArray));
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
                                    CopyOfRange = new C15325a.e(i39);
                                    int i40 = (int) jM19190c2;
                                    for (int i41 = 0; i41 < i39; i41++) {
                                        if (jM19190c2 == 1) {
                                            jM19191d = m19190c((i41 * i40) + i23, byteArray);
                                        } else if (jM19190c2 == 2) {
                                            jM19191d = m19193f((i41 * i40) + i23, byteArray);
                                        } else {
                                            jM19191d = jM19190c2 == 4 ? m19191d((i41 * i40) + i23, byteArray) : m19192e((i41 * i40) + i23, byteArray);
                                        }
                                        CopyOfRange.f51931a[i41] = (int) jM19191d;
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
                                    CopyOfRange = new C15325a.b(i42);
                                    int i43 = (int) jM19190c2;
                                    for (int i44 = 0; i44 < i42; i44++) {
                                        if (jM19190c2 == 1) {
                                            jM19191d3 = m19190c((i44 * i43) + i23, byteArray);
                                        } else if (jM19190c2 == 2) {
                                            jM19191d3 = m19193f((i44 * i43) + i23, byteArray);
                                        } else {
                                            jM19191d3 = jM19190c2 == 4 ? m19191d((i44 * i43) + i23, byteArray) : m19192e((i44 * i43) + i23, byteArray);
                                        }
                                        CopyOfRange.f51929a[i44] = (int) jM19191d3;
                                    }
                                    int i45 = (i42 * i43) + i23;
                                    for (int i46 = 0; i46 < i42; i46++) {
                                        if (jM19190c2 == 1) {
                                            jM19191d2 = m19190c((i46 * i43) + i45, byteArray);
                                        } else if (jM19190c2 == 2) {
                                            jM19191d2 = m19193f((i46 * i43) + i45, byteArray);
                                        } else {
                                            jM19191d2 = jM19190c2 == 4 ? m19191d((i46 * i43) + i45, byteArray) : m19192e((i46 * i43) + i45, byteArray);
                                        }
                                        CopyOfRange.f51930b[i46] = (int) jM19191d2;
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
                                    logger.log(Level.WARNING, "Failed to translate binary plist marker " + enumC15328d);
                                    break;
                            }
                        } else {
                            logger.log(Level.WARNING, "Failed to translate binary plist marker " + iM19190c);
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
                        m19194g(size, arrayList, zArr);
                    }
                }
                c15325a = new C15325a(0);
                for (i12 = 0; i12 < arrayList.size(); i12++) {
                    if ((i12 != 0 || !zArr[i12]) && (obj = arrayList.get(i12)) != null && obj != cVar) {
                        if (obj == dVar) {
                            c15325a.m19187a(null);
                        } else {
                            c15325a.m19187a(obj);
                        }
                    }
                }
                return c15325a;
            }
            logger.log(Level.SEVERE, "offsetTableOffset < 1");
        }
        arrayList = null;
        zArr = new boolean[arrayList.size()];
        while (size >= 0) {
            if (zArr[size]) {
                m19194g(size, arrayList, zArr);
            }
        }
        c15325a = new C15325a(0);
        while (i12 < arrayList.size()) {
            if (i12 != 0) {
                if (obj == dVar) {
                    c15325a.m19187a(null);
                } else {
                    c15325a.m19187a(obj);
                }
            } else if (obj == dVar) {
                c15325a.m19187a(null);
            } else {
                c15325a.m19187a(obj);
            }
        }
        return c15325a;
    }

    /* JADX INFO: renamed from: c */
    public static long m19190c(int i10, byte[] bArr) throws IOException {
        if (i10 + 1 <= bArr.length) {
            return ((long) bArr[i10]) & 255;
        }
        throw new EOFException(C1357c.m2282a(i10, "Premature end of file starting at byte index "));
    }

    /* JADX INFO: renamed from: d */
    public static long m19191d(int i10, byte[] bArr) throws IOException {
        if (i10 + 4 > bArr.length) {
            throw new EOFException(C1357c.m2282a(i10, "Premature end of file starting at byte index "));
        }
        return (((long) bArr[i10 + 3]) & 255) | ((((long) bArr[i10]) & 255) << 24) | ((((long) bArr[i10 + 1]) & 255) << 16) | ((((long) bArr[i10 + 2]) & 255) << 8);
    }

    /* JADX INFO: renamed from: e */
    public static long m19192e(int i10, byte[] bArr) throws IOException {
        if (i10 + 8 > bArr.length) {
            throw new EOFException(C1357c.m2282a(i10, "Premature end of file starting at byte index "));
        }
        return (m19191d(i10 + 4, bArr) & 4294967295L) | (m19191d(i10, bArr) << 32);
    }

    /* JADX INFO: renamed from: f */
    public static long m19193f(int i10, byte[] bArr) throws IOException {
        if (i10 + 2 > bArr.length) {
            throw new EOFException(C1357c.m2282a(i10, "Premature end of file starting at byte index "));
        }
        return (((long) bArr[i10 + 1]) & 255) | ((((long) bArr[i10]) & 255) << 8);
    }

    /* JADX INFO: renamed from: g */
    public static Object m19194g(int i10, ArrayList arrayList, boolean[] zArr) {
        Object obj = arrayList.get(i10);
        C15325a.d dVar = C15325a.f51926c;
        if (obj == dVar) {
            arrayList.set(i10, null);
            return null;
        }
        int i11 = 0;
        if (obj instanceof C15325a.a) {
            C15325a.a aVar = (C15325a.a) obj;
            int length = aVar.f51928a.length;
            ArrayList arrayList2 = new ArrayList(length);
            arrayList.set(i10, arrayList2);
            while (i11 < length) {
                int i12 = aVar.f51928a[i11];
                Object objM19194g = m19194g(i12, arrayList, zArr);
                zArr[i12] = true;
                arrayList.set(i12, objM19194g);
                arrayList2.add(objM19194g);
                i11++;
            }
            return arrayList2;
        }
        if (obj instanceof C15325a.e) {
            C15325a.e eVar = (C15325a.e) obj;
            int length2 = eVar.f51931a.length;
            LinkedHashSet linkedHashSet = new LinkedHashSet(length2);
            arrayList.set(i10, linkedHashSet);
            while (i11 < length2) {
                int i13 = eVar.f51931a[i11];
                Object objM19194g2 = m19194g(i13, arrayList, zArr);
                zArr[i13] = true;
                arrayList.set(i13, objM19194g2);
                linkedHashSet.add(objM19194g2);
                i11++;
            }
            return linkedHashSet;
        }
        if (!(obj instanceof C15325a.b)) {
            return obj;
        }
        C15325a.b bVar = (C15325a.b) obj;
        int length3 = bVar.f51929a.length;
        LinkedHashMap linkedHashMap = new LinkedHashMap(length3);
        arrayList.set(i10, linkedHashMap);
        while (i11 < length3) {
            int i14 = bVar.f51929a[i11];
            int i15 = bVar.f51930b[i11];
            Object objM19194g3 = m19194g(i14, arrayList, zArr);
            zArr[i14] = true;
            arrayList.set(i14, objM19194g3);
            Object objM19194g4 = m19194g(i15, arrayList, zArr);
            zArr[i15] = true;
            arrayList.set(i15, objM19194g4);
            if (objM19194g3 == null || objM19194g3 == dVar) {
                f51932a.log(Level.WARNING, "key cannot be null, ignoring dictionary entry: key[" + i14 + "]=" + objM19194g3 + ", value[" + i15 + "]=" + objM19194g4);
            } else {
                linkedHashMap.put(objM19194g3, objM19194g4);
            }
            i11++;
        }
        return linkedHashMap;
    }
}
