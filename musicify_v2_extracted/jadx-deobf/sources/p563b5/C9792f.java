package p563b5;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import p133G3.C1491f;
import p195J3.C2446B;

/* JADX INFO: renamed from: b5.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9792f {

    /* JADX INFO: renamed from: a */
    public static final byte[] f35634a = {112, 114, 111, 0};

    /* JADX INFO: renamed from: b */
    public static final byte[] f35635b = {112, 114, 109, 0};

    /* JADX INFO: renamed from: a */
    public static byte[] m14096a(C9788b[] c9788bArr, byte[] bArr) throws IOException {
        int i10 = 0;
        int length = 0;
        for (C9788b c9788b : c9788bArr) {
            length += ((((c9788b.f35629g * 2) + 7) & (-8)) / 8) + (c9788b.f35627e * 2) + m14097b(bArr, c9788b.f35623a, c9788b.f35624b).getBytes(StandardCharsets.UTF_8).length + 16 + c9788b.f35628f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, C9793g.f35638c)) {
            int length2 = c9788bArr.length;
            while (i10 < length2) {
                C9788b c9788b2 = c9788bArr[i10];
                m14106k(byteArrayOutputStream, c9788b2, m14097b(bArr, c9788b2.f35623a, c9788b2.f35624b));
                m14105j(byteArrayOutputStream, c9788b2);
                i10++;
            }
        } else {
            for (C9788b c9788b3 : c9788bArr) {
                m14106k(byteArrayOutputStream, c9788b3, m14097b(bArr, c9788b3.f35623a, c9788b3.f35624b));
            }
            int length3 = c9788bArr.length;
            while (i10 < length3) {
                m14105j(byteArrayOutputStream, c9788bArr[i10]);
                i10++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    /* JADX INFO: renamed from: b */
    public static String m14097b(byte[] bArr, String str, String str2) {
        byte[] bArr2 = C9793g.f35640e;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = C9793g.f35639d;
        Object obj = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return C2446B.m3847a(C1491f.m2562c(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: c */
    public static int[] m14098c(ByteArrayInputStream byteArrayInputStream, int i10) throws IOException {
        int[] iArr = new int[i10];
        int iM14092d = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iM14092d += (int) C9789c.m14092d(2, byteArrayInputStream);
            iArr[i11] = iM14092d;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: d */
    public static C9788b[] m14099d(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, C9788b[] c9788bArr) throws IOException {
        byte[] bArr3 = C9793g.f35641f;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, C9793g.f35642g)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int iM14092d = (int) C9789c.m14092d(2, fileInputStream);
            byte[] bArrM14091c = C9789c.m14091c(fileInputStream, (int) C9789c.m14092d(4, fileInputStream), (int) C9789c.m14092d(4, fileInputStream));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM14091c);
            try {
                C9788b[] c9788bArrM14101f = m14101f(byteArrayInputStream, bArr2, iM14092d, c9788bArr);
                byteArrayInputStream.close();
                return c9788bArrM14101f;
            } catch (Throwable th2) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        if (Arrays.equals(C9793g.f35636a, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int iM14092d2 = (int) C9789c.m14092d(1, fileInputStream);
        byte[] bArrM14091c2 = C9789c.m14091c(fileInputStream, (int) C9789c.m14092d(4, fileInputStream), (int) C9789c.m14092d(4, fileInputStream));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrM14091c2);
        try {
            C9788b[] c9788bArrM14100e = m14100e(byteArrayInputStream2, iM14092d2, c9788bArr);
            byteArrayInputStream2.close();
            return c9788bArrM14100e;
        } catch (Throwable th4) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    /* JADX INFO: renamed from: e */
    public static C9788b[] m14100e(ByteArrayInputStream byteArrayInputStream, int i10, C9788b[] c9788bArr) throws IOException {
        if (byteArrayInputStream.available() == 0) {
            return new C9788b[0];
        }
        if (i10 != c9788bArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i10];
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int iM14092d = (int) C9789c.m14092d(2, byteArrayInputStream);
            iArr[i11] = (int) C9789c.m14092d(2, byteArrayInputStream);
            strArr[i11] = new String(C9789c.m14090b(iM14092d, byteArrayInputStream), StandardCharsets.UTF_8);
        }
        for (int i12 = 0; i12 < i10; i12++) {
            C9788b c9788b = c9788bArr[i12];
            if (!c9788b.f35624b.equals(strArr[i12])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i13 = iArr[i12];
            c9788b.f35627e = i13;
            c9788b.f35630h = m14098c(byteArrayInputStream, i13);
        }
        return c9788bArr;
    }

    /* JADX INFO: renamed from: f */
    public static C9788b[] m14101f(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i10, C9788b[] c9788bArr) throws IOException {
        if (byteArrayInputStream.available() == 0) {
            return new C9788b[0];
        }
        if (i10 != c9788bArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i11 = 0; i11 < i10; i11++) {
            C9789c.m14092d(2, byteArrayInputStream);
            String str = new String(C9789c.m14090b((int) C9789c.m14092d(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8);
            long jM14092d = C9789c.m14092d(4, byteArrayInputStream);
            int iM14092d = (int) C9789c.m14092d(2, byteArrayInputStream);
            C9788b c9788b = null;
            if (c9788bArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i12 = 0; i12 < c9788bArr.length; i12++) {
                    if (c9788bArr[i12].f35624b.equals(strSubstring)) {
                        c9788b = c9788bArr[i12];
                        break;
                    }
                }
            }
            if (c9788b == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            c9788b.f35626d = jM14092d;
            int[] iArrM14098c = m14098c(byteArrayInputStream, iM14092d);
            if (Arrays.equals(bArr, C9793g.f35640e)) {
                c9788b.f35627e = iM14092d;
                c9788b.f35630h = iArrM14098c;
            }
        }
        return c9788bArr;
    }

    /* JADX INFO: renamed from: g */
    public static C9788b[] m14102g(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, C9793g.f35637b)) {
            throw new IllegalStateException("Unsupported version");
        }
        int iM14092d = (int) C9789c.m14092d(1, fileInputStream);
        byte[] bArrM14091c = C9789c.m14091c(fileInputStream, (int) C9789c.m14092d(4, fileInputStream), (int) C9789c.m14092d(4, fileInputStream));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM14091c);
        try {
            C9788b[] c9788bArrM14103h = m14103h(byteArrayInputStream, str, iM14092d);
            byteArrayInputStream.close();
            return c9788bArrM14103h;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h */
    public static C9788b[] m14103h(ByteArrayInputStream byteArrayInputStream, String str, int i10) throws IOException {
        TreeMap<Integer, Integer> treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new C9788b[0];
        }
        C9788b[] c9788bArr = new C9788b[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int iM14092d = (int) C9789c.m14092d(2, byteArrayInputStream);
            int iM14092d2 = (int) C9789c.m14092d(2, byteArrayInputStream);
            c9788bArr[i11] = new C9788b(str, new String(C9789c.m14090b(iM14092d, byteArrayInputStream), StandardCharsets.UTF_8), C9789c.m14092d(4, byteArrayInputStream), iM14092d2, (int) C9789c.m14092d(4, byteArrayInputStream), (int) C9789c.m14092d(4, byteArrayInputStream), new int[iM14092d2], new TreeMap());
        }
        for (int i12 = 0; i12 < i10; i12++) {
            C9788b c9788b = c9788bArr[i12];
            int iAvailable = byteArrayInputStream.available() - c9788b.f35628f;
            int iM14092d3 = 0;
            while (true) {
                int iAvailable2 = byteArrayInputStream.available();
                treeMap = c9788b.f35631i;
                if (iAvailable2 <= iAvailable) {
                    break;
                }
                iM14092d3 += (int) C9789c.m14092d(2, byteArrayInputStream);
                treeMap.put(Integer.valueOf(iM14092d3), 1);
                for (int iM14092d4 = (int) C9789c.m14092d(2, byteArrayInputStream); iM14092d4 > 0; iM14092d4--) {
                    C9789c.m14092d(2, byteArrayInputStream);
                    int iM14092d5 = (int) C9789c.m14092d(1, byteArrayInputStream);
                    if (iM14092d5 != 6 && iM14092d5 != 7) {
                        while (iM14092d5 > 0) {
                            C9789c.m14092d(1, byteArrayInputStream);
                            for (int iM14092d6 = (int) C9789c.m14092d(1, byteArrayInputStream); iM14092d6 > 0; iM14092d6--) {
                                C9789c.m14092d(2, byteArrayInputStream);
                            }
                            iM14092d5--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() != iAvailable) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            c9788b.f35630h = m14098c(byteArrayInputStream, c9788b.f35627e);
            int i13 = c9788b.f35629g;
            BitSet bitSetValueOf = BitSet.valueOf(C9789c.m14090b((((i13 * 2) + 7) & (-8)) / 8, byteArrayInputStream));
            for (int i14 = 0; i14 < i13; i14++) {
                int i15 = bitSetValueOf.get(i14) ? 2 : 0;
                if (bitSetValueOf.get(i14 + i13)) {
                    i15 |= 4;
                }
                if (i15 != 0) {
                    Integer num = treeMap.get(Integer.valueOf(i14));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i14), Integer.valueOf(i15 | num.intValue()));
                }
            }
        }
        return c9788bArr;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m14104i(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, C9788b[] c9788bArr) throws IOException {
        ArrayList arrayList;
        int length;
        byte[] bArr2 = C9793g.f35636a;
        int i10 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = C9793g.f35637b;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrM14096a = m14096a(c9788bArr, bArr3);
                C9789c.m14093e(byteArrayOutputStream, c9788bArr.length, 1);
                C9789c.m14093e(byteArrayOutputStream, bArrM14096a.length, 4);
                byte[] bArrM14089a = C9789c.m14089a(bArrM14096a);
                C9789c.m14093e(byteArrayOutputStream, bArrM14089a.length, 4);
                byteArrayOutputStream.write(bArrM14089a);
                return true;
            }
            byte[] bArr4 = C9793g.f35639d;
            if (Arrays.equals(bArr, bArr4)) {
                C9789c.m14093e(byteArrayOutputStream, c9788bArr.length, 1);
                for (C9788b c9788b : c9788bArr) {
                    int size = c9788b.f35631i.size() * 4;
                    String strM14097b = m14097b(bArr4, c9788b.f35623a, c9788b.f35624b);
                    Charset charset = StandardCharsets.UTF_8;
                    C9789c.m14094f(byteArrayOutputStream, strM14097b.getBytes(charset).length);
                    C9789c.m14094f(byteArrayOutputStream, c9788b.f35630h.length);
                    C9789c.m14093e(byteArrayOutputStream, size, 4);
                    C9789c.m14093e(byteArrayOutputStream, c9788b.f35625c, 4);
                    byteArrayOutputStream.write(strM14097b.getBytes(charset));
                    Iterator<Integer> it = c9788b.f35631i.keySet().iterator();
                    while (it.hasNext()) {
                        C9789c.m14094f(byteArrayOutputStream, it.next().intValue());
                        C9789c.m14094f(byteArrayOutputStream, 0);
                    }
                    for (int i11 : c9788b.f35630h) {
                        C9789c.m14094f(byteArrayOutputStream, i11);
                    }
                }
                return true;
            }
            byte[] bArr5 = C9793g.f35638c;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrM14096a2 = m14096a(c9788bArr, bArr5);
                C9789c.m14093e(byteArrayOutputStream, c9788bArr.length, 1);
                C9789c.m14093e(byteArrayOutputStream, bArrM14096a2.length, 4);
                byte[] bArrM14089a2 = C9789c.m14089a(bArrM14096a2);
                C9789c.m14093e(byteArrayOutputStream, bArrM14089a2.length, 4);
                byteArrayOutputStream.write(bArrM14089a2);
                return true;
            }
            byte[] bArr6 = C9793g.f35640e;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            C9789c.m14094f(byteArrayOutputStream, c9788bArr.length);
            for (C9788b c9788b2 : c9788bArr) {
                String strM14097b2 = m14097b(bArr6, c9788b2.f35623a, c9788b2.f35624b);
                Charset charset2 = StandardCharsets.UTF_8;
                C9789c.m14094f(byteArrayOutputStream, strM14097b2.getBytes(charset2).length);
                TreeMap<Integer, Integer> treeMap = c9788b2.f35631i;
                C9789c.m14094f(byteArrayOutputStream, treeMap.size());
                C9789c.m14094f(byteArrayOutputStream, c9788b2.f35630h.length);
                C9789c.m14093e(byteArrayOutputStream, c9788b2.f35625c, 4);
                byteArrayOutputStream.write(strM14097b2.getBytes(charset2));
                Iterator<Integer> it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    C9789c.m14094f(byteArrayOutputStream, it2.next().intValue());
                }
                for (int i12 : c9788b2.f35630h) {
                    C9789c.m14094f(byteArrayOutputStream, i12);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            C9789c.m14094f(byteArrayOutputStream2, c9788bArr.length);
            int i13 = 2;
            int i14 = 2;
            for (C9788b c9788b3 : c9788bArr) {
                C9789c.m14093e(byteArrayOutputStream2, c9788b3.f35625c, 4);
                C9789c.m14093e(byteArrayOutputStream2, c9788b3.f35626d, 4);
                C9789c.m14093e(byteArrayOutputStream2, c9788b3.f35629g, 4);
                String strM14097b3 = m14097b(bArr2, c9788b3.f35623a, c9788b3.f35624b);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strM14097b3.getBytes(charset3).length;
                C9789c.m14094f(byteArrayOutputStream2, length2);
                i14 = i14 + 14 + length2;
                byteArrayOutputStream2.write(strM14097b3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i14 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i14 + ", does not match actual size " + byteArray.length);
            }
            C9794h c9794h = new C9794h(EnumC9790d.DEX_FILES, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(c9794h);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i15 = 0;
            for (int i16 = 0; i16 < c9788bArr.length; i16++) {
                try {
                    C9788b c9788b4 = c9788bArr[i16];
                    C9789c.m14094f(byteArrayOutputStream3, i16);
                    C9789c.m14094f(byteArrayOutputStream3, c9788b4.f35627e);
                    i15 = i15 + 4 + (c9788b4.f35627e * i13);
                    int[] iArr = c9788b4.f35630h;
                    int length3 = iArr.length;
                    int i17 = 0;
                    int i18 = 0;
                    while (i17 < length3) {
                        int i19 = iArr[i17];
                        C9789c.m14094f(byteArrayOutputStream3, i19 - i18);
                        i17++;
                        i13 = i13;
                        i18 = i19;
                    }
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i15 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i15 + ", does not match actual size " + byteArray2.length);
            }
            C9794h c9794h2 = new C9794h(EnumC9790d.CLASSES, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(c9794h2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i20 = 0;
            int i21 = 0;
            while (i20 < c9788bArr.length) {
                try {
                    C9788b c9788b5 = c9788bArr[i20];
                    Iterator<Map.Entry<Integer, Integer>> it3 = c9788b5.f35631i.entrySet().iterator();
                    int iIntValue = i10;
                    while (it3.hasNext()) {
                        iIntValue |= it3.next().getValue().intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        m14107l(byteArrayOutputStream5, iIntValue, c9788b5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            m14108m(byteArrayOutputStream6, c9788b5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            C9789c.m14094f(byteArrayOutputStream4, i20);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i22 = i21 + 6;
                            ArrayList arrayList4 = arrayList3;
                            C9789c.m14093e(byteArrayOutputStream4, length4, 4);
                            C9789c.m14094f(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i21 = i22 + length4;
                            i20++;
                            arrayList3 = arrayList4;
                            i10 = 0;
                        } catch (Throwable th4) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th4;
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                                throw th4;
                            }
                        }
                    } catch (Throwable th6) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th6;
                        } catch (Throwable th7) {
                            th6.addSuppressed(th7);
                            throw th6;
                        }
                    }
                } catch (Throwable th8) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th8;
                    } catch (Throwable th9) {
                        th8.addSuppressed(th9);
                        throw th8;
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i21 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i21 + ", does not match actual size " + byteArray5.length);
            }
            C9794h c9794h3 = new C9794h(EnumC9790d.METHODS, byteArray5, true);
            byteArrayOutputStream4.close();
            arrayList2.add(c9794h3);
            long j10 = 4;
            long size2 = j10 + j10 + 4 + ((long) (arrayList2.size() * 16));
            C9789c.m14093e(byteArrayOutputStream, arrayList2.size(), 4);
            int i23 = 0;
            while (i23 < arrayList2.size()) {
                C9794h c9794h4 = (C9794h) arrayList2.get(i23);
                C9789c.m14093e(byteArrayOutputStream, c9794h4.f35643a.m14095a(), 4);
                C9789c.m14093e(byteArrayOutputStream, size2, 4);
                byte[] bArr7 = c9794h4.f35644b;
                if (c9794h4.f35645c) {
                    long length5 = bArr7.length;
                    byte[] bArrM14089a3 = C9789c.m14089a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrM14089a3);
                    C9789c.m14093e(byteArrayOutputStream, bArrM14089a3.length, 4);
                    C9789c.m14093e(byteArrayOutputStream, length5, 4);
                    length = bArrM14089a3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    C9789c.m14093e(byteArrayOutputStream, bArr7.length, 4);
                    C9789c.m14093e(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i23++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i24 = 0; i24 < arrayList6.size(); i24++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i24));
            }
            return true;
        } catch (Throwable th10) {
            try {
                byteArrayOutputStream2.close();
                throw th10;
            } catch (Throwable th11) {
                th10.addSuppressed(th11);
                throw th10;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m14105j(ByteArrayOutputStream byteArrayOutputStream, C9788b c9788b) throws IOException {
        m14108m(byteArrayOutputStream, c9788b);
        int[] iArr = c9788b.f35630h;
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = iArr[i10];
            C9789c.m14094f(byteArrayOutputStream, i12 - i11);
            i10++;
            i11 = i12;
        }
        int i13 = c9788b.f35629g;
        byte[] bArr = new byte[(((i13 * 2) + 7) & (-8)) / 8];
        for (Map.Entry<Integer, Integer> entry : c9788b.f35631i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            if ((iIntValue2 & 2) != 0) {
                int i14 = iIntValue / 8;
                bArr[i14] = (byte) (bArr[i14] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i15 = iIntValue + i13;
                int i16 = i15 / 8;
                bArr[i16] = (byte) ((1 << (i15 % 8)) | bArr[i16]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX INFO: renamed from: k */
    public static void m14106k(ByteArrayOutputStream byteArrayOutputStream, C9788b c9788b, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        C9789c.m14094f(byteArrayOutputStream, str.getBytes(charset).length);
        C9789c.m14094f(byteArrayOutputStream, c9788b.f35627e);
        C9789c.m14093e(byteArrayOutputStream, c9788b.f35628f, 4);
        C9789c.m14093e(byteArrayOutputStream, c9788b.f35625c, 4);
        C9789c.m14093e(byteArrayOutputStream, c9788b.f35629g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    /* JADX INFO: renamed from: l */
    public static void m14107l(ByteArrayOutputStream byteArrayOutputStream, int i10, C9788b c9788b) throws IOException {
        int iBitCount = Integer.bitCount(i10 & (-2));
        int i11 = c9788b.f35629g;
        byte[] bArr = new byte[(((iBitCount * i11) + 7) & (-8)) / 8];
        for (Map.Entry<Integer, Integer> entry : c9788b.f35631i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            int i12 = 0;
            for (int i13 = 1; i13 <= 4; i13 <<= 1) {
                if (i13 != 1 && (i13 & i10) != 0) {
                    if ((i13 & iIntValue2) == i13) {
                        int i14 = (i12 * i11) + iIntValue;
                        int i15 = i14 / 8;
                        bArr[i15] = (byte) ((1 << (i14 % 8)) | bArr[i15]);
                    }
                    i12++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX INFO: renamed from: m */
    public static void m14108m(ByteArrayOutputStream byteArrayOutputStream, C9788b c9788b) throws IOException {
        int i10 = 0;
        for (Map.Entry<Integer, Integer> entry : c9788b.f35631i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            if ((entry.getValue().intValue() & 1) != 0) {
                C9789c.m14094f(byteArrayOutputStream, iIntValue - i10);
                C9789c.m14094f(byteArrayOutputStream, 0);
                i10 = iIntValue;
            }
        }
    }
}
