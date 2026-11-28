package p786o1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: o1.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C21018p {
    /* JADX INFO: renamed from: a */
    public static final int m27780a(long j10, long j11) {
        boolean zM27783d = m27783d(j10);
        if (zM27783d != m27783d(j11)) {
            return zM27783d ? -1 : 1;
        }
        int iSignum = (int) Math.signum(m27781b(j10) - m27781b(j11));
        if (Math.min(m27781b(j10), m27781b(j11)) >= 0.0f && m27782c(j10) != m27782c(j11)) {
            return m27782c(j10) ? -1 : 1;
        }
        return iSignum;
    }

    /* JADX INFO: renamed from: b */
    public static final float m27781b(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m27782c(long j10) {
        return (j10 & 2) != 0;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m27783d(long j10) {
        return (j10 & 1) != 0;
    }
}
