package p786o1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: o1.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C20967J0 {

    /* JADX INFO: renamed from: a */
    public static final long f68216a = a.m27631b(0, 0, 0, 0);

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f68217b = 0;

    /* JADX INFO: renamed from: o1.J0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static final int m27630a(int i10, long j10) {
            int i11 = C20967J0.f68217b;
            return ((int) (j10 >> (i10 * 15))) & 32767;
        }

        /* JADX INFO: renamed from: b */
        public static long m27631b(int i10, int i11, int i12, int i13) {
            return (((long) (i11 & 32767)) << 15) | ((long) (i10 & 32767)) | (((long) (i12 & 32767)) << 30) | (((long) (i13 & 32767)) << 45) | Long.MIN_VALUE;
        }
    }
}
