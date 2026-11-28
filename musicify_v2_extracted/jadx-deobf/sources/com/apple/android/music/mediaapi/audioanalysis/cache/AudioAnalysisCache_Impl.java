package com.apple.android.music.mediaapi.audioanalysis.cache;

import ai.C8535l;
import ai.C8543t;
import androidx.room.C9491j;
import androidx.room.InterfaceC9506y;
import bi.C10085x;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0685d0;
import p666h5.AbstractC18874a;
import p794o9.C21142e;
import p794o9.InterfaceC21138a;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache_Impl;", "Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache;", "<init>", "()V", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AudioAnalysisCache_Impl extends AudioAnalysisCache {

    /* JADX INFO: renamed from: a */
    public final C8543t f46590a = C8535l.m11031b(new C0685d0(this, 8));

    @Override // com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache
    /* JADX INFO: renamed from: b */
    public final InterfaceC21138a mo16861b() {
        return (InterfaceC21138a) this.f46590a.getValue();
    }

    @Override // androidx.room.AbstractC9504w
    public final void clearAllTables() {
        performClear(false, "CachedAudioAnalysis");
    }

    @Override // androidx.room.AbstractC9504w
    public final List<AbstractC18874a> createAutoMigrations(Map<InterfaceC23815d<Object>, Object> autoMigrationSpecs) {
        C19981l.m26525g(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @Override // androidx.room.AbstractC9504w
    public final C9491j createInvalidationTracker() {
        return new C9491j(this, new LinkedHashMap(), new LinkedHashMap(), "CachedAudioAnalysis");
    }

    @Override // androidx.room.AbstractC9504w
    public final InterfaceC9506y createOpenDelegate() {
        return new C21142e(this);
    }

    @Override // androidx.room.AbstractC9504w
    public final Set<InterfaceC23815d<Object>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.AbstractC9504w
    public final Map<InterfaceC23815d<?>, List<InterfaceC23815d<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(C19965G.f64588a.mo26494b(InterfaceC21138a.class), C10085x.f36819a);
        return linkedHashMap;
    }
}
