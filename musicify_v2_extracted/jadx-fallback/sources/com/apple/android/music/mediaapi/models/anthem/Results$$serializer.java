package com.apple.android.music.mediaapi.models.anthem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/anthem/Results.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/anthem/Results;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/anthem/Results;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/anthem/Results;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class Results$$serializer implements fk.C<com.apple.android.music.mediaapi.models.anthem.Results> {
    public static final com.apple.android.music.mediaapi.models.anthem.Results$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.anthem.Results$$serializer r0 = new com.apple.android.music.mediaapi.models.anthem.Results$$serializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.anthem.Results$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.mediaapi.models.anthem.Results"
            r3 = 5
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "edit"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "session"
            r1.j(r0, r2)
            java.lang.String r0 = "with"
            r1.j(r0, r2)
            java.lang.String r0 = "ideas"
            r1.j(r0, r2)
            java.lang.String r0 = "safety"
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.models.anthem.Results$$serializer.descriptor = r1
            return
    }

    private Results$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r7 = this;
            bk.c[] r7 = com.apple.android.music.mediaapi.models.anthem.Results.access$get$childSerializers$cp()
            com.apple.android.music.mediaapi.models.anthem.Edit$$serializer r0 = com.apple.android.music.mediaapi.models.anthem.Edit$$serializer.INSTANCE
            bk.c r0 = p066ck.a.b(r0)
            com.apple.android.music.mediaapi.models.anthem.Session$$serializer r1 = com.apple.android.music.mediaapi.models.anthem.Session$$serializer.INSTANCE
            bk.c r1 = p066ck.a.b(r1)
            com.apple.android.music.mediaapi.models.anthem.With$$serializer r2 = com.apple.android.music.mediaapi.models.anthem.With$$serializer.INSTANCE
            bk.c r2 = p066ck.a.b(r2)
            r3 = 3
            r7 = r7[r3]
            bk.c r7 = p066ck.a.b(r7)
            com.apple.android.music.mediaapi.models.anthem.Safety$$serializer r4 = com.apple.android.music.mediaapi.models.anthem.Safety$$serializer.INSTANCE
            bk.c r4 = p066ck.a.b(r4)
            r5 = 5
            bk.c[] r5 = new p044bk.c[r5]
            r6 = 0
            r5[r6] = r0
            r0 = 1
            r5[r0] = r1
            r0 = 2
            r5[r0] = r2
            r5[r3] = r7
            r7 = 4
            r5[r7] = r4
            return r5
    }

    @Override // p044bk.b
    public final com.apple.android.music.mediaapi.models.anthem.Results deserialize(ek.c r13) {
            r12 = this;
            java.lang.String r12 = "decoder"
            kotlin.jvm.internal.l.g(r13, r12)
            dk.e r12 = com.apple.android.music.mediaapi.models.anthem.Results$$serializer.descriptor
            ek.a r13 = r13.e(r12)
            bk.c[] r0 = com.apple.android.music.mediaapi.models.anthem.Results.access$get$childSerializers$cp()
            r1 = 1
            r2 = 0
            r3 = 0
            r5 = r2
            r6 = r3
            r7 = r6
            r8 = r7
            r9 = r8
            r10 = r9
            r3 = r1
        L19:
            if (r3 == 0) goto L73
            int r4 = r13.v0(r12)
            r11 = -1
            if (r4 == r11) goto L71
            if (r4 == 0) goto L65
            if (r4 == r1) goto L59
            r11 = 2
            if (r4 == r11) goto L4d
            r11 = 3
            if (r4 == r11) goto L41
            r11 = 4
            if (r4 != r11) goto L3b
            com.apple.android.music.mediaapi.models.anthem.Safety$$serializer r4 = com.apple.android.music.mediaapi.models.anthem.Safety$$serializer.INSTANCE
            java.lang.Object r4 = r13.z0(r12, r11, r4, r10)
            r10 = r4
            com.apple.android.music.mediaapi.models.anthem.Safety r10 = (com.apple.android.music.mediaapi.models.anthem.Safety) r10
            r5 = r5 | 16
            goto L19
        L3b:
            bk.k r12 = new bk.k
            r12.<init>(r4)
            throw r12
        L41:
            r4 = r0[r11]
            java.lang.Object r4 = r13.z0(r12, r11, r4, r9)
            r9 = r4
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            r5 = r5 | 8
            goto L19
        L4d:
            com.apple.android.music.mediaapi.models.anthem.With$$serializer r4 = com.apple.android.music.mediaapi.models.anthem.With$$serializer.INSTANCE
            java.lang.Object r4 = r13.z0(r12, r11, r4, r8)
            r8 = r4
            com.apple.android.music.mediaapi.models.anthem.With r8 = (com.apple.android.music.mediaapi.models.anthem.With) r8
            r5 = r5 | 4
            goto L19
        L59:
            com.apple.android.music.mediaapi.models.anthem.Session$$serializer r4 = com.apple.android.music.mediaapi.models.anthem.Session$$serializer.INSTANCE
            java.lang.Object r4 = r13.z0(r12, r1, r4, r7)
            r7 = r4
            com.apple.android.music.mediaapi.models.anthem.Session r7 = (com.apple.android.music.mediaapi.models.anthem.Session) r7
            r5 = r5 | 2
            goto L19
        L65:
            com.apple.android.music.mediaapi.models.anthem.Edit$$serializer r4 = com.apple.android.music.mediaapi.models.anthem.Edit$$serializer.INSTANCE
            java.lang.Object r4 = r13.z0(r12, r2, r4, r6)
            r6 = r4
            com.apple.android.music.mediaapi.models.anthem.Edit r6 = (com.apple.android.music.mediaapi.models.anthem.Edit) r6
            r5 = r5 | 1
            goto L19
        L71:
            r3 = r2
            goto L19
        L73:
            r13.c(r12)
            com.apple.android.music.mediaapi.models.anthem.Results r4 = new com.apple.android.music.mediaapi.models.anthem.Results
            r11 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            return r4
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.anthem.Results r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.anthem.Results$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.mediaapi.models.anthem.Results r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.mediaapi.models.anthem.Results$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.mediaapi.models.anthem.Results.write$Self$SV_MediaApi_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.anthem.Results r2 = (com.apple.android.music.mediaapi.models.anthem.Results) r2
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
