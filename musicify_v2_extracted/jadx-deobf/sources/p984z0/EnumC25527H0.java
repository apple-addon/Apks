package p984z0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: z0.H0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC25527H0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC25527H0[] $VALUES;
    public static final EnumC25527H0 Applied;
    public static final EnumC25527H0 ApplyPending;
    public static final EnumC25527H0 Cancelled;
    public static final EnumC25527H0 InitialPending;
    public static final EnumC25527H0 Invalid;
    public static final EnumC25527H0 RecomposePending;
    public static final EnumC25527H0 Recomposing;

    static {
        EnumC25527H0 enumC25527H0 = new EnumC25527H0("Invalid", 0);
        Invalid = enumC25527H0;
        EnumC25527H0 enumC25527H1 = new EnumC25527H0("Cancelled", 1);
        Cancelled = enumC25527H1;
        EnumC25527H0 enumC25527H2 = new EnumC25527H0("InitialPending", 2);
        InitialPending = enumC25527H2;
        EnumC25527H0 enumC25527H3 = new EnumC25527H0("RecomposePending", 3);
        RecomposePending = enumC25527H3;
        EnumC25527H0 enumC25527H4 = new EnumC25527H0("Recomposing", 4);
        Recomposing = enumC25527H4;
        EnumC25527H0 enumC25527H5 = new EnumC25527H0("ApplyPending", 5);
        ApplyPending = enumC25527H5;
        EnumC25527H0 enumC25527H6 = new EnumC25527H0("Applied", 6);
        Applied = enumC25527H6;
        EnumC25527H0[] enumC25527H0Arr = {enumC25527H0, enumC25527H1, enumC25527H2, enumC25527H3, enumC25527H4, enumC25527H5, enumC25527H6};
        $VALUES = enumC25527H0Arr;
        $ENTRIES = C17167h0.m21477e(enumC25527H0Arr);
    }

    public EnumC25527H0() {
        throw null;
    }

    public static EnumC25527H0 valueOf(String str) {
        return (EnumC25527H0) Enum.valueOf(EnumC25527H0.class, str);
    }

    public static EnumC25527H0[] values() {
        return (EnumC25527H0[]) $VALUES.clone();
    }
}
