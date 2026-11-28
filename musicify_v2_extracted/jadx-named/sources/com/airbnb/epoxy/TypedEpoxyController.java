package com.airbnb.epoxy;

import android.os.Handler;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class TypedEpoxyController<T> extends AbstractC10449r {
    private boolean allowModelBuildRequests;
    private T currentData;

    public TypedEpoxyController() {
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public final void buildModels() {
        if (!isBuildingModels()) {
            throw new IllegalStateException("You cannot call `buildModels` directly. Call `setData` instead to trigger a model refresh with new data.");
        }
        buildModels(this.currentData);
    }

    public abstract void buildModels(T t9);

    public final T getCurrentData() {
        return this.currentData;
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void moveModel(int i10, int i11) {
        this.allowModelBuildRequests = true;
        super.moveModel(i10, i11);
        this.allowModelBuildRequests = false;
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void requestDelayedModelBuild(int i10) {
        if (!this.allowModelBuildRequests) {
            throw new IllegalStateException("You cannot call `requestModelBuild` directly. Call `setData` instead to trigger a model refresh with new data.");
        }
        super.requestDelayedModelBuild(i10);
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public final void requestModelBuild() {
        if (!this.allowModelBuildRequests) {
            throw new IllegalStateException("You cannot call `requestModelBuild` directly. Call `setData` instead to trigger a model refresh with new data.");
        }
        super.requestModelBuild();
    }

    public final void setData(T t9) {
        this.currentData = t9;
        this.allowModelBuildRequests = true;
        requestModelBuild();
        this.allowModelBuildRequests = false;
    }

    public TypedEpoxyController(Handler handler, Handler handler2) {
        super(handler, handler2);
    }
}
