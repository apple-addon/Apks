package p146ge;

/* JADX INFO: renamed from: ge.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4993b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f58770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f58771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f58772c;

    public C4993b(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "The log tag cannot be null or empty."
            p283ne.C5538m.f(r2, r0)
            r1.f58770a = r2
            r1.f58772c = r3
            int r2 = r2.length()
            r3 = 23
            if (r2 > r3) goto L16
            r2 = 1
            goto L17
        L16:
            r2 = 0
        L17:
            r1.f58771b = r2
            return
    }

    public final void a(java.lang.String r3, java.lang.Object... r4) {
            r2 = this;
            java.lang.String r0 = android.os.Build.TYPE
            java.lang.String r1 = "user"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1b
            boolean r0 = r2.f58771b
            if (r0 == 0) goto L1b
            java.lang.String r0 = r2.f58770a
            r1 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            if (r0 != 0) goto L18
            goto L1b
        L18:
            r2.c(r3, r4)
        L1b:
            return
    }

    public final void b(java.lang.String r3, java.lang.Object... r4) {
            r2 = this;
            java.lang.String r0 = android.os.Build.TYPE
            java.lang.String r1 = "user"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1b
            boolean r0 = r2.f58771b
            if (r0 == 0) goto L1b
            java.lang.String r0 = r2.f58770a
            r1 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            if (r0 != 0) goto L18
            goto L1b
        L18:
            r2.c(r3, r4)
        L1b:
            return
    }

    public final void c(java.lang.String r2, java.lang.Object... r3) {
            r1 = this;
            int r0 = r3.length
            if (r0 == 0) goto L9
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r2 = java.lang.String.format(r0, r2, r3)
        L9:
            java.lang.String r1 = r1.f58772c
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 == 0) goto L14
            java.lang.String r1 = ""
            goto L1c
        L14:
            java.lang.String r3 = "["
            java.lang.String r0 = "] "
            java.lang.String r1 = F9.j.c(r3, r1, r0)
        L1c:
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 != 0) goto L29
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.concat(r2)
        L29:
            return
    }
}
