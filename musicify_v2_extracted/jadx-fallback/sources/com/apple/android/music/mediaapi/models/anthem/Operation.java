package com.apple.android.music.mediaapi.models.anthem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR\u0012\u0010\u000f\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\b\u0082\u0001\u0005\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/Operation;", "", "<init>", "()V", "indexSource", "", "getIndexSource$annotations", "getIndexSource", "()I", "setIndexSource", "(I)V", "indexDestination", "getIndexDestination$annotations", "getIndexDestination", "setIndexDestination", "action", "getAction", "Companion", "Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;", "Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;", "Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;", "Lcom/apple/android/music/mediaapi/models/anthem/RemoveOperation;", "Lcom/apple/android/music/mediaapi/models/anthem/UpdateOperation;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h(with = com.apple.android.music.mediaapi.models.anthem.OperationTypeSerializer.class)
public abstract class Operation {
    public static final com.apple.android.music.mediaapi.models.anthem.Operation.Companion Companion = null;
    private int indexDestination;
    private int indexSource;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/Operation$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/Operation;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.anthem.Operation> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.anthem.OperationTypeSerializer r0 = com.apple.android.music.mediaapi.models.anthem.OperationTypeSerializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.anthem.Operation$Companion r0 = new com.apple.android.music.mediaapi.models.anthem.Operation$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.anthem.Operation.Companion = r0
            return
    }

    private Operation() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.indexSource = r0
            r1.indexDestination = r0
            return
    }

    public /* synthetic */ Operation(kotlin.jvm.internal.C5263g r1) {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ void getIndexDestination$annotations() {
            return
    }

    public static /* synthetic */ void getIndexSource$annotations() {
            return
    }

    public abstract int getAction();

    public final int getIndexDestination() {
            r0 = this;
            int r0 = r0.indexDestination
            return r0
    }

    public final int getIndexSource() {
            r0 = this;
            int r0 = r0.indexSource
            return r0
    }

    public final void setIndexDestination(int r1) {
            r0 = this;
            r0.indexDestination = r1
            return
    }

    public final void setIndexSource(int r1) {
            r0 = this;
            r0.indexSource = r1
            return
    }
}
