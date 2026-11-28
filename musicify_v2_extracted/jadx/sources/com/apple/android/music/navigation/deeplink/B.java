package com.apple.android.music.navigation.deeplink;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.SdkAuthHandler", f = "SdkAuthHandler.kt", l = {101}, m = "awaitPendingResult")
public final class B extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f45566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f45567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f45568c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(A a10, p150gi.c cVar) {
        super(cVar);
        this.f45567b = a10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f45566a = obj;
        this.f45568c |= Integer.MIN_VALUE;
        return this.f45567b.a(this);
    }
}
