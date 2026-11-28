package p466x0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: x0.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6727c0 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC6727c0[] $VALUES;
    public static final EnumC6727c0 Focused;
    public static final EnumC6727c0 UnfocusedEmpty;
    public static final EnumC6727c0 UnfocusedNotEmpty;

    static {
        EnumC6727c0 enumC6727c0 = new EnumC6727c0("Focused", 0);
        Focused = enumC6727c0;
        EnumC6727c0 enumC6727c1 = new EnumC6727c0("UnfocusedEmpty", 1);
        UnfocusedEmpty = enumC6727c1;
        EnumC6727c0 enumC6727c2 = new EnumC6727c0("UnfocusedNotEmpty", 2);
        UnfocusedNotEmpty = enumC6727c2;
        EnumC6727c0[] enumC6727c0Arr = {enumC6727c0, enumC6727c1, enumC6727c2};
        $VALUES = enumC6727c0Arr;
        $ENTRIES = C4609h0.e(enumC6727c0Arr);
    }

    public EnumC6727c0() {
        throw null;
    }

    public static EnumC6727c0 valueOf(String str) {
        return (EnumC6727c0) Enum.valueOf(EnumC6727c0.class, str);
    }

    public static EnumC6727c0[] values() {
        return (EnumC6727c0[]) $VALUES.clone();
    }
}
