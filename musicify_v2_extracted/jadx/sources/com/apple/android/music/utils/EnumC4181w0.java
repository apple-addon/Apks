package com.apple.android.music.utils;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.utils.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC4181w0 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC4181w0[] $VALUES;
    public static final EnumC4181w0 COVER_ONLY;
    public static final EnumC4181w0 EXISTING_PLAYLIST;
    public static final EnumC4181w0 NEW_PLAYLIST;
    public static final EnumC4181w0 NEW_PLAYLIST_WITH_TRACKS;

    static {
        EnumC4181w0 enumC4181w0 = new EnumC4181w0("NEW_PLAYLIST", 0);
        NEW_PLAYLIST = enumC4181w0;
        EnumC4181w0 enumC4181w1 = new EnumC4181w0("NEW_PLAYLIST_WITH_TRACKS", 1);
        NEW_PLAYLIST_WITH_TRACKS = enumC4181w1;
        EnumC4181w0 enumC4181w2 = new EnumC4181w0("EXISTING_PLAYLIST", 2);
        EXISTING_PLAYLIST = enumC4181w2;
        EnumC4181w0 enumC4181w3 = new EnumC4181w0("COVER_ONLY", 3);
        COVER_ONLY = enumC4181w3;
        EnumC4181w0[] enumC4181w0Arr = {enumC4181w0, enumC4181w1, enumC4181w2, enumC4181w3};
        $VALUES = enumC4181w0Arr;
        $ENTRIES = C4609h0.e(enumC4181w0Arr);
    }

    public EnumC4181w0() {
        throw null;
    }

    public static EnumC4181w0 valueOf(String str) {
        return (EnumC4181w0) Enum.valueOf(EnumC4181w0.class, str);
    }

    public static EnumC4181w0[] values() {
        return (EnumC4181w0[]) $VALUES.clone();
    }
}
