package p683i1;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: i1.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC19073p {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC19073p[] $VALUES;
    public static final EnumC19073p Final;
    public static final EnumC19073p Initial;
    public static final EnumC19073p Main;

    static {
        EnumC19073p enumC19073p = new EnumC19073p("Initial", 0);
        Initial = enumC19073p;
        EnumC19073p enumC19073p2 = new EnumC19073p("Main", 1);
        Main = enumC19073p2;
        EnumC19073p enumC19073p3 = new EnumC19073p("Final", 2);
        Final = enumC19073p3;
        EnumC19073p[] enumC19073pArr = {enumC19073p, enumC19073p2, enumC19073p3};
        $VALUES = enumC19073pArr;
        $ENTRIES = C17167h0.m21477e(enumC19073pArr);
    }

    public EnumC19073p() {
        throw null;
    }

    public static EnumC19073p valueOf(String str) {
        return (EnumC19073p) Enum.valueOf(EnumC19073p.class, str);
    }

    public static EnumC19073p[] values() {
        return (EnumC19073p[]) $VALUES.clone();
    }
}
