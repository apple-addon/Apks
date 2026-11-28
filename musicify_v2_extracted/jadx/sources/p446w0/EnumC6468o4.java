package p446w0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: w0.o4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6468o4 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC6468o4[] $VALUES;
    public static final EnumC6468o4 Expanded;
    public static final EnumC6468o4 Hidden;
    public static final EnumC6468o4 PartiallyExpanded;

    static {
        EnumC6468o4 enumC6468o4 = new EnumC6468o4("Hidden", 0);
        Hidden = enumC6468o4;
        EnumC6468o4 enumC6468o5 = new EnumC6468o4("Expanded", 1);
        Expanded = enumC6468o5;
        EnumC6468o4 enumC6468o6 = new EnumC6468o4("PartiallyExpanded", 2);
        PartiallyExpanded = enumC6468o6;
        EnumC6468o4[] enumC6468o4Arr = {enumC6468o4, enumC6468o5, enumC6468o6};
        $VALUES = enumC6468o4Arr;
        $ENTRIES = C4609h0.e(enumC6468o4Arr);
    }

    public EnumC6468o4() {
        throw null;
    }

    public static EnumC6468o4 valueOf(String str) {
        return (EnumC6468o4) Enum.valueOf(EnumC6468o4.class, str);
    }

    public static EnumC6468o4[] values() {
        return (EnumC6468o4[]) $VALUES.clone();
    }
}
