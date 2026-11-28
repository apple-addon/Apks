package com.apple.android.music.common.activity;

import android.content.Intent;
import com.apple.android.music.playback.queue.LocalPlaybackQueueManager;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.utils.C15502J0;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p195J3.C2446B;
import p712ja.C19418a1;
import p712ja.C19422c;
import p922w2.InterfaceC24286a;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11800h implements InterfaceC24286a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42512a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42513b;

    public /* synthetic */ C11800h(Object obj, int i10) {
        this.f42512a = i10;
        this.f42513b = obj;
    }

    @Override // p922w2.InterfaceC24286a
    public final void accept(Object obj) {
        Object obj2 = this.f42513b;
        switch (this.f42512a) {
            case 0:
                Bag bag = (Bag) obj;
                int i10 = BaseActivity.f42337R0;
                BaseActivity baseActivity = (BaseActivity) obj2;
                C15502J0 c15502j0 = baseActivity.f41153j0;
                C19418a1.f62237a.getClass();
                boolean z10 = false;
                int iIntValue = ((Number) C19418a1.m25769j().m25679d(C19418a1.f62240d, 0)).intValue();
                C19422c.f62311a.getClass();
                String str = (String) C19422c.m25780f().m25679d(C19422c.f62334p, "");
                c15502j0.getClass();
                if (str != null && str.equalsIgnoreCase("DTIgnite")) {
                    z10 = true;
                }
                HashMap map = new HashMap();
                if (iIntValue > 0) {
                    map.put("carrierOfferMonths", String.valueOf(iIntValue));
                }
                if (z10) {
                    map.put("preloaded", "true");
                }
                Intent intentM19360d = C15502J0.m19360d(null, C2446B.m3847a(new StringBuilder(), bag.urlFromPath(new String[]{"financeApp", "baseUrl"}), "welcome-carrier"), "splash", null, null, map);
                intentM19360d.putExtra("bypassConsumptionOnly", true);
                intentM19360d.toString();
                baseActivity.m15653s0(intentM19360d, 1001);
                break;
            default:
                LocalPlaybackQueueManager.lambda$canSetShuffleMode$3((AtomicBoolean) obj2, (PlaybackQueueItemProvider) obj);
                break;
        }
    }
}
