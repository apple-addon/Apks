package com.airbnb.epoxy;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SimpleEpoxyController extends AbstractC10449r {
    private List<? extends AbstractC10469w<?>> currentModels;
    private boolean insideSetModels;

    @Override // com.airbnb.epoxy.AbstractC10449r
    public final void buildModels() {
        if (!isBuildingModels()) {
            throw new C10400S("You cannot call `buildModels` directly. Call `setModels` instead.");
        }
        add(this.currentModels);
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public final void requestModelBuild() {
        if (!this.insideSetModels) {
            throw new C10400S("You cannot call `requestModelBuild` directly. Call `setModels` instead.");
        }
        super.requestModelBuild();
    }

    public void setModels(List<? extends AbstractC10469w<?>> list) {
        this.currentModels = list;
        this.insideSetModels = true;
        requestModelBuild();
        this.insideSetModels = false;
    }
}
