package com.apple.android.music.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class PlayerActivityViewModel extends com.apple.android.music.viewmodel.BasePropertiesChangeViewModel {
    private boolean isSharePlayConnected;
    private final androidx.lifecycle.MutableLiveData<java.lang.Runnable> playAction;
    private java.lang.String routeType;
    private java.lang.String sharePlayRouterName;

    public PlayerActivityViewModel() {
            r1 = this;
            r1.<init>()
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.playAction = r0
            return
    }

    public void clearPlayAction() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Runnable> r1 = r1.playAction
            r0 = 0
            r1.setValue(r0)
            return
    }

    public androidx.lifecycle.H<java.lang.Runnable> getLivePlayAction() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Runnable> r0 = r0.playAction
            return r0
    }

    public java.lang.String getRouteTypeString(android.content.Context r6) {
            r5 = this;
            java.lang.String r0 = r5.routeType
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lf
            xc.a r5 = p477xc.a.GroupSessionRouteTypeUnknown
            int r5 = r5.a()
            goto L19
        Lf:
            java.lang.String r5 = r5.routeType
            xc.a r5 = p477xc.a.valueOf(r5)
            int r5 = r5.a()
        L19:
            android.content.res.Resources r0 = r6.getResources()
            r1 = 2130903085(0x7f03002d, float:1.7412978E38)
            int[] r0 = r0.getIntArray(r1)
            android.content.res.Resources r1 = r6.getResources()
            r2 = 2130903084(0x7f03002c, float:1.7412976E38)
            java.lang.String[] r1 = r1.getStringArray(r2)
            r2 = 0
        L30:
            int r3 = r0.length
            r4 = -1
            if (r2 >= r3) goto L3c
            r3 = r0[r2]
            if (r3 != r5) goto L39
            goto L3d
        L39:
            int r2 = r2 + 1
            goto L30
        L3c:
            r2 = r4
        L3d:
            if (r2 == r4) goto L42
            r5 = r1[r2]
            return r5
        L42:
            r5 = 2132019661(0x7f1409cd, float:1.9677663E38)
            java.lang.String r5 = r6.getString(r5)
            return r5
    }

    public boolean getSharePlayConnected() {
            r0 = this;
            boolean r0 = r0.isSharePlayConnected
            return r0
    }

    public java.lang.String getSharePlayRouterName() {
            r0 = this;
            java.lang.String r0 = r0.sharePlayRouterName
            return r0
    }

    public void notifyPlayActionAvailable(java.lang.Runnable r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Runnable> r0 = r0.playAction
            r0.setValue(r1)
            return
    }

    public void setIsSharePlayConnected(boolean r1) {
            r0 = this;
            r0.isSharePlayConnected = r1
            return
    }

    public void setRouteType(java.lang.String r1) {
            r0 = this;
            r0.routeType = r1
            return
    }

    public void setSharePlayRouterName(java.lang.String r1) {
            r0 = this;
            r0.sharePlayRouterName = r1
            return
    }
}
