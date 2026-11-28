package p408Ta;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ta.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC6409g {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC6409g[] $VALUES;
    public static final EnumC6409g CANCEL;
    public static final EnumC6409g ENTRY;
    public static final EnumC6409g EXIT;
    public static final EnumC6409g INPUT;
    public static final EnumC6409g NONE;
    public static final EnumC6409g PRE_INPUT;
    public static final EnumC6409g REFINEMENT;
    public static final EnumC6409g WAIT;

    static {
        EnumC6409g enumC6409g = new EnumC6409g("NONE", 0);
        NONE = enumC6409g;
        EnumC6409g enumC6409g2 = new EnumC6409g("PRE_INPUT", 1);
        PRE_INPUT = enumC6409g2;
        EnumC6409g enumC6409g3 = new EnumC6409g("INPUT", 2);
        INPUT = enumC6409g3;
        EnumC6409g enumC6409g4 = new EnumC6409g("ENTRY", 3);
        ENTRY = enumC6409g4;
        EnumC6409g enumC6409g5 = new EnumC6409g("WAIT", 4);
        WAIT = enumC6409g5;
        EnumC6409g enumC6409g6 = new EnumC6409g("EXIT", 5);
        EXIT = enumC6409g6;
        EnumC6409g enumC6409g7 = new EnumC6409g("CANCEL", 6);
        CANCEL = enumC6409g7;
        EnumC6409g enumC6409g8 = new EnumC6409g("REFINEMENT", 7);
        REFINEMENT = enumC6409g8;
        EnumC6409g[] enumC6409gArr = {enumC6409g, enumC6409g2, enumC6409g3, enumC6409g4, enumC6409g5, enumC6409g6, enumC6409g7, enumC6409g8};
        $VALUES = enumC6409gArr;
        $ENTRIES = C17167h0.m21477e(enumC6409gArr);
    }

    public EnumC6409g() {
        throw null;
    }

    public static EnumC6409g valueOf(String str) {
        return (EnumC6409g) Enum.valueOf(EnumC6409g.class, str);
    }

    public static EnumC6409g[] values() {
        return (EnumC6409g[]) $VALUES.clone();
    }
}
