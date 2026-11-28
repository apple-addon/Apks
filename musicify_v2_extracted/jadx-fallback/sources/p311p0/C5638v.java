package p311p0;

/* JADX INFO: renamed from: p0.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2", f = "PlatformSelectionBehaviors.android.kt", l = {369, 273, 282}, m = "invokeSuspend", v = 1)
public final class C5638v extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zj.a f67713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p311p0.C5640x f67714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f67715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p311p0.C5640x f67716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f67717e;

    /* JADX INFO: renamed from: p0.v$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$1", f = "PlatformSelectionBehaviors.android.kt", l = {283}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f67718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.view.textclassifier.TextClassifier f67719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f67720c;

        public a(android.view.textclassifier.TextClassifier r1, p308oi.p<? super android.view.textclassifier.TextClassifier, ? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super p311p0.C5638v.a> r3) {
                r0 = this;
                r0.f67719b = r1
                gi.i r2 = (p150gi.i) r2
                r0.f67720c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                p0.v$a r2 = new p0.v$a
                gi.i r0 = r1.f67720c
                android.view.textclassifier.TextClassifier r1 = r1.f67719b
                r2.<init>(r1, r0, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                p0.v$a r0 = (p311p0.C5638v.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f67718a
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
                android.view.textclassifier.TextClassifier r4 = r3.f67719b
                if (r4 == 0) goto L28
                r3.f67718a = r2
                gi.i r1 = r3.f67720c
                java.lang.Object r3 = r1.invoke(r4, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                return r3
            L28:
                r3 = 0
                return r3
        }
    }

    /* JADX INFO: renamed from: p0.v$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$textClassificationSession$1$1", f = "PlatformSelectionBehaviors.android.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super android.view.textclassifier.TextClassifier>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p311p0.C5640x f67721a;

        public b(p311p0.C5640x r1, kotlin.coroutines.Continuation<? super p311p0.C5638v.b> r2) {
                r0 = this;
                r0.f67721a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                p0.v$b r1 = new p0.v$b
                p0.x r0 = r0.f67721a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super android.view.textclassifier.TextClassifier> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                p0.v$b r0 = (p311p0.C5638v.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r4)
                p0.x r3 = r3.f67721a
                android.content.Context r4 = r3.f67734b
                p0.C r0 = r3.f67735c
                java.lang.Class<android.view.textclassifier.TextClassificationManager> r1 = android.view.textclassifier.TextClassificationManager.class
                java.lang.Object r1 = r4.getSystemService(r1)
                android.view.textclassifier.TextClassificationManager r1 = (android.view.textclassifier.TextClassificationManager) r1
                int[] r2 = p311p0.f0.f67601a
                int r0 = r0.ordinal()
                r0 = r2[r0]
                r2 = 1
                if (r0 == r2) goto L2a
                r2 = 2
                if (r0 != r2) goto L24
                java.lang.String r0 = "textview"
                goto L2c
            L24:
                ai.n r3 = new ai.n
                r3.<init>()
                throw r3
            L2a:
                java.lang.String r0 = "edittext"
            L2c:
                android.view.textclassifier.TextClassificationContext$Builder r2 = new android.view.textclassifier.TextClassificationContext$Builder
                java.lang.String r4 = r4.getPackageName()
                r2.<init>(r4, r0)
                android.view.textclassifier.TextClassificationContext r4 = r2.build()
                android.view.textclassifier.TextClassifier r4 = r1.createTextClassificationSession(r4)
                r3.f67738f = r4
                return r4
        }
    }

    public C5638v(p311p0.C5640x r1, p308oi.p<? super android.view.textclassifier.TextClassifier, ? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super p311p0.C5638v> r3) {
            r0 = this;
            r0.f67716d = r1
            gi.i r2 = (p150gi.i) r2
            r0.f67717e = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            p0.v r2 = new p0.v
            gi.i r0 = r1.f67717e
            p0.x r1 = r1.f67716d
            r2.<init>(r1, r0, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            p0.v r0 = (p311p0.C5638v) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f67715c
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L2d
            if (r1 == r4) goto L24
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            p020ai.r.b(r10)
            return r10
        L14:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L1c:
            Zj.a r1 = r9.f67713a
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L22
            goto L66
        L22:
            r9 = move-exception
            goto L84
        L24:
            p0.x r1 = r9.f67714b
            Zj.a r4 = r9.f67713a
            p020ai.r.b(r10)
            r10 = r4
            goto L41
        L2d:
            p020ai.r.b(r10)
            p0.x r1 = r9.f67716d
            Zj.c r10 = r1.f67737e
            r9.f67713a = r10
            r9.f67714b = r1
            r9.f67715c = r4
            java.lang.Object r4 = r10.a(r9)
            if (r4 != r0) goto L41
            goto L82
        L41:
            android.view.textclassifier.TextClassifier r4 = r1.f67738f     // Catch: java.lang.Throwable -> L4c
            if (r4 == 0) goto L4f
            boolean r6 = r4.isDestroyed()     // Catch: java.lang.Throwable -> L4c
            if (r6 == 0) goto L6a
            goto L4f
        L4c:
            r9 = move-exception
            r1 = r10
            goto L84
        L4f:
            p0.v$b r4 = new p0.v$b     // Catch: java.lang.Throwable -> L4c
            r4.<init>(r1, r5)     // Catch: java.lang.Throwable -> L4c
            r9.f67713a = r10     // Catch: java.lang.Throwable -> L4c
            r9.f67714b = r5     // Catch: java.lang.Throwable -> L4c
            r9.f67715c = r3     // Catch: java.lang.Throwable -> L4c
            r6 = 300(0x12c, double:1.48E-321)
            java.lang.Object r1 = Nj.S0.d(r6, r4, r9)     // Catch: java.lang.Throwable -> L4c
            if (r1 != r0) goto L63
            goto L82
        L63:
            r8 = r1
            r1 = r10
            r10 = r8
        L66:
            r4 = r10
            android.view.textclassifier.TextClassifier r4 = (android.view.textclassifier.TextClassifier) r4     // Catch: java.lang.Throwable -> L22
            r10 = r1
        L6a:
            r10.b(r5)
            p0.v$a r10 = new p0.v$a
            gi.i r1 = r9.f67717e
            r10.<init>(r4, r1, r5)
            r9.f67713a = r5
            r9.f67714b = r5
            r9.f67715c = r2
            r1 = 200(0xc8, double:9.9E-322)
            java.lang.Object r9 = Nj.S0.d(r1, r10, r9)
            if (r9 != r0) goto L83
        L82:
            return r0
        L83:
            return r9
        L84:
            r1.b(r5)
            throw r9
    }
}
