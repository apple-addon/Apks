package com.apple.android.music.mediaapi.audioanalysis.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache_Impl;", "Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache;", "<init>", "()V", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioAnalysisCache_Impl extends com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p020ai.t f45352a;

    public AudioAnalysisCache_Impl() {
            r2 = this;
            r2.<init>()
            Ck.d0 r0 = new Ck.d0
            r1 = 8
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f45352a = r0
            return
    }

    @Override // com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache
    public final p299o9.a b() {
            r0 = this;
            ai.t r0 = r0.f45352a
            java.lang.Object r0 = r0.getValue()
            o9.a r0 = (p299o9.a) r0
            return r0
    }

    @Override // androidx.room.w
    public final void clearAllTables() {
            r2 = this;
            java.lang.String r0 = "CachedAudioAnalysis"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1 = 0
            r2.performClear(r1, r0)
            return
    }

    @Override // androidx.room.w
    public final java.util.List<p157h5.a> createAutoMigrations(java.util.Map<p445vi.d<java.lang.Object>, java.lang.Object> r1) {
            r0 = this;
            java.lang.String r0 = "autoMigrationSpecs"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
    }

    @Override // androidx.room.w
    public final androidx.room.C2976j createInvalidationTracker() {
            r4 = this;
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            androidx.room.j r2 = new androidx.room.j
            java.lang.String r3 = "CachedAudioAnalysis"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.<init>(r4, r0, r1, r3)
            return r2
    }

    @Override // androidx.room.w
    public final androidx.room.y createOpenDelegate() {
            r1 = this;
            o9.e r0 = new o9.e
            r0.<init>(r1)
            return r0
    }

    @Override // androidx.room.w
    public final java.util.Set<p445vi.d<java.lang.Object>> getRequiredAutoMigrationSpecClasses() {
            r0 = this;
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            return r0
    }

    @Override // androidx.room.w
    public final java.util.Map<p445vi.d<?>, java.util.List<p445vi.d<?>>> getRequiredTypeConverterClasses() {
            r2 = this;
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<o9.a> r1 = p299o9.a.class
            vi.d r0 = r0.b(r1)
            bi.x r1 = p042bi.x.f36258a
            r2.put(r0, r1)
            return r2
    }
}
