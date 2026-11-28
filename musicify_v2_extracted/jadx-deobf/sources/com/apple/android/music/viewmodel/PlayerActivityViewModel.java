package com.apple.android.music.viewmodel;

import android.content.Context;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.R;
import p953xc.EnumC25090a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class PlayerActivityViewModel extends BasePropertiesChangeViewModel {
    private boolean isSharePlayConnected;
    private final MutableLiveData<Runnable> playAction = new MutableLiveData<>();
    private String routeType;
    private String sharePlayRouterName;

    public void clearPlayAction() {
        this.playAction.setValue(null);
    }

    public AbstractC9138H<Runnable> getLivePlayAction() {
        return this.playAction;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    public String getRouteTypeString(Context context) {
        int iM31184a = this.routeType.isEmpty() ? EnumC25090a.GroupSessionRouteTypeUnknown.m31184a() : EnumC25090a.valueOf(this.routeType).m31184a();
        int[] intArray = context.getResources().getIntArray(R.array.shareplay_sessionroute_type_values);
        String[] stringArray = context.getResources().getStringArray(R.array.shareplay_sessionroute_type_labels);
        int i10 = 0;
        while (i10 < intArray.length) {
            if (intArray[i10] == iM31184a) {
                return i10 != -1 ? stringArray[i10] : context.getString(R.string.shareplay_sessionroute_type_unknown);
            }
            i10++;
        }
        i10 = -1;
        if (i10 != -1) {
        }
    }

    public boolean getSharePlayConnected() {
        return this.isSharePlayConnected;
    }

    public String getSharePlayRouterName() {
        return this.sharePlayRouterName;
    }

    public void notifyPlayActionAvailable(Runnable runnable) {
        this.playAction.setValue(runnable);
    }

    public void setIsSharePlayConnected(boolean z10) {
        this.isSharePlayConnected = z10;
    }

    public void setRouteType(String str) {
        this.routeType = str;
    }

    public void setSharePlayRouterName(String str) {
        this.sharePlayRouterName = str;
    }
}
