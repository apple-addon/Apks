package p438V0;

import android.graphics.Shader;
import android.graphics.SweepGradient;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p194J2.C2443a;
import p419U0.C6543c;

/* JADX INFO: renamed from: V0.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6999j0 extends AbstractC6987d0 {

    /* JADX INFO: renamed from: c */
    public final long f23581c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f23582d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f23583e;

    public C6999j0() {
        throw null;
    }

    public C6999j0(ArrayList arrayList, ArrayList arrayList2) {
        this.f23581c = 9205357640488583168L;
        this.f23582d = arrayList;
        this.f23583e = arrayList2;
    }

    @Override // p438V0.AbstractC6987d0
    /* JADX INFO: renamed from: b */
    public final Shader mo8653b(long j10) {
        long jFloatToRawIntBits;
        long j11 = this.f23581c;
        if ((9223372034707292159L & j11) == 9205357640488583168L) {
            jFloatToRawIntBits = C2443a.m3844g(j10);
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
        ArrayList arrayList = this.f23582d;
        ArrayList arrayList2 = this.f23583e;
        C7007o.m9454c(arrayList2, arrayList);
        return new SweepGradient(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)), C7007o.m9452a(arrayList), C7007o.m9453b(arrayList2, arrayList));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6999j0)) {
            return false;
        }
        C6999j0 c6999j0 = (C6999j0) obj;
        return C6543c.m8812b(this.f23581c, c6999j0.f23581c) && C19981l.m26521c(this.f23582d, c6999j0.f23582d) && C19981l.m26521c(this.f23583e, c6999j0.f23583e);
    }

    public final int hashCode() {
        int iHashCode = (this.f23582d.hashCode() + (Long.hashCode(this.f23581c) * 31)) * 31;
        ArrayList arrayList = this.f23583e;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        String str;
        long j10 = this.f23581c;
        if ((9223372034707292159L & j10) != 9205357640488583168L) {
            str = "center=" + ((Object) C6543c.m8818h(j10)) + ", ";
        } else {
            str = "";
        }
        StringBuilder sbM3022h = C1787a.m3022h("SweepGradient(", str, "colors=");
        sbM3022h.append(this.f23582d);
        sbM3022h.append(", stops=");
        sbM3022h.append(this.f23583e);
        sbM3022h.append(')');
        return sbM3022h.toString();
    }
}
