package p183Ic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ic.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2356a {
    private static final /* synthetic */ EnumC2356a[] $VALUES;
    public static final EnumC2356a DATA_DISK_CACHE;
    public static final EnumC2356a LOCAL;
    public static final EnumC2356a MEMORY_CACHE;
    public static final EnumC2356a REMOTE;
    public static final EnumC2356a RESOURCE_DISK_CACHE;

    static {
        EnumC2356a enumC2356a = new EnumC2356a("LOCAL", 0);
        LOCAL = enumC2356a;
        EnumC2356a enumC2356a2 = new EnumC2356a("REMOTE", 1);
        REMOTE = enumC2356a2;
        EnumC2356a enumC2356a3 = new EnumC2356a("DATA_DISK_CACHE", 2);
        DATA_DISK_CACHE = enumC2356a3;
        EnumC2356a enumC2356a4 = new EnumC2356a("RESOURCE_DISK_CACHE", 3);
        RESOURCE_DISK_CACHE = enumC2356a4;
        EnumC2356a enumC2356a5 = new EnumC2356a("MEMORY_CACHE", 4);
        MEMORY_CACHE = enumC2356a5;
        $VALUES = new EnumC2356a[]{enumC2356a, enumC2356a2, enumC2356a3, enumC2356a4, enumC2356a5};
    }

    public EnumC2356a() {
        throw null;
    }

    public static EnumC2356a valueOf(String str) {
        return (EnumC2356a) Enum.valueOf(EnumC2356a.class, str);
    }

    public static EnumC2356a[] values() {
        return (EnumC2356a[]) $VALUES.clone();
    }
}
