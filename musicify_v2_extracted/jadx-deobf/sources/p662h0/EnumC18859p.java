package p662h0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: h0.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC18859p {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC18859p[] $VALUES;
    public static final EnumC18859p Attached;
    public static final EnumC18859p Detached;
    public static final EnumC18859p Uninitialized;

    static {
        EnumC18859p enumC18859p = new EnumC18859p("Uninitialized", 0);
        Uninitialized = enumC18859p;
        EnumC18859p enumC18859p2 = new EnumC18859p("Detached", 1);
        Detached = enumC18859p2;
        EnumC18859p enumC18859p3 = new EnumC18859p("Attached", 2);
        Attached = enumC18859p3;
        EnumC18859p[] enumC18859pArr = {enumC18859p, enumC18859p2, enumC18859p3};
        $VALUES = enumC18859pArr;
        $ENTRIES = C17167h0.m21477e(enumC18859pArr);
    }

    public EnumC18859p() {
        throw null;
    }

    public static EnumC18859p valueOf(String str) {
        return (EnumC18859p) Enum.valueOf(EnumC18859p.class, str);
    }

    public static EnumC18859p[] values() {
        return (EnumC18859p[]) $VALUES.clone();
    }
}
