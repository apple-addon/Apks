package p109ej;

import com.google.android.exoplayer2.C;
import ej.g.b;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g<FieldDescriptorType extends b<FieldDescriptorType>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f57374d = new g(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f57376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f57377c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f57375a = new t(16);

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f57379b;

        static {
            int[] iArr = new int[x.values().length];
            f57379b = iArr;
            try {
                iArr[x.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57379b[x.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f57379b[x.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f57379b[x.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f57379b[x.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f57379b[x.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f57379b[x.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f57379b[x.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f57379b[x.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f57379b[x.BYTES.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f57379b[x.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f57379b[x.SFIXED32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f57379b[x.SFIXED64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f57379b[x.SINT32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f57379b[x.SINT64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f57379b[x.GROUP.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f57379b[x.MESSAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f57379b[x.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[y.values().length];
            f57378a = iArr2;
            try {
                iArr2[y.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f57378a[y.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f57378a[y.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f57378a[y.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f57378a[y.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f57378a[y.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f57378a[y.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f57378a[y.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f57378a[y.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<T extends b<T>> extends Comparable<T> {
        int getNumber();

        y h();

        boolean i();

        x j();

        boolean k();

        h.b m(p.a aVar, p pVar);
    }

    public g() {
    }

    public static int c(x xVar, Object obj) {
        int iF;
        int size;
        switch (a.f57379b[xVar.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                return 8;
            case 2:
                ((Float) obj).getClass();
                return 4;
            case 3:
                return e.g(((Long) obj).longValue());
            case 4:
                return e.g(((Long) obj).longValue());
            case 5:
                return e.c(((Integer) obj).intValue());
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
                    byte[] bytes = ((String) obj).getBytes(C.UTF8_NAME);
                    return e.f(bytes.length) + bytes.length;
                } catch (UnsupportedEncodingException e10) {
                    throw new RuntimeException("UTF-8 not supported.", e10);
                }
            case 10:
                if (!(obj instanceof c)) {
                    byte[] bArr = (byte[]) obj;
                    return e.f(bArr.length) + bArr.length;
                }
                c cVar = (c) obj;
                iF = e.f(cVar.size());
                size = cVar.size();
                break;
                break;
            case 11:
                return e.f(((Integer) obj).intValue());
            case 12:
                ((Integer) obj).getClass();
                return 4;
            case 13:
                ((Long) obj).getClass();
                return 8;
            case 14:
                int iIntValue = ((Integer) obj).intValue();
                return e.f((iIntValue >> 31) ^ (iIntValue << 1));
            case 15:
                long jLongValue = ((Long) obj).longValue();
                return e.g((jLongValue >> 63) ^ (jLongValue << 1));
            case 16:
                return ((p) obj).getSerializedSize();
            case 17:
                if (!(obj instanceof k)) {
                    return e.e((p) obj);
                }
                k kVar = (k) obj;
                kVar.getClass();
                iF = kVar.f57399a.getSerializedSize();
                size = e.f(iF);
                break;
                break;
            case 18:
                return obj instanceof i.a ? e.c(((i.a) obj).getNumber()) : e.c(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return size + iF;
    }

    public static int d(b<?> bVar, Object obj) {
        int iH;
        int iC;
        x xVarJ = bVar.j();
        int number = bVar.getNumber();
        if (bVar.i()) {
            int iC2 = 0;
            if (!bVar.k()) {
                for (Object obj2 : (List) obj) {
                    int iH2 = e.h(number);
                    if (xVarJ == x.GROUP) {
                        iH2 *= 2;
                    }
                    iC2 += c(xVarJ, obj2) + iH2;
                }
                return iC2;
            }
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iC2 += c(xVarJ, it.next());
            }
            iH = e.h(number) + iC2;
            iC = e.f(iC2);
        } else {
            iH = e.h(number);
            if (xVarJ == x.GROUP) {
                iH *= 2;
            }
            iC = c(xVarJ, obj);
        }
        return iC + iH;
    }

    public static boolean f(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        if (bVar.h() != y.MESSAGE) {
            return true;
        }
        if (bVar.i()) {
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                if (!((p) it.next()).isInitialized()) {
                    return false;
                }
            }
            return true;
        }
        Object value = entry.getValue();
        if (value instanceof p) {
            return ((p) value).isInitialized();
        }
        if (value instanceof k) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    public static Object i(d dVar, x xVar) throws IOException {
        switch (a.f57379b[xVar.ordinal()]) {
            case 1:
                return Double.valueOf(Double.longBitsToDouble(dVar.j()));
            case 2:
                return Float.valueOf(Float.intBitsToFloat(dVar.i()));
            case 3:
                return Long.valueOf(dVar.l());
            case 4:
                return Long.valueOf(dVar.l());
            case 5:
                return Integer.valueOf(dVar.k());
            case 6:
                return Long.valueOf(dVar.j());
            case 7:
                return Integer.valueOf(dVar.i());
            case 8:
                return Boolean.valueOf(dVar.l() != 0);
            case 9:
                int iK = dVar.k();
                int i10 = dVar.f57358b;
                int i11 = dVar.f57360d;
                if (iK > i10 - i11 || iK <= 0) {
                    return iK == 0 ? "" : new String(dVar.h(iK), C.UTF8_NAME);
                }
                String str = new String(dVar.f57357a, i11, iK, C.UTF8_NAME);
                dVar.f57360d += iK;
                return str;
            case 10:
                return dVar.e();
            case 11:
                return Integer.valueOf(dVar.k());
            case 12:
                return Integer.valueOf(dVar.i());
            case 13:
                return Long.valueOf(dVar.j());
            case 14:
                int iK2 = dVar.k();
                return Integer.valueOf((-(iK2 & 1)) ^ (iK2 >>> 1));
            case 15:
                long jL = dVar.l();
                return Long.valueOf((-(jL & 1)) ^ (jL >>> 1));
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
    public static void k(x xVar, Object obj) {
        obj.getClass();
        boolean z10 = true;
        boolean z11 = false;
        switch (a.f57378a[xVar.a().ordinal()]) {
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
                if (!(obj instanceof c) && !(obj instanceof byte[])) {
                    z10 = false;
                }
                z11 = z10;
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof i.a)) {
                    z10 = false;
                }
                z11 = z10;
                break;
            case 9:
                if (!(obj instanceof p) && !(obj instanceof k)) {
                    z10 = false;
                }
                z11 = z10;
                break;
        }
        if (!z11) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    public static void l(e eVar, x xVar, int i10, Object obj) throws IOException {
        if (xVar == x.GROUP) {
            eVar.x(i10, 3);
            ((p) obj).a(eVar);
            eVar.x(i10, 4);
        }
        eVar.x(i10, xVar.e());
        switch (a.f57379b[xVar.ordinal()]) {
            case 1:
                double dDoubleValue = ((Double) obj).doubleValue();
                eVar.getClass();
                eVar.u(Double.doubleToRawLongBits(dDoubleValue));
                break;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                eVar.getClass();
                eVar.t(Float.floatToRawIntBits(fFloatValue));
                break;
            case 3:
                eVar.w(((Long) obj).longValue());
                break;
            case 4:
                eVar.w(((Long) obj).longValue());
                break;
            case 5:
                eVar.n(((Integer) obj).intValue());
                break;
            case 6:
                eVar.u(((Long) obj).longValue());
                break;
            case 7:
                eVar.t(((Integer) obj).intValue());
                break;
            case 8:
                eVar.q(((Boolean) obj).booleanValue() ? 1 : 0);
                break;
            case 9:
                eVar.getClass();
                byte[] bytes = ((String) obj).getBytes(C.UTF8_NAME);
                eVar.v(bytes.length);
                eVar.s(bytes);
                break;
            case 10:
                if (!(obj instanceof c)) {
                    byte[] bArr = (byte[]) obj;
                    eVar.getClass();
                    eVar.v(bArr.length);
                    eVar.s(bArr);
                } else {
                    c cVar = (c) obj;
                    eVar.getClass();
                    eVar.v(cVar.size());
                    eVar.r(cVar);
                }
                break;
            case 11:
                eVar.v(((Integer) obj).intValue());
                break;
            case 12:
                eVar.t(((Integer) obj).intValue());
                break;
            case 13:
                eVar.u(((Long) obj).longValue());
                break;
            case 14:
                int iIntValue = ((Integer) obj).intValue();
                eVar.v((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 15:
                long jLongValue = ((Long) obj).longValue();
                eVar.w((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 16:
                eVar.getClass();
                ((p) obj).a(eVar);
                break;
            case 17:
                eVar.p((p) obj);
                break;
            case 18:
                if (!(obj instanceof i.a)) {
                    eVar.n(((Integer) obj).intValue());
                } else {
                    eVar.n(((i.a) obj).getNumber());
                }
                break;
        }
    }

    public final void a(h.e eVar, Object obj) {
        List arrayList;
        if (!eVar.f57389c) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        k(eVar.f57388b, obj);
        Object objE = e(eVar);
        if (objE == null) {
            arrayList = new ArrayList();
            this.f57375a.f(eVar, arrayList);
        } else {
            arrayList = (List) objE;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final g<FieldDescriptorType> clone() {
        t tVar;
        g<FieldDescriptorType> gVar = new g<>();
        int i10 = 0;
        while (true) {
            tVar = this.f57375a;
            if (i10 >= tVar.f57422b.size()) {
                break;
            }
            u<K, V>.b bVar = tVar.f57422b.get(i10);
            gVar.j((b) bVar.getKey(), bVar.getValue());
            i10++;
        }
        for (Map.Entry<Object, Object> entry : tVar.c()) {
            gVar.j((b) entry.getKey(), entry.getValue());
        }
        gVar.f57377c = this.f57377c;
        return gVar;
    }

    public final Object e(FieldDescriptorType fielddescriptortype) {
        Object obj = this.f57375a.get(fielddescriptortype);
        return obj instanceof k ? ((k) obj).a() : obj;
    }

    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object, java.util.List] */
    public final void g() {
        if (this.f57376b) {
            return;
        }
        t tVar = this.f57375a;
        if (!tVar.f57424d) {
            for (int i10 = 0; i10 < tVar.f57422b.size(); i10++) {
                u<K, V>.b bVar = tVar.f57422b.get(i10);
                if (((b) bVar.getKey()).i()) {
                    bVar.setValue(Collections.unmodifiableList((List) bVar.getValue()));
                }
            }
            for (Map.Entry<Object, Object> entry : tVar.c()) {
                if (((b) entry.getKey()).i()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        if (!tVar.f57424d) {
            tVar.f57423c = tVar.f57423c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(tVar.f57423c);
            tVar.f57424d = true;
        }
        this.f57376b = true;
    }

    public final void h(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof k) {
            value = ((k) value).a();
        }
        boolean zI = key.i();
        t tVar = this.f57375a;
        if (zI) {
            Object objE = e(key);
            if (objE == null) {
                objE = new ArrayList();
            }
            for (Object obj : (List) value) {
                List list = (List) objE;
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    obj = bArr2;
                }
                list.add(obj);
            }
            tVar.f(key, objE);
            return;
        }
        if (key.h() != y.MESSAGE) {
            if (value instanceof byte[]) {
                byte[] bArr3 = (byte[]) value;
                byte[] bArr4 = new byte[bArr3.length];
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                value = bArr4;
            }
            tVar.f(key, value);
            return;
        }
        Object objE2 = e(key);
        if (objE2 != null) {
            tVar.f(key, key.m(((p) objE2).toBuilder(), (p) value).build());
            return;
        }
        if (value instanceof byte[]) {
            byte[] bArr5 = (byte[]) value;
            byte[] bArr6 = new byte[bArr5.length];
            System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
            value = bArr6;
        }
        tVar.f(key, value);
    }

    public final void j(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.i()) {
            k(fielddescriptortype.j(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                k(fielddescriptortype.j(), it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof k) {
            this.f57377c = true;
        }
        this.f57375a.f(fielddescriptortype, obj);
    }

    public g(int i10) {
        g();
    }
}
