package Pf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f15435a;

    public g(java.lang.String r6) {
            r5 = this;
            r5.<init>()
            int r0 = android.os.Process.myUid()
            int r1 = android.os.Process.myPid()
            java.lang.String r2 = "UID: ["
            java.lang.String r3 = "]  PID: ["
            java.lang.String r4 = "] "
            java.lang.String r0 = B3.b.a(r2, r0, r3, r1, r4)
            java.lang.String r6 = r0.concat(r6)
            r5.f15435a = r6
            return
    }

    public static java.lang.String b(java.lang.String r2, java.lang.String r3, java.lang.Object... r4) {
            int r0 = r4.length
            if (r0 <= 0) goto L1d
            java.util.Locale r0 = java.util.Locale.US     // Catch: java.util.IllegalFormatException -> La
            java.lang.String r3 = java.lang.String.format(r0, r3, r4)     // Catch: java.util.IllegalFormatException -> La
            goto L1d
        La:
            java.lang.String r0 = "Unable to format "
            r0.concat(r3)
            java.lang.String r0 = ", "
            java.lang.String r4 = android.text.TextUtils.join(r0, r4)
            java.lang.String r0 = " ["
            java.lang.String r1 = "]"
            java.lang.String r3 = I3.C1283d.d(r3, r0, r4, r1)
        L1d:
            java.lang.String r4 = " : "
            java.lang.String r2 = J3.C1334e.a(r2, r4, r3)
            return r2
    }

    public final void a(java.lang.String r3, java.lang.Object... r4) {
            r2 = this;
            r0 = 4
            java.lang.String r1 = "PlayCore"
            boolean r0 = android.util.Log.isLoggable(r1, r0)
            if (r0 == 0) goto Le
            java.lang.String r2 = r2.f15435a
            b(r2, r3, r4)
        Le:
            return
    }
}
