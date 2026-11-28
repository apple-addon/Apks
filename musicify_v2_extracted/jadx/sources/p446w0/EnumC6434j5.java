package p446w0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: w0.j5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6434j5 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC6434j5[] $VALUES;
    public static final EnumC6434j5 ActionPerformed;
    public static final EnumC6434j5 Dismissed;

    static {
        EnumC6434j5 enumC6434j5 = new EnumC6434j5("Dismissed", 0);
        Dismissed = enumC6434j5;
        EnumC6434j5 enumC6434j6 = new EnumC6434j5("ActionPerformed", 1);
        ActionPerformed = enumC6434j6;
        EnumC6434j5[] enumC6434j5Arr = {enumC6434j5, enumC6434j6};
        $VALUES = enumC6434j5Arr;
        $ENTRIES = C4609h0.e(enumC6434j5Arr);
    }

    public EnumC6434j5() {
        throw null;
    }

    public static EnumC6434j5 valueOf(String str) {
        return (EnumC6434j5) Enum.valueOf(EnumC6434j5.class, str);
    }

    public static EnumC6434j5[] values() {
        return (EnumC6434j5[]) $VALUES.clone();
    }
}
