package p438V0;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p419U0.C6543c;

/* JADX INFO: renamed from: V0.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6972S extends AbstractC6987d0 {

    /* JADX INFO: renamed from: c */
    public final List<C7017y> f23499c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f23500d;

    /* JADX INFO: renamed from: e */
    public final long f23501e;

    /* JADX INFO: renamed from: f */
    public final long f23502f;

    /* JADX INFO: renamed from: g */
    public final int f23503g;

    public C6972S() {
        throw null;
    }

    public C6972S(List list, ArrayList arrayList, long j10, long j11, int i10) {
        this.f23499c = list;
        this.f23500d = arrayList;
        this.f23501e = j10;
        this.f23502f = j11;
        this.f23503g = i10;
    }

    @Override // p438V0.AbstractC6987d0
    /* JADX INFO: renamed from: b */
    public final Shader mo8653b(long j10) {
        long j11 = this.f23501e;
        int i10 = (int) (j11 >> 32);
        if (Float.intBitsToFloat(i10) == Float.POSITIVE_INFINITY) {
            i10 = (int) (j10 >> 32);
        }
        float fIntBitsToFloat = Float.intBitsToFloat(i10);
        int i11 = (int) (j11 & 4294967295L);
        if (Float.intBitsToFloat(i11) == Float.POSITIVE_INFINITY) {
            i11 = (int) (j10 & 4294967295L);
        }
        float fIntBitsToFloat2 = Float.intBitsToFloat(i11);
        long j12 = this.f23502f;
        int i12 = (int) (j12 >> 32);
        if (Float.intBitsToFloat(i12) == Float.POSITIVE_INFINITY) {
            i12 = (int) (j10 >> 32);
        }
        float fIntBitsToFloat3 = Float.intBitsToFloat(i12);
        int i13 = (int) (j12 & 4294967295L);
        if (Float.intBitsToFloat(i13) == Float.POSITIVE_INFINITY) {
            i13 = (int) (j10 & 4294967295L);
        }
        float fIntBitsToFloat4 = Float.intBitsToFloat(i13);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L);
        ArrayList arrayList = this.f23500d;
        List<C7017y> list = this.f23499c;
        C7007o.m9454c(arrayList, list);
        return new LinearGradient(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)), Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L)), C7007o.m9452a(list), C7007o.m9453b(arrayList, list), C7008p.m9455a(this.f23503g));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6972S)) {
            return false;
        }
        C6972S c6972s = (C6972S) obj;
        return C19981l.m26521c(this.f23499c, c6972s.f23499c) && C19981l.m26521c(this.f23500d, c6972s.f23500d) && C6543c.m8812b(this.f23501e, c6972s.f23501e) && C6543c.m8812b(this.f23502f, c6972s.f23502f) && this.f23503g == c6972s.f23503g;
    }

    public final int hashCode() {
        int iHashCode = this.f23499c.hashCode() * 31;
        ArrayList arrayList = this.f23500d;
        return Integer.hashCode(this.f23503g) + C1362h.m2292b(C1362h.m2292b((iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31, 31, this.f23501e), 31, this.f23502f);
    }

    public final String toString() {
        String str;
        long j10 = this.f23501e;
        String str2 = "";
        if (((((j10 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0) {
            str = "start=" + ((Object) C6543c.m8818h(j10)) + ", ";
        } else {
            str = "";
        }
        long j11 = this.f23502f;
        if (((((j11 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0) {
            str2 = "end=" + ((Object) C6543c.m8818h(j11)) + ", ";
        }
        return "LinearGradient(colors=" + this.f23499c + ", stops=" + this.f23500d + ", " + str + str2 + "tileMode=" + ((Object) C7001k0.m9444a(this.f23503g)) + ')';
    }
}
