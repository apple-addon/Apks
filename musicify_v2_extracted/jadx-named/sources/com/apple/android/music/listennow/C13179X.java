package com.apple.android.music.listennow;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: com.apple.android.music.listennow.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.listennow.RecommendationHelper", m24904f = "RecommendationHelper.kt", m24905l = {C13449BR.fullName}, m24906m = "recommendationsQueryParams")
public final class C13179X extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public RecommendationHelper f46444a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f46445b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ RecommendationHelper f46446c;

    /* JADX INFO: renamed from: d */
    public int f46447d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13179X(RecommendationHelper recommendationHelper, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f46446c = recommendationHelper;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f46445b = obj;
        this.f46447d |= Integer.MIN_VALUE;
        return this.f46446c.m16857b(this);
    }
}
