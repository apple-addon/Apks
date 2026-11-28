package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SimpleEpoxyController extends com.airbnb.epoxy.r {
    private java.util.List<? extends com.airbnb.epoxy.AbstractC3245w<?>> currentModels;
    private boolean insideSetModels;

    public SimpleEpoxyController() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.airbnb.epoxy.r
    public final void buildModels() {
            r1 = this;
            boolean r0 = r1.isBuildingModels()
            if (r0 == 0) goto Lc
            java.util.List<? extends com.airbnb.epoxy.w<?>> r0 = r1.currentModels
            r1.add(r0)
            return
        Lc:
            com.airbnb.epoxy.S r1 = new com.airbnb.epoxy.S
            java.lang.String r0 = "You cannot call `buildModels` directly. Call `setModels` instead."
            r1.<init>(r0)
            throw r1
    }

    @Override // com.airbnb.epoxy.r
    public final void requestModelBuild() {
            r1 = this;
            boolean r0 = r1.insideSetModels
            if (r0 == 0) goto L8
            super.requestModelBuild()
            return
        L8:
            com.airbnb.epoxy.S r1 = new com.airbnb.epoxy.S
            java.lang.String r0 = "You cannot call `requestModelBuild` directly. Call `setModels` instead."
            r1.<init>(r0)
            throw r1
    }

    public void setModels(java.util.List<? extends com.airbnb.epoxy.AbstractC3245w<?>> r1) {
            r0 = this;
            r0.currentModels = r1
            r1 = 1
            r0.insideSetModels = r1
            r0.requestModelBuild()
            r1 = 0
            r0.insideSetModels = r1
            return
    }
}
