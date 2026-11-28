package p398T0;

import ai.C8537n;
import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: T0.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6226H implements InterfaceC6225G {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC6226H[] $VALUES;
    public static final EnumC6226H Active;
    public static final EnumC6226H ActiveParent;
    public static final EnumC6226H Captured;
    public static final EnumC6226H Inactive;

    /* JADX INFO: renamed from: T0.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20946a;

        static {
            int[] iArr = new int[EnumC6226H.values().length];
            try {
                iArr[EnumC6226H.Captured.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6226H.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6226H.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6226H.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20946a = iArr;
        }
    }

    static {
        EnumC6226H enumC6226H = new EnumC6226H("Active", 0);
        Active = enumC6226H;
        EnumC6226H enumC6226H2 = new EnumC6226H("ActiveParent", 1);
        ActiveParent = enumC6226H2;
        EnumC6226H enumC6226H3 = new EnumC6226H("Captured", 2);
        Captured = enumC6226H3;
        EnumC6226H enumC6226H4 = new EnumC6226H("Inactive", 3);
        Inactive = enumC6226H4;
        EnumC6226H[] enumC6226HArr = {enumC6226H, enumC6226H2, enumC6226H3, enumC6226H4};
        $VALUES = enumC6226HArr;
        $ENTRIES = C17167h0.m21477e(enumC6226HArr);
    }

    public EnumC6226H() {
        throw null;
    }

    public static EnumC6226H valueOf(String str) {
        return (EnumC6226H) Enum.valueOf(EnumC6226H.class, str);
    }

    public static EnumC6226H[] values() {
        return (EnumC6226H[]) $VALUES.clone();
    }

    @Override // p398T0.InterfaceC6225G
    /* JADX INFO: renamed from: a */
    public final boolean mo8505a() {
        int i10 = a.f20946a[ordinal()];
        if (i10 == 1 || i10 == 2) {
            return true;
        }
        if (i10 == 3 || i10 == 4) {
            return false;
        }
        throw new C8537n();
    }

    @Override // p398T0.InterfaceC6225G
    /* JADX INFO: renamed from: e */
    public final boolean mo8506e() {
        int i10 = a.f20946a[ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return true;
        }
        if (i10 == 4) {
            return false;
        }
        throw new C8537n();
    }
}
