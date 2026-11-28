package p186ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends He.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p186ie.C5065c f59806a;

    public i(p186ie.C5065c r1, android.os.Looper r2) {
            r0 = this;
            r0.f59806a = r1
            r0.<init>(r2)
            android.os.Looper.getMainLooper()
            return
    }

    @Override // android.os.Handler
    public final void handleMessage(android.os.Message r8) {
            r7 = this;
            ie.c r7 = r7.f59806a
            if (r8 == 0) goto L11b
            java.lang.Object r0 = r8.obj
            boolean r1 = r0 instanceof android.content.Intent
            if (r1 == 0) goto L11b
            android.content.Intent r0 = (android.content.Intent) r0
            ie.k r1 = new ie.k
            r1.<init>()
            r0.setExtrasClassLoader(r1)
            java.lang.String r1 = "google.messenger"
            boolean r1 = r0.hasExtra(r1)
            if (r1 == 0) goto L33
            java.lang.String r1 = "google.messenger"
            android.os.Parcelable r0 = r0.getParcelableExtra(r1)
            boolean r1 = r0 instanceof p186ie.l
            if (r1 == 0) goto L2b
            r1 = r0
            ie.l r1 = (p186ie.l) r1
            r7.f59799g = r1
        L2b:
            boolean r1 = r0 instanceof android.os.Messenger
            if (r1 == 0) goto L33
            android.os.Messenger r0 = (android.os.Messenger) r0
            r7.f59798f = r0
        L33:
            java.lang.Object r8 = r8.obj
            android.content.Intent r8 = (android.content.Intent) r8
            java.lang.String r0 = r8.getAction()
            java.lang.String r1 = "com.google.android.c2dm.intent.REGISTRATION"
            boolean r1 = java.util.Objects.equals(r0, r1)
            r2 = 3
            if (r1 != 0) goto L56
            java.lang.String r7 = "Rpc"
            boolean r7 = android.util.Log.isLoggable(r7, r2)
            if (r7 == 0) goto L11b
            java.lang.String r7 = java.lang.String.valueOf(r0)
            java.lang.String r8 = "Unexpected response action: "
            r8.concat(r7)
            return
        L56:
            java.lang.String r0 = "registration_id"
            java.lang.String r0 = r8.getStringExtra(r0)
            if (r0 != 0) goto L64
            java.lang.String r0 = "unregistered"
            java.lang.String r0 = r8.getStringExtra(r0)
        L64:
            r1 = 1
            r3 = 2
            if (r0 != 0) goto Leb
            java.lang.String r0 = "error"
            java.lang.String r0 = r8.getStringExtra(r0)
            if (r0 != 0) goto L7e
            android.os.Bundle r7 = r8.getExtras()
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r8 = "Unexpected response, no error or registration id "
            r8.concat(r7)
            return
        L7e:
            java.lang.String r4 = "Rpc"
            boolean r4 = android.util.Log.isLoggable(r4, r2)
            if (r4 == 0) goto L8b
            java.lang.String r4 = "Received InstanceID error "
            r4.concat(r0)
        L8b:
            java.lang.String r4 = "|"
            boolean r4 = r0.startsWith(r4)
            if (r4 == 0) goto Lcb
            java.lang.String r4 = "\\|"
            java.lang.String[] r4 = r0.split(r4)
            int r5 = r4.length
            if (r5 <= r3) goto Lc5
            r5 = r4[r1]
            java.lang.String r6 = "ID"
            boolean r5 = java.util.Objects.equals(r5, r6)
            if (r5 != 0) goto La7
            goto Lc5
        La7:
            r0 = r4[r3]
            r2 = r4[r2]
            java.lang.String r3 = ":"
            boolean r3 = r2.startsWith(r3)
            if (r3 == 0) goto Lb7
            java.lang.String r2 = r2.substring(r1)
        Lb7:
            java.lang.String r1 = "error"
            android.content.Intent r8 = r8.putExtra(r1, r2)
            android.os.Bundle r8 = r8.getExtras()
            r7.b(r0, r8)
            return
        Lc5:
            java.lang.String r7 = "Unexpected structured response "
            r7.concat(r0)
            return
        Lcb:
            F.b0 r4 = r7.f59793a
            monitor-enter(r4)
            r0 = 0
        Lcf:
            F.b0 r1 = r7.f59793a     // Catch: java.lang.Throwable -> Le5
            int r2 = r1.f3590c     // Catch: java.lang.Throwable -> Le5
            if (r0 >= r2) goto Le7
            java.lang.Object r1 = r1.h(r0)     // Catch: java.lang.Throwable -> Le5
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Le5
            android.os.Bundle r2 = r8.getExtras()     // Catch: java.lang.Throwable -> Le5
            r7.b(r1, r2)     // Catch: java.lang.Throwable -> Le5
            int r0 = r0 + 1
            goto Lcf
        Le5:
            r7 = move-exception
            goto Le9
        Le7:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le5
            return
        Le9:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le5
            throw r7
        Leb:
            java.util.regex.Pattern r4 = p186ie.C5065c.f59792j
            java.util.regex.Matcher r4 = r4.matcher(r0)
            boolean r5 = r4.matches()
            if (r5 != 0) goto L105
            java.lang.String r7 = "Rpc"
            boolean r7 = android.util.Log.isLoggable(r7, r2)
            if (r7 == 0) goto L11b
            java.lang.String r7 = "Unexpected response string: "
            r7.concat(r0)
            return
        L105:
            java.lang.String r0 = r4.group(r1)
            java.lang.String r1 = r4.group(r3)
            if (r0 == 0) goto L11b
            android.os.Bundle r8 = r8.getExtras()
            java.lang.String r2 = "registration_id"
            r8.putString(r2, r1)
            r7.b(r0, r8)
        L11b:
            return
    }
}
