package p398T0;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: T0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6239c {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC6239c[] $VALUES;
    public static final EnumC6239c Cancelled;
    public static final EnumC6239c None;
    public static final EnumC6239c RedirectCancelled;
    public static final EnumC6239c Redirected;

    static {
        EnumC6239c enumC6239c = new EnumC6239c("None", 0);
        None = enumC6239c;
        EnumC6239c enumC6239c2 = new EnumC6239c("Cancelled", 1);
        Cancelled = enumC6239c2;
        EnumC6239c enumC6239c3 = new EnumC6239c("Redirected", 2);
        Redirected = enumC6239c3;
        EnumC6239c enumC6239c4 = new EnumC6239c("RedirectCancelled", 3);
        RedirectCancelled = enumC6239c4;
        EnumC6239c[] enumC6239cArr = {enumC6239c, enumC6239c2, enumC6239c3, enumC6239c4};
        $VALUES = enumC6239cArr;
        $ENTRIES = C17167h0.m21477e(enumC6239cArr);
    }

    public EnumC6239c() {
        throw null;
    }

    public static EnumC6239c valueOf(String str) {
        return (EnumC6239c) Enum.valueOf(EnumC6239c.class, str);
    }

    public static EnumC6239c[] values() {
        return (EnumC6239c[]) $VALUES.clone();
    }
}
