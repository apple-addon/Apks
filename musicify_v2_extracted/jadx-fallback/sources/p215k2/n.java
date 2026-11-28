package p215k2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends p215k2.o {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static android.app.Notification.Builder a(android.app.Notification.Builder r0, java.lang.String r1) {
                android.app.Notification$Builder r0 = r0.setCategory(r1)
                return r0
        }
    }

    public n() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p215k2.o
    public final void a(android.os.Bundle r2) {
            r1 = this;
            super.a(r2)
            java.lang.String r1 = "android.callType"
            r0 = 0
            r2.putInt(r1, r0)
            java.lang.String r1 = "android.callIsVideo"
            r2.putBoolean(r1, r0)
            java.lang.String r1 = "android.verificationText"
            r0 = 0
            r2.putCharSequence(r1, r0)
            java.lang.String r1 = "android.answerIntent"
            r2.putParcelable(r1, r0)
            java.lang.String r1 = "android.declineIntent"
            r2.putParcelable(r1, r0)
            java.lang.String r1 = "android.hangUpIntent"
            r2.putParcelable(r1, r0)
            return
    }

    @Override // p215k2.o
    public final void b(p215k2.p r4) {
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L14
            java.lang.String r3 = "NotifCompat"
            r4 = 3
            boolean r3 = android.util.Log.isLoggable(r3, r4)
            if (r3 == 0) goto L13
            r3 = 0
            java.lang.String.valueOf(r3)
        L13:
            return
        L14:
            android.app.Notification$Builder r4 = r4.f61808a
            r0 = 0
            r4.setContentTitle(r0)
            k2.m r1 = r3.f61807a
            android.os.Bundle r1 = r1.f61800q
            if (r1 == 0) goto L31
            java.lang.String r2 = "android.text"
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L31
            k2.m r3 = r3.f61807a
            android.os.Bundle r3 = r3.f61800q
            java.lang.CharSequence r3 = r3.getCharSequence(r2)
            goto L32
        L31:
            r3 = r0
        L32:
            if (r3 != 0) goto L35
            goto L36
        L35:
            r0 = r3
        L36:
            r4.setContentText(r0)
            java.lang.String r3 = "call"
            k2.n.a.a(r4, r3)
            return
    }

    @Override // p215k2.o
    public final java.lang.String c() {
            r0 = this;
            java.lang.String r0 = "androidx.core.app.NotificationCompat$CallStyle"
            return r0
    }
}
