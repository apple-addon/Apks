package p054Ca;

/* JADX INFO: renamed from: Ca.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC0614d {
    USER_CANCELLED(0),
    NO_SUBSCRIPTION(1),
    SUBSCRIPTION_EXPIRED(2),
    TOKEN_FETCH_ERROR(3),
    UNKNOWN(4);

    private final int errorCode;

    EnumC0614d(int i10) {
        this.errorCode = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m1174a() {
        return this.errorCode;
    }
}
