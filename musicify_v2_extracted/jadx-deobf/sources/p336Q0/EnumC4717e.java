package p336Q0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Q0.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4717e {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC4717e[] $VALUES;
    public static final EnumC4717e VIEW_APPEAR;
    public static final EnumC4717e VIEW_DISAPPEAR;

    static {
        EnumC4717e enumC4717e = new EnumC4717e("VIEW_APPEAR", 0);
        VIEW_APPEAR = enumC4717e;
        EnumC4717e enumC4717e2 = new EnumC4717e("VIEW_DISAPPEAR", 1);
        VIEW_DISAPPEAR = enumC4717e2;
        EnumC4717e[] enumC4717eArr = {enumC4717e, enumC4717e2};
        $VALUES = enumC4717eArr;
        $ENTRIES = C17167h0.m21477e(enumC4717eArr);
    }

    public EnumC4717e() {
        throw null;
    }

    public static EnumC4717e valueOf(String str) {
        return (EnumC4717e) Enum.valueOf(EnumC4717e.class, str);
    }

    public static EnumC4717e[] values() {
        return (EnumC4717e[]) $VALUES.clone();
    }
}
