package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C2845s.b;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2845s<T extends b<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2845s<?> f30752d = new C2845s<>(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f30753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f30754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30755c;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f30757b;

        static {
            int[] iArr = new int[q0.values().length];
            f30757b = iArr;
            try {
                iArr[q0.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30757b[q0.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30757b[q0.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30757b[q0.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30757b[q0.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f30757b[q0.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f30757b[q0.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f30757b[q0.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f30757b[q0.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f30757b[q0.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f30757b[q0.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f30757b[q0.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f30757b[q0.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f30757b[q0.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f30757b[q0.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f30757b[q0.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f30757b[q0.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f30757b[q0.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[r0.values().length];
            f30756a = iArr2;
            try {
                iArr2[r0.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f30756a[r0.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f30756a[r0.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f30756a[r0.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f30756a[r0.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f30756a[r0.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f30756a[r0.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f30756a[r0.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f30756a[r0.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T extends b<T>> extends Comparable<T> {
        r0 h();
    }

    public C2845s() {
        int i10 = i0.f30691g;
        this.f30753a = new h0();
    }

    public static int b(q0 q0Var, int i10, Object obj) {
        int serializedSize;
        int i11;
        int iH = AbstractC2838k.h(i10);
        if (q0Var == q0.GROUP) {
            iH *= 2;
        }
        int iJ = 4;
        switch (a.f30757b[q0Var.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                Logger logger = AbstractC2838k.f30715b;
                iJ = 8;
                return iJ + iH;
            case 2:
                ((Float) obj).getClass();
                Logger logger2 = AbstractC2838k.f30715b;
                return iJ + iH;
            case 3:
                iJ = AbstractC2838k.j(((Long) obj).longValue());
                return iJ + iH;
            case 4:
                iJ = AbstractC2838k.j(((Long) obj).longValue());
                return iJ + iH;
            case 5:
                iJ = AbstractC2838k.j(((Integer) obj).intValue());
                return iJ + iH;
            case 6:
                ((Long) obj).getClass();
                Logger logger3 = AbstractC2838k.f30715b;
                iJ = 8;
                return iJ + iH;
            case 7:
                ((Integer) obj).getClass();
                Logger logger4 = AbstractC2838k.f30715b;
                return iJ + iH;
            case 8:
                ((Boolean) obj).getClass();
                Logger logger5 = AbstractC2838k.f30715b;
                iJ = 1;
                return iJ + iH;
            case 9:
                Logger logger6 = AbstractC2838k.f30715b;
                iJ = ((Q) obj).getSerializedSize();
                return iJ + iH;
            case 10:
                if (obj instanceof B) {
                    iJ = AbstractC2838k.d((B) obj);
                } else {
                    Logger logger7 = AbstractC2838k.f30715b;
                    serializedSize = ((Q) obj).getSerializedSize();
                    i11 = AbstractC2838k.i(serializedSize);
                    iJ = i11 + serializedSize;
                }
                return iJ + iH;
            case 11:
                iJ = obj instanceof AbstractC2835h ? AbstractC2838k.c((AbstractC2835h) obj) : AbstractC2838k.g((String) obj);
                return iJ + iH;
            case 12:
                if (obj instanceof AbstractC2835h) {
                    iJ = AbstractC2838k.c((AbstractC2835h) obj);
                } else {
                    Logger logger8 = AbstractC2838k.f30715b;
                    serializedSize = ((byte[]) obj).length;
                    i11 = AbstractC2838k.i(serializedSize);
                    iJ = i11 + serializedSize;
                }
                return iJ + iH;
            case 13:
                iJ = AbstractC2838k.i(((Integer) obj).intValue());
                return iJ + iH;
            case 14:
                ((Integer) obj).getClass();
                Logger logger9 = AbstractC2838k.f30715b;
                return iJ + iH;
            case 15:
                ((Long) obj).getClass();
                Logger logger10 = AbstractC2838k.f30715b;
                iJ = 8;
                return iJ + iH;
            case 16:
                iJ = AbstractC2838k.e(((Integer) obj).intValue());
                return iJ + iH;
            case 17:
                iJ = AbstractC2838k.f(((Long) obj).longValue());
                return iJ + iH;
            case 18:
                iJ = obj instanceof C2851y.a ? AbstractC2838k.j(((C2851y.a) obj).getNumber()) : AbstractC2838k.j(((Integer) obj).intValue());
                return iJ + iH;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int c(b<?> bVar, Object obj) {
        bVar.getClass();
        return b(null, 0, obj);
    }

    public static int d(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        entry.getValue();
        bVar.h();
        throw null;
    }

    public static <T extends b<T>> boolean f(Map.Entry<T, Object> entry) {
        entry.getKey().h();
        throw null;
    }

    public static void k(AbstractC2838k abstractC2838k, q0 q0Var, int i10, Object obj) throws IOException {
        if (q0Var == q0.GROUP) {
            abstractC2838k.C(i10, 3);
            ((Q) obj).b(abstractC2838k);
            abstractC2838k.C(i10, 4);
        }
        abstractC2838k.C(i10, q0Var.e());
        switch (a.f30757b[q0Var.ordinal()]) {
            case 1:
                abstractC2838k.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 2:
                abstractC2838k.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 3:
                abstractC2838k.G(((Long) obj).longValue());
                break;
            case 4:
                abstractC2838k.G(((Long) obj).longValue());
                break;
            case 5:
                abstractC2838k.v(((Integer) obj).intValue());
                break;
            case 6:
                abstractC2838k.t(((Long) obj).longValue());
                break;
            case 7:
                abstractC2838k.r(((Integer) obj).intValue());
                break;
            case 8:
                abstractC2838k.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 9:
                ((Q) obj).b(abstractC2838k);
                break;
            case 10:
                abstractC2838k.x((Q) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC2835h)) {
                    abstractC2838k.B((String) obj);
                } else {
                    abstractC2838k.p((AbstractC2835h) obj);
                }
                break;
            case 12:
                if (!(obj instanceof AbstractC2835h)) {
                    byte[] bArr = (byte[]) obj;
                    abstractC2838k.n(bArr.length, bArr);
                } else {
                    abstractC2838k.p((AbstractC2835h) obj);
                }
                break;
            case 13:
                abstractC2838k.E(((Integer) obj).intValue());
                break;
            case 14:
                abstractC2838k.r(((Integer) obj).intValue());
                break;
            case 15:
                abstractC2838k.t(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                abstractC2838k.E((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                abstractC2838k.G((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 18:
                if (!(obj instanceof C2851y.a)) {
                    abstractC2838k.v(((Integer) obj).intValue());
                } else {
                    abstractC2838k.v(((C2851y.a) obj).getNumber());
                }
                break;
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C2845s<T> clone() {
        C2845s<T> c2845s = new C2845s<>();
        h0 h0Var = this.f30753a;
        if (h0Var.f30692a.size() > 0) {
            Map.Entry<b<Object>, Object> entryC = h0Var.c(0);
            c2845s.j(entryC.getKey(), entryC.getValue());
            throw null;
        }
        Iterator it = h0Var.d().iterator();
        if (!it.hasNext()) {
            c2845s.f30755c = this.f30755c;
            return c2845s;
        }
        Map.Entry entry = (Map.Entry) it.next();
        c2845s.j((b) entry.getKey(), entry.getValue());
        throw null;
    }

    public final boolean e() {
        h0 h0Var = this.f30753a;
        if (h0Var.f30692a.size() > 0) {
            f(h0Var.c(0));
            throw null;
        }
        Iterator it = h0Var.d().iterator();
        if (!it.hasNext()) {
            return true;
        }
        f((Map.Entry) it.next());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2845s) {
            return this.f30753a.equals(((C2845s) obj).f30753a);
        }
        return false;
    }

    public final Iterator<Map.Entry<T, Object>> g() {
        h0 h0Var = this.f30753a;
        if (h0Var.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f30755c ? new B.b(((i0.e) h0Var.entrySet()).iterator()) : ((i0.e) h0Var.entrySet()).iterator();
    }

    public final void h() {
        if (this.f30754b) {
            return;
        }
        h0 h0Var = this.f30753a;
        int size = h0Var.f30692a.size();
        for (int i10 = 0; i10 < size; i10++) {
            Map.Entry<b<Object>, Object> entryC = h0Var.c(i10);
            if (entryC.getValue() instanceof AbstractC2849w) {
                AbstractC2849w abstractC2849w = (AbstractC2849w) entryC.getValue();
                abstractC2849w.getClass();
                c0 c0Var = c0.f30647c;
                c0Var.getClass();
                c0Var.a(abstractC2849w.getClass()).b(abstractC2849w);
                abstractC2849w.k();
            }
        }
        h0Var.h();
        this.f30754b = true;
    }

    public final int hashCode() {
        return this.f30753a.hashCode();
    }

    public final void i(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        boolean z10 = entry.getValue() instanceof B;
        key.getClass();
        key.h();
        throw null;
    }

    public final void j(T t9, Object obj) {
        t9.getClass();
        t9.getClass();
        Charset charset = C2851y.f30768a;
        obj.getClass();
        int[] iArr = a.f30756a;
        throw null;
    }

    public C2845s(int i10) {
        int i11 = i0.f30691g;
        this.f30753a = new h0();
        h();
        h();
    }
}
