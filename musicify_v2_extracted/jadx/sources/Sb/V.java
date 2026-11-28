package Sb;

import H.C1151a;
import I3.C1283d;
import com.apple.android.music.R;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class V {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f19863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p140g8.a f19864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p140g8.a f19865c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f19866d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f19867e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f19868f;

        public a(float f10, p140g8.a aVar, p140g8.a aVar2, float f11, float f12, float f13) {
            this.f19863a = f10;
            this.f19864b = aVar;
            this.f19865c = aVar2;
            this.f19866d = f11;
            this.f19867e = f12;
            this.f19868f = f13;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return O1.f.e(this.f19863a, aVar.f19863a) && this.f19864b.equals(aVar.f19864b) && this.f19865c.equals(aVar.f19865c) && O1.f.e(this.f19866d, aVar.f19866d) && O1.f.e(this.f19867e, aVar.f19867e) && O1.f.e(this.f19868f, aVar.f19868f);
        }

        public final int hashCode() {
            return Float.hashCode(this.f19868f) + F9.g.b(this.f19867e, F9.g.b(this.f19866d, (this.f19865c.hashCode() + ((this.f19864b.hashCode() + (Float.hashCode(this.f19863a) * 31)) * 31)) * 31, 31), 31);
        }

        public final String toString() {
            String strG = O1.f.g(this.f19863a);
            String strG2 = O1.f.g(this.f19866d);
            String strG3 = O1.f.g(this.f19867e);
            String strG4 = O1.f.g(this.f19868f);
            StringBuilder sbH = C1151a.h("Size(badgeSize=", strG, ", monthFontInfo=");
            sbH.append(this.f19864b);
            sbH.append(", dayFontInfo=");
            sbH.append(this.f19865c);
            sbH.append(", cornerRadius=");
            sbH.append(strG2);
            sbH.append(", topPadding=");
            return C1283d.e(sbH, strG3, ", bottomPadding=", strG4, ")");
        }
    }

    public static a a(InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(1835330748);
        p506z0.E1 e10 = Rb.n.f17010e;
        a aVar = new a(64, new p140g8.a(((p036bc.g) interfaceC6988n.y(e10)).f35719x.d(interfaceC6988n).f86331a.f86282b, ((p036bc.g) interfaceC6988n.y(e10)).f35719x.f58663a, 20, ((p036bc.g) interfaceC6988n.y(e10)).f35719x.d(interfaceC6988n).f86332b.f86422c), new p140g8.a(O1.q.k(40), R.font.medium, 20, O1.q.k(40)), 12, 4, 2);
        interfaceC6988n.J();
        return aVar;
    }
}
