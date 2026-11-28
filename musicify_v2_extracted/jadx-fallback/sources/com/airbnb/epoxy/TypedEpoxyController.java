package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class TypedEpoxyController<T> extends com.airbnb.epoxy.r {
    private boolean allowModelBuildRequests;
    private T currentData;

    public TypedEpoxyController() {
            r0 = this;
            r0.<init>()
            return
    }

    public TypedEpoxyController(android.os.Handler r1, android.os.Handler r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.r
    public final void buildModels() {
            r1 = this;
            boolean r0 = r1.isBuildingModels()
            if (r0 == 0) goto Lc
            T r0 = r1.currentData
            r1.buildModels(r0)
            return
        Lc:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "You cannot call `buildModels` directly. Call `setData` instead to trigger a model refresh with new data."
            r1.<init>(r0)
            throw r1
    }

    public abstract void buildModels(T r1);

    public final T getCurrentData() {
            r0 = this;
            T r0 = r0.currentData
            return r0
    }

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

    public final void setData(T r1) {
            r0 = this;
            r0.currentData = r1
            r1 = 1
            r0.allowModelBuildRequests = r1
            r0.requestModelBuild()
            r1 = 0
            r0.allowModelBuildRequests = r1
            return
    }
}
