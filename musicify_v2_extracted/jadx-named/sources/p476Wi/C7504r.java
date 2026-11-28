package p476Wi;

import ai.C8537n;
import kotlin.jvm.internal.C19981l;
import p040Bi.EnumC0425p;
import p149Gj.C1708A;
import p150H.C1787a;
import p754lj.EnumC20409c;

/* JADX INFO: renamed from: Wi.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7504r {

    /* JADX INFO: renamed from: Wi.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f25484a;

        static {
            int[] iArr = new int[EnumC0425p.values().length];
            try {
                iArr[EnumC0425p.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0425p.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0425p.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC0425p.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC0425p.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC0425p.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC0425p.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC0425p.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f25484a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC7503q m9955a(String representation) {
        EnumC20409c enumC20409c;
        C19981l.m26525g(representation, "representation");
        char cCharAt = representation.charAt(0);
        EnumC20409c[] enumC20409cArrValues = EnumC20409c.values();
        int length = enumC20409cArrValues.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                enumC20409c = null;
                break;
            }
            enumC20409c = enumC20409cArrValues[i10];
            if (enumC20409c.m26904n().charAt(0) == cCharAt) {
                break;
            }
            i10++;
        }
        if (enumC20409c != null) {
            return new AbstractC7503q.c(enumC20409c);
        }
        if (cCharAt == 'V') {
            return new AbstractC7503q.c(null);
        }
        if (cCharAt == '[') {
            String strSubstring = representation.substring(1);
            C19981l.m26524f(strSubstring, "substring(...)");
            return new AbstractC7503q.a(m9955a(strSubstring));
        }
        if (cCharAt == 'L') {
            C1708A.m2852I(representation, ';');
        }
        String strSubstring2 = representation.substring(1, representation.length() - 1);
        C19981l.m26524f(strSubstring2, "substring(...)");
        return new AbstractC7503q.b(strSubstring2);
    }

    /* JADX INFO: renamed from: b */
    public static String m9956b(AbstractC7503q type) {
        String strM26904n;
        C19981l.m26525g(type, "type");
        if (type instanceof AbstractC7503q.a) {
            return "[" + m9956b(((AbstractC7503q.a) type).f25481i);
        }
        if (type instanceof AbstractC7503q.c) {
            EnumC20409c enumC20409c = ((AbstractC7503q.c) type).f25483i;
            return (enumC20409c == null || (strM26904n = enumC20409c.m26904n()) == null) ? "V" : strM26904n;
        }
        if (type instanceof AbstractC7503q.b) {
            return C1787a.m3020f(new StringBuilder("L"), ((AbstractC7503q.b) type).f25482i, ';');
        }
        throw new C8537n();
    }
}
