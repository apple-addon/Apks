package J4;

/* JADX INFO: renamed from: J4.n2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1437n2 implements Zf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f8831a;

    public /* synthetic */ C1437n2(java.lang.Object r1) {
            r0 = this;
            r0.f8831a = r1
            r0.<init>()
            return
    }

    @Override // Zf.l
    public void a(java.lang.Throwable r3) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "custom command "
            r0.<init>(r1)
            java.lang.Object r2 = r2.f8831a
            java.lang.String r2 = (java.lang.String) r2
            r0.append(r2)
            java.lang.String r2 = " produced an error: "
            r0.append(r2)
            java.lang.String r2 = r3.getMessage()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            C3.C1005x.h(r2, r3)
            return
    }

    public void b(Zg.w r5) {
            r4 = this;
            java.lang.Object r0 = r4.f8831a
            Pg.b r0 = (Pg.b) r0
            java.lang.Object r0 = r0.get()
            Ed.i r0 = (Ed.i) r0
            Ed.c r1 = new Ed.c
            java.lang.String r2 = "json"
            r1.<init>(r2)
            C2.a r2 = new C2.a
            r3 = 5
            r2.<init>(r4, r3)
            java.lang.String r4 = "FIREBASE_APPQUALITY_SESSION"
            Hd.x r4 = r0.a(r4, r1, r2)
            Ed.a r0 = new Ed.a
            Ed.e r1 = Ed.e.DEFAULT
            r2 = 0
            r0.<init>(r2, r5, r1, r2)
            Hd.w r5 = new Hd.w
            r1 = 0
            r5.<init>(r1)
            r4.a(r0, r5)
            return
    }

    @Override // Zf.l
    public /* bridge */ /* synthetic */ void onSuccess(java.lang.Object r1) {
            r0 = this;
            J4.v4 r1 = (J4.v4) r1
            return
    }
}
