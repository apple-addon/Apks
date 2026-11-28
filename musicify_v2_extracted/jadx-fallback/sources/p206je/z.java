package p206je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p206je.s f61180a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p206je.t f61181b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile p283ne.L f61182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.Object f61183d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static android.content.Context f61184e;

    static {
            je.o r0 = new je.o
            java.lang.String r1 = "0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"
            byte[] r1 = p206je.u.j1(r1)
            r0.<init>(r1)
            je.p r0 = new je.p
            java.lang.String r1 = "0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"
            byte[] r1 = p206je.u.j1(r1)
            r0.<init>(r1)
            je.q r0 = new je.q
            java.lang.String r1 = "0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"
            byte[] r1 = p206je.u.j1(r1)
            r0.<init>(r1)
            je.r r0 = new je.r
            java.lang.String r1 = "0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"
            byte[] r1 = p206je.u.j1(r1)
            r0.<init>(r1)
            je.s r0 = new je.s
            java.lang.String r1 = "0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"
            byte[] r1 = p206je.u.j1(r1)
            r0.<init>(r1)
            p206je.z.f61180a = r0
            je.t r0 = new je.t
            java.lang.String r1 = "0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"
            byte[] r1 = p206je.u.j1(r1)
            r0.<init>(r1)
            p206je.z.f61181b = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p206je.z.f61183d = r0
            return
    }

    public static void a() throws com.google.android.gms.dynamite.DynamiteModule.a {
            ne.L r0 = p206je.z.f61182c
            if (r0 == 0) goto L5
            return
        L5:
            android.content.Context r0 = p206je.z.f61184e
            p283ne.C5538m.h(r0)
            java.lang.Object r0 = p206je.z.f61183d
            monitor-enter(r0)
            ne.L r1 = p206je.z.f61182c     // Catch: java.lang.Throwable -> L3e
            if (r1 != 0) goto L40
            android.content.Context r1 = p206je.z.f61184e     // Catch: java.lang.Throwable -> L3e
            com.google.android.gms.dynamite.d r2 = com.google.android.gms.dynamite.DynamiteModule.f52846d     // Catch: java.lang.Throwable -> L3e
            java.lang.String r3 = "com.google.android.gms.googlecertificates"
            com.google.android.gms.dynamite.DynamiteModule r1 = com.google.android.gms.dynamite.DynamiteModule.c(r1, r2, r3)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r2 = "com.google.android.gms.common.GoogleCertificatesImpl"
            android.os.IBinder r1 = r1.b(r2)     // Catch: java.lang.Throwable -> L3e
            int r2 = p283ne.K.f65914f     // Catch: java.lang.Throwable -> L3e
            if (r1 != 0) goto L27
            r1 = 0
            goto L3b
        L27:
            java.lang.String r2 = "com.google.android.gms.common.internal.IGoogleCertificatesApi"
            android.os.IInterface r3 = r1.queryLocalInterface(r2)     // Catch: java.lang.Throwable -> L3e
            boolean r4 = r3 instanceof p283ne.L     // Catch: java.lang.Throwable -> L3e
            if (r4 == 0) goto L35
            r1 = r3
            ne.L r1 = (p283ne.L) r1     // Catch: java.lang.Throwable -> L3e
            goto L3b
        L35:
            ne.J r3 = new ne.J     // Catch: java.lang.Throwable -> L3e
            r3.<init>(r1, r2)     // Catch: java.lang.Throwable -> L3e
            r1 = r3
        L3b:
            p206je.z.f61182c = r1     // Catch: java.lang.Throwable -> L3e
            goto L40
        L3e:
            r1 = move-exception
            goto L42
        L40:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3e
            return
        L42:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3e
            throw r1
    }

    @java.lang.Deprecated
    public static p206je.H b(java.lang.String r3, p206je.v r4, boolean r5, boolean r6) {
            a()     // Catch: com.google.android.gms.dynamite.DynamiteModule.a -> L36
            android.content.Context r0 = p206je.z.f61184e
            p283ne.C5538m.h(r0)
            je.E r0 = new je.E
            r0.<init>(r3, r4, r5, r6)
            ne.L r6 = p206je.z.f61182c     // Catch: android.os.RemoteException -> L2e
            android.content.Context r1 = p206je.z.f61184e     // Catch: android.os.RemoteException -> L2e
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: android.os.RemoteException -> L2e
            ve.b r2 = new ve.b     // Catch: android.os.RemoteException -> L2e
            r2.<init>(r1)     // Catch: android.os.RemoteException -> L2e
            boolean r6 = r6.h3(r0, r2)     // Catch: android.os.RemoteException -> L2e
            if (r6 == 0) goto L23
            je.H r3 = p206je.H.f61134c
            return r3
        L23:
            je.w r6 = new je.w
            r6.<init>(r5, r3, r4)
            je.G r3 = new je.G
            r3.<init>(r6)
            return r3
        L2e:
            r3 = move-exception
            java.lang.String r4 = "module call"
            je.H r3 = p206je.H.c(r4, r3)
            return r3
        L36:
            r3 = move-exception
            java.lang.String r4 = r3.getMessage()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r5 = "module init: "
            java.lang.String r4 = r5.concat(r4)
            je.H r3 = p206je.H.c(r4, r3)
            return r3
    }
}
