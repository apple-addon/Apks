package p866s4;

import java.util.Objects;
import p150H.C1787a;
import p987z3.C25747z;

/* JADX INFO: renamed from: s4.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23024e implements C25747z.a {

    /* JADX INFO: renamed from: a */
    public final float f76937a;

    /* JADX INFO: renamed from: b */
    public final a f76938b;

    /* JADX INFO: renamed from: c */
    public final a f76939c;

    /* JADX INFO: renamed from: s4.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f76940a;

        /* JADX INFO: renamed from: b */
        public final int f76941b;

        /* JADX INFO: renamed from: c */
        public final float f76942c;

        public a(float f10, int i10, int i11) {
            this.f76940a = i10;
            this.f76941b = i11;
            this.f76942c = f10;
        }

        /* JADX INFO: renamed from: a */
        public static a m29356a(int i10) {
            int i11 = (i10 >> 13) & 7;
            if (i11 == 0) {
                return null;
            }
            return new a(((i10 & 511) * ((i10 & 512) != 0 ? -1 : 1)) / 10.0f, i11, (i10 >> 10) & 7);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f76940a == aVar.f76940a && this.f76941b == aVar.f76941b && Float.compare(this.f76942c, aVar.f76942c) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f76942c) + (((this.f76940a * 31) + this.f76941b) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("GainField{name=");
            sb2.append(this.f76940a);
            sb2.append(", originator=");
            sb2.append(this.f76941b);
            sb2.append(", gain=");
            return C1787a.m3019e(sb2, this.f76942c, '}');
        }
    }

    public C23024e(float f10, a aVar, a aVar2) {
        this.f76937a = f10;
        this.f76938b = aVar;
        this.f76939c = aVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C23024e)) {
            return false;
        }
        C23024e c23024e = (C23024e) obj;
        return Float.compare(this.f76937a, c23024e.f76937a) == 0 && Objects.equals(this.f76938b, c23024e.f76938b) && Objects.equals(this.f76939c, c23024e.f76939c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f76937a) * 31;
        a aVar = this.f76938b;
        int iHashCode2 = (iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31;
        a aVar2 = this.f76939c;
        return iHashCode2 + (aVar2 != null ? aVar2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.f76937a + ", field 1=" + this.f76938b + ", field 2=" + this.f76939c;
    }
}
