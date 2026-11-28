package com.apple.android.music;

import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AMApplicationObserver", f = "AMApplicationObserver.kt", l = {BR.spotlightSubtitle, BR.statusBarHeight}, m = "startDiagnostics")
public final class C3609j extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AMApplicationObserver f43588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f43589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AMApplicationObserver f43590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f43591d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3609j(AMApplicationObserver aMApplicationObserver, p150gi.c cVar) {
        super(cVar);
        this.f43590c = aMApplicationObserver;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f43589b = obj;
        this.f43591d |= Integer.MIN_VALUE;
        boolean z10 = AMApplicationObserver.f37857h;
        return this.f43590c.f(this);
    }
}
