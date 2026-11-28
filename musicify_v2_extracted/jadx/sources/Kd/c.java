package Kd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f10972b;

    /* JADX INFO: compiled from: MusicApp */
    public enum a implements Lg.c {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);

        private final int number_;

        a(int i10) {
            this.number_ = i10;
        }

        @Override // Lg.c
        public final int getNumber() {
            return this.number_;
        }
    }

    public c(long j10, a aVar) {
        this.f10971a = j10;
        this.f10972b = aVar;
    }
}
