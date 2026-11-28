package Mf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p227ke.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Exception f12485b;

    public a(int r6, java.lang.Exception r7) {
            r5 = this;
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            java.util.Locale r1 = java.util.Locale.ROOT
            java.util.HashMap r1 = Nf.a.f13434a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            boolean r3 = r1.containsKey(r2)
            if (r3 == 0) goto L2e
            java.util.HashMap r3 = Nf.a.f13435b
            boolean r4 = r3.containsKey(r2)
            if (r4 != 0) goto L19
            goto L2e
        L19:
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r3.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = " (https://developer.android.com/google/play/integrity/reference/com/google/android/play/core/integrity/model/StandardIntegrityErrorCode.html#"
            java.lang.String r4 = ")"
            java.lang.String r1 = I3.C1283d.d(r1, r3, r2, r4)
            goto L30
        L2e:
            java.lang.String r1 = ""
        L30:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Standard Integrity API error ("
            r2.<init>(r3)
            r2.append(r6)
            java.lang.String r3 = "): "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = "."
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r2 = 0
            r0.<init>(r6, r1, r2, r2)
            r5.<init>(r0)
            if (r6 == 0) goto L57
            r5.f12485b = r7
            return
        L57:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "ErrorCode should not be 0."
            r5.<init>(r6)
            throw r5
    }

    @Override // java.lang.Throwable
    public final synchronized java.lang.Throwable getCause() {
            r1 = this;
            monitor-enter(r1)
            java.lang.Exception r0 = r1.f12485b     // Catch: java.lang.Throwable -> L5
            monitor-exit(r1)
            return r0
        L5:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            throw r0
    }
}
