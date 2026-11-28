package p206je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w implements java.util.concurrent.Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f61172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f61173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p206je.v f61174c;

    public /* synthetic */ w(boolean r1, java.lang.String r2, p206je.v r3) {
            r0 = this;
            r0.<init>()
            r0.f61172a = r1
            r0.f61173b = r2
            r0.f61174c = r3
            return
    }

    @Override // java.util.concurrent.Callable
    public final java.lang.Object call() {
            r6 = this;
            je.v r0 = r6.f61174c
            r1 = 0
            boolean r2 = r6.f61172a
            java.lang.String r6 = r6.f61173b
            if (r2 != 0) goto L15
            r3 = 1
            je.H r3 = p206je.z.b(r6, r0, r3, r1)
            boolean r3 = r3.f61135a
            if (r3 == 0) goto L15
            java.lang.String r3 = "debug cert rejected"
            goto L17
        L15:
            java.lang.String r3 = "not allowed"
        L17:
            java.lang.String r4 = "SHA-256"
        L19:
            r5 = 2
            if (r1 >= r5) goto L25
            java.security.MessageDigest r5 = java.security.MessageDigest.getInstance(r4)     // Catch: java.security.NoSuchAlgorithmException -> L22
            if (r5 != 0) goto L26
        L22:
            int r1 = r1 + 1
            goto L19
        L25:
            r5 = 0
        L26:
            p283ne.C5538m.h(r5)
            byte[] r0 = r0.f61171h
            byte[] r0 = r5.digest(r0)
            java.lang.String r0 = p384se.c.a(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r3 = ": pkg="
            r1.append(r3)
            r1.append(r6)
            java.lang.String r6 = ", sha256="
            r1.append(r6)
            r1.append(r0)
            java.lang.String r6 = ", atk="
            r1.append(r6)
            r1.append(r2)
            java.lang.String r6 = ", ver=12451000.false"
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            return r6
    }
}
