package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/internals/HighlightReel.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class HighlightReel$$serializer implements fk.C<com.apple.android.music.mediaapi.models.internals.HighlightReel> {
    public static final com.apple.android.music.mediaapi.models.internals.HighlightReel$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.internals.HighlightReel$$serializer r0 = new com.apple.android.music.mediaapi.models.internals.HighlightReel$$serializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.HighlightReel$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.mediaapi.models.internals.HighlightReel"
            r3 = 4
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "title"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "ctaTitle"
            r1.j(r0, r2)
            java.lang.String r0 = "url"
            r1.j(r0, r2)
            java.lang.String r0 = "artwork"
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.models.internals.HighlightReel$$serializer.descriptor = r1
            return
    }

    private HighlightReel$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r6 = this;
            bk.c[] r6 = com.apple.android.music.mediaapi.models.internals.HighlightReel.access$get$childSerializers$cp()
            fk.o0 r0 = fk.o0.f58340a
            bk.c r1 = p066ck.a.b(r0)
            bk.c r2 = p066ck.a.b(r0)
            bk.c r0 = p066ck.a.b(r0)
            r3 = 3
            r6 = r6[r3]
            bk.c r6 = p066ck.a.b(r6)
            r4 = 4
            bk.c[] r4 = new p044bk.c[r4]
            r5 = 0
            r4[r5] = r1
            r1 = 1
            r4[r1] = r2
            r1 = 2
            r4[r1] = r0
            r4[r3] = r6
            return r4
    }

    @Override // p044bk.b
    public final com.apple.android.music.mediaapi.models.internals.HighlightReel deserialize(ek.c r12) {
            r11 = this;
            java.lang.String r11 = "decoder"
            kotlin.jvm.internal.l.g(r12, r11)
            dk.e r11 = com.apple.android.music.mediaapi.models.internals.HighlightReel$$serializer.descriptor
            ek.a r12 = r12.e(r11)
            bk.c[] r0 = com.apple.android.music.mediaapi.models.internals.HighlightReel.access$get$childSerializers$cp()
            r1 = 1
            r2 = 0
            r3 = 0
            r5 = r2
            r6 = r3
            r7 = r6
            r8 = r7
            r9 = r8
            r3 = r1
        L18:
            if (r3 == 0) goto L63
            int r4 = r12.v0(r11)
            r10 = -1
            if (r4 == r10) goto L61
            if (r4 == 0) goto L55
            if (r4 == r1) goto L49
            r10 = 2
            if (r4 == r10) goto L3d
            r10 = 3
            if (r4 != r10) goto L37
            r4 = r0[r10]
            java.lang.Object r4 = r12.z0(r11, r10, r4, r9)
            r9 = r4
            java.util.Map r9 = (java.util.Map) r9
            r5 = r5 | 8
            goto L18
        L37:
            bk.k r11 = new bk.k
            r11.<init>(r4)
            throw r11
        L3d:
            fk.o0 r4 = fk.o0.f58340a
            java.lang.Object r4 = r12.z0(r11, r10, r4, r8)
            r8 = r4
            java.lang.String r8 = (java.lang.String) r8
            r5 = r5 | 4
            goto L18
        L49:
            fk.o0 r4 = fk.o0.f58340a
            java.lang.Object r4 = r12.z0(r11, r1, r4, r7)
            r7 = r4
            java.lang.String r7 = (java.lang.String) r7
            r5 = r5 | 2
            goto L18
        L55:
            fk.o0 r4 = fk.o0.f58340a
            java.lang.Object r4 = r12.z0(r11, r2, r4, r6)
            r6 = r4
            java.lang.String r6 = (java.lang.String) r6
            r5 = r5 | 1
            goto L18
        L61:
            r3 = r2
            goto L18
        L63:
            r12.c(r11)
            com.apple.android.music.mediaapi.models.internals.HighlightReel r4 = new com.apple.android.music.mediaapi.models.internals.HighlightReel
            r10 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return r4
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.HighlightReel r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.HighlightReel$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.mediaapi.models.internals.HighlightReel r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.HighlightReel$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.mediaapi.models.internals.HighlightReel.write$Self$SV_MediaApi_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.HighlightReel r2 = (com.apple.android.music.mediaapi.models.internals.HighlightReel) r2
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
