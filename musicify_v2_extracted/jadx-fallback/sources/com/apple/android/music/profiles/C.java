package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.profiles.CuratorLabelFragment$PageContent$1$1$1$1", f = "CuratorLabelFragment.kt", l = {}, m = "invokeSuspend")
public final class C extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles.CuratorLabelFragment f47555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles.W.d f47556b;

    public C(com.apple.android.music.profiles.CuratorLabelFragment r1, com.apple.android.music.profiles.W.d r2, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles.C> r3) {
            r0 = this;
            r0.f47555a = r1
            r0.f47556b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.profiles.C r2 = new com.apple.android.music.profiles.C
            com.apple.android.music.profiles.CuratorLabelFragment r0 = r1.f47555a
            com.apple.android.music.profiles.W$d r1 = r1.f47556b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.profiles.C r0 = (com.apple.android.music.profiles.C) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            int r2 = com.apple.android.music.profiles.CuratorLabelFragment.f47557c
            com.apple.android.music.profiles.CuratorLabelFragment r2 = r1.f47555a
            com.apple.android.music.viewmodel.FloatingElementsViewModel r2 = r2.getFloatingElementsViewModel()
            com.apple.android.music.profiles.W$d r1 = r1.f47556b
            com.apple.android.music.profiles.d0 r1 = r1.f47682c
            boolean r0 = r1.f47717f
            if (r0 == 0) goto L1f
            boolean r1 = r1.f47719h
            if (r1 == 0) goto L1c
            com.apple.android.music.viewmodel.h r1 = com.apple.android.music.viewmodel.h.DARK
            goto L21
        L1c:
            com.apple.android.music.viewmodel.h r1 = com.apple.android.music.viewmodel.h.LIGHT
            goto L21
        L1f:
            com.apple.android.music.viewmodel.h r1 = com.apple.android.music.viewmodel.h.AUTO
        L21:
            r2.setSystemBarAppearance(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
