package p389Sb;

import com.apple.android.music.utils.ExtensionsKt;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p170I.C2084W;
import p195J3.C2448C;
import p295O1.C4292f;
import p368Rb.C5068n;
import p568bc.C9922g;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: Sb.B5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC5835B5 {

    /* JADX INFO: renamed from: Sb.B5$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC5835B5 {

        /* JADX INFO: renamed from: a */
        public final C25665X f19610a;

        /* JADX INFO: renamed from: b */
        public final C25665X f19611b;

        /* JADX INFO: renamed from: c */
        public final int f19612c;

        /* JADX INFO: renamed from: d */
        public final int f19613d;

        public a(C25665X c25665x, C25665X c25665x2, int i10, int i11) {
            this.f19610a = c25665x;
            this.f19611b = c25665x2;
            this.f19612c = i10;
            this.f19613d = i11;
        }

        @Override // p389Sb.InterfaceC5835B5
        /* JADX INFO: renamed from: a */
        public final boolean mo8314a() {
            return false;
        }

        @Override // p389Sb.InterfaceC5835B5
        /* JADX INFO: renamed from: b */
        public final C25665X mo8315b() {
            return this.f19611b;
        }

        @Override // p389Sb.InterfaceC5835B5
        /* JADX INFO: renamed from: c */
        public final C25665X mo8316c() {
            return this.f19610a;
        }

        @Override // p389Sb.InterfaceC5835B5
        /* JADX INFO: renamed from: d */
        public final int mo8317d() {
            return this.f19613d;
        }

        @Override // p389Sb.InterfaceC5835B5
        /* JADX INFO: renamed from: e */
        public final int mo8318e() {
            return this.f19612c;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f19610a, aVar.f19610a) && C19981l.m26521c(this.f19611b, aVar.f19611b) && this.f19612c == aVar.f19612c && this.f19613d == aVar.f19613d;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f19613d) + C2084W.m3470a(this.f19612c, C2448C.m3854c(this.f19610a.hashCode() * 31, 31, this.f19611b), 31);
        }

        public final String toString() {
            return "Compact(titleStyle=" + this.f19610a + ", subtitleStyle=" + this.f19611b + ", titleMaxLines=" + this.f19612c + ", subtitleMaxLines=" + this.f19613d + ")";
        }
    }

    /* JADX INFO: renamed from: Sb.B5$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static a m8319a(InterfaceC25604n interfaceC25604n, int i10) {
            interfaceC25604n.mo31810P(1166908338);
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) interfaceC25604n.mo31835y(c25519e1)).f36263q.m24823d(interfaceC25604n);
            C25665X c25665xM24823d2 = ((C9922g) interfaceC25604n.mo31835y(c25519e1)).f36269w.m24823d(interfaceC25604n);
            interfaceC25604n.mo31810P(343757927);
            int i11 = ExtensionsKt.m19308n(interfaceC25604n) ? 2 : 1;
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31810P(1930539153);
            boolean zMo31809O = interfaceC25604n.mo31809O(c25665xM24823d) | interfaceC25604n.mo31809O(c25665xM24823d2) | interfaceC25604n.mo31815e(i11);
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new a(c25665xM24823d, c25665xM24823d2, i11, i11);
                interfaceC25604n.mo31830t(objMo31795A);
            }
            a aVar = (a) objMo31795A;
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31804J();
            return aVar;
        }
    }

    /* JADX INFO: renamed from: Sb.B5$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC5835B5 {

        /* JADX INFO: renamed from: a */
        public final C25665X f19614a;

        /* JADX INFO: renamed from: b */
        public final C25665X f19615b;

        /* JADX INFO: renamed from: c */
        public final int f19616c;

        /* JADX INFO: renamed from: d */
        public final int f19617d;

        /* JADX INFO: renamed from: e */
        public final boolean f19618e;

        /* JADX INFO: renamed from: f */
        public final float f19619f;

        public c(C25665X c25665x, C25665X c25665x2, int i10, int i11, boolean z10, float f10) {
            this.f19614a = c25665x;
            this.f19615b = c25665x2;
            this.f19616c = i10;
            this.f19617d = i11;
            this.f19618e = z10;
            this.f19619f = f10;
        }

        @Override // p389Sb.InterfaceC5835B5
        /* JADX INFO: renamed from: a */
        public final boolean mo8314a() {
            return true;
        }

        @Override // p389Sb.InterfaceC5835B5
        /* JADX INFO: renamed from: b */
        public final C25665X mo8315b() {
            return this.f19615b;
        }

        @Override // p389Sb.InterfaceC5835B5
        /* JADX INFO: renamed from: c */
        public final C25665X mo8316c() {
            return this.f19614a;
        }

        @Override // p389Sb.InterfaceC5835B5
        /* JADX INFO: renamed from: d */
        public final int mo8317d() {
            return this.f19617d;
        }

        @Override // p389Sb.InterfaceC5835B5
        /* JADX INFO: renamed from: e */
        public final int mo8318e() {
            return this.f19616c;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f19614a.equals(cVar.f19614a) && this.f19615b.equals(cVar.f19615b) && this.f19616c == cVar.f19616c && this.f19617d == cVar.f19617d && this.f19618e == cVar.f19618e && C4292f.m6472e(this.f19619f, cVar.f19619f);
        }

        public final int hashCode() {
            return Float.hashCode(this.f19619f) + C1364j.m2296b(C2084W.m3470a(this.f19617d, C2084W.m3470a(this.f19616c, C2448C.m3854c(this.f19614a.hashCode() * 31, 31, this.f19615b), 31), 31), 31, this.f19618e);
        }

        public final String toString() {
            return "Wide(titleStyle=" + this.f19614a + ", subtitleStyle=" + this.f19615b + ", titleMaxLines=" + this.f19616c + ", subtitleMaxLines=" + this.f19617d + ", showAlbum=" + this.f19618e + ", rowWidth=" + C4292f.m6473g(this.f19619f) + ")";
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo8314a();

    /* JADX INFO: renamed from: b */
    C25665X mo8315b();

    /* JADX INFO: renamed from: c */
    C25665X mo8316c();

    /* JADX INFO: renamed from: d */
    int mo8317d();

    /* JADX INFO: renamed from: e */
    int mo8318e();
}
