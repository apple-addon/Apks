package p881t8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: t8.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC23303d {
    private static final /* synthetic */ EnumC23303d[] $VALUES;
    public static final EnumC23303d CANCEL;
    public static final EnumC23303d COMPLETE;
    public static final EnumC23303d ERROR;
    public static final EnumC23303d IDLE;
    public static final EnumC23303d PAUSE;
    public static final EnumC23303d REQUEST_RECEIVED;
    public static final EnumC23303d SERVER_ERROR_3770;
    public static final EnumC23303d SERVICE_CANCEL_ALL;
    public static final EnumC23303d SERVICE_COMPLETE_ALL;
    public static final EnumC23303d SERVICE_COMPLETE_ALL_UI;
    public static final EnumC23303d SERVICE_CONNECTED;
    public static final EnumC23303d SERVICE_DOWNLOADING;
    public static final EnumC23303d SERVICE_DOWNLOAD_NUMBER_UPDATE;
    public static final EnumC23303d SERVICE_DOWNLOAD_START;
    public static final EnumC23303d SERVICE_OUT_OF_STORAGE;
    public static final EnumC23303d SERVICE_PAUSED;
    public static final EnumC23303d START;

    static {
        EnumC23303d enumC23303d = new EnumC23303d("REQUEST_RECEIVED", 0);
        REQUEST_RECEIVED = enumC23303d;
        EnumC23303d enumC23303d2 = new EnumC23303d("START", 1);
        START = enumC23303d2;
        EnumC23303d enumC23303d3 = new EnumC23303d("CANCEL", 2);
        CANCEL = enumC23303d3;
        EnumC23303d enumC23303d4 = new EnumC23303d("COMPLETE", 3);
        COMPLETE = enumC23303d4;
        EnumC23303d enumC23303d5 = new EnumC23303d("ERROR", 4);
        ERROR = enumC23303d5;
        EnumC23303d enumC23303d6 = new EnumC23303d("SERVER_ERROR_3770", 5);
        SERVER_ERROR_3770 = enumC23303d6;
        EnumC23303d enumC23303d7 = new EnumC23303d("IDLE", 6);
        IDLE = enumC23303d7;
        EnumC23303d enumC23303d8 = new EnumC23303d("PAUSE", 7);
        PAUSE = enumC23303d8;
        EnumC23303d enumC23303d9 = new EnumC23303d("SERVICE_CONNECTED", 8);
        SERVICE_CONNECTED = enumC23303d9;
        EnumC23303d enumC23303d10 = new EnumC23303d("SERVICE_DOWNLOAD_START", 9);
        SERVICE_DOWNLOAD_START = enumC23303d10;
        EnumC23303d enumC23303d11 = new EnumC23303d("SERVICE_DOWNLOADING", 10);
        SERVICE_DOWNLOADING = enumC23303d11;
        EnumC23303d enumC23303d12 = new EnumC23303d("SERVICE_COMPLETE_ALL", 11);
        SERVICE_COMPLETE_ALL = enumC23303d12;
        EnumC23303d enumC23303d13 = new EnumC23303d("SERVICE_COMPLETE_ALL_UI", 12);
        SERVICE_COMPLETE_ALL_UI = enumC23303d13;
        EnumC23303d enumC23303d14 = new EnumC23303d("SERVICE_CANCEL_ALL", 13);
        SERVICE_CANCEL_ALL = enumC23303d14;
        EnumC23303d enumC23303d15 = new EnumC23303d("SERVICE_OUT_OF_STORAGE", 14);
        SERVICE_OUT_OF_STORAGE = enumC23303d15;
        EnumC23303d enumC23303d16 = new EnumC23303d("SERVICE_DOWNLOAD_NUMBER_UPDATE", 15);
        SERVICE_DOWNLOAD_NUMBER_UPDATE = enumC23303d16;
        EnumC23303d enumC23303d17 = new EnumC23303d("SERVICE_PAUSED", 16);
        SERVICE_PAUSED = enumC23303d17;
        $VALUES = new EnumC23303d[]{enumC23303d, enumC23303d2, enumC23303d3, enumC23303d4, enumC23303d5, enumC23303d6, enumC23303d7, enumC23303d8, enumC23303d9, enumC23303d10, enumC23303d11, enumC23303d12, enumC23303d13, enumC23303d14, enumC23303d15, enumC23303d16, enumC23303d17};
    }

    public EnumC23303d() {
        throw null;
    }

    public static EnumC23303d valueOf(String str) {
        return (EnumC23303d) Enum.valueOf(EnumC23303d.class, str);
    }

    public static EnumC23303d[] values() {
        return (EnumC23303d[]) $VALUES.clone();
    }
}
