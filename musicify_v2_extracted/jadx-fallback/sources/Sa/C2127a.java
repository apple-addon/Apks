package Sa;

/* JADX INFO: renamed from: Sa.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2127a<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1833h f19251a;

    /* JADX INFO: renamed from: Sa.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$observeSubscriptionChanges$1$invokeSuspend$$inlined$filter$1$2", f = "AccountSettingsSubscriptionViewModel.kt", l = {50}, m = "emit")
    public static final class C0199a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f19252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f19253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Sa.C2127a f19254c;

        public C0199a(Sa.C2127a r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f19254c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f19252a = r2
                int r2 = r1.f19253b
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f19253b = r2
                Sa.a r2 = r1.f19254c
                r0 = 0
                java.lang.Object r1 = r2.emit(r0, r1)
                return r1
        }
    }

    public C2127a(Qj.InterfaceC1833h r1) {
            r0 = this;
            r0.<init>()
            r0.f19251a = r1
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
            r4 = this;
            boolean r0 = r6 instanceof Sa.C2127a.C0199a
            if (r0 == 0) goto L13
            r0 = r6
            Sa.a$a r0 = (Sa.C2127a.C0199a) r0
            int r1 = r0.f19253b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f19253b = r1
            goto L18
        L13:
            Sa.a$a r0 = new Sa.a$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f19252a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f19253b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L44
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            r6 = r5
            com.apple.android.music.model.subscription.MusicStatus r6 = (com.apple.android.music.model.subscription.MusicStatus) r6
            com.apple.android.music.model.subscription.MusicStatus r2 = com.apple.android.music.model.subscription.MusicStatus.DISABLED
            if (r6 != r2) goto L44
            r0.f19253b = r3
            Qj.h r4 = r4.f19251a
            java.lang.Object r4 = r4.emit(r5, r0)
            if (r4 != r1) goto L44
            return r1
        L44:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
