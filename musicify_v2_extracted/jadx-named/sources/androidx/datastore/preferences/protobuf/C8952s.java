package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C8952s.b;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8952s<T extends b<T>> {

    /* JADX INFO: renamed from: d */
    public static final C8952s<?> f31208d = new C8952s<>(0);

    /* JADX INFO: renamed from: a */
    public final C8931h0 f31209a;

    /* JADX INFO: renamed from: b */
    public boolean f31210b;

    /* JADX INFO: renamed from: c */
    public boolean f31211c;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31212a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f31213b;

        static {
            int[] iArr = new int[EnumC8949q0.values().length];
            f31213b = iArr;
            try {
                iArr[EnumC8949q0.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31213b[EnumC8949q0.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31213b[EnumC8949q0.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31213b[EnumC8949q0.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31213b[EnumC8949q0.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f31213b[EnumC8949q0.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f31213b[EnumC8949q0.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f31213b[EnumC8949q0.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f31213b[EnumC8949q0.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f31213b[EnumC8949q0.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f31213b[EnumC8949q0.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f31213b[EnumC8949q0.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f31213b[EnumC8949q0.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f31213b[EnumC8949q0.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f31213b[EnumC8949q0.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f31213b[EnumC8949q0.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f31213b[EnumC8949q0.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f31213b[EnumC8949q0.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[EnumC8951r0.values().length];
            f31212a = iArr2;
            try {
                iArr2[EnumC8951r0.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f31212a[EnumC8951r0.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f31212a[EnumC8951r0.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f31212a[EnumC8951r0.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f31212a[EnumC8951r0.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f31212a[EnumC8951r0.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f31212a[EnumC8951r0.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f31212a[EnumC8951r0.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f31212a[EnumC8951r0.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T extends b<T>> extends Comparable<T> {
        /* JADX INFO: renamed from: h */
        EnumC8951r0 mo12065h();
    }

    public C8952s() {
        int i10 = C8933i0.f31147g;
        this.f31209a = new C8931h0();
    }

    /* JADX INFO: renamed from: b */
    public static int m12054b(EnumC8949q0 enumC8949q0, int i10, Object obj) {
        int serializedSize;
        int iM11942i;
        int iM11941h = AbstractC8936k.m11941h(i10);
        if (enumC8949q0 == EnumC8949q0.GROUP) {
            iM11941h *= 2;
        }
        int iM11943j = 4;
        switch (a.f31213b[enumC8949q0.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                Logger logger = AbstractC8936k.f31171b;
                iM11943j = 8;
                return iM11943j + iM11941h;
            case 2:
                ((Float) obj).getClass();
                Logger logger2 = AbstractC8936k.f31171b;
                return iM11943j + iM11941h;
            case 3:
                iM11943j = AbstractC8936k.m11943j(((Long) obj).longValue());
                return iM11943j + iM11941h;
            case 4:
                iM11943j = AbstractC8936k.m11943j(((Long) obj).longValue());
                return iM11943j + iM11941h;
            case 5:
                iM11943j = AbstractC8936k.m11943j(((Integer) obj).intValue());
                return iM11943j + iM11941h;
            case 6:
                ((Long) obj).getClass();
                Logger logger3 = AbstractC8936k.f31171b;
                iM11943j = 8;
                return iM11943j + iM11941h;
            case 7:
                ((Integer) obj).getClass();
                Logger logger4 = AbstractC8936k.f31171b;
                return iM11943j + iM11941h;
            case 8:
                ((Boolean) obj).getClass();
                Logger logger5 = AbstractC8936k.f31171b;
                iM11943j = 1;
                return iM11943j + iM11941h;
            case 9:
                Logger logger6 = AbstractC8936k.f31171b;
                iM11943j = ((InterfaceC8907Q) obj).getSerializedSize();
                return iM11943j + iM11941h;
            case 10:
                if (obj instanceof C8892B) {
                    iM11943j = AbstractC8936k.m11937d((C8892B) obj);
                } else {
                    Logger logger7 = AbstractC8936k.f31171b;
                    serializedSize = ((InterfaceC8907Q) obj).getSerializedSize();
                    iM11942i = AbstractC8936k.m11942i(serializedSize);
                    iM11943j = iM11942i + serializedSize;
                }
                return iM11943j + iM11941h;
            case 11:
                iM11943j = obj instanceof AbstractC8930h ? AbstractC8936k.m11936c((AbstractC8930h) obj) : AbstractC8936k.m11940g((String) obj);
                return iM11943j + iM11941h;
            case 12:
                if (obj instanceof AbstractC8930h) {
                    iM11943j = AbstractC8936k.m11936c((AbstractC8930h) obj);
                } else {
                    Logger logger8 = AbstractC8936k.f31171b;
                    serializedSize = ((byte[]) obj).length;
                    iM11942i = AbstractC8936k.m11942i(serializedSize);
                    iM11943j = iM11942i + serializedSize;
                }
                return iM11943j + iM11941h;
            case 13:
                iM11943j = AbstractC8936k.m11942i(((Integer) obj).intValue());
                return iM11943j + iM11941h;
            case 14:
                ((Integer) obj).getClass();
                Logger logger9 = AbstractC8936k.f31171b;
                return iM11943j + iM11941h;
            case 15:
                ((Long) obj).getClass();
                Logger logger10 = AbstractC8936k.f31171b;
                iM11943j = 8;
                return iM11943j + iM11941h;
            case 16:
                iM11943j = AbstractC8936k.m11938e(((Integer) obj).intValue());
                return iM11943j + iM11941h;
            case 17:
                iM11943j = AbstractC8936k.m11939f(((Long) obj).longValue());
                return iM11943j + iM11941h;
            case 18:
                iM11943j = obj instanceof C8959y.a ? AbstractC8936k.m11943j(((C8959y.a) obj).getNumber()) : AbstractC8936k.m11943j(((Integer) obj).intValue());
                return iM11943j + iM11941h;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m12055c(b<?> bVar, Object obj) {
        bVar.getClass();
        return m12054b(null, 0, obj);
    }

    /* JADX INFO: renamed from: d */
    public static int m12056d(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        entry.getValue();
        bVar.mo12065h();
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public static <T extends b<T>> boolean m12057f(Map.Entry<T, Object> entry) {
        entry.getKey().mo12065h();
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public static void m12058k(AbstractC8936k abstractC8936k, EnumC8949q0 enumC8949q0, int i10, Object obj) throws IOException {
        if (enumC8949q0 == EnumC8949q0.GROUP) {
            abstractC8936k.mo11946C(i10, 3);
            ((InterfaceC8907Q) obj).mo11752b(abstractC8936k);
            abstractC8936k.mo11946C(i10, 4);
        }
        abstractC8936k.mo11946C(i10, enumC8949q0.m12053e());
        switch (a.f31213b[enumC8949q0.ordinal()]) {
            case 1:
                abstractC8936k.mo11960t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 2:
                abstractC8936k.mo11958r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 3:
                abstractC8936k.mo11950G(((Long) obj).longValue());
                break;
            case 4:
                abstractC8936k.mo11950G(((Long) obj).longValue());
                break;
            case 5:
                abstractC8936k.mo11962v(((Integer) obj).intValue());
                break;
            case 6:
                abstractC8936k.mo11960t(((Long) obj).longValue());
                break;
            case 7:
                abstractC8936k.mo11958r(((Integer) obj).intValue());
                break;
            case 8:
                abstractC8936k.mo11952l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 9:
                ((InterfaceC8907Q) obj).mo11752b(abstractC8936k);
                break;
            case 10:
                abstractC8936k.mo11964x((InterfaceC8907Q) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC8930h)) {
                    abstractC8936k.mo11945B((String) obj);
                } else {
                    abstractC8936k.mo11956p((AbstractC8930h) obj);
                }
                break;
            case 12:
                if (!(obj instanceof AbstractC8930h)) {
                    byte[] bArr = (byte[]) obj;
                    abstractC8936k.mo11954n(bArr.length, bArr);
                } else {
                    abstractC8936k.mo11956p((AbstractC8930h) obj);
                }
                break;
            case 13:
                abstractC8936k.mo11948E(((Integer) obj).intValue());
                break;
            case 14:
                abstractC8936k.mo11958r(((Integer) obj).intValue());
                break;
            case 15:
                abstractC8936k.mo11960t(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                abstractC8936k.mo11948E((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                abstractC8936k.mo11950G((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 18:
                if (!(obj instanceof C8959y.a)) {
                    abstractC8936k.mo11962v(((Integer) obj).intValue());
                } else {
                    abstractC8936k.mo11962v(((C8959y.a) obj).getNumber());
                }
                break;
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C8952s<T> clone() {
        C8952s<T> c8952s = new C8952s<>();
        C8931h0 c8931h0 = this.f31209a;
        if (c8931h0.f31148a.size() > 0) {
            Map.Entry<b<Object>, Object> entryM11902c = c8931h0.m11902c(0);
            c8952s.m12064j(entryM11902c.getKey(), entryM11902c.getValue());
            throw null;
        }
        Iterator it = c8931h0.m11903d().iterator();
        if (!it.hasNext()) {
            c8952s.f31211c = this.f31211c;
            return c8952s;
        }
        Map.Entry entry = (Map.Entry) it.next();
        c8952s.m12064j((b) entry.getKey(), entry.getValue());
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m12060e() {
        C8931h0 c8931h0 = this.f31209a;
        if (c8931h0.f31148a.size() > 0) {
            m12057f(c8931h0.m11902c(0));
            throw null;
        }
        Iterator it = c8931h0.m11903d().iterator();
        if (!it.hasNext()) {
            return true;
        }
        m12057f((Map.Entry) it.next());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8952s) {
            return this.f31209a.equals(((C8952s) obj).f31209a);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final Iterator<Map.Entry<T, Object>> m12061g() {
        C8931h0 c8931h0 = this.f31209a;
        if (c8931h0.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f31211c ? new C8892B.b(((C8933i0.e) c8931h0.entrySet()).iterator()) : ((C8933i0.e) c8931h0.entrySet()).iterator();
    }

    /* JADX INFO: renamed from: h */
    public final void m12062h() {
        if (this.f31210b) {
            return;
        }
        C8931h0 c8931h0 = this.f31209a;
        int size = c8931h0.f31148a.size();
        for (int i10 = 0; i10 < size; i10++) {
            Map.Entry<b<Object>, Object> entryM11902c = c8931h0.m11902c(i10);
            if (entryM11902c.getValue() instanceof AbstractC8957w) {
                AbstractC8957w abstractC8957w = (AbstractC8957w) entryM11902c.getValue();
                abstractC8957w.getClass();
                C8921c0 c8921c0 = C8921c0.f31102c;
                c8921c0.getClass();
                c8921c0.m11808a(abstractC8957w.getClass()).mo11778b(abstractC8957w);
                abstractC8957w.m12074k();
            }
        }
        c8931h0.mo11855h();
        this.f31210b = true;
    }

    public final int hashCode() {
        return this.f31209a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final void m12063i(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        boolean z10 = entry.getValue() instanceof C8892B;
        key.getClass();
        key.mo12065h();
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public final void m12064j(T t9, Object obj) {
        t9.getClass();
        t9.getClass();
        Charset charset = C8959y.f31224a;
        obj.getClass();
        int[] iArr = a.f31212a;
        throw null;
    }

    public C8952s(int i10) {
        int i11 = C8933i0.f31147g;
        this.f31209a = new C8931h0();
        m12062h();
        m12062h();
    }
}
