package p469Wb;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Wb.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC7437C {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC7437C[] $VALUES;
    public static final a Companion;
    public static final EnumC7437C End;
    public static final EnumC7437C Start;

    /* JADX INFO: renamed from: Wb.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static EnumC7437C m9888a(float f10) {
            if (f10 > 0.0f) {
                return EnumC7437C.Start;
            }
            if (f10 < 0.0f) {
                return EnumC7437C.End;
            }
            return null;
        }
    }

    static {
        EnumC7437C enumC7437C = new EnumC7437C("Start", 0);
        Start = enumC7437C;
        EnumC7437C enumC7437C2 = new EnumC7437C("End", 1);
        End = enumC7437C2;
        EnumC7437C[] enumC7437CArr = {enumC7437C, enumC7437C2};
        $VALUES = enumC7437CArr;
        $ENTRIES = C17167h0.m21477e(enumC7437CArr);
        Companion = new a();
    }

    public EnumC7437C() {
        throw null;
    }

    public static EnumC7437C valueOf(String str) {
        return (EnumC7437C) Enum.valueOf(EnumC7437C.class, str);
    }

    public static EnumC7437C[] values() {
        return (EnumC7437C[]) $VALUES.clone();
    }
}
