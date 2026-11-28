package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface r1 {
    default long a() {
        long j10 = Integer.MIN_VALUE;
        return (j10 & 4294967295L) | (j10 << 32);
    }

    boolean b();
}
