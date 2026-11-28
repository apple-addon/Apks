package fj;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: fj.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC18508z {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC18508z[] $VALUES;
    public static final EnumC18508z RENDER_OPEN;
    public static final EnumC18508z RENDER_OPEN_OVERRIDE;
    public static final EnumC18508z RENDER_OVERRIDE;

    static {
        EnumC18508z enumC18508z = new EnumC18508z("RENDER_OVERRIDE", 0);
        RENDER_OVERRIDE = enumC18508z;
        EnumC18508z enumC18508z2 = new EnumC18508z("RENDER_OPEN", 1);
        RENDER_OPEN = enumC18508z2;
        EnumC18508z enumC18508z3 = new EnumC18508z("RENDER_OPEN_OVERRIDE", 2);
        RENDER_OPEN_OVERRIDE = enumC18508z3;
        EnumC18508z[] enumC18508zArr = {enumC18508z, enumC18508z2, enumC18508z3};
        $VALUES = enumC18508zArr;
        $ENTRIES = C17167h0.m21477e(enumC18508zArr);
    }

    public EnumC18508z() {
        throw null;
    }

    public static EnumC18508z valueOf(String str) {
        return (EnumC18508z) Enum.valueOf(EnumC18508z.class, str);
    }

    public static EnumC18508z[] values() {
        return (EnumC18508z[]) $VALUES.clone();
    }
}
