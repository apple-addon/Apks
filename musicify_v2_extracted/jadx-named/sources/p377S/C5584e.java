package p377S;

import kotlin.jvm.internal.C19981l;
import p064Ck.C0691g0;
import p118F9.C1364j;
import p195J3.C2519q;
import p295O1.C4292f;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: S.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5584e {

    /* JADX INFO: renamed from: a */
    public static final k f18972a = new k();

    /* JADX INFO: renamed from: b */
    public static final d f18973b = new d();

    /* JADX INFO: renamed from: c */
    public static final l f18974c = new l();

    /* JADX INFO: renamed from: d */
    public static final b f18975d = new b();

    /* JADX INFO: renamed from: e */
    public static final c f18976e = new c();

    /* JADX INFO: renamed from: f */
    public static final i f18977f = new i();

    /* JADX INFO: renamed from: g */
    public static final h f18978g = new h();

    /* JADX INFO: renamed from: S.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final C26022a f18979a = new C26022a();

        /* JADX INFO: renamed from: b */
        public static final b f18980b = new b();

        /* JADX INFO: renamed from: S.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26022a implements e {
            @Override // p377S.C5584e.e
            /* JADX INFO: renamed from: c */
            public final void mo8187c(InterfaceC4289c interfaceC4289c, int i10, int[] iArr, EnumC4300n enumC4300n, int[] iArr2) {
                C5584e.m8181b(iArr, iArr2, false);
            }

            public final String toString() {
                return "AbsoluteArrangement#Left";
            }
        }

        /* JADX INFO: renamed from: S.e$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements e {
            @Override // p377S.C5584e.e
            /* JADX INFO: renamed from: c */
            public final void mo8187c(InterfaceC4289c interfaceC4289c, int i10, int[] iArr, EnumC4300n enumC4300n, int[] iArr2) {
                C5584e.m8182c(i10, iArr, iArr2, false);
            }

            public final String toString() {
                return "AbsoluteArrangement#Right";
            }
        }
    }

    /* JADX INFO: renamed from: S.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements m {
        @Override // p377S.C5584e.m
        /* JADX INFO: renamed from: b */
        public final void mo8188b(InterfaceC4289c interfaceC4289c, int i10, int[] iArr, int[] iArr2) {
            C5584e.m8182c(i10, iArr, iArr2, false);
        }

        public final String toString() {
            return "Arrangement#Bottom";
        }
    }

    /* JADX INFO: renamed from: S.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements f {

        /* JADX INFO: renamed from: a */
        public final float f18981a = 0;

        @Override // p377S.C5584e.e, p377S.C5584e.m
        /* JADX INFO: renamed from: a */
        public final float mo8189a() {
            return this.f18981a;
        }

        @Override // p377S.C5584e.m
        /* JADX INFO: renamed from: b */
        public final void mo8188b(InterfaceC4289c interfaceC4289c, int i10, int[] iArr, int[] iArr2) {
            C5584e.m8180a(i10, iArr, iArr2, false);
        }

        @Override // p377S.C5584e.e
        /* JADX INFO: renamed from: c */
        public final void mo8187c(InterfaceC4289c interfaceC4289c, int i10, int[] iArr, EnumC4300n enumC4300n, int[] iArr2) {
            if (enumC4300n == EnumC4300n.Ltr) {
                C5584e.m8180a(i10, iArr, iArr2, false);
            } else {
                C5584e.m8180a(i10, iArr, iArr2, true);
            }
        }

        public final String toString() {
            return "Arrangement#Center";
        }
    }

    /* JADX INFO: renamed from: S.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements e {
        @Override // p377S.C5584e.e
        /* JADX INFO: renamed from: c */
        public final void mo8187c(InterfaceC4289c interfaceC4289c, int i10, int[] iArr, EnumC4300n enumC4300n, int[] iArr2) {
            if (enumC4300n == EnumC4300n.Ltr) {
                C5584e.m8182c(i10, iArr, iArr2, false);
            } else {
                C5584e.m8181b(iArr, iArr2, true);
            }
        }

        public final String toString() {
            return "Arrangement#End";
        }
    }

    /* JADX INFO: renamed from: S.e$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        /* JADX INFO: renamed from: a */
        default float mo8189a() {
            return 0;
        }

        /* JADX INFO: renamed from: c */
        void mo8187c(InterfaceC4289c interfaceC4289c, int i10, int[] iArr, EnumC4300n enumC4300n, int[] iArr2);
    }

    /* JADX INFO: renamed from: S.e$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface f extends e, m {
    }

    /* JADX INFO: renamed from: S.e$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements f {

        /* JADX INFO: renamed from: a */
        public final float f18982a = 0;

        @Override // p377S.C5584e.e, p377S.C5584e.m
        /* JADX INFO: renamed from: a */
        public final float mo8189a() {
            return this.f18982a;
        }

        @Override // p377S.C5584e.m
        /* JADX INFO: renamed from: b */
        public final void mo8188b(InterfaceC4289c interfaceC4289c, int i10, int[] iArr, int[] iArr2) {
            C5584e.m8183d(i10, iArr, iArr2, false);
        }

        @Override // p377S.C5584e.e
        /* JADX INFO: renamed from: c */
        public final void mo8187c(InterfaceC4289c interfaceC4289c, int i10, int[] iArr, EnumC4300n enumC4300n, int[] iArr2) {
            if (enumC4300n == EnumC4300n.Ltr) {
                C5584e.m8183d(i10, iArr, iArr2, false);
            } else {
                C5584e.m8183d(i10, iArr, iArr2, true);
            }
        }

        public final String toString() {
            return "Arrangement#SpaceAround";
        }
    }

    /* JADX INFO: renamed from: S.e$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements f {

        /* JADX INFO: renamed from: a */
        public final float f18983a = 0;

        @Override // p377S.C5584e.e, p377S.C5584e.m
        /* JADX INFO: renamed from: a */
        public final float mo8189a() {
            return this.f18983a;
        }

        @Override // p377S.C5584e.m
        /* JADX INFO: renamed from: b */
        public final void mo8188b(InterfaceC4289c interfaceC4289c, int i10, int[] iArr, int[] iArr2) {
            C5584e.m8184e(i10, iArr, iArr2, false);
        }

        @Override // p377S.C5584e.e
        /* JADX INFO: renamed from: c */
        public final void mo8187c(InterfaceC4289c interfaceC4289c, int i10, int[] iArr, EnumC4300n enumC4300n, int[] iArr2) {
            if (enumC4300n == EnumC4300n.Ltr) {
                C5584e.m8184e(i10, iArr, iArr2, false);
            } else {
                C5584e.m8184e(i10, iArr, iArr2, true);
            }
        }

        public final String toString() {
            return "Arrangement#SpaceBetween";
        }
    }

    /* JADX INFO: renamed from: S.e$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements f {

        /* JADX INFO: renamed from: a */
        public final float f18984a = 0;

        @Override // p377S.C5584e.e, p377S.C5584e.m
        /* JADX INFO: renamed from: a */
        public final float mo8189a() {
            return this.f18984a;
        }

        @Override // p377S.C5584e.m
        /* JADX INFO: renamed from: b */
        public final void mo8188b(InterfaceC4289c interfaceC4289c, int i10, int[] iArr, int[] iArr2) {
            C5584e.m8185f(i10, iArr, iArr2, false);
        }

        @Override // p377S.C5584e.e
        /* JADX INFO: renamed from: c */
        public final void mo8187c(InterfaceC4289c interfaceC4289c, int i10, int[] iArr, EnumC4300n enumC4300n, int[] iArr2) {
            if (enumC4300n == EnumC4300n.Ltr) {
                C5584e.m8185f(i10, iArr, iArr2, false);
            } else {
                C5584e.m8185f(i10, iArr, iArr2, true);
            }
        }

        public final String toString() {
            return "Arrangement#SpaceEvenly";
        }
    }

    /* JADX INFO: renamed from: S.e$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements f {

        /* JADX INFO: renamed from: a */
        public final float f18985a;

        /* JADX INFO: renamed from: b */
        public final boolean f18986b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC21237p<Integer, EnumC4300n, Integer> f18987c;

        /* JADX INFO: renamed from: d */
        public final float f18988d;

        public j() {
            throw null;
        }

        public j(float f10, boolean z10, InterfaceC21237p interfaceC21237p) {
            this.f18985a = f10;
            this.f18986b = z10;
            this.f18987c = interfaceC21237p;
            this.f18988d = f10;
        }

        @Override // p377S.C5584e.e, p377S.C5584e.m
        /* JADX INFO: renamed from: a */
        public final float mo8189a() {
            return this.f18988d;
        }

        @Override // p377S.C5584e.m
        /* JADX INFO: renamed from: b */
        public final void mo8188b(InterfaceC4289c interfaceC4289c, int i10, int[] iArr, int[] iArr2) {
            mo8187c(interfaceC4289c, i10, iArr, EnumC4300n.Ltr, iArr2);
        }

        @Override // p377S.C5584e.e
        /* JADX INFO: renamed from: c */
        public final void mo8187c(InterfaceC4289c interfaceC4289c, int i10, int[] iArr, EnumC4300n enumC4300n, int[] iArr2) {
            int i11;
            int i12;
            if (iArr.length == 0) {
                return;
            }
            int iMo6324x0 = interfaceC4289c.mo6324x0(this.f18985a);
            boolean z10 = this.f18986b && enumC4300n == EnumC4300n.Rtl;
            k kVar = C5584e.f18972a;
            if (z10) {
                int length = iArr.length - 1;
                i11 = 0;
                i12 = 0;
                while (-1 < length) {
                    int i13 = iArr[length];
                    int iMin = Math.min(i11, i10 - i13);
                    iArr2[length] = iMin;
                    int iMin2 = Math.min(iMo6324x0, (i10 - iMin) - i13);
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
                    int iMin4 = Math.min(iMo6324x0, (i10 - iMin3) - i17);
                    int i18 = iArr2[i16] + i17 + iMin4;
                    i15++;
                    i12 = iMin4;
                    i11 = i18;
                    i16++;
                }
            }
            int i19 = i11 - i12;
            InterfaceC21237p<Integer, EnumC4300n, Integer> interfaceC21237p = this.f18987c;
            if (interfaceC21237p == null || i19 >= i10) {
                return;
            }
            int iIntValue = interfaceC21237p.invoke(Integer.valueOf(i10 - i19), enumC4300n).intValue();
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
            return C4292f.m6472e(this.f18985a, jVar.f18985a) && this.f18986b == jVar.f18986b && C19981l.m26521c(this.f18987c, jVar.f18987c);
        }

        public final int hashCode() {
            int iM2296b = C1364j.m2296b(Float.hashCode(this.f18985a) * 31, 31, this.f18986b);
            InterfaceC21237p<Integer, EnumC4300n, Integer> interfaceC21237p = this.f18987c;
            return iM2296b + (interfaceC21237p == null ? 0 : interfaceC21237p.hashCode());
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f18986b ? "" : "Absolute");
            sb2.append("Arrangement#spacedAligned(");
            C2519q.m4022e(this.f18985a, ", ", sb2);
            sb2.append(this.f18987c);
            sb2.append(')');
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: S.e$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements e {
        @Override // p377S.C5584e.e
        /* JADX INFO: renamed from: c */
        public final void mo8187c(InterfaceC4289c interfaceC4289c, int i10, int[] iArr, EnumC4300n enumC4300n, int[] iArr2) {
            if (enumC4300n == EnumC4300n.Ltr) {
                C5584e.m8181b(iArr, iArr2, false);
            } else {
                C5584e.m8182c(i10, iArr, iArr2, true);
            }
        }

        public final String toString() {
            return "Arrangement#Start";
        }
    }

    /* JADX INFO: renamed from: S.e$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class l implements m {
        @Override // p377S.C5584e.m
        /* JADX INFO: renamed from: b */
        public final void mo8188b(InterfaceC4289c interfaceC4289c, int i10, int[] iArr, int[] iArr2) {
            C5584e.m8181b(iArr, iArr2, false);
        }

        public final String toString() {
            return "Arrangement#Top";
        }
    }

    /* JADX INFO: renamed from: S.e$m */
    /* JADX INFO: compiled from: MusicApp */
    public interface m {
        /* JADX INFO: renamed from: a */
        default float mo8189a() {
            return 0;
        }

        /* JADX INFO: renamed from: b */
        void mo8188b(InterfaceC4289c interfaceC4289c, int i10, int[] iArr, int[] iArr2);
    }

    static {
        new g();
    }

    /* JADX INFO: renamed from: a */
    public static void m8180a(int i10, int[] iArr, int[] iArr2, boolean z10) {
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

    /* JADX INFO: renamed from: b */
    public static void m8181b(int[] iArr, int[] iArr2, boolean z10) {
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

    /* JADX INFO: renamed from: c */
    public static void m8182c(int i10, int[] iArr, int[] iArr2, boolean z10) {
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

    /* JADX INFO: renamed from: d */
    public static void m8183d(int i10, int[] iArr, int[] iArr2, boolean z10) {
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

    /* JADX INFO: renamed from: e */
    public static void m8184e(int i10, int[] iArr, int[] iArr2, boolean z10) {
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

    /* JADX INFO: renamed from: f */
    public static void m8185f(int i10, int[] iArr, int[] iArr2, boolean z10) {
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

    /* JADX INFO: renamed from: g */
    public static j m8186g(float f10) {
        return new j(f10, true, new C0691g0(1));
    }
}
