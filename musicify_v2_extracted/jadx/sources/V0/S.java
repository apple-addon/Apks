package V0;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S extends d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<C2558y> f23199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f23200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f23201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f23202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f23203g;

    public S() {
        throw null;
    }

    public S(List list, ArrayList arrayList, long j10, long j11, int i10) {
        this.f23199c = list;
        this.f23200d = arrayList;
        this.f23201e = j10;
        this.f23202f = j11;
        this.f23203g = i10;
    }

    @Override // V0.d0
    public final Shader b(long j10) {
        long j11 = this.f23201e;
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
        long j12 = this.f23202f;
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
        ArrayList arrayList = this.f23200d;
        List<C2558y> list = this.f23199c;
        C2549o.c(arrayList, list);
        return new LinearGradient(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)), Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L)), C2549o.a(list), C2549o.b(arrayList, list), C2550p.a(this.f23203g));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S)) {
            return false;
        }
        S s10 = (S) obj;
        return kotlin.jvm.internal.l.c(this.f23199c, s10.f23199c) && kotlin.jvm.internal.l.c(this.f23200d, s10.f23200d) && U0.c.b(this.f23201e, s10.f23201e) && U0.c.b(this.f23202f, s10.f23202f) && this.f23203g == s10.f23203g;
    }

    public final int hashCode() {
        int iHashCode = this.f23199c.hashCode() * 31;
        ArrayList arrayList = this.f23200d;
        return Integer.hashCode(this.f23203g) + F9.h.b(F9.h.b((iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31, 31, this.f23201e), 31, this.f23202f);
    }

    public final String toString() {
        String str;
        long j10 = this.f23201e;
        String str2 = "";
        if (((((j10 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0) {
            str = "start=" + ((Object) U0.c.h(j10)) + ", ";
        } else {
            str = "";
        }
        long j11 = this.f23202f;
        if (((((j11 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0) {
            str2 = "end=" + ((Object) U0.c.h(j11)) + ", ";
        }
        return "LinearGradient(colors=" + this.f23199c + ", stops=" + this.f23200d + ", " + str + str2 + "tileMode=" + ((Object) k0.a(this.f23203g)) + ')';
    }
}
