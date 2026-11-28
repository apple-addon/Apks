package androidx.glance.appwidget.action;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/glance/appwidget/action/ActionCallbackBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "a", "glance-appwidget"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class ActionCallbackBroadcastReceiver extends android.content.BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f31208a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static android.content.Intent a(Z2.o1 r0, Y2.c r1) {
                android.content.Intent r1 = new android.content.Intent
                r1.<init>()
                Z2.t0 r0 = r0.f27854o
                android.content.ComponentName r0 = r0.f27908c
                r1.setComponent(r0)
                r0 = 0
                throw r0
        }

        public static Y2.f b(android.os.Bundle r6) {
                java.lang.String r0 = "ActionCallbackBroadcastReceiver:parameters"
                android.os.Bundle r0 = r6.getBundle(r0)
                if (r0 == 0) goto L57
                r1 = 0
                Y2.c$b[] r1 = new Y2.c.b[r1]
                Y2.f r1 = Y2.d.a(r1)
                java.util.Set r2 = r0.keySet()
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.Iterator r2 = r2.iterator()
            L19:
                boolean r3 = r2.hasNext()
                java.util.LinkedHashMap r4 = r1.f26606a
                if (r3 == 0) goto L3d
                java.lang.Object r3 = r2.next()
                java.lang.String r3 = (java.lang.String) r3
                Y2.c$a r5 = new Y2.c$a
                r5.<init>(r3)
                java.lang.Object r3 = r0.get(r3)
                r4.get(r5)
                if (r3 != 0) goto L39
                r4.remove(r5)
                goto L19
            L39:
                r4.put(r5, r3)
                goto L19
            L3d:
                java.lang.String r0 = "android.widget.extra.CHECKED"
                boolean r2 = r6.containsKey(r0)
                r3 = 1
                if (r2 != r3) goto L56
                Y2.c$a<java.lang.Boolean> r2 = p005a3.t.f28750a
                boolean r6 = r6.getBoolean(r0)
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
                r4.get(r2)
                r4.put(r2, r6)
            L56:
                return r1
            L57:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "The intent must contain a parameters bundle using extra: ActionCallbackBroadcastReceiver:parameters"
                r6.<init>(r0)
                throw r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver$onReceive$4", f = "ActionCallbackBroadcastReceiver.kt", l = {70}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f31210b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f31211c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Z2.C2758i f31212d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Y2.f f31213e;

        public b(android.content.Context r1, java.lang.String r2, Z2.C2758i r3, Y2.f r4, kotlin.coroutines.Continuation r5) {
                r0 = this;
                r0.f31210b = r1
                r0.f31211c = r2
                r0.f31212d = r3
                r0.f31213e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver$b r0 = new androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver$b
                Z2.i r3 = r6.f31212d
                Y2.f r4 = r6.f31213e
                android.content.Context r1 = r6.f31210b
                java.lang.String r2 = r6.f31211c
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver$b r0 = (androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f31209a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L48
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f31209a = r2
                java.lang.String r3 = r3.f31211c
                java.lang.Class r3 = java.lang.Class.forName(r3)
                java.lang.Class<a3.a> r4 = p005a3.a.class
                boolean r4 = r4.isAssignableFrom(r3)
                if (r4 == 0) goto L4b
                r4 = 0
                java.lang.Class[] r1 = new java.lang.Class[r4]
                java.lang.reflect.Constructor r3 = r3.getDeclaredConstructor(r1)
                java.lang.Object[] r4 = new java.lang.Object[r4]
                java.lang.Object r3 = r3.newInstance(r4)
                java.lang.String r4 = "null cannot be cast to non-null type androidx.glance.appwidget.action.ActionCallback"
                kotlin.jvm.internal.l.e(r3, r4)
                a3.a r3 = (p005a3.a) r3
                java.lang.Object r3 = r3.a()
                if (r3 != r0) goto L43
                goto L45
            L43:
                kotlin.Unit r3 = kotlin.Unit.f62964a
            L45:
                if (r3 != r0) goto L48
                return r0
            L48:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L4b:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "Provided class must implement ActionCallback."
                r3.<init>(r4)
                throw r3
        }
    }

    public ActionCallbackBroadcastReceiver() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r9, android.content.Intent r10) {
            r8 = this;
            java.lang.String r0 = "ActionCallbackBroadcastReceiver:appWidgetId"
            if (r9 == 0) goto L60
            if (r10 == 0) goto L58
            android.os.Bundle r1 = r10.getExtras()     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            if (r1 == 0) goto L50
            Y2.f r6 = androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver.a.b(r1)     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            java.lang.String r2 = "ActionCallbackBroadcastReceiver:callbackClass"
            java.lang.String r4 = r1.getString(r2)     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            if (r4 == 0) goto L48
            boolean r10 = r10.hasExtra(r0)     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            if (r10 == 0) goto L40
            Z2.i r5 = new Z2.i     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            int r10 = r1.getInt(r0)     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            r5.<init>(r10)     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            a3.b r10 = new a3.b     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            r0 = 0
            r10.<init>(r4, r5, r6, r0)     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            boolean r10 = androidx.glance.appwidget.b.a(r9, r10)     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            if (r10 != 0) goto L68
            androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver$b r2 = new androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver$b     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            r7 = 0
            r3 = r9
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            Xj.c r9 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            Z2.K.a(r8, r9, r2)     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            return
        L40:
            java.lang.String r8 = "To update the widget, the intent must contain the AppWidgetId integer using extra: ActionCallbackBroadcastReceiver:appWidgetId"
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            throw r9     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
        L48:
            java.lang.String r8 = "The intent must contain a work class name string using extra: ActionCallbackBroadcastReceiver:callbackClass"
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            throw r9     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
        L50:
            java.lang.String r8 = "The intent must have action parameters extras."
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            throw r9     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
        L58:
            java.lang.String r8 = "Intent is null"
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            throw r9     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
        L60:
            java.lang.String r8 = "Context is null"
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
            throw r9     // Catch: java.lang.Throwable -> L68 java.util.concurrent.CancellationException -> L69
        L68:
            return
        L69:
            r0 = move-exception
            r8 = r0
            throw r8
    }
}
