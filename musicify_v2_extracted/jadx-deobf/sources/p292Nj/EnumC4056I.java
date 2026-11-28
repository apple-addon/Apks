package p292Nj;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Nj.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4056I {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC4056I[] $VALUES;
    public static final EnumC4056I ATOMIC;
    public static final EnumC4056I DEFAULT;
    public static final EnumC4056I LAZY;
    public static final EnumC4056I UNDISPATCHED;

    /* JADX INFO: renamed from: Nj.I$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13741a;

        static {
            int[] iArr = new int[EnumC4056I.values().length];
            try {
                iArr[EnumC4056I.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4056I.ATOMIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC4056I.UNDISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC4056I.LAZY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f13741a = iArr;
        }
    }

    static {
        EnumC4056I enumC4056I = new EnumC4056I("DEFAULT", 0);
        DEFAULT = enumC4056I;
        EnumC4056I enumC4056I2 = new EnumC4056I("LAZY", 1);
        LAZY = enumC4056I2;
        EnumC4056I enumC4056I3 = new EnumC4056I("ATOMIC", 2);
        ATOMIC = enumC4056I3;
        EnumC4056I enumC4056I4 = new EnumC4056I("UNDISPATCHED", 3);
        UNDISPATCHED = enumC4056I4;
        EnumC4056I[] enumC4056IArr = {enumC4056I, enumC4056I2, enumC4056I3, enumC4056I4};
        $VALUES = enumC4056IArr;
        $ENTRIES = C17167h0.m21477e(enumC4056IArr);
    }

    public EnumC4056I() {
        throw null;
    }

    public static EnumC4056I valueOf(String str) {
        return (EnumC4056I) Enum.valueOf(EnumC4056I.class, str);
    }

    public static EnumC4056I[] values() {
        return (EnumC4056I[]) $VALUES.clone();
    }
}
