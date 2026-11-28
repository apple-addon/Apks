package com.apple.android.music.collection.mediaapi.viewmodel;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ j[] $VALUES;
    public static final j ERROR;
    public static final j GENERATED_TRACKS_LOADED;
    public static final j GENERATING;
    public static final j IDLE;
    public static final j INPUT;
    public static final j LOADED;
    public static final j PRE_INPUT;
    public static final j REFINING;

    static {
        j jVar = new j("IDLE", 0);
        IDLE = jVar;
        j jVar2 = new j("PRE_INPUT", 1);
        PRE_INPUT = jVar2;
        j jVar3 = new j("INPUT", 2);
        INPUT = jVar3;
        j jVar4 = new j("GENERATING", 3);
        GENERATING = jVar4;
        j jVar5 = new j("LOADED", 4);
        LOADED = jVar5;
        j jVar6 = new j("GENERATED_TRACKS_LOADED", 5);
        GENERATED_TRACKS_LOADED = jVar6;
        j jVar7 = new j("REFINING", 6);
        REFINING = jVar7;
        j jVar8 = new j("ERROR", 7);
        ERROR = jVar8;
        j[] jVarArr = {jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8};
        $VALUES = jVarArr;
        $ENTRIES = C4609h0.e(jVarArr);
    }

    public j() {
        throw null;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }
}
