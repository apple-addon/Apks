package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1833h f41207a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.activity.ConsumptionOnlyActivity$observeAppEvents$1$1$invokeSuspend$$inlined$filter$1$2", f = "ConsumptionOnlyActivity.kt", l = {50}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.D f41210c;

        public a(com.apple.android.music.common.activity.D r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f41210c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f41208a = r2
                int r2 = r1.f41209b
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f41209b = r2
                com.apple.android.music.common.activity.D r2 = r1.f41210c
                r0 = 0
                java.lang.Object r1 = r2.emit(r0, r1)
                return r1
        }
    }

    public D(Qj.InterfaceC1833h r1) {
            r0 = this;
            r0.<init>()
            r0.f41207a = r1
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.android.music.common.activity.D.a
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.common.activity.D$a r0 = (com.apple.android.music.common.activity.D.a) r0
            int r1 = r0.f41209b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f41209b = r1
            goto L18
        L13:
            com.apple.android.music.common.activity.D$a r0 = new com.apple.android.music.common.activity.D$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f41208a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f41209b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L4a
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
            if (r6 == r2) goto L3f
            com.apple.android.music.viewmodel.e r2 = com.apple.android.music.viewmodel.e.SUBSCRIPTION_STATUS_CHANGED
            if (r6 != r2) goto L4a
        L3f:
            r0.f41209b = r3
            Qj.h r4 = r4.f41207a
            java.lang.Object r4 = r4.emit(r5, r0)
            if (r4 != r1) goto L4a
            return r1
        L4a:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
