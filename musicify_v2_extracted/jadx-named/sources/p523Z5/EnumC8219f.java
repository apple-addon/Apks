package p523Z5;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Z5.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8219f {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC8219f[] $VALUES;
    public static final EnumC8219f DISK;
    public static final EnumC8219f MEMORY;
    public static final EnumC8219f MEMORY_CACHE;
    public static final EnumC8219f NETWORK;

    static {
        EnumC8219f enumC8219f = new EnumC8219f("MEMORY_CACHE", 0);
        MEMORY_CACHE = enumC8219f;
        EnumC8219f enumC8219f2 = new EnumC8219f("MEMORY", 1);
        MEMORY = enumC8219f2;
        EnumC8219f enumC8219f3 = new EnumC8219f("DISK", 2);
        DISK = enumC8219f3;
        EnumC8219f enumC8219f4 = new EnumC8219f("NETWORK", 3);
        NETWORK = enumC8219f4;
        EnumC8219f[] enumC8219fArr = {enumC8219f, enumC8219f2, enumC8219f3, enumC8219f4};
        $VALUES = enumC8219fArr;
        $ENTRIES = C17167h0.m21477e(enumC8219fArr);
    }

    public EnumC8219f() {
        throw null;
    }

    public static EnumC8219f valueOf(String str) {
        return (EnumC8219f) Enum.valueOf(EnumC8219f.class, str);
    }

    public static EnumC8219f[] values() {
        return (EnumC8219f[]) $VALUES.clone();
    }
}
