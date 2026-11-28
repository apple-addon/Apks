package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class Typed4EpoxyController<T, U, V, W> extends com.airbnb.epoxy.r {
    private boolean allowModelBuildRequests;
    private T data1;
    private U data2;
    private V data3;
    private W data4;

    public Typed4EpoxyController() {
            r0 = this;
            r0.<init>()
            return
    }

    public Typed4EpoxyController(android.os.Handler r1, android.os.Handler r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.r
    public final void buildModels() {
            r4 = this;
            boolean r0 = r4.isBuildingModels()
            if (r0 == 0) goto L12
            T r0 = r4.data1
            U r1 = r4.data2
            V r2 = r4.data3
            W r3 = r4.data4
            r4.buildModels(r0, r1, r2, r3)
            return
        L12:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "You cannot call `buildModels` directly. Call `setData` instead to trigger a model refresh with new data."
            r4.<init>(r0)
            throw r4
    }

    public abstract void buildModels(T r1, U r2, V r3, W r4);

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
    public final void requestModelBuild() {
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

    public void setData(T r1, U r2, V r3, W r4) {
            r0 = this;
            r0.data1 = r1
            r0.data2 = r2
            r0.data3 = r3
            r0.data4 = r4
            r1 = 1
            r0.allowModelBuildRequests = r1
            r0.requestModelBuild()
            r1 = 0
            r0.allowModelBuildRequests = r1
            return
    }
}
