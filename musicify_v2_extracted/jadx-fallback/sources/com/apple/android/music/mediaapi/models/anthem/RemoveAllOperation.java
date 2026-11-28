package com.apple.android.music.mediaapi.models.anthem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eB\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B3\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\t\u001a\u00020\u00078\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u0019\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001b¨\u0006 "}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;", "Lcom/apple/android/music/mediaapi/models/anthem/Operation;", "", "", "idsList", "<init>", "(Ljava/util/List;)V", "", "seen0", "action", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;ILfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/List;", "getIdsList", "()Ljava/util/List;", "I", "getAction", "()I", "getAction$annotations", "()V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class RemoveAllOperation extends com.apple.android.music.mediaapi.models.anthem.Operation {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation.Companion Companion = null;
    private final int action;
    private final java.util.List<java.lang.String> idsList;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation$$serializer r0 = com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation$Companion r0 = new com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation.Companion = r0
            fk.e r0 = new fk.e
            fk.o0 r2 = fk.o0.f58340a
            r0.<init>(r2)
            r2 = 2
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r0
            r0 = 1
            r2[r0] = r1
            com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation.$childSerializers = r2
            return
    }

    public RemoveAllOperation() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public /* synthetic */ RemoveAllOperation(int r1, java.util.List r2, int r3, fk.k0 r4) {
            r0 = this;
            r4 = 0
            r0.<init>(r4)
            r4 = r1 & 1
            if (r4 != 0) goto Ld
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        Ld:
            r0.idsList = r2
            r1 = r1 & 2
            if (r1 != 0) goto L1c
            com.apple.android.music.mediaapi.models.anthem.OperationType r1 = com.apple.android.music.mediaapi.models.anthem.OperationType.REMOVE_ALL
            int r1 = r1.getActionType()
            r0.action = r1
            return
        L1c:
            r0.action = r3
            return
    }

    public RemoveAllOperation(java.util.List<java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "idsList"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            r1.<init>(r0)
            r1.idsList = r2
            com.apple.android.music.mediaapi.models.anthem.OperationType r2 = com.apple.android.music.mediaapi.models.anthem.OperationType.REMOVE_ALL
            int r2 = r2.getActionType()
            r1.action = r2
            return
    }

    public /* synthetic */ RemoveAllOperation(java.util.List r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L9
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L9:
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation.$childSerializers
            return r0
    }

    public static /* synthetic */ void getAction$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation r3, ek.b r4, p088dk.e r5) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation.$childSerializers
            boolean r1 = r4.u0(r5)
            if (r1 == 0) goto L9
            goto L16
        L9:
            java.util.List<java.lang.String> r1 = r3.idsList
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L1e
        L16:
            r1 = 0
            r0 = r0[r1]
            java.util.List<java.lang.String> r2 = r3.idsList
            r4.v(r5, r1, r0, r2)
        L1e:
            r0 = 1
            int r3 = r3.getAction()
            r4.Y(r0, r3, r5)
            return
    }

    @Override // com.apple.android.music.mediaapi.models.anthem.Operation
    public int getAction() {
            r0 = this;
            int r0 = r0.action
            return r0
    }

    public final java.util.List<java.lang.String> getIdsList() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.idsList
            return r0
    }
}
