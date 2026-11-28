package com.apple.android.music.common.recyclerview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u0003*\u0004\b\u0003\u0010\u0004*\u0004\b\u0004\u0010\u00052\u00020\u0006B\u001f\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00012\u0006\u0010\u000e\u001a\u00028\u00022\u0006\u0010\u000f\u001a\u00028\u00032\u0006\u0010\u0010\u001a\u00028\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u001e\u0010\u0015JA\u0010\u001e\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00018\u00002\b\u0010\r\u001a\u0004\u0018\u00018\u00012\b\u0010\u000e\u001a\u0004\u0018\u00018\u00022\b\u0010\u000f\u001a\u0004\u0018\u00018\u00032\b\u0010\u0010\u001a\u0004\u0018\u00018\u0004H$¢\u0006\u0004\b\u001e\u0010\u0013R\u0018\u0010\f\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001fR\u0018\u0010\r\u001a\u0004\u0018\u00018\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u0018\u0010\u000e\u001a\u0004\u0018\u00018\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001fR\u0018\u0010\u000f\u001a\u0004\u0018\u00018\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR\u0018\u0010\u0010\u001a\u0004\u0018\u00018\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/apple/android/music/common/recyclerview/Typed5EpoxyController;", "T", "U", "V", "W", "X", "Lcom/airbnb/epoxy/r;", "Landroid/os/Handler;", "modelBuildingHandler", "diffingHandler", "<init>", "(Landroid/os/Handler;Landroid/os/Handler;)V", "data1", "data2", "data3", "data4", "data5", "", "setData", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "requestModelBuild", "()V", "", "fromPosition", "toPosition", "moveModel", "(II)V", "delayMs", "requestDelayedModelBuild", "(I)V", "buildModels", "Ljava/lang/Object;", "", "allowModelBuildRequests", "Z", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Typed5EpoxyController<T, U, V, W, X> extends com.airbnb.epoxy.r {
    public static final int $stable = 8;
    private boolean allowModelBuildRequests;
    private T data1;
    private U data2;
    private V data3;
    private W data4;
    private X data5;

    public Typed5EpoxyController() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public Typed5EpoxyController(android.os.Handler r1, android.os.Handler r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public /* synthetic */ Typed5EpoxyController(android.os.Handler r1, android.os.Handler r2, int r3, kotlin.jvm.internal.C5263g r4) {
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
            r7 = this;
            boolean r0 = r7.isBuildingModels()
            if (r0 == 0) goto L15
            T r2 = r7.data1
            U r3 = r7.data2
            V r4 = r7.data3
            W r5 = r7.data4
            X r6 = r7.data5
            r1 = r7
            r1.buildModels(r2, r3, r4, r5, r6)
            return
        L15:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "You cannot call `buildModels` directly. Call `setData` instead to trigger a model refresh with new data."
            r7.<init>(r0)
            throw r7
    }

    public abstract void buildModels(T r1, U r2, V r3, W r4, X r5);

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

    public final void setData(T r1, U r2, V r3, W r4, X r5) {
            r0 = this;
            r0.data1 = r1
            r0.data2 = r2
            r0.data3 = r3
            r0.data4 = r4
            r0.data5 = r5
            r1 = 1
            r0.allowModelBuildRequests = r1
            r0.requestModelBuild()
            r1 = 0
            r0.allowModelBuildRequests = r1
            return
    }
}
