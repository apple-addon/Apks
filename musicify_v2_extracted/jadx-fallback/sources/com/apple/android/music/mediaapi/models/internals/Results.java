package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002,+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BO\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0002\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Results;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "", "hideCategories", "", "", "order", "rawOrder", "Lcom/apple/android/music/mediaapi/models/internals/ReasonEmptyResult;", "reason", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Boolean;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/ReasonEmptyResult;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Results;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/Boolean;", "getHideCategories", "()Ljava/lang/Boolean;", "setHideCategories", "(Ljava/lang/Boolean;)V", "[Ljava/lang/String;", "getOrder", "()[Ljava/lang/String;", "setOrder", "([Ljava/lang/String;)V", "getRawOrder", "setRawOrder", "Lcom/apple/android/music/mediaapi/models/internals/ReasonEmptyResult;", "getReason", "()Lcom/apple/android/music/mediaapi/models/internals/ReasonEmptyResult;", "setReason", "(Lcom/apple/android/music/mediaapi/models/internals/ReasonEmptyResult;)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Results implements java.io.Serializable {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.internals.Results.Companion Companion = null;
    private java.lang.Boolean hideCategories;
    private java.lang.String[] order;
    private java.lang.String[] rawOrder;
    private com.apple.android.music.mediaapi.models.internals.ReasonEmptyResult reason;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Results$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Results;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.Results> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.Results$$serializer r0 = com.apple.android.music.mediaapi.models.internals.Results$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.Results$Companion r0 = new com.apple.android.music.mediaapi.models.internals.Results$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.Results.Companion = r0
            fk.i0 r0 = new fk.i0
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            vi.d r4 = r2.b(r3)
            fk.o0 r5 = fk.o0.f58340a
            r0.<init>(r4, r5)
            fk.i0 r4 = new fk.i0
            vi.d r2 = r2.b(r3)
            r4.<init>(r2, r5)
            r2 = 4
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r1
            r3 = 1
            r2[r3] = r0
            r0 = 2
            r2[r0] = r4
            r0 = 3
            r2[r0] = r1
            com.apple.android.music.mediaapi.models.internals.Results.$childSerializers = r2
            return
    }

    public Results() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ Results(int r2, java.lang.Boolean r3, java.lang.String[] r4, java.lang.String[] r5, com.apple.android.music.mediaapi.models.internals.ReasonEmptyResult r6, fk.k0 r7) {
            r1 = this;
            r1.<init>()
            r7 = r2 & 1
            r0 = 0
            if (r7 != 0) goto Lb
            r1.hideCategories = r0
            goto Ld
        Lb:
            r1.hideCategories = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.order = r0
            goto L16
        L14:
            r1.order = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1.rawOrder = r0
            goto L1f
        L1d:
            r1.rawOrder = r5
        L1f:
            r2 = r2 & 8
            if (r2 != 0) goto L26
            r1.reason = r0
            return
        L26:
            r1.reason = r6
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.Results.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.Results r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.Results.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.Boolean r1 = r4.hideCategories
            if (r1 == 0) goto L15
        Ld:
            fk.h r1 = fk.C4965h.f58317a
            java.lang.Boolean r2 = r4.hideCategories
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            java.lang.String[] r1 = r4.order
            if (r1 == 0) goto L28
        L20:
            r1 = 1
            r2 = r0[r1]
            java.lang.String[] r3 = r4.order
            r5.Z(r6, r1, r2, r3)
        L28:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L2f
            goto L33
        L2f:
            java.lang.String[] r1 = r4.rawOrder
            if (r1 == 0) goto L3b
        L33:
            r1 = 2
            r0 = r0[r1]
            java.lang.String[] r2 = r4.rawOrder
            r5.Z(r6, r1, r0, r2)
        L3b:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L42
            goto L46
        L42:
            com.apple.android.music.mediaapi.models.internals.ReasonEmptyResult r0 = r4.reason
            if (r0 == 0) goto L4e
        L46:
            com.apple.android.music.mediaapi.models.internals.ReasonEmptyResult$$serializer r0 = com.apple.android.music.mediaapi.models.internals.ReasonEmptyResult$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.ReasonEmptyResult r4 = r4.reason
            r1 = 3
            r5.Z(r6, r1, r0, r4)
        L4e:
            return
    }

    public final java.lang.Boolean getHideCategories() {
            r0 = this;
            java.lang.Boolean r0 = r0.hideCategories
            return r0
    }

    public final java.lang.String[] getOrder() {
            r0 = this;
            java.lang.String[] r0 = r0.order
            return r0
    }

    public final java.lang.String[] getRawOrder() {
            r0 = this;
            java.lang.String[] r0 = r0.rawOrder
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.ReasonEmptyResult getReason() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.ReasonEmptyResult r0 = r0.reason
            return r0
    }

    public final void setHideCategories(java.lang.Boolean r1) {
            r0 = this;
            r0.hideCategories = r1
            return
    }

    public final void setOrder(java.lang.String[] r1) {
            r0 = this;
            r0.order = r1
            return
    }

    public final void setRawOrder(java.lang.String[] r1) {
            r0 = this;
            r0.rawOrder = r1
            return
    }

    public final void setReason(com.apple.android.music.mediaapi.models.internals.ReasonEmptyResult r1) {
            r0 = this;
            r0.reason = r1
            return
    }
}
