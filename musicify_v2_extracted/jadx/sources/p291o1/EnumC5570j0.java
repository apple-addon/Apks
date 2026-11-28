package p291o1;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: o1.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5570j0 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC5570j0[] $VALUES;
    public static final EnumC5570j0 Height;
    public static final EnumC5570j0 Width;

    static {
        EnumC5570j0 enumC5570j0 = new EnumC5570j0("Width", 0);
        Width = enumC5570j0;
        EnumC5570j0 enumC5570j1 = new EnumC5570j0("Height", 1);
        Height = enumC5570j1;
        EnumC5570j0[] enumC5570j0Arr = {enumC5570j0, enumC5570j1};
        $VALUES = enumC5570j0Arr;
        $ENTRIES = C4609h0.e(enumC5570j0Arr);
    }

    public EnumC5570j0() {
        throw null;
    }

    public static EnumC5570j0 valueOf(String str) {
        return (EnumC5570j0) Enum.valueOf(EnumC5570j0.class, str);
    }

    public static EnumC5570j0[] values() {
        return (EnumC5570j0[]) $VALUES.clone();
    }
}
