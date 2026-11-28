package com.apple.android.music.icloud2.fragment;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilyInviteFragment$respond$1$1", f = "FamilyInviteFragment.kt", l = {172}, m = "emit")
public final class j extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FamilyInviteFragment.c.a f43455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f43456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FamilyInviteFragment.c.a<Object> f43457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f43458d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(FamilyInviteFragment.c.a<Object> aVar, Continuation<? super j> continuation) {
        super(continuation);
        this.f43457c = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f43456b = obj;
        this.f43458d |= Integer.MIN_VALUE;
        return this.f43457c.c(this);
    }
}
