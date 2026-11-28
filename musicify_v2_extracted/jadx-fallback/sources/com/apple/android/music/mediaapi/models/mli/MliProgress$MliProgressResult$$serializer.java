package com.apple.android.music.mediaapi.models.mli;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/mli/MliProgress.MliProgressResult.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class MliProgress$MliProgressResult$$serializer implements fk.C<com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult> {
    public static final com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult$$serializer r0 = new com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult$$serializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult"
            r3 = 9
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "progress"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "nextRefreshInSeconds"
            r1.j(r0, r2)
            java.lang.String r0 = "title"
            r1.j(r0, r2)
            java.lang.String r0 = "subtitle"
            r1.j(r0, r2)
            java.lang.String r0 = "actionString"
            r1.j(r0, r2)
            java.lang.String r0 = "action"
            r1.j(r0, r2)
            java.lang.String r0 = "itemsToReview"
            r1.j(r0, r2)
            java.lang.String r0 = "dismissTitle"
            r1.j(r0, r2)
            java.lang.String r0 = "dismissSubtitle"
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult$$serializer.descriptor = r1
            return
    }

    private MliProgress$MliProgressResult$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r9 = this;
            bk.c[] r9 = com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult.access$get$childSerializers$cp()
            fk.J r0 = fk.J.f58272a
            bk.c r0 = p066ck.a.b(r0)
            fk.o0 r1 = fk.o0.f58340a
            r2 = 5
            r9 = r9[r2]
            bk.c r9 = p066ck.a.b(r9)
            com.apple.android.music.mediaapi.models.mli.MliProgress$ReviewItems$$serializer r3 = com.apple.android.music.mediaapi.models.mli.MliProgress$ReviewItems$$serializer.INSTANCE
            bk.c r3 = p066ck.a.b(r3)
            bk.c r4 = p066ck.a.b(r1)
            bk.c r5 = p066ck.a.b(r1)
            r6 = 9
            bk.c[] r6 = new p044bk.c[r6]
            fk.B r7 = fk.B.f58260a
            r8 = 0
            r6[r8] = r7
            r7 = 1
            r6[r7] = r0
            r0 = 2
            r6[r0] = r1
            r0 = 3
            r6[r0] = r1
            r0 = 4
            r6[r0] = r1
            r6[r2] = r9
            r9 = 6
            r6[r9] = r3
            r9 = 7
            r6[r9] = r4
            r9 = 8
            r6[r9] = r5
            return r6
    }

    @Override // p044bk.b
    public final com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult deserialize(ek.c r20) {
            r19 = this;
            r0 = r20
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.e r1 = com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult$$serializer.descriptor
            ek.a r0 = r0.e(r1)
            bk.c[] r2 = com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult.access$get$childSerializers$cp()
            r5 = 0
            r6 = 0
            r10 = r5
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r9 = r6
            r7 = 1
            r8 = 0
            r6 = r15
        L1d:
            if (r7 == 0) goto L93
            int r4 = r0.v0(r1)
            switch(r4) {
                case -1: goto L8f;
                case 0: goto L86;
                case 1: goto L79;
                case 2: goto L71;
                case 3: goto L69;
                case 4: goto L61;
                case 5: goto L54;
                case 6: goto L47;
                case 7: goto L3a;
                case 8: goto L2c;
                default: goto L26;
            }
        L26:
            bk.k r0 = new bk.k
            r0.<init>(r4)
            throw r0
        L2c:
            fk.o0 r4 = fk.o0.f58340a
            r3 = 8
            java.lang.Object r3 = r0.z0(r1, r3, r4, r6)
            r6 = r3
            java.lang.String r6 = (java.lang.String) r6
            r8 = r8 | 256(0x100, float:3.59E-43)
            goto L1d
        L3a:
            fk.o0 r3 = fk.o0.f58340a
            r4 = 7
            java.lang.Object r3 = r0.z0(r1, r4, r3, r5)
            r5 = r3
            java.lang.String r5 = (java.lang.String) r5
            r8 = r8 | 128(0x80, float:1.8E-43)
            goto L1d
        L47:
            com.apple.android.music.mediaapi.models.mli.MliProgress$ReviewItems$$serializer r3 = com.apple.android.music.mediaapi.models.mli.MliProgress$ReviewItems$$serializer.INSTANCE
            r4 = 6
            java.lang.Object r3 = r0.z0(r1, r4, r3, r15)
            r15 = r3
            com.apple.android.music.mediaapi.models.mli.MliProgress$ReviewItems r15 = (com.apple.android.music.mediaapi.models.mli.MliProgress.ReviewItems) r15
            r8 = r8 | 64
            goto L1d
        L54:
            r3 = 5
            r4 = r2[r3]
            java.lang.Object r3 = r0.z0(r1, r3, r4, r14)
            r14 = r3
            com.apple.android.music.mediaapi.models.mli.ProgressAction r14 = (com.apple.android.music.mediaapi.models.mli.ProgressAction) r14
            r8 = r8 | 32
            goto L1d
        L61:
            r3 = 4
            java.lang.String r13 = r0.M(r1, r3)
            r8 = r8 | 16
            goto L1d
        L69:
            r3 = 3
            java.lang.String r12 = r0.M(r1, r3)
            r8 = r8 | 8
            goto L1d
        L71:
            r3 = 2
            java.lang.String r11 = r0.M(r1, r3)
            r8 = r8 | 4
            goto L1d
        L79:
            fk.J r3 = fk.J.f58272a
            r4 = 1
            java.lang.Object r3 = r0.z0(r1, r4, r3, r10)
            r10 = r3
            java.lang.Integer r10 = (java.lang.Integer) r10
            r8 = r8 | 2
            goto L1d
        L86:
            r3 = 0
            r4 = 1
            float r9 = r0.r0(r1, r3)
            r8 = r8 | 1
            goto L1d
        L8f:
            r3 = 0
            r4 = 1
            r7 = r3
            goto L1d
        L93:
            r0.c(r1)
            com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult r7 = new com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult
            r18 = 0
            r16 = r5
            r17 = r6
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r7
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult.write$Self$SV_MediaApi_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult r2 = (com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult) r2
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
