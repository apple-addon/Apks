package p164hd;

import com.apple.android.music.common.viewmodel.FamilyViewModel;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {
    private static final /* synthetic */ F[] $VALUES;
    public static final F AS_EMPTY;
    public static final F DEFAULT;
    public static final F FAIL;
    public static final F SET;
    public static final F SKIP;

    static {
        F f10 = new F("SET", 0);
        SET = f10;
        F f11 = new F(FamilyViewModel.ICLOUD_VERIFICATIONTYPE_SKIP, 1);
        SKIP = f11;
        F f12 = new F("FAIL", 2);
        FAIL = f12;
        F f13 = new F("AS_EMPTY", 3);
        AS_EMPTY = f13;
        F f14 = new F("DEFAULT", 4);
        DEFAULT = f14;
        $VALUES = new F[]{f10, f11, f12, f13, f14};
    }

    public F() {
        throw null;
    }

    public static F valueOf(String str) {
        return (F) Enum.valueOf(F.class, str);
    }

    public static F[] values() {
        return (F[]) $VALUES.clone();
    }
}
