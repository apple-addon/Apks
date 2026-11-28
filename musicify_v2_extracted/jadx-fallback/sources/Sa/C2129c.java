package Sa;

/* JADX INFO: renamed from: Sa.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2129c<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1833h f19265a;

    /* JADX INFO: renamed from: Sa.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$observeSubscriptionChanges$3$invokeSuspend$$inlined$filter$2$2", f = "AccountSettingsSubscriptionViewModel.kt", l = {50}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f19266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f19267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Sa.C2129c f19268c;

        public a(Sa.C2129c r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f19268c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f19266a = r2
                int r2 = r1.f19267b
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f19267b = r2
                Sa.c r2 = r1.f19268c
                r0 = 0
                java.lang.Object r1 = r2.emit(r0, r1)
                return r1
        }
    }

    public C2129c(Qj.InterfaceC1833h r1) {
            r0 = this;
            r0.<init>()
            r0.f19265a = r1
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
            r4 = this;
            boolean r0 = r6 instanceof Sa.C2129c.a
            if (r0 == 0) goto L13
            r0 = r6
            Sa.c$a r0 = (Sa.C2129c.a) r0
            int r1 = r0.f19267b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f19267b = r1
            goto L18
        L13:
            Sa.c$a r0 = new Sa.c$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f19266a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f19267b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L50
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            r6 = r5
            P9.a r6 = (P9.a) r6
            java.lang.Object r6 = r6.f15328b
            boolean r2 = r6 instanceof P9.i
            if (r2 == 0) goto L3e
            P9.i r6 = (P9.i) r6
            goto L3f
        L3e:
            r6 = 0
        L3f:
            if (r6 == 0) goto L50
            boolean r6 = r6.f15357b
            if (r6 != r3) goto L50
            r0.f19267b = r3
            Qj.h r4 = r4.f19265a
            java.lang.Object r4 = r4.emit(r5, r0)
            if (r4 != r1) goto L50
            return r1
        L50:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
