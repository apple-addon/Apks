package com.apple.android.music.model.notifications;

import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.typeadapter.InAppPushBannerLocationAdapter;
import com.apple.android.music.typeadapter.InAppPushContentTypeAdapter;
import com.apple.android.music.typeadapter.InAppPushTemplateTypeAdapter;
import com.google.gson.Gson;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class InappPayload extends BaseCollectionItemView {
    private String bannerId;

    @SerializedName("bannerSetId")
    private String bannerSetId = "0";

    @JsonAdapter(InAppPushBannerLocationAdapter.class)
    private BannerTargetLocation bannerTarget;
    private String bundleId;

    @SerializedName(alternate = {"commandPayload"}, value = "payload")
    @JsonAdapter(InAppPushTemplateTypeAdapter.class)
    private CommandPayload commandPayload;

    @SerializedName("commandType")
    @JsonAdapter(InAppPushContentTypeAdapter.class)
    private InappNotifcationCommandType commandType;
    private String metricsActionDetails;
    private long serialNumber;

    private String getMetricsActionDetails() {
        CommandPayload commandPayload = this.commandPayload;
        if (commandPayload == null || commandPayload.getParameters() == null) {
            return null;
        }
        if (this.metricsActionDetails == null) {
            HashMap map = new HashMap();
            map.put("regularText", this.commandPayload.getParameters().getText());
            map.put("compactText", this.commandPayload.getParameters().getCompactText());
            this.metricsActionDetails = new Gson().toJson(map).toString();
        }
        return this.metricsActionDetails;
    }

    public String getBannerId() {
        return this.bannerId;
    }

    public String getBannerSetId() {
        return this.bannerSetId;
    }

    public BannerTargetLocation getBannerTarget() {
        return this.bannerTarget;
    }

    public String getBundleId() {
        return this.bundleId;
    }

    public CommandPayload getCommandPayload() {
        return this.commandPayload;
    }

    public InappNotifcationCommandType getCommandType() {
        return this.commandType;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 40;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getDescription() {
        return getMetricsActionDetails();
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getId() {
        return this.bannerId;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getLabel() {
        return this.bannerTarget.getLocation();
    }

    public HashMap<String, Object> getMetricsDetails() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("banner", getReason().equals(TemplateParameters.DisplayStyle.WARNING) ? "errorBanner" : "upsellBanner");
        map.put(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_BANNERID, getBannerId());
        map.put("service", "mercury");
        return map;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getPieceId() {
        return this.bannerSetId;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getReason() {
        return this.commandPayload.getParameters().getDisplayStyle() != null ? this.commandPayload.getParameters().getDisplayStyle().getDisplayStyle() : TemplateParameters.DisplayStyle.DEFAULT.getDisplayStyle();
    }

    public long getSerialNumber() {
        return this.serialNumber;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getSubTitle() {
        return this.commandPayload.getParameters().getCompactText();
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getTitle() {
        return this.commandPayload.getParameters().getText();
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getUrl() {
        return this.commandPayload.getParameters().getActionUrl();
    }

    public int getViewCount() {
        CommandPayload commandPayload = this.commandPayload;
        if (commandPayload != null) {
            return commandPayload.getCurrentUsage();
        }
        return 0;
    }

    public void incrementViewCount() {
        CommandPayload commandPayload = this.commandPayload;
        if (commandPayload != null) {
            commandPayload.incrementViewCount();
        }
    }

    public void setBannerId(String str) {
        this.bannerId = str;
    }

    public void setBannerSetId(String str) {
        this.bannerSetId = str;
    }

    public void setBannerTarget(BannerTargetLocation bannerTargetLocation) {
        this.bannerTarget = bannerTargetLocation;
    }

    public void setBundleId(String str) {
        this.bundleId = str;
    }

    public void setCommandPayload(CommandPayload commandPayload) {
        this.commandPayload = commandPayload;
    }

    public void setCommandType(InappNotifcationCommandType inappNotifcationCommandType) {
        this.commandType = inappNotifcationCommandType;
    }

    public void setId(String str) {
        this.bannerId = str;
    }

    public void setLabel(String str) {
        this.bannerTarget = BannerTargetLocation.getEnum(str);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setPieceId(String str) {
        this.bannerSetId = str;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setReason(String str) {
        this.commandPayload.getParameters().setDisplayStyle(TemplateParameters.DisplayStyle.getEnum(str));
    }

    public void setSerialNumber(long j10) {
        this.serialNumber = j10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(String str) {
        this.commandPayload.getParameters().setText(str);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setTitle(String str) {
        this.commandPayload.getParameters().setText(str);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setUrl(String str) {
        this.commandPayload.getParameters().setActionUrl(str);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView
    public String toString() {
        return "InappPayload{serialNumber=" + this.serialNumber + ", commandType=" + this.commandType + ", bundleId='" + this.bundleId + "', bannerId='" + this.bannerId + "', bannerSetId='" + this.bannerSetId + "', bannerTarget=" + this.bannerTarget + ", commandPayload=" + this.commandPayload + '}';
    }
}
