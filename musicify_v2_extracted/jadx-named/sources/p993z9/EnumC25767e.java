package p993z9;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: z9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC25767e {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC25767e[] $VALUES;
    public static final EnumC25767e ALBUMS;
    public static final EnumC25767e DOLBY_ATMOS_ALBUMS;
    public static final EnumC25767e HIGH_QUALITY_ALBUMS;
    public static final EnumC25767e MIXES;
    public static final EnumC25767e NONE;
    public static final EnumC25767e PLAYLISTS;
    public static final EnumC25767e SONGS;

    static {
        EnumC25767e enumC25767e = new EnumC25767e("SONGS", 0);
        SONGS = enumC25767e;
        EnumC25767e enumC25767e2 = new EnumC25767e("ALBUMS", 1);
        ALBUMS = enumC25767e2;
        EnumC25767e enumC25767e3 = new EnumC25767e("HIGH_QUALITY_ALBUMS", 2);
        HIGH_QUALITY_ALBUMS = enumC25767e3;
        EnumC25767e enumC25767e4 = new EnumC25767e("DOLBY_ATMOS_ALBUMS", 3);
        DOLBY_ATMOS_ALBUMS = enumC25767e4;
        EnumC25767e enumC25767e5 = new EnumC25767e("PLAYLISTS", 4);
        PLAYLISTS = enumC25767e5;
        EnumC25767e enumC25767e6 = new EnumC25767e("MIXES", 5);
        MIXES = enumC25767e6;
        EnumC25767e enumC25767e7 = new EnumC25767e("NONE", 6);
        NONE = enumC25767e7;
        EnumC25767e[] enumC25767eArr = {enumC25767e, enumC25767e2, enumC25767e3, enumC25767e4, enumC25767e5, enumC25767e6, enumC25767e7};
        $VALUES = enumC25767eArr;
        $ENTRIES = C17167h0.m21477e(enumC25767eArr);
    }

    public EnumC25767e() {
        throw null;
    }

    public static EnumC25767e valueOf(String str) {
        return (EnumC25767e) Enum.valueOf(EnumC25767e.class, str);
    }

    public static EnumC25767e[] values() {
        return (EnumC25767e[]) $VALUES.clone();
    }
}
