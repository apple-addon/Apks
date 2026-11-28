package p408Ta;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ta.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC6405e {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC6405e[] $VALUES;
    public static final EnumC6405e GENERATION;
    public static final EnumC6405e IDLE;
    public static final EnumC6405e PRE_INPUT_INPUT;
    public static final EnumC6405e TRACK;

    static {
        EnumC6405e enumC6405e = new EnumC6405e("GENERATION", 0);
        GENERATION = enumC6405e;
        EnumC6405e enumC6405e2 = new EnumC6405e("PRE_INPUT_INPUT", 1);
        PRE_INPUT_INPUT = enumC6405e2;
        EnumC6405e enumC6405e3 = new EnumC6405e("IDLE", 2);
        IDLE = enumC6405e3;
        EnumC6405e enumC6405e4 = new EnumC6405e("TRACK", 3);
        TRACK = enumC6405e4;
        EnumC6405e[] enumC6405eArr = {enumC6405e, enumC6405e2, enumC6405e3, enumC6405e4};
        $VALUES = enumC6405eArr;
        $ENTRIES = C17167h0.m21477e(enumC6405eArr);
    }

    public EnumC6405e() {
        throw null;
    }

    public static EnumC6405e valueOf(String str) {
        return (EnumC6405e) Enum.valueOf(EnumC6405e.class, str);
    }

    public static EnumC6405e[] values() {
        return (EnumC6405e[]) $VALUES.clone();
    }
}
