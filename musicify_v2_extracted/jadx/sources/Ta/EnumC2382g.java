package Ta;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ta.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC2382g {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC2382g[] $VALUES;
    public static final EnumC2382g CANCEL;
    public static final EnumC2382g ENTRY;
    public static final EnumC2382g EXIT;
    public static final EnumC2382g INPUT;
    public static final EnumC2382g NONE;
    public static final EnumC2382g PRE_INPUT;
    public static final EnumC2382g REFINEMENT;
    public static final EnumC2382g WAIT;

    static {
        EnumC2382g enumC2382g = new EnumC2382g("NONE", 0);
        NONE = enumC2382g;
        EnumC2382g enumC2382g2 = new EnumC2382g("PRE_INPUT", 1);
        PRE_INPUT = enumC2382g2;
        EnumC2382g enumC2382g3 = new EnumC2382g("INPUT", 2);
        INPUT = enumC2382g3;
        EnumC2382g enumC2382g4 = new EnumC2382g("ENTRY", 3);
        ENTRY = enumC2382g4;
        EnumC2382g enumC2382g5 = new EnumC2382g("WAIT", 4);
        WAIT = enumC2382g5;
        EnumC2382g enumC2382g6 = new EnumC2382g("EXIT", 5);
        EXIT = enumC2382g6;
        EnumC2382g enumC2382g7 = new EnumC2382g("CANCEL", 6);
        CANCEL = enumC2382g7;
        EnumC2382g enumC2382g8 = new EnumC2382g("REFINEMENT", 7);
        REFINEMENT = enumC2382g8;
        EnumC2382g[] enumC2382gArr = {enumC2382g, enumC2382g2, enumC2382g3, enumC2382g4, enumC2382g5, enumC2382g6, enumC2382g7, enumC2382g8};
        $VALUES = enumC2382gArr;
        $ENTRIES = C4609h0.e(enumC2382gArr);
    }

    public EnumC2382g() {
        throw null;
    }

    public static EnumC2382g valueOf(String str) {
        return (EnumC2382g) Enum.valueOf(EnumC2382g.class, str);
    }

    public static EnumC2382g[] values() {
        return (EnumC2382g[]) $VALUES.clone();
    }
}
