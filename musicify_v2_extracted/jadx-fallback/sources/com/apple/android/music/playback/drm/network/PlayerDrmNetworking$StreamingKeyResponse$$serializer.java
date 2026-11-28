package com.apple.android.music.playback.drm.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/playback/drm/network/PlayerDrmNetworking.StreamingKeyResponse.$serializer", "Lfk/C;", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class PlayerDrmNetworking$StreamingKeyResponse$$serializer implements fk.C<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse> {
    public static final com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse$$serializer r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse$$serializer
            r0.<init>()
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse"
            r3 = 4
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "id"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "ckc"
            r1.j(r0, r2)
            java.lang.String r0 = "status"
            r1.j(r0, r2)
            java.lang.String r0 = "event"
            r1.j(r0, r2)
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyResponse$$serializer$annotationImpl$kotlinx_serialization_json_JsonIgnoreUnknownKeys$0 r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyResponse$$serializer$annotationImpl$kotlinx_serialization_json_JsonIgnoreUnknownKeys$0
            r0.<init>()
            r1.l(r0)
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse$$serializer.descriptor = r1
            return
    }

    private PlayerDrmNetworking$StreamingKeyResponse$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r3 = this;
            r3 = 4
            bk.c[] r3 = new p044bk.c[r3]
            fk.J r0 = fk.J.f58272a
            r1 = 0
            r3[r1] = r0
            fk.o0 r1 = fk.o0.f58340a
            r2 = 1
            r3[r2] = r1
            r2 = 2
            r3[r2] = r0
            r0 = 3
            r3[r0] = r1
            return r3
    }

    @Override // p044bk.b
    public final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse deserialize(ek.c r11) {
            r10 = this;
            java.lang.String r10 = "decoder"
            kotlin.jvm.internal.l.g(r11, r10)
            dk.e r10 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse$$serializer.descriptor
            ek.a r11 = r11.e(r10)
            r0 = 1
            r1 = 0
            r2 = 0
            r4 = r1
            r5 = r4
            r7 = r5
            r6 = r2
            r8 = r6
            r2 = r0
        L14:
            if (r2 == 0) goto L4b
            int r3 = r11.v0(r10)
            r9 = -1
            if (r3 == r9) goto L49
            if (r3 == 0) goto L42
            if (r3 == r0) goto L3b
            r9 = 2
            if (r3 == r9) goto L34
            r8 = 3
            if (r3 != r8) goto L2e
            java.lang.String r8 = r11.M(r10, r8)
            r4 = r4 | 8
            goto L14
        L2e:
            bk.k r10 = new bk.k
            r10.<init>(r3)
            throw r10
        L34:
            int r7 = r11.C(r10, r9)
            r4 = r4 | 4
            goto L14
        L3b:
            java.lang.String r6 = r11.M(r10, r0)
            r4 = r4 | 2
            goto L14
        L42:
            int r5 = r11.C(r10, r1)
            r4 = r4 | 1
            goto L14
        L49:
            r2 = r1
            goto L14
        L4b:
            r11.c(r10)
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse r3 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse
            r9 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r3
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse.write$Self$SV_MediaPlayback_fuseRelease(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse r2 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse) r2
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
