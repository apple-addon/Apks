package com.apple.android.music.mediaapi.audioanalysis.cache;

import Ck.d0;
import androidx.room.C2976j;
import androidx.room.y;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import p020ai.l;
import p020ai.t;
import p042bi.x;
import p299o9.a;
import p299o9.e;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache_Impl;", "Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache;", "<init>", "()V", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioAnalysisCache_Impl extends AudioAnalysisCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f45352a = l.b(new d0(this, 8));

    @Override // com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache
    public final a b() {
        return (a) this.f45352a.getValue();
    }

    @Override // androidx.room.w
    public final void clearAllTables() {
        performClear(false, "CachedAudioAnalysis");
    }

    @Override // androidx.room.w
    public final List<p157h5.a> createAutoMigrations(Map<d<Object>, Object> autoMigrationSpecs) {
        kotlin.jvm.internal.l.g(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @Override // androidx.room.w
    public final C2976j createInvalidationTracker() {
        return new C2976j(this, new LinkedHashMap(), new LinkedHashMap(), "CachedAudioAnalysis");
    }

    @Override // androidx.room.w
    public final y createOpenDelegate() {
        return new e(this);
    }

    @Override // androidx.room.w
    public final Set<d<Object>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.w
    public final Map<d<?>, List<d<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(G.f62970a.b(a.class), x.f36258a);
        return linkedHashMap;
    }
}
