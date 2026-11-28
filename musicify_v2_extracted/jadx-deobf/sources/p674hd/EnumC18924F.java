package p674hd;

import com.apple.android.music.common.viewmodel.FamilyViewModel;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: hd.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC18924F {
    private static final /* synthetic */ EnumC18924F[] $VALUES;
    public static final EnumC18924F AS_EMPTY;
    public static final EnumC18924F DEFAULT;
    public static final EnumC18924F FAIL;
    public static final EnumC18924F SET;
    public static final EnumC18924F SKIP;

    static {
        EnumC18924F enumC18924F = new EnumC18924F("SET", 0);
        SET = enumC18924F;
        EnumC18924F enumC18924F2 = new EnumC18924F(FamilyViewModel.ICLOUD_VERIFICATIONTYPE_SKIP, 1);
        SKIP = enumC18924F2;
        EnumC18924F enumC18924F3 = new EnumC18924F("FAIL", 2);
        FAIL = enumC18924F3;
        EnumC18924F enumC18924F4 = new EnumC18924F("AS_EMPTY", 3);
        AS_EMPTY = enumC18924F4;
        EnumC18924F enumC18924F5 = new EnumC18924F("DEFAULT", 4);
        DEFAULT = enumC18924F5;
        $VALUES = new EnumC18924F[]{enumC18924F, enumC18924F2, enumC18924F3, enumC18924F4, enumC18924F5};
    }

    public EnumC18924F() {
        throw null;
    }

    public static EnumC18924F valueOf(String str) {
        return (EnumC18924F) Enum.valueOf(EnumC18924F.class, str);
    }

    public static EnumC18924F[] values() {
        return (EnumC18924F[]) $VALUES.clone();
    }
}
