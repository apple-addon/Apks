package p117F8;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: F8.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC1351h {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC1351h[] $VALUES;
    public static final EnumC1351h CANCEL_BATCH;
    public static final EnumC1351h FREE_SPACE_CONSTRAINT_ERROR;
    public static final EnumC1351h IGNORE;
    public static final EnumC1351h NETWORK_CONSTRAINT_ERROR;
    public static final EnumC1351h RETRY_DIFFERENT_FLAVOR;
    public static final EnumC1351h RETRY_ITEM;
    public static final EnumC1351h STORE_ERROR;

    static {
        EnumC1351h enumC1351h = new EnumC1351h("IGNORE", 0);
        IGNORE = enumC1351h;
        EnumC1351h enumC1351h2 = new EnumC1351h("RETRY_ITEM", 1);
        RETRY_ITEM = enumC1351h2;
        EnumC1351h enumC1351h3 = new EnumC1351h("STORE_ERROR", 2);
        STORE_ERROR = enumC1351h3;
        EnumC1351h enumC1351h4 = new EnumC1351h("NETWORK_CONSTRAINT_ERROR", 3);
        NETWORK_CONSTRAINT_ERROR = enumC1351h4;
        EnumC1351h enumC1351h5 = new EnumC1351h("FREE_SPACE_CONSTRAINT_ERROR", 4);
        FREE_SPACE_CONSTRAINT_ERROR = enumC1351h5;
        EnumC1351h enumC1351h6 = new EnumC1351h("RETRY_DIFFERENT_FLAVOR", 5);
        RETRY_DIFFERENT_FLAVOR = enumC1351h6;
        EnumC1351h enumC1351h7 = new EnumC1351h("CANCEL_BATCH", 6);
        CANCEL_BATCH = enumC1351h7;
        EnumC1351h[] enumC1351hArr = {enumC1351h, enumC1351h2, enumC1351h3, enumC1351h4, enumC1351h5, enumC1351h6, enumC1351h7};
        $VALUES = enumC1351hArr;
        $ENTRIES = C17167h0.m21477e(enumC1351hArr);
    }

    public EnumC1351h() {
        throw null;
    }

    public static EnumC1351h valueOf(String str) {
        return (EnumC1351h) Enum.valueOf(EnumC1351h.class, str);
    }

    public static EnumC1351h[] values() {
        return (EnumC1351h[]) $VALUES.clone();
    }
}
