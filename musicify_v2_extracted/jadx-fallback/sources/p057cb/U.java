package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class U implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36809a;

    public /* synthetic */ U(int r1) {
            r0 = this;
            r0.f36809a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            int r0 = r0.f36809a
            switch(r0) {
                case 0: goto L21;
                case 1: goto L10;
                default: goto L5;
            }
        L5:
            L0.w r1 = (L0.w) r1
            K1.f$c r2 = (K1.f.c) r2
            int r0 = r2.f9873a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L10:
            m1.u r1 = (p252m1.InterfaceC5472u) r1
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r0 = r2.intValue()
            int r0 = r1.f(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L21:
            java.lang.Integer r1 = (java.lang.Integer) r1
            r1.intValue()
            db.a r2 = (p079db.a) r2
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "pl_"
            r0.<init>(r1)
            java.lang.String r1 = r2.f56685a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
