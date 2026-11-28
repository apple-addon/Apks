package p398t8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum d extends java.lang.Enum<p398t8.d> {
    private static final /* synthetic */ p398t8.d[] $VALUES = null;
    public static final p398t8.d CANCEL = null;
    public static final p398t8.d COMPLETE = null;
    public static final p398t8.d ERROR = null;
    public static final p398t8.d IDLE = null;
    public static final p398t8.d PAUSE = null;
    public static final p398t8.d REQUEST_RECEIVED = null;
    public static final p398t8.d SERVER_ERROR_3770 = null;
    public static final p398t8.d SERVICE_CANCEL_ALL = null;
    public static final p398t8.d SERVICE_COMPLETE_ALL = null;
    public static final p398t8.d SERVICE_COMPLETE_ALL_UI = null;
    public static final p398t8.d SERVICE_CONNECTED = null;
    public static final p398t8.d SERVICE_DOWNLOADING = null;
    public static final p398t8.d SERVICE_DOWNLOAD_NUMBER_UPDATE = null;
    public static final p398t8.d SERVICE_DOWNLOAD_START = null;
    public static final p398t8.d SERVICE_OUT_OF_STORAGE = null;
    public static final p398t8.d SERVICE_PAUSED = null;
    public static final p398t8.d START = null;

    static {
            t8.d r1 = new t8.d
            java.lang.String r0 = "REQUEST_RECEIVED"
            r2 = 0
            r1.<init>(r0, r2)
            p398t8.d.REQUEST_RECEIVED = r1
            t8.d r2 = new t8.d
            java.lang.String r0 = "START"
            r3 = 1
            r2.<init>(r0, r3)
            p398t8.d.START = r2
            t8.d r3 = new t8.d
            java.lang.String r0 = "CANCEL"
            r4 = 2
            r3.<init>(r0, r4)
            p398t8.d.CANCEL = r3
            t8.d r4 = new t8.d
            java.lang.String r0 = "COMPLETE"
            r5 = 3
            r4.<init>(r0, r5)
            p398t8.d.COMPLETE = r4
            t8.d r5 = new t8.d
            java.lang.String r0 = "ERROR"
            r6 = 4
            r5.<init>(r0, r6)
            p398t8.d.ERROR = r5
            t8.d r6 = new t8.d
            java.lang.String r0 = "SERVER_ERROR_3770"
            r7 = 5
            r6.<init>(r0, r7)
            p398t8.d.SERVER_ERROR_3770 = r6
            t8.d r7 = new t8.d
            java.lang.String r0 = "IDLE"
            r8 = 6
            r7.<init>(r0, r8)
            p398t8.d.IDLE = r7
            t8.d r8 = new t8.d
            java.lang.String r0 = "PAUSE"
            r9 = 7
            r8.<init>(r0, r9)
            p398t8.d.PAUSE = r8
            t8.d r9 = new t8.d
            java.lang.String r0 = "SERVICE_CONNECTED"
            r10 = 8
            r9.<init>(r0, r10)
            p398t8.d.SERVICE_CONNECTED = r9
            t8.d r10 = new t8.d
            java.lang.String r0 = "SERVICE_DOWNLOAD_START"
            r11 = 9
            r10.<init>(r0, r11)
            p398t8.d.SERVICE_DOWNLOAD_START = r10
            t8.d r11 = new t8.d
            java.lang.String r0 = "SERVICE_DOWNLOADING"
            r12 = 10
            r11.<init>(r0, r12)
            p398t8.d.SERVICE_DOWNLOADING = r11
            t8.d r12 = new t8.d
            java.lang.String r0 = "SERVICE_COMPLETE_ALL"
            r13 = 11
            r12.<init>(r0, r13)
            p398t8.d.SERVICE_COMPLETE_ALL = r12
            t8.d r13 = new t8.d
            java.lang.String r0 = "SERVICE_COMPLETE_ALL_UI"
            r14 = 12
            r13.<init>(r0, r14)
            p398t8.d.SERVICE_COMPLETE_ALL_UI = r13
            t8.d r14 = new t8.d
            java.lang.String r0 = "SERVICE_CANCEL_ALL"
            r15 = 13
            r14.<init>(r0, r15)
            p398t8.d.SERVICE_CANCEL_ALL = r14
            t8.d r15 = new t8.d
            java.lang.String r0 = "SERVICE_OUT_OF_STORAGE"
            r16 = r1
            r1 = 14
            r15.<init>(r0, r1)
            p398t8.d.SERVICE_OUT_OF_STORAGE = r15
            t8.d r0 = new t8.d
            java.lang.String r1 = "SERVICE_DOWNLOAD_NUMBER_UPDATE"
            r17 = r2
            r2 = 15
            r0.<init>(r1, r2)
            p398t8.d.SERVICE_DOWNLOAD_NUMBER_UPDATE = r0
            t8.d r1 = new t8.d
            java.lang.String r2 = "SERVICE_PAUSED"
            r18 = r0
            r0 = 16
            r1.<init>(r2, r0)
            p398t8.d.SERVICE_PAUSED = r1
            r2 = r17
            r17 = r1
            r1 = r16
            r16 = r18
            t8.d[] r0 = new p398t8.d[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17}
            p398t8.d.$VALUES = r0
            return
    }

    public d() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p398t8.d valueOf(java.lang.String r1) {
            java.lang.Class<t8.d> r0 = p398t8.d.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            t8.d r1 = (p398t8.d) r1
            return r1
    }

    public static p398t8.d[] values() {
            t8.d[] r0 = p398t8.d.$VALUES
            java.lang.Object r0 = r0.clone()
            t8.d[] r0 = (p398t8.d[]) r0
            return r0
    }
}
