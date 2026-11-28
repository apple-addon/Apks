package Ca;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public enum d {
    USER_CANCELLED(0),
    NO_SUBSCRIPTION(1),
    SUBSCRIPTION_EXPIRED(2),
    TOKEN_FETCH_ERROR(3),
    UNKNOWN(4);

    private final int errorCode;

    d(int i10) {
        this.errorCode = i10;
    }

    public final int a() {
        return this.errorCode;
    }
}
