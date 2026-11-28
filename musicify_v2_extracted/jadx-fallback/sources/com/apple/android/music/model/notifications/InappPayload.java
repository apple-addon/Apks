package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class InappPayload extends com.apple.android.music.model.BaseCollectionItemView {
    private java.lang.String bannerId;

    @com.google.gson.annotations.SerializedName("bannerSetId")
    private java.lang.String bannerSetId;

    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.InAppPushBannerLocationAdapter.class)
    private com.apple.android.music.model.notifications.BannerTargetLocation bannerTarget;
    private java.lang.String bundleId;

    @com.google.gson.annotations.SerializedName(alternate = {"commandPayload"}, value = "payload")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.InAppPushTemplateTypeAdapter.class)
    private com.apple.android.music.model.notifications.CommandPayload commandPayload;

    @com.google.gson.annotations.SerializedName("commandType")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.InAppPushContentTypeAdapter.class)
    private com.apple.android.music.model.notifications.InappNotifcationCommandType commandType;
    private java.lang.String metricsActionDetails;
    private long serialNumber;

    public InappPayload() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "0"
            r1.bannerSetId = r0
            return
    }

    private java.lang.String getMetricsActionDetails() {
            r3 = this;
            com.apple.android.music.model.notifications.CommandPayload r0 = r3.commandPayload
            if (r0 == 0) goto L44
            com.apple.android.music.model.notifications.TemplateParameters r0 = r0.getParameters()
            if (r0 != 0) goto Lb
            goto L44
        Lb:
            java.lang.String r0 = r3.metricsActionDetails
            if (r0 != 0) goto L41
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.apple.android.music.model.notifications.CommandPayload r1 = r3.commandPayload
            com.apple.android.music.model.notifications.TemplateParameters r1 = r1.getParameters()
            java.lang.String r1 = r1.getText()
            java.lang.String r2 = "regularText"
            r0.put(r2, r1)
            com.apple.android.music.model.notifications.CommandPayload r1 = r3.commandPayload
            com.apple.android.music.model.notifications.TemplateParameters r1 = r1.getParameters()
            java.lang.String r1 = r1.getCompactText()
            java.lang.String r2 = "compactText"
            r0.put(r2, r1)
            com.google.gson.Gson r1 = new com.google.gson.Gson
            r1.<init>()
            java.lang.String r0 = r1.toJson(r0)
            java.lang.String r0 = r0.toString()
            r3.metricsActionDetails = r0
        L41:
            java.lang.String r3 = r3.metricsActionDetails
            return r3
        L44:
            r3 = 0
            return r3
    }

    public java.lang.String getBannerId() {
            r0 = this;
            java.lang.String r0 = r0.bannerId
            return r0
    }

    public java.lang.String getBannerSetId() {
            r0 = this;
            java.lang.String r0 = r0.bannerSetId
            return r0
    }

    public com.apple.android.music.model.notifications.BannerTargetLocation getBannerTarget() {
            r0 = this;
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = r0.bannerTarget
            return r0
    }

    public java.lang.String getBundleId() {
            r0 = this;
            java.lang.String r0 = r0.bundleId
            return r0
    }

    public com.apple.android.music.model.notifications.CommandPayload getCommandPayload() {
            r0 = this;
            com.apple.android.music.model.notifications.CommandPayload r0 = r0.commandPayload
            return r0
    }

    public com.apple.android.music.model.notifications.InappNotifcationCommandType getCommandType() {
            r0 = this;
            com.apple.android.music.model.notifications.InappNotifcationCommandType r0 = r0.commandType
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 40
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getDescription() {
            r0 = this;
            java.lang.String r0 = r0.getMetricsActionDetails()
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.bannerId
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getLabel() {
            r0 = this;
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = r0.bannerTarget
            java.lang.String r0 = r0.getLocation()
            return r0
    }

    public java.util.HashMap<java.lang.String, java.lang.Object> getMetricsDetails() {
            r3 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = r3.getReason()
            com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle r2 = com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle.WARNING
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L14
            java.lang.String r1 = "errorBanner"
            goto L16
        L14:
            java.lang.String r1 = "upsellBanner"
        L16:
            java.lang.String r2 = "banner"
            r0.put(r2, r1)
            java.lang.String r1 = "bannerId"
            java.lang.String r3 = r3.getBannerId()
            r0.put(r1, r3)
            java.lang.String r3 = "service"
            java.lang.String r1 = "mercury"
            r0.put(r3, r1)
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getPieceId() {
            r0 = this;
            java.lang.String r0 = r0.bannerSetId
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getReason() {
            r1 = this;
            com.apple.android.music.model.notifications.CommandPayload r0 = r1.commandPayload
            com.apple.android.music.model.notifications.TemplateParameters r0 = r0.getParameters()
            com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle r0 = r0.getDisplayStyle()
            if (r0 == 0) goto L1b
            com.apple.android.music.model.notifications.CommandPayload r1 = r1.commandPayload
            com.apple.android.music.model.notifications.TemplateParameters r1 = r1.getParameters()
            com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle r1 = r1.getDisplayStyle()
            java.lang.String r1 = r1.getDisplayStyle()
            return r1
        L1b:
            com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle r1 = com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle.DEFAULT
            java.lang.String r1 = r1.getDisplayStyle()
            return r1
    }

    public long getSerialNumber() {
            r2 = this;
            long r0 = r2.serialNumber
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r0 = this;
            com.apple.android.music.model.notifications.CommandPayload r0 = r0.commandPayload
            com.apple.android.music.model.notifications.TemplateParameters r0 = r0.getParameters()
            java.lang.String r0 = r0.getCompactText()
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getTitle() {
            r0 = this;
            com.apple.android.music.model.notifications.CommandPayload r0 = r0.commandPayload
            com.apple.android.music.model.notifications.TemplateParameters r0 = r0.getParameters()
            java.lang.String r0 = r0.getText()
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getUrl() {
            r0 = this;
            com.apple.android.music.model.notifications.CommandPayload r0 = r0.commandPayload
            com.apple.android.music.model.notifications.TemplateParameters r0 = r0.getParameters()
            java.lang.String r0 = r0.getActionUrl()
            return r0
    }

    public int getViewCount() {
            r0 = this;
            com.apple.android.music.model.notifications.CommandPayload r0 = r0.commandPayload
            if (r0 == 0) goto L9
            int r0 = r0.getCurrentUsage()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public void incrementViewCount() {
            r0 = this;
            com.apple.android.music.model.notifications.CommandPayload r0 = r0.commandPayload
            if (r0 == 0) goto L7
            r0.incrementViewCount()
        L7:
            return
    }

    public void setBannerId(java.lang.String r1) {
            r0 = this;
            r0.bannerId = r1
            return
    }

    public void setBannerSetId(java.lang.String r1) {
            r0 = this;
            r0.bannerSetId = r1
            return
    }

    public void setBannerTarget(com.apple.android.music.model.notifications.BannerTargetLocation r1) {
            r0 = this;
            r0.bannerTarget = r1
            return
    }

    public void setBundleId(java.lang.String r1) {
            r0 = this;
            r0.bundleId = r1
            return
    }

    public void setCommandPayload(com.apple.android.music.model.notifications.CommandPayload r1) {
            r0 = this;
            r0.commandPayload = r1
            return
    }

    public void setCommandType(com.apple.android.music.model.notifications.InappNotifcationCommandType r1) {
            r0 = this;
            r0.commandType = r1
            return
    }

    public void setId(java.lang.String r1) {
            r0 = this;
            r0.bannerId = r1
            return
    }

    public void setLabel(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.notifications.BannerTargetLocation r1 = com.apple.android.music.model.notifications.BannerTargetLocation.getEnum(r1)
            r0.bannerTarget = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setPieceId(java.lang.String r1) {
            r0 = this;
            r0.bannerSetId = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setReason(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.notifications.CommandPayload r0 = r0.commandPayload
            com.apple.android.music.model.notifications.TemplateParameters r0 = r0.getParameters()
            com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle r1 = com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle.getEnum(r1)
            r0.setDisplayStyle(r1)
            return
    }

    public void setSerialNumber(long r1) {
            r0 = this;
            r0.serialNumber = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.notifications.CommandPayload r0 = r0.commandPayload
            com.apple.android.music.model.notifications.TemplateParameters r0 = r0.getParameters()
            r0.setText(r1)
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setTitle(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.notifications.CommandPayload r0 = r0.commandPayload
            com.apple.android.music.model.notifications.TemplateParameters r0 = r0.getParameters()
            r0.setText(r1)
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setUrl(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.notifications.CommandPayload r0 = r0.commandPayload
            com.apple.android.music.model.notifications.TemplateParameters r0 = r0.getParameters()
            r0.setActionUrl(r1)
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView
    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InappPayload{serialNumber="
            r0.<init>(r1)
            long r1 = r3.serialNumber
            r0.append(r1)
            java.lang.String r1 = ", commandType="
            r0.append(r1)
            com.apple.android.music.model.notifications.InappNotifcationCommandType r1 = r3.commandType
            r0.append(r1)
            java.lang.String r1 = ", bundleId='"
            r0.append(r1)
            java.lang.String r1 = r3.bundleId
            r0.append(r1)
            java.lang.String r1 = "', bannerId='"
            r0.append(r1)
            java.lang.String r1 = r3.bannerId
            r0.append(r1)
            java.lang.String r1 = "', bannerSetId='"
            r0.append(r1)
            java.lang.String r1 = r3.bannerSetId
            r0.append(r1)
            java.lang.String r1 = "', bannerTarget="
            r0.append(r1)
            com.apple.android.music.model.notifications.BannerTargetLocation r1 = r3.bannerTarget
            r0.append(r1)
            java.lang.String r1 = ", commandPayload="
            r0.append(r1)
            com.apple.android.music.model.notifications.CommandPayload r3 = r3.commandPayload
            r0.append(r3)
            r3 = 125(0x7d, float:1.75E-43)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
