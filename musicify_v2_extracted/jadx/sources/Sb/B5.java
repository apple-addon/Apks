package Sb;

import com.apple.android.music.utils.ExtensionsKt;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface B5 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements B5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p507z1.X f19362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p507z1.X f19363b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f19364c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f19365d;

        public a(p507z1.X x10, p507z1.X x11, int i10, int i11) {
            this.f19362a = x10;
            this.f19363b = x11;
            this.f19364c = i10;
            this.f19365d = i11;
        }

        @Override // Sb.B5
        public final boolean a() {
            return false;
        }

        @Override // Sb.B5
        public final p507z1.X b() {
            return this.f19363b;
        }

        @Override // Sb.B5
        public final p507z1.X c() {
            return this.f19362a;
        }

        @Override // Sb.B5
        public final int d() {
            return this.f19365d;
        }

        @Override // Sb.B5
        public final int e() {
            return this.f19364c;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f19362a, aVar.f19362a) && kotlin.jvm.internal.l.c(this.f19363b, aVar.f19363b) && this.f19364c == aVar.f19364c && this.f19365d == aVar.f19365d;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f19365d) + I.W.a(this.f19364c, J3.C.c(this.f19362a.hashCode() * 31, 31, this.f19363b), 31);
        }

        public final String toString() {
            return "Compact(titleStyle=" + this.f19362a + ", subtitleStyle=" + this.f19363b + ", titleMaxLines=" + this.f19364c + ", subtitleMaxLines=" + this.f19365d + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static a a(InterfaceC6988n interfaceC6988n, int i10) {
            interfaceC6988n.P(1166908338);
            p506z0.E1 e10 = Rb.n.f17010e;
            p507z1.X xD = ((p036bc.g) interfaceC6988n.y(e10)).f35713q.d(interfaceC6988n);
            p507z1.X xD2 = ((p036bc.g) interfaceC6988n.y(e10)).w.d(interfaceC6988n);
            interfaceC6988n.P(343757927);
            int i11 = ExtensionsKt.n(interfaceC6988n) ? 2 : 1;
            interfaceC6988n.J();
            interfaceC6988n.P(1930539153);
            boolean zO = interfaceC6988n.O(xD) | interfaceC6988n.O(xD2) | interfaceC6988n.e(i11);
            Object objA = interfaceC6988n.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new a(xD, xD2, i11, i11);
                interfaceC6988n.t(objA);
            }
            a aVar = (a) objA;
            interfaceC6988n.J();
            interfaceC6988n.J();
            return aVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements B5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p507z1.X f19366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p507z1.X f19367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f19368c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f19369d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f19370e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f19371f;

        public c(p507z1.X x10, p507z1.X x11, int i10, int i11, boolean z10, float f10) {
            this.f19366a = x10;
            this.f19367b = x11;
            this.f19368c = i10;
            this.f19369d = i11;
            this.f19370e = z10;
            this.f19371f = f10;
        }

        @Override // Sb.B5
        public final boolean a() {
            return true;
        }

        @Override // Sb.B5
        public final p507z1.X b() {
            return this.f19367b;
        }

        @Override // Sb.B5
        public final p507z1.X c() {
            return this.f19366a;
        }

        @Override // Sb.B5
        public final int d() {
            return this.f19369d;
        }

        @Override // Sb.B5
        public final int e() {
            return this.f19368c;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f19366a.equals(cVar.f19366a) && this.f19367b.equals(cVar.f19367b) && this.f19368c == cVar.f19368c && this.f19369d == cVar.f19369d && this.f19370e == cVar.f19370e && O1.f.e(this.f19371f, cVar.f19371f);
        }

        public final int hashCode() {
            return Float.hashCode(this.f19371f) + F9.j.b(I.W.a(this.f19369d, I.W.a(this.f19368c, J3.C.c(this.f19366a.hashCode() * 31, 31, this.f19367b), 31), 31), 31, this.f19370e);
        }

        public final String toString() {
            return "Wide(titleStyle=" + this.f19366a + ", subtitleStyle=" + this.f19367b + ", titleMaxLines=" + this.f19368c + ", subtitleMaxLines=" + this.f19369d + ", showAlbum=" + this.f19370e + ", rowWidth=" + O1.f.g(this.f19371f) + ")";
        }
    }

    boolean a();

    p507z1.X b();

    p507z1.X c();

    int d();

    int e();
}
