package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002#$B7\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bBG\b\u0010\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\n\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR6\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Association;", "Ljava/io/Serializable;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entities", "", "", "", "", "idsToIndex", "<init>", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(I[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Association;Lek/b;Ldk/e;)V", "write$Self", "[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getEntities", "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setEntities", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Association implements java.io.Serializable {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final java.lang.String COLLABORATORS_ASSOCIATION_KEY = "collaborators";
    public static final com.apple.android.music.mediaapi.models.internals.Association.Companion Companion = null;
    public static final java.lang.String REACTIONS_ASSOCIATION_KEY = "reactions";
    private com.apple.android.music.mediaapi.models.MediaEntity[] entities;
    private java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> idsToIndex;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Association$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Association;", "serializer", "()Lbk/c;", "", "COLLABORATORS_ASSOCIATION_KEY", "Ljava/lang/String;", "REACTIONS_ASSOCIATION_KEY", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.Association> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.Association$$serializer r0 = com.apple.android.music.mediaapi.models.internals.Association$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.Association$Companion r0 = new com.apple.android.music.mediaapi.models.internals.Association$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.Association.Companion = r0
            fk.i0 r0 = new fk.i0
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mediaapi.models.MediaEntity> r2 = com.apple.android.music.mediaapi.models.MediaEntity.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.mediaapi.models.MediaEntity$Companion r2 = com.apple.android.music.mediaapi.models.MediaEntity.Companion
            bk.c r2 = r2.serializer()
            r0.<init>(r1, r2)
            fk.L r1 = new fk.L
            fk.o0 r2 = fk.o0.f58340a
            fk.N r3 = new fk.N
            fk.J r4 = fk.J.f58272a
            r3.<init>(r4)
            r1.<init>(r2, r3)
            r2 = 2
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r0
            r0 = 1
            r2[r0] = r1
            com.apple.android.music.mediaapi.models.internals.Association.$childSerializers = r2
            return
    }

    public Association() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public /* synthetic */ Association(int r2, com.apple.android.music.mediaapi.models.MediaEntity[] r3, java.util.Map r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.entities = r0
            goto Ld
        Lb:
            r1.entities = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.idsToIndex = r0
            return
        L14:
            r1.idsToIndex = r4
            return
    }

    public Association(com.apple.android.music.mediaapi.models.MediaEntity[] r1, java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r2) {
            r0 = this;
            r0.<init>()
            r0.entities = r1
            r0.idsToIndex = r2
            return
    }

    public /* synthetic */ Association(com.apple.android.music.mediaapi.models.MediaEntity[] r2, java.util.Map r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r1 = this;
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            r1.<init>(r2, r3)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.Association.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.Association r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.Association.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r4.entities
            if (r1 == 0) goto L15
        Ld:
            r1 = 0
            r2 = r0[r1]
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r4.entities
            r5.Z(r6, r1, r2, r3)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r1 = r4.idsToIndex
            if (r1 == 0) goto L28
        L20:
            r1 = 1
            r0 = r0[r1]
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r4 = r4.idsToIndex
            r5.Z(r6, r1, r0, r4)
        L28:
            return
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity[] getEntities() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.entities
            return r0
    }

    public final java.util.Map<java.lang.String, java.util.Set<java.lang.Integer>> getIdsToIndex() {
            r0 = this;
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r0 = r0.idsToIndex
            return r0
    }

    public final void setEntities(com.apple.android.music.mediaapi.models.MediaEntity[] r1) {
            r0 = this;
            r0.entities = r1
            return
    }

    public final void setIdsToIndex(java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r1) {
            r0 = this;
            r0.idsToIndex = r1
            return
    }
}
