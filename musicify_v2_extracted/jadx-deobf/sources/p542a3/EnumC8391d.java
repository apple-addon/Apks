package p542a3;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8391d {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC8391d[] $VALUES;
    public static final EnumC8391d ACTIVITY;
    public static final EnumC8391d BROADCAST;
    public static final EnumC8391d CALLBACK;
    public static final EnumC8391d FOREGROUND_SERVICE;
    public static final EnumC8391d SERVICE;

    static {
        EnumC8391d enumC8391d = new EnumC8391d("ACTIVITY", 0);
        ACTIVITY = enumC8391d;
        EnumC8391d enumC8391d2 = new EnumC8391d("BROADCAST", 1);
        BROADCAST = enumC8391d2;
        EnumC8391d enumC8391d3 = new EnumC8391d("SERVICE", 2);
        SERVICE = enumC8391d3;
        EnumC8391d enumC8391d4 = new EnumC8391d("FOREGROUND_SERVICE", 3);
        FOREGROUND_SERVICE = enumC8391d4;
        EnumC8391d enumC8391d5 = new EnumC8391d("CALLBACK", 4);
        CALLBACK = enumC8391d5;
        EnumC8391d[] enumC8391dArr = {enumC8391d, enumC8391d2, enumC8391d3, enumC8391d4, enumC8391d5};
        $VALUES = enumC8391dArr;
        $ENTRIES = C17167h0.m21477e(enumC8391dArr);
    }

    public EnumC8391d() {
        throw null;
    }

    public static EnumC8391d valueOf(String str) {
        return (EnumC8391d) Enum.valueOf(EnumC8391d.class, str);
    }

    public static EnumC8391d[] values() {
        return (EnumC8391d[]) $VALUES.clone();
    }
}
