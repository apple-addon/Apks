package gk;

import com.google.android.gms.internal.measurement.C4625j2;
import fk.F;
import fk.o0;
import hk.AbstractC5019a;
import hk.C5038u;
import hk.X;
import hk.Y;
import kotlin.jvm.internal.G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F f58931a = C4625j2.b(o0.f58340a, "kotlinx.serialization.json.JsonUnquotedLiteral");

    public static final B a(Boolean bool) {
        return bool == null ? w.INSTANCE : new t(bool, false, null);
    }

    public static final B b(Number number) {
        return number == null ? w.INSTANCE : new t(number, false, null);
    }

    public static final B c(String str) {
        return str == null ? w.INSTANCE : new t(str, true, null);
    }

    public static final void d(l lVar, String str) {
        throw new IllegalArgumentException("Element " + G.f62970a.b(lVar.getClass()) + " is not a " + str);
    }

    public static final boolean e(B b10) {
        Boolean bool;
        kotlin.jvm.internal.l.g(b10, "<this>");
        String strD = b10.d();
        String[] strArr = Y.f59328a;
        kotlin.jvm.internal.l.g(strD, "<this>");
        if (strD.equalsIgnoreCase("true")) {
            bool = Boolean.TRUE;
        } else {
            bool = strD.equalsIgnoreCase("false") ? Boolean.FALSE : null;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        throw new IllegalStateException(b10 + " does not represent a Boolean");
    }

    public static final Boolean f(B b10) {
        kotlin.jvm.internal.l.g(b10, "<this>");
        String strD = b10.d();
        String[] strArr = Y.f59328a;
        kotlin.jvm.internal.l.g(strD, "<this>");
        if (strD.equalsIgnoreCase("true")) {
            return Boolean.TRUE;
        }
        if (strD.equalsIgnoreCase("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static final String g(B b10) {
        if (b10 instanceof w) {
            return null;
        }
        return b10.d();
    }

    public static final int h(B b10) {
        kotlin.jvm.internal.l.g(b10, "<this>");
        try {
            long jO = o(b10);
            if (-2147483648L <= jO && jO <= 2147483647L) {
                return (int) jO;
            }
            throw new NumberFormatException(b10.d() + " is not an Int");
        } catch (C5038u e10) {
            throw new NumberFormatException(e10.getMessage());
        }
    }

    public static final Integer i(B b10) {
        Long lValueOf;
        kotlin.jvm.internal.l.g(b10, "<this>");
        try {
            lValueOf = Long.valueOf(o(b10));
        } catch (C5038u unused) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (-2147483648L <= jLongValue && jLongValue <= 2147483647L) {
                return Integer.valueOf((int) jLongValue);
            }
        }
        return null;
    }

    public static final C5006d j(l lVar) {
        C5006d c5006d = lVar instanceof C5006d ? (C5006d) lVar : null;
        if (c5006d != null) {
            return c5006d;
        }
        d(lVar, "JsonArray");
        throw null;
    }

    public static final y k(l lVar) {
        kotlin.jvm.internal.l.g(lVar, "<this>");
        y yVar = lVar instanceof y ? (y) lVar : null;
        if (yVar != null) {
            return yVar;
        }
        d(lVar, "JsonObject");
        throw null;
    }

    public static final B l(l lVar) {
        kotlin.jvm.internal.l.g(lVar, "<this>");
        B b10 = lVar instanceof B ? (B) lVar : null;
        if (b10 != null) {
            return b10;
        }
        d(lVar, "JsonPrimitive");
        throw null;
    }

    public static final long m(B b10) {
        kotlin.jvm.internal.l.g(b10, "<this>");
        try {
            return o(b10);
        } catch (C5038u e10) {
            throw new NumberFormatException(e10.getMessage());
        }
    }

    public static final Long n(B b10) {
        kotlin.jvm.internal.l.g(b10, "<this>");
        try {
            return Long.valueOf(o(b10));
        } catch (C5038u unused) {
            return null;
        }
    }

    public static final long o(B b10) {
        kotlin.jvm.internal.l.g(b10, "<this>");
        X x10 = new X(b10.d());
        long jI = x10.i();
        if (x10.f() == 10) {
            return jI;
        }
        int i10 = x10.f59330a;
        int i11 = i10 - 1;
        String str = x10.f59327e;
        AbstractC5019a.r(x10, F9.j.c("Expected input to contain a single valid number, but got '", (i10 == str.length() || i11 < 0) ? "EOF" : String.valueOf(str.charAt(i11)), "' after it"), i11, null, 4);
        throw null;
    }
}
