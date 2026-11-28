package com.apple.android.music.mediaapi.repository;

import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Meta$$serializer;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Relationship$$serializer;
import dk.InterfaceC18177e;
import fk.C18523L;
import fk.C18558k0;
import fk.C18566o0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 $2\u00020\u0001:\u0002%$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B;\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0002\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016R6\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\u0018\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000b\u0010\u001e\u0012\u0004\b#\u0010\u0003\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006&"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/ConcertHubResults;", "", "<init>", "()V", "", "seen0", "", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "containers", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/ConcertHubResults;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/Map;", "getContainers", "()Ljava/util/Map;", "setContainers", "(Ljava/util/Map;)V", "getContainers$annotations", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "getMeta", "()Lcom/apple/android/music/mediaapi/models/internals/Meta;", "setMeta", "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "getMeta$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class ConcertHubResults {
    private Map<String, Relationship> containers;
    private Meta meta;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {new C18523L(C18566o0.f59891a, Relationship$$serializer.INSTANCE), null};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/ConcertHubResults$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/ConcertHubResults;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<ConcertHubResults> serializer() {
            return ConcertHubResults$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public ConcertHubResults() {
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(ConcertHubResults self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.containers != null) {
            output.mo3434Z(serialDesc, 0, interfaceC10091cArr[0], self.containers);
        }
        if (!output.mo24452u0(serialDesc) && self.meta == null) {
            return;
        }
        output.mo3434Z(serialDesc, 1, Meta$$serializer.INSTANCE, self.meta);
    }

    public final Map<String, Relationship> getContainers() {
        return this.containers;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public final void setContainers(Map<String, Relationship> map) {
        this.containers = map;
    }

    public final void setMeta(Meta meta) {
        this.meta = meta;
    }

    public /* synthetic */ ConcertHubResults(int i10, Map map, Meta meta, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.containers = null;
        } else {
            this.containers = map;
        }
        if ((i10 & 2) == 0) {
            this.meta = null;
        } else {
            this.meta = meta;
        }
    }

    public static /* synthetic */ void getContainers$annotations() {
    }

    public static /* synthetic */ void getMeta$annotations() {
    }
}
