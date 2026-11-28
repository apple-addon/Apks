package com.apple.android.music.pushclient;

import J0.b;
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
import na.f;
import p020ai.l;
import p042bi.x;
import p157h5.a;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/pushclient/ChannelDatabase_Impl;", "Lcom/apple/android/music/pushclient/ChannelDatabase;", "<init>", "()V", "apns-pushclient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChannelDatabase_Impl extends ChannelDatabase {
    public ChannelDatabase_Impl() {
        l.b(new b(this));
    }

    @Override // androidx.room.w
    public final void clearAllTables() {
        performClear(false, "channel_subscriptions", "channel_checkpoints", "channel_sequence");
    }

    @Override // androidx.room.w
    public final List<a> createAutoMigrations(Map<d<Object>, Object> autoMigrationSpecs) {
        kotlin.jvm.internal.l.g(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @Override // androidx.room.w
    public final C2976j createInvalidationTracker() {
        return new C2976j(this, new LinkedHashMap(), new LinkedHashMap(), "channel_subscriptions", "channel_checkpoints", "channel_sequence");
    }

    @Override // androidx.room.w
    public final y createOpenDelegate() {
        return new f(this);
    }

    @Override // androidx.room.w
    public final Set<d<Object>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.w
    public final Map<d<?>, List<d<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(G.f62970a.b(na.b.class), x.f36258a);
        return linkedHashMap;
    }
}
