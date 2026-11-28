package p660gk;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: gk.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC18806a {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC18806a[] $VALUES;
    public static final EnumC18806a ALL_JSON_OBJECTS;
    public static final EnumC18806a NONE;
    public static final EnumC18806a POLYMORPHIC;

    static {
        EnumC18806a enumC18806a = new EnumC18806a("NONE", 0);
        NONE = enumC18806a;
        EnumC18806a enumC18806a2 = new EnumC18806a("ALL_JSON_OBJECTS", 1);
        ALL_JSON_OBJECTS = enumC18806a2;
        EnumC18806a enumC18806a3 = new EnumC18806a("POLYMORPHIC", 2);
        POLYMORPHIC = enumC18806a3;
        EnumC18806a[] enumC18806aArr = {enumC18806a, enumC18806a2, enumC18806a3};
        $VALUES = enumC18806aArr;
        $ENTRIES = C17167h0.m21477e(enumC18806aArr);
    }

    public EnumC18806a() {
        throw null;
    }

    public static EnumC18806a valueOf(String str) {
        return (EnumC18806a) Enum.valueOf(EnumC18806a.class, str);
    }

    public static EnumC18806a[] values() {
        return (EnumC18806a[]) $VALUES.clone();
    }
}
