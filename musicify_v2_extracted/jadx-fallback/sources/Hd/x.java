package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class x<T> implements Ed.h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Hd.l f6296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f6297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ed.c f6298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ed.g<T, byte[]> f6299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Hd.y f6300e;

    public x(Hd.l r1, java.lang.String r2, Ed.c r3, Ed.g r4, Hd.y r5) {
            r0 = this;
            r0.<init>()
            r0.f6296a = r1
            r0.f6297b = r2
            r0.f6298c = r3
            r0.f6299d = r4
            r0.f6300e = r5
            return
    }

    public final void a(Ed.a r7, Ed.j r8) {
            r6 = this;
            Hd.l r1 = r6.f6296a
            java.lang.String r2 = r6.f6297b
            Ed.g<T, byte[]> r4 = r6.f6299d
            if (r4 == 0) goto L7c
            Ed.c r5 = r6.f6298c
            Hd.k r0 = new Hd.k
            r3 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            Hd.y r6 = r6.f6300e
            Ed.a r7 = r0.f6270c
            Ed.e r1 = r7.f3362c
            Hd.l r2 = r0.f6268a
            Hd.l r1 = r2.e(r1)
            Hd.j$a r2 = new Hd.j$a
            r2.<init>()
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r2.f6263f = r3
            Qd.a r3 = r6.f6302a
            long r3 = r3.b()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r2.f6261d = r3
            Qd.a r3 = r6.f6303b
            long r3 = r3.b()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r2.f6262e = r3
            java.lang.String r3 = r0.f6269b
            if (r3 == 0) goto L74
            r2.f6258a = r3
            Hd.o r3 = new Hd.o
            T r4 = r7.f3361b
            Ed.g<?, byte[]> r5 = r0.f6271d
            java.lang.Object r4 = r5.apply(r4)
            byte[] r4 = (byte[]) r4
            Ed.c r0 = r0.f6272e
            r3.<init>(r0, r4)
            r2.f6260c = r3
            java.lang.Integer r0 = r7.f3360a
            r2.f6259b = r0
            Ed.b r0 = r7.f3363d
            if (r0 == 0) goto L67
            java.lang.Integer r0 = r0.f3364a
            if (r0 == 0) goto L67
            r2.f6264g = r0
        L67:
            r7.getClass()
            Hd.j r7 = r2.b()
            Md.e r6 = r6.f6304c
            r6.a(r1, r7, r8)
            return
        L74:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            java.lang.String r7 = "Null transportName"
            r6.<init>(r7)
            throw r6
        L7c:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            java.lang.String r7 = "Null transformer"
            r6.<init>(r7)
            throw r6
    }
}
