package p960xj;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: xj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC25191b {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC25191b[] $VALUES;
    public static final EnumC25191b FOR_INCORPORATION;
    public static final EnumC25191b FOR_SUBTYPING;
    public static final EnumC25191b FROM_EXPRESSION;

    static {
        EnumC25191b enumC25191b = new EnumC25191b("FOR_SUBTYPING", 0);
        FOR_SUBTYPING = enumC25191b;
        EnumC25191b enumC25191b2 = new EnumC25191b("FOR_INCORPORATION", 1);
        FOR_INCORPORATION = enumC25191b2;
        EnumC25191b enumC25191b3 = new EnumC25191b("FROM_EXPRESSION", 2);
        FROM_EXPRESSION = enumC25191b3;
        EnumC25191b[] enumC25191bArr = {enumC25191b, enumC25191b2, enumC25191b3};
        $VALUES = enumC25191bArr;
        $ENTRIES = C17167h0.m21477e(enumC25191bArr);
    }

    public EnumC25191b() {
        throw null;
    }

    public static EnumC25191b valueOf(String str) {
        return (EnumC25191b) Enum.valueOf(EnumC25191b.class, str);
    }

    public static EnumC25191b[] values() {
        return (EnumC25191b[]) $VALUES.clone();
    }
}
