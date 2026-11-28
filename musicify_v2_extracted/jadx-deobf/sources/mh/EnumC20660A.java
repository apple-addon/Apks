package mh;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: mh.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC20660A {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC20660A[] $VALUES;
    public static final EnumC20660A Effect;
    public static final EnumC20660A Source;

    static {
        EnumC20660A enumC20660A = new EnumC20660A("Effect", 0);
        Effect = enumC20660A;
        EnumC20660A enumC20660A2 = new EnumC20660A("Source", 1);
        Source = enumC20660A2;
        EnumC20660A[] enumC20660AArr = {enumC20660A, enumC20660A2};
        $VALUES = enumC20660AArr;
        $ENTRIES = C17167h0.m21477e(enumC20660AArr);
    }

    public EnumC20660A() {
        throw null;
    }

    public static EnumC20660A valueOf(String str) {
        return (EnumC20660A) Enum.valueOf(EnumC20660A.class, str);
    }

    public static EnumC20660A[] values() {
        return (EnumC20660A[]) $VALUES.clone();
    }
}
