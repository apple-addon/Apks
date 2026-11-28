package p064Ck;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ck.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC0717t0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC0717t0[] $VALUES;
    public static final EnumC0717t0 INSERT;
    public static final EnumC0717t0 SWAP;

    static {
        EnumC0717t0 enumC0717t0 = new EnumC0717t0("SWAP", 0);
        SWAP = enumC0717t0;
        EnumC0717t0 enumC0717t1 = new EnumC0717t0("INSERT", 1);
        INSERT = enumC0717t1;
        EnumC0717t0[] enumC0717t0Arr = {enumC0717t0, enumC0717t1};
        $VALUES = enumC0717t0Arr;
        $ENTRIES = C17167h0.m21477e(enumC0717t0Arr);
    }

    public EnumC0717t0() {
        throw null;
    }

    public static EnumC0717t0 valueOf(String str) {
        return (EnumC0717t0) Enum.valueOf(EnumC0717t0.class, str);
    }

    public static EnumC0717t0[] values() {
        return (EnumC0717t0[]) $VALUES.clone();
    }
}
