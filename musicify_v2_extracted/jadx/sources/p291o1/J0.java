package p291o1;

import p287ni.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@b
public final class J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f66545a = a.b(0, 0, 0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f66546b = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static final int a(int i10, long j10) {
            int i11 = J0.f66546b;
            return ((int) (j10 >> (i10 * 15))) & 32767;
        }

        public static long b(int i10, int i11, int i12, int i13) {
            return (((long) (i11 & 32767)) << 15) | ((long) (i10 & 32767)) | (((long) (i12 & 32767)) << 30) | (((long) (i13 & 32767)) << 45) | Long.MIN_VALUE;
        }
    }
}
