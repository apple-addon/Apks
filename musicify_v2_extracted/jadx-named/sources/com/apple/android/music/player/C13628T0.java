package com.apple.android.music.player;

import android.content.Context;
import android.util.Pair;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import p262M9.C3671p;
import p282N8.C3934f;
import p922w2.InterfaceC24286a;

/* JADX INFO: renamed from: com.apple.android.music.player.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13628T0 implements InterfaceC24286a<Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CollectionItemView f47501a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f47502b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f47503c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3934f f47504d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ClickEvent.ClickTargetType f47505e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ArrayList f47506f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Pair<String, Object>[] f47507g;

    public C13628T0(C3934f c3934f, Context context, ClickEvent.ClickTargetType clickTargetType, CollectionItemView collectionItemView, String str, ArrayList arrayList, Pair[] pairArr) {
        this.f47501a = collectionItemView;
        this.f47502b = str;
        this.f47503c = context;
        this.f47504d = c3934f;
        this.f47505e = clickTargetType;
        this.f47506f = arrayList;
        this.f47507g = pairArr;
    }

    @Override // p922w2.InterfaceC24286a
    public final void accept(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        RadioPlaybackQueueItemProvider.Builder builder = new RadioPlaybackQueueItemProvider.Builder();
        CollectionItemView collectionItemView = this.f47501a;
        RadioPlaybackQueueItemProvider.Builder builderSourceItem = builder.sourceItem(collectionItemView);
        Context context = this.f47503c;
        String strM17240o = this.f47502b;
        if (strM17240o == null) {
            strM17240o = C13606L0.m17240o(context);
        }
        BaseRadioPlaybackQueueItemProvider baseRadioPlaybackQueueItemProviderBuild = builderSourceItem.playActivityFeatureName(strM17240o).recommendationId(collectionItemView.getRecommendationId()).build();
        C19981l.m26524f(baseRadioPlaybackQueueItemProviderBuild, "build(...)");
        if (this.f47504d.f13429b) {
            Pair<String, Object>[] pairArr = this.f47507g;
            Pair[] pairArr2 = (Pair[]) Arrays.copyOf(pairArr, pairArr.length);
            EnumC13331b.m16898E(context, collectionItemView, this.f47505e, this.f47506f, pairArr2);
        }
        C3671p.m5695l();
        C13606L0.m17210E(0, 24, context, baseRadioPlaybackQueueItemProviderBuild, zBooleanValue);
    }
}
