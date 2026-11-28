package p438V0;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: V0.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C7003l0 {

    /* JADX INFO: renamed from: b */
    public static final long f23589b = C7009q.m9456a(0.5f, 0.5f);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f23590c = 0;

    /* JADX INFO: renamed from: a */
    public final long f23591a;

    /* JADX INFO: renamed from: a */
    public static final boolean m9445a(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: b */
    public static final float m9446b(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    /* JADX INFO: renamed from: c */
    public static final float m9447c(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: d */
    public static String m9448d(long j10) {
        return "TransformOrigin(packedValue=" + j10 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7003l0) {
            return this.f23591a == ((C7003l0) obj).f23591a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f23591a);
    }

    public final String toString() {
        return m9448d(this.f23591a);
    }
}
