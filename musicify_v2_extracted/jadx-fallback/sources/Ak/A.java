package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ak.B f572a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ak.C0949c f573b = null;

    static {
            java.lang.String r0 = "java.vm.name"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            r0.getClass()
            java.lang.String r1 = "RoboVM"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L3c
            java.lang.String r1 = "Dalvik"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L28
            Ak.B$b r0 = new Ak.B$b
            r0.<init>()
            Ak.A.f572a = r0
            Ak.c$a r0 = new Ak.c$a
            r0.<init>()
            Ak.A.f573b = r0
            return
        L28:
            Ak.a r0 = new Ak.a
            r0.<init>()
            Ak.B$a r0 = new Ak.B$a
            r0.<init>()
            Ak.A.f572a = r0
            Ak.c$a r0 = new Ak.c$a
            r0.<init>()
            Ak.A.f573b = r0
            return
        L3c:
            Ak.B r0 = new Ak.B
            r0.<init>()
            Ak.A.f572a = r0
            Ak.c r0 = new Ak.c
            r0.<init>()
            Ak.A.f573b = r0
            return
    }
}
