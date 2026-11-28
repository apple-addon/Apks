package com.apple.android.music.common.activity;

import android.content.Intent;
import com.apple.android.music.playback.queue.LocalPlaybackQueueManager;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.utils.J0;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p202ja.C5107c;
import p202ja.a1;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3442h implements p448w2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41321b;

    public /* synthetic */ C3442h(Object obj, int i10) {
        this.f41320a = i10;
        this.f41321b = obj;
    }

    @Override // p448w2.a
    public final void accept(Object obj) {
        Object obj2 = this.f41321b;
        switch (this.f41320a) {
            case 0:
                Bag bag = (Bag) obj;
                int i10 = BaseActivity.f41145R0;
                BaseActivity baseActivity = (BaseActivity) obj2;
                J0 j10 = baseActivity.f39973j0;
                a1.f60659a.getClass();
                boolean z10 = false;
                int iIntValue = ((Number) a1.j().d(a1.f60662d, 0)).intValue();
                C5107c.f60731a.getClass();
                String str = (String) C5107c.f().d(C5107c.f60753p, "");
                j10.getClass();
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
                Intent intentD = J0.d(null, J3.B.a(new StringBuilder(), bag.urlFromPath(new String[]{"financeApp", "baseUrl"}), "welcome-carrier"), "splash", null, null, map);
                intentD.putExtra("bypassConsumptionOnly", true);
                intentD.toString();
                baseActivity.s0(intentD, 1001);
                break;
            default:
                LocalPlaybackQueueManager.lambda$canSetShuffleMode$3((AtomicBoolean) obj2, (PlaybackQueueItemProvider) obj);
                break;
        }
    }
}
