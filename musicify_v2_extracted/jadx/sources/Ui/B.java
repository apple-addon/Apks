package Ui;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ B[] $VALUES;
    public static final B BINARY;
    public static final B SOURCE;

    static {
        B b10 = new B("SOURCE", 0);
        SOURCE = b10;
        B b11 = new B("BINARY", 1);
        BINARY = b11;
        B[] bArr = {b10, b11};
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
