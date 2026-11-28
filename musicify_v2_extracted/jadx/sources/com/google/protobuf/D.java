package com.google.protobuf;

import com.google.android.exoplayer2.util.Log;
import com.google.protobuf.D.c;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D<T extends c<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final D f55636d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E0<T, Object> f55637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f55638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f55639c;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f55640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f55641b;

        static {
            int[] iArr = new int[T0.b.values().length];
            f55641b = iArr;
            try {
                iArr[T0.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55641b[T0.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55641b[T0.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f55641b[T0.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f55641b[T0.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f55641b[T0.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f55641b[T0.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f55641b[T0.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f55641b[T0.b.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f55641b[T0.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f55641b[T0.b.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f55641b[T0.b.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f55641b[T0.b.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f55641b[T0.b.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f55641b[T0.b.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f55641b[T0.b.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f55641b[T0.b.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f55641b[T0.b.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[T0.c.values().length];
            f55640a = iArr2;
            try {
                iArr2[T0.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f55640a[T0.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f55640a[T0.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f55640a[T0.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f55640a[T0.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f55640a[T0.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f55640a[T0.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f55640a[T0.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f55640a[T0.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T extends c<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public D0 f55642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f55643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f55644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f55645d;

        public static Object l(Object obj, boolean z10) {
            if (!(obj instanceof InterfaceC4889g0.a)) {
                return obj;
            }
            InterfaceC4889g0.a aVar = (InterfaceC4889g0.a) obj;
            return z10 ? aVar.buildPartial() : aVar.build();
        }

        public static <T extends c<T>> Object m(T t9, Object obj, boolean z10) {
            if (obj == null || t9.h() != T0.c.MESSAGE) {
                return obj;
            }
            if (!t9.i()) {
                return l(obj, z10);
            }
            if (!(obj instanceof List)) {
                throw new IllegalStateException("Repeated field should contains a List but actually contains type: " + obj.getClass());
            }
            List arrayList = (List) obj;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                Object obj2 = arrayList.get(i10);
                Object objL = l(obj2, z10);
                if (objL != obj2) {
                    if (arrayList == obj) {
                        arrayList = new ArrayList(arrayList);
                    }
                    arrayList.set(i10, objL);
                }
            }
            return arrayList;
        }

        public static void n(D0 d10, boolean z10) {
            for (int i10 = 0; i10 < d10.f55651b.size(); i10++) {
                Map.Entry<Object, Object> entryC = d10.c(i10);
                entryC.setValue(m((c) entryC.getKey(), entryC.getValue(), z10));
            }
            for (Map.Entry<Object, Object> entry : d10.d()) {
                entry.setValue(m((c) entry.getKey(), entry.getValue(), z10));
            }
        }

        public static void q(C4908q.g gVar, Object obj) {
            if (D.o(gVar.j(), obj)) {
                return;
            }
            if (gVar.j().a() != T0.c.MESSAGE || !(obj instanceof InterfaceC4889g0.a)) {
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(gVar.f56419b.f56119c), gVar.j().a(), obj.getClass().getName()));
            }
        }

        public final void a(C4908q.g gVar, Object obj) {
            List arrayList;
            d();
            if (!gVar.i()) {
                throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
            }
            this.f55645d = this.f55645d || (obj instanceof InterfaceC4889g0.a);
            q(gVar, obj);
            Object objF = f(gVar);
            if (objF == null) {
                arrayList = new ArrayList();
                this.f55642a.put(gVar, arrayList);
            } else {
                arrayList = (List) objF;
            }
            arrayList.add(obj);
        }

        public final D<T> b(boolean z10) {
            if (this.f55642a.isEmpty()) {
                return D.f55636d;
            }
            this.f55644c = false;
            D0 d0B = this.f55642a;
            if (this.f55645d) {
                d0B = D.b(d0B, false);
                n(d0B, z10);
            }
            D<T> d10 = new D<>(d0B);
            d10.f55639c = this.f55643b;
            return d10;
        }

        public final void c(C4908q.g gVar) {
            d();
            this.f55642a.remove(gVar);
            if (this.f55642a.isEmpty()) {
                this.f55643b = false;
            }
        }

        public final void d() {
            if (this.f55644c) {
                return;
            }
            this.f55642a = D.b(this.f55642a, true);
            this.f55644c = true;
        }

        public final Map<T, Object> e() {
            if (!this.f55643b) {
                D0 d10 = this.f55642a;
                return d10.f55653d ? d10 : Collections.unmodifiableMap(d10);
            }
            D0 d0B = D.b(this.f55642a, false);
            if (this.f55642a.f55653d) {
                d0B.h();
                return d0B;
            }
            n(d0B, true);
            return d0B;
        }

        public final Object f(T t9) {
            Object obj = this.f55642a.get(t9);
            if (!(obj instanceof N)) {
                return obj;
            }
            N n10 = (N) obj;
            n10.getClass();
            return n10.a(null);
        }

        public final Object g(C4908q.g gVar, int i10) {
            if (!gVar.i()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object objF = f(gVar);
            if (objF != null) {
                return ((List) objF).get(i10);
            }
            throw new IndexOutOfBoundsException();
        }

        public final boolean h(C4908q.g gVar) {
            if (gVar.i()) {
                throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            }
            return this.f55642a.get(gVar) != null;
        }

        public final boolean i() {
            for (int i10 = 0; i10 < this.f55642a.f55651b.size(); i10++) {
                if (!D.n(this.f55642a.c(i10))) {
                    return false;
                }
            }
            Iterator<Map.Entry<Object, Object>> it = this.f55642a.d().iterator();
            while (it.hasNext()) {
                if (!D.n(it.next())) {
                    return false;
                }
            }
            return true;
        }

        public final void j(D<T> d10) {
            E0<T, Object> e10;
            d();
            int i10 = 0;
            while (true) {
                int size = d10.f55637a.f55651b.size();
                e10 = d10.f55637a;
                if (i10 >= size) {
                    break;
                }
                k(e10.c(i10));
                i10++;
            }
            Iterator it = e10.d().iterator();
            while (it.hasNext()) {
                k((Map.Entry) it.next());
            }
        }

        public final void k(Map.Entry<T, Object> entry) {
            T key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof N) {
                N n10 = (N) value;
                n10.getClass();
                value = n10.a(null);
            }
            if (key.i()) {
                List arrayList = (List) f(key);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f55642a.put(key, arrayList);
                }
                Iterator it = ((List) value).iterator();
                while (it.hasNext()) {
                    arrayList.add(D.d(it.next()));
                }
                return;
            }
            if (key.h() != T0.c.MESSAGE) {
                this.f55642a.put(key, D.d(value));
                return;
            }
            Object objF = f(key);
            if (objF == null) {
                this.f55642a.put(key, D.d(value));
            } else if (objF instanceof InterfaceC4889g0.a) {
                key.l((InterfaceC4889g0.a) objF, (InterfaceC4889g0) value);
            } else {
                this.f55642a.put(key, key.l(((InterfaceC4889g0) objF).toBuilder(), (InterfaceC4889g0) value).build());
            }
        }

        public final void o(C4908q.g gVar, Object obj) {
            d();
            if (!gVar.i()) {
                q(gVar, obj);
            } else {
                if (!(obj instanceof List)) {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                ArrayList arrayList = new ArrayList((List) obj);
                for (Object obj2 : arrayList) {
                    q(gVar, obj2);
                    this.f55645d = this.f55645d || (obj2 instanceof InterfaceC4889g0.a);
                }
                obj = arrayList;
            }
            if (obj instanceof N) {
                this.f55643b = true;
            }
            this.f55645d = this.f55645d || (obj instanceof InterfaceC4889g0.a);
            this.f55642a.put(gVar, obj);
        }

        public final void p(C4908q.g gVar, int i10, Object obj) {
            d();
            if (!gVar.i()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            this.f55645d = this.f55645d || (obj instanceof InterfaceC4889g0.a);
            Object objF = f(gVar);
            if (objF == null) {
                throw new IndexOutOfBoundsException();
            }
            q(gVar, obj);
            ((List) objF).set(i10, obj);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c<T extends c<T>> extends Comparable<T> {
        int getNumber();

        T0.c h();

        boolean i();

        T0.b j();

        boolean k();

        InterfaceC4889g0.a l(InterfaceC4889g0.a aVar, InterfaceC4889g0 interfaceC4889g0);
    }

    static {
        D d10 = new D(new D0(0));
        d10.q();
        f55636d = d10;
    }

    public D() {
        this.f55637a = new D0(16);
    }

    public static D0 b(E0 e10, boolean z10) {
        int i10 = E0.f55649h;
        D0 d10 = new D0(16);
        for (int i11 = 0; i11 < e10.f55651b.size(); i11++) {
            c(d10, e10.c(i11), z10);
        }
        Iterator it = e10.d().iterator();
        while (it.hasNext()) {
            c(d10, (Map.Entry) it.next(), z10);
        }
        return d10;
    }

    public static void c(D0 d10, Map.Entry entry, boolean z10) {
        c cVar = (c) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof N) {
            N n10 = (N) value;
            n10.getClass();
            d10.put(cVar, n10.a(null));
        } else if (z10 && (value instanceof List)) {
            d10.put(cVar, new ArrayList((List) value));
        } else {
            d10.put(cVar, value);
        }
    }

    public static Object d(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static int e(T0.b bVar, Object obj) {
        int serializedSize;
        int iS;
        switch (a.f55641b[bVar.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                Logger logger = AbstractC4896k.f55893b;
                return 8;
            case 2:
                ((Float) obj).getClass();
                Logger logger2 = AbstractC4896k.f55893b;
                return 4;
            case 3:
                return AbstractC4896k.u(((Long) obj).longValue());
            case 4:
                return AbstractC4896k.u(((Long) obj).longValue());
            case 5:
                return AbstractC4896k.l(((Integer) obj).intValue());
            case 6:
                ((Long) obj).getClass();
                Logger logger3 = AbstractC4896k.f55893b;
                return 8;
            case 7:
                ((Integer) obj).getClass();
                Logger logger4 = AbstractC4896k.f55893b;
                return 4;
            case 8:
                ((Boolean) obj).getClass();
                Logger logger5 = AbstractC4896k.f55893b;
                return 1;
            case 9:
                Logger logger6 = AbstractC4896k.f55893b;
                return ((InterfaceC4889g0) obj).getSerializedSize();
            case 10:
                if (obj instanceof N) {
                    return AbstractC4896k.n((N) obj);
                }
                Logger logger7 = AbstractC4896k.f55893b;
                serializedSize = ((InterfaceC4889g0) obj).getSerializedSize();
                iS = AbstractC4896k.s(serializedSize);
                break;
            case 11:
                return obj instanceof AbstractC4890h ? AbstractC4896k.d((AbstractC4890h) obj) : AbstractC4896k.p((String) obj);
            case 12:
                if (obj instanceof AbstractC4890h) {
                    return AbstractC4896k.d((AbstractC4890h) obj);
                }
                Logger logger8 = AbstractC4896k.f55893b;
                serializedSize = ((byte[]) obj).length;
                iS = AbstractC4896k.s(serializedSize);
                break;
            case 13:
                return AbstractC4896k.s(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                Logger logger9 = AbstractC4896k.f55893b;
                return 4;
            case 15:
                ((Long) obj).getClass();
                Logger logger10 = AbstractC4896k.f55893b;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return AbstractC4896k.s((iIntValue >> 31) ^ (iIntValue << 1));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return AbstractC4896k.u((jLongValue >> 63) ^ (jLongValue << 1));
            case 18:
                return obj instanceof K.c ? AbstractC4896k.l(((K.c) obj).getNumber()) : AbstractC4896k.l(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iS + serializedSize;
    }

    public static int f(c<?> cVar, Object obj) {
        int iQ;
        int iE;
        T0.b bVarJ = cVar.j();
        int number = cVar.getNumber();
        if (cVar.i()) {
            int iE2 = 0;
            if (!cVar.k()) {
                for (Object obj2 : (List) obj) {
                    int iQ2 = AbstractC4896k.q(number);
                    if (bVarJ == T0.b.GROUP) {
                        iQ2 *= 2;
                    }
                    iE2 += e(bVarJ, obj2) + iQ2;
                }
                return iE2;
            }
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iE2 += e(bVarJ, it.next());
            }
            iQ = AbstractC4896k.q(number) + iE2;
            iE = AbstractC4896k.s(iE2);
        } else {
            iQ = AbstractC4896k.q(number);
            if (bVarJ == T0.b.GROUP) {
                iQ *= 2;
            }
            iE = e(bVarJ, obj);
        }
        return iE + iQ;
    }

    public static int j(Map.Entry entry) {
        c cVar = (c) entry.getKey();
        Object value = entry.getValue();
        if (cVar.h() != T0.c.MESSAGE || cVar.i() || cVar.k()) {
            return f(cVar, value);
        }
        if (!(value instanceof N)) {
            int number = ((c) entry.getKey()).getNumber();
            return AbstractC4896k.o(3, (InterfaceC4889g0) value) + AbstractC4896k.r(2, number) + (AbstractC4896k.q(1) * 2);
        }
        int number2 = ((c) entry.getKey()).getNumber();
        return AbstractC4896k.n((N) value) + AbstractC4896k.q(3) + AbstractC4896k.r(2, number2) + (AbstractC4896k.q(1) * 2);
    }

    public static <T extends c<T>> boolean n(Map.Entry<T, Object> entry) {
        boolean zIsInitialized;
        T key = entry.getKey();
        if (key.h() == T0.c.MESSAGE) {
            if (!key.i()) {
                Object value = entry.getValue();
                if (value instanceof InterfaceC4891h0) {
                    return ((InterfaceC4891h0) value).isInitialized();
                }
                if (value instanceof N) {
                    return true;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            for (Object obj : (List) entry.getValue()) {
                if (obj instanceof InterfaceC4891h0) {
                    zIsInitialized = ((InterfaceC4891h0) obj).isInitialized();
                } else {
                    if (!(obj instanceof N)) {
                        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                    }
                    zIsInitialized = true;
                }
                if (!zIsInitialized) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean o(T0.b bVar, Object obj) {
        Charset charset = K.f55772a;
        obj.getClass();
        switch (a.f55640a[bVar.a().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof AbstractC4890h) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof K.c);
            case 9:
                return (obj instanceof InterfaceC4889g0) || (obj instanceof N);
            default:
                return false;
        }
    }

    public static void t(c cVar, Object obj) {
        if (!o(cVar.j(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(cVar.getNumber()), cVar.j().a(), obj.getClass().getName()));
        }
    }

    public static void u(AbstractC4896k abstractC4896k, T0.b bVar, int i10, Object obj) throws IOException {
        if (bVar != T0.b.GROUP) {
            abstractC4896k.Q(i10, bVar.e());
            v(abstractC4896k, bVar, obj);
        } else {
            abstractC4896k.Q(i10, 3);
            ((InterfaceC4889g0) obj).writeTo(abstractC4896k);
            abstractC4896k.Q(i10, 4);
        }
    }

    public static void v(AbstractC4896k abstractC4896k, T0.b bVar, Object obj) throws IOException {
        switch (a.f55641b[bVar.ordinal()]) {
            case 1:
                double dDoubleValue = ((Double) obj).doubleValue();
                abstractC4896k.getClass();
                abstractC4896k.F(Double.doubleToRawLongBits(dDoubleValue));
                break;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                abstractC4896k.getClass();
                abstractC4896k.D(Float.floatToRawIntBits(fFloatValue));
                break;
            case 3:
                abstractC4896k.U(((Long) obj).longValue());
                break;
            case 4:
                abstractC4896k.U(((Long) obj).longValue());
                break;
            case 5:
                abstractC4896k.I(((Integer) obj).intValue());
                break;
            case 6:
                abstractC4896k.F(((Long) obj).longValue());
                break;
            case 7:
                abstractC4896k.D(((Integer) obj).intValue());
                break;
            case 8:
                abstractC4896k.w(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 9:
                abstractC4896k.getClass();
                ((InterfaceC4889g0) obj).writeTo(abstractC4896k);
                break;
            case 10:
                abstractC4896k.L((InterfaceC4889g0) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC4890h)) {
                    abstractC4896k.P((String) obj);
                } else {
                    abstractC4896k.A((AbstractC4890h) obj);
                }
                break;
            case 12:
                if (!(obj instanceof AbstractC4890h)) {
                    byte[] bArr = (byte[]) obj;
                    abstractC4896k.getClass();
                    abstractC4896k.y(bArr.length, bArr);
                } else {
                    abstractC4896k.A((AbstractC4890h) obj);
                }
                break;
            case 13:
                abstractC4896k.S(((Integer) obj).intValue());
                break;
            case 14:
                abstractC4896k.D(((Integer) obj).intValue());
                break;
            case 15:
                abstractC4896k.F(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                abstractC4896k.S((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                abstractC4896k.U((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 18:
                if (!(obj instanceof K.c)) {
                    abstractC4896k.I(((Integer) obj).intValue());
                } else {
                    abstractC4896k.I(((K.c) obj).getNumber());
                }
                break;
        }
    }

    public static void w(c<?> cVar, Object obj, AbstractC4896k abstractC4896k) throws IOException {
        T0.b bVarJ = cVar.j();
        int number = cVar.getNumber();
        if (!cVar.i()) {
            if (!(obj instanceof N)) {
                u(abstractC4896k, bVarJ, number, obj);
                return;
            }
            N n10 = (N) obj;
            n10.getClass();
            u(abstractC4896k, bVarJ, number, n10.a(null));
            return;
        }
        List list = (List) obj;
        if (!cVar.k()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                u(abstractC4896k, bVarJ, number, it.next());
            }
            return;
        }
        abstractC4896k.Q(number, 2);
        Iterator it2 = list.iterator();
        int iE = 0;
        while (it2.hasNext()) {
            iE += e(bVarJ, it2.next());
        }
        abstractC4896k.S(iE);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            v(abstractC4896k, bVarJ, it3.next());
        }
    }

    public static void x(Map.Entry entry, AbstractC4896k abstractC4896k) throws IOException {
        c cVar = (c) entry.getKey();
        if (cVar.h() != T0.c.MESSAGE || cVar.i() || cVar.k()) {
            w(cVar, entry.getValue(), abstractC4896k);
            return;
        }
        Object value = entry.getValue();
        if (value instanceof N) {
            N n10 = (N) value;
            n10.getClass();
            value = n10.a(null);
        }
        abstractC4896k.M(((c) entry.getKey()).getNumber(), (InterfaceC4889g0) value);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final D<T> clone() {
        E0<T, Object> e10;
        D<T> d10 = new D<>();
        int i10 = 0;
        while (true) {
            e10 = this.f55637a;
            if (i10 >= e10.f55651b.size()) {
                break;
            }
            Map.Entry<K, Object> entryC = e10.c(i10);
            d10.s((c) entryC.getKey(), entryC.getValue());
            i10++;
        }
        Iterator it = e10.d().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            d10.s((c) entry.getKey(), entry.getValue());
        }
        d10.f55639c = this.f55639c;
        return d10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof D) {
            return this.f55637a.equals(((D) obj).f55637a);
        }
        return false;
    }

    public final Map<T, Object> g() {
        boolean z10 = this.f55639c;
        E0<T, Object> e10 = this.f55637a;
        if (!z10) {
            return e10.f55653d ? e10 : Collections.unmodifiableMap(e10);
        }
        D0 d0B = b(e10, false);
        if (e10.f55653d) {
            d0B.h();
        }
        return d0B;
    }

    public final Object h(T t9) {
        Object obj = this.f55637a.get(t9);
        if (!(obj instanceof N)) {
            return obj;
        }
        N n10 = (N) obj;
        n10.getClass();
        return n10.a(null);
    }

    public final int hashCode() {
        return this.f55637a.hashCode();
    }

    public final int i() {
        E0<T, Object> e10;
        int i10 = 0;
        int iJ = 0;
        while (true) {
            e10 = this.f55637a;
            if (i10 >= e10.f55651b.size()) {
                break;
            }
            iJ += j(e10.c(i10));
            i10++;
        }
        Iterator it = e10.d().iterator();
        while (it.hasNext()) {
            iJ += j((Map.Entry) it.next());
        }
        return iJ;
    }

    public final int k() {
        E0<T, Object> e10;
        int i10 = 0;
        int iF = 0;
        while (true) {
            e10 = this.f55637a;
            if (i10 >= e10.f55651b.size()) {
                break;
            }
            Map.Entry<K, Object> entryC = e10.c(i10);
            iF += f((c) entryC.getKey(), entryC.getValue());
            i10++;
        }
        Iterator it = e10.d().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iF += f((c) entry.getKey(), entry.getValue());
        }
        return iF;
    }

    public final boolean l(C4908q.g gVar) {
        if (gVar.i()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f55637a.get(gVar) != null;
    }

    public final boolean m() {
        int i10 = 0;
        while (true) {
            E0<T, Object> e10 = this.f55637a;
            if (i10 >= e10.f55651b.size()) {
                Iterator it = e10.d().iterator();
                while (it.hasNext()) {
                    if (!n((Map.Entry) it.next())) {
                        return false;
                    }
                }
                return true;
            }
            if (!n(e10.c(i10))) {
                return false;
            }
            i10++;
        }
    }

    public final Iterator<Map.Entry<T, Object>> p() {
        boolean z10 = this.f55639c;
        E0<T, Object> e10 = this.f55637a;
        return z10 ? new N.b(((E0.f) e10.entrySet()).iterator()) : ((E0.f) e10.entrySet()).iterator();
    }

    public final void q() {
        if (this.f55638b) {
            return;
        }
        int i10 = 0;
        while (true) {
            E0<T, Object> e10 = this.f55637a;
            if (i10 >= e10.f55651b.size()) {
                e10.h();
                this.f55638b = true;
                return;
            }
            Map.Entry<K, Object> entryC = e10.c(i10);
            if (entryC.getValue() instanceof H) {
                H h3 = (H) entryC.getValue();
                h3.getClass();
                v0 v0Var = v0.f56475c;
                v0Var.getClass();
                v0Var.a(h3.getClass()).b(h3);
                h3.f55697a &= Log.LOG_LEVEL_OFF;
            }
            i10++;
        }
    }

    public final void r(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof N) {
            N n10 = (N) value;
            n10.getClass();
            value = n10.a(null);
        }
        boolean zI = key.i();
        E0<T, Object> e10 = this.f55637a;
        if (zI) {
            Object objH = h(key);
            if (objH == null) {
                objH = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objH).add(d(it.next()));
            }
            e10.put(key, objH);
            return;
        }
        if (key.h() != T0.c.MESSAGE) {
            e10.put(key, d(value));
            return;
        }
        Object objH2 = h(key);
        if (objH2 == null) {
            e10.put(key, d(value));
        } else {
            e10.put(key, key.l(((InterfaceC4889g0) objH2).toBuilder(), (InterfaceC4889g0) value).build());
        }
    }

    public final void s(T t9, Object obj) {
        if (!t9.i()) {
            t(t9, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                t(t9, it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof N) {
            this.f55639c = true;
        }
        this.f55637a.put(t9, obj);
    }

    public D(E0<T, Object> e10) {
        this.f55637a = e10;
        q();
    }
}
