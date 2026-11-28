package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.MainActivity", f = "MainActivity.kt", l = {1064, 1074}, m = "showPrivacyIfNotAcknowledged")
public final class Z extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MainActivity f40718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f40720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainActivity f40721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f40722e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(MainActivity mainActivity, p150gi.c cVar) {
        super(cVar);
        this.f40721d = mainActivity;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f40720c = obj;
        this.f40722e |= Integer.MIN_VALUE;
        int i10 = MainActivity.f40503n1;
        return this.f40721d.m1(this);
    }
}
