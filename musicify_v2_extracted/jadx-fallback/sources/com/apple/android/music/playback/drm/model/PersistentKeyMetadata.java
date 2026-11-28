package com.apple.android.music.playback.drm.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000276Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fBk\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001cJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001cJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001cJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001cJp\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u001cJ\u0010\u0010'\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u001cR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010-\u001a\u0004\b/\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b0\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b1\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b2\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b3\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b4\u0010\u001cR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b5\u0010\u001c¨\u00068"}, d2 = {"Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;", "", "", "storeId", "keyUri", "keyFormat", "keyFormatVersion", "keyServerUri", "keyCertUri", "keyServerProtocolType", "prefetchKeyUri", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStoreId", "getKeyUri", "getKeyFormat", "getKeyFormatVersion", "getKeyServerUri", "getKeyCertUri", "getKeyServerProtocolType", "getPrefetchKeyUri", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class PersistentKeyMetadata {
    public static final com.apple.android.music.playback.drm.model.PersistentKeyMetadata.Companion Companion = null;
    private final java.lang.String keyCertUri;
    private final java.lang.String keyFormat;
    private final java.lang.String keyFormatVersion;
    private final java.lang.String keyServerProtocolType;
    private final java.lang.String keyServerUri;
    private final java.lang.String keyUri;
    private final java.lang.String prefetchKeyUri;
    private final java.lang.String storeId;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.playback.drm.model.PersistentKeyMetadata> serializer() {
                r0 = this;
                com.apple.android.music.playback.drm.model.PersistentKeyMetadata$$serializer r0 = com.apple.android.music.playback.drm.model.PersistentKeyMetadata$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.playback.drm.model.PersistentKeyMetadata$Companion r0 = new com.apple.android.music.playback.drm.model.PersistentKeyMetadata$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.drm.model.PersistentKeyMetadata.Companion = r0
            return
    }

    public PersistentKeyMetadata() {
            r11 = this;
            r9 = 255(0xff, float:3.57E-43)
            r10 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r0 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public /* synthetic */ PersistentKeyMetadata(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, fk.k0 r11) {
            r1 = this;
            r1.<init>()
            r11 = r2 & 1
            r0 = 0
            if (r11 != 0) goto Lb
            r1.storeId = r0
            goto Ld
        Lb:
            r1.storeId = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.keyUri = r0
            goto L16
        L14:
            r1.keyUri = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1.keyFormat = r0
            goto L1f
        L1d:
            r1.keyFormat = r5
        L1f:
            r3 = r2 & 8
            if (r3 != 0) goto L26
            r1.keyFormatVersion = r0
            goto L28
        L26:
            r1.keyFormatVersion = r6
        L28:
            r3 = r2 & 16
            if (r3 != 0) goto L2f
            r1.keyServerUri = r0
            goto L31
        L2f:
            r1.keyServerUri = r7
        L31:
            r3 = r2 & 32
            if (r3 != 0) goto L38
            r1.keyCertUri = r0
            goto L3a
        L38:
            r1.keyCertUri = r8
        L3a:
            r3 = r2 & 64
            if (r3 != 0) goto L41
            r1.keyServerProtocolType = r0
            goto L43
        L41:
            r1.keyServerProtocolType = r9
        L43:
            r2 = r2 & 128(0x80, float:1.8E-43)
            if (r2 != 0) goto L4a
            r1.prefetchKeyUri = r0
            return
        L4a:
            r1.prefetchKeyUri = r10
            return
    }

    public PersistentKeyMetadata(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
            r0 = this;
            r0.<init>()
            r0.storeId = r1
            r0.keyUri = r2
            r0.keyFormat = r3
            r0.keyFormatVersion = r4
            r0.keyServerUri = r5
            r0.keyCertUri = r6
            r0.keyServerProtocolType = r7
            r0.prefetchKeyUri = r8
            return
    }

    public /* synthetic */ PersistentKeyMetadata(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10, kotlin.jvm.internal.C5263g r11) {
            r1 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L6
            r2 = r0
        L6:
            r11 = r10 & 2
            if (r11 == 0) goto Lb
            r3 = r0
        Lb:
            r11 = r10 & 4
            if (r11 == 0) goto L10
            r4 = r0
        L10:
            r11 = r10 & 8
            if (r11 == 0) goto L15
            r5 = r0
        L15:
            r11 = r10 & 16
            if (r11 == 0) goto L1a
            r6 = r0
        L1a:
            r11 = r10 & 32
            if (r11 == 0) goto L1f
            r7 = r0
        L1f:
            r11 = r10 & 64
            if (r11 == 0) goto L24
            r8 = r0
        L24:
            r10 = r10 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L29
            r9 = r0
        L29:
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public static /* synthetic */ com.apple.android.music.playback.drm.model.PersistentKeyMetadata copy$default(com.apple.android.music.playback.drm.model.PersistentKeyMetadata r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, int r9, java.lang.Object r10) {
            r10 = r9 & 1
            if (r10 == 0) goto L6
            java.lang.String r1 = r0.storeId
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lc
            java.lang.String r2 = r0.keyUri
        Lc:
            r10 = r9 & 4
            if (r10 == 0) goto L12
            java.lang.String r3 = r0.keyFormat
        L12:
            r10 = r9 & 8
            if (r10 == 0) goto L18
            java.lang.String r4 = r0.keyFormatVersion
        L18:
            r10 = r9 & 16
            if (r10 == 0) goto L1e
            java.lang.String r5 = r0.keyServerUri
        L1e:
            r10 = r9 & 32
            if (r10 == 0) goto L24
            java.lang.String r6 = r0.keyCertUri
        L24:
            r10 = r9 & 64
            if (r10 == 0) goto L2a
            java.lang.String r7 = r0.keyServerProtocolType
        L2a:
            r9 = r9 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L30
            java.lang.String r8 = r0.prefetchKeyUri
        L30:
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            r2 = r0
            com.apple.android.music.playback.drm.model.PersistentKeyMetadata r0 = r2.copy(r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(com.apple.android.music.playback.drm.model.PersistentKeyMetadata r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r3.storeId
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.storeId
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.String r0 = r3.keyUri
            if (r0 == 0) goto L26
        L1e:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.keyUri
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L26:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2d
            goto L31
        L2d:
            java.lang.String r0 = r3.keyFormat
            if (r0 == 0) goto L39
        L31:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.keyFormat
            r2 = 2
            r4.Z(r5, r2, r0, r1)
        L39:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L40
            goto L44
        L40:
            java.lang.String r0 = r3.keyFormatVersion
            if (r0 == 0) goto L4c
        L44:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.keyFormatVersion
            r2 = 3
            r4.Z(r5, r2, r0, r1)
        L4c:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L53
            goto L57
        L53:
            java.lang.String r0 = r3.keyServerUri
            if (r0 == 0) goto L5f
        L57:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.keyServerUri
            r2 = 4
            r4.Z(r5, r2, r0, r1)
        L5f:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L66
            goto L6a
        L66:
            java.lang.String r0 = r3.keyCertUri
            if (r0 == 0) goto L72
        L6a:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.keyCertUri
            r2 = 5
            r4.Z(r5, r2, r0, r1)
        L72:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L79
            goto L7d
        L79:
            java.lang.String r0 = r3.keyServerProtocolType
            if (r0 == 0) goto L85
        L7d:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.keyServerProtocolType
            r2 = 6
            r4.Z(r5, r2, r0, r1)
        L85:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L8c
            goto L90
        L8c:
            java.lang.String r0 = r3.prefetchKeyUri
            if (r0 == 0) goto L98
        L90:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r3 = r3.prefetchKeyUri
            r1 = 7
            r4.Z(r5, r1, r0, r3)
        L98:
            return
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.storeId
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.keyUri
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.keyFormat
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.keyFormatVersion
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.keyServerUri
            return r0
    }

    public final java.lang.String component6() {
            r0 = this;
            java.lang.String r0 = r0.keyCertUri
            return r0
    }

    public final java.lang.String component7() {
            r0 = this;
            java.lang.String r0 = r0.keyServerProtocolType
            return r0
    }

    public final java.lang.String component8() {
            r0 = this;
            java.lang.String r0 = r0.prefetchKeyUri
            return r0
    }

    public final com.apple.android.music.playback.drm.model.PersistentKeyMetadata copy(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
            r0 = this;
            com.apple.android.music.playback.drm.model.PersistentKeyMetadata r0 = new com.apple.android.music.playback.drm.model.PersistentKeyMetadata
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.playback.drm.model.PersistentKeyMetadata
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.drm.model.PersistentKeyMetadata r5 = (com.apple.android.music.playback.drm.model.PersistentKeyMetadata) r5
            java.lang.String r1 = r4.storeId
            java.lang.String r3 = r5.storeId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.keyUri
            java.lang.String r3 = r5.keyUri
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.keyFormat
            java.lang.String r3 = r5.keyFormat
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.keyFormatVersion
            java.lang.String r3 = r5.keyFormatVersion
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r1 = r4.keyServerUri
            java.lang.String r3 = r5.keyServerUri
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.String r1 = r4.keyCertUri
            java.lang.String r3 = r5.keyCertUri
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.lang.String r1 = r4.keyServerProtocolType
            java.lang.String r3 = r5.keyServerProtocolType
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            java.lang.String r4 = r4.prefetchKeyUri
            java.lang.String r5 = r5.prefetchKeyUri
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L64
            return r2
        L64:
            return r0
    }

    public final java.lang.String getKeyCertUri() {
            r0 = this;
            java.lang.String r0 = r0.keyCertUri
            return r0
    }

    public final java.lang.String getKeyFormat() {
            r0 = this;
            java.lang.String r0 = r0.keyFormat
            return r0
    }

    public final java.lang.String getKeyFormatVersion() {
            r0 = this;
            java.lang.String r0 = r0.keyFormatVersion
            return r0
    }

    public final java.lang.String getKeyServerProtocolType() {
            r0 = this;
            java.lang.String r0 = r0.keyServerProtocolType
            return r0
    }

    public final java.lang.String getKeyServerUri() {
            r0 = this;
            java.lang.String r0 = r0.keyServerUri
            return r0
    }

    public final java.lang.String getKeyUri() {
            r0 = this;
            java.lang.String r0 = r0.keyUri
            return r0
    }

    public final java.lang.String getPrefetchKeyUri() {
            r0 = this;
            java.lang.String r0 = r0.prefetchKeyUri
            return r0
    }

    public final java.lang.String getStoreId() {
            r0 = this;
            java.lang.String r0 = r0.storeId
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.storeId
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r3.keyUri
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.keyFormat
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.keyFormatVersion
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.keyServerUri
            if (r2 != 0) goto L3a
            r2 = r1
            goto L3e
        L3a:
            int r2 = r2.hashCode()
        L3e:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.keyCertUri
            if (r2 != 0) goto L47
            r2 = r1
            goto L4b
        L47:
            int r2 = r2.hashCode()
        L4b:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.keyServerProtocolType
            if (r2 != 0) goto L54
            r2 = r1
            goto L58
        L54:
            int r2 = r2.hashCode()
        L58:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r3 = r3.prefetchKeyUri
            if (r3 != 0) goto L60
            goto L64
        L60:
            int r1 = r3.hashCode()
        L64:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r10 = this;
            java.lang.String r0 = r10.storeId
            java.lang.String r1 = r10.keyUri
            java.lang.String r2 = r10.keyFormat
            java.lang.String r3 = r10.keyFormatVersion
            java.lang.String r4 = r10.keyServerUri
            java.lang.String r5 = r10.keyCertUri
            java.lang.String r6 = r10.keyServerProtocolType
            java.lang.String r10 = r10.prefetchKeyUri
            java.lang.String r7 = "PersistentKeyMetadata(storeId="
            java.lang.String r8 = ", keyUri="
            java.lang.String r9 = ", keyFormat="
            java.lang.StringBuilder r0 = A6.m.b(r7, r0, r8, r1, r9)
            java.lang.String r1 = ", keyFormatVersion="
            java.lang.String r7 = ", keyServerUri="
            G4.A.c(r0, r2, r1, r3, r7)
            java.lang.String r1 = ", keyCertUri="
            java.lang.String r2 = ", keyServerProtocolType="
            G4.A.c(r0, r4, r1, r5, r2)
            java.lang.String r1 = ", prefetchKeyUri="
            java.lang.String r2 = ")"
            java.lang.String r10 = I3.C1283d.e(r0, r6, r1, r10, r2)
            return r10
    }
}
