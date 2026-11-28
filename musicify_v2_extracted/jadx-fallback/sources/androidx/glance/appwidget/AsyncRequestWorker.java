package androidx.glance.appwidget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/glance/appwidget/AsyncRequestWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "a", "glance-appwidget"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AsyncRequestWorker extends androidx.work.CoroutineWorker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oj.e f31166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p049c3.b f31167b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static final androidx.glance.appwidget.a a(java.lang.String r2) {
                java.lang.Class r2 = java.lang.Class.forName(r2)
                r0 = 0
                java.lang.Class[] r1 = new java.lang.Class[r0]
                java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r1)
                java.lang.Object[] r0 = new java.lang.Object[r0]
                java.lang.Object r2 = r2.newInstance(r0)
                boolean r0 = r2 instanceof androidx.glance.appwidget.a
                if (r0 == 0) goto L18
                androidx.glance.appwidget.a r2 = (androidx.glance.appwidget.a) r2
                return r2
            L18:
                r2 = 0
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.appwidget.AsyncRequestWorker$doWork$2", f = "AsyncRequestWorker.kt", l = {62, 68, 74, 79, 88, 93}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super androidx.work.c.a>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f31169b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.glance.appwidget.AsyncRequestWorker f31170c;

        public b(androidx.glance.appwidget.AsyncRequestWorker r1, kotlin.coroutines.Continuation<? super androidx.glance.appwidget.AsyncRequestWorker.b> r2) {
                r0 = this;
                r0.f31170c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                androidx.glance.appwidget.AsyncRequestWorker$b r0 = new androidx.glance.appwidget.AsyncRequestWorker$b
                androidx.glance.appwidget.AsyncRequestWorker r1 = r1.f31170c
                r0.<init>(r1, r3)
                r0.f31169b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super androidx.work.c.a> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.glance.appwidget.AsyncRequestWorker$b r0 = (androidx.glance.appwidget.AsyncRequestWorker.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f31168a
                switch(r1) {
                    case 0: goto L14;
                    case 1: goto Lf;
                    case 2: goto Lf;
                    case 3: goto Lf;
                    case 4: goto Lf;
                    case 5: goto Lf;
                    case 6: goto Lf;
                    default: goto L7;
                }
            L7:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            Lf:
                p020ai.r.b(r9)
                goto L187
            L14:
                p020ai.r.b(r9)
                java.lang.Object r9 = r8.f31169b
                r2 = r9
                Nj.G r2 = (Nj.G) r2
                androidx.glance.appwidget.AsyncRequestWorker r9 = r8.f31170c
                c3.b r1 = r9.f31167b
                boolean r3 = r1.H()
                if (r3 == 0) goto L4b
                c3.b$g r1 = r1.B()
                java.lang.String r3 = r1.v()
                androidx.glance.appwidget.a r3 = androidx.glance.appwidget.AsyncRequestWorker.a.a(r3)
                if (r3 == 0) goto L187
                android.content.Context r9 = r9.getApplicationContext()
                androidx.glance.appwidget.protobuf.z$d r1 = r1.t()
                int[] r1 = p042bi.v.L0(r1)
                r4 = 1
                r8.f31168a = r4
                java.lang.Object r8 = r3.d(r2, r9, r1, r8)
                if (r8 != r0) goto L187
                goto L186
            L4b:
                boolean r3 = r1.C()
                if (r3 == 0) goto L76
                c3.b$b r1 = r1.x()
                java.lang.String r3 = r1.v()
                androidx.glance.appwidget.a r3 = androidx.glance.appwidget.AsyncRequestWorker.a.a(r3)
                if (r3 == 0) goto L187
                android.content.Context r9 = r9.getApplicationContext()
                androidx.glance.appwidget.protobuf.z$d r1 = r1.t()
                int[] r1 = p042bi.v.L0(r1)
                r4 = 2
                r8.f31168a = r4
                java.lang.Object r8 = r3.a(r2, r9, r1, r8)
                if (r8 != r0) goto L187
                goto L186
            L76:
                boolean r3 = r1.D()
                if (r3 == 0) goto La5
                c3.b$c r1 = r1.y()
                java.lang.String r3 = r1.x()
                androidx.glance.appwidget.a r3 = androidx.glance.appwidget.AsyncRequestWorker.a.a(r3)
                if (r3 == 0) goto L187
                r4 = r1
                r1 = r3
                android.content.Context r3 = r9.getApplicationContext()
                r9 = r4
                int r4 = r9.v()
                java.lang.String r5 = r9.u()
                r9 = 3
                r8.f31168a = r9
                r6 = r8
                java.lang.Object r8 = r1.b(r2, r3, r4, r5, r6)
                if (r8 != r0) goto L187
                goto L186
            La5:
                r6 = r8
                boolean r8 = r1.G()
                r3 = 0
                if (r8 == 0) goto L11d
                c3.b$f r8 = r1.A()
                r9.getApplicationContext()
                java.lang.String r9 = r8.v()
                androidx.glance.appwidget.protobuf.i r8 = r8.u()
                int r1 = r8.size()
                if (r1 != 0) goto Lc5
                byte[] r8 = androidx.glance.appwidget.protobuf.C2902z.f31390b
                goto Lcb
            Lc5:
                byte[] r2 = new byte[r1]
                r8.g(r1, r2)
                r8 = r2
            Lcb:
                int r1 = androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver.f31208a
                android.os.Parcel r1 = android.os.Parcel.obtain()
                int r2 = r8.length
                r1.unmarshall(r8, r3, r2)
                r1.setDataPosition(r3)
                android.os.Parcelable$Creator r8 = android.os.Bundle.CREATOR
                java.lang.Object r8 = r8.createFromParcel(r1)
                android.os.Bundle r8 = (android.os.Bundle) r8
                r1.recycle()
                androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver.a.b(r8)
                r8 = 4
                r6.f31168a = r8
                java.lang.Class r8 = java.lang.Class.forName(r9)
                java.lang.Class<a3.a> r9 = p005a3.a.class
                boolean r9 = r9.isAssignableFrom(r8)
                if (r9 == 0) goto L115
                java.lang.Class[] r9 = new java.lang.Class[r3]
                java.lang.reflect.Constructor r8 = r8.getDeclaredConstructor(r9)
                java.lang.Object[] r9 = new java.lang.Object[r3]
                java.lang.Object r8 = r8.newInstance(r9)
                java.lang.String r9 = "null cannot be cast to non-null type androidx.glance.appwidget.action.ActionCallback"
                kotlin.jvm.internal.l.e(r8, r9)
                a3.a r8 = (p005a3.a) r8
                java.lang.Object r8 = r8.a()
                if (r8 != r0) goto L10f
                goto L111
            L10f:
                kotlin.Unit r8 = kotlin.Unit.f62964a
            L111:
                if (r8 != r0) goto L187
                goto L186
            L115:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "Provided class must implement ActionCallback."
                r8.<init>(r9)
                throw r8
            L11d:
                boolean r8 = r1.E()
                if (r8 == 0) goto L136
                Z2.j0 r8 = new Z2.j0
                android.content.Context r9 = r9.getApplicationContext()
                r8.<init>(r9)
                r9 = 5
                r6.f31168a = r9
                java.lang.Object r8 = r8.a(r6)
                if (r8 != r0) goto L187
                goto L186
            L136:
                boolean r8 = r1.F()
                if (r8 == 0) goto L187
                c3.b$e r8 = r1.z()
                java.lang.String r1 = r8.x()
                androidx.glance.appwidget.a r1 = androidx.glance.appwidget.AsyncRequestWorker.a.a(r1)
                if (r1 == 0) goto L187
                android.content.Context r9 = r9.getApplicationContext()
                int r4 = r8.u()
                androidx.glance.appwidget.protobuf.i r8 = r8.v()
                int r5 = r8.size()
                if (r5 != 0) goto L15f
                byte[] r8 = androidx.glance.appwidget.protobuf.C2902z.f31390b
                goto L165
            L15f:
                byte[] r7 = new byte[r5]
                r8.g(r5, r7)
                r8 = r7
            L165:
                android.os.Parcel r5 = android.os.Parcel.obtain()
                int r7 = r8.length
                r5.unmarshall(r8, r3, r7)
                r5.setDataPosition(r3)
                android.os.Parcelable$Creator r8 = android.os.Bundle.CREATOR
                java.lang.Object r8 = r8.createFromParcel(r5)
                android.os.Bundle r8 = (android.os.Bundle) r8
                r5.recycle()
                r3 = 6
                r6.f31168a = r3
                r5 = r8
                r3 = r9
                java.lang.Object r8 = r1.c(r2, r3, r4, r5, r6)
                if (r8 != r0) goto L187
            L186:
                return r0
            L187:
                androidx.work.c$a$c r8 = new androidx.work.c$a$c
                r8.<init>()
                return r8
        }
    }

    static {
            return
    }

    public AsyncRequestWorker(android.content.Context r4, androidx.work.WorkerParameters r5) {
            r3 = this;
            r3.<init>(r4, r5)
            Xj.c r4 = Nj.Y.f13596a
            Oj.e r4 = Uj.q.f22955a
            r3.f31166a = r4
            androidx.work.b r4 = r5.f34037b
            r4.getClass()
            java.util.HashMap r4 = r4.f34063a
            java.lang.String r5 = "request"
            java.lang.Object r4 = r4.get(r5)
            boolean r5 = r4 instanceof java.lang.Object[]
            if (r5 == 0) goto L3b
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            if (r4 == 0) goto L3b
            int r5 = r4.length
            byte[] r0 = new byte[r5]
            r1 = 0
        L22:
            if (r1 >= r5) goto L3c
            r2 = r4[r1]
            if (r2 == 0) goto L33
            java.lang.Byte r2 = (java.lang.Byte) r2
            byte r2 = r2.byteValue()
            r0[r1] = r2
            int r1 = r1 + 1
            goto L22
        L33:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Byte"
            r3.<init>(r4)
            throw r3
        L3b:
            r0 = 0
        L3c:
            c3.b r4 = p049c3.b.J(r0)
            r3.f31167b = r4
            return
    }

    @Override // androidx.work.CoroutineWorker
    public final java.lang.Object doWork(kotlin.coroutines.Continuation<? super androidx.work.c.a> r3) {
            r2 = this;
            androidx.glance.appwidget.AsyncRequestWorker$b r0 = new androidx.glance.appwidget.AsyncRequestWorker$b
            r1 = 0
            r0.<init>(r2, r1)
            java.lang.Object r2 = Nj.H.e(r0, r3)
            return r2
    }

    @Override // androidx.work.CoroutineWorker
    public final Nj.C getCoroutineContext() {
            r0 = this;
            Oj.e r0 = r0.f31166a
            return r0
    }
}
