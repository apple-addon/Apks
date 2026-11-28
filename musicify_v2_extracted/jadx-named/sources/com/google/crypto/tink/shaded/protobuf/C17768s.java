package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.C17768s.b;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17768s<T extends b<T>> {

    /* JADX INFO: renamed from: d */
    public static final C17768s f56995d = new C17768s(0);

    /* JADX INFO: renamed from: a */
    public final C17747h0 f56996a;

    /* JADX INFO: renamed from: b */
    public boolean f56997b;

    /* JADX INFO: renamed from: c */
    public boolean f56998c;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f56999a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f57000b;

        static {
            int[] iArr = new int[EnumC17767r0.values().length];
            f57000b = iArr;
            try {
                iArr[EnumC17767r0.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57000b[EnumC17767r0.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f57000b[EnumC17767r0.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f57000b[EnumC17767r0.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f57000b[EnumC17767r0.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f57000b[EnumC17767r0.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f57000b[EnumC17767r0.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f57000b[EnumC17767r0.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f57000b[EnumC17767r0.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f57000b[EnumC17767r0.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f57000b[EnumC17767r0.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f57000b[EnumC17767r0.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f57000b[EnumC17767r0.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f57000b[EnumC17767r0.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f57000b[EnumC17767r0.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f57000b[EnumC17767r0.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f57000b[EnumC17767r0.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f57000b[EnumC17767r0.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[EnumC17769s0.values().length];
            f56999a = iArr2;
            try {
                iArr2[EnumC17769s0.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f56999a[EnumC17769s0.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f56999a[EnumC17769s0.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f56999a[EnumC17769s0.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f56999a[EnumC17769s0.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f56999a[EnumC17769s0.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f56999a[EnumC17769s0.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f56999a[EnumC17769s0.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f56999a[EnumC17769s0.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T extends b<T>> extends Comparable<T> {
        /* JADX INFO: renamed from: h */
        EnumC17769s0 mo22993h();
    }

    public C17768s() {
        this.f56996a = new C17747h0(16);
    }

    /* JADX INFO: renamed from: b */
    public static int m22985b(b<?> bVar, Object obj) {
        int serializedSize;
        int iM22867t1;
        int iM22868u1 = 1;
        bVar.getClass();
        Enum r10 = null;
        int iM22865q1 = AbstractC17752k.m22865q1(0);
        if (EnumC17767r0.GROUP == null) {
            iM22865q1 *= 2;
        }
        switch (a.f57000b[r10.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                Logger logger = AbstractC17752k.f56958c;
                iM22868u1 = 8;
                return iM22868u1 + iM22865q1;
            case 2:
                ((Float) obj).getClass();
                Logger logger2 = AbstractC17752k.f56958c;
                iM22868u1 = 4;
                return iM22868u1 + iM22865q1;
            case 3:
                iM22868u1 = AbstractC17752k.m22868u1(((Long) obj).longValue());
                return iM22868u1 + iM22865q1;
            case 4:
                iM22868u1 = AbstractC17752k.m22868u1(((Long) obj).longValue());
                return iM22868u1 + iM22865q1;
            case 5:
                iM22868u1 = AbstractC17752k.m22862m1(((Integer) obj).intValue());
                return iM22868u1 + iM22865q1;
            case 6:
                ((Long) obj).getClass();
                Logger logger3 = AbstractC17752k.f56958c;
                iM22868u1 = 8;
                return iM22868u1 + iM22865q1;
            case 7:
                ((Integer) obj).getClass();
                Logger logger4 = AbstractC17752k.f56958c;
                iM22868u1 = 4;
                return iM22868u1 + iM22865q1;
            case 8:
                ((Boolean) obj).getClass();
                Logger logger5 = AbstractC17752k.f56958c;
                return iM22868u1 + iM22865q1;
            case 9:
                Logger logger6 = AbstractC17752k.f56958c;
                iM22868u1 = ((InterfaceC17722P) obj).getSerializedSize();
                return iM22868u1 + iM22865q1;
            case 10:
                if (obj instanceof C17708B) {
                    iM22868u1 = AbstractC17752k.m22863n1((C17708B) obj);
                } else {
                    Logger logger7 = AbstractC17752k.f56958c;
                    serializedSize = ((InterfaceC17722P) obj).getSerializedSize();
                    iM22867t1 = AbstractC17752k.m22867t1(serializedSize);
                    iM22868u1 = iM22867t1 + serializedSize;
                }
                return iM22868u1 + iM22865q1;
            case 11:
                iM22868u1 = obj instanceof AbstractC17746h ? AbstractC17752k.m22858i1((AbstractC17746h) obj) : AbstractC17752k.m22864o1((String) obj);
                return iM22868u1 + iM22865q1;
            case 12:
                if (obj instanceof AbstractC17746h) {
                    iM22868u1 = AbstractC17752k.m22858i1((AbstractC17746h) obj);
                } else {
                    Logger logger8 = AbstractC17752k.f56958c;
                    serializedSize = ((byte[]) obj).length;
                    iM22867t1 = AbstractC17752k.m22867t1(serializedSize);
                    iM22868u1 = iM22867t1 + serializedSize;
                }
                return iM22868u1 + iM22865q1;
            case 13:
                iM22868u1 = AbstractC17752k.m22867t1(((Integer) obj).intValue());
                return iM22868u1 + iM22865q1;
            case 14:
                ((Integer) obj).getClass();
                Logger logger9 = AbstractC17752k.f56958c;
                iM22868u1 = 4;
                return iM22868u1 + iM22865q1;
            case 15:
                ((Long) obj).getClass();
                Logger logger10 = AbstractC17752k.f56958c;
                iM22868u1 = 8;
                return iM22868u1 + iM22865q1;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iM22868u1 = AbstractC17752k.m22867t1((iIntValue >> 31) ^ (iIntValue << 1));
                return iM22868u1 + iM22865q1;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iM22868u1 = AbstractC17752k.m22868u1((jLongValue >> 63) ^ (jLongValue << 1));
                return iM22868u1 + iM22865q1;
            case 18:
                iM22868u1 = obj instanceof C17776y.a ? AbstractC17752k.m22862m1(((C17776y.a) obj).getNumber()) : AbstractC17752k.m22862m1(((Integer) obj).intValue());
                return iM22868u1 + iM22865q1;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m22986c(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        entry.getValue();
        bVar.mo22993h();
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public static <T extends b<T>> boolean m22987e(Map.Entry<T, Object> entry) {
        entry.getKey().mo22993h();
        throw null;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C17768s<T> clone() {
        C17747h0 c17747h0;
        C17768s<T> c17768s = new C17768s<>();
        int i10 = 0;
        while (true) {
            c17747h0 = this.f56996a;
            if (i10 >= c17747h0.f56934b.size()) {
                break;
            }
            Map.Entry<Object, Object> entryM22843c = c17747h0.m22843c(i10);
            c17768s.m22992h((b) entryM22843c.getKey(), entryM22843c.getValue());
            i10++;
        }
        for (Map.Entry<Object, Object> entry : c17747h0.m22844d()) {
            c17768s.m22992h((b) entry.getKey(), entry.getValue());
        }
        c17768s.f56998c = this.f56998c;
        return c17768s;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m22989d() {
        C17747h0 c17747h0 = this.f56996a;
        if (c17747h0.f56934b.size() > 0) {
            m22987e(c17747h0.m22843c(0));
            throw null;
        }
        Iterator<Map.Entry<Object, Object>> it = c17747h0.m22844d().iterator();
        if (!it.hasNext()) {
            return true;
        }
        m22987e(it.next());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17768s) {
            return this.f56996a.equals(((C17768s) obj).f56996a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final Iterator<Map.Entry<T, Object>> m22990f() {
        boolean z10 = this.f56998c;
        C17747h0 c17747h0 = this.f56996a;
        return z10 ? new C17708B.b(((C17749i0.f) c17747h0.entrySet()).iterator()) : ((C17749i0.f) c17747h0.entrySet()).iterator();
    }

    /* JADX INFO: renamed from: g */
    public final void m22991g(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof C17708B) {
            ((C17708B) value).m22599a(null);
        }
        key.getClass();
        key.mo22993h();
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    /* JADX INFO: renamed from: h */
    public final void m22992h(T t9, Object obj) {
        t9.getClass();
        EnumC17767r0 enumC17767r0 = null;
        Charset charset = C17776y.f57012a;
        obj.getClass();
        boolean z10 = false;
        switch (a.f56999a[enumC17767r0.m22984a().ordinal()]) {
            case 1:
                z10 = obj instanceof Integer;
                break;
            case 2:
                z10 = obj instanceof Long;
                break;
            case 3:
                z10 = obj instanceof Float;
                break;
            case 4:
                z10 = obj instanceof Double;
                break;
            case 5:
                z10 = obj instanceof Boolean;
                break;
            case 6:
                z10 = obj instanceof String;
                break;
            case 7:
                if ((obj instanceof AbstractC17746h) || (obj instanceof byte[])) {
                    z10 = true;
                }
                break;
            case 8:
                if ((obj instanceof Integer) || (obj instanceof C17776y.a)) {
                    z10 = true;
                }
                break;
            case 9:
                if ((obj instanceof InterfaceC17722P) || (obj instanceof C17708B)) {
                    z10 = true;
                }
                break;
        }
        if (!z10) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        if (obj instanceof C17708B) {
            this.f56998c = true;
        }
        this.f56996a.put(t9, obj);
    }

    public final int hashCode() {
        return this.f56996a.hashCode();
    }

    public C17768s(int i10) {
        int i11 = C17749i0.f56932h;
        C17747h0 c17747h0 = new C17747h0(0);
        this.f56996a = c17747h0;
        if (!this.f56997b) {
            c17747h0.mo22807h();
            this.f56997b = true;
        }
        if (this.f56997b) {
            return;
        }
        c17747h0.mo22807h();
        this.f56997b = true;
    }
}
