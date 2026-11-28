package p822q0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: q0.F0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC21740F0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC21740F0[] $VALUES;
    public static final EnumC21740F0 Indefinite;
    public static final EnumC21740F0 Long;
    public static final EnumC21740F0 Short;

    static {
        EnumC21740F0 enumC21740F0 = new EnumC21740F0("Short", 0);
        Short = enumC21740F0;
        EnumC21740F0 enumC21740F1 = new EnumC21740F0("Long", 1);
        Long = enumC21740F1;
        EnumC21740F0 enumC21740F2 = new EnumC21740F0("Indefinite", 2);
        Indefinite = enumC21740F2;
        EnumC21740F0[] enumC21740F0Arr = {enumC21740F0, enumC21740F1, enumC21740F2};
        $VALUES = enumC21740F0Arr;
        $ENTRIES = C17167h0.m21477e(enumC21740F0Arr);
    }

    public EnumC21740F0() {
        throw null;
    }

    public static EnumC21740F0 valueOf(String str) {
        return (EnumC21740F0) Enum.valueOf(EnumC21740F0.class, str);
    }

    public static EnumC21740F0[] values() {
        return (EnumC21740F0[]) $VALUES.clone();
    }
}
