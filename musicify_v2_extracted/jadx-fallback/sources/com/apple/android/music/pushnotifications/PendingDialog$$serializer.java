package com.apple.android.music.pushnotifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/pushnotifications/PendingDialog.$serializer", "Lfk/C;", "Lcom/apple/android/music/pushnotifications/PendingDialog;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/pushnotifications/PendingDialog;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/pushnotifications/PendingDialog;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class PendingDialog$$serializer implements fk.C<com.apple.android.music.pushnotifications.PendingDialog> {
    public static final int $stable = 0;
    public static final com.apple.android.music.pushnotifications.PendingDialog$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.pushnotifications.PendingDialog$$serializer r0 = new com.apple.android.music.pushnotifications.PendingDialog$$serializer
            r0.<init>()
            com.apple.android.music.pushnotifications.PendingDialog$$serializer.INSTANCE = r0
            r1 = 8
            com.apple.android.music.pushnotifications.PendingDialog$$serializer.$stable = r1
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.pushnotifications.PendingDialog"
            r3 = 3
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "pushType"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "payload"
            r3 = 0
            r1.j(r0, r3)
            java.lang.String r0 = "timestamp"
            r1.j(r0, r2)
            com.apple.android.music.pushnotifications.PendingDialog$$serializer.descriptor = r1
            return
    }

    private PendingDialog$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r4 = this;
            bk.c[] r4 = com.apple.android.music.pushnotifications.PendingDialog.access$get$childSerializers$cp()
            r0 = 1
            r4 = r4[r0]
            bk.c r4 = p066ck.a.b(r4)
            r1 = 3
            bk.c[] r1 = new p044bk.c[r1]
            fk.J r2 = fk.J.f58272a
            r3 = 0
            r1[r3] = r2
            r1[r0] = r4
            fk.S r4 = fk.S.f58280a
            r0 = 2
            r1[r0] = r4
            return r1
    }

    @Override // p044bk.b
    public final com.apple.android.music.pushnotifications.PendingDialog deserialize(ek.c r14) {
            r13 = this;
            java.lang.String r13 = "decoder"
            kotlin.jvm.internal.l.g(r14, r13)
            dk.e r13 = com.apple.android.music.pushnotifications.PendingDialog$$serializer.descriptor
            ek.a r14 = r14.e(r13)
            bk.c[] r0 = com.apple.android.music.pushnotifications.PendingDialog.access$get$childSerializers$cp()
            r1 = 1
            r2 = 0
            r3 = 0
            r4 = 0
            r7 = r2
            r8 = r7
            r9 = r3
            r10 = r4
            r3 = r1
        L19:
            if (r3 == 0) goto L4b
            int r4 = r14.v0(r13)
            r5 = -1
            if (r4 == r5) goto L49
            if (r4 == 0) goto L42
            if (r4 == r1) goto L36
            r5 = 2
            if (r4 != r5) goto L30
            long r10 = r14.C0(r13, r5)
            r7 = r7 | 4
            goto L19
        L30:
            bk.k r13 = new bk.k
            r13.<init>(r4)
            throw r13
        L36:
            r4 = r0[r1]
            java.lang.Object r4 = r14.z0(r13, r1, r4, r9)
            r9 = r4
            com.apple.android.music.model.notifications.Payload r9 = (com.apple.android.music.model.notifications.Payload) r9
            r7 = r7 | 2
            goto L19
        L42:
            int r8 = r14.C(r13, r2)
            r7 = r7 | 1
            goto L19
        L49:
            r3 = r2
            goto L19
        L4b:
            r14.c(r13)
            com.apple.android.music.pushnotifications.PendingDialog r6 = new com.apple.android.music.pushnotifications.PendingDialog
            r12 = 0
            r6.<init>(r7, r8, r9, r10, r12)
            return r6
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.pushnotifications.PendingDialog r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.pushnotifications.PendingDialog$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.pushnotifications.PendingDialog r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.pushnotifications.PendingDialog$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.pushnotifications.PendingDialog.write$Self$app_fuseRelease(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.pushnotifications.PendingDialog r2 = (com.apple.android.music.pushnotifications.PendingDialog) r2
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
