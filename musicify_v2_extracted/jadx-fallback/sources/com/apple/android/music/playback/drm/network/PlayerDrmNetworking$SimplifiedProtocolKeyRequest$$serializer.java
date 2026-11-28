package com.apple.android.music.playback.drm.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/playback/drm/network/PlayerDrmNetworking.SimplifiedProtocolKeyRequest.$serializer", "Lfk/C;", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyRequest;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyRequest;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyRequest;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class PlayerDrmNetworking$SimplifiedProtocolKeyRequest$$serializer implements fk.C<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyRequest> {
    public static final com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest$$serializer r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest$$serializer
            r0.<init>()
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyRequest"
            r3 = 5
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "guid"
            r2 = 0
            r1.j(r0, r2)
            java.lang.String r0 = "adamId"
            r1.j(r0, r2)
            java.lang.String r0 = "offline"
            r1.j(r0, r2)
            java.lang.String r0 = "keyUri"
            r1.j(r0, r2)
            java.lang.String r0 = "spc"
            r1.j(r0, r2)
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest$$serializer.descriptor = r1
            return
    }

    private PlayerDrmNetworking$SimplifiedProtocolKeyRequest$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r2 = this;
            r2 = 5
            bk.c[] r2 = new p044bk.c[r2]
            fk.o0 r0 = fk.o0.f58340a
            r1 = 0
            r2[r1] = r0
            r1 = 1
            r2[r1] = r0
            r1 = 2
            r2[r1] = r0
            r1 = 3
            r2[r1] = r0
            r1 = 4
            r2[r1] = r0
            return r2
    }

    @Override // p044bk.b
    public final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyRequest deserialize(ek.c r12) {
            r11 = this;
            java.lang.String r11 = "decoder"
            kotlin.jvm.internal.l.g(r12, r11)
            dk.e r11 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest$$serializer.descriptor
            ek.a r12 = r12.e(r11)
            r0 = 1
            r1 = 0
            r2 = 0
            r4 = r1
            r5 = r2
            r6 = r5
            r7 = r6
            r8 = r7
            r9 = r8
            r2 = r0
        L15:
            if (r2 == 0) goto L56
            int r3 = r12.v0(r11)
            r10 = -1
            if (r3 == r10) goto L54
            if (r3 == 0) goto L4d
            if (r3 == r0) goto L46
            r10 = 2
            if (r3 == r10) goto L3f
            r10 = 3
            if (r3 == r10) goto L38
            r9 = 4
            if (r3 != r9) goto L32
            java.lang.String r9 = r12.M(r11, r9)
            r4 = r4 | 16
            goto L15
        L32:
            bk.k r11 = new bk.k
            r11.<init>(r3)
            throw r11
        L38:
            java.lang.String r8 = r12.M(r11, r10)
            r4 = r4 | 8
            goto L15
        L3f:
            java.lang.String r7 = r12.M(r11, r10)
            r4 = r4 | 4
            goto L15
        L46:
            java.lang.String r6 = r12.M(r11, r0)
            r4 = r4 | 2
            goto L15
        L4d:
            java.lang.String r5 = r12.M(r11, r1)
            r4 = r4 | 1
            goto L15
        L54:
            r2 = r1
            goto L15
        L56:
            r12.c(r11)
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest r3 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest
            r10 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return r3
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyRequest r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyRequest.write$Self$SV_MediaPlayback_fuseRelease(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest r2 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyRequest) r2
            r0.serialize(r1, r2)
            return
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ p044bk.c[] typeParametersSerializers() {
            r0 = this;
            bk.c<?>[] r0 = fk.C4960c0.f58308a
            return r0
    }
}
