package com.apple.android.music.pushclient;

import ai.C8535l;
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
import na.C20776f;
import na.InterfaceC20772b;
import p192J0.C2434b;
import p666h5.AbstractC18874a;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/pushclient/ChannelDatabase_Impl;", "Lcom/apple/android/music/pushclient/ChannelDatabase;", "<init>", "()V", "apns-pushclient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ChannelDatabase_Impl extends ChannelDatabase {
    public ChannelDatabase_Impl() {
        C8535l.m11031b(new C2434b(this));
    }

    @Override // androidx.room.AbstractC9504w
    public final void clearAllTables() {
        performClear(false, "channel_subscriptions", "channel_checkpoints", "channel_sequence");
    }

    @Override // androidx.room.AbstractC9504w
    public final List<AbstractC18874a> createAutoMigrations(Map<InterfaceC23815d<Object>, Object> autoMigrationSpecs) {
        C19981l.m26525g(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @Override // androidx.room.AbstractC9504w
    public final C9491j createInvalidationTracker() {
        return new C9491j(this, new LinkedHashMap(), new LinkedHashMap(), "channel_subscriptions", "channel_checkpoints", "channel_sequence");
    }

    @Override // androidx.room.AbstractC9504w
    public final InterfaceC9506y createOpenDelegate() {
        return new C20776f(this);
    }

    @Override // androidx.room.AbstractC9504w
    public final Set<InterfaceC23815d<Object>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.AbstractC9504w
    public final Map<InterfaceC23815d<?>, List<InterfaceC23815d<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(C19965G.f64588a.mo26494b(InterfaceC20772b.class), C10085x.f36819a);
        return linkedHashMap;
    }
}
