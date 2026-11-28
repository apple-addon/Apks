package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 $2\u00020\u0001:\u0002%$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B;\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u00122\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\u0004\b\u0017\u0010\u0018R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\u0019\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR6\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\u001f\u0012\u0004\b#\u0010\u0003\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\u0018¨\u0006&"}, d2 = {"Lcom/apple/android/music/model/AcknowledgementRequest;", "", "<init>", "()V", "", "seen0", "", "guid", "", "privacyAcknowledgement", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/Map;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/AcknowledgementRequest;Lek/b;Ldk/e;)V", "write$Self", "acknowledges", "setAcknowledges", "(Ljava/util/Map;)V", "Ljava/lang/String;", "getGuid", "()Ljava/lang/String;", "setGuid", "(Ljava/lang/String;)V", "getGuid$annotations", "Ljava/util/Map;", "getPrivacyAcknowledgement", "()Ljava/util/Map;", "setPrivacyAcknowledgement", "getPrivacyAcknowledgement$annotations", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class AcknowledgementRequest {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.model.AcknowledgementRequest.Companion Companion = null;
    private java.lang.String guid;
    private java.util.Map<java.lang.String, java.lang.Integer> privacyAcknowledgement;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/AcknowledgementRequest$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/AcknowledgementRequest;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.model.AcknowledgementRequest> serializer() {
                r0 = this;
                com.apple.android.music.model.AcknowledgementRequest$$serializer r0 = com.apple.android.music.model.AcknowledgementRequest$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.model.AcknowledgementRequest$Companion r0 = new com.apple.android.music.model.AcknowledgementRequest$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.AcknowledgementRequest.Companion = r0
            fk.L r0 = new fk.L
            fk.o0 r2 = fk.o0.f58340a
            fk.J r3 = fk.J.f58272a
            r0.<init>(r2, r3)
            r2 = 2
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r1
            r1 = 1
            r2[r1] = r0
            com.apple.android.music.model.AcknowledgementRequest.$childSerializers = r2
            return
    }

    public AcknowledgementRequest() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ AcknowledgementRequest(int r2, java.lang.String r3, java.util.Map r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.guid = r0
            goto Ld
        Lb:
            r1.guid = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.privacyAcknowledgement = r0
            return
        L14:
            r1.privacyAcknowledgement = r4
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.model.AcknowledgementRequest.$childSerializers
            return r0
    }

    public static /* synthetic */ void getGuid$annotations() {
            return
    }

    public static /* synthetic */ void getPrivacyAcknowledgement$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(com.apple.android.music.model.AcknowledgementRequest r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.model.AcknowledgementRequest.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.String r1 = r4.guid
            if (r1 == 0) goto L15
        Ld:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.guid
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            java.util.Map<java.lang.String, java.lang.Integer> r1 = r4.privacyAcknowledgement
            if (r1 == 0) goto L28
        L20:
            r1 = 1
            r0 = r0[r1]
            java.util.Map<java.lang.String, java.lang.Integer> r4 = r4.privacyAcknowledgement
            r5.Z(r6, r1, r0, r4)
        L28:
            return
    }

    public final java.lang.String getGuid() {
            r0 = this;
            java.lang.String r0 = r0.guid
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Integer> getPrivacyAcknowledgement() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r0.privacyAcknowledgement
            return r0
    }

    public final void setAcknowledges(java.util.Map<java.lang.String, java.lang.Integer> r1) {
            r0 = this;
            r0.privacyAcknowledgement = r1
            return
    }

    public final void setGuid(java.lang.String r1) {
            r0 = this;
            r0.guid = r1
            return
    }

    public final void setPrivacyAcknowledgement(java.util.Map<java.lang.String, java.lang.Integer> r1) {
            r0 = this;
            r0.privacyAcknowledgement = r1
            return
    }
}
