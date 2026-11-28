package p106Ei;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ei.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC1106B {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC1106B[] $VALUES;
    public static final EnumC1106B ABSTRACT;
    public static final a Companion;
    public static final EnumC1106B FINAL;
    public static final EnumC1106B OPEN;
    public static final EnumC1106B SEALED;

    /* JADX INFO: renamed from: Ei.B$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        EnumC1106B enumC1106B = new EnumC1106B("FINAL", 0);
        FINAL = enumC1106B;
        EnumC1106B enumC1106B2 = new EnumC1106B("SEALED", 1);
        SEALED = enumC1106B2;
        EnumC1106B enumC1106B3 = new EnumC1106B("OPEN", 2);
        OPEN = enumC1106B3;
        EnumC1106B enumC1106B4 = new EnumC1106B("ABSTRACT", 3);
        ABSTRACT = enumC1106B4;
        EnumC1106B[] enumC1106BArr = {enumC1106B, enumC1106B2, enumC1106B3, enumC1106B4};
        $VALUES = enumC1106BArr;
        $ENTRIES = C17167h0.m21477e(enumC1106BArr);
        Companion = new a();
    }

    public EnumC1106B() {
        throw null;
    }

    public static EnumC1106B valueOf(String str) {
        return (EnumC1106B) Enum.valueOf(EnumC1106B.class, str);
    }

    public static EnumC1106B[] values() {
        return (EnumC1106B[]) $VALUES.clone();
    }
}
