package p807p0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: p0.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC21348n {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC21348n[] $VALUES;
    public static final EnumC21348n COLLAPSED;
    public static final EnumC21348n CROSSED;
    public static final EnumC21348n NOT_CROSSED;

    static {
        EnumC21348n enumC21348n = new EnumC21348n("CROSSED", 0);
        CROSSED = enumC21348n;
        EnumC21348n enumC21348n2 = new EnumC21348n("NOT_CROSSED", 1);
        NOT_CROSSED = enumC21348n2;
        EnumC21348n enumC21348n3 = new EnumC21348n("COLLAPSED", 2);
        COLLAPSED = enumC21348n3;
        EnumC21348n[] enumC21348nArr = {enumC21348n, enumC21348n2, enumC21348n3};
        $VALUES = enumC21348nArr;
        $ENTRIES = C17167h0.m21477e(enumC21348nArr);
    }

    public EnumC21348n() {
        throw null;
    }

    public static EnumC21348n valueOf(String str) {
        return (EnumC21348n) Enum.valueOf(EnumC21348n.class, str);
    }

    public static EnumC21348n[] values() {
        return (EnumC21348n[]) $VALUES.clone();
    }
}
