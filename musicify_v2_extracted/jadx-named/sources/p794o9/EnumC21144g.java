package p794o9;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: o9.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC21144g {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC21144g[] $VALUES;
    public static final EnumC21144g DOWNLOAD;
    public static final EnumC21144g PLAYBACK;

    static {
        EnumC21144g enumC21144g = new EnumC21144g("PLAYBACK", 0);
        PLAYBACK = enumC21144g;
        EnumC21144g enumC21144g2 = new EnumC21144g("DOWNLOAD", 1);
        DOWNLOAD = enumC21144g2;
        EnumC21144g[] enumC21144gArr = {enumC21144g, enumC21144g2};
        $VALUES = enumC21144gArr;
        $ENTRIES = C17167h0.m21477e(enumC21144gArr);
    }

    public EnumC21144g() {
        throw null;
    }

    public static EnumC21144g valueOf(String str) {
        return (EnumC21144g) Enum.valueOf(EnumC21144g.class, str);
    }

    public static EnumC21144g[] values() {
        return (EnumC21144g[]) $VALUES.clone();
    }
}
