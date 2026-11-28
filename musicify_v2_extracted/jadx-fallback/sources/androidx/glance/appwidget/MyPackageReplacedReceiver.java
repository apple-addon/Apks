package androidx.glance.appwidget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/glance/appwidget/MyPackageReplacedReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "glance-appwidget"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class MyPackageReplacedReceiver extends android.content.BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f31176a = 0;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.appwidget.MyPackageReplacedReceiver$onReceive$3", f = "MyPackageReplacedReceiver.kt", l = {39}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31177a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f31178b;

        public a(android.content.Context r1, kotlin.coroutines.Continuation<? super androidx.glance.appwidget.MyPackageReplacedReceiver.a> r2) {
                r0 = this;
                r0.f31178b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                androidx.glance.appwidget.MyPackageReplacedReceiver$a r1 = new androidx.glance.appwidget.MyPackageReplacedReceiver$a
                android.content.Context r0 = r0.f31178b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.glance.appwidget.MyPackageReplacedReceiver$a r0 = (androidx.glance.appwidget.MyPackageReplacedReceiver.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f31177a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L28
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Z2.j0 r4 = new Z2.j0
                android.content.Context r1 = r3.f31178b
                r4.<init>(r1)
                r3.f31177a = r2
                java.lang.Object r3 = r4.a(r3)
                if (r3 != r0) goto L28
                return r0
            L28:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public MyPackageReplacedReceiver() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r2, android.content.Intent r3) {
            r1 = this;
            if (r2 == 0) goto L24
            if (r3 == 0) goto L1c
            Q7.b r3 = new Q7.b
            r0 = 3
            r3.<init>(r0)
            boolean r3 = androidx.glance.appwidget.b.a(r2, r3)
            if (r3 != 0) goto L1b
            androidx.glance.appwidget.MyPackageReplacedReceiver$a r3 = new androidx.glance.appwidget.MyPackageReplacedReceiver$a
            r0 = 0
            r3.<init>(r2, r0)
            Xj.c r2 = Nj.Y.f13596a
            Z2.K.a(r1, r2, r3)
        L1b:
            return
        L1c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "onReceive intent is null"
            r1.<init>(r2)
            throw r1
        L24:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "onReceive context is null"
            r1.<init>(r2)
            throw r1
    }
}
