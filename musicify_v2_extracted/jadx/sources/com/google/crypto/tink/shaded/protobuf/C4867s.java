package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.C4867s.b;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4867s<T extends b<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4867s f55521d = new C4867s(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f55522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f55523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f55524c;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f55525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f55526b;

        static {
            int[] iArr = new int[r0.values().length];
            f55526b = iArr;
            try {
                iArr[r0.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55526b[r0.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55526b[r0.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f55526b[r0.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f55526b[r0.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f55526b[r0.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f55526b[r0.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f55526b[r0.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f55526b[r0.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f55526b[r0.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f55526b[r0.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f55526b[r0.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f55526b[r0.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f55526b[r0.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f55526b[r0.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f55526b[r0.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f55526b[r0.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f55526b[r0.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[s0.values().length];
            f55525a = iArr2;
            try {
                iArr2[s0.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f55525a[s0.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f55525a[s0.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f55525a[s0.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f55525a[s0.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f55525a[s0.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f55525a[s0.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f55525a[s0.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f55525a[s0.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T extends b<T>> extends Comparable<T> {
        s0 h();
    }

    public C4867s() {
        this.f55522a = new h0(16);
    }

    public static int b(b<?> bVar, Object obj) {
        int serializedSize;
        int iT1;
        int iU1 = 1;
        bVar.getClass();
        Enum r10 = null;
        int iQ1 = AbstractC4860k.q1(0);
        if (r0.GROUP == null) {
            iQ1 *= 2;
        }
        switch (a.f55526b[r10.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                Logger logger = AbstractC4860k.f55484c;
                iU1 = 8;
                return iU1 + iQ1;
            case 2:
                ((Float) obj).getClass();
                Logger logger2 = AbstractC4860k.f55484c;
                iU1 = 4;
                return iU1 + iQ1;
            case 3:
                iU1 = AbstractC4860k.u1(((Long) obj).longValue());
                return iU1 + iQ1;
            case 4:
                iU1 = AbstractC4860k.u1(((Long) obj).longValue());
                return iU1 + iQ1;
            case 5:
                iU1 = AbstractC4860k.m1(((Integer) obj).intValue());
                return iU1 + iQ1;
            case 6:
                ((Long) obj).getClass();
                Logger logger3 = AbstractC4860k.f55484c;
                iU1 = 8;
                return iU1 + iQ1;
            case 7:
                ((Integer) obj).getClass();
                Logger logger4 = AbstractC4860k.f55484c;
                iU1 = 4;
                return iU1 + iQ1;
            case 8:
                ((Boolean) obj).getClass();
                Logger logger5 = AbstractC4860k.f55484c;
                return iU1 + iQ1;
            case 9:
                Logger logger6 = AbstractC4860k.f55484c;
                iU1 = ((P) obj).getSerializedSize();
                return iU1 + iQ1;
            case 10:
                if (obj instanceof B) {
                    iU1 = AbstractC4860k.n1((B) obj);
                } else {
                    Logger logger7 = AbstractC4860k.f55484c;
                    serializedSize = ((P) obj).getSerializedSize();
                    iT1 = AbstractC4860k.t1(serializedSize);
                    iU1 = iT1 + serializedSize;
                }
                return iU1 + iQ1;
            case 11:
                iU1 = obj instanceof AbstractC4857h ? AbstractC4860k.i1((AbstractC4857h) obj) : AbstractC4860k.o1((String) obj);
                return iU1 + iQ1;
            case 12:
                if (obj instanceof AbstractC4857h) {
                    iU1 = AbstractC4860k.i1((AbstractC4857h) obj);
                } else {
                    Logger logger8 = AbstractC4860k.f55484c;
                    serializedSize = ((byte[]) obj).length;
                    iT1 = AbstractC4860k.t1(serializedSize);
                    iU1 = iT1 + serializedSize;
                }
                return iU1 + iQ1;
            case 13:
                iU1 = AbstractC4860k.t1(((Integer) obj).intValue());
                return iU1 + iQ1;
            case 14:
                ((Integer) obj).getClass();
                Logger logger9 = AbstractC4860k.f55484c;
                iU1 = 4;
                return iU1 + iQ1;
            case 15:
                ((Long) obj).getClass();
                Logger logger10 = AbstractC4860k.f55484c;
                iU1 = 8;
                return iU1 + iQ1;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iU1 = AbstractC4860k.t1((iIntValue >> 31) ^ (iIntValue << 1));
                return iU1 + iQ1;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iU1 = AbstractC4860k.u1((jLongValue >> 63) ^ (jLongValue << 1));
                return iU1 + iQ1;
            case 18:
                iU1 = obj instanceof C4873y.a ? AbstractC4860k.m1(((C4873y.a) obj).getNumber()) : AbstractC4860k.m1(((Integer) obj).intValue());
                return iU1 + iQ1;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int c(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        entry.getValue();
        bVar.h();
        throw null;
    }

    public static <T extends b<T>> boolean e(Map.Entry<T, Object> entry) {
        entry.getKey().h();
        throw null;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C4867s<T> clone() {
        h0 h0Var;
        C4867s<T> c4867s = new C4867s<>();
        int i10 = 0;
        while (true) {
            h0Var = this.f55522a;
            if (i10 >= h0Var.f55460b.size()) {
                break;
            }
            Map.Entry<Object, Object> entryC = h0Var.c(i10);
            c4867s.h((b) entryC.getKey(), entryC.getValue());
            i10++;
        }
        for (Map.Entry<Object, Object> entry : h0Var.d()) {
            c4867s.h((b) entry.getKey(), entry.getValue());
        }
        c4867s.f55524c = this.f55524c;
        return c4867s;
    }

    public final boolean d() {
        h0 h0Var = this.f55522a;
        if (h0Var.f55460b.size() > 0) {
            e(h0Var.c(0));
            throw null;
        }
        Iterator<Map.Entry<Object, Object>> it = h0Var.d().iterator();
        if (!it.hasNext()) {
            return true;
        }
        e(it.next());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4867s) {
            return this.f55522a.equals(((C4867s) obj).f55522a);
        }
        return false;
    }

    public final Iterator<Map.Entry<T, Object>> f() {
        boolean z10 = this.f55524c;
        h0 h0Var = this.f55522a;
        return z10 ? new B.b(((i0.f) h0Var.entrySet()).iterator()) : ((i0.f) h0Var.entrySet()).iterator();
    }

    public final void g(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof B) {
            ((B) value).a(null);
        }
        key.getClass();
        key.h();
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    public final void h(T t9, Object obj) {
        t9.getClass();
        r0 r0Var = null;
        Charset charset = C4873y.f55538a;
        obj.getClass();
        boolean z10 = false;
        switch (a.f55525a[r0Var.a().ordinal()]) {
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
                if ((obj instanceof AbstractC4857h) || (obj instanceof byte[])) {
                    z10 = true;
                }
                break;
            case 8:
                if ((obj instanceof Integer) || (obj instanceof C4873y.a)) {
                    z10 = true;
                }
                break;
            case 9:
                if ((obj instanceof P) || (obj instanceof B)) {
                    z10 = true;
                }
                break;
        }
        if (!z10) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        if (obj instanceof B) {
            this.f55524c = true;
        }
        this.f55522a.put(t9, obj);
    }

    public final int hashCode() {
        return this.f55522a.hashCode();
    }

    public C4867s(int i10) {
        int i11 = i0.f55458h;
        h0 h0Var = new h0(0);
        this.f55522a = h0Var;
        if (!this.f55523b) {
            h0Var.h();
            this.f55523b = true;
        }
        if (this.f55523b) {
            return;
        }
        h0Var.h();
        this.f55523b = true;
    }
}
