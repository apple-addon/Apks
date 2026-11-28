package p398t8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    private static final /* synthetic */ d[] $VALUES;
    public static final d CANCEL;
    public static final d COMPLETE;
    public static final d ERROR;
    public static final d IDLE;
    public static final d PAUSE;
    public static final d REQUEST_RECEIVED;
    public static final d SERVER_ERROR_3770;
    public static final d SERVICE_CANCEL_ALL;
    public static final d SERVICE_COMPLETE_ALL;
    public static final d SERVICE_COMPLETE_ALL_UI;
    public static final d SERVICE_CONNECTED;
    public static final d SERVICE_DOWNLOADING;
    public static final d SERVICE_DOWNLOAD_NUMBER_UPDATE;
    public static final d SERVICE_DOWNLOAD_START;
    public static final d SERVICE_OUT_OF_STORAGE;
    public static final d SERVICE_PAUSED;
    public static final d START;

    static {
        d dVar = new d("REQUEST_RECEIVED", 0);
        REQUEST_RECEIVED = dVar;
        d dVar2 = new d("START", 1);
        START = dVar2;
        d dVar3 = new d("CANCEL", 2);
        CANCEL = dVar3;
        d dVar4 = new d("COMPLETE", 3);
        COMPLETE = dVar4;
        d dVar5 = new d("ERROR", 4);
        ERROR = dVar5;
        d dVar6 = new d("SERVER_ERROR_3770", 5);
        SERVER_ERROR_3770 = dVar6;
        d dVar7 = new d("IDLE", 6);
        IDLE = dVar7;
        d dVar8 = new d("PAUSE", 7);
        PAUSE = dVar8;
        d dVar9 = new d("SERVICE_CONNECTED", 8);
        SERVICE_CONNECTED = dVar9;
        d dVar10 = new d("SERVICE_DOWNLOAD_START", 9);
        SERVICE_DOWNLOAD_START = dVar10;
        d dVar11 = new d("SERVICE_DOWNLOADING", 10);
        SERVICE_DOWNLOADING = dVar11;
        d dVar12 = new d("SERVICE_COMPLETE_ALL", 11);
        SERVICE_COMPLETE_ALL = dVar12;
        d dVar13 = new d("SERVICE_COMPLETE_ALL_UI", 12);
        SERVICE_COMPLETE_ALL_UI = dVar13;
        d dVar14 = new d("SERVICE_CANCEL_ALL", 13);
        SERVICE_CANCEL_ALL = dVar14;
        d dVar15 = new d("SERVICE_OUT_OF_STORAGE", 14);
        SERVICE_OUT_OF_STORAGE = dVar15;
        d dVar16 = new d("SERVICE_DOWNLOAD_NUMBER_UPDATE", 15);
        SERVICE_DOWNLOAD_NUMBER_UPDATE = dVar16;
        d dVar17 = new d("SERVICE_PAUSED", 16);
        SERVICE_PAUSED = dVar17;
        $VALUES = new d[]{dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9, dVar10, dVar11, dVar12, dVar13, dVar14, dVar15, dVar16, dVar17};
    }

    public d() {
        throw null;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}
