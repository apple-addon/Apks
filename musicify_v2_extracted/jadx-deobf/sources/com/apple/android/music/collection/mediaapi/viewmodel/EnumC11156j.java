package com.apple.android.music.collection.mediaapi.viewmodel;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC11156j {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC11156j[] $VALUES;
    public static final EnumC11156j ERROR;
    public static final EnumC11156j GENERATED_TRACKS_LOADED;
    public static final EnumC11156j GENERATING;
    public static final EnumC11156j IDLE;
    public static final EnumC11156j INPUT;
    public static final EnumC11156j LOADED;
    public static final EnumC11156j PRE_INPUT;
    public static final EnumC11156j REFINING;

    static {
        EnumC11156j enumC11156j = new EnumC11156j("IDLE", 0);
        IDLE = enumC11156j;
        EnumC11156j enumC11156j2 = new EnumC11156j("PRE_INPUT", 1);
        PRE_INPUT = enumC11156j2;
        EnumC11156j enumC11156j3 = new EnumC11156j("INPUT", 2);
        INPUT = enumC11156j3;
        EnumC11156j enumC11156j4 = new EnumC11156j("GENERATING", 3);
        GENERATING = enumC11156j4;
        EnumC11156j enumC11156j5 = new EnumC11156j("LOADED", 4);
        LOADED = enumC11156j5;
        EnumC11156j enumC11156j6 = new EnumC11156j("GENERATED_TRACKS_LOADED", 5);
        GENERATED_TRACKS_LOADED = enumC11156j6;
        EnumC11156j enumC11156j7 = new EnumC11156j("REFINING", 6);
        REFINING = enumC11156j7;
        EnumC11156j enumC11156j8 = new EnumC11156j("ERROR", 7);
        ERROR = enumC11156j8;
        EnumC11156j[] enumC11156jArr = {enumC11156j, enumC11156j2, enumC11156j3, enumC11156j4, enumC11156j5, enumC11156j6, enumC11156j7, enumC11156j8};
        $VALUES = enumC11156jArr;
        $ENTRIES = C17167h0.m21477e(enumC11156jArr);
    }

    public EnumC11156j() {
        throw null;
    }

    public static EnumC11156j valueOf(String str) {
        return (EnumC11156j) Enum.valueOf(EnumC11156j.class, str);
    }

    public static EnumC11156j[] values() {
        return (EnumC11156j[]) $VALUES.clone();
    }
}
