package com.google.protobuf;

import com.google.android.exoplayer2.util.Log;
import com.google.protobuf.C17935D.c;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17935D<T extends c<T>> {

    /* JADX INFO: renamed from: d */
    public static final C17935D f57113d;

    /* JADX INFO: renamed from: a */
    public final C17938E0<T, Object> f57114a;

    /* JADX INFO: renamed from: b */
    public boolean f57115b;

    /* JADX INFO: renamed from: c */
    public boolean f57116c;

    /* JADX INFO: renamed from: com.google.protobuf.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f57117a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f57118b;

        static {
            int[] iArr = new int[C17967T0.b.values().length];
            f57118b = iArr;
            try {
                iArr[C17967T0.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57118b[C17967T0.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f57118b[C17967T0.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f57118b[C17967T0.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f57118b[C17967T0.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f57118b[C17967T0.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f57118b[C17967T0.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f57118b[C17967T0.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f57118b[C17967T0.b.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f57118b[C17967T0.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f57118b[C17967T0.b.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f57118b[C17967T0.b.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f57118b[C17967T0.b.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f57118b[C17967T0.b.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f57118b[C17967T0.b.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f57118b[C17967T0.b.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f57118b[C17967T0.b.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f57118b[C17967T0.b.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[C17967T0.c.values().length];
            f57117a = iArr2;
            try {
                iArr2[C17967T0.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f57117a[C17967T0.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f57117a[C17967T0.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f57117a[C17967T0.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f57117a[C17967T0.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f57117a[C17967T0.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f57117a[C17967T0.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f57117a[C17967T0.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f57117a[C17967T0.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.D$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T extends c<T>> {

        /* JADX INFO: renamed from: a */
        public C17936D0 f57119a;

        /* JADX INFO: renamed from: b */
        public boolean f57120b;

        /* JADX INFO: renamed from: c */
        public boolean f57121c;

        /* JADX INFO: renamed from: d */
        public boolean f57122d;

        /* JADX INFO: renamed from: l */
        public static Object m23178l(Object obj, boolean z10) {
            if (!(obj instanceof InterfaceC17988g0.a)) {
                return obj;
            }
            InterfaceC17988g0.a aVar = (InterfaceC17988g0.a) obj;
            return z10 ? aVar.buildPartial() : aVar.build();
        }

        /* JADX INFO: renamed from: m */
        public static <T extends c<T>> Object m23179m(T t9, Object obj, boolean z10) {
            if (obj == null || t9.mo23195h() != C17967T0.c.MESSAGE) {
                return obj;
            }
            if (!t9.mo23196i()) {
                return m23178l(obj, z10);
            }
            if (!(obj instanceof List)) {
                throw new IllegalStateException("Repeated field should contains a List but actually contains type: " + obj.getClass());
            }
            List arrayList = (List) obj;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                Object obj2 = arrayList.get(i10);
                Object objM23178l = m23178l(obj2, z10);
                if (objM23178l != obj2) {
                    if (arrayList == obj) {
                        arrayList = new ArrayList(arrayList);
                    }
                    arrayList.set(i10, objM23178l);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: n */
        public static void m23180n(C17936D0 c17936d0, boolean z10) {
            for (int i10 = 0; i10 < c17936d0.f57128b.size(); i10++) {
                Map.Entry<Object, Object> entryM23209c = c17936d0.m23209c(i10);
                entryM23209c.setValue(m23179m((c) entryM23209c.getKey(), entryM23209c.getValue(), z10));
            }
            for (Map.Entry<Object, Object> entry : c17936d0.m23210d()) {
                entry.setValue(m23179m((c) entry.getKey(), entry.getValue(), z10));
            }
        }

        /* JADX INFO: renamed from: q */
        public static void m23181q(C18007q.g gVar, Object obj) {
            if (C17935D.m23161o(gVar.mo23197j(), obj)) {
                return;
            }
            if (gVar.mo23197j().m23403a() != C17967T0.c.MESSAGE || !(obj instanceof InterfaceC17988g0.a)) {
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(gVar.f57915b.f57604c), gVar.mo23197j().m23403a(), obj.getClass().getName()));
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m23182a(C18007q.g gVar, Object obj) {
            List arrayList;
            m23185d();
            if (!gVar.mo23196i()) {
                throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
            }
            this.f57122d = this.f57122d || (obj instanceof InterfaceC17988g0.a);
            m23181q(gVar, obj);
            Object objM23187f = m23187f(gVar);
            if (objM23187f == null) {
                arrayList = new ArrayList();
                this.f57119a.put(gVar, arrayList);
            } else {
                arrayList = (List) objM23187f;
            }
            arrayList.add(obj);
        }

        /* JADX INFO: renamed from: b */
        public final C17935D<T> m23183b(boolean z10) {
            if (this.f57119a.isEmpty()) {
                return C17935D.f57113d;
            }
            this.f57121c = false;
            C17936D0 c17936d0M23154b = this.f57119a;
            if (this.f57122d) {
                c17936d0M23154b = C17935D.m23154b(c17936d0M23154b, false);
                m23180n(c17936d0M23154b, z10);
            }
            C17935D<T> c17935d = new C17935D<>(c17936d0M23154b);
            c17935d.f57116c = this.f57120b;
            return c17935d;
        }

        /* JADX INFO: renamed from: c */
        public final void m23184c(C18007q.g gVar) {
            m23185d();
            this.f57119a.remove(gVar);
            if (this.f57119a.isEmpty()) {
                this.f57120b = false;
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m23185d() {
            if (this.f57121c) {
                return;
            }
            this.f57119a = C17935D.m23154b(this.f57119a, true);
            this.f57121c = true;
        }

        /* JADX INFO: renamed from: e */
        public final Map<T, Object> m23186e() {
            if (!this.f57120b) {
                C17936D0 c17936d0 = this.f57119a;
                return c17936d0.f57130d ? c17936d0 : Collections.unmodifiableMap(c17936d0);
            }
            C17936D0 c17936d0M23154b = C17935D.m23154b(this.f57119a, false);
            if (this.f57119a.f57130d) {
                c17936d0M23154b.mo23200h();
                return c17936d0M23154b;
            }
            m23180n(c17936d0M23154b, true);
            return c17936d0M23154b;
        }

        /* JADX INFO: renamed from: f */
        public final Object m23187f(T t9) {
            Object obj = this.f57119a.get(t9);
            if (!(obj instanceof C17955N)) {
                return obj;
            }
            C17955N c17955n = (C17955N) obj;
            c17955n.getClass();
            return c17955n.m23333a(null);
        }

        /* JADX INFO: renamed from: g */
        public final Object m23188g(C18007q.g gVar, int i10) {
            if (!gVar.mo23196i()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object objM23187f = m23187f(gVar);
            if (objM23187f != null) {
                return ((List) objM23187f).get(i10);
            }
            throw new IndexOutOfBoundsException();
        }

        /* JADX INFO: renamed from: h */
        public final boolean m23189h(C18007q.g gVar) {
            if (gVar.mo23196i()) {
                throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            }
            return this.f57119a.get(gVar) != null;
        }

        /* JADX INFO: renamed from: i */
        public final boolean m23190i() {
            for (int i10 = 0; i10 < this.f57119a.f57128b.size(); i10++) {
                if (!C17935D.m23160n(this.f57119a.m23209c(i10))) {
                    return false;
                }
            }
            Iterator<Map.Entry<Object, Object>> it = this.f57119a.m23210d().iterator();
            while (it.hasNext()) {
                if (!C17935D.m23160n(it.next())) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: j */
        public final void m23191j(C17935D<T> c17935d) {
            C17938E0<T, Object> c17938e0;
            m23185d();
            int i10 = 0;
            while (true) {
                int size = c17935d.f57114a.f57128b.size();
                c17938e0 = c17935d.f57114a;
                if (i10 >= size) {
                    break;
                }
                m23192k(c17938e0.m23209c(i10));
                i10++;
            }
            Iterator it = c17938e0.m23210d().iterator();
            while (it.hasNext()) {
                m23192k((Map.Entry) it.next());
            }
        }

        /* JADX INFO: renamed from: k */
        public final void m23192k(Map.Entry<T, Object> entry) {
            T key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof C17955N) {
                C17955N c17955n = (C17955N) value;
                c17955n.getClass();
                value = c17955n.m23333a(null);
            }
            if (key.mo23196i()) {
                List arrayList = (List) m23187f(key);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f57119a.put(key, arrayList);
                }
                Iterator it = ((List) value).iterator();
                while (it.hasNext()) {
                    arrayList.add(C17935D.m23156d(it.next()));
                }
                return;
            }
            if (key.mo23195h() != C17967T0.c.MESSAGE) {
                this.f57119a.put(key, C17935D.m23156d(value));
                return;
            }
            Object objM23187f = m23187f(key);
            if (objM23187f == null) {
                this.f57119a.put(key, C17935D.m23156d(value));
            } else if (objM23187f instanceof InterfaceC17988g0.a) {
                key.mo23199l((InterfaceC17988g0.a) objM23187f, (InterfaceC17988g0) value);
            } else {
                this.f57119a.put(key, key.mo23199l(((InterfaceC17988g0) objM23187f).toBuilder(), (InterfaceC17988g0) value).build());
            }
        }

        /* JADX INFO: renamed from: o */
        public final void m23193o(C18007q.g gVar, Object obj) {
            m23185d();
            if (!gVar.mo23196i()) {
                m23181q(gVar, obj);
            } else {
                if (!(obj instanceof List)) {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                ArrayList arrayList = new ArrayList((List) obj);
                for (Object obj2 : arrayList) {
                    m23181q(gVar, obj2);
                    this.f57122d = this.f57122d || (obj2 instanceof InterfaceC17988g0.a);
                }
                obj = arrayList;
            }
            if (obj instanceof C17955N) {
                this.f57120b = true;
            }
            this.f57122d = this.f57122d || (obj instanceof InterfaceC17988g0.a);
            this.f57119a.put(gVar, obj);
        }

        /* JADX INFO: renamed from: p */
        public final void m23194p(C18007q.g gVar, int i10, Object obj) {
            m23185d();
            if (!gVar.mo23196i()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            this.f57122d = this.f57122d || (obj instanceof InterfaceC17988g0.a);
            Object objM23187f = m23187f(gVar);
            if (objM23187f == null) {
                throw new IndexOutOfBoundsException();
            }
            m23181q(gVar, obj);
            ((List) objM23187f).set(i10, obj);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.D$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c<T extends c<T>> extends Comparable<T> {
        int getNumber();

        /* JADX INFO: renamed from: h */
        C17967T0.c mo23195h();

        /* JADX INFO: renamed from: i */
        boolean mo23196i();

        /* JADX INFO: renamed from: j */
        C17967T0.b mo23197j();

        /* JADX INFO: renamed from: k */
        boolean mo23198k();

        /* JADX INFO: renamed from: l */
        InterfaceC17988g0.a mo23199l(InterfaceC17988g0.a aVar, InterfaceC17988g0 interfaceC17988g0);
    }

    static {
        C17935D c17935d = new C17935D(new C17936D0(0));
        c17935d.m23175q();
        f57113d = c17935d;
    }

    public C17935D() {
        this.f57114a = new C17936D0(16);
    }

    /* JADX INFO: renamed from: b */
    public static C17936D0 m23154b(C17938E0 c17938e0, boolean z10) {
        int i10 = C17938E0.f57126h;
        C17936D0 c17936d0 = new C17936D0(16);
        for (int i11 = 0; i11 < c17938e0.f57128b.size(); i11++) {
            m23155c(c17936d0, c17938e0.m23209c(i11), z10);
        }
        Iterator it = c17938e0.m23210d().iterator();
        while (it.hasNext()) {
            m23155c(c17936d0, (Map.Entry) it.next(), z10);
        }
        return c17936d0;
    }

    /* JADX INFO: renamed from: c */
    public static void m23155c(C17936D0 c17936d0, Map.Entry entry, boolean z10) {
        c cVar = (c) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof C17955N) {
            C17955N c17955n = (C17955N) value;
            c17955n.getClass();
            c17936d0.put(cVar, c17955n.m23333a(null));
        } else if (z10 && (value instanceof List)) {
            c17936d0.put(cVar, new ArrayList((List) value));
        } else {
            c17936d0.put(cVar, value);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Object m23156d(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: e */
    public static int m23157e(C17967T0.b bVar, Object obj) {
        int serializedSize;
        int iM23576s;
        switch (a.f57118b[bVar.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                Logger logger = AbstractC17995k.f57373b;
                return 8;
            case 2:
                ((Float) obj).getClass();
                Logger logger2 = AbstractC17995k.f57373b;
                return 4;
            case 3:
                return AbstractC17995k.m23578u(((Long) obj).longValue());
            case 4:
                return AbstractC17995k.m23578u(((Long) obj).longValue());
            case 5:
                return AbstractC17995k.m23569l(((Integer) obj).intValue());
            case 6:
                ((Long) obj).getClass();
                Logger logger3 = AbstractC17995k.f57373b;
                return 8;
            case 7:
                ((Integer) obj).getClass();
                Logger logger4 = AbstractC17995k.f57373b;
                return 4;
            case 8:
                ((Boolean) obj).getClass();
                Logger logger5 = AbstractC17995k.f57373b;
                return 1;
            case 9:
                Logger logger6 = AbstractC17995k.f57373b;
                return ((InterfaceC17988g0) obj).getSerializedSize();
            case 10:
                if (obj instanceof C17955N) {
                    return AbstractC17995k.m23571n((C17955N) obj);
                }
                Logger logger7 = AbstractC17995k.f57373b;
                serializedSize = ((InterfaceC17988g0) obj).getSerializedSize();
                iM23576s = AbstractC17995k.m23576s(serializedSize);
                break;
            case 11:
                return obj instanceof AbstractC17989h ? AbstractC17995k.m23561d((AbstractC17989h) obj) : AbstractC17995k.m23573p((String) obj);
            case 12:
                if (obj instanceof AbstractC17989h) {
                    return AbstractC17995k.m23561d((AbstractC17989h) obj);
                }
                Logger logger8 = AbstractC17995k.f57373b;
                serializedSize = ((byte[]) obj).length;
                iM23576s = AbstractC17995k.m23576s(serializedSize);
                break;
            case 13:
                return AbstractC17995k.m23576s(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                Logger logger9 = AbstractC17995k.f57373b;
                return 4;
            case 15:
                ((Long) obj).getClass();
                Logger logger10 = AbstractC17995k.f57373b;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return AbstractC17995k.m23576s((iIntValue >> 31) ^ (iIntValue << 1));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return AbstractC17995k.m23578u((jLongValue >> 63) ^ (jLongValue << 1));
            case 18:
                return obj instanceof C17949K.c ? AbstractC17995k.m23569l(((C17949K.c) obj).getNumber()) : AbstractC17995k.m23569l(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iM23576s + serializedSize;
    }

    /* JADX INFO: renamed from: f */
    public static int m23158f(c<?> cVar, Object obj) {
        int iM23574q;
        int iM23157e;
        C17967T0.b bVarMo23197j = cVar.mo23197j();
        int number = cVar.getNumber();
        if (cVar.mo23196i()) {
            int iM23157e2 = 0;
            if (!cVar.mo23198k()) {
                for (Object obj2 : (List) obj) {
                    int iM23574q2 = AbstractC17995k.m23574q(number);
                    if (bVarMo23197j == C17967T0.b.GROUP) {
                        iM23574q2 *= 2;
                    }
                    iM23157e2 += m23157e(bVarMo23197j, obj2) + iM23574q2;
                }
                return iM23157e2;
            }
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iM23157e2 += m23157e(bVarMo23197j, it.next());
            }
            iM23574q = AbstractC17995k.m23574q(number) + iM23157e2;
            iM23157e = AbstractC17995k.m23576s(iM23157e2);
        } else {
            iM23574q = AbstractC17995k.m23574q(number);
            if (bVarMo23197j == C17967T0.b.GROUP) {
                iM23574q *= 2;
            }
            iM23157e = m23157e(bVarMo23197j, obj);
        }
        return iM23157e + iM23574q;
    }

    /* JADX INFO: renamed from: j */
    public static int m23159j(Map.Entry entry) {
        c cVar = (c) entry.getKey();
        Object value = entry.getValue();
        if (cVar.mo23195h() != C17967T0.c.MESSAGE || cVar.mo23196i() || cVar.mo23198k()) {
            return m23158f(cVar, value);
        }
        if (!(value instanceof C17955N)) {
            int number = ((c) entry.getKey()).getNumber();
            return AbstractC17995k.m23572o(3, (InterfaceC17988g0) value) + AbstractC17995k.m23575r(2, number) + (AbstractC17995k.m23574q(1) * 2);
        }
        int number2 = ((c) entry.getKey()).getNumber();
        return AbstractC17995k.m23571n((C17955N) value) + AbstractC17995k.m23574q(3) + AbstractC17995k.m23575r(2, number2) + (AbstractC17995k.m23574q(1) * 2);
    }

    /* JADX INFO: renamed from: n */
    public static <T extends c<T>> boolean m23160n(Map.Entry<T, Object> entry) {
        boolean zIsInitialized;
        T key = entry.getKey();
        if (key.mo23195h() == C17967T0.c.MESSAGE) {
            if (!key.mo23196i()) {
                Object value = entry.getValue();
                if (value instanceof InterfaceC17990h0) {
                    return ((InterfaceC17990h0) value).isInitialized();
                }
                if (value instanceof C17955N) {
                    return true;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            for (Object obj : (List) entry.getValue()) {
                if (obj instanceof InterfaceC17990h0) {
                    zIsInitialized = ((InterfaceC17990h0) obj).isInitialized();
                } else {
                    if (!(obj instanceof C17955N)) {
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

    /* JADX INFO: renamed from: o */
    public static boolean m23161o(C17967T0.b bVar, Object obj) {
        Charset charset = C17949K.f57250a;
        obj.getClass();
        switch (a.f57117a[bVar.m23403a().ordinal()]) {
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
                return (obj instanceof AbstractC17989h) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof C17949K.c);
            case 9:
                return (obj instanceof InterfaceC17988g0) || (obj instanceof C17955N);
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m23162t(c cVar, Object obj) {
        if (!m23161o(cVar.mo23197j(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(cVar.getNumber()), cVar.mo23197j().m23403a(), obj.getClass().getName()));
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m23163u(AbstractC17995k abstractC17995k, C17967T0.b bVar, int i10, Object obj) throws IOException {
        if (bVar != C17967T0.b.GROUP) {
            abstractC17995k.mo23595Q(i10, bVar.m23404e());
            m23164v(abstractC17995k, bVar, obj);
        } else {
            abstractC17995k.mo23595Q(i10, 3);
            ((InterfaceC17988g0) obj).writeTo(abstractC17995k);
            abstractC17995k.mo23595Q(i10, 4);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m23164v(AbstractC17995k abstractC17995k, C17967T0.b bVar, Object obj) throws IOException {
        switch (a.f57118b[bVar.ordinal()]) {
            case 1:
                double dDoubleValue = ((Double) obj).doubleValue();
                abstractC17995k.getClass();
                abstractC17995k.mo23584F(Double.doubleToRawLongBits(dDoubleValue));
                break;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                abstractC17995k.getClass();
                abstractC17995k.mo23582D(Float.floatToRawIntBits(fFloatValue));
                break;
            case 3:
                abstractC17995k.mo23599U(((Long) obj).longValue());
                break;
            case 4:
                abstractC17995k.mo23599U(((Long) obj).longValue());
                break;
            case 5:
                abstractC17995k.mo23587I(((Integer) obj).intValue());
                break;
            case 6:
                abstractC17995k.mo23584F(((Long) obj).longValue());
                break;
            case 7:
                abstractC17995k.mo23582D(((Integer) obj).intValue());
                break;
            case 8:
                abstractC17995k.mo23601w(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 9:
                abstractC17995k.getClass();
                ((InterfaceC17988g0) obj).writeTo(abstractC17995k);
                break;
            case 10:
                abstractC17995k.mo23590L((InterfaceC17988g0) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC17989h)) {
                    abstractC17995k.mo23594P((String) obj);
                } else {
                    abstractC17995k.mo23579A((AbstractC17989h) obj);
                }
                break;
            case 12:
                if (!(obj instanceof AbstractC17989h)) {
                    byte[] bArr = (byte[]) obj;
                    abstractC17995k.getClass();
                    abstractC17995k.mo23603y(bArr.length, bArr);
                } else {
                    abstractC17995k.mo23579A((AbstractC17989h) obj);
                }
                break;
            case 13:
                abstractC17995k.mo23597S(((Integer) obj).intValue());
                break;
            case 14:
                abstractC17995k.mo23582D(((Integer) obj).intValue());
                break;
            case 15:
                abstractC17995k.mo23584F(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                abstractC17995k.mo23597S((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                abstractC17995k.mo23599U((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 18:
                if (!(obj instanceof C17949K.c)) {
                    abstractC17995k.mo23587I(((Integer) obj).intValue());
                } else {
                    abstractC17995k.mo23587I(((C17949K.c) obj).getNumber());
                }
                break;
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m23165w(c<?> cVar, Object obj, AbstractC17995k abstractC17995k) throws IOException {
        C17967T0.b bVarMo23197j = cVar.mo23197j();
        int number = cVar.getNumber();
        if (!cVar.mo23196i()) {
            if (!(obj instanceof C17955N)) {
                m23163u(abstractC17995k, bVarMo23197j, number, obj);
                return;
            }
            C17955N c17955n = (C17955N) obj;
            c17955n.getClass();
            m23163u(abstractC17995k, bVarMo23197j, number, c17955n.m23333a(null));
            return;
        }
        List list = (List) obj;
        if (!cVar.mo23198k()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m23163u(abstractC17995k, bVarMo23197j, number, it.next());
            }
            return;
        }
        abstractC17995k.mo23595Q(number, 2);
        Iterator it2 = list.iterator();
        int iM23157e = 0;
        while (it2.hasNext()) {
            iM23157e += m23157e(bVarMo23197j, it2.next());
        }
        abstractC17995k.mo23597S(iM23157e);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            m23164v(abstractC17995k, bVarMo23197j, it3.next());
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m23166x(Map.Entry entry, AbstractC17995k abstractC17995k) throws IOException {
        c cVar = (c) entry.getKey();
        if (cVar.mo23195h() != C17967T0.c.MESSAGE || cVar.mo23196i() || cVar.mo23198k()) {
            m23165w(cVar, entry.getValue(), abstractC17995k);
            return;
        }
        Object value = entry.getValue();
        if (value instanceof C17955N) {
            C17955N c17955n = (C17955N) value;
            c17955n.getClass();
            value = c17955n.m23333a(null);
        }
        abstractC17995k.mo23591M(((c) entry.getKey()).getNumber(), (InterfaceC17988g0) value);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C17935D<T> clone() {
        C17938E0<T, Object> c17938e0;
        C17935D<T> c17935d = new C17935D<>();
        int i10 = 0;
        while (true) {
            c17938e0 = this.f57114a;
            if (i10 >= c17938e0.f57128b.size()) {
                break;
            }
            Map.Entry<K, Object> entryM23209c = c17938e0.m23209c(i10);
            c17935d.m23177s((c) entryM23209c.getKey(), entryM23209c.getValue());
            i10++;
        }
        Iterator it = c17938e0.m23210d().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c17935d.m23177s((c) entry.getKey(), entry.getValue());
        }
        c17935d.f57116c = this.f57116c;
        return c17935d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17935D) {
            return this.f57114a.equals(((C17935D) obj).f57114a);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final Map<T, Object> m23168g() {
        boolean z10 = this.f57116c;
        C17938E0<T, Object> c17938e0 = this.f57114a;
        if (!z10) {
            return c17938e0.f57130d ? c17938e0 : Collections.unmodifiableMap(c17938e0);
        }
        C17936D0 c17936d0M23154b = m23154b(c17938e0, false);
        if (c17938e0.f57130d) {
            c17936d0M23154b.mo23200h();
        }
        return c17936d0M23154b;
    }

    /* JADX INFO: renamed from: h */
    public final Object m23169h(T t9) {
        Object obj = this.f57114a.get(t9);
        if (!(obj instanceof C17955N)) {
            return obj;
        }
        C17955N c17955n = (C17955N) obj;
        c17955n.getClass();
        return c17955n.m23333a(null);
    }

    public final int hashCode() {
        return this.f57114a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final int m23170i() {
        C17938E0<T, Object> c17938e0;
        int i10 = 0;
        int iM23159j = 0;
        while (true) {
            c17938e0 = this.f57114a;
            if (i10 >= c17938e0.f57128b.size()) {
                break;
            }
            iM23159j += m23159j(c17938e0.m23209c(i10));
            i10++;
        }
        Iterator it = c17938e0.m23210d().iterator();
        while (it.hasNext()) {
            iM23159j += m23159j((Map.Entry) it.next());
        }
        return iM23159j;
    }

    /* JADX INFO: renamed from: k */
    public final int m23171k() {
        C17938E0<T, Object> c17938e0;
        int i10 = 0;
        int iM23158f = 0;
        while (true) {
            c17938e0 = this.f57114a;
            if (i10 >= c17938e0.f57128b.size()) {
                break;
            }
            Map.Entry<K, Object> entryM23209c = c17938e0.m23209c(i10);
            iM23158f += m23158f((c) entryM23209c.getKey(), entryM23209c.getValue());
            i10++;
        }
        Iterator it = c17938e0.m23210d().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iM23158f += m23158f((c) entry.getKey(), entry.getValue());
        }
        return iM23158f;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m23172l(C18007q.g gVar) {
        if (gVar.mo23196i()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f57114a.get(gVar) != null;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m23173m() {
        int i10 = 0;
        while (true) {
            C17938E0<T, Object> c17938e0 = this.f57114a;
            if (i10 >= c17938e0.f57128b.size()) {
                Iterator it = c17938e0.m23210d().iterator();
                while (it.hasNext()) {
                    if (!m23160n((Map.Entry) it.next())) {
                        return false;
                    }
                }
                return true;
            }
            if (!m23160n(c17938e0.m23209c(i10))) {
                return false;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: p */
    public final Iterator<Map.Entry<T, Object>> m23174p() {
        boolean z10 = this.f57116c;
        C17938E0<T, Object> c17938e0 = this.f57114a;
        return z10 ? new C17955N.b(((C17938E0.f) c17938e0.entrySet()).iterator()) : ((C17938E0.f) c17938e0.entrySet()).iterator();
    }

    /* JADX INFO: renamed from: q */
    public final void m23175q() {
        if (this.f57115b) {
            return;
        }
        int i10 = 0;
        while (true) {
            C17938E0<T, Object> c17938e0 = this.f57114a;
            if (i10 >= c17938e0.f57128b.size()) {
                c17938e0.mo23200h();
                this.f57115b = true;
                return;
            }
            Map.Entry<K, Object> entryM23209c = c17938e0.m23209c(i10);
            if (entryM23209c.getValue() instanceof AbstractC17943H) {
                AbstractC17943H abstractC17943H = (AbstractC17943H) entryM23209c.getValue();
                abstractC17943H.getClass();
                C18018v0 c18018v0 = C18018v0.f57972c;
                c18018v0.getClass();
                c18018v0.m23991a(abstractC17943H.getClass()).mo23086b(abstractC17943H);
                abstractC17943H.f57174a &= Log.LOG_LEVEL_OFF;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m23176r(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof C17955N) {
            C17955N c17955n = (C17955N) value;
            c17955n.getClass();
            value = c17955n.m23333a(null);
        }
        boolean zMo23196i = key.mo23196i();
        C17938E0<T, Object> c17938e0 = this.f57114a;
        if (zMo23196i) {
            Object objM23169h = m23169h(key);
            if (objM23169h == null) {
                objM23169h = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objM23169h).add(m23156d(it.next()));
            }
            c17938e0.put(key, objM23169h);
            return;
        }
        if (key.mo23195h() != C17967T0.c.MESSAGE) {
            c17938e0.put(key, m23156d(value));
            return;
        }
        Object objM23169h2 = m23169h(key);
        if (objM23169h2 == null) {
            c17938e0.put(key, m23156d(value));
        } else {
            c17938e0.put(key, key.mo23199l(((InterfaceC17988g0) objM23169h2).toBuilder(), (InterfaceC17988g0) value).build());
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m23177s(T t9, Object obj) {
        if (!t9.mo23196i()) {
            m23162t(t9, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m23162t(t9, it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof C17955N) {
            this.f57116c = true;
        }
        this.f57114a.put(t9, obj);
    }

    public C17935D(C17938E0<T, Object> c17938e0) {
        this.f57114a = c17938e0;
        m23175q();
    }
}
