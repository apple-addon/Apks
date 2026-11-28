package N2;

import androidx.datastore.preferences.protobuf.AbstractC2835h;
import androidx.datastore.preferences.protobuf.AbstractC2849w;
import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.Z;
import androidx.datastore.preferences.protobuf.e0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractC2849w<g, a> implements S {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final g DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile Z<g> PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2849w.a<g, a> implements S {
        public a() {
            super(g.DEFAULT_INSTANCE);
        }
    }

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
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        AbstractC2849w.m(g.class, gVar);
    }

    public static a G() {
        return (a) ((AbstractC2849w.a) DEFAULT_INSTANCE.f(AbstractC2849w.f.NEW_BUILDER));
    }

    public static void n(g gVar, long j10) {
        gVar.valueCase_ = 4;
        gVar.value_ = Long.valueOf(j10);
    }

    public static void o(g gVar, String str) {
        gVar.getClass();
        str.getClass();
        gVar.valueCase_ = 5;
        gVar.value_ = str;
    }

    public static void p(g gVar, f fVar) {
        gVar.getClass();
        gVar.value_ = fVar;
        gVar.valueCase_ = 6;
    }

    public static void q(g gVar, double d10) {
        gVar.valueCase_ = 7;
        gVar.value_ = Double.valueOf(d10);
    }

    public static void r(g gVar, AbstractC2835h.f fVar) {
        gVar.getClass();
        gVar.valueCase_ = 8;
        gVar.value_ = fVar;
    }

    public static void t(g gVar, boolean z10) {
        gVar.valueCase_ = 1;
        gVar.value_ = Boolean.valueOf(z10);
    }

    public static void u(g gVar, float f10) {
        gVar.valueCase_ = 2;
        gVar.value_ = Float.valueOf(f10);
    }

    public static void v(g gVar, int i10) {
        gVar.valueCase_ = 3;
        gVar.value_ = Integer.valueOf(i10);
    }

    public static g y() {
        return DEFAULT_INSTANCE;
    }

    public final float A() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public final int B() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public final long C() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    public final String D() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public final f E() {
        return this.valueCase_ == 6 ? (f) this.value_ : f.p();
    }

    public final b F() {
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

    @Override // androidx.datastore.preferences.protobuf.AbstractC2849w
    public final Object f(AbstractC2849w.f fVar) {
        Z bVar;
        switch (d.f12671a[fVar.ordinal()]) {
            case 1:
                return new g();
            case 2:
                return new a();
            case 3:
                return new e0(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", f.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Z<g> z10 = PARSER;
                if (z10 != null) {
                    return z10;
                }
                synchronized (g.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC2849w.b();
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

    public final boolean w() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public final AbstractC2835h x() {
        return this.valueCase_ == 8 ? (AbstractC2835h) this.value_ : AbstractC2835h.f30667b;
    }

    public final double z() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }
}
