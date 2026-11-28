package com.apple.android.music.utils;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.utils.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC15594w0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC15594w0[] $VALUES;
    public static final EnumC15594w0 COVER_ONLY;
    public static final EnumC15594w0 EXISTING_PLAYLIST;
    public static final EnumC15594w0 NEW_PLAYLIST;
    public static final EnumC15594w0 NEW_PLAYLIST_WITH_TRACKS;

    static {
        EnumC15594w0 enumC15594w0 = new EnumC15594w0("NEW_PLAYLIST", 0);
        NEW_PLAYLIST = enumC15594w0;
        EnumC15594w0 enumC15594w1 = new EnumC15594w0("NEW_PLAYLIST_WITH_TRACKS", 1);
        NEW_PLAYLIST_WITH_TRACKS = enumC15594w1;
        EnumC15594w0 enumC15594w2 = new EnumC15594w0("EXISTING_PLAYLIST", 2);
        EXISTING_PLAYLIST = enumC15594w2;
        EnumC15594w0 enumC15594w3 = new EnumC15594w0("COVER_ONLY", 3);
        COVER_ONLY = enumC15594w3;
        EnumC15594w0[] enumC15594w0Arr = {enumC15594w0, enumC15594w1, enumC15594w2, enumC15594w3};
        $VALUES = enumC15594w0Arr;
        $ENTRIES = C17167h0.m21477e(enumC15594w0Arr);
    }

    public EnumC15594w0() {
        throw null;
    }

    public static EnumC15594w0 valueOf(String str) {
        return (EnumC15594w0) Enum.valueOf(EnumC15594w0.class, str);
    }

    public static EnumC15594w0[] values() {
        return (EnumC15594w0[]) $VALUES.clone();
    }
}
