package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/model/notifications/Button.$serializer", "Lfk/C;", "Lcom/apple/android/music/model/notifications/Button;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/model/notifications/Button;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/model/notifications/Button;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class Button$$serializer implements fk.C<com.apple.android.music.model.notifications.Button> {
    public static final com.apple.android.music.model.notifications.Button$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.model.notifications.Button$$serializer r0 = new com.apple.android.music.model.notifications.Button$$serializer
            r0.<init>()
            com.apple.android.music.model.notifications.Button$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.model.notifications.Button"
            r3 = 10
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "type"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "clientActionDeepLink"
            r1.j(r0, r2)
            java.lang.String r0 = "metrics"
            r1.j(r0, r2)
            java.lang.String r0 = "title"
            r1.j(r0, r2)
            java.lang.String r0 = "serverAction"
            r1.j(r0, r2)
            java.lang.String r0 = "actionType"
            r1.j(r0, r2)
            java.lang.String r0 = "targetType"
            r1.j(r0, r2)
            java.lang.String r0 = "eventType"
            r1.j(r0, r2)
            java.lang.String r0 = "eventVersion"
            r1.j(r0, r2)
            java.lang.String r0 = "targetId"
            r1.j(r0, r2)
            com.apple.android.music.model.notifications.Button$$serializer.descriptor = r1
            return
    }

    private Button$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r11 = this;
            bk.c[] r11 = com.apple.android.music.model.notifications.Button.access$get$childSerializers$cp()
            r0 = 0
            r11 = r11[r0]
            bk.c r11 = p066ck.a.b(r11)
            fk.o0 r1 = fk.o0.f58340a
            bk.c r2 = p066ck.a.b(r1)
            gk.n r3 = gk.n.f58932a
            bk.c r3 = p066ck.a.b(r3)
            bk.c r4 = p066ck.a.b(r1)
            com.apple.android.music.model.notifications.ServerAction$$serializer r5 = com.apple.android.music.model.notifications.ServerAction$$serializer.INSTANCE
            bk.c r5 = p066ck.a.b(r5)
            bk.c r6 = p066ck.a.b(r1)
            bk.c r7 = p066ck.a.b(r1)
            bk.c r8 = p066ck.a.b(r1)
            bk.c r9 = p066ck.a.b(r1)
            bk.c r1 = p066ck.a.b(r1)
            r10 = 10
            bk.c[] r10 = new p044bk.c[r10]
            r10[r0] = r11
            r11 = 1
            r10[r11] = r2
            r11 = 2
            r10[r11] = r3
            r11 = 3
            r10[r11] = r4
            r11 = 4
            r10[r11] = r5
            r11 = 5
            r10[r11] = r6
            r11 = 6
            r10[r11] = r7
            r11 = 7
            r10[r11] = r8
            r11 = 8
            r10[r11] = r9
            r11 = 9
            r10[r11] = r1
            return r10
    }

    @Override // p044bk.b
    public final com.apple.android.music.model.notifications.Button deserialize(ek.c r20) {
            r19 = this;
            r0 = r20
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.e r1 = com.apple.android.music.model.notifications.Button$$serializer.descriptor
            ek.a r0 = r0.e(r1)
            bk.c[] r2 = com.apple.android.music.model.notifications.Button.access$get$childSerializers$cp()
            r5 = 0
            r6 = r5
            r8 = r6
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r19 = 0
            r4 = 0
            r7 = 1
        L1f:
            if (r7 == 0) goto Ld1
            int r3 = r0.v0(r1)
            switch(r3) {
                case -1: goto Lcb;
                case 0: goto Lb9;
                case 1: goto Laa;
                case 2: goto L9b;
                case 3: goto L8c;
                case 4: goto L7d;
                case 5: goto L6e;
                case 6: goto L5f;
                case 7: goto L50;
                case 8: goto L40;
                case 9: goto L2e;
                default: goto L28;
            }
        L28:
            bk.k r0 = new bk.k
            r0.<init>(r3)
            throw r0
        L2e:
            fk.o0 r3 = fk.o0.f58340a
            r16 = r2
            r2 = 9
            java.lang.Object r2 = r0.z0(r1, r2, r3, r6)
            r6 = r2
            java.lang.String r6 = (java.lang.String) r6
            r4 = r4 | 512(0x200, float:7.17E-43)
        L3d:
            r2 = r16
            goto L1f
        L40:
            r16 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 8
            java.lang.Object r2 = r0.z0(r1, r3, r2, r5)
            r5 = r2
            java.lang.String r5 = (java.lang.String) r5
            r4 = r4 | 256(0x100, float:3.59E-43)
            goto L3d
        L50:
            r16 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 7
            java.lang.Object r2 = r0.z0(r1, r3, r2, r15)
            r15 = r2
            java.lang.String r15 = (java.lang.String) r15
            r4 = r4 | 128(0x80, float:1.8E-43)
            goto L3d
        L5f:
            r16 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 6
            java.lang.Object r2 = r0.z0(r1, r3, r2, r14)
            r14 = r2
            java.lang.String r14 = (java.lang.String) r14
            r4 = r4 | 64
            goto L3d
        L6e:
            r16 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 5
            java.lang.Object r2 = r0.z0(r1, r3, r2, r13)
            r13 = r2
            java.lang.String r13 = (java.lang.String) r13
            r4 = r4 | 32
            goto L3d
        L7d:
            r16 = r2
            com.apple.android.music.model.notifications.ServerAction$$serializer r2 = com.apple.android.music.model.notifications.ServerAction$$serializer.INSTANCE
            r3 = 4
            java.lang.Object r2 = r0.z0(r1, r3, r2, r12)
            r12 = r2
            com.apple.android.music.model.notifications.ServerAction r12 = (com.apple.android.music.model.notifications.ServerAction) r12
            r4 = r4 | 16
            goto L3d
        L8c:
            r16 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 3
            java.lang.Object r2 = r0.z0(r1, r3, r2, r11)
            r11 = r2
            java.lang.String r11 = (java.lang.String) r11
            r4 = r4 | 8
            goto L3d
        L9b:
            r16 = r2
            gk.n r2 = gk.n.f58932a
            r3 = 2
            java.lang.Object r2 = r0.z0(r1, r3, r2, r10)
            r10 = r2
            gk.l r10 = (gk.l) r10
            r4 = r4 | 4
            goto L3d
        Laa:
            r16 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 1
            java.lang.Object r2 = r0.z0(r1, r3, r2, r9)
            r9 = r2
            java.lang.String r9 = (java.lang.String) r9
            r4 = r4 | 2
            goto L3d
        Lb9:
            r16 = r2
            r3 = 1
            r2 = r16[r19]
            r3 = r19
            java.lang.Object r2 = r0.z0(r1, r3, r2, r8)
            r8 = r2
            com.apple.android.music.model.notifications.Button$NotificationClicksTypes r8 = (com.apple.android.music.model.notifications.Button.NotificationClicksTypes) r8
            r4 = r4 | 1
            goto L3d
        Lcb:
            r3 = r19
            r7 = r19
            goto L1f
        Ld1:
            r0.c(r1)
            r17 = r6
            com.apple.android.music.model.notifications.Button r6 = new com.apple.android.music.model.notifications.Button
            r18 = 0
            r7 = r4
            r16 = r5
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r6
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.model.notifications.Button r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.model.notifications.Button$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.model.notifications.Button r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.model.notifications.Button$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.model.notifications.Button.write$Self$SV_DataModel_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.model.notifications.Button r2 = (com.apple.android.music.model.notifications.Button) r2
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
