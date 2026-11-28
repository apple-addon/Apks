package com.apple.android.music.commerce.fragments;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3381o<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1833h f40264a;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.o$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.fragments.OffersBaseFragment$listenToAppEvents$1$invokeSuspend$$inlined$filter$1$2", f = "OffersBaseFragment.kt", l = {50}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f40265a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f40266b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.C3381o f40267c;

        public a(com.apple.android.music.commerce.fragments.C3381o r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f40267c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f40265a = r2
                int r2 = r1.f40266b
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f40266b = r2
                com.apple.android.music.commerce.fragments.o r2 = r1.f40267c
                r0 = 0
                java.lang.Object r1 = r2.emit(r0, r1)
                return r1
        }
    }

    public C3381o(Qj.InterfaceC1833h r1) {
            r0 = this;
            r0.<init>()
            r0.f40264a = r1
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.android.music.commerce.fragments.C3381o.a
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.commerce.fragments.o$a r0 = (com.apple.android.music.commerce.fragments.C3381o.a) r0
            int r1 = r0.f40266b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f40266b = r1
            goto L18
        L13:
            com.apple.android.music.commerce.fragments.o$a r0 = new com.apple.android.music.commerce.fragments.o$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f40265a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f40266b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L4e
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            r6 = r5
            P9.a r6 = (P9.a) r6
            com.apple.android.music.viewmodel.e r6 = r6.f15327a
            com.apple.android.music.viewmodel.e r2 = com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE
            if (r6 == r2) goto L43
            com.apple.android.music.viewmodel.e r2 = com.apple.android.music.viewmodel.e.AGE_VERIFICATION_EXPIRATION_DATE
            if (r6 == r2) goto L43
            com.apple.android.music.viewmodel.e r2 = com.apple.android.music.viewmodel.e.SUBSCRIPTION_STATUS_CHANGED
            if (r6 != r2) goto L4e
        L43:
            r0.f40266b = r3
            Qj.h r4 = r4.f40264a
            java.lang.Object r4 = r4.emit(r5, r0)
            if (r4 != r1) goto L4e
            return r1
        L4e:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
