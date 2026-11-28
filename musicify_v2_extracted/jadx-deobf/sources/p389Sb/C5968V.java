package p389Sb;

import com.apple.android.music.R;
import p118F9.C1361g;
import p150H.C1787a;
import p174I3.C2212d;
import p295O1.C4292f;
import p295O1.C4303q;
import p368Rb.C5068n;
import p568bc.C9922g;
import p656g8.C18688a;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5968V {

    /* JADX INFO: renamed from: Sb.V$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final float f20118a;

        /* JADX INFO: renamed from: b */
        public final C18688a f20119b;

        /* JADX INFO: renamed from: c */
        public final C18688a f20120c;

        /* JADX INFO: renamed from: d */
        public final float f20121d;

        /* JADX INFO: renamed from: e */
        public final float f20122e;

        /* JADX INFO: renamed from: f */
        public final float f20123f;

        public a(float f10, C18688a c18688a, C18688a c18688a2, float f11, float f12, float f13) {
            this.f20118a = f10;
            this.f20119b = c18688a;
            this.f20120c = c18688a2;
            this.f20121d = f11;
            this.f20122e = f12;
            this.f20123f = f13;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C4292f.m6472e(this.f20118a, aVar.f20118a) && this.f20119b.equals(aVar.f20119b) && this.f20120c.equals(aVar.f20120c) && C4292f.m6472e(this.f20121d, aVar.f20121d) && C4292f.m6472e(this.f20122e, aVar.f20122e) && C4292f.m6472e(this.f20123f, aVar.f20123f);
        }

        public final int hashCode() {
            return Float.hashCode(this.f20123f) + C1361g.m2290b(this.f20122e, C1361g.m2290b(this.f20121d, (this.f20120c.hashCode() + ((this.f20119b.hashCode() + (Float.hashCode(this.f20118a) * 31)) * 31)) * 31, 31), 31);
        }

        public final String toString() {
            String strM6473g = C4292f.m6473g(this.f20118a);
            String strM6473g2 = C4292f.m6473g(this.f20121d);
            String strM6473g3 = C4292f.m6473g(this.f20122e);
            String strM6473g4 = C4292f.m6473g(this.f20123f);
            StringBuilder sbM3022h = C1787a.m3022h("Size(badgeSize=", strM6473g, ", monthFontInfo=");
            sbM3022h.append(this.f20119b);
            sbM3022h.append(", dayFontInfo=");
            sbM3022h.append(this.f20120c);
            sbM3022h.append(", cornerRadius=");
            sbM3022h.append(strM6473g2);
            sbM3022h.append(", topPadding=");
            return C2212d.m3578e(sbM3022h, strM6473g3, ", bottomPadding=", strM6473g4, ")");
        }
    }

    /* JADX INFO: renamed from: a */
    public static a m8368a(InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(1835330748);
        C25519E1 c25519e1 = C5068n.f17226e;
        a aVar = new a(64, new C18688a(((C9922g) interfaceC25604n.mo31835y(c25519e1)).f36270x.m24823d(interfaceC25604n).f88249a.f88199b, ((C9922g) interfaceC25604n.mo31835y(c25519e1)).f36270x.f60218a, 20, ((C9922g) interfaceC25604n.mo31835y(c25519e1)).f36270x.m24823d(interfaceC25604n).f88250b.f88340c), new C18688a(C4303q.m6512k(40), R.font.medium, 20, C4303q.m6512k(40)), 12, 4, 2);
        interfaceC25604n.mo31804J();
        return aVar;
    }
}
