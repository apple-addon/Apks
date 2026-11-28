package com.apple.android.music.mediaapi.models.anthem;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR\u0012\u0010\u000f\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\b\u0082\u0001\u0005\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/Operation;", "", "<init>", "()V", "indexSource", "", "getIndexSource$annotations", "getIndexSource", "()I", "setIndexSource", "(I)V", "indexDestination", "getIndexDestination$annotations", "getIndexDestination", "setIndexDestination", "action", "getAction", "Companion", "Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;", "Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;", "Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;", "Lcom/apple/android/music/mediaapi/models/anthem/RemoveOperation;", "Lcom/apple/android/music/mediaapi/models/anthem/UpdateOperation;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h(with = OperationTypeSerializer.class)
public abstract class Operation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private int indexDestination;
    private int indexSource;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/Operation$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/Operation;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Operation> serializer() {
            return OperationTypeSerializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ Operation(C19976g c19976g) {
        this();
    }

    public abstract int getAction();

    public final int getIndexDestination() {
        return this.indexDestination;
    }

    public final int getIndexSource() {
        return this.indexSource;
    }

    public final void setIndexDestination(int i10) {
        this.indexDestination = i10;
    }

    public final void setIndexSource(int i10) {
        this.indexSource = i10;
    }

    private Operation() {
        this.indexSource = -1;
        this.indexDestination = -1;
    }

    public static /* synthetic */ void getIndexDestination$annotations() {
    }

    public static /* synthetic */ void getIndexSource$annotations() {
    }
}
