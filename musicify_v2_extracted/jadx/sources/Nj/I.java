package Nj;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ I[] $VALUES;
    public static final I ATOMIC;
    public static final I DEFAULT;
    public static final I LAZY;
    public static final I UNDISPATCHED;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13567a;

        static {
            int[] iArr = new int[I.values().length];
            try {
                iArr[I.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[I.ATOMIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[I.UNDISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[I.LAZY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f13567a = iArr;
        }
    }

    static {
        I i10 = new I("DEFAULT", 0);
        DEFAULT = i10;
        I i11 = new I("LAZY", 1);
        LAZY = i11;
        I i12 = new I("ATOMIC", 2);
        ATOMIC = i12;
        I i13 = new I("UNDISPATCHED", 3);
        UNDISPATCHED = i13;
        I[] iArr = {i10, i11, i12, i13};
        $VALUES = iArr;
        $ENTRIES = C4609h0.e(iArr);
    }

    public I() {
        throw null;
    }

    public static I valueOf(String str) {
        return (I) Enum.valueOf(I.class, str);
    }

    public static I[] values() {
        return (I[]) $VALUES.clone();
    }
}
