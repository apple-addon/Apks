package p786o1;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: o1.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC21007j0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC21007j0[] $VALUES;
    public static final EnumC21007j0 Height;
    public static final EnumC21007j0 Width;

    static {
        EnumC21007j0 enumC21007j0 = new EnumC21007j0("Width", 0);
        Width = enumC21007j0;
        EnumC21007j0 enumC21007j1 = new EnumC21007j0("Height", 1);
        Height = enumC21007j1;
        EnumC21007j0[] enumC21007j0Arr = {enumC21007j0, enumC21007j1};
        $VALUES = enumC21007j0Arr;
        $ENTRIES = C17167h0.m21477e(enumC21007j0Arr);
    }

    public EnumC21007j0() {
        throw null;
    }

    public static EnumC21007j0 valueOf(String str) {
        return (EnumC21007j0) Enum.valueOf(EnumC21007j0.class, str);
    }

    public static EnumC21007j0[] values() {
        return (EnumC21007j0[]) $VALUES.clone();
    }
}
