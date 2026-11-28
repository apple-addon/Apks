package com.airbnb.epoxy;

import android.os.Handler;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class Typed2EpoxyController<T, U> extends AbstractC10449r {
    private boolean allowModelBuildRequests;
    private T data1;
    private U data2;

    public Typed2EpoxyController() {
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public final void buildModels() {
        if (!isBuildingModels()) {
            throw new IllegalStateException("You cannot call `buildModels` directly. Call `setData` instead to trigger a model refresh with new data.");
        }
        buildModels(this.data1, this.data2);
    }

    public abstract void buildModels(T t9, U u9);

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

    public void setData(T t9, U u9) {
        this.data1 = t9;
        this.data2 = u9;
        this.allowModelBuildRequests = true;
        requestModelBuild();
        this.allowModelBuildRequests = false;
    }

    public Typed2EpoxyController(Handler handler, Handler handler2) {
        super(handler, handler2);
    }
}
