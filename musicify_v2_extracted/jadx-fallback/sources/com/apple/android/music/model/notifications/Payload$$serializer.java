package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/model/notifications/Payload.$serializer", "Lfk/C;", "Lcom/apple/android/music/model/notifications/Payload;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/model/notifications/Payload;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/model/notifications/Payload;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class Payload$$serializer implements fk.C<com.apple.android.music.model.notifications.Payload> {
    public static final com.apple.android.music.model.notifications.Payload$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.model.notifications.Payload$$serializer r0 = new com.apple.android.music.model.notifications.Payload$$serializer
            r0.<init>()
            com.apple.android.music.model.notifications.Payload$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.model.notifications.Payload"
            r3 = 11
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "version"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "category"
            r1.j(r0, r2)
            java.lang.String r0 = "title"
            r1.j(r0, r2)
            java.lang.String r0 = "text"
            r1.j(r0, r2)
            java.lang.String r0 = "artworkUrl"
            r1.j(r0, r2)
            java.lang.String r0 = "metrics"
            r1.j(r0, r2)
            java.lang.String r0 = "isExplicit"
            r1.j(r0, r2)
            java.lang.String r0 = "buttons"
            r1.j(r0, r2)
            java.lang.String r0 = "additionalProperties"
            r1.j(r0, r2)
            java.lang.String r0 = "notAfter"
            r1.j(r0, r2)
            java.lang.String r0 = "payloadType"
            r1.j(r0, r2)
            com.apple.android.music.model.notifications.Payload$$serializer.descriptor = r1
            return
    }

    private Payload$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r15 = this;
            bk.c[] r15 = com.apple.android.music.model.notifications.Payload.access$get$childSerializers$cp()
            r0 = 1
            r1 = r15[r0]
            bk.c r1 = p066ck.a.b(r1)
            fk.o0 r2 = fk.o0.f58340a
            bk.c r3 = p066ck.a.b(r2)
            bk.c r4 = p066ck.a.b(r2)
            bk.c r5 = p066ck.a.b(r2)
            gk.n r6 = gk.n.f58932a
            bk.c r6 = p066ck.a.b(r6)
            r7 = 7
            r8 = r15[r7]
            bk.c r8 = p066ck.a.b(r8)
            r9 = 8
            r10 = r15[r9]
            bk.c r10 = p066ck.a.b(r10)
            bk.c r2 = p066ck.a.b(r2)
            r11 = 10
            r15 = r15[r11]
            bk.c r15 = p066ck.a.b(r15)
            r12 = 11
            bk.c[] r12 = new p044bk.c[r12]
            fk.J r13 = fk.J.f58272a
            r14 = 0
            r12[r14] = r13
            r12[r0] = r1
            r0 = 2
            r12[r0] = r3
            r0 = 3
            r12[r0] = r4
            r0 = 4
            r12[r0] = r5
            r0 = 5
            r12[r0] = r6
            fk.h r0 = fk.C4965h.f58317a
            r1 = 6
            r12[r1] = r0
            r12[r7] = r8
            r12[r9] = r10
            r0 = 9
            r12[r0] = r2
            r12[r11] = r15
            return r12
    }

    @Override // p044bk.b
    public final com.apple.android.music.model.notifications.Payload deserialize(ek.c r21) {
            r20 = this;
            r0 = r21
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.e r1 = com.apple.android.music.model.notifications.Payload$$serializer.descriptor
            ek.a r0 = r0.e(r1)
            bk.c[] r2 = com.apple.android.music.model.notifications.Payload.access$get$childSerializers$cp()
            r5 = 0
            r6 = r5
            r7 = r6
            r9 = r7
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r15 = r13
            r8 = 1
            r14 = 0
            r16 = 0
            r17 = 0
        L20:
            if (r8 == 0) goto Ld6
            int r4 = r0.v0(r1)
            switch(r4) {
                case -1: goto Ld1;
                case 0: goto Lc7;
                case 1: goto Lb6;
                case 2: goto La6;
                case 3: goto L96;
                case 4: goto L87;
                case 5: goto L78;
                case 6: goto L6e;
                case 7: goto L5f;
                case 8: goto L4f;
                case 9: goto L3f;
                case 10: goto L2f;
                default: goto L29;
            }
        L29:
            bk.k r0 = new bk.k
            r0.<init>(r4)
            throw r0
        L2f:
            r4 = 10
            r21 = 1
            r3 = r2[r4]
            java.lang.Object r3 = r0.z0(r1, r4, r3, r7)
            r7 = r3
            com.apple.android.music.model.notifications.Payload$PayloadType r7 = (com.apple.android.music.model.notifications.Payload.PayloadType) r7
            r14 = r14 | 1024(0x400, float:1.435E-42)
            goto L20
        L3f:
            r21 = 1
            fk.o0 r3 = fk.o0.f58340a
            r4 = 9
            java.lang.Object r3 = r0.z0(r1, r4, r3, r6)
            r6 = r3
            java.lang.String r6 = (java.lang.String) r6
            r14 = r14 | 512(0x200, float:7.17E-43)
            goto L20
        L4f:
            r21 = 1
            r3 = 8
            r4 = r2[r3]
            java.lang.Object r3 = r0.z0(r1, r3, r4, r5)
            r5 = r3
            java.util.HashMap r5 = (java.util.HashMap) r5
            r14 = r14 | 256(0x100, float:3.59E-43)
            goto L20
        L5f:
            r21 = 1
            r3 = 7
            r4 = r2[r3]
            java.lang.Object r3 = r0.z0(r1, r3, r4, r15)
            r15 = r3
            java.util.List r15 = (java.util.List) r15
            r14 = r14 | 128(0x80, float:1.8E-43)
            goto L20
        L6e:
            r21 = 1
            r3 = 6
            boolean r17 = r0.K(r1, r3)
            r14 = r14 | 64
            goto L20
        L78:
            r21 = 1
            gk.n r3 = gk.n.f58932a
            r4 = 5
            java.lang.Object r3 = r0.z0(r1, r4, r3, r13)
            r13 = r3
            gk.l r13 = (gk.l) r13
            r14 = r14 | 32
            goto L20
        L87:
            r21 = 1
            fk.o0 r3 = fk.o0.f58340a
            r4 = 4
            java.lang.Object r3 = r0.z0(r1, r4, r3, r12)
            r12 = r3
            java.lang.String r12 = (java.lang.String) r12
            r14 = r14 | 16
            goto L20
        L96:
            r21 = 1
            fk.o0 r3 = fk.o0.f58340a
            r4 = 3
            java.lang.Object r3 = r0.z0(r1, r4, r3, r11)
            r11 = r3
            java.lang.String r11 = (java.lang.String) r11
            r14 = r14 | 8
            goto L20
        La6:
            r21 = 1
            fk.o0 r3 = fk.o0.f58340a
            r4 = 2
            java.lang.Object r3 = r0.z0(r1, r4, r3, r10)
            r10 = r3
            java.lang.String r10 = (java.lang.String) r10
            r14 = r14 | 4
            goto L20
        Lb6:
            r21 = 1
            r3 = r2[r21]
            r4 = r21
            java.lang.Object r3 = r0.z0(r1, r4, r3, r9)
            r9 = r3
            com.apple.android.music.model.notifications.Payload$NotificationType r9 = (com.apple.android.music.model.notifications.Payload.NotificationType) r9
            r14 = r14 | 2
            goto L20
        Lc7:
            r3 = 0
            r4 = 1
            int r16 = r0.C(r1, r3)
            r14 = r14 | 1
            goto L20
        Ld1:
            r3 = 0
            r4 = 1
            r8 = r3
            goto L20
        Ld6:
            r0.c(r1)
            r18 = r7
            r7 = r14
            r14 = r17
            r17 = r6
            com.apple.android.music.model.notifications.Payload r6 = new com.apple.android.music.model.notifications.Payload
            r19 = 0
            r8 = r16
            r16 = r5
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r6
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.model.notifications.Payload r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.model.notifications.Payload$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.model.notifications.Payload r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.model.notifications.Payload$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.model.notifications.Payload.write$Self(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.model.notifications.Payload r2 = (com.apple.android.music.model.notifications.Payload) r2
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
