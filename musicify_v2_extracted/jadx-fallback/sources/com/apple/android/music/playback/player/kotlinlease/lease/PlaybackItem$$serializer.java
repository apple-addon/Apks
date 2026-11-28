package com.apple.android.music.playback.player.kotlinlease.lease;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem.$serializer", "Lfk/C;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class PlaybackItem$$serializer implements fk.C<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem> {
    public static final com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem$$serializer r0 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem$$serializer
            r0.<init>()
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem"
            r3 = 12
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "audioTraits"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "assets"
            r1.j(r0, r2)
            java.lang.String r0 = "hls-key-cert-url"
            r1.j(r0, r2)
            java.lang.String r0 = "hls-key-server-url"
            r1.j(r0, r2)
            java.lang.String r0 = "hls-playlist-url"
            r1.j(r0, r2)
            java.lang.String r0 = "is-itunes-stream"
            r1.j(r0, r2)
            java.lang.String r0 = "key-server-protocol-type"
            r1.j(r0, r2)
            java.lang.String r0 = "key-sever-protocol-type"
            r1.j(r0, r2)
            java.lang.String r0 = "mp-hls-key-cert-url"
            r1.j(r0, r2)
            java.lang.String r0 = "mp-hls-key-server-url"
            r1.j(r0, r2)
            java.lang.String r0 = "mp-hls-playlist-url"
            r1.j(r0, r2)
            java.lang.String r0 = "songId"
            r2 = 0
            r1.j(r0, r2)
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem$$serializer$annotationImpl$kotlinx_serialization_json_JsonIgnoreUnknownKeys$0 r0 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem$$serializer$annotationImpl$kotlinx_serialization_json_JsonIgnoreUnknownKeys$0
            r0.<init>()
            r1.l(r0)
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem$$serializer.descriptor = r1
            return
    }

    private PlaybackItem$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r13 = this;
            bk.c[] r13 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem.access$get$childSerializers$cp()
            r0 = 0
            r1 = r13[r0]
            bk.c r1 = p066ck.a.b(r1)
            r2 = 1
            r13 = r13[r2]
            bk.c r13 = p066ck.a.b(r13)
            fk.o0 r3 = fk.o0.f58340a
            bk.c r4 = p066ck.a.b(r3)
            bk.c r5 = p066ck.a.b(r3)
            bk.c r6 = p066ck.a.b(r3)
            fk.h r7 = fk.C4965h.f58317a
            bk.c r7 = p066ck.a.b(r7)
            bk.c r8 = p066ck.a.b(r3)
            bk.c r9 = p066ck.a.b(r3)
            bk.c r10 = p066ck.a.b(r3)
            bk.c r11 = p066ck.a.b(r3)
            bk.c r3 = p066ck.a.b(r3)
            r12 = 12
            bk.c[] r12 = new p044bk.c[r12]
            r12[r0] = r1
            r12[r2] = r13
            r13 = 2
            r12[r13] = r4
            r13 = 3
            r12[r13] = r5
            r13 = 4
            r12[r13] = r6
            r13 = 5
            r12[r13] = r7
            r13 = 6
            r12[r13] = r8
            r13 = 7
            r12[r13] = r9
            r13 = 8
            r12[r13] = r10
            r13 = 9
            r12[r13] = r11
            r13 = 10
            r12[r13] = r3
            fk.S r13 = fk.S.f58280a
            r0 = 11
            r12[r0] = r13
            return r12
    }

    @Override // p044bk.b
    public final com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem deserialize(ek.c r25) {
            r24 = this;
            r0 = r25
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.e r1 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem$$serializer.descriptor
            ek.a r0 = r0.e(r1)
            bk.c[] r2 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem.access$get$childSerializers$cp()
            r5 = 0
            r6 = 0
            r8 = r5
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r21 = r6
            r24 = 0
            r4 = 0
            r16 = 1
            r6 = r15
            r7 = r6
        L25:
            if (r16 == 0) goto Lf5
            r25 = 1
            int r3 = r0.v0(r1)
            switch(r3) {
                case -1: goto Lef;
                case 0: goto Ldc;
                case 1: goto Lcb;
                case 2: goto Lbc;
                case 3: goto Lad;
                case 4: goto L9e;
                case 5: goto L8f;
                case 6: goto L80;
                case 7: goto L71;
                case 8: goto L61;
                case 9: goto L51;
                case 10: goto L3f;
                case 11: goto L36;
                default: goto L30;
            }
        L30:
            bk.k r0 = new bk.k
            r0.<init>(r3)
            throw r0
        L36:
            r3 = 11
            long r21 = r0.C0(r1, r3)
            r4 = r4 | 2048(0x800, float:2.87E-42)
            goto L25
        L3f:
            fk.o0 r3 = fk.o0.f58340a
            r17 = r2
            r2 = 10
            java.lang.Object r2 = r0.z0(r1, r2, r3, r9)
            r9 = r2
            java.lang.String r9 = (java.lang.String) r9
            r4 = r4 | 1024(0x400, float:1.435E-42)
        L4e:
            r2 = r17
            goto L25
        L51:
            r17 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 9
            java.lang.Object r2 = r0.z0(r1, r3, r2, r8)
            r8 = r2
            java.lang.String r8 = (java.lang.String) r8
            r4 = r4 | 512(0x200, float:7.17E-43)
            goto L4e
        L61:
            r17 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 8
            java.lang.Object r2 = r0.z0(r1, r3, r2, r7)
            r7 = r2
            java.lang.String r7 = (java.lang.String) r7
            r4 = r4 | 256(0x100, float:3.59E-43)
            goto L4e
        L71:
            r17 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 7
            java.lang.Object r2 = r0.z0(r1, r3, r2, r6)
            r6 = r2
            java.lang.String r6 = (java.lang.String) r6
            r4 = r4 | 128(0x80, float:1.8E-43)
            goto L4e
        L80:
            r17 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 6
            java.lang.Object r2 = r0.z0(r1, r3, r2, r5)
            r5 = r2
            java.lang.String r5 = (java.lang.String) r5
            r4 = r4 | 64
            goto L4e
        L8f:
            r17 = r2
            fk.h r2 = fk.C4965h.f58317a
            r3 = 5
            java.lang.Object r2 = r0.z0(r1, r3, r2, r15)
            r15 = r2
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            r4 = r4 | 32
            goto L4e
        L9e:
            r17 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 4
            java.lang.Object r2 = r0.z0(r1, r3, r2, r14)
            r14 = r2
            java.lang.String r14 = (java.lang.String) r14
            r4 = r4 | 16
            goto L4e
        Lad:
            r17 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 3
            java.lang.Object r2 = r0.z0(r1, r3, r2, r13)
            r13 = r2
            java.lang.String r13 = (java.lang.String) r13
            r4 = r4 | 8
            goto L4e
        Lbc:
            r17 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 2
            java.lang.Object r2 = r0.z0(r1, r3, r2, r12)
            r12 = r2
            java.lang.String r12 = (java.lang.String) r12
            r4 = r4 | 4
            goto L4e
        Lcb:
            r17 = r2
            r2 = r17[r25]
            r3 = r25
            java.lang.Object r2 = r0.z0(r1, r3, r2, r11)
            r11 = r2
            java.util.List r11 = (java.util.List) r11
            r4 = r4 | 2
            goto L4e
        Ldc:
            r3 = r25
            r17 = r2
            r2 = r17[r24]
            r3 = r24
            java.lang.Object r2 = r0.z0(r1, r3, r2, r10)
            r10 = r2
            java.util.List r10 = (java.util.List) r10
            r4 = r4 | 1
            goto L4e
        Lef:
            r3 = r24
            r16 = r24
            goto L25
        Lf5:
            r0.c(r1)
            r19 = r8
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem r8 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem
            r23 = 0
            r16 = r5
            r17 = r6
            r18 = r7
            r20 = r9
            r9 = r4
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r23)
            return r8
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem.write$Self$SV_MediaPlayback_fuseRelease(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem r2 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem) r2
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
