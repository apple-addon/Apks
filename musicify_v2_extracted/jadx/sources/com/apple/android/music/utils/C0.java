package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.StoreAppLocUtil", f = "StoreAppLocUtil.kt", l = {42}, m = "fetchLoc")
public final class C0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f51065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I0 f51066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f51067c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0(I0 i10, p150gi.c cVar) {
        super(cVar);
        this.f51066b = i10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f51065a = obj;
        this.f51067c |= Integer.MIN_VALUE;
        I0 i10 = I0.f51136a;
        return this.f51066b.a(this);
    }
}
