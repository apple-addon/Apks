package p808p1;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: p1.f1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC21445f1 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC21445f1[] $VALUES;
    public static final EnumC21445f1 Hidden;
    public static final EnumC21445f1 Shown;

    static {
        EnumC21445f1 enumC21445f1 = new EnumC21445f1("Shown", 0);
        Shown = enumC21445f1;
        EnumC21445f1 enumC21445f2 = new EnumC21445f1("Hidden", 1);
        Hidden = enumC21445f2;
        EnumC21445f1[] enumC21445f1Arr = {enumC21445f1, enumC21445f2};
        $VALUES = enumC21445f1Arr;
        $ENTRIES = C17167h0.m21477e(enumC21445f1Arr);
    }

    public EnumC21445f1() {
        throw null;
    }

    public static EnumC21445f1 valueOf(String str) {
        return (EnumC21445f1) Enum.valueOf(EnumC21445f1.class, str);
    }

    public static EnumC21445f1[] values() {
        return (EnumC21445f1[]) $VALUES.clone();
    }
}
