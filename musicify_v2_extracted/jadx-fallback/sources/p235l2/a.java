package p235l2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"PrivateConstructorForUtilityClass"})
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Object f63406a = null;

    static {
            return
    }

    public static int a(android.content.Context r2, java.lang.String r3) {
            if (r3 == 0) goto L2e
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 >= r1) goto L21
            java.lang.String r0 = "android.permission.POST_NOTIFICATIONS"
            boolean r0 = android.text.TextUtils.equals(r0, r3)
            if (r0 == 0) goto L21
            k2.q r3 = new k2.q
            r3.<init>(r2)
            android.app.NotificationManager r2 = r3.f61816a
            boolean r2 = r2.areNotificationsEnabled()
            if (r2 == 0) goto L1f
            r2 = 0
            return r2
        L1f:
            r2 = -1
            return r2
        L21:
            int r0 = android.os.Process.myPid()
            int r1 = android.os.Process.myUid()
            int r2 = r2.checkPermission(r3, r0, r1)
            return r2
        L2e:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "permission must be non-null"
            r2.<init>(r3)
            throw r2
    }

    public static android.content.res.ColorStateList b(android.content.Context r8, int r9) {
            android.content.res.Resources r0 = r8.getResources()
            android.content.res.Resources$Theme r8 = r8.getTheme()
            m2.g$b r1 = new m2.g$b
            r1.<init>(r0, r8)
            java.lang.Object r2 = p253m2.g.f65059c
            monitor-enter(r2)
            java.util.WeakHashMap<m2.g$b, android.util.SparseArray<m2.g$a>> r3 = p253m2.g.f65058b     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r3 = r3.get(r1)     // Catch: java.lang.Throwable -> L3c
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch: java.lang.Throwable -> L3c
            r4 = 0
            if (r3 == 0) goto L50
            int r5 = r3.size()     // Catch: java.lang.Throwable -> L3c
            if (r5 <= 0) goto L50
            java.lang.Object r5 = r3.get(r9)     // Catch: java.lang.Throwable -> L3c
            m2.g$a r5 = (m2.g.a) r5     // Catch: java.lang.Throwable -> L3c
            if (r5 == 0) goto L50
            android.content.res.Configuration r6 = r5.f65061b     // Catch: java.lang.Throwable -> L3c
            android.content.res.Configuration r7 = r0.getConfiguration()     // Catch: java.lang.Throwable -> L3c
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L4d
            if (r8 != 0) goto L3f
            int r6 = r5.f65062c     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L49
            goto L3f
        L3c:
            r8 = move-exception
            goto Laf
        L3f:
            if (r8 == 0) goto L4d
            int r6 = r5.f65062c     // Catch: java.lang.Throwable -> L3c
            int r7 = r8.hashCode()     // Catch: java.lang.Throwable -> L3c
            if (r6 != r7) goto L4d
        L49:
            android.content.res.ColorStateList r3 = r5.f65060a     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            goto L52
        L4d:
            r3.remove(r9)     // Catch: java.lang.Throwable -> L3c
        L50:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            r3 = r4
        L52:
            if (r3 == 0) goto L55
            return r3
        L55:
            java.lang.ThreadLocal<android.util.TypedValue> r2 = p253m2.g.f65057a
            java.lang.Object r3 = r2.get()
            android.util.TypedValue r3 = (android.util.TypedValue) r3
            if (r3 != 0) goto L67
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            r2.set(r3)
        L67:
            r2 = 1
            r0.getValue(r9, r3, r2)
            int r2 = r3.type
            r3 = 28
            if (r2 < r3) goto L76
            r3 = 31
            if (r2 > r3) goto L76
            goto L7e
        L76:
            android.content.res.XmlResourceParser r2 = r0.getXml(r9)
            android.content.res.ColorStateList r4 = p253m2.c.a(r0, r2, r8)     // Catch: java.lang.Exception -> L7e
        L7e:
            if (r4 == 0) goto Laa
            java.lang.Object r2 = p253m2.g.f65059c
            monitor-enter(r2)
            java.util.WeakHashMap<m2.g$b, android.util.SparseArray<m2.g$a>> r0 = p253m2.g.f65058b     // Catch: java.lang.Throwable -> L96
            java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L96
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch: java.lang.Throwable -> L96
            if (r3 != 0) goto L98
            android.util.SparseArray r3 = new android.util.SparseArray     // Catch: java.lang.Throwable -> L96
            r3.<init>()     // Catch: java.lang.Throwable -> L96
            r0.put(r1, r3)     // Catch: java.lang.Throwable -> L96
            goto L98
        L96:
            r8 = move-exception
            goto La8
        L98:
            m2.g$a r0 = new m2.g$a     // Catch: java.lang.Throwable -> L96
            android.content.res.Resources r1 = r1.f65063a     // Catch: java.lang.Throwable -> L96
            android.content.res.Configuration r1 = r1.getConfiguration()     // Catch: java.lang.Throwable -> L96
            r0.<init>(r4, r1, r8)     // Catch: java.lang.Throwable -> L96
            r3.append(r9, r0)     // Catch: java.lang.Throwable -> L96
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L96
            goto Lae
        La8:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L96
            throw r8
        Laa:
            android.content.res.ColorStateList r4 = r0.getColorStateList(r9, r8)
        Lae:
            return r4
        Laf:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            throw r8
    }

    public static android.content.Intent c(android.content.Context r8, android.content.BroadcastReceiver r9, android.content.IntentFilter r10, java.lang.String r11, int r12) {
            r0 = r12 & 2
            if (r0 != 0) goto L11
            r1 = r12 & 4
            if (r1 == 0) goto L9
            goto L11
        L9:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required"
            r8.<init>(r9)
            throw r8
        L11:
            if (r0 == 0) goto L20
            r0 = r12 & 4
            if (r0 != 0) goto L18
            goto L20
        L18:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED"
            r8.<init>(r9)
            throw r8
        L20:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            r6 = 0
            if (r0 < r1) goto L31
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r7 = r12
            android.content.Intent r8 = r2.registerReceiver(r3, r4, r5, r6, r7)
            return r8
        L31:
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r7 = r12
            r8 = r7 & 4
            if (r8 == 0) goto L88
            if (r5 != 0) goto L88
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            android.content.Context r9 = r2.getApplicationContext()
            java.lang.String r9 = r9.getPackageName()
            r8.append(r9)
            java.lang.String r9 = ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            int r10 = L0.a.i(r2, r8)
            if (r10 == 0) goto L83
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r10 = r2.getOpPackageName()
            r8.append(r10)
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            int r9 = L0.a.i(r2, r8)
            if (r9 != 0) goto L75
            goto L83
        L75:
            java.lang.RuntimeException r9 = new java.lang.RuntimeException
            java.lang.String r10 = "Permission "
            java.lang.String r11 = " is required by your application to receive broadcasts, please add it to your manifest"
            java.lang.String r8 = F9.j.c(r10, r8, r11)
            r9.<init>(r8)
            throw r9
        L83:
            android.content.Intent r8 = r2.registerReceiver(r3, r4, r8, r6)
            return r8
        L88:
            r7 = 0
            android.content.Intent r8 = r2.registerReceiver(r3, r4, r5, r6, r7)
            return r8
    }
}
