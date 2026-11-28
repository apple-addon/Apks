package p506z0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: z0.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6960c0 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC6960c0[] $VALUES;
    public static final EnumC6960c0 DEFERRED;
    public static final EnumC6960c0 IGNORED;
    public static final EnumC6960c0 IMMINENT;
    public static final EnumC6960c0 SCHEDULED;

    static {
        EnumC6960c0 enumC6960c0 = new EnumC6960c0("IGNORED", 0);
        IGNORED = enumC6960c0;
        EnumC6960c0 enumC6960c1 = new EnumC6960c0("SCHEDULED", 1);
        SCHEDULED = enumC6960c1;
        EnumC6960c0 enumC6960c2 = new EnumC6960c0("DEFERRED", 2);
        DEFERRED = enumC6960c2;
        EnumC6960c0 enumC6960c3 = new EnumC6960c0("IMMINENT", 3);
        IMMINENT = enumC6960c3;
        EnumC6960c0[] enumC6960c0Arr = {enumC6960c0, enumC6960c1, enumC6960c2, enumC6960c3};
        $VALUES = enumC6960c0Arr;
        $ENTRIES = C4609h0.e(enumC6960c0Arr);
    }

    public EnumC6960c0() {
        throw null;
    }

    public static EnumC6960c0 valueOf(String str) {
        return (EnumC6960c0) Enum.valueOf(EnumC6960c0.class, str);
    }

    public static EnumC6960c0[] values() {
        return (EnumC6960c0[]) $VALUES.clone();
    }
}
