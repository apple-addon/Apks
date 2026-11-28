package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final android.net.Uri f65919a = null;

    static {
            android.net.Uri$Builder r0 = new android.net.Uri$Builder
            r0.<init>()
            java.lang.String r1 = "content"
            android.net.Uri$Builder r0 = r0.scheme(r1)
            java.lang.String r1 = "com.google.android.gms.chimera"
            android.net.Uri$Builder r0 = r0.authority(r1)
            android.net.Uri r0 = r0.build()
            p283ne.P.f65919a = r0
            return
    }

    public static android.content.Intent a(android.content.Context r4, p283ne.c0 r5) throws p283ne.N {
            java.lang.String r0 = r5.f65964a
            r1 = 0
            if (r0 != 0) goto Lf
            android.content.Intent r4 = new android.content.Intent
            r4.<init>()
            android.content.Intent r4 = r4.setComponent(r1)
            return r4
        Lf:
            boolean r2 = r5.f65966c
            if (r2 == 0) goto L81
            java.lang.String r2 = "serviceActionBundleKey"
            android.os.Bundle r2 = F9.g.d(r2, r0)
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.lang.Throwable -> L2f
            android.net.Uri r3 = p283ne.P.f65919a     // Catch: java.lang.Throwable -> L2f
            android.content.ContentProviderClient r4 = r4.acquireUnstableContentProviderClient(r3)     // Catch: java.lang.Throwable -> L2f
            if (r4 == 0) goto L36
            java.lang.String r3 = "serviceIntentCall"
            android.os.Bundle r2 = r4.call(r3, r1, r2)     // Catch: java.lang.Throwable -> L31
            r4.release()     // Catch: java.lang.Throwable -> L2f java.lang.Throwable -> L2f
            goto L48
        L2f:
            r4 = move-exception
            goto L3e
        L31:
            r2 = move-exception
            r4.release()     // Catch: java.lang.Throwable -> L2f java.lang.Throwable -> L2f
            throw r2     // Catch: java.lang.Throwable -> L2f java.lang.Throwable -> L2f
        L36:
            android.os.RemoteException r4 = new android.os.RemoteException     // Catch: java.lang.Throwable -> L2f java.lang.Throwable -> L2f
            java.lang.String r2 = "Failed to acquire ContentProviderClient"
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L2f java.lang.Throwable -> L2f
            throw r4     // Catch: java.lang.Throwable -> L2f java.lang.Throwable -> L2f
        L3e:
            java.lang.String r2 = "Dynamic intent resolution failed: "
            java.lang.String r4 = r4.toString()
            r2.concat(r4)
            r2 = r1
        L48:
            if (r2 != 0) goto L4b
            goto L61
        L4b:
            java.lang.String r4 = "serviceResponseIntentKey"
            android.os.Parcelable r4 = r2.getParcelable(r4)
            android.content.Intent r4 = (android.content.Intent) r4
            if (r4 == 0) goto L57
            r1 = r4
            goto L61
        L57:
            java.lang.String r4 = "serviceMissingResolutionIntentKey"
            android.os.Parcelable r4 = r2.getParcelable(r4)
            android.app.PendingIntent r4 = (android.app.PendingIntent) r4
            if (r4 != 0) goto L69
        L61:
            if (r1 != 0) goto L81
            java.lang.String r4 = "Dynamic lookup for intent failed for action: "
            r4.concat(r0)
            goto L81
        L69:
            int r5 = r0.length()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r5 = r5 + 72
            r0.<init>(r5)
            ne.N r5 = new ne.N
            je.b r0 = new je.b
            r2 = 25
            r0.<init>(r2, r4, r1)
            r5.<init>(r0)
            throw r5
        L81:
            if (r1 != 0) goto L8f
            android.content.Intent r4 = new android.content.Intent
            r4.<init>(r0)
            java.lang.String r5 = r5.f65965b
            android.content.Intent r4 = r4.setPackage(r5)
            return r4
        L8f:
            return r1
    }
}
