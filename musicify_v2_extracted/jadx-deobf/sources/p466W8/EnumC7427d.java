package p466W8;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: W8.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC7427d {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC7427d[] $VALUES;
    public static final EnumC7427d Stacked;
    public static final EnumC7427d Swiping;

    static {
        EnumC7427d enumC7427d = new EnumC7427d("Swiping", 0);
        Swiping = enumC7427d;
        EnumC7427d enumC7427d2 = new EnumC7427d("Stacked", 1);
        Stacked = enumC7427d2;
        EnumC7427d[] enumC7427dArr = {enumC7427d, enumC7427d2};
        $VALUES = enumC7427dArr;
        $ENTRIES = C17167h0.m21477e(enumC7427dArr);
    }

    public EnumC7427d() {
        throw null;
    }

    public static EnumC7427d valueOf(String str) {
        return (EnumC7427d) Enum.valueOf(EnumC7427d.class, str);
    }

    public static EnumC7427d[] values() {
        return (EnumC7427d[]) $VALUES.clone();
    }
}
