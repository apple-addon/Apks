package p807p0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: p0.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC21299C {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC21299C[] $VALUES;
    public static final EnumC21299C EditableText;
    public static final EnumC21299C StaticText;

    static {
        EnumC21299C enumC21299C = new EnumC21299C("EditableText", 0);
        EditableText = enumC21299C;
        EnumC21299C enumC21299C2 = new EnumC21299C("StaticText", 1);
        StaticText = enumC21299C2;
        EnumC21299C[] enumC21299CArr = {enumC21299C, enumC21299C2};
        $VALUES = enumC21299CArr;
        $ENTRIES = C17167h0.m21477e(enumC21299CArr);
    }

    public EnumC21299C() {
        throw null;
    }

    public static EnumC21299C valueOf(String str) {
        return (EnumC21299C) Enum.valueOf(EnumC21299C.class, str);
    }

    public static EnumC21299C[] values() {
        return (EnumC21299C[]) $VALUES.clone();
    }
}
