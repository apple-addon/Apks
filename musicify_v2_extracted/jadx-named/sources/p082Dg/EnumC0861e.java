package p082Dg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Dg.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC0861e {
    private static final /* synthetic */ EnumC0861e[] $VALUES;
    public static final EnumC0861e IGNORE_CACHE_EXPIRATION;
    public static final EnumC0861e SKIP_CACHE_LOOKUP;
    public static final EnumC0861e USE_CACHE;

    static {
        EnumC0861e enumC0861e = new EnumC0861e("USE_CACHE", 0);
        USE_CACHE = enumC0861e;
        EnumC0861e enumC0861e2 = new EnumC0861e("SKIP_CACHE_LOOKUP", 1);
        SKIP_CACHE_LOOKUP = enumC0861e2;
        EnumC0861e enumC0861e3 = new EnumC0861e("IGNORE_CACHE_EXPIRATION", 2);
        IGNORE_CACHE_EXPIRATION = enumC0861e3;
        $VALUES = new EnumC0861e[]{enumC0861e, enumC0861e2, enumC0861e3};
    }

    public EnumC0861e() {
        throw null;
    }

    public static EnumC0861e valueOf(String str) {
        return (EnumC0861e) Enum.valueOf(EnumC0861e.class, str);
    }

    public static EnumC0861e[] values() {
        return (EnumC0861e[]) $VALUES.clone();
    }
}
