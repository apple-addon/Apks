package p276N2;

import androidx.datastore.preferences.protobuf.AbstractC8930h;
import androidx.datastore.preferences.protobuf.AbstractC8957w;
import androidx.datastore.preferences.protobuf.C8925e0;
import androidx.datastore.preferences.protobuf.InterfaceC8908S;
import androidx.datastore.preferences.protobuf.InterfaceC8915Z;

/* JADX INFO: renamed from: N2.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3810g extends AbstractC8957w<C3810g, a> implements InterfaceC8908S {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final C3810g DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile InterfaceC8915Z<C3810g> PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    /* JADX INFO: renamed from: N2.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC8957w.a<C3810g, a> implements InterfaceC8908S {
        public a() {
            super(C3810g.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: N2.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public enum b {
        BOOLEAN(1),
        FLOAT(2),
        INTEGER(3),
        LONG(4),
        STRING(5),
        STRING_SET(6),
        DOUBLE(7),
        BYTES(8),
        VALUE_NOT_SET(0);

        private final int value;

        b(int i10) {
            this.value = i10;
        }
    }

    static {
        C3810g c3810g = new C3810g();
        DEFAULT_INSTANCE = c3810g;
        AbstractC8957w.m12072m(C3810g.class, c3810g);
    }

    /* JADX INFO: renamed from: G */
    public static a m5789G() {
        return (a) ((AbstractC8957w.a) DEFAULT_INSTANCE.mo5782f(AbstractC8957w.f.NEW_BUILDER));
    }

    /* JADX INFO: renamed from: n */
    public static void m5790n(C3810g c3810g, long j10) {
        c3810g.valueCase_ = 4;
        c3810g.value_ = Long.valueOf(j10);
    }

    /* JADX INFO: renamed from: o */
    public static void m5791o(C3810g c3810g, String str) {
        c3810g.getClass();
        str.getClass();
        c3810g.valueCase_ = 5;
        c3810g.value_ = str;
    }

    /* JADX INFO: renamed from: p */
    public static void m5792p(C3810g c3810g, C3809f c3809f) {
        c3810g.getClass();
        c3810g.value_ = c3809f;
        c3810g.valueCase_ = 6;
    }

    /* JADX INFO: renamed from: q */
    public static void m5793q(C3810g c3810g, double d10) {
        c3810g.valueCase_ = 7;
        c3810g.value_ = Double.valueOf(d10);
    }

    /* JADX INFO: renamed from: r */
    public static void m5794r(C3810g c3810g, AbstractC8930h.f fVar) {
        c3810g.getClass();
        c3810g.valueCase_ = 8;
        c3810g.value_ = fVar;
    }

    /* JADX INFO: renamed from: t */
    public static void m5796t(C3810g c3810g, boolean z10) {
        c3810g.valueCase_ = 1;
        c3810g.value_ = Boolean.valueOf(z10);
    }

    /* JADX INFO: renamed from: u */
    public static void m5797u(C3810g c3810g, float f10) {
        c3810g.valueCase_ = 2;
        c3810g.value_ = Float.valueOf(f10);
    }

    /* JADX INFO: renamed from: v */
    public static void m5798v(C3810g c3810g, int i10) {
        c3810g.valueCase_ = 3;
        c3810g.value_ = Integer.valueOf(i10);
    }

    /* JADX INFO: renamed from: y */
    public static C3810g m5799y() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: A */
    public final float m5800A() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: B */
    public final int m5801B() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: C */
    public final long m5802C() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: D */
    public final String m5803D() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    /* JADX INFO: renamed from: E */
    public final C3809f m5804E() {
        return this.valueCase_ == 6 ? (C3809f) this.value_ : C3809f.m5786p();
    }

    /* JADX INFO: renamed from: F */
    public final b m5805F() {
        switch (this.valueCase_) {
            case 0:
                return b.VALUE_NOT_SET;
            case 1:
                return b.BOOLEAN;
            case 2:
                return b.FLOAT;
            case 3:
                return b.INTEGER;
            case 4:
                return b.LONG;
            case 5:
                return b.STRING;
            case 6:
                return b.STRING_SET;
            case 7:
                return b.DOUBLE;
            case 8:
                return b.BYTES;
            default:
                return null;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8957w
    /* JADX INFO: renamed from: f */
    public final Object mo5782f(AbstractC8957w.f fVar) {
        InterfaceC8915Z bVar;
        switch (C3807d.f12825a[fVar.ordinal()]) {
            case 1:
                return new C3810g();
            case 2:
                return new a();
            case 3:
                return new C8925e0(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", C3809f.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC8915Z<C3810g> interfaceC8915Z = PARSER;
                if (interfaceC8915Z != null) {
                    return interfaceC8915Z;
                }
                synchronized (C3810g.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC8957w.b();
                            PARSER = bVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: w */
    public final boolean m5806w() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public final AbstractC8930h m5807x() {
        return this.valueCase_ == 8 ? (AbstractC8930h) this.value_ : AbstractC8930h.f31122b;
    }

    /* JADX INFO: renamed from: z */
    public final double m5808z() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }
}
