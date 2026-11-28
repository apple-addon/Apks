package p987z3;

import com.google.android.exoplayer2.C16311C;
import java.util.Arrays;
import java.util.List;
import p047C3.C0519d0;
import p512Yf.C7993c;

/* JADX INFO: renamed from: z3.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25747z {

    /* JADX INFO: renamed from: a */
    public final a[] f89172a;

    /* JADX INFO: renamed from: b */
    public final long f89173b;

    public C25747z() {
        throw null;
    }

    public C25747z(a... aVarArr) {
        this(C16311C.TIME_UNSET, aVarArr);
    }

    /* JADX INFO: renamed from: a */
    public final C25747z m32176a(a... aVarArr) {
        if (aVarArr.length == 0) {
            return this;
        }
        int i10 = C0519d0.f1713a;
        a[] aVarArr2 = this.f89172a;
        Object[] objArrCopyOf = Arrays.copyOf(aVarArr2, aVarArr2.length + aVarArr.length);
        System.arraycopy(aVarArr, 0, objArrCopyOf, aVarArr2.length, aVarArr.length);
        return new C25747z(this.f89173b, (a[]) objArrCopyOf);
    }

    /* JADX INFO: renamed from: b */
    public final C25747z m32177b(C25747z c25747z) {
        return c25747z == null ? this : m32176a(c25747z.f89172a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C25747z.class == obj.getClass()) {
            C25747z c25747z = (C25747z) obj;
            if (Arrays.equals(this.f89172a, c25747z.f89172a) && this.f89173b == c25747z.f89173b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return C7993c.m10457b(this.f89173b) + (Arrays.hashCode(this.f89172a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("entries=");
        sb2.append(Arrays.toString(this.f89172a));
        long j10 = this.f89173b;
        if (j10 == C16311C.TIME_UNSET) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j10;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public C25747z(long j10, a... aVarArr) {
        this.f89173b = j10;
        this.f89172a = aVarArr;
    }

    public C25747z(List<? extends a> list) {
        this((a[]) list.toArray(new a[0]));
    }

    /* JADX INFO: renamed from: z3.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        default byte[] getWrappedMetadataBytes() {
            return null;
        }

        default C25739r getWrappedMetadataFormat() {
            return null;
        }

        /* JADX INFO: renamed from: a */
        default void mo26666a(C25746y.a aVar) {
        }
    }
}
