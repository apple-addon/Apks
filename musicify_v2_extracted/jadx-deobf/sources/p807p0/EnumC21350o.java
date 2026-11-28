package p807p0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: p0.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC21350o {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC21350o[] $VALUES;
    public static final EnumC21350o Cancel;
    public static final EnumC21350o Drag;
    public static final EnumC21350o Timeout;

    /* JADX INFO: renamed from: Up */
    public static final EnumC21350o f69325Up;

    static {
        EnumC21350o enumC21350o = new EnumC21350o("Up", 0);
        f69325Up = enumC21350o;
        EnumC21350o enumC21350o2 = new EnumC21350o("Drag", 1);
        Drag = enumC21350o2;
        EnumC21350o enumC21350o3 = new EnumC21350o("Timeout", 2);
        Timeout = enumC21350o3;
        EnumC21350o enumC21350o4 = new EnumC21350o("Cancel", 3);
        Cancel = enumC21350o4;
        EnumC21350o[] enumC21350oArr = {enumC21350o, enumC21350o2, enumC21350o3, enumC21350o4};
        $VALUES = enumC21350oArr;
        $ENTRIES = C17167h0.m21477e(enumC21350oArr);
    }

    public EnumC21350o() {
        throw null;
    }

    public static EnumC21350o valueOf(String str) {
        return (EnumC21350o) Enum.valueOf(EnumC21350o.class, str);
    }

    public static EnumC21350o[] values() {
        return (EnumC21350o[]) $VALUES.clone();
    }
}
