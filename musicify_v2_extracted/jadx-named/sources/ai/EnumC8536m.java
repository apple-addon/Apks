package ai;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ai.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC8536m {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC8536m[] $VALUES;
    public static final EnumC8536m NONE;
    public static final EnumC8536m PUBLICATION;
    public static final EnumC8536m SYNCHRONIZED;

    static {
        EnumC8536m enumC8536m = new EnumC8536m("SYNCHRONIZED", 0);
        SYNCHRONIZED = enumC8536m;
        EnumC8536m enumC8536m2 = new EnumC8536m("PUBLICATION", 1);
        PUBLICATION = enumC8536m2;
        EnumC8536m enumC8536m3 = new EnumC8536m("NONE", 2);
        NONE = enumC8536m3;
        EnumC8536m[] enumC8536mArr = {enumC8536m, enumC8536m2, enumC8536m3};
        $VALUES = enumC8536mArr;
        $ENTRIES = C17167h0.m21477e(enumC8536mArr);
    }

    public EnumC8536m() {
        throw null;
    }

    public static EnumC8536m valueOf(String str) {
        return (EnumC8536m) Enum.valueOf(EnumC8536m.class, str);
    }

    public static EnumC8536m[] values() {
        return (EnumC8536m[]) $VALUES.clone();
    }
}
