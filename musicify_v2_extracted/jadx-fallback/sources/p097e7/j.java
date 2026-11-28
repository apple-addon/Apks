package p097e7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements com.apple.mediaservices.amskit.fairplay.IMescalProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p301ob.e f57164a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.bootstrapper.amskit.MescalProvider", f = "MescalProvider.kt", l = {18}, m = "sign")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f57165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p097e7.j f57166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57167c;

        public a(p097e7.j r1, kotlin.coroutines.Continuation<? super e7.j.a> r2) {
                r0 = this;
                r0.f57166b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f57165a = r2
                int r2 = r1.f57167c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f57167c = r2
                e7.j r2 = r1.f57166b
                r0 = 0
                java.lang.Object r1 = r2.sign(r0, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.bootstrapper.amskit.MescalProvider", f = "MescalProvider.kt", l = {24}, m = "sign")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f57168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p097e7.j f57169b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57170c;

        public b(p097e7.j r1, kotlin.coroutines.Continuation<? super e7.j.b> r2) {
                r0 = this;
                r0.f57169b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f57168a = r2
                int r2 = r1.f57170c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f57170c = r2
                e7.j r2 = r1.f57169b
                r0 = 0
                java.lang.Object r1 = r2.sign(r0, r0, r0, r1)
                return r1
        }
    }

    public j(p301ob.e r1) {
            r0 = this;
            r0.<init>()
            r0.f57164a = r1
            return
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IMescalProvider
    public final java.lang.Object sign(com.apple.mediaservices.amskit.fairplay.PrimeReason r3, com.apple.mediaservices.amskit.bag.Bag r4, com.apple.mediaservices.amskit.AndroidBundleInfo r5, kotlin.coroutines.Continuation<? super byte[]> r6) {
            r2 = this;
            boolean r3 = r6 instanceof e7.j.b
            if (r3 == 0) goto L13
            r3 = r6
            e7.j$b r3 = (e7.j.b) r3
            int r4 = r3.f57170c
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r4 & r5
            if (r0 == 0) goto L13
            int r4 = r4 - r5
            r3.f57170c = r4
            goto L18
        L13:
            e7.j$b r3 = new e7.j$b
            r3.<init>(r2, r6)
        L18:
            java.lang.Object r2 = r3.f57168a
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.f57170c
            r6 = 1
            if (r5 == 0) goto L2f
            if (r5 != r6) goto L27
            p020ai.r.b(r2)
            goto L51
        L27:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r3)
            throw r2
        L2f:
            p020ai.r.b(r2)
            r2 = 0
            byte[] r2 = new byte[r2]
            ob.e r5 = new ob.e
            P8.a r0 = p242la.C5335f0.z()
            java.lang.String r1 = "timeLimited"
            com.apple.android.music.foothill.impl.e r0 = r0.b(r1)
            ob.e$b r1 = ob.e.b.TimeLimited
            r5.<init>(r0, r1)
            ob.e$a r0 = ob.e.a.AccountCreation
            r3.f57170c = r6
            java.io.Serializable r2 = r5.e(r0, r2, r3)
            if (r2 != r4) goto L51
            return r4
        L51:
            byte[] r2 = (byte[]) r2
            if (r2 == 0) goto L56
            return r2
        L56:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "Mescal sign failed"
            r2.<init>(r3)
            throw r2
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IMescalProvider
    public final java.lang.Object sign(byte[] r3, com.apple.mediaservices.amskit.bag.Bag r4, com.apple.mediaservices.amskit.AndroidBundleInfo r5, kotlin.coroutines.Continuation<? super byte[]> r6) {
            r2 = this;
            boolean r4 = r6 instanceof e7.j.a
            if (r4 == 0) goto L13
            r4 = r6
            e7.j$a r4 = (e7.j.a) r4
            int r5 = r4.f57167c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r5 & r0
            if (r1 == 0) goto L13
            int r5 = r5 - r0
            r4.f57167c = r5
            goto L18
        L13:
            e7.j$a r4 = new e7.j$a
            r4.<init>(r2, r6)
        L18:
            java.lang.Object r5 = r4.f57165a
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r4.f57167c
            r1 = 1
            if (r0 == 0) goto L2f
            if (r0 != r1) goto L27
            p020ai.r.b(r5)
            goto L3d
        L27:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r3)
            throw r2
        L2f:
            p020ai.r.b(r5)
            r4.f57167c = r1
            ob.e r2 = r2.f57164a
            java.io.Serializable r5 = r2.g(r3, r4)
            if (r5 != r6) goto L3d
            return r6
        L3d:
            byte[] r5 = (byte[]) r5
            if (r5 == 0) goto L42
            return r5
        L42:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "Mescal sign failed"
            r2.<init>(r3)
            throw r2
    }
}
