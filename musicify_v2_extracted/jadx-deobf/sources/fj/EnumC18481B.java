package fj;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: fj.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC18481B {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC18481B[] $VALUES;
    public static final EnumC18481B DEBUG;
    public static final EnumC18481B NONE;
    public static final EnumC18481B PRETTY;

    static {
        EnumC18481B enumC18481B = new EnumC18481B("PRETTY", 0);
        PRETTY = enumC18481B;
        EnumC18481B enumC18481B2 = new EnumC18481B("DEBUG", 1);
        DEBUG = enumC18481B2;
        EnumC18481B enumC18481B3 = new EnumC18481B("NONE", 2);
        NONE = enumC18481B3;
        EnumC18481B[] enumC18481BArr = {enumC18481B, enumC18481B2, enumC18481B3};
        $VALUES = enumC18481BArr;
        $ENTRIES = C17167h0.m21477e(enumC18481BArr);
    }

    public EnumC18481B() {
        throw null;
    }

    public static EnumC18481B valueOf(String str) {
        return (EnumC18481B) Enum.valueOf(EnumC18481B.class, str);
    }

    public static EnumC18481B[] values() {
        return (EnumC18481B[]) $VALUES.clone();
    }
}
