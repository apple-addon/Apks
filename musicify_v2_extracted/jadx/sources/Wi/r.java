package Wi;

import H.C1151a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25147a;

        static {
            int[] iArr = new int[Bi.p.values().length];
            try {
                iArr[Bi.p.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Bi.p.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Bi.p.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Bi.p.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Bi.p.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Bi.p.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Bi.p.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Bi.p.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f25147a = iArr;
        }
    }

    public static q a(String representation) {
        p249lj.c cVar;
        kotlin.jvm.internal.l.g(representation, "representation");
        char cCharAt = representation.charAt(0);
        p249lj.c[] cVarArrValues = p249lj.c.values();
        int length = cVarArrValues.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                cVar = null;
                break;
            }
            cVar = cVarArrValues[i10];
            if (cVar.n().charAt(0) == cCharAt) {
                break;
            }
            i10++;
        }
        if (cVar != null) {
            return new q.c(cVar);
        }
        if (cCharAt == 'V') {
            return new q.c(null);
        }
        if (cCharAt == '[') {
            String strSubstring = representation.substring(1);
            kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
            return new q.a(a(strSubstring));
        }
        if (cCharAt == 'L') {
            Gj.A.I(representation, ';');
        }
        String strSubstring2 = representation.substring(1, representation.length() - 1);
        kotlin.jvm.internal.l.f(strSubstring2, "substring(...)");
        return new q.b(strSubstring2);
    }

    public static String b(q type) {
        String strN;
        kotlin.jvm.internal.l.g(type, "type");
        if (type instanceof q.a) {
            return "[" + b(((q.a) type).f25144i);
        }
        if (type instanceof q.c) {
            p249lj.c cVar = ((q.c) type).f25146i;
            return (cVar == null || (strN = cVar.n()) == null) ? "V" : strN;
        }
        if (type instanceof q.b) {
            return C1151a.f(new StringBuilder("L"), ((q.b) type).f25145i, ';');
        }
        throw new p020ai.n();
    }
}
