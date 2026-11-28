package p920w0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: w0.s4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC24191s4 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC24191s4[] $VALUES;
    public static final EnumC24191s4 THUMB;
    public static final EnumC24191s4 TRACK;

    static {
        EnumC24191s4 enumC24191s4 = new EnumC24191s4("THUMB", 0);
        THUMB = enumC24191s4;
        EnumC24191s4 enumC24191s5 = new EnumC24191s4("TRACK", 1);
        TRACK = enumC24191s5;
        EnumC24191s4[] enumC24191s4Arr = {enumC24191s4, enumC24191s5};
        $VALUES = enumC24191s4Arr;
        $ENTRIES = C17167h0.m21477e(enumC24191s4Arr);
    }

    public EnumC24191s4() {
        throw null;
    }

    public static EnumC24191s4 valueOf(String str) {
        return (EnumC24191s4) Enum.valueOf(EnumC24191s4.class, str);
    }

    public static EnumC24191s4[] values() {
        return (EnumC24191s4[]) $VALUES.clone();
    }
}
