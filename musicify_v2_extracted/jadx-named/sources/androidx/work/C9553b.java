package androidx.work;

import bi.C10083v;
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
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p035Bd.C0354c;
import p118F9.C1357c;
import p195J3.C2446B;
import p212K.C2993a0;
import p258M5.AbstractC3639r;
import p258M5.C3627f;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: androidx.work.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9553b {

    /* JADX INFO: renamed from: b */
    public static final C9553b f34583b;

    /* JADX INFO: renamed from: a */
    public final HashMap f34584a;

    /* JADX INFO: renamed from: androidx.work.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final LinkedHashMap f34585a = new LinkedHashMap();

        /* JADX INFO: renamed from: a */
        public final void m13928a(Object obj, String key) {
            Object[] objArr;
            C19981l.m26525g(key, "key");
            LinkedHashMap linkedHashMap = this.f34585a;
            if (obj == null) {
                obj = null;
            } else {
                Class<?> cls = obj.getClass();
                C19966H c19966h = C19965G.f64588a;
                InterfaceC23815d interfaceC23815dMo26494b = c19966h.mo26494b(cls);
                if (!interfaceC23815dMo26494b.equals(c19966h.mo26494b(Boolean.TYPE)) && !interfaceC23815dMo26494b.equals(c19966h.mo26494b(Byte.TYPE)) && !interfaceC23815dMo26494b.equals(c19966h.mo26494b(Integer.TYPE)) && !interfaceC23815dMo26494b.equals(c19966h.mo26494b(Long.TYPE)) && !interfaceC23815dMo26494b.equals(c19966h.mo26494b(Float.TYPE)) && !interfaceC23815dMo26494b.equals(c19966h.mo26494b(Double.TYPE)) && !interfaceC23815dMo26494b.equals(c19966h.mo26494b(String.class)) && !interfaceC23815dMo26494b.equals(c19966h.mo26494b(Boolean[].class)) && !interfaceC23815dMo26494b.equals(c19966h.mo26494b(Byte[].class)) && !interfaceC23815dMo26494b.equals(c19966h.mo26494b(Integer[].class)) && !interfaceC23815dMo26494b.equals(c19966h.mo26494b(Long[].class)) && !interfaceC23815dMo26494b.equals(c19966h.mo26494b(Float[].class)) && !interfaceC23815dMo26494b.equals(c19966h.mo26494b(Double[].class)) && !interfaceC23815dMo26494b.equals(c19966h.mo26494b(String[].class))) {
                    int i10 = 0;
                    if (interfaceC23815dMo26494b.equals(c19966h.mo26494b(boolean[].class))) {
                        boolean[] zArr = (boolean[]) obj;
                        int i11 = C3627f.f12418a;
                        int length = zArr.length;
                        objArr = new Boolean[length];
                        while (i10 < length) {
                            objArr[i10] = Boolean.valueOf(zArr[i10]);
                            i10++;
                        }
                    } else if (interfaceC23815dMo26494b.equals(c19966h.mo26494b(byte[].class))) {
                        byte[] bArr = (byte[]) obj;
                        int i12 = C3627f.f12418a;
                        int length2 = bArr.length;
                        objArr = new Byte[length2];
                        while (i10 < length2) {
                            objArr[i10] = Byte.valueOf(bArr[i10]);
                            i10++;
                        }
                    } else if (interfaceC23815dMo26494b.equals(c19966h.mo26494b(int[].class))) {
                        int[] iArr = (int[]) obj;
                        int i13 = C3627f.f12418a;
                        int length3 = iArr.length;
                        objArr = new Integer[length3];
                        while (i10 < length3) {
                            objArr[i10] = Integer.valueOf(iArr[i10]);
                            i10++;
                        }
                    } else if (interfaceC23815dMo26494b.equals(c19966h.mo26494b(long[].class))) {
                        long[] jArr = (long[]) obj;
                        int i14 = C3627f.f12418a;
                        int length4 = jArr.length;
                        objArr = new Long[length4];
                        while (i10 < length4) {
                            objArr[i10] = Long.valueOf(jArr[i10]);
                            i10++;
                        }
                    } else if (interfaceC23815dMo26494b.equals(c19966h.mo26494b(float[].class))) {
                        float[] fArr = (float[]) obj;
                        int i15 = C3627f.f12418a;
                        int length5 = fArr.length;
                        objArr = new Float[length5];
                        while (i10 < length5) {
                            objArr[i10] = Float.valueOf(fArr[i10]);
                            i10++;
                        }
                    } else {
                        if (!interfaceC23815dMo26494b.equals(c19966h.mo26494b(double[].class))) {
                            throw new IllegalArgumentException("Key " + key + " has invalid type " + interfaceC23815dMo26494b);
                        }
                        double[] dArr = (double[]) obj;
                        int i16 = C3627f.f12418a;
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

        /* JADX INFO: renamed from: b */
        public final void m13929b(HashMap values) {
            C19981l.m26525g(values, "values");
            for (Map.Entry entry : values.entrySet()) {
                m13928a(entry.getValue(), (String) entry.getKey());
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static C9553b m13930a(byte[] bytes) {
            C19981l.m26525g(bytes, "bytes");
            if (bytes.length > 10240) {
                throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
            }
            if (bytes.length == 0) {
                return C9553b.f34583b;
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
                            C0354c.m563g(objectInputStream, th2);
                            throw th3;
                        }
                    }
                } else {
                    DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                    try {
                        short s10 = dataInputStream.readShort();
                        if (s10 != -21521) {
                            throw new IllegalStateException(C1357c.m2282a(s10, "Magic number doesn't match: ").toString());
                        }
                        short s11 = dataInputStream.readShort();
                        if (s11 != 1) {
                            throw new IllegalStateException(C1357c.m2282a(s11, "Unsupported version number: ").toString());
                        }
                        int i12 = dataInputStream.readInt();
                        while (i10 < i12) {
                            linkedHashMap.put(dataInputStream.readUTF(), m13931b(dataInputStream, dataInputStream.readByte()));
                            i10++;
                        }
                        dataInputStream.close();
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            C0354c.m563g(dataInputStream, th4);
                            throw th5;
                        }
                    }
                }
            } catch (IOException unused) {
                int i13 = C3627f.f12418a;
                AbstractC3639r.m5643a().getClass();
            } catch (ClassNotFoundException unused2) {
                int i14 = C3627f.f12418a;
                AbstractC3639r.m5643a().getClass();
            }
            return new C9553b(linkedHashMap);
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Serializable, java.lang.Double[]] */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Serializable, java.lang.Float[]] */
        /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Serializable, java.lang.Long[]] */
        /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Serializable, java.lang.Integer[]] */
        /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Serializable, java.lang.Byte[]] */
        /* JADX WARN: Type inference failed for: r0v7, types: [java.io.Serializable, java.lang.Boolean[]] */
        /* JADX WARN: Type inference failed for: r1v14, types: [java.io.Serializable, java.lang.String[]] */
        /* JADX INFO: renamed from: b */
        public static final Serializable m13931b(DataInputStream dataInputStream, byte b10) throws IOException {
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
                throw new IllegalStateException(C1357c.m2282a(b10, "Unsupported type "));
            }
            int i17 = dataInputStream.readInt();
            ?? r16 = new String[i17];
            while (i10 < i17) {
                String utf = dataInputStream.readUTF();
                if (C19981l.m26521c(utf, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                    utf = null;
                }
                r16[i10] = utf;
                i10++;
            }
            return r16;
        }

        /* JADX INFO: renamed from: c */
        public static byte[] m13932c(C9553b data) {
            C19981l.m26525g(data, "data");
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    dataOutputStream.writeShort(-21521);
                    dataOutputStream.writeShort(1);
                    HashMap map = data.f34584a;
                    dataOutputStream.writeInt(map.size());
                    for (Map.Entry entry : map.entrySet()) {
                        m13933d(dataOutputStream, (String) entry.getKey(), entry.getValue());
                    }
                    dataOutputStream.flush();
                    if (dataOutputStream.size() > 10240) {
                        throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    dataOutputStream.close();
                    C19981l.m26522d(byteArray);
                    return byteArray;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C0354c.m563g(dataOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (IOException unused) {
                int i10 = C3627f.f12418a;
                AbstractC3639r.m5643a().getClass();
                return new byte[0];
            }
        }

        /* JADX INFO: renamed from: d */
        public static final void m13933d(DataOutputStream dataOutputStream, String str, Object obj) throws IOException {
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
                    throw new IllegalArgumentException("Unsupported value type " + C19965G.f64588a.mo26494b(obj.getClass()).mo26515i());
                }
                Object[] objArr = (Object[]) obj;
                Class<?> cls = objArr.getClass();
                C19966H c19966h = C19965G.f64588a;
                InterfaceC23815d interfaceC23815dMo26494b = c19966h.mo26494b(cls);
                if (interfaceC23815dMo26494b.equals(c19966h.mo26494b(Boolean[].class))) {
                    i10 = 8;
                } else if (interfaceC23815dMo26494b.equals(c19966h.mo26494b(Byte[].class))) {
                    i10 = 9;
                } else if (interfaceC23815dMo26494b.equals(c19966h.mo26494b(Integer[].class))) {
                    i10 = 10;
                } else if (interfaceC23815dMo26494b.equals(c19966h.mo26494b(Long[].class))) {
                    i10 = 11;
                } else if (interfaceC23815dMo26494b.equals(c19966h.mo26494b(Float[].class))) {
                    i10 = 12;
                } else if (interfaceC23815dMo26494b.equals(c19966h.mo26494b(Double[].class))) {
                    i10 = 13;
                } else {
                    if (!interfaceC23815dMo26494b.equals(c19966h.mo26494b(String[].class))) {
                        throw new IllegalArgumentException("Unsupported value type " + c19966h.mo26494b(objArr.getClass()).mo26514h());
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
        C9553b c9553b = new C9553b(new LinkedHashMap());
        b.m13932c(c9553b);
        f34583b = c9553b;
    }

    public C9553b(C9553b other) {
        C19981l.m26525g(other, "other");
        this.f34584a = new HashMap(other.f34584a);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m13927a(String str) {
        Object obj = this.f34584a.get(str);
        return obj != null && String.class.isAssignableFrom(obj.getClass());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj != null && C9553b.class.equals(obj.getClass())) {
                HashMap map = this.f34584a;
                Set<String> setKeySet = map.keySet();
                HashMap map2 = ((C9553b) obj).f34584a;
                if (C19981l.m26521c(setKeySet, map2.keySet())) {
                    for (String str : setKeySet) {
                        Object obj2 = map.get(str);
                        Object obj3 = map2.get(str);
                        if (obj2 == null || obj3 == null) {
                            zEquals = obj2 == obj3;
                        } else if (obj2 instanceof Object[]) {
                            Object[] objArr = (Object[]) obj2;
                            if (obj3 instanceof Object[]) {
                                zEquals = C20236f0.m26723e(objArr, (Object[]) obj3);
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
        for (Map.Entry entry : this.f34584a.entrySet()) {
            Object value = entry.getValue();
            iHashCode += value instanceof Object[] ? Objects.hashCode(entry.getKey()) ^ Arrays.deepHashCode((Object[]) value) : entry.hashCode();
        }
        return iHashCode * 31;
    }

    public final String toString() {
        return C2446B.m3847a(new StringBuilder("Data {"), C10083v.m14454j0(this.f34584a.entrySet(), null, null, null, new C2993a0(1), 31), "}");
    }

    public C9553b(LinkedHashMap values) {
        C19981l.m26525g(values, "values");
        this.f34584a = new HashMap(values);
    }
}
