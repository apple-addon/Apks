package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/internals/EditorialVideo.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class EditorialVideo$$serializer implements fk.C<com.apple.android.music.mediaapi.models.internals.EditorialVideo> {
    public static final com.apple.android.music.mediaapi.models.internals.EditorialVideo$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$$serializer r0 = new com.apple.android.music.mediaapi.models.internals.EditorialVideo$$serializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.mediaapi.models.internals.EditorialVideo"
            r3 = 3
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "previewFrame"
            r2 = 0
            r1.j(r0, r2)
            java.lang.String r0 = "video"
            r1.j(r0, r2)
            java.lang.String r0 = "videoFile"
            r2 = 1
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$$serializer.descriptor = r1
            return
    }

    private EditorialVideo$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r5 = this;
            bk.c[] r5 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.access$get$childSerializers$cp()
            com.apple.android.music.mediaapi.models.internals.ArtworkSerializer r0 = com.apple.android.music.mediaapi.models.internals.ArtworkSerializer.INSTANCE
            bk.c r0 = p066ck.a.b(r0)
            fk.o0 r1 = fk.o0.f58340a
            bk.c r1 = p066ck.a.b(r1)
            r2 = 2
            r5 = r5[r2]
            bk.c r5 = p066ck.a.b(r5)
            r3 = 3
            bk.c[] r3 = new p044bk.c[r3]
            r4 = 0
            r3[r4] = r0
            r0 = 1
            r3[r0] = r1
            r3[r2] = r5
            return r3
    }

    @Override // p044bk.b
    public final com.apple.android.music.mediaapi.models.internals.EditorialVideo deserialize(ek.c r11) {
            r10 = this;
            java.lang.String r10 = "decoder"
            kotlin.jvm.internal.l.g(r11, r10)
            dk.e r10 = com.apple.android.music.mediaapi.models.internals.EditorialVideo$$serializer.descriptor
            ek.a r11 = r11.e(r10)
            bk.c[] r0 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.access$get$childSerializers$cp()
            r1 = 1
            r2 = 0
            r3 = 0
            r5 = r2
            r6 = r3
            r7 = r6
            r8 = r7
            r3 = r1
        L17:
            if (r3 == 0) goto L53
            int r4 = r11.v0(r10)
            r9 = -1
            if (r4 == r9) goto L51
            if (r4 == 0) goto L45
            if (r4 == r1) goto L39
            r9 = 2
            if (r4 != r9) goto L33
            r4 = r0[r9]
            java.lang.Object r4 = r11.z0(r10, r9, r4, r8)
            r8 = r4
            java.util.List r8 = (java.util.List) r8
            r5 = r5 | 4
            goto L17
        L33:
            bk.k r10 = new bk.k
            r10.<init>(r4)
            throw r10
        L39:
            fk.o0 r4 = fk.o0.f58340a
            java.lang.Object r4 = r11.z0(r10, r1, r4, r7)
            r7 = r4
            java.lang.String r7 = (java.lang.String) r7
            r5 = r5 | 2
            goto L17
        L45:
            com.apple.android.music.mediaapi.models.internals.ArtworkSerializer r4 = com.apple.android.music.mediaapi.models.internals.ArtworkSerializer.INSTANCE
            java.lang.Object r4 = r11.z0(r10, r2, r4, r6)
            r6 = r4
            com.apple.android.music.mediaapi.models.internals.Artwork r6 = (com.apple.android.music.mediaapi.models.internals.Artwork) r6
            r5 = r5 | 1
            goto L17
        L51:
            r3 = r2
            goto L17
        L53:
            r11.c(r10)
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r4 = new com.apple.android.music.mediaapi.models.internals.EditorialVideo
            r9 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            return r4
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.EditorialVideo$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.mediaapi.models.internals.EditorialVideo r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.EditorialVideo$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.mediaapi.models.internals.EditorialVideo.write$Self$SV_MediaApi_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r2 = (com.apple.android.music.mediaapi.models.internals.EditorialVideo) r2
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
