package com.apple.android.music.listennow;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.listennow.RecommendationHelper", f = "RecommendationHelper.kt", l = {BR.fullName}, m = "recommendationsQueryParams")
public final class X extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecommendationHelper f45210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f45211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RecommendationHelper f45212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f45213d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(RecommendationHelper recommendationHelper, p150gi.c cVar) {
        super(cVar);
        this.f45212c = recommendationHelper;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f45211b = obj;
        this.f45213d |= Integer.MIN_VALUE;
        return this.f45212c.b(this);
    }
}
