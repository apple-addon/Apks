package p209jh;

import E8.i;
import F9.j;
import J3.J;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f61257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p128fh.d f61258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p188ih.a f61259d;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f61260a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f61261b;

        static {
            int[] iArr = new int[p188ih.b.values().length];
            f61261b = iArr;
            try {
                iArr[p188ih.b.KANJI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61261b[p188ih.b.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61261b[p188ih.b.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61261b[p188ih.b.BYTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f61261b[p188ih.b.ECI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[d.values().length];
            f61260a = iArr2;
            try {
                iArr2[d.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f61260a[d.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f61260a[d.LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p188ih.b f61262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f61263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f61264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f61265d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final b f61266e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f61267f;

        public b(e eVar, p188ih.b bVar, int i10, int i11, int i12, b bVar2, p188ih.c cVar) {
            this.f61262a = bVar;
            this.f61263b = i10;
            p188ih.b bVar3 = p188ih.b.BYTE;
            int i13 = (bVar == bVar3 || bVar2 == null) ? i11 : bVar2.f61264c;
            this.f61264c = i13;
            this.f61265d = i12;
            this.f61266e = bVar2;
            boolean z10 = false;
            int iE = bVar2 != null ? bVar2.f61267f : 0;
            if ((bVar == bVar3 && bVar2 == null && i13 != 0) || (bVar2 != null && i13 != bVar2.f61264c)) {
                z10 = true;
            }
            iE = (bVar2 == null || bVar != bVar2.f61262a || z10) ? iE + bVar.e(cVar) + 4 : iE;
            int i14 = a.f61261b[bVar.ordinal()];
            if (i14 == 1) {
                iE += 13;
            } else if (i14 == 2) {
                iE += i12 == 1 ? 6 : 11;
            } else if (i14 == 3) {
                iE += i12 != 1 ? i12 == 2 ? 7 : 10 : 4;
            } else if (i14 == 4) {
                iE += eVar.f61256a.substring(i10, i12 + i10).getBytes(eVar.f61258c.f58165a[i11].charset()).length * 8;
                if (z10) {
                    iE += 12;
                }
            }
            this.f61267f = iE;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f61268a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p188ih.c f61269b;

        /* JADX INFO: compiled from: MusicApp */
        public final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final p188ih.b f61271a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f61272b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f61273c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final int f61274d;

            public a(p188ih.b bVar, int i10, int i11, int i12) {
                this.f61271a = bVar;
                this.f61272b = i10;
                this.f61273c = i11;
                this.f61274d = i12;
            }

            public final int a() {
                p188ih.b bVar = p188ih.b.BYTE;
                p188ih.b bVar2 = this.f61271a;
                int i10 = this.f61274d;
                if (bVar2 != bVar) {
                    return i10;
                }
                e eVar = e.this;
                p128fh.d dVar = eVar.f61258c;
                int i11 = this.f61272b;
                return eVar.f61256a.substring(i11, i10 + i11).getBytes(dVar.f58165a[this.f61273c].charset()).length;
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder();
                p188ih.b bVar = this.f61271a;
                sb2.append(bVar);
                sb2.append('(');
                p188ih.b bVar2 = p188ih.b.ECI;
                c cVar = c.this;
                if (bVar == bVar2) {
                    sb2.append(e.this.f61258c.f58165a[this.f61273c].charset().displayName());
                } else {
                    String str = e.this.f61256a;
                    int i10 = this.f61272b;
                    String strSubstring = str.substring(i10, this.f61274d + i10);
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

        public c(p188ih.c cVar, b bVar) {
            int i10;
            p188ih.a aVar;
            p188ih.b bVar2;
            int i11;
            b bVar3 = bVar;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                i10 = 1;
                if (bVar3 == null) {
                    break;
                }
                int i14 = i12 + bVar3.f61265d;
                p188ih.b bVar4 = p188ih.b.BYTE;
                int i15 = bVar3.f61264c;
                b bVar5 = bVar3.f61266e;
                int i16 = i13;
                p188ih.b bVar6 = bVar3.f61262a;
                boolean z10 = (bVar6 == bVar4 && bVar5 == null && i15 != 0) || !(bVar5 == null || i15 == bVar5.f61264c);
                i10 = z10 ? 1 : i16;
                if (bVar5 == null || bVar5.f61262a != bVar6 || z10) {
                    this.f61268a.add(0, new a(bVar6, bVar3.f61263b, i15, i14));
                    i11 = 0;
                } else {
                    i11 = i14;
                }
                if (z10) {
                    this.f61268a.add(0, new a(p188ih.b.ECI, bVar3.f61263b, bVar3.f61264c, 0));
                }
                i13 = i10;
                bVar3 = bVar5;
                i12 = i11;
            }
            int i17 = i13;
            if (e.this.f61257b) {
                a aVar2 = (a) this.f61268a.get(0);
                if (aVar2 != null && aVar2.f61271a != (bVar2 = p188ih.b.ECI) && i17 != 0) {
                    this.f61268a.add(0, new a(bVar2, 0, 0, 0));
                }
                this.f61268a.add(((a) this.f61268a.get(0)).f61271a == p188ih.b.ECI ? 1 : 0, new a(p188ih.b.FNC1_FIRST_POSITION, 0, 0, 0));
            }
            int i18 = cVar.f59892a;
            int i19 = 26;
            int i20 = a.f61260a[(i18 <= 9 ? d.SMALL : i18 <= 26 ? d.MEDIUM : d.LARGE).ordinal()];
            if (i20 == 1) {
                i19 = 9;
            } else if (i20 != 2) {
                i10 = 27;
                i19 = 40;
            } else {
                i10 = 10;
            }
            int iA = a(cVar);
            while (true) {
                aVar = e.this.f61259d;
                if (i18 >= i19 || p209jh.c.c(iA, p188ih.c.a(i18), aVar)) {
                    break;
                } else {
                    i18++;
                }
            }
            while (i18 > i10 && p209jh.c.c(iA, p188ih.c.a(i18 - 1), aVar)) {
                i18--;
            }
            this.f61269b = p188ih.c.a(i18);
        }

        public final int a(p188ih.c cVar) {
            int i10 = 0;
            for (a aVar : this.f61268a) {
                p188ih.b bVar = aVar.f61271a;
                int iE = bVar.e(cVar);
                int iB = iE + 4;
                int i11 = a.f61261b[bVar.ordinal()];
                int i12 = aVar.f61274d;
                if (i11 == 1) {
                    iB += i12 * 13;
                } else if (i11 != 2) {
                    if (i11 == 3) {
                        int iB2 = J.b(i12, 3, 10, iB);
                        int i13 = i12 % 3;
                        iB = iB2 + (i13 != 1 ? i13 == 2 ? 7 : 0 : 4);
                    } else if (i11 == 4) {
                        iB += aVar.a() * 8;
                    } else if (i11 == 5) {
                        iB = iE + 12;
                    }
                } else {
                    iB = J.b(i12, 2, 11, iB) + (i12 % 2 == 1 ? 6 : 0);
                }
                i10 += iB;
            }
            return i10;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            a aVar = null;
            for (a aVar2 : this.f61268a) {
                if (aVar != null) {
                    sb2.append(",");
                }
                sb2.append(aVar2.toString());
                aVar = aVar2;
            }
            return sb2.toString();
        }
    }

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

    public e(String str, Charset charset, boolean z10, p188ih.a aVar) {
        this.f61256a = str;
        this.f61257b = z10;
        this.f61258c = new p128fh.d(str, charset);
        this.f61259d = aVar;
    }

    public static void a(b[][][] bVarArr, int i10, b bVar) {
        b[] bVarArr2 = bVarArr[i10 + bVar.f61265d][bVar.f61264c];
        p188ih.b bVar2 = bVar.f61262a;
        char c10 = 0;
        if (bVar2 != null) {
            int i11 = a.f61261b[bVar2.ordinal()];
            char c11 = 1;
            if (i11 != 1) {
                c10 = 2;
                if (i11 != 2) {
                    c11 = 3;
                    if (i11 != 3) {
                        if (i11 != 4) {
                            throw new IllegalStateException("Illegal mode " + bVar2);
                        }
                        c10 = c11;
                    }
                } else {
                    c10 = c11;
                }
            }
        }
        b bVar3 = bVarArr2[c10];
        if (bVar3 != null) {
            if (bVar3.f61267f <= bVar.f61267f) {
                return;
            }
        }
        bVarArr2[c10] = bVar;
    }

    public static boolean c(p188ih.b bVar, char c10) {
        int i10;
        int i11 = a.f61261b[bVar.ordinal()];
        if (i11 == 1) {
            return p209jh.c.b(String.valueOf(c10));
        }
        if (i11 == 2) {
            if (c10 < '`') {
                i10 = p209jh.c.f61249a[c10];
            } else {
                int[] iArr = p209jh.c.f61249a;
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

    public static p188ih.c e(d dVar) {
        int i10 = a.f61260a[dVar.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? p188ih.c.a(40) : p188ih.c.a(26);
        }
        return p188ih.c.a(9);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002c  */
    public final void b(p188ih.c cVar, b[][][] bVarArr, int i10, b bVar) {
        int i11;
        p128fh.d dVar = this.f61258c;
        int length = dVar.f58165a.length;
        CharsetEncoder[] charsetEncoderArr = dVar.f58165a;
        int i12 = dVar.f58166b;
        String str = this.f61256a;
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
                a(bVarArr, i10, new b(this, p188ih.b.BYTE, i10, i14, 1, bVar, cVar));
            }
        }
        p188ih.b bVar2 = p188ih.b.KANJI;
        if (c(bVar2, str.charAt(i10))) {
            a(bVarArr, i10, new b(this, bVar2, i10, 0, 1, bVar, cVar));
        }
        int length2 = str.length();
        p188ih.b bVar3 = p188ih.b.ALPHANUMERIC;
        int i15 = 2;
        if (c(bVar3, str.charAt(i10))) {
            int i16 = i10 + 1;
            a(bVarArr, i10, new b(this, bVar3, i10, 0, (i16 >= length2 || !c(bVar3, str.charAt(i16))) ? 1 : 2, bVar, cVar));
        }
        p188ih.b bVar4 = p188ih.b.NUMERIC;
        if (c(bVar4, str.charAt(i10))) {
            int i17 = i10 + 1;
            if (i17 >= length2 || !c(bVar4, str.charAt(i17))) {
                i11 = 1;
            } else {
                int i18 = i10 + 2;
                if (i18 < length2 && c(bVar4, str.charAt(i18))) {
                    i15 = 3;
                }
                i11 = i15;
            }
            a(bVarArr, i10, new b(this, bVar4, i10, 0, i11, bVar, cVar));
        }
    }

    public final c d(p188ih.c cVar) throws i {
        CharsetEncoder[] charsetEncoderArr;
        int i10;
        String str = this.f61256a;
        int length = str.length();
        p128fh.d dVar = this.f61258c;
        int i11 = 1;
        b[][][] bVarArr = (b[][][]) Array.newInstance((Class<?>) b.class, length + 1, dVar.f58165a.length, 4);
        b(cVar, bVarArr, 0, null);
        while (true) {
            charsetEncoderArr = dVar.f58165a;
            if (i11 > length) {
                break;
            }
            for (int i12 = 0; i12 < charsetEncoderArr.length; i12++) {
                for (int i13 = 0; i13 < 4; i13++) {
                    b bVar = bVarArr[i11][i12][i13];
                    if (bVar != null && i11 < length) {
                        b(cVar, bVarArr, i11, bVar);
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
                if (bVar2 != null && (i10 = bVar2.f61267f) < i15) {
                    i14 = i17;
                    i16 = i18;
                    i15 = i10;
                }
            }
        }
        if (i14 >= 0) {
            return new c(cVar, bVarArr[length][i14][i16]);
        }
        throw new i(j.c("Internal error: failed to encode \"", str, "\""));
    }
}
