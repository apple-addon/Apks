package Wb;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ C[] $VALUES;
    public static final a Companion;
    public static final C End;
    public static final C Start;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static C a(float f10) {
            if (f10 > 0.0f) {
                return C.Start;
            }
            if (f10 < 0.0f) {
                return C.End;
            }
            return null;
        }
    }

    static {
        C c10 = new C("Start", 0);
        Start = c10;
        C c11 = new C("End", 1);
        End = c11;
        C[] cArr = {c10, c11};
        $VALUES = cArr;
        $ENTRIES = C4609h0.e(cArr);
        Companion = new a();
    }

    public C() {
        throw null;
    }

    public static C valueOf(String str) {
        return (C) Enum.valueOf(C.class, str);
    }

    public static C[] values() {
        return (C[]) $VALUES.clone();
    }
}
