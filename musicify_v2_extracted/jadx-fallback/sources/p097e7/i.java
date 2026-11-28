package p097e7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.bootstrapper.amskit.GooglePlayIntegrityProvider", f = "GooglePlayIntegrityProvider.kt", l = {13}, m = "getAppIntegrityToken")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f57161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p097e7.i f57162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57163c;

        public a(p097e7.i r1, kotlin.coroutines.Continuation<? super e7.i.a> r2) {
                r0 = this;
                r0.f57162b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f57161a = r2
                int r2 = r1.f57163c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f57163c = r2
                e7.i r2 = r1.f57162b
                java.lang.Object r1 = r2.getAppIntegrityToken(r1)
                return r1
        }
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider
    public final java.lang.Object getAppIntegrityToken(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider.AppIntegrityData> r5) {
            r4 = this;
            boolean r0 = r5 instanceof e7.i.a
            if (r0 == 0) goto L13
            r0 = r5
            e7.i$a r0 = (e7.i.a) r0
            int r1 = r0.f57163c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f57163c = r1
            goto L18
        L13:
            e7.i$a r0 = new e7.i$a
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r4 = r0.f57161a
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f57163c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L40
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            com.apple.android.music.utils.c r4 = new com.apple.android.music.utils.c
            r4.<init>()
            r0.f57163c = r2
            java.lang.Object r4 = r4.a(r0)
            if (r4 != r5) goto L40
            return r5
        L40:
            java.lang.String r4 = (java.lang.String) r4
            lb.a r5 = Oc.c.h()
            r5.a()
            if (r4 != 0) goto L4d
            r4 = 0
            return r4
        L4d:
            com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider$AppIntegrityData r5 = new com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider$AppIntegrityData
            java.lang.String r0 = "com.apple.android.music"
            r5.<init>(r4, r0)
            return r5
    }
}
