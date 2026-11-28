package com.apple.android.music.common.recyclerview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u0003*\u0004\b\u0003\u0010\u0004*\u0004\b\u0004\u0010\u0005*\u0004\b\u0005\u0010\u00062\u00020\u0007B\u001f\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00028\u00022\u0006\u0010\u0010\u001a\u00028\u00032\u0006\u0010\u0011\u001a\u00028\u00042\u0006\u0010\u0012\u001a\u00028\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0013H\u0014¢\u0006\u0004\b \u0010\u0017JK\u0010 \u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00018\u00002\b\u0010\u000e\u001a\u0004\u0018\u00018\u00012\b\u0010\u000f\u001a\u0004\u0018\u00018\u00022\b\u0010\u0010\u001a\u0004\u0018\u00018\u00032\b\u0010\u0011\u001a\u0004\u0018\u00018\u00042\b\u0010\u0012\u001a\u0004\u0018\u00018\u0005H$¢\u0006\u0004\b \u0010\u0015R\u0018\u0010\r\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010!R\u0018\u0010\u000e\u001a\u0004\u0018\u00018\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010!R\u0018\u0010\u000f\u001a\u0004\u0018\u00018\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010!R\u0018\u0010\u0010\u001a\u0004\u0018\u00018\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010!R\u0018\u0010\u0011\u001a\u0004\u0018\u00018\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0018\u0010\u0012\u001a\u0004\u0018\u00018\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;", "T", "U", "V", "W", "X", "Y", "Lcom/airbnb/epoxy/r;", "Landroid/os/Handler;", "modelBuildingHandler", "diffingHandler", "<init>", "(Landroid/os/Handler;Landroid/os/Handler;)V", "data1", "data2", "data3", "data4", "data5", "data6", "", "setData", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "requestModelBuild", "()V", "", "fromPosition", "toPosition", "moveModel", "(II)V", "delayMs", "requestDelayedModelBuild", "(I)V", "buildModels", "Ljava/lang/Object;", "", "allowModelBuildRequests", "Z", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Typed6EpoxyController<T, U, V, W, X, Y> extends com.airbnb.epoxy.r {
    public static final int $stable = 8;
    private boolean allowModelBuildRequests;
    private T data1;
    private U data2;
    private V data3;
    private W data4;
    private X data5;
    private Y data6;

    public Typed6EpoxyController() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public Typed6EpoxyController(android.os.Handler r1, android.os.Handler r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public /* synthetic */ Typed6EpoxyController(android.os.Handler r1, android.os.Handler r2, int r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto L6
            android.os.Handler r1 = com.airbnb.epoxy.r.defaultModelBuildingHandler
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            android.os.Handler r2 = com.airbnb.epoxy.r.defaultDiffingHandler
        Lc:
            r0.<init>(r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void buildModels() {
            r8 = this;
            boolean r0 = r8.isBuildingModels()
            if (r0 == 0) goto L17
            T r2 = r8.data1
            U r3 = r8.data2
            V r4 = r8.data3
            W r5 = r8.data4
            X r6 = r8.data5
            Y r7 = r8.data6
            r1 = r8
            r1.buildModels(r2, r3, r4, r5, r6, r7)
            return
        L17:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "You cannot call `buildModels` directly. Call `setData` instead to trigger a model refresh with new data."
            r8.<init>(r0)
            throw r8
    }

    public abstract void buildModels(T r1, U r2, V r3, W r4, X r5, Y r6);

    @Override // com.airbnb.epoxy.r
    public void moveModel(int r2, int r3) {
            r1 = this;
            r0 = 1
            r1.allowModelBuildRequests = r0
            super.moveModel(r2, r3)
            r2 = 0
            r1.allowModelBuildRequests = r2
            return
    }

    @Override // com.airbnb.epoxy.r
    public void requestDelayedModelBuild(int r2) {
            r1 = this;
            boolean r0 = r1.allowModelBuildRequests
            if (r0 == 0) goto L8
            super.requestDelayedModelBuild(r2)
            return
        L8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "You cannot call `requestModelBuild` directly. Call `setData` instead to trigger a model refresh with new data."
            r1.<init>(r2)
            throw r1
    }

    @Override // com.airbnb.epoxy.r
    public void requestModelBuild() {
            r1 = this;
            boolean r0 = r1.allowModelBuildRequests
            if (r0 == 0) goto L8
            super.requestModelBuild()
            return
        L8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "You cannot call `requestModelBuild` directly. Call `setData` instead to trigger a model refresh with new data."
            r1.<init>(r0)
            throw r1
    }

    public final void setData(T r1, U r2, V r3, W r4, X r5, Y r6) {
            r0 = this;
            r0.data1 = r1
            r0.data2 = r2
            r0.data3 = r3
            r0.data4 = r4
            r0.data5 = r5
            r0.data6 = r6
            r1 = 1
            r0.allowModelBuildRequests = r1
            r0.requestModelBuild()
            r1 = 0
            r0.allowModelBuildRequests = r1
            return
    }
}
