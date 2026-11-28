package p769n0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: n0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC20716c {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC20716c[] $VALUES;
    public static final EnumC20716c ClearHistory;
    public static final EnumC20716c MergeIfPossible;
    public static final EnumC20716c NeverMerge;

    static {
        EnumC20716c enumC20716c = new EnumC20716c("MergeIfPossible", 0);
        MergeIfPossible = enumC20716c;
        EnumC20716c enumC20716c2 = new EnumC20716c("ClearHistory", 1);
        ClearHistory = enumC20716c2;
        EnumC20716c enumC20716c3 = new EnumC20716c("NeverMerge", 2);
        NeverMerge = enumC20716c3;
        EnumC20716c[] enumC20716cArr = {enumC20716c, enumC20716c2, enumC20716c3};
        $VALUES = enumC20716cArr;
        $ENTRIES = C17167h0.m21477e(enumC20716cArr);
    }

    public EnumC20716c() {
        throw null;
    }

    public static EnumC20716c valueOf(String str) {
        return (EnumC20716c) Enum.valueOf(EnumC20716c.class, str);
    }

    public static EnumC20716c[] values() {
        return (EnumC20716c[]) $VALUES.clone();
    }
}
