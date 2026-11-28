package p839qk;

/* JADX INFO: renamed from: qk.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC22872b {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    SETTINGS_TIMEOUT(4),
    STREAM_CLOSED(5),
    FRAME_SIZE_ERROR(6),
    REFUSED_STREAM(7),
    CANCEL(8),
    COMPRESSION_ERROR(9),
    CONNECT_ERROR(10),
    ENHANCE_YOUR_CALM(11),
    INADEQUATE_SECURITY(12),
    HTTP_1_1_REQUIRED(13);

    public static final a Companion = new a();
    private final int httpCode;

    /* JADX INFO: renamed from: qk.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    EnumC22872b(int i10) {
        this.httpCode = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m29170a() {
        return this.httpCode;
    }
}
