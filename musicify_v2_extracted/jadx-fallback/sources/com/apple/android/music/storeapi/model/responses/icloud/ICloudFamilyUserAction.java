package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;", "", "<init>", "(Ljava/lang/String;I)V", "CREATING_U13", "ADDING_FAMILY_MEMBER", "SENDING_TRANSFER_REQUEST", "UPDATING_PURCHASE_ACCOUNT", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum ICloudFamilyUserAction extends java.lang.Enum<com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction[] $VALUES = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction ADDING_FAMILY_MEMBER = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction CREATING_U13 = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction SENDING_TRANSFER_REQUEST = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction UPDATING_PURCHASE_ACCOUNT = null;

    private static final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction[] $values() {
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction.CREATING_U13
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r1 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction.ADDING_FAMILY_MEMBER
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r2 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction.SENDING_TRANSFER_REQUEST
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r3 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction.UPDATING_PURCHASE_ACCOUNT
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction[] r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction[]{r0, r1, r2, r3}
            return r0
    }

    static {
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction
            java.lang.String r1 = "CREATING_U13"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction.CREATING_U13 = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction
            java.lang.String r1 = "ADDING_FAMILY_MEMBER"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction.ADDING_FAMILY_MEMBER = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction
            java.lang.String r1 = "SENDING_TRANSFER_REQUEST"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction.SENDING_TRANSFER_REQUEST = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction
            java.lang.String r1 = "UPDATING_PURCHASE_ACCOUNT"
            r2 = 3
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction.UPDATING_PURCHASE_ACCOUNT = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction[] r0 = $values()
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction.$ENTRIES = r0
            return
    }

    private ICloudFamilyUserAction(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction> getEntries() {
            hi.a r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction.$ENTRIES
            return r0
    }

    public static com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction> r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r1 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction) r1
            return r1
    }

    public static com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction[] values() {
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction[] r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction[] r0 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction[]) r0
            return r0
    }
}
