package Mf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rf.B f12511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f12512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ve.l f12513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Kf.f f12514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rf.C2018d f12515e;

    public p(android.content.Context r5, Rf.B r6, Kf.f r7) {
            r4 = this;
            r4.<init>()
            Ve.l r0 = new Ve.l
            r0.<init>()
            r4.f12513c = r0
            java.lang.String r1 = r5.getPackageName()
            r4.f12512b = r1
            r4.f12511a = r6
            r4.f12514d = r7
            Rf.d r7 = new Rf.d
            android.content.Intent r1 = Mf.q.f12516a
            E5.c r2 = new E5.c
            r3 = 2
            r2.<init>(r3)
            r7.<init>(r5, r6, r1, r2)
            r4.f12515e = r7
            Mf.i r6 = new Mf.i
            r6.<init>(r4, r0, r5)
            android.os.Handler r4 = r7.a()
            r4.post(r6)
            return
    }

    public static android.os.Bundle a(Mf.p r2, Mf.v r3, long r4, long r6) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "package.name"
            java.lang.String r2 = r2.f12512b
            r0.putString(r1, r2)
            java.lang.String r2 = "cloud.prj"
            r0.putLong(r2, r4)
            r2 = 0
            java.lang.String r4 = "nonce"
            r0.putString(r4, r2)
            java.lang.String r2 = "warm.up.sid"
            r0.putLong(r2, r6)
            java.lang.String r2 = "playcore.integrity.version.major"
            r4 = 1
            r0.putInt(r2, r4)
            java.lang.String r2 = "playcore.integrity.version.minor"
            r4 = 5
            r0.putInt(r2, r4)
            java.lang.String r2 = "playcore.integrity.version.patch"
            r5 = 0
            r0.putInt(r2, r5)
            java.lang.String r2 = "webview.request.mode"
            r0.putInt(r2, r5)
            java.util.ArrayList r2 = new java.util.ArrayList
            Rf.o r3 = r3.f12523a
            r2.<init>(r3)
            java.lang.String r3 = "request.verdict.opt.out"
            r0.putIntegerArrayList(r3, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            long r5 = java.lang.System.currentTimeMillis()
            Rf.u r3 = new Rf.u
            r3.<init>(r4, r5)
            r2.add(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            java.util.ArrayList r2 = F3.m.i(r2)
            r3.<init>(r2)
            java.lang.String r2 = "event_timestamps"
            r0.putParcelableArrayList(r2, r3)
            return r0
    }

    public static android.os.Bundle b(Mf.p r3, long r4) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "package.name"
            java.lang.String r3 = r3.f12512b
            r0.putString(r1, r3)
            java.lang.String r3 = "cloud.prj"
            r0.putLong(r3, r4)
            java.lang.String r3 = "playcore.integrity.version.major"
            r4 = 1
            r0.putInt(r3, r4)
            java.lang.String r3 = "playcore.integrity.version.minor"
            r4 = 5
            r0.putInt(r3, r4)
            java.lang.String r3 = "playcore.integrity.version.patch"
            r4 = 0
            r0.putInt(r3, r4)
            java.lang.String r3 = "webview.request.mode"
            r0.putInt(r3, r4)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            long r4 = java.lang.System.currentTimeMillis()
            Rf.u r1 = new Rf.u
            r2 = 4
            r1.<init>(r2, r4)
            r3.add(r1)
            java.util.ArrayList r4 = new java.util.ArrayList
            java.util.ArrayList r3 = F3.m.i(r3)
            r4.<init>(r3)
            java.lang.String r3 = "event_timestamps"
            r0.putParcelableArrayList(r3, r4)
            return r0
    }

    public static boolean c(Mf.p r1) {
            Ve.l r1 = r1.f12513c
            Ve.F r0 = r1.f24187a
            boolean r0 = r0.o()
            if (r0 == 0) goto L1a
            Ve.F r1 = r1.f24187a
            java.lang.Object r1 = r1.k()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            if (r1 != 0) goto L1a
            r1 = 1
            return r1
        L1a:
            r1 = 0
            return r1
    }
}
