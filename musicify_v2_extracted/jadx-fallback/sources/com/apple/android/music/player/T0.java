package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T0 implements p448w2.a<java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.CollectionItemView f46233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f46234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f46235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N8.f f46236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType f46237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f46238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ android.util.Pair<java.lang.String, java.lang.Object>[] f46239g;

    public T0(N8.f r1, android.content.Context r2, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r3, com.apple.android.music.model.CollectionItemView r4, java.lang.String r5, java.util.ArrayList r6, android.util.Pair[] r7) {
            r0 = this;
            r0.<init>()
            r0.f46233a = r4
            r0.f46234b = r5
            r0.f46235c = r2
            r0.f46236d = r1
            r0.f46237e = r3
            r0.f46238f = r6
            r0.f46239g = r7
            return
    }

    @Override // p448w2.a
    public final void accept(java.lang.Boolean r6) {
            r5 = this;
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r0 = new com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder
            r0.<init>()
            com.apple.android.music.model.CollectionItemView r1 = r5.f46233a
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r0 = r0.sourceItem(r1)
            android.content.Context r2 = r5.f46235c
            java.lang.String r3 = r5.f46234b
            if (r3 != 0) goto L1b
            java.lang.String r3 = com.apple.android.music.player.L0.o(r2)
        L1b:
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider$Builder r0 = r0.playActivityFeatureName(r3)
            java.lang.String r3 = r1.getRecommendationId()
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider$Builder r0 = r0.recommendationId(r3)
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider r0 = r0.build()
            java.lang.String r3 = "build(...)"
            kotlin.jvm.internal.l.f(r0, r3)
            N8.f r3 = r5.f46236d
            boolean r3 = r3.f13260b
            if (r3 == 0) goto L46
            android.util.Pair<java.lang.String, java.lang.Object>[] r3 = r5.f46239g
            int r4 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            android.util.Pair[] r3 = (android.util.Pair[]) r3
            java.util.ArrayList r4 = r5.f46238f
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = r5.f46237e
            com.apple.android.music.metrics.b.E(r2, r1, r5, r4, r3)
        L46:
            M9.p.l()
            r5 = 0
            r1 = 24
            com.apple.android.music.player.L0.E(r5, r1, r2, r0, r6)
            return
    }
}
