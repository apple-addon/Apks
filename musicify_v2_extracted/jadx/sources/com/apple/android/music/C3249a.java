package com.apple.android.music;

import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AMApplicationObserver", f = "AMApplicationObserver.kt", l = {BR.topImage}, m = "initiateAMLogging")
public final class C3249a extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AMApplicationObserver f38276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public StringBuilder f38277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f38278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AMApplicationObserver f38279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f38280e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3249a(AMApplicationObserver aMApplicationObserver, p150gi.c cVar) {
        super(cVar);
        this.f38279d = aMApplicationObserver;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f38278c = obj;
        this.f38280e |= Integer.MIN_VALUE;
        boolean z10 = AMApplicationObserver.f37857h;
        return this.f38279d.b(this);
    }
}
