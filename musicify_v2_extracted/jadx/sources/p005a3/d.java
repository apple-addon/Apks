package p005a3;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d ACTIVITY;
    public static final d BROADCAST;
    public static final d CALLBACK;
    public static final d FOREGROUND_SERVICE;
    public static final d SERVICE;

    static {
        d dVar = new d("ACTIVITY", 0);
        ACTIVITY = dVar;
        d dVar2 = new d("BROADCAST", 1);
        BROADCAST = dVar2;
        d dVar3 = new d("SERVICE", 2);
        SERVICE = dVar3;
        d dVar4 = new d("FOREGROUND_SERVICE", 3);
        FOREGROUND_SERVICE = dVar4;
        d dVar5 = new d("CALLBACK", 4);
        CALLBACK = dVar5;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5};
        $VALUES = dVarArr;
        $ENTRIES = C4609h0.e(dVarArr);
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
