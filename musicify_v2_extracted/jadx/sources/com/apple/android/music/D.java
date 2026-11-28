package com.apple.android.music;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AppleMusicApplication", f = "AppleMusicApplication.kt", l = {891, 916, 917, 918}, m = "onSubscriptionStatusChange")
public final class D extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AppleMusicApplication f37934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f37936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f37937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f37938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f37940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AppleMusicApplication f37941h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f37942j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(AppleMusicApplication appleMusicApplication, Continuation<? super D> continuation) {
        super(continuation);
        this.f37941h = appleMusicApplication;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f37940g = obj;
        this.f37942j |= Integer.MIN_VALUE;
        return AppleMusicApplication.b(this.f37941h, null, this);
    }
}
