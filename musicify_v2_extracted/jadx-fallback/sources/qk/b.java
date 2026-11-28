package qk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum b extends java.lang.Enum<qk.b> {
    private static final /* synthetic */ qk.b[] $VALUES = null;
    public static final qk.b CANCEL = null;
    public static final qk.b COMPRESSION_ERROR = null;
    public static final qk.b CONNECT_ERROR = null;
    public static final qk.b.a Companion = null;
    public static final qk.b ENHANCE_YOUR_CALM = null;
    public static final qk.b FLOW_CONTROL_ERROR = null;
    public static final qk.b FRAME_SIZE_ERROR = null;
    public static final qk.b HTTP_1_1_REQUIRED = null;
    public static final qk.b INADEQUATE_SECURITY = null;
    public static final qk.b INTERNAL_ERROR = null;
    public static final qk.b NO_ERROR = null;
    public static final qk.b PROTOCOL_ERROR = null;
    public static final qk.b REFUSED_STREAM = null;
    public static final qk.b SETTINGS_TIMEOUT = null;
    public static final qk.b STREAM_CLOSED = null;
    private final int httpCode;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            qk.b r0 = new qk.b
            java.lang.String r1 = "NO_ERROR"
            r2 = 0
            r0.<init>(r1, r2, r2)
            qk.b.NO_ERROR = r0
            qk.b r1 = new qk.b
            java.lang.String r2 = "PROTOCOL_ERROR"
            r3 = 1
            r1.<init>(r2, r3, r3)
            qk.b.PROTOCOL_ERROR = r1
            qk.b r2 = new qk.b
            java.lang.String r3 = "INTERNAL_ERROR"
            r4 = 2
            r2.<init>(r3, r4, r4)
            qk.b.INTERNAL_ERROR = r2
            qk.b r3 = new qk.b
            java.lang.String r4 = "FLOW_CONTROL_ERROR"
            r5 = 3
            r3.<init>(r4, r5, r5)
            qk.b.FLOW_CONTROL_ERROR = r3
            qk.b r4 = new qk.b
            java.lang.String r5 = "SETTINGS_TIMEOUT"
            r6 = 4
            r4.<init>(r5, r6, r6)
            qk.b.SETTINGS_TIMEOUT = r4
            qk.b r5 = new qk.b
            java.lang.String r6 = "STREAM_CLOSED"
            r7 = 5
            r5.<init>(r6, r7, r7)
            qk.b.STREAM_CLOSED = r5
            qk.b r6 = new qk.b
            java.lang.String r7 = "FRAME_SIZE_ERROR"
            r8 = 6
            r6.<init>(r7, r8, r8)
            qk.b.FRAME_SIZE_ERROR = r6
            qk.b r7 = new qk.b
            java.lang.String r8 = "REFUSED_STREAM"
            r9 = 7
            r7.<init>(r8, r9, r9)
            qk.b.REFUSED_STREAM = r7
            qk.b r8 = new qk.b
            java.lang.String r9 = "CANCEL"
            r10 = 8
            r8.<init>(r9, r10, r10)
            qk.b.CANCEL = r8
            qk.b r9 = new qk.b
            java.lang.String r10 = "COMPRESSION_ERROR"
            r11 = 9
            r9.<init>(r10, r11, r11)
            qk.b.COMPRESSION_ERROR = r9
            qk.b r10 = new qk.b
            java.lang.String r11 = "CONNECT_ERROR"
            r12 = 10
            r10.<init>(r11, r12, r12)
            qk.b.CONNECT_ERROR = r10
            qk.b r11 = new qk.b
            java.lang.String r12 = "ENHANCE_YOUR_CALM"
            r13 = 11
            r11.<init>(r12, r13, r13)
            qk.b.ENHANCE_YOUR_CALM = r11
            qk.b r12 = new qk.b
            java.lang.String r13 = "INADEQUATE_SECURITY"
            r14 = 12
            r12.<init>(r13, r14, r14)
            qk.b.INADEQUATE_SECURITY = r12
            qk.b r13 = new qk.b
            java.lang.String r14 = "HTTP_1_1_REQUIRED"
            r15 = 13
            r13.<init>(r14, r15, r15)
            qk.b.HTTP_1_1_REQUIRED = r13
            qk.b[] r0 = new qk.b[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13}
            qk.b.$VALUES = r0
            qk.b$a r0 = new qk.b$a
            r0.<init>()
            qk.b.Companion = r0
            return
    }

    public b(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.httpCode = r3
            return
    }

    public static qk.b valueOf(java.lang.String r1) {
            java.lang.Class<qk.b> r0 = qk.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            qk.b r1 = (qk.b) r1
            return r1
    }

    public static qk.b[] values() {
            qk.b[] r0 = qk.b.$VALUES
            java.lang.Object r0 = r0.clone()
            qk.b[] r0 = (qk.b[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.httpCode
            return r0
    }
}
