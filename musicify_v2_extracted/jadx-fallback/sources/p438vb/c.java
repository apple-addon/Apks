package p438vb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p438vb.c f77592a = null;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.storeapi.operations.icloud.ICloudBagProvider", f = "ICloudExtensions.kt", l = {99}, m = "getUrl")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f77593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f77594b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p438vb.c f77595c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f77596d;

        public a(p438vb.c r1, kotlin.coroutines.Continuation<? super vb.c.a> r2) {
                r0 = this;
                r0.f77595c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f77594b = r2
                int r2 = r1.f77596d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f77596d = r2
                vb.c r2 = r1.f77595c
                r0 = 0
                java.lang.Object r1 = r2.b(r0, r1)
                return r1
        }
    }

    static {
            vb.c r0 = new vb.c
            r0.<init>()
            p438vb.c.f77592a = r0
            return
    }

    public final java.lang.Object a(p150gi.c r6) {
            r5 = this;
            boolean r0 = r6 instanceof p438vb.b
            if (r0 == 0) goto L13
            r0 = r6
            vb.b r0 = (p438vb.b) r0
            int r1 = r0.f77591c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f77591c = r1
            goto L18
        L13:
            vb.b r0 = new vb.b
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r5 = r0.f77589a
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f77591c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r5)
            goto L93
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            p020ai.r.b(r5)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r5 = new com.apple.android.music.storeapi.modelprivate.Request$Builder
            r5.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            com.apple.android.music.storeapi.modelprivate.Request$Builder r5 = r5.setMethod(r1)
            java.lang.String r1 = "https://setup.icloud.com/configurations/init"
            android.net.Uri r1 = android.net.Uri.parse(r1)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r5 = r5.setUri(r1)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r5 = r5.enableCache(r2)
            com.apple.android.music.storeapi.modelprivate.Request r5 = r5.build()
            com.apple.android.music.storeapi.modelprivate.Headers r1 = r5.getHeaders()
            java.lang.String r3 = p438vb.e.b()
            java.lang.String r4 = "X-MMe-Client-Info"
            r1.set(r4, r3)
            com.apple.android.music.storeapi.modelprivate.Headers r1 = r5.getHeaders()
            java.util.Locale r3 = java.util.Locale.getDefault()
            java.lang.String r3 = r3.getCountry()
            if (r3 == 0) goto L70
            int r4 = r3.length()
            if (r4 != 0) goto L72
        L70:
            java.lang.String r3 = "US"
        L72:
            java.lang.String r4 = "X-MMe-Country"
            r1.set(r4, r3)
            com.apple.android.music.storeapi.modelprivate.Headers r1 = r5.getHeaders()
            java.lang.String r3 = p438vb.e.c()
            java.lang.String r4 = "Accept-Language"
            r1.set(r4, r3)
            sb.d$b r1 = p382sb.d.f75574a
            sb.c r1 = sb.d.a.a()
            r0.f77591c = r2
            java.lang.Object r5 = r1.a(r5, r0)
            if (r5 != r6) goto L93
            return r6
        L93:
            com.apple.android.music.storeapi.modelprivate.Response r5 = (com.apple.android.music.storeapi.modelprivate.Response) r5
            java.lang.String r5 = r5.bodyAsString()
            java.lang.String r6 = "json"
            kotlin.jvm.internal.l.g(r5, r6)
            com.google.gson.Gson r6 = new com.google.gson.Gson
            r6.<init>()
            java.lang.Class<vb.a> r0 = p438vb.a.class
            java.lang.Object r5 = r6.fromJson(r5, r0)
            java.lang.String r6 = "fromJson(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            vb.a r5 = (p438vb.a) r5
            return r5
    }

    public final java.lang.Object b(java.lang.String r5, kotlin.coroutines.Continuation<? super java.lang.String> r6) {
            r4 = this;
            boolean r0 = r6 instanceof vb.c.a
            if (r0 == 0) goto L13
            r0 = r6
            vb.c$a r0 = (vb.c.a) r0
            int r1 = r0.f77596d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f77596d = r1
            goto L18
        L13:
            vb.c$a r0 = new vb.c$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f77594b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f77596d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.lang.String r5 = r0.f77593a
            p020ai.r.b(r6)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r6)
            r0.f77593a = r5
            r0.f77596d = r3
            java.lang.Object r6 = r4.a(r0)
            if (r6 != r1) goto L3f
            return r1
        L3f:
            vb.a r6 = (p438vb.a) r6
            java.lang.String r4 = r6.a(r5)
            return r4
    }
}
