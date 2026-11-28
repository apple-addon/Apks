package p375s4;

import H.C1151a;
import java.util.Objects;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f75209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f75210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f75211c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f75212a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f75213b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f75214c;

        public a(float f10, int i10, int i11) {
            this.f75212a = i10;
            this.f75213b = i11;
            this.f75214c = f10;
        }

        public static a a(int i10) {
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
            return this.f75212a == aVar.f75212a && this.f75213b == aVar.f75213b && Float.compare(this.f75214c, aVar.f75214c) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f75214c) + (((this.f75212a * 31) + this.f75213b) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("GainField{name=");
            sb2.append(this.f75212a);
            sb2.append(", originator=");
            sb2.append(this.f75213b);
            sb2.append(", gain=");
            return C1151a.e(sb2, this.f75214c, '}');
        }
    }

    public e(float f10, a aVar, a aVar2) {
        this.f75209a = f10;
        this.f75210b = aVar;
        this.f75211c = aVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f75209a, eVar.f75209a) == 0 && Objects.equals(this.f75210b, eVar.f75210b) && Objects.equals(this.f75211c, eVar.f75211c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f75209a) * 31;
        a aVar = this.f75210b;
        int iHashCode2 = (iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31;
        a aVar2 = this.f75211c;
        return iHashCode2 + (aVar2 != null ? aVar2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.f75209a + ", field 1=" + this.f75210b + ", field 2=" + this.f75211c;
    }
}
