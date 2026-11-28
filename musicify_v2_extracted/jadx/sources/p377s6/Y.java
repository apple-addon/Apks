package p377s6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y {
    public static final Y zza;
    public static final Y zzb;
    public static final Y zzc;
    public static final Y zzd;
    public static final Y zze;
    public static final Y zzf;
    public static final Y zzg;
    private static final /* synthetic */ Y[] zzh;

    static {
        Y y10 = new Y("CANCEL", 0);
        zza = y10;
        Y y11 = new Y("RESTORE", 1);
        zzb = y11;
        Y y12 = new Y("PAUSE", 2);
        zzc = y12;
        Y y13 = new Y("RESUME", 3);
        zzd = y13;
        Y y14 = new Y("FIX_PAYMENT", 4);
        zze = y14;
        Y y15 = new Y("CONFIRM_PRICE_CHANGE", 5);
        zzf = y15;
        Y y16 = new Y("CONFIRM_PRICE_STEP_UP", 6);
        zzg = y16;
        zzh = new Y[]{y10, y11, y12, y13, y14, y15, y16};
    }

    public static Y[] values() {
        return (Y[]) zzh.clone();
    }
}
