package p660gk;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: gk.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC18807b {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC18807b[] $VALUES;
    public static final EnumC18807b ARRAY_WRAPPED;
    public static final EnumC18807b AUTO_DETECT;
    public static final EnumC18807b WHITESPACE_SEPARATED;

    static {
        EnumC18807b enumC18807b = new EnumC18807b("WHITESPACE_SEPARATED", 0);
        WHITESPACE_SEPARATED = enumC18807b;
        EnumC18807b enumC18807b2 = new EnumC18807b("ARRAY_WRAPPED", 1);
        ARRAY_WRAPPED = enumC18807b2;
        EnumC18807b enumC18807b3 = new EnumC18807b("AUTO_DETECT", 2);
        AUTO_DETECT = enumC18807b3;
        EnumC18807b[] enumC18807bArr = {enumC18807b, enumC18807b2, enumC18807b3};
        $VALUES = enumC18807bArr;
        $ENTRIES = C17167h0.m21477e(enumC18807bArr);
    }

    public EnumC18807b() {
        throw null;
    }

    public static EnumC18807b valueOf(String str) {
        return (EnumC18807b) Enum.valueOf(EnumC18807b.class, str);
    }

    public static EnumC18807b[] values() {
        return (EnumC18807b[]) $VALUES.clone();
    }
}
