package com.apple.android.music.data.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/data/subscription/PartnerSubscriptionInfo.$serializer", "Lfk/C;", "Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class PartnerSubscriptionInfo$$serializer implements fk.C<com.apple.android.music.data.subscription.PartnerSubscriptionInfo> {
    public static final com.apple.android.music.data.subscription.PartnerSubscriptionInfo$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.data.subscription.PartnerSubscriptionInfo$$serializer r0 = new com.apple.android.music.data.subscription.PartnerSubscriptionInfo$$serializer
            r0.<init>()
            com.apple.android.music.data.subscription.PartnerSubscriptionInfo$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.data.subscription.PartnerSubscriptionInfo"
            r3 = 6
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "currentSkuId"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "renewingSkuId"
            r1.j(r0, r2)
            java.lang.String r0 = "isAutoRenewing"
            r1.j(r0, r2)
            java.lang.String r0 = "isActive"
            r1.j(r0, r2)
            java.lang.String r0 = "isOnFreeTrial"
            r1.j(r0, r2)
            java.lang.String r0 = "expireDateMillis"
            r1.j(r0, r2)
            com.apple.android.music.data.subscription.PartnerSubscriptionInfo$$serializer.descriptor = r1
            return
    }

    private PartnerSubscriptionInfo$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r3 = this;
            fk.o0 r3 = fk.o0.f58340a
            bk.c r0 = p066ck.a.b(r3)
            bk.c r3 = p066ck.a.b(r3)
            r1 = 6
            bk.c[] r1 = new p044bk.c[r1]
            r2 = 0
            r1[r2] = r0
            r0 = 1
            r1[r0] = r3
            fk.h r3 = fk.C4965h.f58317a
            r0 = 2
            r1[r0] = r3
            r0 = 3
            r1[r0] = r3
            r0 = 4
            r1[r0] = r3
            fk.S r3 = fk.S.f58280a
            r0 = 5
            r1[r0] = r3
            return r1
    }

    @Override // p044bk.b
    public final com.apple.android.music.data.subscription.PartnerSubscriptionInfo deserialize(ek.c r18) {
            r17 = this;
            r0 = r18
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.e r1 = com.apple.android.music.data.subscription.PartnerSubscriptionInfo$$serializer.descriptor
            ek.a r0 = r0.e(r1)
            r2 = 1
            r3 = 0
            r4 = 0
            r5 = 0
            r8 = r3
            r11 = r8
            r12 = r11
            r13 = r12
            r9 = r4
            r10 = r9
            r14 = r5
            r4 = r2
        L1a:
            if (r4 == 0) goto L63
            int r5 = r0.v0(r1)
            switch(r5) {
                case -1: goto L61;
                case 0: goto L55;
                case 1: goto L49;
                case 2: goto L41;
                case 3: goto L39;
                case 4: goto L31;
                case 5: goto L29;
                default: goto L23;
            }
        L23:
            bk.k r0 = new bk.k
            r0.<init>(r5)
            throw r0
        L29:
            r5 = 5
            long r14 = r0.C0(r1, r5)
            r8 = r8 | 32
            goto L1a
        L31:
            r5 = 4
            boolean r13 = r0.K(r1, r5)
            r8 = r8 | 16
            goto L1a
        L39:
            r5 = 3
            boolean r12 = r0.K(r1, r5)
            r8 = r8 | 8
            goto L1a
        L41:
            r5 = 2
            boolean r11 = r0.K(r1, r5)
            r8 = r8 | 4
            goto L1a
        L49:
            fk.o0 r5 = fk.o0.f58340a
            java.lang.Object r5 = r0.z0(r1, r2, r5, r10)
            r10 = r5
            java.lang.String r10 = (java.lang.String) r10
            r8 = r8 | 2
            goto L1a
        L55:
            fk.o0 r5 = fk.o0.f58340a
            java.lang.Object r5 = r0.z0(r1, r3, r5, r9)
            r9 = r5
            java.lang.String r9 = (java.lang.String) r9
            r8 = r8 | 1
            goto L1a
        L61:
            r4 = r3
            goto L1a
        L63:
            r0.c(r1)
            com.apple.android.music.data.subscription.PartnerSubscriptionInfo r7 = new com.apple.android.music.data.subscription.PartnerSubscriptionInfo
            r16 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r16)
            return r7
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.data.subscription.PartnerSubscriptionInfo r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.data.subscription.PartnerSubscriptionInfo$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.data.subscription.PartnerSubscriptionInfo r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.data.subscription.PartnerSubscriptionInfo$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.data.subscription.PartnerSubscriptionInfo.write$Self$SV_DataModel_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.data.subscription.PartnerSubscriptionInfo r2 = (com.apple.android.music.data.subscription.PartnerSubscriptionInfo) r2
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
