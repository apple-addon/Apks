package Ei;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ B[] $VALUES;
    public static final B ABSTRACT;
    public static final a Companion;
    public static final B FINAL;
    public static final B OPEN;
    public static final B SEALED;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        B b10 = new B("FINAL", 0);
        FINAL = b10;
        B b11 = new B("SEALED", 1);
        SEALED = b11;
        B b12 = new B("OPEN", 2);
        OPEN = b12;
        B b13 = new B("ABSTRACT", 3);
        ABSTRACT = b13;
        B[] bArr = {b10, b11, b12, b13};
        $VALUES = bArr;
        $ENTRIES = C4609h0.e(bArr);
        Companion = new a();
    }

    public B() {
        throw null;
    }

    public static B valueOf(String str) {
        return (B) Enum.valueOf(B.class, str);
    }

    public static B[] values() {
        return (B[]) $VALUES.clone();
    }
}
