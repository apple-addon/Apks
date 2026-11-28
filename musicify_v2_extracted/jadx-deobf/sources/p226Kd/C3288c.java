package p226Kd;

import p249Lg.InterfaceC3535c;

/* JADX INFO: renamed from: Kd.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3288c {

    /* JADX INFO: renamed from: a */
    public final long f11096a;

    /* JADX INFO: renamed from: b */
    public final a f11097b;

    /* JADX INFO: renamed from: Kd.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public enum a implements InterfaceC3535c {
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

        @Override // p249Lg.InterfaceC3535c
        public final int getNumber() {
            return this.number_;
        }
    }

    public C3288c(long j10, a aVar) {
        this.f11096a = j10;
        this.f11097b = aVar;
    }
}
