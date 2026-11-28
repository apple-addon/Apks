package S;

import J3.C1358q;

/* JADX INFO: renamed from: S.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2057e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f18731a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f18732b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f18733c = new l();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f18734d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f18735e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f18736f = new i();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h f18737g = new h();

    /* JADX INFO: renamed from: S.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0195a f18738a = new C0195a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f18739b = new b();

        /* JADX INFO: renamed from: S.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0195a implements InterfaceC0196e {
            @Override // S.C2057e.InterfaceC0196e
            public final void c(O1.c cVar, int i10, int[] iArr, O1.n nVar, int[] iArr2) {
                C2057e.b(iArr, iArr2, false);
            }

            public final String toString() {
                return "AbsoluteArrangement#Left";
            }
        }

        /* JADX INFO: renamed from: S.e$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC0196e {
            @Override // S.C2057e.InterfaceC0196e
            public final void c(O1.c cVar, int i10, int[] iArr, O1.n nVar, int[] iArr2) {
                C2057e.c(i10, iArr, iArr2, false);
            }

            public final String toString() {
                return "AbsoluteArrangement#Right";
            }
        }
    }

    /* JADX INFO: renamed from: S.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements m {
        @Override // S.C2057e.m
        public final void b(O1.c cVar, int i10, int[] iArr, int[] iArr2) {
            C2057e.c(i10, iArr, iArr2, false);
        }

        public final String toString() {
            return "Arrangement#Bottom";
        }
    }

    /* JADX INFO: renamed from: S.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f18740a = 0;

        @Override // S.C2057e.InterfaceC0196e, S.C2057e.m
        public final float a() {
            return this.f18740a;
        }

        @Override // S.C2057e.m
        public final void b(O1.c cVar, int i10, int[] iArr, int[] iArr2) {
            C2057e.a(i10, iArr, iArr2, false);
        }

        @Override // S.C2057e.InterfaceC0196e
        public final void c(O1.c cVar, int i10, int[] iArr, O1.n nVar, int[] iArr2) {
            if (nVar == O1.n.Ltr) {
                C2057e.a(i10, iArr, iArr2, false);
            } else {
                C2057e.a(i10, iArr, iArr2, true);
            }
        }

        public final String toString() {
            return "Arrangement#Center";
        }
    }

    /* JADX INFO: renamed from: S.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC0196e {
        @Override // S.C2057e.InterfaceC0196e
        public final void c(O1.c cVar, int i10, int[] iArr, O1.n nVar, int[] iArr2) {
            if (nVar == O1.n.Ltr) {
                C2057e.c(i10, iArr, iArr2, false);
            } else {
                C2057e.b(iArr, iArr2, true);
            }
        }

        public final String toString() {
            return "Arrangement#End";
        }
    }

    /* JADX INFO: renamed from: S.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0196e {
        default float a() {
            return 0;
        }

        void c(O1.c cVar, int i10, int[] iArr, O1.n nVar, int[] iArr2);
    }

    /* JADX INFO: renamed from: S.e$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface f extends InterfaceC0196e, m {
    }

    /* JADX INFO: renamed from: S.e$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f18741a = 0;

        @Override // S.C2057e.InterfaceC0196e, S.C2057e.m
        public final float a() {
            return this.f18741a;
        }

        @Override // S.C2057e.m
        public final void b(O1.c cVar, int i10, int[] iArr, int[] iArr2) {
            C2057e.d(i10, iArr, iArr2, false);
        }

        @Override // S.C2057e.InterfaceC0196e
        public final void c(O1.c cVar, int i10, int[] iArr, O1.n nVar, int[] iArr2) {
            if (nVar == O1.n.Ltr) {
                C2057e.d(i10, iArr, iArr2, false);
            } else {
                C2057e.d(i10, iArr, iArr2, true);
            }
        }

        public final String toString() {
            return "Arrangement#SpaceAround";
        }
    }

    /* JADX INFO: renamed from: S.e$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f18742a = 0;

        @Override // S.C2057e.InterfaceC0196e, S.C2057e.m
        public final float a() {
            return this.f18742a;
        }

        @Override // S.C2057e.m
        public final void b(O1.c cVar, int i10, int[] iArr, int[] iArr2) {
            C2057e.e(i10, iArr, iArr2, false);
        }

        @Override // S.C2057e.InterfaceC0196e
        public final void c(O1.c cVar, int i10, int[] iArr, O1.n nVar, int[] iArr2) {
            if (nVar == O1.n.Ltr) {
                C2057e.e(i10, iArr, iArr2, false);
            } else {
                C2057e.e(i10, iArr, iArr2, true);
            }
        }

        public final String toString() {
            return "Arrangement#SpaceBetween";
        }
    }

    /* JADX INFO: renamed from: S.e$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f18743a = 0;

        @Override // S.C2057e.InterfaceC0196e, S.C2057e.m
        public final float a() {
            return this.f18743a;
        }

        @Override // S.C2057e.m
        public final void b(O1.c cVar, int i10, int[] iArr, int[] iArr2) {
            C2057e.f(i10, iArr, iArr2, false);
        }

        @Override // S.C2057e.InterfaceC0196e
        public final void c(O1.c cVar, int i10, int[] iArr, O1.n nVar, int[] iArr2) {
            if (nVar == O1.n.Ltr) {
                C2057e.f(i10, iArr, iArr2, false);
            } else {
                C2057e.f(i10, iArr, iArr2, true);
            }
        }

        public final String toString() {
            return "Arrangement#SpaceEvenly";
        }
    }

    /* JADX INFO: renamed from: S.e$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f18744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f18745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p308oi.p<Integer, O1.n, Integer> f18746c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f18747d;

        public j() {
            throw null;
        }

        public j(float f10, boolean z10, p308oi.p pVar) {
            this.f18744a = f10;
            this.f18745b = z10;
            this.f18746c = pVar;
            this.f18747d = f10;
        }

        @Override // S.C2057e.InterfaceC0196e, S.C2057e.m
        public final float a() {
            return this.f18747d;
        }

        @Override // S.C2057e.m
        public final void b(O1.c cVar, int i10, int[] iArr, int[] iArr2) {
            c(cVar, i10, iArr, O1.n.Ltr, iArr2);
        }

        @Override // S.C2057e.InterfaceC0196e
        public final void c(O1.c cVar, int i10, int[] iArr, O1.n nVar, int[] iArr2) {
            int i11;
            int i12;
            if (iArr.length == 0) {
                return;
            }
            int iX0 = cVar.x0(this.f18744a);
            boolean z10 = this.f18745b && nVar == O1.n.Rtl;
            k kVar = C2057e.f18731a;
            if (z10) {
                int length = iArr.length - 1;
                i11 = 0;
                i12 = 0;
                while (-1 < length) {
                    int i13 = iArr[length];
                    int iMin = Math.min(i11, i10 - i13);
                    iArr2[length] = iMin;
                    int iMin2 = Math.min(iX0, (i10 - iMin) - i13);
                    int i14 = iArr2[length] + i13 + iMin2;
                    length--;
                    i12 = iMin2;
                    i11 = i14;
                }
            } else {
                int length2 = iArr.length;
                int i15 = 0;
                i11 = 0;
                i12 = 0;
                int i16 = 0;
                while (i15 < length2) {
                    int i17 = iArr[i15];
                    int iMin3 = Math.min(i11, i10 - i17);
                    iArr2[i16] = iMin3;
                    int iMin4 = Math.min(iX0, (i10 - iMin3) - i17);
                    int i18 = iArr2[i16] + i17 + iMin4;
                    i15++;
                    i12 = iMin4;
                    i11 = i18;
                    i16++;
                }
            }
            int i19 = i11 - i12;
            p308oi.p<Integer, O1.n, Integer> pVar = this.f18746c;
            if (pVar == null || i19 >= i10) {
                return;
            }
            int iIntValue = pVar.invoke(Integer.valueOf(i10 - i19), nVar).intValue();
            int length3 = iArr2.length;
            for (int i20 = 0; i20 < length3; i20++) {
                iArr2[i20] = iArr2[i20] + iIntValue;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return O1.f.e(this.f18744a, jVar.f18744a) && this.f18745b == jVar.f18745b && kotlin.jvm.internal.l.c(this.f18746c, jVar.f18746c);
        }

        public final int hashCode() {
            int iB = F9.j.b(Float.hashCode(this.f18744a) * 31, 31, this.f18745b);
            p308oi.p<Integer, O1.n, Integer> pVar = this.f18746c;
            return iB + (pVar == null ? 0 : pVar.hashCode());
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f18745b ? "" : "Absolute");
            sb2.append("Arrangement#spacedAligned(");
            C1358q.e(this.f18744a, ", ", sb2);
            sb2.append(this.f18746c);
            sb2.append(')');
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: S.e$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements InterfaceC0196e {
        @Override // S.C2057e.InterfaceC0196e
        public final void c(O1.c cVar, int i10, int[] iArr, O1.n nVar, int[] iArr2) {
            if (nVar == O1.n.Ltr) {
                C2057e.b(iArr, iArr2, false);
            } else {
                C2057e.c(i10, iArr, iArr2, true);
            }
        }

        public final String toString() {
            return "Arrangement#Start";
        }
    }

    /* JADX INFO: renamed from: S.e$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class l implements m {
        @Override // S.C2057e.m
        public final void b(O1.c cVar, int i10, int[] iArr, int[] iArr2) {
            C2057e.b(iArr, iArr2, false);
        }

        public final String toString() {
            return "Arrangement#Top";
        }
    }

    /* JADX INFO: renamed from: S.e$m */
    /* JADX INFO: compiled from: MusicApp */
    public interface m {
        default float a() {
            return 0;
        }

        void b(O1.c cVar, int i10, int[] iArr, int[] iArr2);
    }

    static {
        new g();
    }

    public static void a(int i10, int[] iArr, int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float f10 = (i10 - i12) / 2;
        if (!z10) {
            int length = iArr.length;
            int i14 = 0;
            while (i11 < length) {
                int i15 = iArr[i11];
                iArr2[i14] = Math.round(f10);
                f10 += i15;
                i11++;
                i14++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i16 = iArr[length2];
            iArr2[length2] = Math.round(f10);
            f10 += i16;
        }
    }

    public static void b(int[] iArr, int[] iArr2, boolean z10) {
        int i10 = 0;
        if (!z10) {
            int length = iArr.length;
            int i11 = 0;
            int i12 = 0;
            while (i10 < length) {
                int i13 = iArr[i10];
                iArr2[i11] = i12;
                i12 += i13;
                i10++;
                i11++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i14 = iArr[length2];
            iArr2[length2] = i10;
            i10 += i14;
        }
    }

    public static void c(int i10, int[] iArr, int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        int i14 = i10 - i12;
        if (!z10) {
            int length = iArr.length;
            int i15 = 0;
            while (i11 < length) {
                int i16 = iArr[i11];
                iArr2[i15] = i14;
                i14 += i16;
                i11++;
                i15++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i17 = iArr[length2];
            iArr2[length2] = i14;
            i14 += i17;
        }
    }

    public static void d(int i10, int[] iArr, int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float length = iArr.length == 0 ? 0.0f : (i10 - i12) / iArr.length;
        float f10 = length / 2;
        if (!z10) {
            int length2 = iArr.length;
            int i14 = 0;
            while (i11 < length2) {
                int i15 = iArr[i11];
                iArr2[i14] = Math.round(f10);
                f10 += i15 + length;
                i11++;
                i14++;
            }
            return;
        }
        int length3 = iArr.length;
        while (true) {
            length3--;
            if (-1 >= length3) {
                return;
            }
            int i16 = iArr[length3];
            iArr2[length3] = Math.round(f10);
            f10 += i16 + length;
        }
    }

    public static void e(int i10, int[] iArr, int[] iArr2, boolean z10) {
        if (iArr.length == 0) {
            return;
        }
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float fMax = (i10 - i12) / Math.max(iArr.length - 1, 1);
        float f10 = (z10 && iArr.length == 1) ? fMax : 0.0f;
        if (z10) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i14 = iArr[length];
                iArr2[length] = Math.round(f10);
                f10 += i14 + fMax;
            }
            return;
        }
        int length2 = iArr.length;
        int i15 = 0;
        while (i11 < length2) {
            int i16 = iArr[i11];
            iArr2[i15] = Math.round(f10);
            f10 += i16 + fMax;
            i11++;
            i15++;
        }
    }

    public static void f(int i10, int[] iArr, int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float length = (i10 - i12) / (iArr.length + 1);
        if (z10) {
            float f10 = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i14 = iArr[length2];
                iArr2[length2] = Math.round(f10);
                f10 += i14 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f11 = length;
        int i15 = 0;
        while (i11 < length3) {
            int i16 = iArr[i11];
            iArr2[i15] = Math.round(f11);
            f11 += i16 + length;
            i11++;
            i15++;
        }
    }

    public static j g(float f10) {
        return new j(f10, true, new Ck.g0(1));
    }
}
