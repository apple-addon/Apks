package com.apple.android.music.common.fragment;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$PlayerListener$handleStateChange$2", f = "MusicContentFragment.kt", l = {1785, 1924}, m = "invokeSuspend")
public final class m extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MusicContentFragment f41572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MusicContentFragment.C3462c f41573c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MusicContentFragment.C3462c f41574a;

        public a(MusicContentFragment.C3462c c3462c) {
            this.f41574a = c3462c;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            MusicContentFragment.C3462c.i(this.f41574a);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(MusicContentFragment musicContentFragment, MusicContentFragment.C3462c c3462c, Continuation<? super m> continuation) {
        super(2, continuation);
        this.f41572b = musicContentFragment;
        this.f41573c = c3462c;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m(this.f41572b, this.f41573c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if (androidx.lifecycle.k0.a(r3, r4, r5, r6, r7, r9) == r0) goto L24;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f41571a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r10)
            goto L74
        L10:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L18:
            p020ai.r.b(r10)
            goto L2a
        L1c:
            p020ai.r.b(r10)
            r9.f41571a = r3
            com.apple.android.music.common.fragment.MusicContentFragment r10 = r9.f41572b
            java.lang.Object r10 = com.apple.android.music.common.views.G.i(r10, r9)
            if (r10 != r0) goto L2a
            goto L73
        L2a:
            androidx.lifecycle.C r10 = (androidx.lifecycle.C) r10
            androidx.lifecycle.u r3 = r10.getLifecycle()
            androidx.lifecycle.u$b r4 = androidx.lifecycle.AbstractC2922u.b.CREATED
            Xj.c r10 = Nj.Y.f13596a
            Oj.e r10 = Uj.q.f22955a
            Oj.e r6 = r10.z0()
            ei.e r10 = r9.getContext()
            boolean r5 = r6.o0(r10)
            com.apple.android.music.common.fragment.MusicContentFragment$c r10 = r9.f41573c
            if (r5 != 0) goto L65
            androidx.lifecycle.u$b r1 = r3.b()
            androidx.lifecycle.u$b r7 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            if (r1 == r7) goto L5e
            androidx.lifecycle.u$b r1 = r3.b()
            int r1 = r1.compareTo(r4)
            if (r1 < 0) goto L65
            com.apple.android.music.common.fragment.MusicContentFragment.C3462c.i(r10)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            goto L74
        L5e:
            androidx.lifecycle.y r9 = new androidx.lifecycle.y
            r10 = 0
            r9.<init>(r10)
            throw r9
        L65:
            com.apple.android.music.common.fragment.m$a r7 = new com.apple.android.music.common.fragment.m$a
            r7.<init>(r10)
            r9.f41571a = r2
            r8 = r9
            java.lang.Object r9 = androidx.lifecycle.k0.a(r3, r4, r5, r6, r7, r8)
            if (r9 != r0) goto L74
        L73:
            return r0
        L74:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.fragment.m.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
