package com.apple.android.music.utils;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.StoreAppLocUtil", f = "StoreAppLocUtil.kt", l = {BR.isFirst, BR.isFloatingSearchBarHidden, BR.isLast}, m = "getLocMap")
public final class E0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I0 f51076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f51077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f51078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I0 f51079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f51080e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(I0 i10, p150gi.c cVar) {
        super(cVar);
        this.f51079d = i10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f51078c = obj;
        this.f51080e |= Integer.MIN_VALUE;
        return this.f51079d.i(this);
    }
}
