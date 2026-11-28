package p660gk;

import com.google.android.gms.internal.measurement.C17183j2;
import fk.C18517F;
import fk.C18566o0;
import hk.AbstractC18993a;
import hk.C18990X;
import hk.C18991Y;
import hk.C19015u;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;

/* JADX INFO: renamed from: gk.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18818m {

    /* JADX INFO: renamed from: a */
    public static final C18517F f60491a = C17183j2.m21551b(C18566o0.f59891a, "kotlinx.serialization.json.JsonUnquotedLiteral");

    /* JADX INFO: renamed from: a */
    public static final AbstractC18803B m25059a(Boolean bool) {
        return bool == null ? C18828w.INSTANCE : new C18825t(bool, false, null);
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC18803B m25060b(Number number) {
        return number == null ? C18828w.INSTANCE : new C18825t(number, false, null);
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC18803B m25061c(String str) {
        return str == null ? C18828w.INSTANCE : new C18825t(str, true, null);
    }

    /* JADX INFO: renamed from: d */
    public static final void m25062d(AbstractC18817l abstractC18817l, String str) {
        throw new IllegalArgumentException("Element " + C19965G.f64588a.mo26494b(abstractC18817l.getClass()) + " is not a " + str);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m25063e(AbstractC18803B abstractC18803B) {
        Boolean bool;
        C19981l.m26525g(abstractC18803B, "<this>");
        String strMo25048d = abstractC18803B.mo25048d();
        String[] strArr = C18991Y.f60890a;
        C19981l.m26525g(strMo25048d, "<this>");
        if (strMo25048d.equalsIgnoreCase("true")) {
            bool = Boolean.TRUE;
        } else {
            bool = strMo25048d.equalsIgnoreCase("false") ? Boolean.FALSE : null;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        throw new IllegalStateException(abstractC18803B + " does not represent a Boolean");
    }

    /* JADX INFO: renamed from: f */
    public static final Boolean m25064f(AbstractC18803B abstractC18803B) {
        C19981l.m26525g(abstractC18803B, "<this>");
        String strMo25048d = abstractC18803B.mo25048d();
        String[] strArr = C18991Y.f60890a;
        C19981l.m26525g(strMo25048d, "<this>");
        if (strMo25048d.equalsIgnoreCase("true")) {
            return Boolean.TRUE;
        }
        if (strMo25048d.equalsIgnoreCase("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final String m25065g(AbstractC18803B abstractC18803B) {
        if (abstractC18803B instanceof C18828w) {
            return null;
        }
        return abstractC18803B.mo25048d();
    }

    /* JADX INFO: renamed from: h */
    public static final int m25066h(AbstractC18803B abstractC18803B) {
        C19981l.m26525g(abstractC18803B, "<this>");
        try {
            long jM25073o = m25073o(abstractC18803B);
            if (-2147483648L <= jM25073o && jM25073o <= 2147483647L) {
                return (int) jM25073o;
            }
            throw new NumberFormatException(abstractC18803B.mo25048d() + " is not an Int");
        } catch (C19015u e10) {
            throw new NumberFormatException(e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: i */
    public static final Integer m25067i(AbstractC18803B abstractC18803B) {
        Long lValueOf;
        C19981l.m26525g(abstractC18803B, "<this>");
        try {
            lValueOf = Long.valueOf(m25073o(abstractC18803B));
        } catch (C19015u unused) {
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

    /* JADX INFO: renamed from: j */
    public static final C18809d m25068j(AbstractC18817l abstractC18817l) {
        C18809d c18809d = abstractC18817l instanceof C18809d ? (C18809d) abstractC18817l : null;
        if (c18809d != null) {
            return c18809d;
        }
        m25062d(abstractC18817l, "JsonArray");
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public static final C18830y m25069k(AbstractC18817l abstractC18817l) {
        C19981l.m26525g(abstractC18817l, "<this>");
        C18830y c18830y = abstractC18817l instanceof C18830y ? (C18830y) abstractC18817l : null;
        if (c18830y != null) {
            return c18830y;
        }
        m25062d(abstractC18817l, "JsonObject");
        throw null;
    }

    /* JADX INFO: renamed from: l */
    public static final AbstractC18803B m25070l(AbstractC18817l abstractC18817l) {
        C19981l.m26525g(abstractC18817l, "<this>");
        AbstractC18803B abstractC18803B = abstractC18817l instanceof AbstractC18803B ? (AbstractC18803B) abstractC18817l : null;
        if (abstractC18803B != null) {
            return abstractC18803B;
        }
        m25062d(abstractC18817l, "JsonPrimitive");
        throw null;
    }

    /* JADX INFO: renamed from: m */
    public static final long m25071m(AbstractC18803B abstractC18803B) {
        C19981l.m26525g(abstractC18803B, "<this>");
        try {
            return m25073o(abstractC18803B);
        } catch (C19015u e10) {
            throw new NumberFormatException(e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: n */
    public static final Long m25072n(AbstractC18803B abstractC18803B) {
        C19981l.m26525g(abstractC18803B, "<this>");
        try {
            return Long.valueOf(m25073o(abstractC18803B));
        } catch (C19015u unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    public static final long m25073o(AbstractC18803B abstractC18803B) {
        C19981l.m26525g(abstractC18803B, "<this>");
        C18990X c18990x = new C18990X(abstractC18803B.mo25048d());
        long jM25213i = c18990x.m25213i();
        if (c18990x.mo25194f() == 10) {
            return jM25213i;
        }
        int i10 = c18990x.f60892a;
        int i11 = i10 - 1;
        String str = c18990x.f60889e;
        AbstractC18993a.m25205r(c18990x, C1364j.m2297c("Expected input to contain a single valid number, but got '", (i10 == str.length() || i11 < 0) ? "EOF" : String.valueOf(str.charAt(i11)), "' after it"), i11, null, 4);
        throw null;
    }
}
