package p509z3;

import C3.d0;
import Yf.c;
import com.google.android.exoplayer2.C;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a[] f87227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f87228b;

    public z() {
        throw null;
    }

    public z(a... aVarArr) {
        this(C.TIME_UNSET, aVarArr);
    }

    public final z a(a... aVarArr) {
        if (aVarArr.length == 0) {
            return this;
        }
        int i10 = d0.f1720a;
        a[] aVarArr2 = this.f87227a;
        Object[] objArrCopyOf = Arrays.copyOf(aVarArr2, aVarArr2.length + aVarArr.length);
        System.arraycopy(aVarArr, 0, objArrCopyOf, aVarArr2.length, aVarArr.length);
        return new z(this.f87228b, (a[]) objArrCopyOf);
    }

    public final z b(z zVar) {
        return zVar == null ? this : a(zVar.f87227a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z.class == obj.getClass()) {
            z zVar = (z) obj;
            if (Arrays.equals(this.f87227a, zVar.f87227a) && this.f87228b == zVar.f87228b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return c.b(this.f87228b) + (Arrays.hashCode(this.f87227a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("entries=");
        sb2.append(Arrays.toString(this.f87227a));
        long j10 = this.f87228b;
        if (j10 == C.TIME_UNSET) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j10;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public z(long j10, a... aVarArr) {
        this.f87228b = j10;
        this.f87227a = aVarArr;
    }

    public z(List<? extends a> list) {
        this((a[]) list.toArray(new a[0]));
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        default byte[] getWrappedMetadataBytes() {
            return null;
        }

        default r getWrappedMetadataFormat() {
            return null;
        }

        default void a(y.a aVar) {
        }
    }
}
