package com.apple.android.music.player2;

import p006A6.C0087m;
import p118F9.C1361g;
import p118F9.C1362h;
import p134G4.C1505A;
import p295O1.C4292f;
import p368Rb.C5068n;
import p438V0.C7017y;
import p568bc.C9916a;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player2.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13935H {

    /* JADX INFO: renamed from: a */
    public static final float f48542a = 34;

    /* JADX INFO: renamed from: com.apple.android.music.player2.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final float f48543a;

        /* JADX INFO: renamed from: b */
        public final float f48544b;

        /* JADX INFO: renamed from: c */
        public final long f48545c;

        /* JADX INFO: renamed from: d */
        public final long f48546d;

        /* JADX INFO: renamed from: e */
        public final C7017y f48547e;

        /* JADX INFO: renamed from: f */
        public final C7017y f48548f;

        public a(float f10, float f11, long j10, long j11, C7017y c7017y, C7017y c7017y2) {
            this.f48543a = f10;
            this.f48544b = f11;
            this.f48545c = j10;
            this.f48546d = j11;
            this.f48547e = c7017y;
            this.f48548f = c7017y2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C4292f.m6472e(this.f48543a, aVar.f48543a) && C4292f.m6472e(this.f48544b, aVar.f48544b) && C7017y.m9470c(this.f48545c, aVar.f48545c) && C7017y.m9470c(this.f48546d, aVar.f48546d) && this.f48547e.equals(aVar.f48547e) && this.f48548f.equals(aVar.f48548f);
        }

        public final int hashCode() {
            int iM2290b = C1361g.m2290b(this.f48544b, Float.hashCode(this.f48543a) * 31, 31);
            int i10 = C7017y.f23613j;
            int iM2292b = C1362h.m2292b(C1362h.m2292b(iM2290b, 31, this.f48545c), 31, this.f48546d);
            C7017y c7017y = this.f48547e;
            int iHashCode = (iM2292b + (c7017y == null ? 0 : Long.hashCode(c7017y.f23614a))) * 31;
            C7017y c7017y2 = this.f48548f;
            return iHashCode + (c7017y2 != null ? Long.hashCode(c7017y2.f23614a) : 0);
        }

        public final String toString() {
            String strM6473g = C4292f.m6473g(this.f48543a);
            String strM6473g2 = C4292f.m6473g(this.f48544b);
            String strM9476i = C7017y.m9476i(this.f48545c);
            String strM9476i2 = C7017y.m9476i(this.f48546d);
            StringBuilder sbM226b = C0087m.m226b("Style(sizeContainer=", strM6473g, ", sizeIcon=", strM6473g2, ", iconTintColor=");
            C1505A.m2596c(sbM226b, strM9476i, ", iconTintColorDisabled=", strM9476i2, ", backgroundColor=");
            sbM226b.append(this.f48547e);
            sbM226b.append(", backgroundColorDisabled=");
            sbM226b.append(this.f48548f);
            sbM226b.append(")");
            return sbM226b.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static a m17544a(float f10, float f11, long j10, long j11, InterfaceC25604n interfaceC25604n, int i10) {
        long j12;
        interfaceC25604n.mo31810P(-618901514);
        if ((i10 & 2) != 0) {
            f11 = f48542a;
        }
        float f12 = f11;
        if ((i10 & 8) != 0) {
            interfaceC25604n.mo31810P(1998862433);
            long j13 = ((C9916a) interfaceC25604n.mo31835y(C5068n.f17225d)).f36163C;
            interfaceC25604n.mo31804J();
            j12 = j13;
        } else {
            j12 = j11;
        }
        interfaceC25604n.mo31810P(-646153695);
        C25519E1 c25519e1 = C5068n.f17225d;
        long jM9469b = C7017y.m9469b(((C9916a) interfaceC25604n.mo31835y(c25519e1)).f36193d, 0.5f);
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-1546859103);
        long jM9469b2 = C7017y.m9469b(((C9916a) interfaceC25604n.mo31835y(c25519e1)).f36193d, 0.25f);
        interfaceC25604n.mo31804J();
        a aVar = new a(f12, f10, j10, j12, new C7017y(jM9469b), new C7017y(jM9469b2));
        interfaceC25604n.mo31804J();
        return aVar;
    }
}
