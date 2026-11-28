package p438V0;

import android.graphics.Shader;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p118F9.C1362h;
import p194J2.C2443a;
import p349Qd.C4787b;
import p419U0.C6543c;
import p419U0.C6546f;

/* JADX INFO: renamed from: V0.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6979Z extends AbstractC6987d0 {

    /* JADX INFO: renamed from: c */
    public final List<C7017y> f23509c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f23510d;

    /* JADX INFO: renamed from: e */
    public final long f23511e;

    /* JADX INFO: renamed from: f */
    public final float f23512f;

    public C6979Z() {
        throw null;
    }

    public C6979Z(float f10, long j10, ArrayList arrayList, List list) {
        this.f23509c = list;
        this.f23510d = arrayList;
        this.f23511e = j10;
        this.f23512f = f10;
    }

    @Override // p438V0.AbstractC6987d0
    /* JADX INFO: renamed from: b */
    public final Shader mo8653b(long j10) {
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        long j11 = this.f23511e;
        if ((9223372034707292159L & j11) == 9205357640488583168L) {
            long jM3844g = C2443a.m3844g(j10);
            fIntBitsToFloat = Float.intBitsToFloat((int) (jM3844g >> 32));
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM3844g & 4294967295L));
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
        float fM8834c = this.f23512f;
        if (fM8834c == Float.POSITIVE_INFINITY) {
            fM8834c = C6546f.m8834c(j10) / 2;
        }
        return C4787b.m7061e(fM8834c, jFloatToRawIntBits, this.f23510d, this.f23509c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6979Z)) {
            return false;
        }
        C6979Z c6979z = (C6979Z) obj;
        return C19981l.m26521c(this.f23509c, c6979z.f23509c) && C19981l.m26521c(this.f23510d, c6979z.f23510d) && C6543c.m8812b(this.f23511e, c6979z.f23511e) && this.f23512f == c6979z.f23512f;
    }

    public final int hashCode() {
        int iHashCode = this.f23509c.hashCode() * 31;
        ArrayList arrayList = this.f23510d;
        return Integer.hashCode(0) + C1361g.m2290b(this.f23512f, C1362h.m2292b((iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31, 31, this.f23511e), 31);
    }

    public final String toString() {
        String str;
        long j10 = this.f23511e;
        String str2 = "";
        if ((9223372034707292159L & j10) != 9205357640488583168L) {
            str = "center=" + ((Object) C6543c.m8818h(j10)) + ", ";
        } else {
            str = "";
        }
        float f10 = this.f23512f;
        if ((Float.floatToRawIntBits(f10) & Log.LOG_LEVEL_OFF) < 2139095040) {
            str2 = "radius=" + f10 + ", ";
        }
        return "RadialGradient(colors=" + this.f23509c + ", stops=" + this.f23510d + ", " + str + str2 + "tileMode=" + ((Object) C7001k0.m9444a(0)) + ')';
    }
}
