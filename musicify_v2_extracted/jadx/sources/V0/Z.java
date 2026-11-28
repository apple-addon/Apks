package V0;

import android.graphics.Shader;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z extends d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<C2558y> f23209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f23210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f23211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f23212f;

    public Z() {
        throw null;
    }

    public Z(float f10, long j10, ArrayList arrayList, List list) {
        this.f23209c = list;
        this.f23210d = arrayList;
        this.f23211e = j10;
        this.f23212f = f10;
    }

    @Override // V0.d0
    public final Shader b(long j10) {
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        long j11 = this.f23211e;
        if ((9223372034707292159L & j11) == 9205357640488583168L) {
            long jG = J2.a.g(j10);
            fIntBitsToFloat = Float.intBitsToFloat((int) (jG >> 32));
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (jG & 4294967295L));
        } else {
            int i10 = (int) (j11 >> 32);
            if (Float.intBitsToFloat(i10) == Float.POSITIVE_INFINITY) {
                i10 = (int) (j10 >> 32);
            }
            fIntBitsToFloat = Float.intBitsToFloat(i10);
            int i11 = (int) (j11 & 4294967295L);
            if (Float.intBitsToFloat(i11) == Float.POSITIVE_INFINITY) {
                i11 = (int) (j10 & 4294967295L);
            }
            fIntBitsToFloat2 = Float.intBitsToFloat(i11);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2)));
        float fC = this.f23212f;
        if (fC == Float.POSITIVE_INFINITY) {
            fC = U0.f.c(j10) / 2;
        }
        return Qd.b.e(fC, jFloatToRawIntBits, this.f23210d, this.f23209c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z)) {
            return false;
        }
        Z z10 = (Z) obj;
        return kotlin.jvm.internal.l.c(this.f23209c, z10.f23209c) && kotlin.jvm.internal.l.c(this.f23210d, z10.f23210d) && U0.c.b(this.f23211e, z10.f23211e) && this.f23212f == z10.f23212f;
    }

    public final int hashCode() {
        int iHashCode = this.f23209c.hashCode() * 31;
        ArrayList arrayList = this.f23210d;
        return Integer.hashCode(0) + F9.g.b(this.f23212f, F9.h.b((iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31, 31, this.f23211e), 31);
    }

    public final String toString() {
        String str;
        long j10 = this.f23211e;
        String str2 = "";
        if ((9223372034707292159L & j10) != 9205357640488583168L) {
            str = "center=" + ((Object) U0.c.h(j10)) + ", ";
        } else {
            str = "";
        }
        float f10 = this.f23212f;
        if ((Float.floatToRawIntBits(f10) & Log.LOG_LEVEL_OFF) < 2139095040) {
            str2 = "radius=" + f10 + ", ";
        }
        return "RadialGradient(colors=" + this.f23209c + ", stops=" + this.f23210d + ", " + str + str2 + "tileMode=" + ((Object) k0.a(0)) + ')';
    }
}
