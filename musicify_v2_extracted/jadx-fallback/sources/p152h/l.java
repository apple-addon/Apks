package p152h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static p152h.k a() {
            i.c$d r0 = i.c.d.f59386a
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            r3 = 33
            r4 = 2
            if (r1 < r3) goto Lc
            goto L12
        Lc:
            int r5 = android.os.ext.SdkExtensions.getExtensionVersion(r2)
            if (r5 < r4) goto L15
        L12:
            p171i.b.a()
        L15:
            i.c$b$a r5 = i.c.b.a.f59383a
            java.lang.String r6 = "defaultTab"
            kotlin.jvm.internal.l.g(r5, r6)
            if (r1 < r3) goto L1f
            goto L25
        L1f:
            int r1 = android.os.ext.SdkExtensions.getExtensionVersion(r2)
            if (r1 < r4) goto L28
        L25:
            p171i.b.a()
        L28:
            h.k r1 = new h.k
            r1.<init>()
            r1.f58973a = r0
            r1.f58974b = r5
            return r1
    }
}
