package androidx.glance.appwidget.protobuf;

import androidx.glance.appwidget.protobuf.C2896t.b;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2896t<T extends b<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2896t<?> f31372d = new C2896t<>(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0 f31373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f31374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31375c;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f31377b;

        static {
            int[] iArr = new int[r0.values().length];
            f31377b = iArr;
            try {
                iArr[r0.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31377b[r0.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31377b[r0.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31377b[r0.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31377b[r0.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f31377b[r0.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f31377b[r0.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f31377b[r0.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f31377b[r0.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f31377b[r0.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f31377b[r0.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f31377b[r0.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f31377b[r0.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f31377b[r0.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f31377b[r0.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f31377b[r0.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f31377b[r0.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f31377b[r0.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[s0.values().length];
            f31376a = iArr2;
            try {
                iArr2[s0.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f31376a[s0.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f31376a[s0.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f31376a[s0.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f31376a[s0.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f31376a[s0.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f31376a[s0.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f31376a[s0.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f31376a[s0.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.t$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T extends b<T>> extends Comparable<T> {
        s0 h();
    }

    public C2896t() {
        int i10 = j0.f31312g;
        this.f31373a = new i0();
    }

    public static int b(b<?> bVar, Object obj) {
        int serializedSize;
        int i10;
        bVar.getClass();
        int iH = AbstractC2889l.h(0);
        if (r0.GROUP == null) {
            iH *= 2;
        }
        Enum r10 = null;
        int iJ = 4;
        switch (a.f31377b[r10.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                Logger logger = AbstractC2889l.f31335b;
                iJ = 8;
                return iJ + iH;
            case 2:
                ((Float) obj).getClass();
                Logger logger2 = AbstractC2889l.f31335b;
                return iJ + iH;
            case 3:
                iJ = AbstractC2889l.j(((Long) obj).longValue());
                return iJ + iH;
            case 4:
                iJ = AbstractC2889l.j(((Long) obj).longValue());
                return iJ + iH;
            case 5:
                iJ = AbstractC2889l.j(((Integer) obj).intValue());
                return iJ + iH;
            case 6:
                ((Long) obj).getClass();
                Logger logger3 = AbstractC2889l.f31335b;
                iJ = 8;
                return iJ + iH;
            case 7:
                ((Integer) obj).getClass();
                Logger logger4 = AbstractC2889l.f31335b;
                return iJ + iH;
            case 8:
                ((Boolean) obj).getClass();
                Logger logger5 = AbstractC2889l.f31335b;
                iJ = 1;
                return iJ + iH;
            case 9:
                Logger logger6 = AbstractC2889l.f31335b;
                iJ = ((S) obj).getSerializedSize();
                return iJ + iH;
            case 10:
                if (obj instanceof C) {
                    iJ = AbstractC2889l.d((C) obj);
                } else {
                    Logger logger7 = AbstractC2889l.f31335b;
                    serializedSize = ((S) obj).getSerializedSize();
                    i10 = AbstractC2889l.i(serializedSize);
                    iJ = i10 + serializedSize;
                }
                return iJ + iH;
            case 11:
                iJ = obj instanceof AbstractC2886i ? AbstractC2889l.c((AbstractC2886i) obj) : AbstractC2889l.g((String) obj);
                return iJ + iH;
            case 12:
                if (obj instanceof AbstractC2886i) {
                    iJ = AbstractC2889l.c((AbstractC2886i) obj);
                } else {
                    Logger logger8 = AbstractC2889l.f31335b;
                    serializedSize = ((byte[]) obj).length;
                    i10 = AbstractC2889l.i(serializedSize);
                    iJ = i10 + serializedSize;
                }
                return iJ + iH;
            case 13:
                iJ = AbstractC2889l.i(((Integer) obj).intValue());
                return iJ + iH;
            case 14:
                ((Integer) obj).getClass();
                Logger logger9 = AbstractC2889l.f31335b;
                return iJ + iH;
            case 15:
                ((Long) obj).getClass();
                Logger logger10 = AbstractC2889l.f31335b;
                iJ = 8;
                return iJ + iH;
            case 16:
                iJ = AbstractC2889l.e(((Integer) obj).intValue());
                return iJ + iH;
            case 17:
                iJ = AbstractC2889l.f(((Long) obj).longValue());
                return iJ + iH;
            case 18:
                iJ = obj instanceof C2902z.a ? AbstractC2889l.j(((C2902z.a) obj).getNumber()) : AbstractC2889l.j(((Integer) obj).intValue());
                return iJ + iH;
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
    public final C2896t<T> clone() {
        C2896t<T> c2896t = new C2896t<>();
        i0 i0Var = this.f31373a;
        if (i0Var.f31313a.size() > 0) {
            Map.Entry<b<Object>, Object> entryC = i0Var.c(0);
            c2896t.i(entryC.getKey(), entryC.getValue());
            throw null;
        }
        Iterator it = i0Var.d().iterator();
        if (!it.hasNext()) {
            c2896t.f31375c = this.f31375c;
            return c2896t;
        }
        Map.Entry entry = (Map.Entry) it.next();
        c2896t.i((b) entry.getKey(), entry.getValue());
        throw null;
    }

    public final boolean d() {
        i0 i0Var = this.f31373a;
        if (i0Var.f31313a.size() > 0) {
            e(i0Var.c(0));
            throw null;
        }
        Iterator it = i0Var.d().iterator();
        if (!it.hasNext()) {
            return true;
        }
        e((Map.Entry) it.next());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2896t) {
            return this.f31373a.equals(((C2896t) obj).f31373a);
        }
        return false;
    }

    public final Iterator<Map.Entry<T, Object>> f() {
        i0 i0Var = this.f31373a;
        if (i0Var.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f31375c ? new C.b(((j0.e) i0Var.entrySet()).iterator()) : ((j0.e) i0Var.entrySet()).iterator();
    }

    public final void g() {
        if (this.f31374b) {
            return;
        }
        i0 i0Var = this.f31373a;
        int size = i0Var.f31313a.size();
        for (int i10 = 0; i10 < size; i10++) {
            Map.Entry<b<Object>, Object> entryC = i0Var.c(i10);
            if (entryC.getValue() instanceof AbstractC2900x) {
                AbstractC2900x abstractC2900x = (AbstractC2900x) entryC.getValue();
                abstractC2900x.getClass();
                d0 d0Var = d0.f31265c;
                d0Var.getClass();
                d0Var.a(abstractC2900x.getClass()).b(abstractC2900x);
                abstractC2900x.n();
            }
        }
        i0Var.h();
        this.f31374b = true;
    }

    public final void h(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        boolean z10 = entry.getValue() instanceof C;
        key.getClass();
        key.h();
        throw null;
    }

    public final int hashCode() {
        return this.f31373a.hashCode();
    }

    public final void i(T t9, Object obj) {
        t9.getClass();
        t9.getClass();
        Charset charset = C2902z.f31389a;
        obj.getClass();
        int[] iArr = a.f31376a;
        throw null;
    }

    public C2896t(int i10) {
        int i11 = j0.f31312g;
        this.f31373a = new i0();
        g();
        g();
    }
}
