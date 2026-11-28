package com.apple.android.music.storeapi.bplist;

import com.google.android.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Date;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f50563a = Logger.getLogger(c.class.getSimpleName());

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50564a;

        static {
            int[] iArr = new int[d.values().length];
            f50564a = iArr;
            try {
                iArr[d.kCFBinaryPlistMarkerNull.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f50564a[d.kCFBinaryPlistMarkerTrue.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f50564a[d.kCFBinaryPlistMarkerFalse.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f50564a[d.kCFBinaryPlistMarkerFill.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f50564a[d.kCFBinaryPlistMarkerInt.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f50564a[d.kCFBinaryPlistMarkerReal.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f50564a[d.kCFBinaryPlistMarkerDate.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f50564a[d.kCFBinaryPlistMarkerData.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f50564a[d.kCFBinaryPlistMarkerASCIIString.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f50564a[d.kCFBinaryPlistMarkerUnicode16String.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f50564a[d.kCFBinaryPlistMarkerUID.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f50564a[d.kCFBinaryPlistMarkerArray.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f50564a[d.kCFBinaryPlistMarkerSet.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f50564a[d.kCFBinaryPlistMarkerDict.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50565a;
    }

    public static void a(Object obj, ArrayList arrayList, IdentityHashMap identityHashMap, b bVar) {
        if (identityHashMap.containsKey(obj)) {
            return;
        }
        int i10 = 0;
        if (obj instanceof List) {
            List list = (List) obj;
            int size = list.size();
            com.apple.android.music.storeapi.bplist.a.C0612a c0612a = new com.apple.android.music.storeapi.bplist.a.C0612a(size);
            arrayList.add(c0612a);
            identityHashMap.put(obj, Integer.valueOf(bVar.f50565a));
            bVar.f50565a++;
            while (i10 < size) {
                Object obj2 = list.get(i10);
                Integer num = (Integer) identityHashMap.get(obj2);
                if (num != null) {
                    c0612a.f50557a[i10] = num.intValue();
                } else {
                    c0612a.f50557a[i10] = bVar.f50565a;
                    a(obj2, arrayList, identityHashMap, bVar);
                }
                i10++;
            }
            return;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            int size2 = set.size();
            com.apple.android.music.storeapi.bplist.a.e eVar = new com.apple.android.music.storeapi.bplist.a.e(size2);
            arrayList.add(eVar);
            identityHashMap.put(obj, Integer.valueOf(bVar.f50565a));
            bVar.f50565a++;
            Object[] array = set.toArray();
            while (i10 < size2) {
                Object obj3 = array[i10];
                Integer num2 = (Integer) identityHashMap.get(obj3);
                if (num2 != null) {
                    eVar.f50560a[i10] = num2.intValue();
                } else {
                    eVar.f50560a[i10] = bVar.f50565a;
                    a(obj3, arrayList, identityHashMap, bVar);
                }
                i10++;
            }
            return;
        }
        if (!(obj instanceof Map)) {
            arrayList.add(obj);
            identityHashMap.put(obj, Integer.valueOf(bVar.f50565a));
            bVar.f50565a++;
            return;
        }
        Map map = (Map) obj;
        int size3 = map.size();
        com.apple.android.music.storeapi.bplist.a.b bVar2 = new com.apple.android.music.storeapi.bplist.a.b(size3);
        arrayList.add(bVar2);
        identityHashMap.put(obj, Integer.valueOf(bVar.f50565a));
        bVar.f50565a++;
        Object[] array2 = map.entrySet().toArray();
        while (i10 < size3) {
            Map.Entry entry = (Map.Entry) array2[i10];
            Object key = entry.getKey();
            Integer num3 = (Integer) identityHashMap.get(key);
            if (num3 != null) {
                bVar2.f50558a[i10] = num3.intValue();
            } else {
                bVar2.f50558a[i10] = bVar.f50565a;
                a(key, arrayList, identityHashMap, bVar);
            }
            Object value = entry.getValue();
            Integer num4 = (Integer) identityHashMap.get(value);
            if (num4 != null) {
                bVar2.f50559b[i10] = num4.intValue();
            } else {
                bVar2.f50559b[i10] = bVar.f50565a;
                a(value, arrayList, identityHashMap, bVar);
            }
            i10++;
        }
    }

    public static void b(ByteArrayOutputStream byteArrayOutputStream, long j10, d dVar) {
        if (j10 > 4294967295L) {
            byteArrayOutputStream.write((byte) i(dVar, 15));
            byteArrayOutputStream.write((byte) i(d.kCFBinaryPlistMarkerInt, 3));
            byteArrayOutputStream.write((byte) ((j10 >>> 56) & 255));
            byteArrayOutputStream.write((byte) ((j10 >>> 48) & 255));
            byteArrayOutputStream.write((byte) ((j10 >>> 40) & 255));
            byteArrayOutputStream.write((byte) ((j10 >>> 32) & 255));
            byteArrayOutputStream.write((byte) ((j10 >>> 24) & 255));
            byteArrayOutputStream.write((byte) ((j10 >>> 16) & 255));
            byteArrayOutputStream.write((byte) ((j10 >>> 8) & 255));
            byteArrayOutputStream.write((byte) (j10 & 255));
            return;
        }
        if (j10 > 65535) {
            byteArrayOutputStream.write((byte) i(dVar, 15));
            byteArrayOutputStream.write((byte) i(d.kCFBinaryPlistMarkerInt, 2));
            byteArrayOutputStream.write((byte) ((j10 >>> 24) & 255));
            byteArrayOutputStream.write((byte) ((j10 >>> 16) & 255));
            byteArrayOutputStream.write((byte) ((j10 >>> 8) & 255));
            byteArrayOutputStream.write((byte) (j10 & 255));
            return;
        }
        if (j10 > 255) {
            byteArrayOutputStream.write((byte) i(dVar, 15));
            byteArrayOutputStream.write((byte) i(d.kCFBinaryPlistMarkerInt, 1));
            byteArrayOutputStream.write((byte) ((j10 >>> 8) & 255));
            byteArrayOutputStream.write((byte) (j10 & 255));
            return;
        }
        if (j10 < 15) {
            byteArrayOutputStream.write((byte) i(dVar, (byte) (j10 & 15)));
            return;
        }
        byteArrayOutputStream.write((byte) i(dVar, 15));
        byteArrayOutputStream.write((byte) i(d.kCFBinaryPlistMarkerInt, 0));
        byteArrayOutputStream.write((byte) (j10 & 255));
    }

    public static void c(ByteArrayOutputStream byteArrayOutputStream, d dVar, Object obj, int i10) throws IOException {
        int i11;
        int i12 = 0;
        switch (a.f50564a[dVar.ordinal()]) {
            case 1:
                byteArrayOutputStream.write((byte) d.kCFBinaryPlistMarkerNull._value);
                return;
            case 2:
            case 3:
                byteArrayOutputStream.write((byte) (((Boolean) obj).booleanValue() ? d.kCFBinaryPlistMarkerTrue : d.kCFBinaryPlistMarkerFalse)._value);
                return;
            case 4:
                byteArrayOutputStream.write((byte) d.kCFBinaryPlistMarkerFill._value);
                return;
            case 5:
                long jLongValue = ((Number) obj).longValue();
                if (jLongValue < 0) {
                    byteArrayOutputStream.write((byte) i(d.kCFBinaryPlistMarkerInt, 3));
                    byteArrayOutputStream.write((byte) ((jLongValue >>> 56) & 255));
                    byteArrayOutputStream.write((byte) ((jLongValue >>> 48) & 255));
                    byteArrayOutputStream.write((byte) ((jLongValue >>> 40) & 255));
                    byteArrayOutputStream.write((byte) ((jLongValue >>> 32) & 255));
                    byteArrayOutputStream.write((byte) ((jLongValue >>> 24) & 255));
                    byteArrayOutputStream.write((byte) ((jLongValue >>> 16) & 255));
                    byteArrayOutputStream.write((byte) ((jLongValue >>> 8) & 255));
                    byteArrayOutputStream.write((byte) (jLongValue & 255));
                    return;
                }
                if (jLongValue <= 255) {
                    byteArrayOutputStream.write((byte) i(d.kCFBinaryPlistMarkerInt, 0));
                    byteArrayOutputStream.write((byte) (jLongValue & 255));
                    return;
                }
                if (jLongValue <= 65535) {
                    byteArrayOutputStream.write((byte) i(d.kCFBinaryPlistMarkerInt, 1));
                    byteArrayOutputStream.write((byte) ((jLongValue >>> 8) & 255));
                    byteArrayOutputStream.write((byte) (jLongValue & 255));
                    return;
                }
                if (jLongValue <= 4294967295L) {
                    byteArrayOutputStream.write((byte) i(d.kCFBinaryPlistMarkerInt, 2));
                    byteArrayOutputStream.write((byte) ((jLongValue >>> 24) & 255));
                    byteArrayOutputStream.write((byte) ((jLongValue >>> 16) & 255));
                    byteArrayOutputStream.write((byte) ((jLongValue >>> 8) & 255));
                    byteArrayOutputStream.write((byte) (jLongValue & 255));
                    return;
                }
                byteArrayOutputStream.write((byte) i(d.kCFBinaryPlistMarkerInt, 3));
                byteArrayOutputStream.write((byte) ((jLongValue >>> 56) & 255));
                byteArrayOutputStream.write((byte) ((jLongValue >>> 48) & 255));
                byteArrayOutputStream.write((byte) ((jLongValue >>> 40) & 255));
                byteArrayOutputStream.write((byte) ((jLongValue >>> 32) & 255));
                byteArrayOutputStream.write((byte) ((jLongValue >>> 24) & 255));
                byteArrayOutputStream.write((byte) ((jLongValue >>> 16) & 255));
                byteArrayOutputStream.write((byte) ((jLongValue >>> 8) & 255));
                byteArrayOutputStream.write((byte) (jLongValue & 255));
                return;
            case 6:
                double dDoubleValue = ((Number) obj).doubleValue();
                byteArrayOutputStream.write((byte) i(d.kCFBinaryPlistMarkerReal, 3));
                long jDoubleToLongBits = Double.doubleToLongBits(dDoubleValue);
                byteArrayOutputStream.write((byte) ((jDoubleToLongBits >>> 56) & 255));
                byteArrayOutputStream.write((byte) ((jDoubleToLongBits >>> 48) & 255));
                byteArrayOutputStream.write((byte) ((jDoubleToLongBits >>> 40) & 255));
                byteArrayOutputStream.write((byte) ((jDoubleToLongBits >>> 32) & 255));
                byteArrayOutputStream.write((byte) ((jDoubleToLongBits >>> 24) & 255));
                byteArrayOutputStream.write((byte) ((jDoubleToLongBits >>> 16) & 255));
                byteArrayOutputStream.write((byte) ((jDoubleToLongBits >>> 8) & 255));
                byteArrayOutputStream.write((byte) (jDoubleToLongBits & 255));
                return;
            case 7:
                double time = (((Date) obj).getTime() / 1000.0d) - 9.783072E8d;
                byteArrayOutputStream.write((byte) i(d.kCFBinaryPlistMarkerDate, 3));
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(time);
                byteArrayOutputStream.write((byte) ((jDoubleToRawLongBits >>> 56) & 255));
                byteArrayOutputStream.write((byte) ((jDoubleToRawLongBits >>> 48) & 255));
                byteArrayOutputStream.write((byte) ((jDoubleToRawLongBits >>> 40) & 255));
                byteArrayOutputStream.write((byte) ((jDoubleToRawLongBits >>> 32) & 255));
                byteArrayOutputStream.write((byte) ((jDoubleToRawLongBits >>> 24) & 255));
                byteArrayOutputStream.write((byte) ((jDoubleToRawLongBits >>> 16) & 255));
                byteArrayOutputStream.write((byte) ((jDoubleToRawLongBits >>> 8) & 255));
                byteArrayOutputStream.write((byte) (jDoubleToRawLongBits & 255));
                return;
            case 8:
                byte[] bArr = (byte[]) obj;
                b(byteArrayOutputStream, bArr.length, d.kCFBinaryPlistMarkerData);
                byteArrayOutputStream.write(bArr);
                return;
            case 9:
                String str = (String) obj;
                b(byteArrayOutputStream, str.length(), d.kCFBinaryPlistMarkerASCIIString);
                byteArrayOutputStream.write(str.getBytes(C.UTF8_NAME));
                return;
            case 10:
                String str2 = (String) obj;
                Charset charsetForName = Charset.forName(C.UTF8_NAME);
                if (Charset.isSupported("UTF-16BE")) {
                    charsetForName = Charset.forName("UTF-16BE");
                }
                byte[] bytes = str2.getBytes(charsetForName);
                b(byteArrayOutputStream, str2.length(), d.kCFBinaryPlistMarkerUnicode16String);
                byteArrayOutputStream.write(bytes);
                return;
            case 11:
                f fVar = (f) obj;
                if (fVar == null || (i11 = fVar.f50568a) < 0) {
                    throw new IllegalArgumentException("UID should be non-null and positive");
                }
                if (i11 <= 255) {
                    byteArrayOutputStream.write((byte) i(d.kCFBinaryPlistMarkerUID, 0));
                    byteArrayOutputStream.write((byte) i11);
                    return;
                } else if (i11 <= 65535) {
                    byteArrayOutputStream.write((byte) i(d.kCFBinaryPlistMarkerUID, 1));
                    byteArrayOutputStream.write((byte) ((i11 >>> 8) & 255));
                    byteArrayOutputStream.write((byte) (i11 & 255));
                    return;
                } else {
                    byteArrayOutputStream.write((byte) i(d.kCFBinaryPlistMarkerUID, 3));
                    byteArrayOutputStream.write((byte) ((i11 >>> 24) & 255));
                    byteArrayOutputStream.write((byte) ((i11 >>> 16) & 255));
                    byteArrayOutputStream.write((byte) ((i11 >>> 8) & 255));
                    byteArrayOutputStream.write((byte) (i11 & 255));
                    return;
                }
            case 12:
                com.apple.android.music.storeapi.bplist.a.C0612a c0612a = (com.apple.android.music.storeapi.bplist.a.C0612a) obj;
                int length = c0612a.f50557a.length;
                b(byteArrayOutputStream, length, d.kCFBinaryPlistMarkerArray);
                while (i12 < length) {
                    d(byteArrayOutputStream, c0612a.f50557a[i12], i10);
                    i12++;
                }
                return;
            case 13:
                com.apple.android.music.storeapi.bplist.a.e eVar = (com.apple.android.music.storeapi.bplist.a.e) obj;
                int length2 = eVar.f50560a.length;
                b(byteArrayOutputStream, length2, d.kCFBinaryPlistMarkerSet);
                while (i12 < length2) {
                    d(byteArrayOutputStream, eVar.f50560a[i12], i10);
                    i12++;
                }
                return;
            case 14:
                com.apple.android.music.storeapi.bplist.a.b bVar = (com.apple.android.music.storeapi.bplist.a.b) obj;
                int length3 = bVar.f50558a.length;
                b(byteArrayOutputStream, length3, d.kCFBinaryPlistMarkerDict);
                for (int i13 = 0; i13 < length3; i13++) {
                    d(byteArrayOutputStream, bVar.f50558a[i13], i10);
                }
                while (i12 < length3) {
                    d(byteArrayOutputStream, bVar.f50559b[i12], i10);
                    i12++;
                }
                return;
            default:
                f50563a.log(Level.WARNING, "Failed to translate binary plist marker " + dVar);
                return;
        }
    }

    public static void d(ByteArrayOutputStream byteArrayOutputStream, long j10, int i10) {
        if (i10 == 8) {
            byteArrayOutputStream.write((byte) ((j10 >>> 56) & 255));
            byteArrayOutputStream.write((byte) ((j10 >>> 48) & 255));
            byteArrayOutputStream.write((byte) ((j10 >>> 40) & 255));
            byteArrayOutputStream.write((byte) ((j10 >>> 32) & 255));
            byteArrayOutputStream.write((byte) ((j10 >>> 24) & 255));
            byteArrayOutputStream.write((byte) ((j10 >>> 16) & 255));
            byteArrayOutputStream.write((byte) ((j10 >>> 8) & 255));
            byteArrayOutputStream.write((byte) (j10 & 255));
            return;
        }
        if (i10 == 4) {
            byteArrayOutputStream.write((byte) ((j10 >>> 24) & 255));
            byteArrayOutputStream.write((byte) ((j10 >>> 16) & 255));
            byteArrayOutputStream.write((byte) ((j10 >>> 8) & 255));
            byteArrayOutputStream.write((byte) (j10 & 255));
            return;
        }
        if (i10 == 2) {
            byteArrayOutputStream.write((byte) ((j10 >>> 8) & 255));
            byteArrayOutputStream.write((byte) (j10 & 255));
        } else if (i10 == 1) {
            byteArrayOutputStream.write((byte) (j10 & 255));
        }
    }

    public static ArrayList e(com.apple.android.music.storeapi.bplist.a aVar) {
        ArrayList arrayList = new ArrayList();
        IdentityHashMap identityHashMap = new IdentityHashMap();
        b bVar = new b();
        bVar.f50565a = 0;
        int size = aVar.f50556a.size();
        for (int i10 = 0; i10 < size; i10++) {
            a(aVar.f50556a.get(i10), arrayList, identityHashMap, bVar);
        }
        identityHashMap.clear();
        return arrayList;
    }

    public static d f(Object obj) {
        if (obj == null) {
            return d.kCFBinaryPlistMarkerNull;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            return str.getBytes(Charset.forName(C.UTF8_NAME)).length == str.length() ? d.kCFBinaryPlistMarkerASCIIString : d.kCFBinaryPlistMarkerUnicode16String;
        }
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof BigInteger)) {
            return d.kCFBinaryPlistMarkerInt;
        }
        if ((obj instanceof Float) || (obj instanceof Double) || (obj instanceof BigDecimal)) {
            return d.kCFBinaryPlistMarkerReal;
        }
        if (obj instanceof Boolean) {
            return obj == Boolean.TRUE ? d.kCFBinaryPlistMarkerTrue : d.kCFBinaryPlistMarkerFalse;
        }
        if (obj instanceof byte[]) {
            return d.kCFBinaryPlistMarkerData;
        }
        if (obj instanceof Date) {
            return d.kCFBinaryPlistMarkerDate;
        }
        if (obj instanceof Map) {
            return d.kCFBinaryPlistMarkerDict;
        }
        if (obj instanceof List) {
            return d.kCFBinaryPlistMarkerArray;
        }
        if (obj instanceof Set) {
            return d.kCFBinaryPlistMarkerSet;
        }
        if (obj instanceof f) {
            return d.kCFBinaryPlistMarkerUID;
        }
        f50563a.log(Level.WARNING, "Unknown object type!, returning null");
        return d.kCFBinaryPlistMarkerNull;
    }

    public static byte[] g(long j10) {
        byte[] bArr = new byte[8];
        ByteBuffer.wrap(bArr).asLongBuffer().put(0, j10);
        return bArr;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static byte[] h(com.apple.android.music.storeapi.bplist.a aVar) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        ByteArrayOutputStream byteArrayOutputStream2;
        int i10;
        try {
            byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                try {
                    byteArrayOutputStream2.write("bplist00".getBytes());
                    ArrayList arrayListE = e(aVar);
                    int size = arrayListE.size();
                    long j10 = size;
                    long j11 = 4294967295L;
                    int i11 = 2;
                    if (j10 <= 255) {
                        i10 = 1;
                    } else if (j10 <= 65535) {
                        i10 = 2;
                    } else {
                        i10 = j10 <= 4294967295L ? 4 : 8;
                    }
                    bArr = null;
                    try {
                        long[] jArr = new long[size];
                        int i12 = 0;
                        while (i12 < size) {
                            Object obj = arrayListE.get(i12);
                            long j12 = j11;
                            jArr[i12] = byteArrayOutputStream2.size();
                            if (obj instanceof com.apple.android.music.storeapi.bplist.a.C0612a) {
                                c(byteArrayOutputStream2, d.kCFBinaryPlistMarkerArray, obj, i10);
                            } else if (obj instanceof com.apple.android.music.storeapi.bplist.a.e) {
                                c(byteArrayOutputStream2, d.kCFBinaryPlistMarkerSet, obj, i10);
                            } else if (obj instanceof com.apple.android.music.storeapi.bplist.a.b) {
                                c(byteArrayOutputStream2, d.kCFBinaryPlistMarkerDict, obj, i10);
                            } else {
                                c(byteArrayOutputStream2, f(obj), obj, i10);
                            }
                            i12++;
                            j11 = j12;
                        }
                        long j13 = j11;
                        long size2 = byteArrayOutputStream2.size();
                        if (size2 <= 255) {
                            i11 = 1;
                        } else if (size2 > 65535) {
                            i11 = size2 <= j13 ? 4 : 8;
                        }
                        for (int i13 = 0; i13 < size; i13++) {
                            d(byteArrayOutputStream2, jArr[i13], i11);
                        }
                        byteArrayOutputStream2.write(new byte[5]);
                        byteArrayOutputStream2.write(0);
                        byteArrayOutputStream2.write((byte) i11);
                        byteArrayOutputStream2.write((byte) i10);
                        byteArrayOutputStream2.write(g(j10));
                        byteArrayOutputStream2.write(g(0L));
                        byteArrayOutputStream2.write(g(size2));
                        byte[] byteArray = byteArrayOutputStream2.toByteArray();
                        try {
                            byteArrayOutputStream2.close();
                        } catch (Exception unused) {
                        }
                        return byteArray;
                    } catch (IOException e10) {
                        e = e10;
                        e.printStackTrace();
                        if (byteArrayOutputStream2 != null) {
                            try {
                                byteArrayOutputStream2.close();
                            } catch (Exception unused2) {
                            }
                        }
                        return bArr;
                    }
                } catch (IOException e11) {
                    e = e11;
                    bArr = null;
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = byteArrayOutputStream2;
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
        } catch (IOException e12) {
            e = e12;
            bArr = null;
            byteArrayOutputStream2 = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.close();
            }
            throw th;
        }
    }

    public static int i(d dVar, int i10) {
        int i11 = dVar._value;
        if (i10 >= 15) {
            i10 = 15;
        }
        return i11 | i10;
    }
}
