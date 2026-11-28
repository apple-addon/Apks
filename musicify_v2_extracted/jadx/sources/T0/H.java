package T0;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H implements G {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ H[] $VALUES;
    public static final H Active;
    public static final H ActiveParent;
    public static final H Captured;
    public static final H Inactive;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20684a;

        static {
            int[] iArr = new int[H.values().length];
            try {
                iArr[H.Captured.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[H.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[H.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[H.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20684a = iArr;
        }
    }

    static {
        H h3 = new H("Active", 0);
        Active = h3;
        H h10 = new H("ActiveParent", 1);
        ActiveParent = h10;
        H h11 = new H("Captured", 2);
        Captured = h11;
        H h12 = new H("Inactive", 3);
        Inactive = h12;
        H[] hArr = {h3, h10, h11, h12};
        $VALUES = hArr;
        $ENTRIES = C4609h0.e(hArr);
    }

    public H() {
        throw null;
    }

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) $VALUES.clone();
    }

    @Override // T0.G
    public final boolean a() {
        int i10 = a.f20684a[ordinal()];
        if (i10 == 1 || i10 == 2) {
            return true;
        }
        if (i10 == 3 || i10 == 4) {
            return false;
        }
        throw new p020ai.n();
    }

    @Override // T0.G
    public final boolean e() {
        int i10 = a.f20684a[ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return true;
        }
        if (i10 == 4) {
            return false;
        }
        throw new p020ai.n();
    }
}
