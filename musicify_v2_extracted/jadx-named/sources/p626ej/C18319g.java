package p626ej;

import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p626ej.C18319g.b;

/* JADX INFO: renamed from: ej.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18319g<FieldDescriptorType extends b<FieldDescriptorType>> {

    /* JADX INFO: renamed from: d */
    public static final C18319g f58895d = new C18319g(0);

    /* JADX INFO: renamed from: b */
    public boolean f58897b;

    /* JADX INFO: renamed from: c */
    public boolean f58898c = false;

    /* JADX INFO: renamed from: a */
    public final C18332t f58896a = new C18332t(16);

    /* JADX INFO: renamed from: ej.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f58899a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f58900b;

        static {
            int[] iArr = new int[EnumC18336x.values().length];
            f58900b = iArr;
            try {
                iArr[EnumC18336x.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58900b[EnumC18336x.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58900b[EnumC18336x.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f58900b[EnumC18336x.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f58900b[EnumC18336x.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f58900b[EnumC18336x.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f58900b[EnumC18336x.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f58900b[EnumC18336x.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f58900b[EnumC18336x.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f58900b[EnumC18336x.BYTES.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f58900b[EnumC18336x.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f58900b[EnumC18336x.SFIXED32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f58900b[EnumC18336x.SFIXED64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f58900b[EnumC18336x.SINT32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f58900b[EnumC18336x.SINT64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f58900b[EnumC18336x.GROUP.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f58900b[EnumC18336x.MESSAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f58900b[EnumC18336x.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[EnumC18337y.values().length];
            f58899a = iArr2;
            try {
                iArr2[EnumC18337y.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f58899a[EnumC18337y.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f58899a[EnumC18337y.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f58899a[EnumC18337y.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f58899a[EnumC18337y.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f58899a[EnumC18337y.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f58899a[EnumC18337y.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f58899a[EnumC18337y.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f58899a[EnumC18337y.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: ej.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T extends b<T>> extends Comparable<T> {
        int getNumber();

        /* JADX INFO: renamed from: h */
        EnumC18337y mo24412h();

        /* JADX INFO: renamed from: i */
        boolean mo24413i();

        /* JADX INFO: renamed from: j */
        EnumC18336x mo24414j();

        /* JADX INFO: renamed from: k */
        boolean mo24415k();

        /* JADX INFO: renamed from: m */
        AbstractC18320h.b mo24416m(InterfaceC18328p.a aVar, InterfaceC18328p interfaceC18328p);
    }

    public C18319g() {
    }

    /* JADX INFO: renamed from: c */
    public static int m24400c(EnumC18336x enumC18336x, Object obj) {
        int iM24380f;
        int size;
        switch (a.f58900b[enumC18336x.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                return 8;
            case 2:
                ((Float) obj).getClass();
                return 4;
            case 3:
                return C18317e.m24381g(((Long) obj).longValue());
            case 4:
                return C18317e.m24381g(((Long) obj).longValue());
            case 5:
                return C18317e.m24377c(((Integer) obj).intValue());
            case 6:
                ((Long) obj).getClass();
                return 8;
            case 7:
                ((Integer) obj).getClass();
                return 4;
            case 8:
                ((Boolean) obj).getClass();
                return 1;
            case 9:
                try {
                    byte[] bytes = ((String) obj).getBytes(C16311C.UTF8_NAME);
                    return C18317e.m24380f(bytes.length) + bytes.length;
                } catch (UnsupportedEncodingException e10) {
                    throw new RuntimeException("UTF-8 not supported.", e10);
                }
            case 10:
                if (!(obj instanceof AbstractC18315c)) {
                    byte[] bArr = (byte[]) obj;
                    return C18317e.m24380f(bArr.length) + bArr.length;
                }
                AbstractC18315c abstractC18315c = (AbstractC18315c) obj;
                iM24380f = C18317e.m24380f(abstractC18315c.size());
                size = abstractC18315c.size();
                break;
                break;
            case 11:
                return C18317e.m24380f(((Integer) obj).intValue());
            case 12:
                ((Integer) obj).getClass();
                return 4;
            case 13:
                ((Long) obj).getClass();
                return 8;
            case 14:
                int iIntValue = ((Integer) obj).intValue();
                return C18317e.m24380f((iIntValue >> 31) ^ (iIntValue << 1));
            case 15:
                long jLongValue = ((Long) obj).longValue();
                return C18317e.m24381g((jLongValue >> 63) ^ (jLongValue << 1));
            case 16:
                return ((InterfaceC18328p) obj).getSerializedSize();
            case 17:
                if (!(obj instanceof C18323k)) {
                    return C18317e.m24379e((InterfaceC18328p) obj);
                }
                C18323k c18323k = (C18323k) obj;
                c18323k.getClass();
                iM24380f = c18323k.f58920a.getSerializedSize();
                size = C18317e.m24380f(iM24380f);
                break;
                break;
            case 18:
                return obj instanceof C18321i.a ? C18317e.m24377c(((C18321i.a) obj).getNumber()) : C18317e.m24377c(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return size + iM24380f;
    }

    /* JADX INFO: renamed from: d */
    public static int m24401d(b<?> bVar, Object obj) {
        int iM24382h;
        int iM24400c;
        EnumC18336x enumC18336xMo24414j = bVar.mo24414j();
        int number = bVar.getNumber();
        if (bVar.mo24413i()) {
            int iM24400c2 = 0;
            if (!bVar.mo24415k()) {
                for (Object obj2 : (List) obj) {
                    int iM24382h2 = C18317e.m24382h(number);
                    if (enumC18336xMo24414j == EnumC18336x.GROUP) {
                        iM24382h2 *= 2;
                    }
                    iM24400c2 += m24400c(enumC18336xMo24414j, obj2) + iM24382h2;
                }
                return iM24400c2;
            }
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iM24400c2 += m24400c(enumC18336xMo24414j, it.next());
            }
            iM24382h = C18317e.m24382h(number) + iM24400c2;
            iM24400c = C18317e.m24380f(iM24400c2);
        } else {
            iM24382h = C18317e.m24382h(number);
            if (enumC18336xMo24414j == EnumC18336x.GROUP) {
                iM24382h *= 2;
            }
            iM24400c = m24400c(enumC18336xMo24414j, obj);
        }
        return iM24400c + iM24382h;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m24402f(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        if (bVar.mo24412h() != EnumC18337y.MESSAGE) {
            return true;
        }
        if (bVar.mo24413i()) {
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                if (!((InterfaceC18328p) it.next()).isInitialized()) {
                    return false;
                }
            }
            return true;
        }
        Object value = entry.getValue();
        if (value instanceof InterfaceC18328p) {
            return ((InterfaceC18328p) value).isInitialized();
        }
        if (value instanceof C18323k) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX INFO: renamed from: i */
    public static Object m24403i(C18316d c18316d, EnumC18336x enumC18336x) throws IOException {
        switch (a.f58900b[enumC18336x.ordinal()]) {
            case 1:
                return Double.valueOf(Double.longBitsToDouble(c18316d.m24365j()));
            case 2:
                return Float.valueOf(Float.intBitsToFloat(c18316d.m24364i()));
            case 3:
                return Long.valueOf(c18316d.m24367l());
            case 4:
                return Long.valueOf(c18316d.m24367l());
            case 5:
                return Integer.valueOf(c18316d.m24366k());
            case 6:
                return Long.valueOf(c18316d.m24365j());
            case 7:
                return Integer.valueOf(c18316d.m24364i());
            case 8:
                return Boolean.valueOf(c18316d.m24367l() != 0);
            case 9:
                int iM24366k = c18316d.m24366k();
                int i10 = c18316d.f58879b;
                int i11 = c18316d.f58881d;
                if (iM24366k > i10 - i11 || iM24366k <= 0) {
                    return iM24366k == 0 ? "" : new String(c18316d.m24363h(iM24366k), C16311C.UTF8_NAME);
                }
                String str = new String(c18316d.f58878a, i11, iM24366k, C16311C.UTF8_NAME);
                c18316d.f58881d += iM24366k;
                return str;
            case 10:
                return c18316d.m24360e();
            case 11:
                return Integer.valueOf(c18316d.m24366k());
            case 12:
                return Integer.valueOf(c18316d.m24364i());
            case 13:
                return Long.valueOf(c18316d.m24365j());
            case 14:
                int iM24366k2 = c18316d.m24366k();
                return Integer.valueOf((-(iM24366k2 & 1)) ^ (iM24366k2 >>> 1));
            case 15:
                long jM24367l = c18316d.m24367l();
                return Long.valueOf((-(jM24367l & 1)) ^ (jM24367l >>> 1));
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX INFO: renamed from: k */
    public static void m24404k(EnumC18336x enumC18336x, Object obj) {
        obj.getClass();
        boolean z10 = true;
        boolean z11 = false;
        switch (a.f58899a[enumC18336x.m24447a().ordinal()]) {
            case 1:
                z11 = obj instanceof Integer;
                break;
            case 2:
                z11 = obj instanceof Long;
                break;
            case 3:
                z11 = obj instanceof Float;
                break;
            case 4:
                z11 = obj instanceof Double;
                break;
            case 5:
                z11 = obj instanceof Boolean;
                break;
            case 6:
                z11 = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof AbstractC18315c) && !(obj instanceof byte[])) {
                    z10 = false;
                }
                z11 = z10;
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof C18321i.a)) {
                    z10 = false;
                }
                z11 = z10;
                break;
            case 9:
                if (!(obj instanceof InterfaceC18328p) && !(obj instanceof C18323k)) {
                    z10 = false;
                }
                z11 = z10;
                break;
        }
        if (!z11) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m24405l(C18317e c18317e, EnumC18336x enumC18336x, int i10, Object obj) throws IOException {
        if (enumC18336x == EnumC18336x.GROUP) {
            c18317e.m24398x(i10, 3);
            ((InterfaceC18328p) obj).mo10459a(c18317e);
            c18317e.m24398x(i10, 4);
        }
        c18317e.m24398x(i10, enumC18336x.m24448e());
        switch (a.f58900b[enumC18336x.ordinal()]) {
            case 1:
                double dDoubleValue = ((Double) obj).doubleValue();
                c18317e.getClass();
                c18317e.m24395u(Double.doubleToRawLongBits(dDoubleValue));
                break;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                c18317e.getClass();
                c18317e.m24394t(Float.floatToRawIntBits(fFloatValue));
                break;
            case 3:
                c18317e.m24397w(((Long) obj).longValue());
                break;
            case 4:
                c18317e.m24397w(((Long) obj).longValue());
                break;
            case 5:
                c18317e.m24388n(((Integer) obj).intValue());
                break;
            case 6:
                c18317e.m24395u(((Long) obj).longValue());
                break;
            case 7:
                c18317e.m24394t(((Integer) obj).intValue());
                break;
            case 8:
                c18317e.m24391q(((Boolean) obj).booleanValue() ? 1 : 0);
                break;
            case 9:
                c18317e.getClass();
                byte[] bytes = ((String) obj).getBytes(C16311C.UTF8_NAME);
                c18317e.m24396v(bytes.length);
                c18317e.m24393s(bytes);
                break;
            case 10:
                if (!(obj instanceof AbstractC18315c)) {
                    byte[] bArr = (byte[]) obj;
                    c18317e.getClass();
                    c18317e.m24396v(bArr.length);
                    c18317e.m24393s(bArr);
                } else {
                    AbstractC18315c abstractC18315c = (AbstractC18315c) obj;
                    c18317e.getClass();
                    c18317e.m24396v(abstractC18315c.size());
                    c18317e.m24392r(abstractC18315c);
                }
                break;
            case 11:
                c18317e.m24396v(((Integer) obj).intValue());
                break;
            case 12:
                c18317e.m24394t(((Integer) obj).intValue());
                break;
            case 13:
                c18317e.m24395u(((Long) obj).longValue());
                break;
            case 14:
                int iIntValue = ((Integer) obj).intValue();
                c18317e.m24396v((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 15:
                long jLongValue = ((Long) obj).longValue();
                c18317e.m24397w((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 16:
                c18317e.getClass();
                ((InterfaceC18328p) obj).mo10459a(c18317e);
                break;
            case 17:
                c18317e.m24390p((InterfaceC18328p) obj);
                break;
            case 18:
                if (!(obj instanceof C18321i.a)) {
                    c18317e.m24388n(((Integer) obj).intValue());
                } else {
                    c18317e.m24388n(((C18321i.a) obj).getNumber());
                }
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m24406a(AbstractC18320h.e eVar, Object obj) {
        List arrayList;
        if (!eVar.f58910c) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        m24404k(eVar.f58909b, obj);
        Object objM24408e = m24408e(eVar);
        if (objM24408e == null) {
            arrayList = new ArrayList();
            this.f58896a.m24444f(eVar, arrayList);
        } else {
            arrayList = (List) objM24408e;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C18319g<FieldDescriptorType> clone() {
        C18332t c18332t;
        C18319g<FieldDescriptorType> c18319g = new C18319g<>();
        int i10 = 0;
        while (true) {
            c18332t = this.f58896a;
            if (i10 >= c18332t.f58943b.size()) {
                break;
            }
            C18333u<K, V>.b bVar = c18332t.f58943b.get(i10);
            c18319g.m24411j((b) bVar.getKey(), bVar.getValue());
            i10++;
        }
        for (Map.Entry<Object, Object> entry : c18332t.m24442c()) {
            c18319g.m24411j((b) entry.getKey(), entry.getValue());
        }
        c18319g.f58898c = this.f58898c;
        return c18319g;
    }

    /* JADX INFO: renamed from: e */
    public final Object m24408e(FieldDescriptorType fielddescriptortype) {
        Object obj = this.f58896a.get(fielddescriptortype);
        return obj instanceof C18323k ? ((C18323k) obj).m24431a() : obj;
    }

    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: g */
    public final void m24409g() {
        if (this.f58897b) {
            return;
        }
        C18332t c18332t = this.f58896a;
        if (!c18332t.f58945d) {
            for (int i10 = 0; i10 < c18332t.f58943b.size(); i10++) {
                C18333u<K, V>.b bVar = c18332t.f58943b.get(i10);
                if (((b) bVar.getKey()).mo24413i()) {
                    bVar.setValue(Collections.unmodifiableList((List) bVar.getValue()));
                }
            }
            for (Map.Entry<Object, Object> entry : c18332t.m24442c()) {
                if (((b) entry.getKey()).mo24413i()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        if (!c18332t.f58945d) {
            c18332t.f58944c = c18332t.f58944c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(c18332t.f58944c);
            c18332t.f58945d = true;
        }
        this.f58897b = true;
    }

    /* JADX INFO: renamed from: h */
    public final void m24410h(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof C18323k) {
            value = ((C18323k) value).m24431a();
        }
        boolean zMo24413i = key.mo24413i();
        C18332t c18332t = this.f58896a;
        if (zMo24413i) {
            Object objM24408e = m24408e(key);
            if (objM24408e == null) {
                objM24408e = new ArrayList();
            }
            for (Object obj : (List) value) {
                List list = (List) objM24408e;
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    obj = bArr2;
                }
                list.add(obj);
            }
            c18332t.m24444f(key, objM24408e);
            return;
        }
        if (key.mo24412h() != EnumC18337y.MESSAGE) {
            if (value instanceof byte[]) {
                byte[] bArr3 = (byte[]) value;
                byte[] bArr4 = new byte[bArr3.length];
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                value = bArr4;
            }
            c18332t.m24444f(key, value);
            return;
        }
        Object objM24408e2 = m24408e(key);
        if (objM24408e2 != null) {
            c18332t.m24444f(key, key.mo24416m(((InterfaceC18328p) objM24408e2).toBuilder(), (InterfaceC18328p) value).build());
            return;
        }
        if (value instanceof byte[]) {
            byte[] bArr5 = (byte[]) value;
            byte[] bArr6 = new byte[bArr5.length];
            System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
            value = bArr6;
        }
        c18332t.m24444f(key, value);
    }

    /* JADX INFO: renamed from: j */
    public final void m24411j(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.mo24413i()) {
            m24404k(fielddescriptortype.mo24414j(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m24404k(fielddescriptortype.mo24414j(), it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof C18323k) {
            this.f58898c = true;
        }
        this.f58896a.m24444f(fielddescriptortype, obj);
    }

    public C18319g(int i10) {
        m24409g();
    }
}
