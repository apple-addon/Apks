package p291o1;

import p287ni.b;

/* JADX INFO: renamed from: o1.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@b
public final class C5581p {
    public static final int a(long j10, long j11) {
        boolean zD = d(j10);
        if (zD != d(j11)) {
            return zD ? -1 : 1;
        }
        int iSignum = (int) Math.signum(b(j10) - b(j11));
        if (Math.min(b(j10), b(j11)) >= 0.0f && c(j10) != c(j11)) {
            return c(j10) ? -1 : 1;
        }
        return iSignum;
    }

    public static final float b(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    public static final boolean c(long j10) {
        return (j10 & 2) != 0;
    }

    public static final boolean d(long j10) {
        return (j10 & 1) != 0;
    }
}
