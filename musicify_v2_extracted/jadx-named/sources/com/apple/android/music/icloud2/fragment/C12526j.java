package com.apple.android.music.icloud2.fragment;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.FamilyInviteFragment$respond$1$1", m24904f = "FamilyInviteFragment.kt", m24905l = {172}, m24906m = "emit")
public final class C12526j extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public FamilyInviteFragment.C12488c.a f44673a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f44674b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ FamilyInviteFragment.C12488c.a<Object> f44675c;

    /* JADX INFO: renamed from: d */
    public int f44676d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12526j(FamilyInviteFragment.C12488c.a<Object> aVar, Continuation<? super C12526j> continuation) {
        super(continuation);
        this.f44675c = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f44674b = obj;
        this.f44676d |= Integer.MIN_VALUE;
        return this.f44675c.m16380c(this);
    }
}
