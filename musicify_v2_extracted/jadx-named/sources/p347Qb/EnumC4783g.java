package p347Qb;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Qb.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC4783g {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC4783g[] $VALUES;
    public static final EnumC4783g CANCELLED;
    public static final EnumC4783g FAILED;
    public static final EnumC4783g SUCCESS;

    static {
        EnumC4783g enumC4783g = new EnumC4783g("SUCCESS", 0);
        SUCCESS = enumC4783g;
        EnumC4783g enumC4783g2 = new EnumC4783g("FAILED", 1);
        FAILED = enumC4783g2;
        EnumC4783g enumC4783g3 = new EnumC4783g("CANCELLED", 2);
        CANCELLED = enumC4783g3;
        EnumC4783g[] enumC4783gArr = {enumC4783g, enumC4783g2, enumC4783g3};
        $VALUES = enumC4783gArr;
        $ENTRIES = C17167h0.m21477e(enumC4783gArr);
    }

    public EnumC4783g() {
        throw null;
    }

    public static EnumC4783g valueOf(String str) {
        return (EnumC4783g) Enum.valueOf(EnumC4783g.class, str);
    }

    public static EnumC4783g[] values() {
        return (EnumC4783g[]) $VALUES.clone();
    }
}
