package p539a0;

import kotlin.jvm.internal.C19981l;
import p106Ei.C1118N;
import p234L0.C3408a;
import p295O1.EnumC4300n;
import p419U0.C6544d;
import p438V0.AbstractC6974U;

/* JADX INFO: renamed from: a0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8364g extends AbstractC8358a {
    @Override // p539a0.AbstractC8358a
    /* JADX INFO: renamed from: b */
    public final C8364g mo10881b(InterfaceC8359b interfaceC8359b, InterfaceC8359b interfaceC8359b2, InterfaceC8359b interfaceC8359b3, InterfaceC8359b interfaceC8359b4) {
        return new C8364g(interfaceC8359b, interfaceC8359b2, interfaceC8359b3, interfaceC8359b4);
    }

    @Override // p539a0.AbstractC8358a
    /* JADX INFO: renamed from: d */
    public final AbstractC6974U mo10882d(long j10, float f10, float f11, float f12, float f13, EnumC4300n enumC4300n) {
        if (f10 + f11 + f12 + f13 == 0.0f) {
            return new AbstractC6974U.b(C3408a.m5300e(0L, j10));
        }
        C6544d c6544dM5300e = C3408a.m5300e(0L, j10);
        EnumC4300n enumC4300n2 = EnumC4300n.Ltr;
        float f14 = enumC4300n == enumC4300n2 ? f10 : f11;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f14)) & 4294967295L) | (((long) Float.floatToRawIntBits(f14)) << 32);
        float f15 = enumC4300n == enumC4300n2 ? f11 : f10;
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f15)) & 4294967295L) | (((long) Float.floatToRawIntBits(f15)) << 32);
        float f16 = enumC4300n == enumC4300n2 ? f12 : f13;
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f16)) << 32) | (((long) Float.floatToRawIntBits(f16)) & 4294967295L);
        float f17 = enumC4300n == enumC4300n2 ? f13 : f12;
        return new AbstractC6974U.c(C1118N.m1828a(c6544dM5300e, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(f17)) << 32) | (((long) Float.floatToRawIntBits(f17)) & 4294967295L)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8364g)) {
            return false;
        }
        C8364g c8364g = (C8364g) obj;
        if (!C19981l.m26521c(this.f29036a, c8364g.f29036a)) {
            return false;
        }
        if (!C19981l.m26521c(this.f29037b, c8364g.f29037b)) {
            return false;
        }
        if (C19981l.m26521c(this.f29038c, c8364g.f29038c)) {
            return C19981l.m26521c(this.f29039d, c8364g.f29039d);
        }
        return false;
    }

    public final int hashCode() {
        return this.f29039d.hashCode() + ((this.f29038c.hashCode() + ((this.f29037b.hashCode() + (this.f29036a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f29036a + ", topEnd = " + this.f29037b + ", bottomEnd = " + this.f29038c + ", bottomStart = " + this.f29039d + ')';
    }
}
