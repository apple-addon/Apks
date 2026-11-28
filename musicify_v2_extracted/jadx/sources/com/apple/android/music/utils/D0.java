package com.apple.android.music.utils;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.StoreAppLocUtil", f = "StoreAppLocUtil.kt", l = {BR.isDarkArtwork}, m = "getLocKey")
public final class D0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f51071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f51072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I0 f51073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f51074d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D0(I0 i10, p150gi.c cVar) {
        super(cVar);
        this.f51073c = i10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f51072b = obj;
        this.f51074d |= Integer.MIN_VALUE;
        return this.f51073c.h(null, this);
    }
}
