package p377S;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: S.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5639w0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC5639w0[] $VALUES;
    public static final EnumC5639w0 Horizontal;
    public static final EnumC5639w0 Vertical;

    static {
        EnumC5639w0 enumC5639w0 = new EnumC5639w0("Horizontal", 0);
        Horizontal = enumC5639w0;
        EnumC5639w0 enumC5639w1 = new EnumC5639w0("Vertical", 1);
        Vertical = enumC5639w1;
        EnumC5639w0[] enumC5639w0Arr = {enumC5639w0, enumC5639w1};
        $VALUES = enumC5639w0Arr;
        $ENTRIES = C17167h0.m21477e(enumC5639w0Arr);
    }

    public EnumC5639w0() {
        throw null;
    }

    public static EnumC5639w0 valueOf(String str) {
        return (EnumC5639w0) Enum.valueOf(EnumC5639w0.class, str);
    }

    public static EnumC5639w0[] values() {
        return (EnumC5639w0[]) $VALUES.clone();
    }
}
