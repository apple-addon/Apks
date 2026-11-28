package androidx.glance.appwidget.protobuf;

import androidx.glance.appwidget.protobuf.C9116t.b;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9116t<T extends b<T>> {

    /* JADX INFO: renamed from: d */
    public static final C9116t<?> f31837d = new C9116t<>(0);

    /* JADX INFO: renamed from: a */
    public final C9095i0 f31838a;

    /* JADX INFO: renamed from: b */
    public boolean f31839b;

    /* JADX INFO: renamed from: c */
    public boolean f31840c;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31841a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f31842b;

        static {
            int[] iArr = new int[EnumC9113r0.values().length];
            f31842b = iArr;
            try {
                iArr[EnumC9113r0.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31842b[EnumC9113r0.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31842b[EnumC9113r0.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31842b[EnumC9113r0.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31842b[EnumC9113r0.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f31842b[EnumC9113r0.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f31842b[EnumC9113r0.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f31842b[EnumC9113r0.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f31842b[EnumC9113r0.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f31842b[EnumC9113r0.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f31842b[EnumC9113r0.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f31842b[EnumC9113r0.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f31842b[EnumC9113r0.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f31842b[EnumC9113r0.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f31842b[EnumC9113r0.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f31842b[EnumC9113r0.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f31842b[EnumC9113r0.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f31842b[EnumC9113r0.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[EnumC9115s0.values().length];
            f31841a = iArr2;
            try {
                iArr2[EnumC9115s0.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f31841a[EnumC9115s0.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f31841a[EnumC9115s0.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f31841a[EnumC9115s0.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f31841a[EnumC9115s0.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f31841a[EnumC9115s0.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f31841a[EnumC9115s0.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f31841a[EnumC9115s0.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f31841a[EnumC9115s0.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.t$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T extends b<T>> extends Comparable<T> {
        /* JADX INFO: renamed from: h */
        EnumC9115s0 mo12744h();
    }

    public C9116t() {
        int i10 = C9097j0.f31777g;
        this.f31838a = new C9095i0();
    }

    /* JADX INFO: renamed from: b */
    public static int m12735b(b<?> bVar, Object obj) {
        int serializedSize;
        int iM12622i;
        bVar.getClass();
        int iM12621h = AbstractC9100l.m12621h(0);
        if (EnumC9113r0.GROUP == null) {
            iM12621h *= 2;
        }
        Enum r10 = null;
        int iM12623j = 4;
        switch (a.f31842b[r10.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                Logger logger = AbstractC9100l.f31800b;
                iM12623j = 8;
                return iM12623j + iM12621h;
            case 2:
                ((Float) obj).getClass();
                Logger logger2 = AbstractC9100l.f31800b;
                return iM12623j + iM12621h;
            case 3:
                iM12623j = AbstractC9100l.m12623j(((Long) obj).longValue());
                return iM12623j + iM12621h;
            case 4:
                iM12623j = AbstractC9100l.m12623j(((Long) obj).longValue());
                return iM12623j + iM12621h;
            case 5:
                iM12623j = AbstractC9100l.m12623j(((Integer) obj).intValue());
                return iM12623j + iM12621h;
            case 6:
                ((Long) obj).getClass();
                Logger logger3 = AbstractC9100l.f31800b;
                iM12623j = 8;
                return iM12623j + iM12621h;
            case 7:
                ((Integer) obj).getClass();
                Logger logger4 = AbstractC9100l.f31800b;
                return iM12623j + iM12621h;
            case 8:
                ((Boolean) obj).getClass();
                Logger logger5 = AbstractC9100l.f31800b;
                iM12623j = 1;
                return iM12623j + iM12621h;
            case 9:
                Logger logger6 = AbstractC9100l.f31800b;
                iM12623j = ((InterfaceC9070S) obj).getSerializedSize();
                return iM12623j + iM12621h;
            case 10:
                if (obj instanceof C9055C) {
                    iM12623j = AbstractC9100l.m12617d((C9055C) obj);
                } else {
                    Logger logger7 = AbstractC9100l.f31800b;
                    serializedSize = ((InterfaceC9070S) obj).getSerializedSize();
                    iM12622i = AbstractC9100l.m12622i(serializedSize);
                    iM12623j = iM12622i + serializedSize;
                }
                return iM12623j + iM12621h;
            case 11:
                iM12623j = obj instanceof AbstractC9094i ? AbstractC9100l.m12616c((AbstractC9094i) obj) : AbstractC9100l.m12620g((String) obj);
                return iM12623j + iM12621h;
            case 12:
                if (obj instanceof AbstractC9094i) {
                    iM12623j = AbstractC9100l.m12616c((AbstractC9094i) obj);
                } else {
                    Logger logger8 = AbstractC9100l.f31800b;
                    serializedSize = ((byte[]) obj).length;
                    iM12622i = AbstractC9100l.m12622i(serializedSize);
                    iM12623j = iM12622i + serializedSize;
                }
                return iM12623j + iM12621h;
            case 13:
                iM12623j = AbstractC9100l.m12622i(((Integer) obj).intValue());
                return iM12623j + iM12621h;
            case 14:
                ((Integer) obj).getClass();
                Logger logger9 = AbstractC9100l.f31800b;
                return iM12623j + iM12621h;
            case 15:
                ((Long) obj).getClass();
                Logger logger10 = AbstractC9100l.f31800b;
                iM12623j = 8;
                return iM12623j + iM12621h;
            case 16:
                iM12623j = AbstractC9100l.m12618e(((Integer) obj).intValue());
                return iM12623j + iM12621h;
            case 17:
                iM12623j = AbstractC9100l.m12619f(((Long) obj).longValue());
                return iM12623j + iM12621h;
            case 18:
                iM12623j = obj instanceof C9123z.a ? AbstractC9100l.m12623j(((C9123z.a) obj).getNumber()) : AbstractC9100l.m12623j(((Integer) obj).intValue());
                return iM12623j + iM12621h;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m12736c(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        entry.getValue();
        bVar.mo12744h();
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public static <T extends b<T>> boolean m12737e(Map.Entry<T, Object> entry) {
        entry.getKey().mo12744h();
        throw null;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C9116t<T> clone() {
        C9116t<T> c9116t = new C9116t<>();
        C9095i0 c9095i0 = this.f31838a;
        if (c9095i0.f31778a.size() > 0) {
            Map.Entry<b<Object>, Object> entryM12583c = c9095i0.m12583c(0);
            c9116t.m12743i(entryM12583c.getKey(), entryM12583c.getValue());
            throw null;
        }
        Iterator it = c9095i0.m12584d().iterator();
        if (!it.hasNext()) {
            c9116t.f31840c = this.f31840c;
            return c9116t;
        }
        Map.Entry entry = (Map.Entry) it.next();
        c9116t.m12743i((b) entry.getKey(), entry.getValue());
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12739d() {
        C9095i0 c9095i0 = this.f31838a;
        if (c9095i0.f31778a.size() > 0) {
            m12737e(c9095i0.m12583c(0));
            throw null;
        }
        Iterator it = c9095i0.m12584d().iterator();
        if (!it.hasNext()) {
            return true;
        }
        m12737e((Map.Entry) it.next());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C9116t) {
            return this.f31838a.equals(((C9116t) obj).f31838a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final Iterator<Map.Entry<T, Object>> m12740f() {
        C9095i0 c9095i0 = this.f31838a;
        if (c9095i0.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f31840c ? new C9055C.b(((C9097j0.e) c9095i0.entrySet()).iterator()) : ((C9097j0.e) c9095i0.entrySet()).iterator();
    }

    /* JADX INFO: renamed from: g */
    public final void m12741g() {
        if (this.f31839b) {
            return;
        }
        C9095i0 c9095i0 = this.f31838a;
        int size = c9095i0.f31778a.size();
        for (int i10 = 0; i10 < size; i10++) {
            Map.Entry<b<Object>, Object> entryM12583c = c9095i0.m12583c(i10);
            if (entryM12583c.getValue() instanceof AbstractC9121x) {
                AbstractC9121x abstractC9121x = (AbstractC9121x) entryM12583c.getValue();
                abstractC9121x.getClass();
                C9085d0 c9085d0 = C9085d0.f31729c;
                c9085d0.getClass();
                c9085d0.m12476a(abstractC9121x.getClass()).mo12443b(abstractC9121x);
                abstractC9121x.m12755n();
            }
        }
        c9095i0.mo12534h();
        this.f31839b = true;
    }

    /* JADX INFO: renamed from: h */
    public final void m12742h(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        boolean z10 = entry.getValue() instanceof C9055C;
        key.getClass();
        key.mo12744h();
        throw null;
    }

    public final int hashCode() {
        return this.f31838a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final void m12743i(T t9, Object obj) {
        t9.getClass();
        t9.getClass();
        Charset charset = C9123z.f31854a;
        obj.getClass();
        int[] iArr = a.f31841a;
        throw null;
    }

    public C9116t(int i10) {
        int i11 = C9097j0.f31777g;
        this.f31838a = new C9095i0();
        m12741g();
        m12741g();
    }
}
