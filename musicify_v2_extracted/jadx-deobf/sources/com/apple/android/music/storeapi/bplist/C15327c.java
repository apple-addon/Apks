package com.apple.android.music.storeapi.bplist;

import com.google.android.exoplayer2.C16311C;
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

/* JADX INFO: renamed from: com.apple.android.music.storeapi.bplist.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15327c {

    /* JADX INFO: renamed from: a */
    public static final Logger f51934a = Logger.getLogger(C15327c.class.getSimpleName());

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.bplist.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f51935a;

        static {
            int[] iArr = new int[EnumC15328d.values().length];
            f51935a = iArr;
            try {
                iArr[EnumC15328d.kCFBinaryPlistMarkerNull.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f51935a[EnumC15328d.kCFBinaryPlistMarkerTrue.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f51935a[EnumC15328d.kCFBinaryPlistMarkerFalse.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f51935a[EnumC15328d.kCFBinaryPlistMarkerFill.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f51935a[EnumC15328d.kCFBinaryPlistMarkerInt.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f51935a[EnumC15328d.kCFBinaryPlistMarkerReal.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f51935a[EnumC15328d.kCFBinaryPlistMarkerDate.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f51935a[EnumC15328d.kCFBinaryPlistMarkerData.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f51935a[EnumC15328d.kCFBinaryPlistMarkerASCIIString.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f51935a[EnumC15328d.kCFBinaryPlistMarkerUnicode16String.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f51935a[EnumC15328d.kCFBinaryPlistMarkerUID.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f51935a[EnumC15328d.kCFBinaryPlistMarkerArray.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f51935a[EnumC15328d.kCFBinaryPlistMarkerSet.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f51935a[EnumC15328d.kCFBinaryPlistMarkerDict.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.bplist.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public int f51936a;
    }

    /* JADX INFO: renamed from: a */
    public static void m19195a(Object obj, ArrayList arrayList, IdentityHashMap identityHashMap, b bVar) {
        if (identityHashMap.containsKey(obj)) {
            return;
        }
        int i10 = 0;
        if (obj instanceof List) {
            List list = (List) obj;
            int size = list.size();
            C15325a.a aVar = new C15325a.a(size);
            arrayList.add(aVar);
            identityHashMap.put(obj, Integer.valueOf(bVar.f51936a));
            bVar.f51936a++;
            while (i10 < size) {
                Object obj2 = list.get(i10);
                Integer num = (Integer) identityHashMap.get(obj2);
                if (num != null) {
                    aVar.f51928a[i10] = num.intValue();
                } else {
                    aVar.f51928a[i10] = bVar.f51936a;
                    m19195a(obj2, arrayList, identityHashMap, bVar);
                }
                i10++;
            }
            return;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            int size2 = set.size();
            C15325a.e eVar = new C15325a.e(size2);
            arrayList.add(eVar);
            identityHashMap.put(obj, Integer.valueOf(bVar.f51936a));
            bVar.f51936a++;
            Object[] array = set.toArray();
            while (i10 < size2) {
                Object obj3 = array[i10];
                Integer num2 = (Integer) identityHashMap.get(obj3);
                if (num2 != null) {
                    eVar.f51931a[i10] = num2.intValue();
                } else {
                    eVar.f51931a[i10] = bVar.f51936a;
                    m19195a(obj3, arrayList, identityHashMap, bVar);
                }
                i10++;
            }
            return;
        }
        if (!(obj instanceof Map)) {
            arrayList.add(obj);
            identityHashMap.put(obj, Integer.valueOf(bVar.f51936a));
            bVar.f51936a++;
            return;
        }
        Map map = (Map) obj;
        int size3 = map.size();
        C15325a.b bVar2 = new C15325a.b(size3);
        arrayList.add(bVar2);
        identityHashMap.put(obj, Integer.valueOf(bVar.f51936a));
        bVar.f51936a++;
        Object[] array2 = map.entrySet().toArray();
        while (i10 < size3) {
            Map.Entry entry = (Map.Entry) array2[i10];
            Object key = entry.getKey();
            Integer num3 = (Integer) identityHashMap.get(key);
            if (num3 != null) {
                bVar2.f51929a[i10] = num3.intValue();
            } else {
                bVar2.f51929a[i10] = bVar.f51936a;
                m19195a(key, arrayList, identityHashMap, bVar);
            }
            Object value = entry.getValue();
            Integer num4 = (Integer) identityHashMap.get(value);
            if (num4 != null) {
                bVar2.f51930b[i10] = num4.intValue();
            } else {
                bVar2.f51930b[i10] = bVar.f51936a;
                m19195a(value, arrayList, identityHashMap, bVar);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m19196b(ByteArrayOutputStream byteArrayOutputStream, long j10, EnumC15328d enumC15328d) {
        if (j10 > 4294967295L) {
            byteArrayOutputStream.write((byte) m19203i(enumC15328d, 15));
            byteArrayOutputStream.write((byte) m19203i(EnumC15328d.kCFBinaryPlistMarkerInt, 3));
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
            byteArrayOutputStream.write((byte) m19203i(enumC15328d, 15));
            byteArrayOutputStream.write((byte) m19203i(EnumC15328d.kCFBinaryPlistMarkerInt, 2));
            byteArrayOutputStream.write((byte) ((j10 >>> 24) & 255));
            byteArrayOutputStream.write((byte) ((j10 >>> 16) & 255));
            byteArrayOutputStream.write((byte) ((j10 >>> 8) & 255));
            byteArrayOutputStream.write((byte) (j10 & 255));
            return;
        }
        if (j10 > 255) {
            byteArrayOutputStream.write((byte) m19203i(enumC15328d, 15));
            byteArrayOutputStream.write((byte) m19203i(EnumC15328d.kCFBinaryPlistMarkerInt, 1));
            byteArrayOutputStream.write((byte) ((j10 >>> 8) & 255));
            byteArrayOutputStream.write((byte) (j10 & 255));
            return;
        }
        if (j10 < 15) {
            byteArrayOutputStream.write((byte) m19203i(enumC15328d, (byte) (j10 & 15)));
            return;
        }
        byteArrayOutputStream.write((byte) m19203i(enumC15328d, 15));
        byteArrayOutputStream.write((byte) m19203i(EnumC15328d.kCFBinaryPlistMarkerInt, 0));
        byteArrayOutputStream.write((byte) (j10 & 255));
    }

    /* JADX INFO: renamed from: c */
    public static void m19197c(ByteArrayOutputStream byteArrayOutputStream, EnumC15328d enumC15328d, Object obj, int i10) throws IOException {
        int i11;
        int i12 = 0;
        switch (a.f51935a[enumC15328d.ordinal()]) {
            case 1:
                byteArrayOutputStream.write((byte) EnumC15328d.kCFBinaryPlistMarkerNull._value);
                return;
            case 2:
            case 3:
                byteArrayOutputStream.write((byte) (((Boolean) obj).booleanValue() ? EnumC15328d.kCFBinaryPlistMarkerTrue : EnumC15328d.kCFBinaryPlistMarkerFalse)._value);
                return;
            case 4:
                byteArrayOutputStream.write((byte) EnumC15328d.kCFBinaryPlistMarkerFill._value);
                return;
            case 5:
                long jLongValue = ((Number) obj).longValue();
                if (jLongValue < 0) {
                    byteArrayOutputStream.write((byte) m19203i(EnumC15328d.kCFBinaryPlistMarkerInt, 3));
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
                    byteArrayOutputStream.write((byte) m19203i(EnumC15328d.kCFBinaryPlistMarkerInt, 0));
                    byteArrayOutputStream.write((byte) (jLongValue & 255));
                    return;
                }
                if (jLongValue <= 65535) {
                    byteArrayOutputStream.write((byte) m19203i(EnumC15328d.kCFBinaryPlistMarkerInt, 1));
                    byteArrayOutputStream.write((byte) ((jLongValue >>> 8) & 255));
                    byteArrayOutputStream.write((byte) (jLongValue & 255));
                    return;
                }
                if (jLongValue <= 4294967295L) {
                    byteArrayOutputStream.write((byte) m19203i(EnumC15328d.kCFBinaryPlistMarkerInt, 2));
                    byteArrayOutputStream.write((byte) ((jLongValue >>> 24) & 255));
                    byteArrayOutputStream.write((byte) ((jLongValue >>> 16) & 255));
                    byteArrayOutputStream.write((byte) ((jLongValue >>> 8) & 255));
                    byteArrayOutputStream.write((byte) (jLongValue & 255));
                    return;
                }
                byteArrayOutputStream.write((byte) m19203i(EnumC15328d.kCFBinaryPlistMarkerInt, 3));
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
                byteArrayOutputStream.write((byte) m19203i(EnumC15328d.kCFBinaryPlistMarkerReal, 3));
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
                byteArrayOutputStream.write((byte) m19203i(EnumC15328d.kCFBinaryPlistMarkerDate, 3));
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
                m19196b(byteArrayOutputStream, bArr.length, EnumC15328d.kCFBinaryPlistMarkerData);
                byteArrayOutputStream.write(bArr);
                return;
            case 9:
                String str = (String) obj;
                m19196b(byteArrayOutputStream, str.length(), EnumC15328d.kCFBinaryPlistMarkerASCIIString);
                byteArrayOutputStream.write(str.getBytes(C16311C.UTF8_NAME));
                return;
            case 10:
                String str2 = (String) obj;
                Charset charsetForName = Charset.forName(C16311C.UTF8_NAME);
                if (Charset.isSupported("UTF-16BE")) {
                    charsetForName = Charset.forName("UTF-16BE");
                }
                byte[] bytes = str2.getBytes(charsetForName);
                m19196b(byteArrayOutputStream, str2.length(), EnumC15328d.kCFBinaryPlistMarkerUnicode16String);
                byteArrayOutputStream.write(bytes);
                return;
            case 11:
                C15330f c15330f = (C15330f) obj;
                if (c15330f == null || (i11 = c15330f.f51939a) < 0) {
                    throw new IllegalArgumentException("UID should be non-null and positive");
                }
                if (i11 <= 255) {
                    byteArrayOutputStream.write((byte) m19203i(EnumC15328d.kCFBinaryPlistMarkerUID, 0));
                    byteArrayOutputStream.write((byte) i11);
                    return;
                } else if (i11 <= 65535) {
                    byteArrayOutputStream.write((byte) m19203i(EnumC15328d.kCFBinaryPlistMarkerUID, 1));
                    byteArrayOutputStream.write((byte) ((i11 >>> 8) & 255));
                    byteArrayOutputStream.write((byte) (i11 & 255));
                    return;
                } else {
                    byteArrayOutputStream.write((byte) m19203i(EnumC15328d.kCFBinaryPlistMarkerUID, 3));
                    byteArrayOutputStream.write((byte) ((i11 >>> 24) & 255));
                    byteArrayOutputStream.write((byte) ((i11 >>> 16) & 255));
                    byteArrayOutputStream.write((byte) ((i11 >>> 8) & 255));
                    byteArrayOutputStream.write((byte) (i11 & 255));
                    return;
                }
            case 12:
                C15325a.a aVar = (C15325a.a) obj;
                int length = aVar.f51928a.length;
                m19196b(byteArrayOutputStream, length, EnumC15328d.kCFBinaryPlistMarkerArray);
                while (i12 < length) {
                    m19198d(byteArrayOutputStream, aVar.f51928a[i12], i10);
                    i12++;
                }
                return;
            case 13:
                C15325a.e eVar = (C15325a.e) obj;
                int length2 = eVar.f51931a.length;
                m19196b(byteArrayOutputStream, length2, EnumC15328d.kCFBinaryPlistMarkerSet);
                while (i12 < length2) {
                    m19198d(byteArrayOutputStream, eVar.f51931a[i12], i10);
                    i12++;
                }
                return;
            case 14:
                C15325a.b bVar = (C15325a.b) obj;
                int length3 = bVar.f51929a.length;
                m19196b(byteArrayOutputStream, length3, EnumC15328d.kCFBinaryPlistMarkerDict);
                for (int i13 = 0; i13 < length3; i13++) {
                    m19198d(byteArrayOutputStream, bVar.f51929a[i13], i10);
                }
                while (i12 < length3) {
                    m19198d(byteArrayOutputStream, bVar.f51930b[i12], i10);
                    i12++;
                }
                return;
            default:
                f51934a.log(Level.WARNING, "Failed to translate binary plist marker " + enumC15328d);
                return;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m19198d(ByteArrayOutputStream byteArrayOutputStream, long j10, int i10) {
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

    /* JADX INFO: renamed from: e */
    public static ArrayList m19199e(C15325a c15325a) {
        ArrayList arrayList = new ArrayList();
        IdentityHashMap identityHashMap = new IdentityHashMap();
        b bVar = new b();
        bVar.f51936a = 0;
        int size = c15325a.f51927a.size();
        for (int i10 = 0; i10 < size; i10++) {
            m19195a(c15325a.f51927a.get(i10), arrayList, identityHashMap, bVar);
        }
        identityHashMap.clear();
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static EnumC15328d m19200f(Object obj) {
        if (obj == null) {
            return EnumC15328d.kCFBinaryPlistMarkerNull;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            return str.getBytes(Charset.forName(C16311C.UTF8_NAME)).length == str.length() ? EnumC15328d.kCFBinaryPlistMarkerASCIIString : EnumC15328d.kCFBinaryPlistMarkerUnicode16String;
        }
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof BigInteger)) {
            return EnumC15328d.kCFBinaryPlistMarkerInt;
        }
        if ((obj instanceof Float) || (obj instanceof Double) || (obj instanceof BigDecimal)) {
            return EnumC15328d.kCFBinaryPlistMarkerReal;
        }
        if (obj instanceof Boolean) {
            return obj == Boolean.TRUE ? EnumC15328d.kCFBinaryPlistMarkerTrue : EnumC15328d.kCFBinaryPlistMarkerFalse;
        }
        if (obj instanceof byte[]) {
            return EnumC15328d.kCFBinaryPlistMarkerData;
        }
        if (obj instanceof Date) {
            return EnumC15328d.kCFBinaryPlistMarkerDate;
        }
        if (obj instanceof Map) {
            return EnumC15328d.kCFBinaryPlistMarkerDict;
        }
        if (obj instanceof List) {
            return EnumC15328d.kCFBinaryPlistMarkerArray;
        }
        if (obj instanceof Set) {
            return EnumC15328d.kCFBinaryPlistMarkerSet;
        }
        if (obj instanceof C15330f) {
            return EnumC15328d.kCFBinaryPlistMarkerUID;
        }
        f51934a.log(Level.WARNING, "Unknown object type!, returning null");
        return EnumC15328d.kCFBinaryPlistMarkerNull;
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m19201g(long j10) {
        byte[] bArr = new byte[8];
        ByteBuffer.wrap(bArr).asLongBuffer().put(0, j10);
        return bArr;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    public static byte[] m19202h(C15325a c15325a) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        ByteArrayOutputStream byteArrayOutputStream2;
        int i10;
        try {
            byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                try {
                    byteArrayOutputStream2.write("bplist00".getBytes());
                    ArrayList arrayListM19199e = m19199e(c15325a);
                    int size = arrayListM19199e.size();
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
                            Object obj = arrayListM19199e.get(i12);
                            long j12 = j11;
                            jArr[i12] = byteArrayOutputStream2.size();
                            if (obj instanceof C15325a.a) {
                                m19197c(byteArrayOutputStream2, EnumC15328d.kCFBinaryPlistMarkerArray, obj, i10);
                            } else if (obj instanceof C15325a.e) {
                                m19197c(byteArrayOutputStream2, EnumC15328d.kCFBinaryPlistMarkerSet, obj, i10);
                            } else if (obj instanceof C15325a.b) {
                                m19197c(byteArrayOutputStream2, EnumC15328d.kCFBinaryPlistMarkerDict, obj, i10);
                            } else {
                                m19197c(byteArrayOutputStream2, m19200f(obj), obj, i10);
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
                            m19198d(byteArrayOutputStream2, jArr[i13], i11);
                        }
                        byteArrayOutputStream2.write(new byte[5]);
                        byteArrayOutputStream2.write(0);
                        byteArrayOutputStream2.write((byte) i11);
                        byteArrayOutputStream2.write((byte) i10);
                        byteArrayOutputStream2.write(m19201g(j10));
                        byteArrayOutputStream2.write(m19201g(0L));
                        byteArrayOutputStream2.write(m19201g(size2));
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

    /* JADX INFO: renamed from: i */
    public static int m19203i(EnumC15328d enumC15328d, int i10) {
        int i11 = enumC15328d._value;
        if (i10 >= 15) {
            i10 = 15;
        }
        return i11 | i10;
    }
}
