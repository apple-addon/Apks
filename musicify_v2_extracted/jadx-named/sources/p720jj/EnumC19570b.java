package p720jj;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: jj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC19570b {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC19570b[] $VALUES;
    public static final EnumC19570b ERROR;
    public static final EnumC19570b HIDDEN;
    public static final EnumC19570b WARNING;

    static {
        EnumC19570b enumC19570b = new EnumC19570b("WARNING", 0);
        WARNING = enumC19570b;
        EnumC19570b enumC19570b2 = new EnumC19570b("ERROR", 1);
        ERROR = enumC19570b2;
        EnumC19570b enumC19570b3 = new EnumC19570b("HIDDEN", 2);
        HIDDEN = enumC19570b3;
        EnumC19570b[] enumC19570bArr = {enumC19570b, enumC19570b2, enumC19570b3};
        $VALUES = enumC19570bArr;
        $ENTRIES = C17167h0.m21477e(enumC19570bArr);
    }

    public EnumC19570b() {
        throw null;
    }

    public static EnumC19570b valueOf(String str) {
        return (EnumC19570b) Enum.valueOf(EnumC19570b.class, str);
    }

    public static EnumC19570b[] values() {
        return (EnumC19570b[]) $VALUES.clone();
    }
}
