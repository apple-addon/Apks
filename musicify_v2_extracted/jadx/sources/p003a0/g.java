package p003a0;

import Ei.N;
import L0.a;
import O1.n;
import U0.d;
import V0.U;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends a {
    @Override // p003a0.a
    public final g b(b bVar, b bVar2, b bVar3, b bVar4) {
        return new g(bVar, bVar2, bVar3, bVar4);
    }

    @Override // p003a0.a
    public final U d(long j10, float f10, float f11, float f12, float f13, n nVar) {
        if (f10 + f11 + f12 + f13 == 0.0f) {
            return new U.b(a.e(0L, j10));
        }
        d dVarE = a.e(0L, j10);
        n nVar2 = n.Ltr;
        float f14 = nVar == nVar2 ? f10 : f11;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f14)) & 4294967295L) | (((long) Float.floatToRawIntBits(f14)) << 32);
        float f15 = nVar == nVar2 ? f11 : f10;
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f15)) & 4294967295L) | (((long) Float.floatToRawIntBits(f15)) << 32);
        float f16 = nVar == nVar2 ? f12 : f13;
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f16)) << 32) | (((long) Float.floatToRawIntBits(f16)) & 4294967295L);
        float f17 = nVar == nVar2 ? f13 : f12;
        return new U.c(N.a(dVarE, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(f17)) << 32) | (((long) Float.floatToRawIntBits(f17)) & 4294967295L)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (!l.c(this.f28628a, gVar.f28628a)) {
            return false;
        }
        if (!l.c(this.f28629b, gVar.f28629b)) {
            return false;
        }
        if (l.c(this.f28630c, gVar.f28630c)) {
            return l.c(this.f28631d, gVar.f28631d);
        }
        return false;
    }

    public final int hashCode() {
        return this.f28631d.hashCode() + ((this.f28630c.hashCode() + ((this.f28629b.hashCode() + (this.f28628a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f28628a + ", topEnd = " + this.f28629b + ", bottomEnd = " + this.f28630c + ", bottomStart = " + this.f28631d + ')';
    }
}
