package com.apple.android.music.player2;

import V0.C2558y;
import p506z0.E1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f47262a = 34;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f47263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f47264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f47265c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f47266d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C2558y f47267e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final C2558y f47268f;

        public a(float f10, float f11, long j10, long j11, C2558y c2558y, C2558y c2558y2) {
            this.f47263a = f10;
            this.f47264b = f11;
            this.f47265c = j10;
            this.f47266d = j11;
            this.f47267e = c2558y;
            this.f47268f = c2558y2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return O1.f.e(this.f47263a, aVar.f47263a) && O1.f.e(this.f47264b, aVar.f47264b) && C2558y.c(this.f47265c, aVar.f47265c) && C2558y.c(this.f47266d, aVar.f47266d) && this.f47267e.equals(aVar.f47267e) && this.f47268f.equals(aVar.f47268f);
        }

        public final int hashCode() {
            int iB = F9.g.b(this.f47264b, Float.hashCode(this.f47263a) * 31, 31);
            int i10 = C2558y.f23312j;
            int iB2 = F9.h.b(F9.h.b(iB, 31, this.f47265c), 31, this.f47266d);
            C2558y c2558y = this.f47267e;
            int iHashCode = (iB2 + (c2558y == null ? 0 : Long.hashCode(c2558y.f23313a))) * 31;
            C2558y c2558y2 = this.f47268f;
            return iHashCode + (c2558y2 != null ? Long.hashCode(c2558y2.f23313a) : 0);
        }

        public final String toString() {
            String strG = O1.f.g(this.f47263a);
            String strG2 = O1.f.g(this.f47264b);
            String strI = C2558y.i(this.f47265c);
            String strI2 = C2558y.i(this.f47266d);
            StringBuilder sbB = A6.m.b("Style(sizeContainer=", strG, ", sizeIcon=", strG2, ", iconTintColor=");
            G4.A.c(sbB, strI, ", iconTintColorDisabled=", strI2, ", backgroundColor=");
            sbB.append(this.f47267e);
            sbB.append(", backgroundColorDisabled=");
            sbB.append(this.f47268f);
            sbB.append(")");
            return sbB.toString();
        }
    }

    public static a a(float f10, float f11, long j10, long j11, InterfaceC6988n interfaceC6988n, int i10) {
        long j12;
        interfaceC6988n.P(-618901514);
        if ((i10 & 2) != 0) {
            f11 = f47262a;
        }
        float f12 = f11;
        if ((i10 & 8) != 0) {
            interfaceC6988n.P(1998862433);
            long j13 = ((p036bc.a) interfaceC6988n.y(Rb.n.f17009d)).f35616C;
            interfaceC6988n.J();
            j12 = j13;
        } else {
            j12 = j11;
        }
        interfaceC6988n.P(-646153695);
        E1 e10 = Rb.n.f17009d;
        long jB = C2558y.b(((p036bc.a) interfaceC6988n.y(e10)).f35646d, 0.5f);
        interfaceC6988n.J();
        interfaceC6988n.P(-1546859103);
        long jB2 = C2558y.b(((p036bc.a) interfaceC6988n.y(e10)).f35646d, 0.25f);
        interfaceC6988n.J();
        a aVar = new a(f12, f10, j10, j12, new C2558y(jB), new C2558y(jB2));
        interfaceC6988n.J();
        return aVar;
    }
}
