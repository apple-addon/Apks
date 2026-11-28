package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class F {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC2045a.C0194a f18568a;

        public a(AbstractC2045a.C0194a c0194a) {
            this.f18568a = c0194a;
        }

        @Override // S.F
        public final int a(int i10, O1.n nVar, p252m1.y0 y0Var, int i11) {
            int iH = y0Var.h(this.f18568a.f18711a);
            if (iH == Integer.MIN_VALUE) {
                return 0;
            }
            int i12 = i11 - iH;
            return nVar == O1.n.Rtl ? (i10 - y0Var.f65019a) - i12 : i12;
        }

        @Override // S.F
        public final Integer b(p252m1.y0 y0Var) {
            return Integer.valueOf(y0Var.h(this.f18568a.f18711a));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final O0.e.a f18569a;

        public b(O0.e.a aVar) {
            this.f18569a = aVar;
        }

        @Override // S.F
        public final int a(int i10, O1.n nVar, p252m1.y0 y0Var, int i11) {
            return this.f18569a.a(y0Var.f65019a, i10, nVar);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && kotlin.jvm.internal.l.c(this.f18569a, ((b) obj).f18569a);
        }

        public final int hashCode() {
            return Float.hashCode(this.f18569a.f14357a);
        }

        public final String toString() {
            return "HorizontalCrossAxisAlignment(horizontal=" + this.f18569a + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final O0.c.InterfaceC0144c f18570a;

        public c(O0.c.InterfaceC0144c interfaceC0144c) {
            this.f18570a = interfaceC0144c;
        }

        @Override // S.F
        public final int a(int i10, O1.n nVar, p252m1.y0 y0Var, int i11) {
            return this.f18570a.a(y0Var.f65020b, i10);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && kotlin.jvm.internal.l.c(this.f18570a, ((c) obj).f18570a);
        }

        public final int hashCode() {
            return this.f18570a.hashCode();
        }

        public final String toString() {
            return "VerticalCrossAxisAlignment(vertical=" + this.f18570a + ')';
        }
    }

    public abstract int a(int i10, O1.n nVar, p252m1.y0 y0Var, int i11);

    public Integer b(p252m1.y0 y0Var) {
        return null;
    }
}
