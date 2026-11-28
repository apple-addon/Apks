package com.google.android.gms.auth.api.signin;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public final class RevocationBoundService extends android.app.Service {
    public RevocationBoundService() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.app.Service
    public final android.os.IBinder onBind(android.content.Intent r3) {
            r2 = this;
            java.lang.String r0 = r3.getAction()
            java.lang.String r1 = "com.google.android.gms.auth.api.signin.RevocationBoundService.disconnect"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L28
            java.lang.String r0 = r3.getAction()
            java.lang.String r1 = "com.google.android.gms.auth.api.signin.RevocationBoundService.clearClientState"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L19
            goto L28
        L19:
            java.lang.String r2 = r3.getAction()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r3 = "Unknown action sent to RevocationBoundService: "
            r3.concat(r2)
            r2 = 0
            return r2
        L28:
            java.lang.String r0 = "RevocationService"
            r1 = 2
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            if (r0 == 0) goto L3e
            java.lang.String r3 = r3.getAction()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r0 = "RevocationBoundService handling "
            r0.concat(r3)
        L3e:
            ae.s r3 = new ae.s
            r3.<init>(r2)
            return r3
    }
}
