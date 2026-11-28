package androidx.glance.appwidget.action;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final android.content.Intent a(p005a3.h r2, Z2.o1 r3) {
            boolean r0 = r2 instanceof p005a3.k
            r1 = 0
            if (r0 == 0) goto L14
            android.content.Intent r3 = new android.content.Intent
            r3.<init>()
            a3.k r2 = (p005a3.k) r2
            r2.getClass()
            android.content.Intent r2 = r3.setComponent(r1)
            return r2
        L14:
            boolean r0 = r2 instanceof p005a3.j
            if (r0 == 0) goto L25
            android.content.Intent r0 = new android.content.Intent
            android.content.Context r3 = r3.f27841a
            a3.j r2 = (p005a3.j) r2
            r2.getClass()
            r0.<init>(r3, r1)
            return r0
        L25:
            boolean r3 = r2 instanceof p005a3.l
            if (r3 == 0) goto L2f
            a3.l r2 = (p005a3.l) r2
            r2.getClass()
            return r1
        L2f:
            boolean r3 = r2 instanceof p005a3.i
            if (r3 == 0) goto L45
            android.content.Intent r3 = new android.content.Intent
            a3.i r2 = (p005a3.i) r2
            r2.getClass()
            r3.<init>(r1)
            r2.getClass()
            android.content.Intent r2 = r3.setComponent(r1)
            return r2
        L45:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
    }

    public static final android.content.Intent b(Y2.a r2, Z2.o1 r3, int r4, p308oi.l<? super Y2.c, ? extends Y2.c> r5) {
            boolean r0 = r2 instanceof Y2.g
            if (r0 == 0) goto L2c
            Y2.g r2 = (Y2.g) r2
            Y2.c r0 = r2.getParameters()
            java.lang.Object r5 = r5.invoke(r0)
            Y2.c r5 = (Y2.c) r5
            android.content.Intent r2 = e(r2, r3, r5)
            android.net.Uri r5 = r2.getData()
            if (r5 != 0) goto L2b
            a3.d r5 = p005a3.d.CALLBACK
            int r0 = r2.getFlags()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            android.net.Uri r3 = p005a3.c.b(r3, r4, r5, r0)
            r2.setData(r3)
        L2b:
            return r2
        L2c:
            boolean r0 = r2 instanceof p005a3.o
            if (r0 == 0) goto L46
            a3.o r2 = (p005a3.o) r2
            android.content.Intent r5 = d(r2, r3)
            boolean r2 = r2.b()
            if (r2 == 0) goto L3f
            a3.d r2 = p005a3.d.FOREGROUND_SERVICE
            goto L41
        L3f:
            a3.d r2 = p005a3.d.SERVICE
        L41:
            android.content.Intent r2 = p005a3.c.a(r5, r3, r4, r2)
            return r2
        L46:
            boolean r0 = r2 instanceof p005a3.h
            if (r0 == 0) goto L57
            a3.h r2 = (p005a3.h) r2
            android.content.Intent r2 = a(r2, r3)
            a3.d r5 = p005a3.d.BROADCAST
            android.content.Intent r2 = p005a3.c.a(r2, r3, r4, r5)
            return r2
        L57:
            boolean r0 = r2 instanceof p005a3.g
            r1 = 0
            if (r0 != 0) goto Lc0
            boolean r5 = r2 instanceof Y2.e
            if (r5 == 0) goto L94
            android.content.ComponentName r5 = r3.f27853n
            if (r5 == 0) goto L8c
            Y2.e r2 = (Y2.e) r2
            java.lang.String r2 = r2.f26604a
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            android.content.Intent r5 = r0.setComponent(r5)
            java.lang.String r0 = "ACTION_TRIGGER_LAMBDA"
            android.content.Intent r5 = r5.setAction(r0)
            java.lang.String r0 = "EXTRA_ACTION_KEY"
            android.content.Intent r2 = r5.putExtra(r0, r2)
            java.lang.String r5 = "EXTRA_APPWIDGET_ID"
            int r0 = r3.f27842b
            android.content.Intent r2 = r2.putExtra(r5, r0)
            a3.d r5 = p005a3.d.BROADCAST
            android.content.Intent r2 = p005a3.c.a(r2, r3, r4, r5)
            return r2
        L8c:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "In order to use LambdaAction, actionBroadcastReceiver must be provided"
            r2.<init>(r3)
            throw r2
        L94:
            boolean r5 = r2 instanceof p005a3.f
            if (r5 == 0) goto La8
            a3.f r2 = (p005a3.f) r2
            r2.getClass()
            Sb.J4 r5 = new Sb.J4
            r0 = 1
            r5.<init>(r2, r0)
            android.content.Intent r2 = b(r1, r3, r4, r5)
            return r2
        La8:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Cannot create fill-in Intent for action type: "
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        Lc0:
            int r4 = androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver.f31208a
            a3.g r2 = (p005a3.g) r2
            r2.getClass()
            java.lang.Object r2 = r5.invoke(r1)
            Y2.c r2 = (Y2.c) r2
            androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver.a.a(r3, r2)
            throw r1
    }

    public static final android.app.PendingIntent c(Y2.a r5, Z2.o1 r6, int r7, p308oi.l<? super Y2.c, ? extends Y2.c> r8, int r9) {
            boolean r0 = r5 instanceof Y2.g
            r1 = 134217728(0x8000000, float:3.85186E-34)
            r2 = 0
            if (r0 == 0) goto L3d
            Y2.g r5 = (Y2.g) r5
            Y2.c r0 = r5.getParameters()
            java.lang.Object r8 = r8.invoke(r0)
            Y2.c r8 = (Y2.c) r8
            android.content.Context r0 = r6.f27841a
            android.content.Intent r8 = e(r5, r6, r8)
            android.net.Uri r3 = r8.getData()
            if (r3 != 0) goto L30
            a3.d r3 = p005a3.d.CALLBACK
            int r4 = r8.getFlags()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            android.net.Uri r6 = p005a3.c.b(r6, r7, r3, r4)
            r8.setData(r6)
        L30:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            r6 = r9 | r1
            android.os.Bundle r5 = r5.a()
            android.app.PendingIntent r5 = android.app.PendingIntent.getActivity(r0, r2, r8, r6, r5)
            return r5
        L3d:
            boolean r0 = r5 instanceof p005a3.o
            if (r0 == 0) goto L76
            a3.o r5 = (p005a3.o) r5
            android.content.Intent r8 = d(r5, r6)
            android.net.Uri r0 = r8.getData()
            if (r0 != 0) goto L5e
            a3.d r0 = p005a3.d.CALLBACK
            int r3 = r8.getFlags()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            android.net.Uri r7 = p005a3.c.b(r6, r7, r0, r3)
            r8.setData(r7)
        L5e:
            boolean r5 = r5.b()
            if (r5 == 0) goto L6d
            android.content.Context r5 = r6.f27841a
            r6 = 201326592(0xc000000, float:9.8607613E-32)
            android.app.PendingIntent r5 = android.app.PendingIntent.getForegroundService(r5, r2, r8, r6)
            return r5
        L6d:
            android.content.Context r5 = r6.f27841a
            r6 = r9 | r1
            android.app.PendingIntent r5 = android.app.PendingIntent.getService(r5, r2, r8, r6)
            return r5
        L76:
            boolean r0 = r5 instanceof p005a3.h
            if (r0 == 0) goto La2
            android.content.Context r8 = r6.f27841a
            a3.h r5 = (p005a3.h) r5
            android.content.Intent r5 = a(r5, r6)
            android.net.Uri r0 = r5.getData()
            if (r0 != 0) goto L99
            a3.d r0 = p005a3.d.CALLBACK
            int r3 = r5.getFlags()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            android.net.Uri r6 = p005a3.c.b(r6, r7, r0, r3)
            r5.setData(r6)
        L99:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            r6 = r9 | r1
            android.app.PendingIntent r5 = android.app.PendingIntent.getBroadcast(r8, r2, r5, r6)
            return r5
        La2:
            boolean r0 = r5 instanceof p005a3.g
            r3 = 0
            if (r0 != 0) goto L122
            boolean r8 = r5 instanceof Y2.e
            if (r8 == 0) goto Lee
            android.content.ComponentName r8 = r6.f27853n
            if (r8 == 0) goto Le6
            Y2.e r5 = (Y2.e) r5
            java.lang.String r0 = r5.f26604a
            android.content.Intent r3 = new android.content.Intent
            r3.<init>()
            android.content.Intent r8 = r3.setComponent(r8)
            java.lang.String r3 = "ACTION_TRIGGER_LAMBDA"
            android.content.Intent r8 = r8.setAction(r3)
            java.lang.String r3 = "EXTRA_ACTION_KEY"
            android.content.Intent r8 = r8.putExtra(r3, r0)
            java.lang.String r0 = "EXTRA_APPWIDGET_ID"
            int r3 = r6.f27842b
            android.content.Intent r8 = r8.putExtra(r0, r3)
            a3.d r0 = p005a3.d.CALLBACK
            java.lang.String r5 = r5.f26604a
            android.net.Uri r5 = p005a3.c.b(r6, r7, r0, r5)
            r8.setData(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            r5 = r9 | r1
            android.content.Context r6 = r6.f27841a
            android.app.PendingIntent r5 = android.app.PendingIntent.getBroadcast(r6, r2, r8, r5)
            return r5
        Le6:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "In order to use LambdaAction, actionBroadcastReceiver must be provided"
            r5.<init>(r6)
            throw r5
        Lee:
            boolean r8 = r5 instanceof p005a3.f
            if (r8 == 0) goto L10a
            a3.f r5 = (p005a3.f) r5
            r5.getClass()
            Sb.J4 r8 = new Sb.J4
            r0 = 1
            r8.<init>(r5, r0)
            int r5 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            if (r5 < r0) goto L105
            r9 = 33554432(0x2000000, float:9.403955E-38)
        L105:
            android.app.PendingIntent r5 = c(r3, r6, r7, r8, r9)
            return r5
        L10a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Cannot create PendingIntent for action type: "
            r7.<init>(r8)
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L122:
            android.content.Context r7 = r6.f27841a
            int r7 = androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver.f31208a
            a3.g r5 = (p005a3.g) r5
            r5.getClass()
            java.lang.Object r5 = r8.invoke(r3)
            Y2.c r5 = (Y2.c) r5
            androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver.a.a(r6, r5)
            throw r3
    }

    public static final android.content.Intent d(p005a3.o r2, Z2.o1 r3) {
            boolean r0 = r2 instanceof p005a3.q
            r1 = 0
            if (r0 == 0) goto L14
            android.content.Intent r3 = new android.content.Intent
            r3.<init>()
            a3.q r2 = (p005a3.q) r2
            r2.getClass()
            android.content.Intent r2 = r3.setComponent(r1)
            return r2
        L14:
            boolean r0 = r2 instanceof p005a3.p
            if (r0 == 0) goto L25
            android.content.Intent r0 = new android.content.Intent
            android.content.Context r3 = r3.f27841a
            a3.p r2 = (p005a3.p) r2
            r2.getClass()
            r0.<init>(r3, r1)
            return r0
        L25:
            boolean r3 = r2 instanceof p005a3.r
            if (r3 == 0) goto L2e
            a3.r r2 = (p005a3.r) r2
            android.content.Intent r2 = r2.f28749a
            return r2
        L2e:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
    }

    public static final android.content.Intent e(Y2.g r3, Z2.o1 r4, Y2.c r5) {
            boolean r0 = r3 instanceof Y2.i
            r1 = 0
            if (r0 == 0) goto L14
            android.content.Intent r4 = new android.content.Intent
            r4.<init>()
            Y2.i r3 = (Y2.i) r3
            r3.getClass()
            android.content.Intent r3 = r4.setComponent(r1)
            goto L2e
        L14:
            boolean r0 = r3 instanceof Y2.h
            if (r0 == 0) goto L26
            android.content.Intent r0 = new android.content.Intent
            android.content.Context r4 = r4.f27841a
            Y2.h r3 = (Y2.h) r3
            r3.getClass()
            r0.<init>(r4, r1)
            r3 = r0
            goto L2e
        L26:
            boolean r4 = r3 instanceof p005a3.m
            if (r4 == 0) goto L7c
            a3.m r3 = (p005a3.m) r3
            android.content.Intent r3 = r3.f28747a
        L2e:
            java.util.Map r4 = r5.a()
            java.util.ArrayList r5 = new java.util.ArrayList
            int r0 = r4.size()
            r5.<init>(r0)
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L43:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L64
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            Y2.c$a r1 = (Y2.c.a) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r1 = r1.f26603a
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r1, r0)
            r5.add(r2)
            goto L43
        L64:
            r4 = 0
            kotlin.Pair[] r4 = new kotlin.Pair[r4]
            java.lang.Object[] r4 = r5.toArray(r4)
            kotlin.Pair[] r4 = (kotlin.Pair[]) r4
            int r5 = r4.length
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r5)
            kotlin.Pair[] r4 = (kotlin.Pair[]) r4
            android.os.Bundle r4 = p352r2.c.a(r4)
            r3.putExtras(r4)
            return r3
        L7c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Action type not defined in app widget package: "
            r5.<init>(r0)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }
}
