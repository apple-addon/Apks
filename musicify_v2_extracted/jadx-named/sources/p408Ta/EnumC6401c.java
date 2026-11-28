package p408Ta;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ta.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC6401c {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC6401c[] $VALUES;
    public static final EnumC6401c RUNNING;
    public static final EnumC6401c STOPPED;

    static {
        EnumC6401c enumC6401c = new EnumC6401c("RUNNING", 0);
        RUNNING = enumC6401c;
        EnumC6401c enumC6401c2 = new EnumC6401c("STOPPED", 1);
        STOPPED = enumC6401c2;
        EnumC6401c[] enumC6401cArr = {enumC6401c, enumC6401c2};
        $VALUES = enumC6401cArr;
        $ENTRIES = C17167h0.m21477e(enumC6401cArr);
    }

    public EnumC6401c() {
        throw null;
    }

    public static EnumC6401c valueOf(String str) {
        return (EnumC6401c) Enum.valueOf(EnumC6401c.class, str);
    }

    public static EnumC6401c[] values() {
        return (EnumC6401c[]) $VALUES.clone();
    }
}
