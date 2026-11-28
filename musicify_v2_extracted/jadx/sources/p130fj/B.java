package p130fj;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ B[] $VALUES;
    public static final B DEBUG;
    public static final B NONE;
    public static final B PRETTY;

    static {
        B b10 = new B("PRETTY", 0);
        PRETTY = b10;
        B b11 = new B("DEBUG", 1);
        DEBUG = b11;
        B b12 = new B("NONE", 2);
        NONE = b12;
        B[] bArr = {b10, b11, b12};
        $VALUES = bArr;
        $ENTRIES = C4609h0.e(bArr);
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
