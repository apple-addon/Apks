package p708j6;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC19317c {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC19317c[] $VALUES;
    public static final EnumC19317c AUTOMATIC;
    public static final EnumC19317c EXACT;
    public static final EnumC19317c INEXACT;

    static {
        EnumC19317c enumC19317c = new EnumC19317c("EXACT", 0);
        EXACT = enumC19317c;
        EnumC19317c enumC19317c2 = new EnumC19317c("INEXACT", 1);
        INEXACT = enumC19317c2;
        EnumC19317c enumC19317c3 = new EnumC19317c("AUTOMATIC", 2);
        AUTOMATIC = enumC19317c3;
        EnumC19317c[] enumC19317cArr = {enumC19317c, enumC19317c2, enumC19317c3};
        $VALUES = enumC19317cArr;
        $ENTRIES = C17167h0.m21477e(enumC19317cArr);
    }

    public EnumC19317c() {
        throw null;
    }

    public static EnumC19317c valueOf(String str) {
        return (EnumC19317c) Enum.valueOf(EnumC19317c.class, str);
    }

    public static EnumC19317c[] values() {
        return (EnumC19317c[]) $VALUES.clone();
    }
}
