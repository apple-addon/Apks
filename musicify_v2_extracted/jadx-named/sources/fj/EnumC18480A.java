package fj;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: fj.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC18480A {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC18480A[] $VALUES;
    public static final EnumC18480A ALL;
    public static final EnumC18480A NONE;
    public static final EnumC18480A ONLY_NON_SYNTHESIZED;

    static {
        EnumC18480A enumC18480A = new EnumC18480A("ALL", 0);
        ALL = enumC18480A;
        EnumC18480A enumC18480A2 = new EnumC18480A("ONLY_NON_SYNTHESIZED", 1);
        ONLY_NON_SYNTHESIZED = enumC18480A2;
        EnumC18480A enumC18480A3 = new EnumC18480A("NONE", 2);
        NONE = enumC18480A3;
        EnumC18480A[] enumC18480AArr = {enumC18480A, enumC18480A2, enumC18480A3};
        $VALUES = enumC18480AArr;
        $ENTRIES = C17167h0.m21477e(enumC18480AArr);
    }

    public EnumC18480A() {
        throw null;
    }

    public static EnumC18480A valueOf(String str) {
        return (EnumC18480A) Enum.valueOf(EnumC18480A.class, str);
    }

    public static EnumC18480A[] values() {
        return (EnumC18480A[]) $VALUES.clone();
    }
}
