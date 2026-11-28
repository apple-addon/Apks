package T0;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: T0.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2335c {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC2335c[] $VALUES;
    public static final EnumC2335c Cancelled;
    public static final EnumC2335c None;
    public static final EnumC2335c RedirectCancelled;
    public static final EnumC2335c Redirected;

    static {
        EnumC2335c enumC2335c = new EnumC2335c("None", 0);
        None = enumC2335c;
        EnumC2335c enumC2335c2 = new EnumC2335c("Cancelled", 1);
        Cancelled = enumC2335c2;
        EnumC2335c enumC2335c3 = new EnumC2335c("Redirected", 2);
        Redirected = enumC2335c3;
        EnumC2335c enumC2335c4 = new EnumC2335c("RedirectCancelled", 3);
        RedirectCancelled = enumC2335c4;
        EnumC2335c[] enumC2335cArr = {enumC2335c, enumC2335c2, enumC2335c3, enumC2335c4};
        $VALUES = enumC2335cArr;
        $ENTRIES = C4609h0.e(enumC2335cArr);
    }

    public EnumC2335c() {
        throw null;
    }

    public static EnumC2335c valueOf(String str) {
        return (EnumC2335c) Enum.valueOf(EnumC2335c.class, str);
    }

    public static EnumC2335c[] values() {
        return (EnumC2335c[]) $VALUES.clone();
    }
}
