package com.apple.android.music.sdk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 '2\u00020\u0001:\u0005()*+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b\r\u0010\nJ\u0010\u0010\u000e\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u000e\u0010\u0006J\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u0016\u0010%\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006-"}, d2 = {"Lcom/apple/android/music/sdk/SdkLandingViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "", "signIn", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "buyParams", "subscribe", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "developerToken", "", "fetchMusicUserToken", "isSubscribed", "processResult", "()Z", "Lcom/apple/android/music/sdk/SdkLandingViewModel$d;", "request", "execute", "(Lcom/apple/android/music/sdk/SdkLandingViewModel$d;)V", "granted", "onConsentResult", "(Z)V", "LQj/j0;", "Lcom/apple/android/music/sdk/SdkLandingViewModel$e;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "LNj/r0;", "job", "LNj/r0;", "Lcom/apple/android/music/sdk/SdkLandingViewModel$d;", "resultProcessed", "Z", "Companion", "a", "b", "c", "e", "d", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SdkLandingViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    public static final com.apple.android.music.sdk.SdkLandingViewModel.a Companion = null;
    private static final java.lang.String TAG = "SdkLandingViewModel";
    private final Qj.j0<com.apple.android.music.sdk.SdkLandingViewModel.e> _state;
    private Nj.InterfaceC1721r0 job;
    private com.apple.android.music.sdk.SdkLandingViewModel.d request;
    private boolean resultProcessed;
    private final Qj.x0<com.apple.android.music.sdk.SdkLandingViewModel.e> state;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<com.apple.android.music.sdk.SdkLandingViewModel.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.sdk.SdkLandingViewModel.b[] $VALUES = null;
        public static final com.apple.android.music.sdk.SdkLandingViewModel.b CONSENT_DENIED = null;
        public static final com.apple.android.music.sdk.SdkLandingViewModel.b NO_SUBSCRIPTION = null;
        public static final com.apple.android.music.sdk.SdkLandingViewModel.b SIGN_IN_CANCELLED = null;
        public static final com.apple.android.music.sdk.SdkLandingViewModel.b TOKEN_FETCH_FAILED = null;

        static {
                com.apple.android.music.sdk.SdkLandingViewModel$b r0 = new com.apple.android.music.sdk.SdkLandingViewModel$b
                java.lang.String r1 = "SIGN_IN_CANCELLED"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.sdk.SdkLandingViewModel.b.SIGN_IN_CANCELLED = r0
                com.apple.android.music.sdk.SdkLandingViewModel$b r1 = new com.apple.android.music.sdk.SdkLandingViewModel$b
                java.lang.String r2 = "NO_SUBSCRIPTION"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.sdk.SdkLandingViewModel.b.NO_SUBSCRIPTION = r1
                com.apple.android.music.sdk.SdkLandingViewModel$b r2 = new com.apple.android.music.sdk.SdkLandingViewModel$b
                java.lang.String r3 = "CONSENT_DENIED"
                r4 = 2
                r2.<init>(r3, r4)
                com.apple.android.music.sdk.SdkLandingViewModel.b.CONSENT_DENIED = r2
                com.apple.android.music.sdk.SdkLandingViewModel$b r3 = new com.apple.android.music.sdk.SdkLandingViewModel$b
                java.lang.String r4 = "TOKEN_FETCH_FAILED"
                r5 = 3
                r3.<init>(r4, r5)
                com.apple.android.music.sdk.SdkLandingViewModel.b.TOKEN_FETCH_FAILED = r3
                com.apple.android.music.sdk.SdkLandingViewModel$b[] r0 = new com.apple.android.music.sdk.SdkLandingViewModel.b[]{r0, r1, r2, r3}
                com.apple.android.music.sdk.SdkLandingViewModel.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.sdk.SdkLandingViewModel.b.$ENTRIES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.sdk.SdkLandingViewModel.b valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.sdk.SdkLandingViewModel$b> r0 = com.apple.android.music.sdk.SdkLandingViewModel.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.sdk.SdkLandingViewModel$b r1 = (com.apple.android.music.sdk.SdkLandingViewModel.b) r1
                return r1
        }

        public static com.apple.android.music.sdk.SdkLandingViewModel.b[] values() {
                com.apple.android.music.sdk.SdkLandingViewModel$b[] r0 = com.apple.android.music.sdk.SdkLandingViewModel.b.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.sdk.SdkLandingViewModel$b[] r0 = (com.apple.android.music.sdk.SdkLandingViewModel.b[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f48764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f48765b;

        public c(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "token"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f48764a = r2
                r1.f48765b = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.sdk.SdkLandingViewModel.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.sdk.SdkLandingViewModel$c r5 = (com.apple.android.music.sdk.SdkLandingViewModel.c) r5
                java.lang.String r1 = r5.f48764a
                java.lang.String r3 = r4.f48764a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r4 = r4.f48765b
                java.lang.String r5 = r5.f48765b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                java.lang.String r0 = r1.f48764a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.lang.String r1 = r1.f48765b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "MusicUserToken(token=***, storeFront="
                r0.<init>(r1)
                java.lang.String r2 = r2.f48765b
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f48766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f48767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f48768c;

        public d(java.lang.String r1, java.lang.String r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f48766a = r1
                r0.f48767b = r2
                r0.f48768c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.sdk.SdkLandingViewModel.d
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.sdk.SdkLandingViewModel$d r5 = (com.apple.android.music.sdk.SdkLandingViewModel.d) r5
                java.lang.String r1 = r5.f48766a
                java.lang.String r3 = r4.f48766a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f48767b
                java.lang.String r3 = r5.f48767b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                boolean r4 = r4.f48768c
                boolean r5 = r5.f48768c
                if (r4 == r5) goto L29
                return r2
            L29:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                r0 = 0
                java.lang.String r1 = r3.f48766a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                int r1 = r1 * 31
                java.lang.String r2 = r3.f48767b
                if (r2 != 0) goto L12
                goto L16
            L12:
                int r0 = r2.hashCode()
            L16:
                int r1 = r1 + r0
                int r1 = r1 * 31
                boolean r3 = r3.f48768c
                int r3 = java.lang.Boolean.hashCode(r3)
                int r3 = r3 + r1
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Request(developerToken="
                r0.<init>(r1)
                java.lang.String r1 = r2.f48766a
                r0.append(r1)
                java.lang.String r1 = ", buyParams="
                r0.append(r1)
                java.lang.String r1 = r2.f48767b
                r0.append(r1)
                java.lang.String r1 = ", isTrustedApp="
                r0.append(r1)
                boolean r2 = r2.f48768c
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f48769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f48770b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f48771c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f48772d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final com.apple.android.music.sdk.SdkLandingViewModel.c f48773e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final com.apple.android.music.sdk.SdkLandingViewModel.b f48774f;

        public e() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public /* synthetic */ e(int r8) {
                r7 = this;
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r0 = r7
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return
        }

        public e(boolean r1, boolean r2, boolean r3, boolean r4, com.apple.android.music.sdk.SdkLandingViewModel.c r5, com.apple.android.music.sdk.SdkLandingViewModel.b r6) {
                r0 = this;
                r0.<init>()
                r0.f48769a = r1
                r0.f48770b = r2
                r0.f48771c = r3
                r0.f48772d = r4
                r0.f48773e = r5
                r0.f48774f = r6
                return
        }

        public static com.apple.android.music.sdk.SdkLandingViewModel.e a(com.apple.android.music.sdk.SdkLandingViewModel.e r9, boolean r10, com.apple.android.music.sdk.SdkLandingViewModel.c r11, com.apple.android.music.sdk.SdkLandingViewModel.b r12, int r13) {
                r0 = r13 & 1
                r1 = 1
                if (r0 == 0) goto L9
                boolean r0 = r9.f48769a
                r3 = r0
                goto La
            L9:
                r3 = r1
            La:
                r0 = r13 & 2
                if (r0 == 0) goto L12
                boolean r0 = r9.f48770b
                r4 = r0
                goto L13
            L12:
                r4 = r1
            L13:
                r0 = r13 & 4
                if (r0 == 0) goto L19
                boolean r10 = r9.f48771c
            L19:
                r5 = r10
                r10 = r13 & 8
                if (r10 == 0) goto L20
                boolean r1 = r9.f48772d
            L20:
                r6 = r1
                r10 = r13 & 16
                if (r10 == 0) goto L27
                com.apple.android.music.sdk.SdkLandingViewModel$c r11 = r9.f48773e
            L27:
                r7 = r11
                r10 = r13 & 32
                if (r10 == 0) goto L2e
                com.apple.android.music.sdk.SdkLandingViewModel$b r12 = r9.f48774f
            L2e:
                r8 = r12
                r9.getClass()
                com.apple.android.music.sdk.SdkLandingViewModel$e r2 = new com.apple.android.music.sdk.SdkLandingViewModel$e
                r2.<init>(r3, r4, r5, r6, r7, r8)
                return r2
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.sdk.SdkLandingViewModel.e
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.sdk.SdkLandingViewModel$e r5 = (com.apple.android.music.sdk.SdkLandingViewModel.e) r5
                boolean r1 = r5.f48769a
                boolean r3 = r4.f48769a
                if (r3 == r1) goto L13
                return r2
            L13:
                boolean r1 = r4.f48770b
                boolean r3 = r5.f48770b
                if (r1 == r3) goto L1a
                return r2
            L1a:
                boolean r1 = r4.f48771c
                boolean r3 = r5.f48771c
                if (r1 == r3) goto L21
                return r2
            L21:
                boolean r1 = r4.f48772d
                boolean r3 = r5.f48772d
                if (r1 == r3) goto L28
                return r2
            L28:
                com.apple.android.music.sdk.SdkLandingViewModel$c r1 = r4.f48773e
                com.apple.android.music.sdk.SdkLandingViewModel$c r3 = r5.f48773e
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L33
                return r2
            L33:
                com.apple.android.music.sdk.SdkLandingViewModel$b r4 = r4.f48774f
                com.apple.android.music.sdk.SdkLandingViewModel$b r5 = r5.f48774f
                if (r4 == r5) goto L3a
                return r2
            L3a:
                return r0
        }

        public final int hashCode() {
                r4 = this;
                boolean r0 = r4.f48769a
                int r0 = java.lang.Boolean.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                boolean r2 = r4.f48770b
                int r0 = F9.j.b(r0, r1, r2)
                boolean r2 = r4.f48771c
                int r0 = F9.j.b(r0, r1, r2)
                boolean r2 = r4.f48772d
                int r0 = F9.j.b(r0, r1, r2)
                r2 = 0
                com.apple.android.music.sdk.SdkLandingViewModel$c r3 = r4.f48773e
                if (r3 != 0) goto L22
                r3 = r2
                goto L26
            L22:
                int r3 = r3.hashCode()
            L26:
                int r0 = r0 + r3
                int r0 = r0 * r1
                com.apple.android.music.sdk.SdkLandingViewModel$b r4 = r4.f48774f
                if (r4 != 0) goto L2d
                goto L31
            L2d:
                int r2 = r4.hashCode()
            L31:
                int r0 = r0 + r2
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "State(signedIn="
                r0.<init>(r1)
                boolean r1 = r2.f48769a
                r0.append(r1)
                java.lang.String r1 = ", subscribed="
                r0.append(r1)
                boolean r1 = r2.f48770b
                r0.append(r1)
                java.lang.String r1 = ", consentRequired="
                r0.append(r1)
                boolean r1 = r2.f48771c
                r0.append(r1)
                java.lang.String r1 = ", consentGranted="
                r0.append(r1)
                boolean r1 = r2.f48772d
                r0.append(r1)
                java.lang.String r1 = ", token="
                r0.append(r1)
                com.apple.android.music.sdk.SdkLandingViewModel$c r1 = r2.f48773e
                r0.append(r1)
                java.lang.String r1 = ", failure="
                r0.append(r1)
                com.apple.android.music.sdk.SdkLandingViewModel$b r2 = r2.f48774f
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SdkLandingViewModel$execute$1", f = "SdkLandingViewModel.kt", l = {126, 127, 132}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.sdk.SdkLandingViewModel.e f48776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.sdk.SdkLandingViewModel.d f48777c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.sdk.SdkLandingViewModel f48778d;

        public f(com.apple.android.music.sdk.SdkLandingViewModel.e r1, com.apple.android.music.sdk.SdkLandingViewModel.d r2, com.apple.android.music.sdk.SdkLandingViewModel r3, kotlin.coroutines.Continuation<? super com.apple.android.music.sdk.SdkLandingViewModel.f> r4) {
                r0 = this;
                r0.f48776b = r1
                r0.f48777c = r2
                r0.f48778d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.sdk.SdkLandingViewModel$f r3 = new com.apple.android.music.sdk.SdkLandingViewModel$f
                com.apple.android.music.sdk.SdkLandingViewModel$d r0 = r2.f48777c
                com.apple.android.music.sdk.SdkLandingViewModel r1 = r2.f48778d
                com.apple.android.music.sdk.SdkLandingViewModel$e r2 = r2.f48776b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.sdk.SdkLandingViewModel$f r0 = (com.apple.android.music.sdk.SdkLandingViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f48775a
                com.apple.android.music.sdk.SdkLandingViewModel$d r2 = r8.f48777c
                com.apple.android.music.sdk.SdkLandingViewModel r3 = r8.f48778d
                r4 = 1
                r5 = 0
                r6 = 3
                r7 = 2
                if (r1 == 0) goto L29
                if (r1 == r4) goto L25
                if (r1 == r7) goto L21
                if (r1 != r6) goto L19
                p020ai.r.b(r9)     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                goto Lce
            L19:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L21:
                p020ai.r.b(r9)     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                goto L6f
            L25:
                p020ai.r.b(r9)     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                goto L4b
            L29:
                p020ai.r.b(r9)
                com.apple.android.music.sdk.SdkLandingViewModel.access$getTAG$cp()
                com.apple.android.music.sdk.SdkLandingViewModel$e r9 = r8.f48776b
                java.util.Objects.toString(r9)
                Qj.j0 r9 = com.apple.android.music.sdk.SdkLandingViewModel.access$get_state$p(r3)     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                java.lang.Object r9 = r9.getValue()     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                com.apple.android.music.sdk.SdkLandingViewModel$e r9 = (com.apple.android.music.sdk.SdkLandingViewModel.e) r9     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                boolean r9 = r9.f48769a     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                if (r9 != 0) goto L56
                r8.f48775a = r4     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                java.lang.Object r9 = com.apple.android.music.sdk.SdkLandingViewModel.access$signIn(r3, r8)     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                if (r9 != r0) goto L4b
                goto Lb0
            L4b:
                java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                boolean r9 = r9.booleanValue()     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                if (r9 != 0) goto L56
                kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                return r8
            L56:
                Qj.j0 r9 = com.apple.android.music.sdk.SdkLandingViewModel.access$get_state$p(r3)     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                java.lang.Object r9 = r9.getValue()     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                com.apple.android.music.sdk.SdkLandingViewModel$e r9 = (com.apple.android.music.sdk.SdkLandingViewModel.e) r9     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                boolean r9 = r9.f48770b     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                if (r9 != 0) goto L7a
                java.lang.String r9 = r2.f48767b     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                r8.f48775a = r7     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                java.lang.Object r9 = com.apple.android.music.sdk.SdkLandingViewModel.access$subscribe(r3, r9, r8)     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                if (r9 != r0) goto L6f
                goto Lb0
            L6f:
                java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                boolean r9 = r9.booleanValue()     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                if (r9 != 0) goto L7a
                kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                return r8
            L7a:
                boolean r9 = r2.f48768c     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                if (r9 != 0) goto La6
                Qj.j0 r9 = com.apple.android.music.sdk.SdkLandingViewModel.access$get_state$p(r3)     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                java.lang.Object r9 = r9.getValue()     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                com.apple.android.music.sdk.SdkLandingViewModel$e r9 = (com.apple.android.music.sdk.SdkLandingViewModel.e) r9     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                boolean r9 = r9.f48772d     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                if (r9 != 0) goto La6
                Qj.j0 r8 = com.apple.android.music.sdk.SdkLandingViewModel.access$get_state$p(r3)     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
            L90:
                java.lang.Object r9 = r8.getValue()     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                r0 = r9
                com.apple.android.music.sdk.SdkLandingViewModel$e r0 = (com.apple.android.music.sdk.SdkLandingViewModel.e) r0     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                r1 = 59
                com.apple.android.music.sdk.SdkLandingViewModel$e r0 = com.apple.android.music.sdk.SdkLandingViewModel.e.a(r0, r4, r5, r5, r1)     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                boolean r9 = r8.compareAndSet(r9, r0)     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                if (r9 == 0) goto L90
                kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                return r8
            La6:
                java.lang.String r9 = r2.f48766a     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                r8.f48775a = r6     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                java.lang.Object r8 = com.apple.android.music.sdk.SdkLandingViewModel.access$fetchMusicUserToken(r3, r9, r8)     // Catch: java.lang.Exception -> Lb1 java.util.concurrent.CancellationException -> Ld1
                if (r8 != r0) goto Lce
            Lb0:
                return r0
            Lb1:
                com.apple.android.music.sdk.SdkLandingViewModel.access$getTAG$cp()
                Qj.j0 r8 = com.apple.android.music.sdk.SdkLandingViewModel.access$get_state$p(r3)
            Lb8:
                java.lang.Object r9 = r8.getValue()
                r0 = r9
                com.apple.android.music.sdk.SdkLandingViewModel$e r0 = (com.apple.android.music.sdk.SdkLandingViewModel.e) r0
                com.apple.android.music.sdk.SdkLandingViewModel$b r1 = com.apple.android.music.sdk.SdkLandingViewModel.b.TOKEN_FETCH_FAILED
                r2 = 31
                r3 = 0
                com.apple.android.music.sdk.SdkLandingViewModel$e r0 = com.apple.android.music.sdk.SdkLandingViewModel.e.a(r0, r3, r5, r1, r2)
                boolean r9 = r8.compareAndSet(r9, r0)
                if (r9 == 0) goto Lb8
            Lce:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            Ld1:
                r8 = move-exception
                com.apple.android.music.sdk.SdkLandingViewModel.access$getTAG$cp()
                throw r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SdkLandingViewModel", f = "SdkLandingViewModel.kt", l = {206}, m = "fetchMusicUserToken")
    public static final class g extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.sdk.SdkLandingViewModel f48779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48780b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.sdk.SdkLandingViewModel f48781c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f48782d;

        public g(com.apple.android.music.sdk.SdkLandingViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.sdk.SdkLandingViewModel.g> r2) {
                r0 = this;
                r0.f48781c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f48780b = r2
                int r2 = r1.f48782d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f48782d = r2
                com.apple.android.music.sdk.SdkLandingViewModel r2 = r1.f48781c
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.sdk.SdkLandingViewModel.access$fetchMusicUserToken(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SdkLandingViewModel$fetchMusicUserToken$tokenFetched$1", f = "SdkLandingViewModel.kt", l = {209, 209}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Pair<? extends java.lang.String, ? extends java.lang.String>>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48785c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.sdk.SdkLandingViewModel$fetchMusicUserToken$tokenFetched$1$storeFront$1", f = "SdkLandingViewModel.kt", l = {208}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f48786a;

            public a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.sdk.SdkLandingViewModel$h$a r0 = new com.apple.android.music.sdk.SdkLandingViewModel$h$a
                    r1 = 2
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.sdk.SdkLandingViewModel$h$a r0 = (com.apple.android.music.sdk.SdkLandingViewModel.h.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f48786a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    return r4
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    w9.a r4 = E.a.h()
                    r3.f48786a = r2
                    w9.Q r4 = (p455w9.Q) r4
                    java.lang.Object r3 = r4.f0(r3)
                    if (r3 != r0) goto L27
                    return r0
                L27:
                    return r3
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.sdk.SdkLandingViewModel$fetchMusicUserToken$tokenFetched$1$token$1", f = "SdkLandingViewModel.kt", l = {207}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f48787a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f48788b;

            public b(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.android.music.sdk.SdkLandingViewModel.h.b> r2) {
                    r0 = this;
                    r0.f48788b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.sdk.SdkLandingViewModel$h$b r1 = new com.apple.android.music.sdk.SdkLandingViewModel$h$b
                    java.lang.String r0 = r0.f48788b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.sdk.SdkLandingViewModel$h$b r0 = (com.apple.android.music.sdk.SdkLandingViewModel.h.b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r4.f48787a
                    r2 = 0
                    r3 = 1
                    if (r1 == 0) goto L16
                    if (r1 != r3) goto Le
                    p020ai.r.b(r5)
                    goto L2c
                Le:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L16:
                    p020ai.r.b(r5)
                    D1.v.e()
                    r4.f48787a = r3
                    zb.r r5 = new zb.r
                    java.lang.String r1 = r4.f48788b
                    r5.<init>(r1, r2)
                    java.lang.Object r5 = Pb.e.b(r5, r4)
                    if (r5 != r0) goto L2c
                    return r0
                L2c:
                    com.apple.android.music.storeapi.model.responses.UserToken r5 = (com.apple.android.music.storeapi.model.responses.UserToken) r5
                    if (r5 == 0) goto L35
                    java.lang.String r4 = r5.getMusic_token()
                    return r4
                L35:
                    return r2
            }
        }

        public h(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.android.music.sdk.SdkLandingViewModel.h> r2) {
                r0 = this;
                r0.f48785c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.sdk.SdkLandingViewModel$h r0 = new com.apple.android.music.sdk.SdkLandingViewModel$h
                java.lang.String r1 = r1.f48785c
                r0.<init>(r1, r3)
                r0.f48784b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Pair<? extends java.lang.String, ? extends java.lang.String>> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.sdk.SdkLandingViewModel$h r0 = (com.apple.android.music.sdk.SdkLandingViewModel.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f48783a
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L22
                if (r1 == r2) goto L1a
                if (r1 != r3) goto L12
                java.lang.Object r8 = r8.f48784b
                p020ai.r.b(r9)
                goto L5b
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1a:
                java.lang.Object r1 = r8.f48784b
                Nj.N r1 = (Nj.N) r1
                p020ai.r.b(r9)
                goto L4d
            L22:
                p020ai.r.b(r9)
                java.lang.Object r9 = r8.f48784b
                Nj.G r9 = (Nj.G) r9
                com.apple.android.music.sdk.SdkLandingViewModel$h$b r1 = new com.apple.android.music.sdk.SdkLandingViewModel$h$b
                java.lang.String r4 = r8.f48785c
                r5 = 0
                r1.<init>(r4, r5)
                r4 = 3
                Nj.O r1 = Nj.C1699g.a(r9, r5, r5, r1, r4)
                com.apple.android.music.sdk.SdkLandingViewModel$h$a r6 = new com.apple.android.music.sdk.SdkLandingViewModel$h$a
                r6.<init>(r3, r5)
                Nj.O r9 = Nj.C1699g.a(r9, r5, r5, r6, r4)
                r8.f48784b = r9
                r8.f48783a = r2
                java.lang.Object r1 = r1.O(r8)
                if (r1 != r0) goto L4a
                goto L57
            L4a:
                r7 = r1
                r1 = r9
                r9 = r7
            L4d:
                r8.f48784b = r9
                r8.f48783a = r3
                java.lang.Object r8 = r1.l(r8)
                if (r8 != r0) goto L58
            L57:
                return r0
            L58:
                r7 = r9
                r9 = r8
                r8 = r7
            L5b:
                kotlin.Pair r0 = new kotlin.Pair
                r0.<init>(r8, r9)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SdkLandingViewModel", f = "SdkLandingViewModel.kt", l = {221}, m = "isSubscribed")
    public static final class i extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.sdk.SdkLandingViewModel f48790b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f48791c;

        public i(com.apple.android.music.sdk.SdkLandingViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.sdk.SdkLandingViewModel.i> r2) {
                r0 = this;
                r0.f48790b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f48789a = r2
                int r2 = r1.f48791c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f48791c = r2
                com.apple.android.music.sdk.SdkLandingViewModel r2 = r1.f48790b
                java.lang.Object r1 = com.apple.android.music.sdk.SdkLandingViewModel.access$isSubscribed(r2, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SdkLandingViewModel", f = "SdkLandingViewModel.kt", l = {161}, m = "signIn")
    public static final class j extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.sdk.SdkLandingViewModel f48792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48793b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.sdk.SdkLandingViewModel f48794c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f48795d;

        public j(com.apple.android.music.sdk.SdkLandingViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.sdk.SdkLandingViewModel.j> r2) {
                r0 = this;
                r0.f48794c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f48793b = r2
                int r2 = r1.f48795d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f48795d = r2
                com.apple.android.music.sdk.SdkLandingViewModel r2 = r1.f48794c
                java.lang.Object r1 = com.apple.android.music.sdk.SdkLandingViewModel.access$signIn(r2, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SdkLandingViewModel", f = "SdkLandingViewModel.kt", l = {177, 187, 192}, m = "subscribe")
    public static final class k extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.sdk.SdkLandingViewModel f48796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f48797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48798c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.sdk.SdkLandingViewModel f48799d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f48800e;

        public k(com.apple.android.music.sdk.SdkLandingViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.sdk.SdkLandingViewModel.k> r2) {
                r0 = this;
                r0.f48799d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f48798c = r2
                int r2 = r1.f48800e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f48800e = r2
                com.apple.android.music.sdk.SdkLandingViewModel r2 = r1.f48799d
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.sdk.SdkLandingViewModel.access$subscribe(r2, r0, r1)
                return r1
        }
    }

    static {
            com.apple.android.music.sdk.SdkLandingViewModel$a r0 = new com.apple.android.music.sdk.SdkLandingViewModel$a
            r0.<init>()
            com.apple.android.music.sdk.SdkLandingViewModel.Companion = r0
            return
    }

    public SdkLandingViewModel() {
            r2 = this;
            r2.<init>()
            com.apple.android.music.sdk.SdkLandingViewModel$e r0 = new com.apple.android.music.sdk.SdkLandingViewModel$e
            r1 = 0
            r0.<init>(r1)
            Qj.y0 r0 = Qj.z0.a(r0)
            r2._state = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r2.state = r0
            return
    }

    public static final /* synthetic */ java.lang.Object access$fetchMusicUserToken(com.apple.android.music.sdk.SdkLandingViewModel r0, java.lang.String r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.fetchMusicUserToken(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.sdk.SdkLandingViewModel.TAG
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_state$p(com.apple.android.music.sdk.SdkLandingViewModel r0) {
            Qj.j0<com.apple.android.music.sdk.SdkLandingViewModel$e> r0 = r0._state
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$isSubscribed(com.apple.android.music.sdk.SdkLandingViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.isSubscribed(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$signIn(com.apple.android.music.sdk.SdkLandingViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.signIn(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$subscribe(com.apple.android.music.sdk.SdkLandingViewModel r0, java.lang.String r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.subscribe(r1, r2)
            return r0
    }

    private final java.lang.Object fetchMusicUserToken(java.lang.String r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            r7 = this;
            boolean r0 = r9 instanceof com.apple.android.music.sdk.SdkLandingViewModel.g
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.sdk.SdkLandingViewModel$g r0 = (com.apple.android.music.sdk.SdkLandingViewModel.g) r0
            int r1 = r0.f48782d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f48782d = r1
            goto L18
        L13:
            com.apple.android.music.sdk.SdkLandingViewModel$g r0 = new com.apple.android.music.sdk.SdkLandingViewModel$g
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f48780b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f48782d
            r3 = 31
            r4 = 0
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L35
            if (r2 != r6) goto L2d
            com.apple.android.music.sdk.SdkLandingViewModel r7 = r0.f48779a
            p020ai.r.b(r9)
            goto L55
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            p020ai.r.b(r9)
            if (r8 == 0) goto Lb1
            int r9 = r8.length()
            if (r9 != 0) goto L41
            goto Lb1
        L41:
            Xj.c r9 = Nj.Y.f13596a
            Xj.b r9 = Xj.b.f26480b
            com.apple.android.music.sdk.SdkLandingViewModel$h r2 = new com.apple.android.music.sdk.SdkLandingViewModel$h
            r2.<init>(r8, r5)
            r0.f48779a = r7
            r0.f48782d = r6
            java.lang.Object r9 = Nj.C1699g.f(r9, r2, r0)
            if (r9 != r1) goto L55
            return r1
        L55:
            kotlin.Pair r9 = (kotlin.Pair) r9
            java.lang.Object r8 = r9.getFirst()
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            if (r8 == 0) goto L63
            int r8 = r8.length()
        L63:
            java.lang.Object r8 = r9.getFirst()
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L99
            int r0 = r8.length()
            if (r0 != 0) goto L72
            goto L99
        L72:
            Qj.j0<com.apple.android.music.sdk.SdkLandingViewModel$e> r0 = r7._state
        L74:
            java.lang.Object r7 = r0.getValue()
            r1 = r7
            com.apple.android.music.sdk.SdkLandingViewModel$e r1 = (com.apple.android.music.sdk.SdkLandingViewModel.e) r1
            com.apple.android.music.sdk.SdkLandingViewModel$c r2 = new com.apple.android.music.sdk.SdkLandingViewModel$c
            java.lang.Object r3 = r9.getSecond()
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L87
            java.lang.String r3 = ""
        L87:
            r2.<init>(r8, r3)
            r3 = 47
            com.apple.android.music.sdk.SdkLandingViewModel$e r1 = com.apple.android.music.sdk.SdkLandingViewModel.e.a(r1, r4, r2, r5, r3)
            boolean r7 = r0.compareAndSet(r7, r1)
            if (r7 == 0) goto L74
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L99:
            Qj.j0<com.apple.android.music.sdk.SdkLandingViewModel$e> r8 = r7._state
        L9b:
            java.lang.Object r7 = r8.getValue()
            r9 = r7
            com.apple.android.music.sdk.SdkLandingViewModel$e r9 = (com.apple.android.music.sdk.SdkLandingViewModel.e) r9
            com.apple.android.music.sdk.SdkLandingViewModel$b r0 = com.apple.android.music.sdk.SdkLandingViewModel.b.TOKEN_FETCH_FAILED
            com.apple.android.music.sdk.SdkLandingViewModel$e r9 = com.apple.android.music.sdk.SdkLandingViewModel.e.a(r9, r4, r5, r0, r3)
            boolean r7 = r8.compareAndSet(r7, r9)
            if (r7 == 0) goto L9b
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        Lb1:
            Qj.j0<com.apple.android.music.sdk.SdkLandingViewModel$e> r7 = r7._state
        Lb3:
            java.lang.Object r8 = r7.getValue()
            r9 = r8
            com.apple.android.music.sdk.SdkLandingViewModel$e r9 = (com.apple.android.music.sdk.SdkLandingViewModel.e) r9
            com.apple.android.music.sdk.SdkLandingViewModel$b r0 = com.apple.android.music.sdk.SdkLandingViewModel.b.TOKEN_FETCH_FAILED
            com.apple.android.music.sdk.SdkLandingViewModel$e r9 = com.apple.android.music.sdk.SdkLandingViewModel.e.a(r9, r4, r5, r0, r3)
            boolean r8 = r7.compareAndSet(r8, r9)
            if (r8 == 0) goto Lb3
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    private final java.lang.Object isSubscribed(kotlin.coroutines.Continuation<? super java.lang.Boolean> r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.android.music.sdk.SdkLandingViewModel.i
            if (r0 == 0) goto L13
            r0 = r5
            com.apple.android.music.sdk.SdkLandingViewModel$i r0 = (com.apple.android.music.sdk.SdkLandingViewModel.i) r0
            int r1 = r0.f48791c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f48791c = r1
            goto L18
        L13:
            com.apple.android.music.sdk.SdkLandingViewModel$i r0 = new com.apple.android.music.sdk.SdkLandingViewModel$i
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r4 = r0.f48789a
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f48791c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L41
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            Qb.a r4 = Qb.a.f15781a
            r0.f48791c = r2
            r4.getClass()
            r1 = 2
            java.lang.Object r4 = Qb.a.d(r4, r2, r0, r1)
            if (r4 != r5) goto L41
            return r5
        L41:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r4 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r4
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r4 = r4.getMusic()
            if (r4 == 0) goto L4e
            java.lang.String r4 = r4.getStatus()
            goto L4f
        L4e:
            r4 = 0
        L4f:
            if (r4 != 0) goto L53
            java.lang.String r4 = ""
        L53:
            int r5 = r4.length()
            if (r5 != 0) goto L5c
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L5c:
            com.apple.android.music.model.subscription.MusicStatus$Companion r5 = com.apple.android.music.model.subscription.MusicStatus.Companion
            com.apple.android.music.model.subscription.MusicStatus r0 = com.apple.android.music.model.subscription.MusicStatus.DISABLED
            com.apple.android.music.model.subscription.MusicStatus r4 = r5.fromString(r4, r0)
            com.apple.android.music.model.subscription.MusicStatus r5 = com.apple.android.music.model.subscription.MusicStatus.ENABLED
            if (r4 != r5) goto L69
            goto L6a
        L69:
            r2 = 0
        L6a:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r2)
            return r4
    }

    private final java.lang.Object signIn(kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.sdk.SdkLandingViewModel.j
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.sdk.SdkLandingViewModel$j r0 = (com.apple.android.music.sdk.SdkLandingViewModel.j) r0
            int r1 = r0.f48795d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f48795d = r1
            goto L18
        L13:
            com.apple.android.music.sdk.SdkLandingViewModel$j r0 = new com.apple.android.music.sdk.SdkLandingViewModel$j
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f48793b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f48795d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.sdk.SdkLandingViewModel r5 = r0.f48792a
            p020ai.r.b(r6)
            goto L44
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p020ai.r.b(r6)
            X6.e r6 = X6.e.f25863a
            g7.b$a r2 = g7.b.a.SDK
            r0.f48792a = r5
            r0.f48795d = r3
            r3 = 2
            java.lang.Object r6 = X6.e.c(r6, r2, r0, r3)
            if (r6 != r1) goto L44
            return r1
        L44:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L65
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r0 = com.apple.android.music.utils.StoreListener.f51171a
            X6.e r0 = X6.e.f25863a
            r0.getClass()
            Qj.y0 r0 = X6.e.f25866d
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.storeapi.model.Error r0 = (com.apple.android.music.storeapi.model.Error) r0
            java.util.Objects.toString(r0)
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.storeapi.model.Error> r1 = com.apple.android.music.utils.StoreListener.f51173c
            if (r1 == 0) goto L65
            r1.postEvent(r0)
        L65:
            r0 = 0
            r1 = 0
            if (r6 != 0) goto L83
            Qj.j0<com.apple.android.music.sdk.SdkLandingViewModel$e> r6 = r5._state
        L6b:
            java.lang.Object r5 = r6.getValue()
            r2 = r5
            com.apple.android.music.sdk.SdkLandingViewModel$e r2 = (com.apple.android.music.sdk.SdkLandingViewModel.e) r2
            com.apple.android.music.sdk.SdkLandingViewModel$b r3 = com.apple.android.music.sdk.SdkLandingViewModel.b.SIGN_IN_CANCELLED
            r4 = 31
            com.apple.android.music.sdk.SdkLandingViewModel$e r2 = com.apple.android.music.sdk.SdkLandingViewModel.e.a(r2, r0, r1, r3, r4)
            boolean r5 = r6.compareAndSet(r5, r2)
            if (r5 == 0) goto L6b
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        L83:
            Qj.j0<com.apple.android.music.sdk.SdkLandingViewModel$e> r5 = r5._state
        L85:
            java.lang.Object r6 = r5.getValue()
            r2 = r6
            com.apple.android.music.sdk.SdkLandingViewModel$e r2 = (com.apple.android.music.sdk.SdkLandingViewModel.e) r2
            r3 = 62
            com.apple.android.music.sdk.SdkLandingViewModel$e r2 = com.apple.android.music.sdk.SdkLandingViewModel.e.a(r2, r0, r1, r1, r3)
            boolean r6 = r5.compareAndSet(r6, r2)
            if (r6 == 0) goto L85
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
    }

    private final java.lang.Object subscribe(java.lang.String r11, kotlin.coroutines.Continuation<? super java.lang.Boolean> r12) {
            r10 = this;
            boolean r0 = r12 instanceof com.apple.android.music.sdk.SdkLandingViewModel.k
            if (r0 == 0) goto L13
            r0 = r12
            com.apple.android.music.sdk.SdkLandingViewModel$k r0 = (com.apple.android.music.sdk.SdkLandingViewModel.k) r0
            int r1 = r0.f48800e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f48800e = r1
            goto L18
        L13:
            com.apple.android.music.sdk.SdkLandingViewModel$k r0 = new com.apple.android.music.sdk.SdkLandingViewModel$k
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.f48798c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f48800e
            r3 = 31
            r4 = 61
            r5 = 0
            r6 = 0
            r7 = 3
            r8 = 2
            r9 = 1
            if (r2 == 0) goto L4c
            if (r2 == r9) goto L44
            if (r2 == r8) goto L3e
            if (r2 != r7) goto L36
            com.apple.android.music.sdk.SdkLandingViewModel r10 = r0.f48796a
            p020ai.r.b(r12)
            goto Lba
        L36:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3e:
            com.apple.android.music.sdk.SdkLandingViewModel r10 = r0.f48796a
            p020ai.r.b(r12)
            goto La6
        L44:
            java.lang.String r11 = r0.f48797b
            com.apple.android.music.sdk.SdkLandingViewModel r10 = r0.f48796a
            p020ai.r.b(r12)
            goto L5c
        L4c:
            p020ai.r.b(r12)
            r0.f48796a = r10
            r0.f48797b = r11
            r0.f48800e = r9
            java.lang.Object r12 = r10.isSubscribed(r0)
            if (r12 != r1) goto L5c
            goto Lb9
        L5c:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L7a
            Qj.j0<com.apple.android.music.sdk.SdkLandingViewModel$e> r12 = r10._state
        L66:
            java.lang.Object r10 = r12.getValue()
            r11 = r10
            com.apple.android.music.sdk.SdkLandingViewModel$e r11 = (com.apple.android.music.sdk.SdkLandingViewModel.e) r11
            com.apple.android.music.sdk.SdkLandingViewModel$e r11 = com.apple.android.music.sdk.SdkLandingViewModel.e.a(r11, r5, r6, r6, r4)
            boolean r10 = r12.compareAndSet(r10, r11)
            if (r10 == 0) goto L66
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            return r10
        L7a:
            if (r11 != 0) goto L94
            Qj.j0<com.apple.android.music.sdk.SdkLandingViewModel$e> r12 = r10._state
        L7e:
            java.lang.Object r10 = r12.getValue()
            r11 = r10
            com.apple.android.music.sdk.SdkLandingViewModel$e r11 = (com.apple.android.music.sdk.SdkLandingViewModel.e) r11
            com.apple.android.music.sdk.SdkLandingViewModel$b r0 = com.apple.android.music.sdk.SdkLandingViewModel.b.NO_SUBSCRIPTION
            com.apple.android.music.sdk.SdkLandingViewModel$e r11 = com.apple.android.music.sdk.SdkLandingViewModel.e.a(r11, r5, r6, r0, r3)
            boolean r10 = r12.compareAndSet(r10, r11)
            if (r10 == 0) goto L7e
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            return r10
        L94:
            Qb.a r12 = Qb.a.f15781a
            r0.f48796a = r10
            r0.f48797b = r6
            r0.f48800e = r8
            r12.getClass()
            java.lang.Object r12 = Qb.a.l(r11, r0)
            if (r12 != r1) goto La6
            goto Lb9
        La6:
            Qb.g r12 = (Qb.g) r12
            java.util.Objects.toString(r12)
            Qb.g r11 = Qb.g.SUCCESS
            if (r12 == r11) goto Lda
            r0.f48796a = r10
            r0.f48800e = r7
            java.lang.Object r12 = r10.isSubscribed(r0)
            if (r12 != r1) goto Lba
        Lb9:
            return r1
        Lba:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r11 = r12.booleanValue()
            if (r11 != 0) goto Lda
            Qj.j0<com.apple.android.music.sdk.SdkLandingViewModel$e> r11 = r10._state
        Lc4:
            java.lang.Object r10 = r11.getValue()
            r12 = r10
            com.apple.android.music.sdk.SdkLandingViewModel$e r12 = (com.apple.android.music.sdk.SdkLandingViewModel.e) r12
            com.apple.android.music.sdk.SdkLandingViewModel$b r0 = com.apple.android.music.sdk.SdkLandingViewModel.b.NO_SUBSCRIPTION
            com.apple.android.music.sdk.SdkLandingViewModel$e r12 = com.apple.android.music.sdk.SdkLandingViewModel.e.a(r12, r5, r6, r0, r3)
            boolean r10 = r11.compareAndSet(r10, r12)
            if (r10 == 0) goto Lc4
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            return r10
        Lda:
            Qj.j0<com.apple.android.music.sdk.SdkLandingViewModel$e> r10 = r10._state
        Ldc:
            java.lang.Object r11 = r10.getValue()
            r12 = r11
            com.apple.android.music.sdk.SdkLandingViewModel$e r12 = (com.apple.android.music.sdk.SdkLandingViewModel.e) r12
            com.apple.android.music.sdk.SdkLandingViewModel$e r12 = com.apple.android.music.sdk.SdkLandingViewModel.e.a(r12, r5, r6, r6, r4)
            boolean r11 = r10.compareAndSet(r11, r12)
            if (r11 == 0) goto Ldc
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            return r10
    }

    public final void execute(com.apple.android.music.sdk.SdkLandingViewModel.d r5) {
            r4 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r5, r0)
            r4.request = r5
            Nj.r0 r0 = r4.job
            if (r0 == 0) goto L13
            boolean r0 = r0.isActive()
            r1 = 1
            if (r0 != r1) goto L13
            return
        L13:
            Qj.j0<com.apple.android.music.sdk.SdkLandingViewModel$e> r0 = r4._state
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.sdk.SdkLandingViewModel$e r0 = (com.apple.android.music.sdk.SdkLandingViewModel.e) r0
            com.apple.android.music.sdk.SdkLandingViewModel$b r1 = r0.f48774f
            if (r1 != 0) goto L3a
            com.apple.android.music.sdk.SdkLandingViewModel$c r1 = r0.f48773e
            if (r1 != 0) goto L3a
            boolean r1 = r0.f48771c
            if (r1 == 0) goto L28
            goto L3a
        L28:
            u3.a r1 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.sdk.SdkLandingViewModel$f r2 = new com.apple.android.music.sdk.SdkLandingViewModel$f
            r3 = 0
            r2.<init>(r0, r5, r4, r3)
            r5 = 3
            Nj.J0 r5 = Nj.C1699g.c(r1, r3, r3, r2, r5)
            r4.job = r5
            return
        L3a:
            r0.toString()
            return
    }

    public final Qj.x0<com.apple.android.music.sdk.SdkLandingViewModel.e> getState() {
            r0 = this;
            Qj.x0<com.apple.android.music.sdk.SdkLandingViewModel$e> r0 = r0.state
            return r0
    }

    public final void onConsentResult(boolean r6) {
            r5 = this;
            r0 = 0
            r1 = 0
            if (r6 != 0) goto L1c
            Qj.j0<com.apple.android.music.sdk.SdkLandingViewModel$e> r6 = r5._state
        L6:
            java.lang.Object r5 = r6.getValue()
            r2 = r5
            com.apple.android.music.sdk.SdkLandingViewModel$e r2 = (com.apple.android.music.sdk.SdkLandingViewModel.e) r2
            com.apple.android.music.sdk.SdkLandingViewModel$b r3 = com.apple.android.music.sdk.SdkLandingViewModel.b.CONSENT_DENIED
            r4 = 27
            com.apple.android.music.sdk.SdkLandingViewModel$e r2 = com.apple.android.music.sdk.SdkLandingViewModel.e.a(r2, r0, r1, r3, r4)
            boolean r5 = r6.compareAndSet(r5, r2)
            if (r5 == 0) goto L6
            goto L38
        L1c:
            Qj.j0<com.apple.android.music.sdk.SdkLandingViewModel$e> r6 = r5._state
        L1e:
            java.lang.Object r2 = r6.getValue()
            r3 = r2
            com.apple.android.music.sdk.SdkLandingViewModel$e r3 = (com.apple.android.music.sdk.SdkLandingViewModel.e) r3
            r4 = 51
            com.apple.android.music.sdk.SdkLandingViewModel$e r3 = com.apple.android.music.sdk.SdkLandingViewModel.e.a(r3, r0, r1, r1, r4)
            boolean r2 = r6.compareAndSet(r2, r3)
            if (r2 == 0) goto L1e
            com.apple.android.music.sdk.SdkLandingViewModel$d r6 = r5.request
            if (r6 == 0) goto L38
            r5.execute(r6)
        L38:
            return
    }

    public final boolean processResult() {
            r1 = this;
            boolean r0 = r1.resultProcessed
            if (r0 == 0) goto L6
            r1 = 0
            return r1
        L6:
            r0 = 1
            r1.resultProcessed = r0
            return r0
    }
}
