package p718jh;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import p096E8.C1038i;
import p118F9.C1364j;
import p195J3.C2462J;
import p646fh.C18473d;
import p697ih.C19215c;
import p697ih.EnumC19213a;
import p697ih.EnumC19214b;

/* JADX INFO: renamed from: jh.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19567e {

    /* JADX INFO: renamed from: a */
    public final String f62845a;

    /* JADX INFO: renamed from: b */
    public final boolean f62846b;

    /* JADX INFO: renamed from: c */
    public final C18473d f62847c;

    /* JADX INFO: renamed from: d */
    public final EnumC19213a f62848d;

    /* JADX INFO: renamed from: jh.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f62849a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f62850b;

        static {
            int[] iArr = new int[EnumC19214b.values().length];
            f62850b = iArr;
            try {
                iArr[EnumC19214b.KANJI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62850b[EnumC19214b.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62850b[EnumC19214b.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62850b[EnumC19214b.BYTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f62850b[EnumC19214b.ECI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[d.values().length];
            f62849a = iArr2;
            try {
                iArr2[d.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f62849a[d.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f62849a[d.LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: renamed from: jh.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: a */
        public final EnumC19214b f62851a;

        /* JADX INFO: renamed from: b */
        public final int f62852b;

        /* JADX INFO: renamed from: c */
        public final int f62853c;

        /* JADX INFO: renamed from: d */
        public final int f62854d;

        /* JADX INFO: renamed from: e */
        public final b f62855e;

        /* JADX INFO: renamed from: f */
        public final int f62856f;

        public b(C19567e c19567e, EnumC19214b enumC19214b, int i10, int i11, int i12, b bVar, C19215c c19215c) {
            this.f62851a = enumC19214b;
            this.f62852b = i10;
            EnumC19214b enumC19214b2 = EnumC19214b.BYTE;
            int i13 = (enumC19214b == enumC19214b2 || bVar == null) ? i11 : bVar.f62853c;
            this.f62853c = i13;
            this.f62854d = i12;
            this.f62855e = bVar;
            boolean z10 = false;
            int iM25595e = bVar != null ? bVar.f62856f : 0;
            if ((enumC19214b == enumC19214b2 && bVar == null && i13 != 0) || (bVar != null && i13 != bVar.f62853c)) {
                z10 = true;
            }
            iM25595e = (bVar == null || enumC19214b != bVar.f62851a || z10) ? iM25595e + enumC19214b.m25595e(c19215c) + 4 : iM25595e;
            int i14 = a.f62850b[enumC19214b.ordinal()];
            if (i14 == 1) {
                iM25595e += 13;
            } else if (i14 == 2) {
                iM25595e += i12 == 1 ? 6 : 11;
            } else if (i14 == 3) {
                iM25595e += i12 != 1 ? i12 == 2 ? 7 : 10 : 4;
            } else if (i14 == 4) {
                iM25595e += c19567e.f62845a.substring(i10, i12 + i10).getBytes(c19567e.f62847c.f59713a[i11].charset()).length * 8;
                if (z10) {
                    iM25595e += 12;
                }
            }
            this.f62856f = iM25595e;
        }
    }

    /* JADX INFO: renamed from: jh.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a */
        public final ArrayList f62857a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final C19215c f62858b;

        /* JADX INFO: renamed from: jh.e$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public final class a {

            /* JADX INFO: renamed from: a */
            public final EnumC19214b f62860a;

            /* JADX INFO: renamed from: b */
            public final int f62861b;

            /* JADX INFO: renamed from: c */
            public final int f62862c;

            /* JADX INFO: renamed from: d */
            public final int f62863d;

            public a(EnumC19214b enumC19214b, int i10, int i11, int i12) {
                this.f62860a = enumC19214b;
                this.f62861b = i10;
                this.f62862c = i11;
                this.f62863d = i12;
            }

            /* JADX INFO: renamed from: a */
            public final int m25960a() {
                EnumC19214b enumC19214b = EnumC19214b.BYTE;
                EnumC19214b enumC19214b2 = this.f62860a;
                int i10 = this.f62863d;
                if (enumC19214b2 != enumC19214b) {
                    return i10;
                }
                C19567e c19567e = C19567e.this;
                C18473d c18473d = c19567e.f62847c;
                int i11 = this.f62861b;
                return c19567e.f62845a.substring(i11, i10 + i11).getBytes(c18473d.f59713a[this.f62862c].charset()).length;
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder();
                EnumC19214b enumC19214b = this.f62860a;
                sb2.append(enumC19214b);
                sb2.append('(');
                EnumC19214b enumC19214b2 = EnumC19214b.ECI;
                c cVar = c.this;
                if (enumC19214b == enumC19214b2) {
                    sb2.append(C19567e.this.f62847c.f59713a[this.f62862c].charset().displayName());
                } else {
                    String str = C19567e.this.f62845a;
                    int i10 = this.f62861b;
                    String strSubstring = str.substring(i10, this.f62863d + i10);
                    StringBuilder sb3 = new StringBuilder();
                    for (int i11 = 0; i11 < strSubstring.length(); i11++) {
                        if (strSubstring.charAt(i11) < ' ' || strSubstring.charAt(i11) > '~') {
                            sb3.append('.');
                        } else {
                            sb3.append(strSubstring.charAt(i11));
                        }
                    }
                    sb2.append(sb3.toString());
                }
                sb2.append(')');
                return sb2.toString();
            }
        }

        public c(C19215c c19215c, b bVar) {
            int i10;
            EnumC19213a enumC19213a;
            EnumC19214b enumC19214b;
            int i11;
            b bVar2 = bVar;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                i10 = 1;
                if (bVar2 == null) {
                    break;
                }
                int i14 = i12 + bVar2.f62854d;
                EnumC19214b enumC19214b2 = EnumC19214b.BYTE;
                int i15 = bVar2.f62853c;
                b bVar3 = bVar2.f62855e;
                int i16 = i13;
                EnumC19214b enumC19214b3 = bVar2.f62851a;
                boolean z10 = (enumC19214b3 == enumC19214b2 && bVar3 == null && i15 != 0) || !(bVar3 == null || i15 == bVar3.f62853c);
                i10 = z10 ? 1 : i16;
                if (bVar3 == null || bVar3.f62851a != enumC19214b3 || z10) {
                    this.f62857a.add(0, new a(enumC19214b3, bVar2.f62852b, i15, i14));
                    i11 = 0;
                } else {
                    i11 = i14;
                }
                if (z10) {
                    this.f62857a.add(0, new a(EnumC19214b.ECI, bVar2.f62852b, bVar2.f62853c, 0));
                }
                i13 = i10;
                bVar2 = bVar3;
                i12 = i11;
            }
            int i17 = i13;
            if (C19567e.this.f62846b) {
                a aVar = (a) this.f62857a.get(0);
                if (aVar != null && aVar.f62860a != (enumC19214b = EnumC19214b.ECI) && i17 != 0) {
                    this.f62857a.add(0, new a(enumC19214b, 0, 0, 0));
                }
                this.f62857a.add(((a) this.f62857a.get(0)).f62860a == EnumC19214b.ECI ? 1 : 0, new a(EnumC19214b.FNC1_FIRST_POSITION, 0, 0, 0));
            }
            int i18 = c19215c.f61460a;
            int i19 = 26;
            int i20 = a.f62849a[(i18 <= 9 ? d.SMALL : i18 <= 26 ? d.MEDIUM : d.LARGE).ordinal()];
            if (i20 == 1) {
                i19 = 9;
            } else if (i20 != 2) {
                i10 = 27;
                i19 = 40;
            } else {
                i10 = 10;
            }
            int iM25959a = m25959a(c19215c);
            while (true) {
                enumC19213a = C19567e.this.f62848d;
                if (i18 >= i19 || C19565c.m25947c(iM25959a, C19215c.m25596a(i18), enumC19213a)) {
                    break;
                } else {
                    i18++;
                }
            }
            while (i18 > i10 && C19565c.m25947c(iM25959a, C19215c.m25596a(i18 - 1), enumC19213a)) {
                i18--;
            }
            this.f62858b = C19215c.m25596a(i18);
        }

        /* JADX INFO: renamed from: a */
        public final int m25959a(C19215c c19215c) {
            int i10 = 0;
            for (a aVar : this.f62857a) {
                EnumC19214b enumC19214b = aVar.f62860a;
                int iM25595e = enumC19214b.m25595e(c19215c);
                int iM3877b = iM25595e + 4;
                int i11 = a.f62850b[enumC19214b.ordinal()];
                int i12 = aVar.f62863d;
                if (i11 == 1) {
                    iM3877b += i12 * 13;
                } else if (i11 != 2) {
                    if (i11 == 3) {
                        int iM3877b2 = C2462J.m3877b(i12, 3, 10, iM3877b);
                        int i13 = i12 % 3;
                        iM3877b = iM3877b2 + (i13 != 1 ? i13 == 2 ? 7 : 0 : 4);
                    } else if (i11 == 4) {
                        iM3877b += aVar.m25960a() * 8;
                    } else if (i11 == 5) {
                        iM3877b = iM25595e + 12;
                    }
                } else {
                    iM3877b = C2462J.m3877b(i12, 2, 11, iM3877b) + (i12 % 2 == 1 ? 6 : 0);
                }
                i10 += iM3877b;
            }
            return i10;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            a aVar = null;
            for (a aVar2 : this.f62857a) {
                if (aVar != null) {
                    sb2.append(",");
                }
                sb2.append(aVar2.toString());
                aVar = aVar2;
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: jh.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public enum d {
        SMALL("version 1-9"),
        MEDIUM("version 10-26"),
        LARGE("version 27-40");

        private final String description;

        d(String str) {
            this.description = str;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.description;
        }
    }

    public C19567e(String str, Charset charset, boolean z10, EnumC19213a enumC19213a) {
        this.f62845a = str;
        this.f62846b = z10;
        this.f62847c = new C18473d(str, charset);
        this.f62848d = enumC19213a;
    }

    /* JADX INFO: renamed from: a */
    public static void m25954a(b[][][] bVarArr, int i10, b bVar) {
        b[] bVarArr2 = bVarArr[i10 + bVar.f62854d][bVar.f62853c];
        EnumC19214b enumC19214b = bVar.f62851a;
        char c10 = 0;
        if (enumC19214b != null) {
            int i11 = a.f62850b[enumC19214b.ordinal()];
            char c11 = 1;
            if (i11 != 1) {
                c10 = 2;
                if (i11 != 2) {
                    c11 = 3;
                    if (i11 != 3) {
                        if (i11 != 4) {
                            throw new IllegalStateException("Illegal mode " + enumC19214b);
                        }
                        c10 = c11;
                    }
                } else {
                    c10 = c11;
                }
            }
        }
        b bVar2 = bVarArr2[c10];
        if (bVar2 != null) {
            if (bVar2.f62856f <= bVar.f62856f) {
                return;
            }
        }
        bVarArr2[c10] = bVar;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m25955c(EnumC19214b enumC19214b, char c10) {
        int i10;
        int i11 = a.f62850b[enumC19214b.ordinal()];
        if (i11 == 1) {
            return C19565c.m25946b(String.valueOf(c10));
        }
        if (i11 == 2) {
            if (c10 < '`') {
                i10 = C19565c.f62838a[c10];
            } else {
                int[] iArr = C19565c.f62838a;
                i10 = -1;
            }
            if (i10 == -1) {
                return false;
            }
        } else if (i11 != 3) {
            if (i11 != 4) {
                return false;
            }
        } else if (c10 < '0' || c10 > '9') {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static C19215c m25956e(d dVar) {
        int i10 = a.f62849a[dVar.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? C19215c.m25596a(40) : C19215c.m25596a(26);
        }
        return C19215c.m25596a(9);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002c  */
    /* JADX INFO: renamed from: b */
    public final void m25957b(C19215c c19215c, b[][][] bVarArr, int i10, b bVar) {
        int i11;
        C18473d c18473d = this.f62847c;
        int length = c18473d.f59713a.length;
        CharsetEncoder[] charsetEncoderArr = c18473d.f59713a;
        int i12 = c18473d.f59714b;
        String str = this.f62845a;
        if (i12 >= 0) {
            char cCharAt = str.charAt(i10);
            if (charsetEncoderArr[i12].canEncode("" + cCharAt)) {
                length = i12 + 1;
            } else {
                i12 = 0;
            }
        } else {
            i12 = 0;
        }
        int i13 = length;
        for (int i14 = i12; i14 < i13; i14++) {
            char cCharAt2 = str.charAt(i10);
            if (charsetEncoderArr[i14].canEncode("" + cCharAt2)) {
                m25954a(bVarArr, i10, new b(this, EnumC19214b.BYTE, i10, i14, 1, bVar, c19215c));
            }
        }
        EnumC19214b enumC19214b = EnumC19214b.KANJI;
        if (m25955c(enumC19214b, str.charAt(i10))) {
            m25954a(bVarArr, i10, new b(this, enumC19214b, i10, 0, 1, bVar, c19215c));
        }
        int length2 = str.length();
        EnumC19214b enumC19214b2 = EnumC19214b.ALPHANUMERIC;
        int i15 = 2;
        if (m25955c(enumC19214b2, str.charAt(i10))) {
            int i16 = i10 + 1;
            m25954a(bVarArr, i10, new b(this, enumC19214b2, i10, 0, (i16 >= length2 || !m25955c(enumC19214b2, str.charAt(i16))) ? 1 : 2, bVar, c19215c));
        }
        EnumC19214b enumC19214b3 = EnumC19214b.NUMERIC;
        if (m25955c(enumC19214b3, str.charAt(i10))) {
            int i17 = i10 + 1;
            if (i17 >= length2 || !m25955c(enumC19214b3, str.charAt(i17))) {
                i11 = 1;
            } else {
                int i18 = i10 + 2;
                if (i18 < length2 && m25955c(enumC19214b3, str.charAt(i18))) {
                    i15 = 3;
                }
                i11 = i15;
            }
            m25954a(bVarArr, i10, new b(this, enumC19214b3, i10, 0, i11, bVar, c19215c));
        }
    }

    /* JADX INFO: renamed from: d */
    public final c m25958d(C19215c c19215c) throws C1038i {
        CharsetEncoder[] charsetEncoderArr;
        int i10;
        String str = this.f62845a;
        int length = str.length();
        C18473d c18473d = this.f62847c;
        int i11 = 1;
        b[][][] bVarArr = (b[][][]) Array.newInstance((Class<?>) b.class, length + 1, c18473d.f59713a.length, 4);
        m25957b(c19215c, bVarArr, 0, null);
        while (true) {
            charsetEncoderArr = c18473d.f59713a;
            if (i11 > length) {
                break;
            }
            for (int i12 = 0; i12 < charsetEncoderArr.length; i12++) {
                for (int i13 = 0; i13 < 4; i13++) {
                    b bVar = bVarArr[i11][i12][i13];
                    if (bVar != null && i11 < length) {
                        m25957b(c19215c, bVarArr, i11, bVar);
                    }
                }
            }
            i11++;
        }
        int i14 = -1;
        int i15 = Integer.MAX_VALUE;
        int i16 = -1;
        for (int i17 = 0; i17 < charsetEncoderArr.length; i17++) {
            for (int i18 = 0; i18 < 4; i18++) {
                b bVar2 = bVarArr[length][i17][i18];
                if (bVar2 != null && (i10 = bVar2.f62856f) < i15) {
                    i14 = i17;
                    i16 = i18;
                    i15 = i10;
                }
            }
        }
        if (i14 >= 0) {
            return new c(c19215c, bVarArr[length][i14][i16]);
        }
        throw new C1038i(C1364j.m2297c("Internal error: failed to encode \"", str, "\""));
    }
}
