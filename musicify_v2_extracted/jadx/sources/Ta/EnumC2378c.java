package Ta;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ta.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC2378c {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC2378c[] $VALUES;
    public static final EnumC2378c RUNNING;
    public static final EnumC2378c STOPPED;

    static {
        EnumC2378c enumC2378c = new EnumC2378c("RUNNING", 0);
        RUNNING = enumC2378c;
        EnumC2378c enumC2378c2 = new EnumC2378c("STOPPED", 1);
        STOPPED = enumC2378c2;
        EnumC2378c[] enumC2378cArr = {enumC2378c, enumC2378c2};
        $VALUES = enumC2378cArr;
        $ENTRIES = C4609h0.e(enumC2378cArr);
    }

    public EnumC2378c() {
        throw null;
    }

    public static EnumC2378c valueOf(String str) {
        return (EnumC2378c) Enum.valueOf(EnumC2378c.class, str);
    }

    public static EnumC2378c[] values() {
        return (EnumC2378c[]) $VALUES.clone();
    }
}
