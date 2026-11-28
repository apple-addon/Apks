package p446w0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: w0.s4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6495s4 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC6495s4[] $VALUES;
    public static final EnumC6495s4 THUMB;
    public static final EnumC6495s4 TRACK;

    static {
        EnumC6495s4 enumC6495s4 = new EnumC6495s4("THUMB", 0);
        THUMB = enumC6495s4;
        EnumC6495s4 enumC6495s5 = new EnumC6495s4("TRACK", 1);
        TRACK = enumC6495s5;
        EnumC6495s4[] enumC6495s4Arr = {enumC6495s4, enumC6495s5};
        $VALUES = enumC6495s4Arr;
        $ENTRIES = C4609h0.e(enumC6495s4Arr);
    }

    public EnumC6495s4() {
        throw null;
    }

    public static EnumC6495s4 valueOf(String str) {
        return (EnumC6495s4) Enum.valueOf(EnumC6495s4.class, str);
    }

    public static EnumC6495s4[] values() {
        return (EnumC6495s4[]) $VALUES.clone();
    }
}
