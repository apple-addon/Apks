package p389Sb;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Sb.u3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC6154u3 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC6154u3[] $VALUES;
    public static final EnumC6154u3 Filled;
    public static final EnumC6154u3 OutlinedKey;
    public static final EnumC6154u3 OutlinedSecondary;

    static {
        EnumC6154u3 enumC6154u3 = new EnumC6154u3("Filled", 0);
        Filled = enumC6154u3;
        EnumC6154u3 enumC6154u4 = new EnumC6154u3("OutlinedKey", 1);
        OutlinedKey = enumC6154u4;
        EnumC6154u3 enumC6154u5 = new EnumC6154u3("OutlinedSecondary", 2);
        OutlinedSecondary = enumC6154u5;
        EnumC6154u3[] enumC6154u3Arr = {enumC6154u3, enumC6154u4, enumC6154u5};
        $VALUES = enumC6154u3Arr;
        $ENTRIES = C17167h0.m21477e(enumC6154u3Arr);
    }

    public EnumC6154u3() {
        throw null;
    }

    public static EnumC6154u3 valueOf(String str) {
        return (EnumC6154u3) Enum.valueOf(EnumC6154u3.class, str);
    }

    public static EnumC6154u3[] values() {
        return (EnumC6154u3[]) $VALUES.clone();
    }
}
