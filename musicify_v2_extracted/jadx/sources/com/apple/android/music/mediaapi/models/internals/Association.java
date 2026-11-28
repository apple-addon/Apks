package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.mediaapi.models.MediaEntity;
import ek.b;
import fk.J;
import fk.L;
import fk.N;
import fk.i0;
import fk.k0;
import fk.o0;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.G;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002#$B7\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bBG\b\u0010\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\n\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR6\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Association;", "Ljava/io/Serializable;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entities", "", "", "", "", "idsToIndex", "<init>", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(I[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Association;Lek/b;Ldk/e;)V", "write$Self", "[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getEntities", "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setEntities", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class Association implements Serializable {
    public static final String COLLABORATORS_ASSOCIATION_KEY = "collaborators";
    public static final String REACTIONS_ASSOCIATION_KEY = "reactions";
    private MediaEntity[] entities;
    private Map<String, ? extends Set<Integer>> idsToIndex;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final c<Object>[] $childSerializers = {new i0(G.f62970a.b(MediaEntity.class), MediaEntity.INSTANCE.serializer()), new L(o0.f58340a, new N(J.f58272a))};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Association$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Association;", "serializer", "()Lbk/c;", "", "COLLABORATORS_ASSOCIATION_KEY", "Ljava/lang/String;", "REACTIONS_ASSOCIATION_KEY", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final c<Association> serializer() {
            return Association$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Association() {
        this((MediaEntity[]) null, (Map) (0 == true ? 1 : 0), 3, (C5263g) (0 == true ? 1 : 0));
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Association self, b output, e serialDesc) {
        c<Object>[] cVarArr = $childSerializers;
        if (output.u0(serialDesc) || self.entities != null) {
            output.Z(serialDesc, 0, cVarArr[0], self.entities);
        }
        if (!output.u0(serialDesc) && self.idsToIndex == null) {
            return;
        }
        output.Z(serialDesc, 1, cVarArr[1], self.idsToIndex);
    }

    public final MediaEntity[] getEntities() {
        return this.entities;
    }

    public final Map<String, Set<Integer>> getIdsToIndex() {
        return this.idsToIndex;
    }

    public final void setEntities(MediaEntity[] mediaEntityArr) {
        this.entities = mediaEntityArr;
    }

    public final void setIdsToIndex(Map<String, ? extends Set<Integer>> map) {
        this.idsToIndex = map;
    }

    public /* synthetic */ Association(int i10, MediaEntity[] mediaEntityArr, Map map, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.entities = null;
        } else {
            this.entities = mediaEntityArr;
        }
        if ((i10 & 2) == 0) {
            this.idsToIndex = null;
        } else {
            this.idsToIndex = map;
        }
    }

    public Association(MediaEntity[] mediaEntityArr, Map<String, ? extends Set<Integer>> map) {
        this.entities = mediaEntityArr;
        this.idsToIndex = map;
    }

    public /* synthetic */ Association(MediaEntity[] mediaEntityArr, Map map, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? null : mediaEntityArr, (i10 & 2) != 0 ? null : map);
    }
}
