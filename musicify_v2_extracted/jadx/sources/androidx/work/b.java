package androidx.work;

import J3.B;
import K.C1523a0;
import M5.C1646f;
import M5.r;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.l;
import p042bi.v;
import p242la.C5335f0;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f34062b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f34063a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LinkedHashMap f34064a = new LinkedHashMap();

        public final void a(Object obj, String key) {
            Object[] objArr;
            l.g(key, "key");
            LinkedHashMap linkedHashMap = this.f34064a;
            if (obj == null) {
                obj = null;
            } else {
                Class<?> cls = obj.getClass();
                H h3 = G.f62970a;
                d dVarB = h3.b(cls);
                if (!dVarB.equals(h3.b(Boolean.TYPE)) && !dVarB.equals(h3.b(Byte.TYPE)) && !dVarB.equals(h3.b(Integer.TYPE)) && !dVarB.equals(h3.b(Long.TYPE)) && !dVarB.equals(h3.b(Float.TYPE)) && !dVarB.equals(h3.b(Double.TYPE)) && !dVarB.equals(h3.b(String.class)) && !dVarB.equals(h3.b(Boolean[].class)) && !dVarB.equals(h3.b(Byte[].class)) && !dVarB.equals(h3.b(Integer[].class)) && !dVarB.equals(h3.b(Long[].class)) && !dVarB.equals(h3.b(Float[].class)) && !dVarB.equals(h3.b(Double[].class)) && !dVarB.equals(h3.b(String[].class))) {
                    int i10 = 0;
                    if (dVarB.equals(h3.b(boolean[].class))) {
                        boolean[] zArr = (boolean[]) obj;
                        int i11 = C1646f.f12266a;
                        int length = zArr.length;
                        objArr = new Boolean[length];
                        while (i10 < length) {
                            objArr[i10] = Boolean.valueOf(zArr[i10]);
                            i10++;
                        }
                    } else if (dVarB.equals(h3.b(byte[].class))) {
                        byte[] bArr = (byte[]) obj;
                        int i12 = C1646f.f12266a;
                        int length2 = bArr.length;
                        objArr = new Byte[length2];
                        while (i10 < length2) {
                            objArr[i10] = Byte.valueOf(bArr[i10]);
                            i10++;
                        }
                    } else if (dVarB.equals(h3.b(int[].class))) {
                        int[] iArr = (int[]) obj;
                        int i13 = C1646f.f12266a;
                        int length3 = iArr.length;
                        objArr = new Integer[length3];
                        while (i10 < length3) {
                            objArr[i10] = Integer.valueOf(iArr[i10]);
                            i10++;
                        }
                    } else if (dVarB.equals(h3.b(long[].class))) {
                        long[] jArr = (long[]) obj;
                        int i14 = C1646f.f12266a;
                        int length4 = jArr.length;
                        objArr = new Long[length4];
                        while (i10 < length4) {
                            objArr[i10] = Long.valueOf(jArr[i10]);
                            i10++;
                        }
                    } else if (dVarB.equals(h3.b(float[].class))) {
                        float[] fArr = (float[]) obj;
                        int i15 = C1646f.f12266a;
                        int length5 = fArr.length;
                        objArr = new Float[length5];
                        while (i10 < length5) {
                            objArr[i10] = Float.valueOf(fArr[i10]);
                            i10++;
                        }
                    } else {
                        if (!dVarB.equals(h3.b(double[].class))) {
                            throw new IllegalArgumentException("Key " + key + " has invalid type " + dVarB);
                        }
                        double[] dArr = (double[]) obj;
                        int i16 = C1646f.f12266a;
                        int length6 = dArr.length;
                        objArr = new Double[length6];
                        while (i10 < length6) {
                            objArr[i10] = Double.valueOf(dArr[i10]);
                            i10++;
                        }
                    }
                    obj = objArr;
                }
            }
            linkedHashMap.put(key, obj);
        }

        public final void b(HashMap values) {
            l.g(values, "values");
            for (Map.Entry entry : values.entrySet()) {
                a(entry.getValue(), (String) entry.getKey());
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0407b {
        public static b a(byte[] bytes) {
            l.g(bytes, "bytes");
            if (bytes.length > 10240) {
                throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
            }
            if (bytes.length == 0) {
                return b.f34062b;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
                byte[] bArr = new byte[2];
                byteArrayInputStream.read(bArr);
                int i10 = 0;
                boolean z10 = bArr[0] == ((byte) 16777132) && bArr[1] == ((byte) (-21267));
                byteArrayInputStream.reset();
                if (z10) {
                    ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        int i11 = objectInputStream.readInt();
                        while (i10 < i11) {
                            linkedHashMap.put(objectInputStream.readUTF(), objectInputStream.readObject());
                            i10++;
                        }
                        objectInputStream.close();
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            Bd.c.g(objectInputStream, th2);
                            throw th3;
                        }
                    }
                } else {
                    DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                    try {
                        short s10 = dataInputStream.readShort();
                        if (s10 != -21521) {
                            throw new IllegalStateException(F9.c.a(s10, "Magic number doesn't match: ").toString());
                        }
                        short s11 = dataInputStream.readShort();
                        if (s11 != 1) {
                            throw new IllegalStateException(F9.c.a(s11, "Unsupported version number: ").toString());
                        }
                        int i12 = dataInputStream.readInt();
                        while (i10 < i12) {
                            linkedHashMap.put(dataInputStream.readUTF(), b(dataInputStream, dataInputStream.readByte()));
                            i10++;
                        }
                        dataInputStream.close();
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            Bd.c.g(dataInputStream, th4);
                            throw th5;
                        }
                    }
                }
            } catch (IOException unused) {
                int i13 = C1646f.f12266a;
                r.a().getClass();
            } catch (ClassNotFoundException unused2) {
                int i14 = C1646f.f12266a;
                r.a().getClass();
            }
            return new b(linkedHashMap);
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Serializable, java.lang.Double[]] */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Serializable, java.lang.Float[]] */
        /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Serializable, java.lang.Long[]] */
        /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Serializable, java.lang.Integer[]] */
        /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Serializable, java.lang.Byte[]] */
        /* JADX WARN: Type inference failed for: r0v7, types: [java.io.Serializable, java.lang.Boolean[]] */
        /* JADX WARN: Type inference failed for: r1v14, types: [java.io.Serializable, java.lang.String[]] */
        public static final Serializable b(DataInputStream dataInputStream, byte b10) throws IOException {
            if (b10 == 0) {
                return null;
            }
            if (b10 == 1) {
                return Boolean.valueOf(dataInputStream.readBoolean());
            }
            if (b10 == 2) {
                return Byte.valueOf(dataInputStream.readByte());
            }
            if (b10 == 3) {
                return Integer.valueOf(dataInputStream.readInt());
            }
            if (b10 == 4) {
                return Long.valueOf(dataInputStream.readLong());
            }
            if (b10 == 5) {
                return Float.valueOf(dataInputStream.readFloat());
            }
            if (b10 == 6) {
                return Double.valueOf(dataInputStream.readDouble());
            }
            if (b10 == 7) {
                return dataInputStream.readUTF();
            }
            int i10 = 0;
            if (b10 == 8) {
                int i11 = dataInputStream.readInt();
                ?? r10 = new Boolean[i11];
                while (i10 < i11) {
                    r10[i10] = Boolean.valueOf(dataInputStream.readBoolean());
                    i10++;
                }
                return r10;
            }
            if (b10 == 9) {
                int i12 = dataInputStream.readInt();
                ?? r11 = new Byte[i12];
                while (i10 < i12) {
                    r11[i10] = Byte.valueOf(dataInputStream.readByte());
                    i10++;
                }
                return r11;
            }
            if (b10 == 10) {
                int i13 = dataInputStream.readInt();
                ?? r12 = new Integer[i13];
                while (i10 < i13) {
                    r12[i10] = Integer.valueOf(dataInputStream.readInt());
                    i10++;
                }
                return r12;
            }
            if (b10 == 11) {
                int i14 = dataInputStream.readInt();
                ?? r13 = new Long[i14];
                while (i10 < i14) {
                    r13[i10] = Long.valueOf(dataInputStream.readLong());
                    i10++;
                }
                return r13;
            }
            if (b10 == 12) {
                int i15 = dataInputStream.readInt();
                ?? r14 = new Float[i15];
                while (i10 < i15) {
                    r14[i10] = Float.valueOf(dataInputStream.readFloat());
                    i10++;
                }
                return r14;
            }
            if (b10 == 13) {
                int i16 = dataInputStream.readInt();
                ?? r15 = new Double[i16];
                while (i10 < i16) {
                    r15[i10] = Double.valueOf(dataInputStream.readDouble());
                    i10++;
                }
                return r15;
            }
            if (b10 != 14) {
                throw new IllegalStateException(F9.c.a(b10, "Unsupported type "));
            }
            int i17 = dataInputStream.readInt();
            ?? r16 = new String[i17];
            while (i10 < i17) {
                String utf = dataInputStream.readUTF();
                if (l.c(utf, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                    utf = null;
                }
                r16[i10] = utf;
                i10++;
            }
            return r16;
        }

        public static byte[] c(b data) {
            l.g(data, "data");
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    dataOutputStream.writeShort(-21521);
                    dataOutputStream.writeShort(1);
                    HashMap map = data.f34063a;
                    dataOutputStream.writeInt(map.size());
                    for (Map.Entry entry : map.entrySet()) {
                        d(dataOutputStream, (String) entry.getKey(), entry.getValue());
                    }
                    dataOutputStream.flush();
                    if (dataOutputStream.size() > 10240) {
                        throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    dataOutputStream.close();
                    l.d(byteArray);
                    return byteArray;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        Bd.c.g(dataOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (IOException unused) {
                int i10 = C1646f.f12266a;
                r.a().getClass();
                return new byte[0];
            }
        }

        public static final void d(DataOutputStream dataOutputStream, String str, Object obj) throws IOException {
            int i10;
            if (obj == null) {
                dataOutputStream.writeByte(0);
            } else if (obj instanceof Boolean) {
                dataOutputStream.writeByte(1);
                dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                dataOutputStream.writeByte(2);
                dataOutputStream.writeByte(((Number) obj).byteValue());
            } else if (obj instanceof Integer) {
                dataOutputStream.writeByte(3);
                dataOutputStream.writeInt(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                dataOutputStream.writeByte(4);
                dataOutputStream.writeLong(((Number) obj).longValue());
            } else if (obj instanceof Float) {
                dataOutputStream.writeByte(5);
                dataOutputStream.writeFloat(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                dataOutputStream.writeByte(6);
                dataOutputStream.writeDouble(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                dataOutputStream.writeByte(7);
                dataOutputStream.writeUTF((String) obj);
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalArgumentException("Unsupported value type " + G.f62970a.b(obj.getClass()).i());
                }
                Object[] objArr = (Object[]) obj;
                Class<?> cls = objArr.getClass();
                H h3 = G.f62970a;
                d dVarB = h3.b(cls);
                if (dVarB.equals(h3.b(Boolean[].class))) {
                    i10 = 8;
                } else if (dVarB.equals(h3.b(Byte[].class))) {
                    i10 = 9;
                } else if (dVarB.equals(h3.b(Integer[].class))) {
                    i10 = 10;
                } else if (dVarB.equals(h3.b(Long[].class))) {
                    i10 = 11;
                } else if (dVarB.equals(h3.b(Float[].class))) {
                    i10 = 12;
                } else if (dVarB.equals(h3.b(Double[].class))) {
                    i10 = 13;
                } else {
                    if (!dVarB.equals(h3.b(String[].class))) {
                        throw new IllegalArgumentException("Unsupported value type " + h3.b(objArr.getClass()).h());
                    }
                    i10 = 14;
                }
                dataOutputStream.writeByte(i10);
                dataOutputStream.writeInt(objArr.length);
                for (Object obj2 : objArr) {
                    if (i10 == 8) {
                        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                        dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                    } else if (i10 == 9) {
                        Byte b10 = obj2 instanceof Byte ? (Byte) obj2 : null;
                        dataOutputStream.writeByte(b10 != null ? b10.byteValue() : (byte) 0);
                    } else if (i10 == 10) {
                        Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                        dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                    } else if (i10 == 11) {
                        Long l = obj2 instanceof Long ? (Long) obj2 : null;
                        dataOutputStream.writeLong(l != null ? l.longValue() : 0L);
                    } else if (i10 == 12) {
                        Float f10 = obj2 instanceof Float ? (Float) obj2 : null;
                        dataOutputStream.writeFloat(f10 != null ? f10.floatValue() : 0.0f);
                    } else if (i10 == 13) {
                        Double d10 = obj2 instanceof Double ? (Double) obj2 : null;
                        dataOutputStream.writeDouble(d10 != null ? d10.doubleValue() : 0.0d);
                    } else if (i10 == 14) {
                        String str2 = obj2 instanceof String ? (String) obj2 : null;
                        if (str2 == null) {
                            str2 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                        }
                        dataOutputStream.writeUTF(str2);
                    }
                }
            }
            dataOutputStream.writeUTF(str);
        }
    }

    static {
        b bVar = new b(new LinkedHashMap());
        C0407b.c(bVar);
        f34062b = bVar;
    }

    public b(b other) {
        l.g(other, "other");
        this.f34063a = new HashMap(other.f34063a);
    }

    public final boolean a(String str) {
        Object obj = this.f34063a.get(str);
        return obj != null && String.class.isAssignableFrom(obj.getClass());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj != null && b.class.equals(obj.getClass())) {
                HashMap map = this.f34063a;
                Set<String> setKeySet = map.keySet();
                HashMap map2 = ((b) obj).f34063a;
                if (l.c(setKeySet, map2.keySet())) {
                    for (String str : setKeySet) {
                        Object obj2 = map.get(str);
                        Object obj3 = map2.get(str);
                        if (obj2 == null || obj3 == null) {
                            zEquals = obj2 == obj3;
                        } else if (obj2 instanceof Object[]) {
                            Object[] objArr = (Object[]) obj2;
                            if (obj3 instanceof Object[]) {
                                zEquals = C5335f0.e(objArr, (Object[]) obj3);
                            } else {
                                zEquals = obj2.equals(obj3);
                            }
                        } else {
                            zEquals = obj2.equals(obj3);
                        }
                        if (!zEquals) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (Map.Entry entry : this.f34063a.entrySet()) {
            Object value = entry.getValue();
            iHashCode += value instanceof Object[] ? Objects.hashCode(entry.getKey()) ^ Arrays.deepHashCode((Object[]) value) : entry.hashCode();
        }
        return iHashCode * 31;
    }

    public final String toString() {
        return B.a(new StringBuilder("Data {"), v.j0(this.f34063a.entrySet(), null, null, null, new C1523a0(1), 31), "}");
    }

    public b(LinkedHashMap values) {
        l.g(values, "values");
        this.f34063a = new HashMap(values);
    }
}
