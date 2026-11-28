package p515z9;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final e ALBUMS;
    public static final e DOLBY_ATMOS_ALBUMS;
    public static final e HIGH_QUALITY_ALBUMS;
    public static final e MIXES;
    public static final e NONE;
    public static final e PLAYLISTS;
    public static final e SONGS;

    static {
        e eVar = new e("SONGS", 0);
        SONGS = eVar;
        e eVar2 = new e("ALBUMS", 1);
        ALBUMS = eVar2;
        e eVar3 = new e("HIGH_QUALITY_ALBUMS", 2);
        HIGH_QUALITY_ALBUMS = eVar3;
        e eVar4 = new e("DOLBY_ATMOS_ALBUMS", 3);
        DOLBY_ATMOS_ALBUMS = eVar4;
        e eVar5 = new e("PLAYLISTS", 4);
        PLAYLISTS = eVar5;
        e eVar6 = new e("MIXES", 5);
        MIXES = eVar6;
        e eVar7 = new e("NONE", 6);
        NONE = eVar7;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7};
        $VALUES = eVarArr;
        $ENTRIES = C4609h0.e(eVarArr);
    }

    public e() {
        throw null;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
