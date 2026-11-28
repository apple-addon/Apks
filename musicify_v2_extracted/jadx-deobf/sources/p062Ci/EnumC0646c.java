package p062Ci;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ci.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC0646c {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC0646c[] $VALUES;
    public static final a Companion;
    public static final EnumC0646c Function;
    public static final EnumC0646c KFunction;
    public static final EnumC0646c KSuspendFunction;
    public static final EnumC0646c SuspendFunction;
    public static final EnumC0646c UNKNOWN;

    /* JADX INFO: renamed from: Ci.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        EnumC0646c enumC0646c = new EnumC0646c("Function", 0);
        Function = enumC0646c;
        EnumC0646c enumC0646c2 = new EnumC0646c("SuspendFunction", 1);
        SuspendFunction = enumC0646c2;
        EnumC0646c enumC0646c3 = new EnumC0646c("KFunction", 2);
        KFunction = enumC0646c3;
        EnumC0646c enumC0646c4 = new EnumC0646c("KSuspendFunction", 3);
        KSuspendFunction = enumC0646c4;
        EnumC0646c enumC0646c5 = new EnumC0646c("UNKNOWN", 4);
        UNKNOWN = enumC0646c5;
        EnumC0646c[] enumC0646cArr = {enumC0646c, enumC0646c2, enumC0646c3, enumC0646c4, enumC0646c5};
        $VALUES = enumC0646cArr;
        $ENTRIES = C17167h0.m21477e(enumC0646cArr);
        Companion = new a();
    }

    public EnumC0646c() {
        throw null;
    }

    public static EnumC0646c valueOf(String str) {
        return (EnumC0646c) Enum.valueOf(EnumC0646c.class, str);
    }

    public static EnumC0646c[] values() {
        return (EnumC0646c[]) $VALUES.clone();
    }
}
