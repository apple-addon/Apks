package com.apple.android.music.mediaapi.cache;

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
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p298O4.C4344A;
import p298O4.C4345B;
import p666h5.AbstractC18874a;
import p815p9.C21543j;
import p815p9.InterfaceC21536c;
import p815p9.InterfaceC21544k;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/cache/MediaApiCache_Impl;", "Lcom/apple/android/music/mediaapi/cache/MediaApiCache;", "<init>", "()V", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaApiCache_Impl extends MediaApiCache {

    /* JADX INFO: renamed from: a */
    public final C8543t f46591a = C8535l.m11031b(new C4344A(this, 7));

    /* JADX INFO: renamed from: b */
    public final C8543t f46592b = C8535l.m11031b(new C4345B(this, 13));

    @Override // com.apple.android.music.mediaapi.cache.MediaApiCache
    /* JADX INFO: renamed from: b */
    public final InterfaceC21536c mo16862b() {
        return (InterfaceC21536c) this.f46591a.getValue();
    }

    @Override // com.apple.android.music.mediaapi.cache.MediaApiCache
    /* JADX INFO: renamed from: c */
    public final InterfaceC21544k mo16863c() {
        return (InterfaceC21544k) this.f46592b.getValue();
    }

    @Override // androidx.room.AbstractC9504w
    public final void clearAllTables() {
        performClear(false, "cached_entity", "cached_recommendation");
    }

    @Override // androidx.room.AbstractC9504w
    public final List<AbstractC18874a> createAutoMigrations(Map<InterfaceC23815d<Object>, Object> autoMigrationSpecs) {
        C19981l.m26525g(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @Override // androidx.room.AbstractC9504w
    public final C9491j createInvalidationTracker() {
        return new C9491j(this, new LinkedHashMap(), new LinkedHashMap(), "cached_entity", "cached_recommendation");
    }

    @Override // androidx.room.AbstractC9504w
    public final InterfaceC9506y createOpenDelegate() {
        return new C21543j(this);
    }

    @Override // androidx.room.AbstractC9504w
    public final Set<InterfaceC23815d<Object>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.AbstractC9504w
    public final Map<InterfaceC23815d<?>, List<InterfaceC23815d<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C19966H c19966h = C19965G.f64588a;
        InterfaceC23815d interfaceC23815dMo26494b = c19966h.mo26494b(InterfaceC21536c.class);
        C10085x c10085x = C10085x.f36819a;
        linkedHashMap.put(interfaceC23815dMo26494b, c10085x);
        linkedHashMap.put(c19966h.mo26494b(InterfaceC21544k.class), c10085x);
        return linkedHashMap;
    }
}
