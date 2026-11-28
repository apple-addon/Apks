package com.apple.android.music.common.fragment;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$PlayerListener$handleStateChange$1", f = "MusicContentFragment.kt", l = {1774, 1924}, m = "invokeSuspend")
public final class l extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MusicContentFragment f41567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f41568c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MusicContentFragment f41569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f41570b;

        public a(MusicContentFragment musicContentFragment, boolean z10) {
            this.f41569a = musicContentFragment;
            this.f41570b = z10;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            MusicContentFragment.j1(this.f41569a, A.b.g() && this.f41570b);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(MusicContentFragment musicContentFragment, boolean z10, Continuation<? super l> continuation) {
        super(2, continuation);
        this.f41567b = musicContentFragment;
        this.f41568c = z10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new l(this.f41567b, this.f41568c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((l) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        if (androidx.lifecycle.k0.a(r5, r6, r7, r8, r9, r11) == r0) goto L29;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f41566a
            com.apple.android.music.common.fragment.MusicContentFragment r2 = r11.f41567b
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L13
            p020ai.r.b(r12)
            goto L7f
        L13:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L1b:
            p020ai.r.b(r12)
            goto L2b
        L1f:
            p020ai.r.b(r12)
            r11.f41566a = r4
            java.lang.Object r12 = com.apple.android.music.common.views.G.i(r2, r11)
            if (r12 != r0) goto L2b
            goto L7e
        L2b:
            androidx.lifecycle.C r12 = (androidx.lifecycle.C) r12
            androidx.lifecycle.u r5 = r12.getLifecycle()
            androidx.lifecycle.u$b r6 = androidx.lifecycle.AbstractC2922u.b.CREATED
            Xj.c r12 = Nj.Y.f13596a
            Oj.e r12 = Uj.q.f22955a
            Oj.e r8 = r12.z0()
            ei.e r12 = r11.getContext()
            boolean r7 = r8.o0(r12)
            boolean r12 = r11.f41568c
            if (r7 != 0) goto L70
            androidx.lifecycle.u$b r1 = r5.b()
            androidx.lifecycle.u$b r9 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            if (r1 == r9) goto L69
            androidx.lifecycle.u$b r1 = r5.b()
            int r1 = r1.compareTo(r6)
            if (r1 < 0) goto L70
            boolean r11 = A.b.g()
            if (r11 == 0) goto L62
            if (r12 == 0) goto L62
            goto L63
        L62:
            r4 = 0
        L63:
            com.apple.android.music.common.fragment.MusicContentFragment.j1(r2, r4)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            goto L7f
        L69:
            androidx.lifecycle.y r11 = new androidx.lifecycle.y
            r12 = 0
            r11.<init>(r12)
            throw r11
        L70:
            com.apple.android.music.common.fragment.l$a r9 = new com.apple.android.music.common.fragment.l$a
            r9.<init>(r2, r12)
            r11.f41566a = r3
            r10 = r11
            java.lang.Object r11 = androidx.lifecycle.k0.a(r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L7f
        L7e:
            return r0
        L7f:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.fragment.l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
