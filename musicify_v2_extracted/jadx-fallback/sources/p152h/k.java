package p152h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i.c.f f58973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i.c.b f58974b;

    public k() {
            r3 = this;
            r3.<init>()
            i.c$c r0 = p171i.c.C0702c.f59385a
            r3.f58973a = r0
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            r2 = 1
            if (r0 < r1) goto Lf
            goto L1a
        Lf:
            r0 = 30
            int r0 = android.os.ext.SdkExtensions.getExtensionVersion(r0)
            r1 = 2
            if (r0 < r1) goto L19
            goto L1a
        L19:
            r2 = 0
        L1a:
            if (r2 == 0) goto L1f
            p171i.b.a()
        L1f:
            i.c$b$a r0 = i.c.b.a.f59383a
            r3.f58974b = r0
            return
    }
}
