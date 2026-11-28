package V0;

import H.C1151a;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f23280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f23281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f23282e;

    public j0() {
        throw null;
    }

    public j0(ArrayList arrayList, ArrayList arrayList2) {
        this.f23280c = 9205357640488583168L;
        this.f23281d = arrayList;
        this.f23282e = arrayList2;
    }

    @Override // V0.d0
    public final Shader b(long j10) {
        long jFloatToRawIntBits;
        long j11 = this.f23280c;
        if ((9223372034707292159L & j11) == 9205357640488583168L) {
            jFloatToRawIntBits = J2.a.g(j10);
        } else {
            int i10 = (int) (j11 >> 32);
            if (Float.intBitsToFloat(i10) == Float.POSITIVE_INFINITY) {
                i10 = (int) (j10 >> 32);
            }
            float fIntBitsToFloat = Float.intBitsToFloat(i10);
            int i11 = (int) (j11 & 4294967295L);
            float fIntBitsToFloat2 = Float.intBitsToFloat(i11) == Float.POSITIVE_INFINITY ? Float.intBitsToFloat((int) (j10 & 4294967295L)) : Float.intBitsToFloat(i11);
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32);
        }
        ArrayList arrayList = this.f23281d;
        ArrayList arrayList2 = this.f23282e;
        C2549o.c(arrayList2, arrayList);
        return new SweepGradient(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)), C2549o.a(arrayList), C2549o.b(arrayList2, arrayList));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return U0.c.b(this.f23280c, j0Var.f23280c) && kotlin.jvm.internal.l.c(this.f23281d, j0Var.f23281d) && kotlin.jvm.internal.l.c(this.f23282e, j0Var.f23282e);
    }

    public final int hashCode() {
        int iHashCode = (this.f23281d.hashCode() + (Long.hashCode(this.f23280c) * 31)) * 31;
        ArrayList arrayList = this.f23282e;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        String str;
        long j10 = this.f23280c;
        if ((9223372034707292159L & j10) != 9205357640488583168L) {
            str = "center=" + ((Object) U0.c.h(j10)) + ", ";
        } else {
            str = "";
        }
        StringBuilder sbH = C1151a.h("SweepGradient(", str, "colors=");
        sbH.append(this.f23281d);
        sbH.append(", stops=");
        sbH.append(this.f23282e);
        sbH.append(')');
        return sbH.toString();
    }
}
