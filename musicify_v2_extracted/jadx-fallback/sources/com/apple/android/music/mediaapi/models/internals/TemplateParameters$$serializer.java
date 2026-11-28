package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/internals/TemplateParameters.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class TemplateParameters$$serializer implements fk.C<com.apple.android.music.mediaapi.models.internals.TemplateParameters> {
    public static final com.apple.android.music.mediaapi.models.internals.TemplateParameters$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.internals.TemplateParameters$$serializer r0 = new com.apple.android.music.mediaapi.models.internals.TemplateParameters$$serializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.TemplateParameters$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.mediaapi.models.internals.TemplateParameters"
            r3 = 1
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "hideBadge"
            r2 = 0
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.models.internals.TemplateParameters$$serializer.descriptor = r1
            return
    }

    private TemplateParameters$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r2 = this;
            r2 = 1
            bk.c[] r2 = new p044bk.c[r2]
            fk.h r0 = fk.C4965h.f58317a
            r1 = 0
            r2[r1] = r0
            return r2
    }

    @Override // p044bk.b
    public final com.apple.android.music.mediaapi.models.internals.TemplateParameters deserialize(ek.c r8) {
            r7 = this;
            java.lang.String r7 = "decoder"
            kotlin.jvm.internal.l.g(r8, r7)
            dk.e r7 = com.apple.android.music.mediaapi.models.internals.TemplateParameters$$serializer.descriptor
            ek.a r8 = r8.e(r7)
            r0 = 1
            r1 = 0
            r2 = r0
            r3 = r1
            r4 = r3
        L10:
            if (r2 == 0) goto L29
            int r5 = r8.v0(r7)
            r6 = -1
            if (r5 == r6) goto L27
            if (r5 != 0) goto L21
            boolean r4 = r8.K(r7, r1)
            r3 = r0
            goto L10
        L21:
            bk.k r7 = new bk.k
            r7.<init>(r5)
            throw r7
        L27:
            r2 = r1
            goto L10
        L29:
            r8.c(r7)
            com.apple.android.music.mediaapi.models.internals.TemplateParameters r7 = new com.apple.android.music.mediaapi.models.internals.TemplateParameters
            r8 = 0
            r7.<init>(r3, r4, r8)
            return r7
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.TemplateParameters r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.TemplateParameters$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.mediaapi.models.internals.TemplateParameters r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.TemplateParameters$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.mediaapi.models.internals.TemplateParameters.write$Self$SV_MediaApi_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.TemplateParameters r2 = (com.apple.android.music.mediaapi.models.internals.TemplateParameters) r2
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
