package com.apple.android.music.playback.drm.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/playback/drm/network/PlayerDrmNetworking.FairPlayStreamingRequest.$serializer", "Lfk/C;", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class PlayerDrmNetworking$FairPlayStreamingRequest$$serializer implements fk.C<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest> {
    public static final com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest$$serializer r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest$$serializer
            r0.<init>()
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest"
            r3 = 1
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "streaming-keys"
            r2 = 0
            r1.j(r0, r2)
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest$$serializer.descriptor = r1
            return
    }

    private PlayerDrmNetworking$FairPlayStreamingRequest$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r2 = this;
            bk.c[] r2 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest.access$get$childSerializers$cp()
            r0 = 0
            r2 = r2[r0]
            r1 = 1
            bk.c[] r1 = new p044bk.c[r1]
            r1[r0] = r2
            return r1
    }

    @Override // p044bk.b
    public final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest deserialize(ek.c r10) {
            r9 = this;
            java.lang.String r9 = "decoder"
            kotlin.jvm.internal.l.g(r10, r9)
            dk.e r9 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest$$serializer.descriptor
            ek.a r10 = r10.e(r9)
            bk.c[] r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest.access$get$childSerializers$cp()
            r1 = 1
            r2 = 0
            r3 = 0
            r4 = r1
            r5 = r2
            r6 = r3
        L15:
            if (r4 == 0) goto L33
            int r7 = r10.v0(r9)
            r8 = -1
            if (r7 == r8) goto L31
            if (r7 != 0) goto L2b
            r5 = r0[r2]
            java.lang.Object r5 = r10.i0(r9, r2, r5, r6)
            r6 = r5
            java.util.List r6 = (java.util.List) r6
            r5 = r1
            goto L15
        L2b:
            bk.k r9 = new bk.k
            r9.<init>(r7)
            throw r9
        L31:
            r4 = r2
            goto L15
        L33:
            r10.c(r9)
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest r9 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest
            r9.<init>(r5, r6, r3)
            return r9
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest.write$Self$SV_MediaPlayback_fuseRelease(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest r2 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest) r2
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
