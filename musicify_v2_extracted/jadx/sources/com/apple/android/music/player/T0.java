package com.apple.android.music.player;

import android.content.Context;
import android.util.Pair;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T0 implements p448w2.a<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CollectionItemView f46233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f46234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f46235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N8.f f46236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ClickEvent.ClickTargetType f46237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f46238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Pair<String, Object>[] f46239g;

    public T0(N8.f fVar, Context context, ClickEvent.ClickTargetType clickTargetType, CollectionItemView collectionItemView, String str, ArrayList arrayList, Pair[] pairArr) {
        this.f46233a = collectionItemView;
        this.f46234b = str;
        this.f46235c = context;
        this.f46236d = fVar;
        this.f46237e = clickTargetType;
        this.f46238f = arrayList;
        this.f46239g = pairArr;
    }

    @Override // p448w2.a
    public final void accept(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        RadioPlaybackQueueItemProvider.Builder builder = new RadioPlaybackQueueItemProvider.Builder();
        CollectionItemView collectionItemView = this.f46233a;
        RadioPlaybackQueueItemProvider.Builder builderSourceItem = builder.sourceItem(collectionItemView);
        Context context = this.f46235c;
        String strO = this.f46234b;
        if (strO == null) {
            strO = L0.o(context);
        }
        BaseRadioPlaybackQueueItemProvider baseRadioPlaybackQueueItemProviderBuild = builderSourceItem.playActivityFeatureName(strO).recommendationId(collectionItemView.getRecommendationId()).build();
        kotlin.jvm.internal.l.f(baseRadioPlaybackQueueItemProviderBuild, "build(...)");
        if (this.f46236d.f13260b) {
            Pair<String, Object>[] pairArr = this.f46239g;
            Pair[] pairArr2 = (Pair[]) Arrays.copyOf(pairArr, pairArr.length);
            com.apple.android.music.metrics.b.E(context, collectionItemView, this.f46237e, this.f46238f, pairArr2);
        }
        M9.p.l();
        L0.E(0, 24, context, baseRadioPlaybackQueueItemProviderBuild, zBooleanValue);
    }
}
