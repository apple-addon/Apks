package p375s4;

import Z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface f extends F {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends F.b implements f {
        @Override // p375s4.f
        public final int b() {
            return -2147483647;
        }

        @Override // p375s4.f
        public final long getDataEndPosition() {
            return -1L;
        }

        @Override // p375s4.f
        public final long getTimeUs(long j10) {
            return 0L;
        }
    }

    int b();

    long getDataEndPosition();

    long getTimeUs(long j10);
}
