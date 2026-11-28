package p389Sb;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Sb.O1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC5922O1 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC5922O1[] $VALUES;
    public static final EnumC5922O1 ExternalSurface;
    public static final EnumC5922O1 PlainTexture;

    static {
        EnumC5922O1 enumC5922O1 = new EnumC5922O1("ExternalSurface", 0);
        ExternalSurface = enumC5922O1;
        EnumC5922O1 enumC5922O2 = new EnumC5922O1("PlainTexture", 1);
        PlainTexture = enumC5922O2;
        EnumC5922O1[] enumC5922O1Arr = {enumC5922O1, enumC5922O2};
        $VALUES = enumC5922O1Arr;
        $ENTRIES = C17167h0.m21477e(enumC5922O1Arr);
    }

    public EnumC5922O1() {
        throw null;
    }

    public static EnumC5922O1 valueOf(String str) {
        return (EnumC5922O1) Enum.valueOf(EnumC5922O1.class, str);
    }

    public static EnumC5922O1[] values() {
        return (EnumC5922O1[]) $VALUES.clone();
    }
}
