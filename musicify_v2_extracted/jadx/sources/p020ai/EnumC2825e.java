package p020ai;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ai.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC2825e {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC2825e[] $VALUES;
    public static final EnumC2825e ERROR;
    public static final EnumC2825e HIDDEN;
    public static final EnumC2825e WARNING;

    static {
        EnumC2825e enumC2825e = new EnumC2825e("WARNING", 0);
        WARNING = enumC2825e;
        EnumC2825e enumC2825e2 = new EnumC2825e("ERROR", 1);
        ERROR = enumC2825e2;
        EnumC2825e enumC2825e3 = new EnumC2825e("HIDDEN", 2);
        HIDDEN = enumC2825e3;
        EnumC2825e[] enumC2825eArr = {enumC2825e, enumC2825e2, enumC2825e3};
        $VALUES = enumC2825eArr;
        $ENTRIES = C4609h0.e(enumC2825eArr);
    }

    public EnumC2825e() {
        throw null;
    }

    public static EnumC2825e valueOf(String str) {
        return (EnumC2825e) Enum.valueOf(EnumC2825e.class, str);
    }

    public static EnumC2825e[] values() {
        return (EnumC2825e[]) $VALUES.clone();
    }
}
