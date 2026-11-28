package com.apple.android.music.mediaapi.cache;

import O4.A;
import O4.B;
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
import kotlin.jvm.internal.H;
import p020ai.l;
import p020ai.t;
import p042bi.x;
import p157h5.a;
import p319p9.c;
import p319p9.j;
import p319p9.k;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/mediaapi/cache/MediaApiCache_Impl;", "Lcom/apple/android/music/mediaapi/cache/MediaApiCache;", "<init>", "()V", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaApiCache_Impl extends MediaApiCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f45353a = l.b(new A(this, 7));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f45354b = l.b(new B(this, 13));

    @Override // com.apple.android.music.mediaapi.cache.MediaApiCache
    public final c b() {
        return (c) this.f45353a.getValue();
    }

    @Override // com.apple.android.music.mediaapi.cache.MediaApiCache
    public final k c() {
        return (k) this.f45354b.getValue();
    }

    @Override // androidx.room.w
    public final void clearAllTables() {
        performClear(false, "cached_entity", "cached_recommendation");
    }

    @Override // androidx.room.w
    public final List<a> createAutoMigrations(Map<d<Object>, Object> autoMigrationSpecs) {
        kotlin.jvm.internal.l.g(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @Override // androidx.room.w
    public final C2976j createInvalidationTracker() {
        return new C2976j(this, new LinkedHashMap(), new LinkedHashMap(), "cached_entity", "cached_recommendation");
    }

    @Override // androidx.room.w
    public final y createOpenDelegate() {
        return new j(this);
    }

    @Override // androidx.room.w
    public final Set<d<Object>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.w
    public final Map<d<?>, List<d<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        H h3 = G.f62970a;
        d dVarB = h3.b(c.class);
        x xVar = x.f36258a;
        linkedHashMap.put(dVarB, xVar);
        linkedHashMap.put(h3.b(k.class), xVar);
        return linkedHashMap;
    }
}
