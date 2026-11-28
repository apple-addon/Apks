package p987z3;

import java.util.Arrays;
import p047C3.C0519d0;
import p112F3.C1255m;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;

/* JADX INFO: renamed from: z3.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25716Q {

    /* JADX INFO: renamed from: b */
    public static final C25716Q f88600b;

    /* JADX INFO: renamed from: c */
    public static final String f88601c;

    /* JADX INFO: renamed from: a */
    public final AbstractC6765E<a> f88602a;

    /* JADX INFO: renamed from: z3.Q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: f */
        public static final String f88603f;

        /* JADX INFO: renamed from: g */
        public static final String f88604g;

        /* JADX INFO: renamed from: h */
        public static final String f88605h;

        /* JADX INFO: renamed from: i */
        public static final String f88606i;

        /* JADX INFO: renamed from: a */
        public final int f88607a;

        /* JADX INFO: renamed from: b */
        public final C25713N f88608b;

        /* JADX INFO: renamed from: c */
        public final boolean f88609c;

        /* JADX INFO: renamed from: d */
        public final int[] f88610d;

        /* JADX INFO: renamed from: e */
        public final boolean[] f88611e;

        static {
            int i10 = C0519d0.f1713a;
            f88603f = Integer.toString(0, 36);
            f88604g = Integer.toString(1, 36);
            f88605h = Integer.toString(3, 36);
            f88606i = Integer.toString(4, 36);
        }

        public a(C25713N c25713n, boolean z10, int[] iArr, boolean[] zArr) {
            int i10 = c25713n.f88472a;
            this.f88607a = i10;
            boolean z11 = false;
            C1255m.m2200n(i10 == iArr.length && i10 == zArr.length);
            this.f88608b = c25713n;
            if (z10 && i10 > 1) {
                z11 = true;
            }
            this.f88609c = z11;
            this.f88610d = (int[]) iArr.clone();
            this.f88611e = (boolean[]) zArr.clone();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f88609c == aVar.f88609c && this.f88608b.equals(aVar.f88608b) && Arrays.equals(this.f88610d, aVar.f88610d) && Arrays.equals(this.f88611e, aVar.f88611e)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(this.f88611e) + ((Arrays.hashCode(this.f88610d) + (((this.f88608b.hashCode() * 31) + (this.f88609c ? 1 : 0)) * 31)) * 31);
        }
    }

    static {
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        f88600b = new C25716Q(C6809l0.f23112e);
        int i10 = C0519d0.f1713a;
        f88601c = Integer.toString(0, 36);
    }

    public C25716Q(AbstractC6765E abstractC6765E) {
        this.f88602a = AbstractC6765E.m9125y(abstractC6765E);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m32111a(int i10) {
        int i11 = 0;
        while (true) {
            AbstractC6765E<a> abstractC6765E = this.f88602a;
            if (i11 >= abstractC6765E.size()) {
                return false;
            }
            a aVar = abstractC6765E.get(i11);
            for (boolean z10 : aVar.f88611e) {
                if (z10) {
                    if (aVar.f88608b.f88474c != i10) {
                        break;
                    }
                    return true;
                }
            }
            i11++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C25716Q.class != obj.getClass()) {
            return false;
        }
        return this.f88602a.equals(((C25716Q) obj).f88602a);
    }

    public final int hashCode() {
        return this.f88602a.hashCode();
    }
}
