package ai;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ai.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC8528e {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC8528e[] $VALUES;
    public static final EnumC8528e ERROR;
    public static final EnumC8528e HIDDEN;
    public static final EnumC8528e WARNING;

    static {
        EnumC8528e enumC8528e = new EnumC8528e("WARNING", 0);
        WARNING = enumC8528e;
        EnumC8528e enumC8528e2 = new EnumC8528e("ERROR", 1);
        ERROR = enumC8528e2;
        EnumC8528e enumC8528e3 = new EnumC8528e("HIDDEN", 2);
        HIDDEN = enumC8528e3;
        EnumC8528e[] enumC8528eArr = {enumC8528e, enumC8528e2, enumC8528e3};
        $VALUES = enumC8528eArr;
        $ENTRIES = C17167h0.m21477e(enumC8528eArr);
    }

    public EnumC8528e() {
        throw null;
    }

    public static EnumC8528e valueOf(String str) {
        return (EnumC8528e) Enum.valueOf(EnumC8528e.class, str);
    }

    public static EnumC8528e[] values() {
        return (EnumC8528e[]) $VALUES.clone();
    }
}
