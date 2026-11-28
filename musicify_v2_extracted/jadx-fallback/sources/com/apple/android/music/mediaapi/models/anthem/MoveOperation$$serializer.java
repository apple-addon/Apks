package com.apple.android.music.mediaapi.models.anthem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/anthem/MoveOperation.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class MoveOperation$$serializer implements fk.C<com.apple.android.music.mediaapi.models.anthem.MoveOperation> {
    public static final com.apple.android.music.mediaapi.models.anthem.MoveOperation$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.anthem.MoveOperation$$serializer r0 = new com.apple.android.music.mediaapi.models.anthem.MoveOperation$$serializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.anthem.MoveOperation$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "Move"
            r3 = 5
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "itemUUID"
            r2 = 0
            r1.j(r0, r2)
            java.lang.String r0 = "positionUUID"
            r1.j(r0, r2)
            java.lang.String r0 = "positionType"
            r1.j(r0, r2)
            java.lang.String r0 = "insertUUID"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "action"
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.models.anthem.MoveOperation$$serializer.descriptor = r1
            return
    }

    private MoveOperation$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r3 = this;
            fk.o0 r3 = fk.o0.f58340a
            bk.c r0 = p066ck.a.b(r3)
            r1 = 5
            bk.c[] r1 = new p044bk.c[r1]
            r2 = 0
            r1[r2] = r3
            r2 = 1
            r1[r2] = r3
            fk.J r3 = fk.J.f58272a
            r2 = 2
            r1[r2] = r3
            r2 = 3
            r1[r2] = r0
            r0 = 4
            r1[r0] = r3
            return r1
    }

    @Override // p044bk.b
    public final com.apple.android.music.mediaapi.models.anthem.MoveOperation deserialize(ek.c r12) {
            r11 = this;
            java.lang.String r11 = "decoder"
            kotlin.jvm.internal.l.g(r12, r11)
            dk.e r11 = com.apple.android.music.mediaapi.models.anthem.MoveOperation$$serializer.descriptor
            ek.a r12 = r12.e(r11)
            r0 = 1
            r1 = 0
            r2 = 0
            r4 = r1
            r7 = r4
            r9 = r7
            r5 = r2
            r6 = r5
            r8 = r6
            r2 = r0
        L15:
            if (r2 == 0) goto L5b
            int r3 = r12.v0(r11)
            r10 = -1
            if (r3 == r10) goto L59
            if (r3 == 0) goto L52
            if (r3 == r0) goto L4b
            r10 = 2
            if (r3 == r10) goto L44
            r10 = 3
            if (r3 == r10) goto L38
            r9 = 4
            if (r3 != r9) goto L32
            int r9 = r12.C(r11, r9)
            r4 = r4 | 16
            goto L15
        L32:
            bk.k r11 = new bk.k
            r11.<init>(r3)
            throw r11
        L38:
            fk.o0 r3 = fk.o0.f58340a
            java.lang.Object r3 = r12.z0(r11, r10, r3, r8)
            r8 = r3
            java.lang.String r8 = (java.lang.String) r8
            r4 = r4 | 8
            goto L15
        L44:
            int r7 = r12.C(r11, r10)
            r4 = r4 | 4
            goto L15
        L4b:
            java.lang.String r6 = r12.M(r11, r0)
            r4 = r4 | 2
            goto L15
        L52:
            java.lang.String r5 = r12.M(r11, r1)
            r4 = r4 | 1
            goto L15
        L59:
            r2 = r1
            goto L15
        L5b:
            r12.c(r11)
            com.apple.android.music.mediaapi.models.anthem.MoveOperation r3 = new com.apple.android.music.mediaapi.models.anthem.MoveOperation
            r10 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return r3
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.anthem.MoveOperation r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.anthem.MoveOperation$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.mediaapi.models.anthem.MoveOperation r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.mediaapi.models.anthem.MoveOperation$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.mediaapi.models.anthem.MoveOperation.write$Self$SV_MediaApi_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.anthem.MoveOperation r2 = (com.apple.android.music.mediaapi.models.anthem.MoveOperation) r2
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
