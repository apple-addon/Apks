package com.apple.android.music.mediaapi.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/mediaapi/cache/MediaApiCache_Impl;", "Lcom/apple/android/music/mediaapi/cache/MediaApiCache;", "<init>", "()V", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaApiCache_Impl extends com.apple.android.music.mediaapi.cache.MediaApiCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p020ai.t f45353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p020ai.t f45354b;

    public MediaApiCache_Impl() {
            r2 = this;
            r2.<init>()
            O4.A r0 = new O4.A
            r1 = 7
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f45353a = r0
            O4.B r0 = new O4.B
            r1 = 13
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f45354b = r0
            return
    }

    @Override // com.apple.android.music.mediaapi.cache.MediaApiCache
    public final p319p9.c b() {
            r0 = this;
            ai.t r0 = r0.f45353a
            java.lang.Object r0 = r0.getValue()
            p9.c r0 = (p319p9.c) r0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.cache.MediaApiCache
    public final p319p9.k c() {
            r0 = this;
            ai.t r0 = r0.f45354b
            java.lang.Object r0 = r0.getValue()
            p9.k r0 = (p319p9.k) r0
            return r0
    }

    @Override // androidx.room.w
    public final void clearAllTables() {
            r2 = this;
            java.lang.String r0 = "cached_entity"
            java.lang.String r1 = "cached_recommendation"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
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
            r5 = this;
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            androidx.room.j r2 = new androidx.room.j
            java.lang.String r3 = "cached_entity"
            java.lang.String r4 = "cached_recommendation"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}
            r2.<init>(r5, r0, r1, r3)
            return r2
    }

    @Override // androidx.room.w
    public final androidx.room.y createOpenDelegate() {
            r1 = this;
            p9.j r0 = new p9.j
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
            r3 = this;
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<p9.c> r1 = p319p9.c.class
            vi.d r1 = r0.b(r1)
            bi.x r2 = p042bi.x.f36258a
            r3.put(r1, r2)
            java.lang.Class<p9.k> r1 = p319p9.k.class
            vi.d r0 = r0.b(r1)
            r3.put(r0, r2)
            return r3
    }
}
