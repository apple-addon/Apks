package com.apple.android.music;

import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AMApplicationObserver", f = "AMApplicationObserver.kt", l = {BR.lineSpacing, BR.loaderMessage, BR.maskShapeAppearanceOverlayResource, BR.message}, m = "initiateApp")
public final class C3255c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AMApplicationObserver f38395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AMApplicationObserver f38396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f38397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AMApplicationObserver f38398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f38399e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3255c(AMApplicationObserver aMApplicationObserver, p150gi.c cVar) {
        super(cVar);
        this.f38398d = aMApplicationObserver;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f38397c = obj;
        this.f38399e |= Integer.MIN_VALUE;
        return AMApplicationObserver.a(this.f38398d, this);
    }
}
