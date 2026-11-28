package com.apple.android.music;

import android.content.pm.PackageInfo;

/* JADX INFO: renamed from: com.apple.android.music.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AMApplicationObserver", f = "AMApplicationObserver.kt", l = {504}, m = "isVersionUpgrade")
public final class C3571d extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AMApplicationObserver f42971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PackageInfo f42972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f42973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AMApplicationObserver f42974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f42975e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3571d(AMApplicationObserver aMApplicationObserver, p150gi.c cVar) {
        super(cVar);
        this.f42974d = aMApplicationObserver;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f42973c = obj;
        this.f42975e |= Integer.MIN_VALUE;
        boolean z10 = AMApplicationObserver.f37857h;
        return this.f42974d.d(this);
    }
}
