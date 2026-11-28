package Rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18535a;

    public /* synthetic */ v(int r1) {
            r0 = this;
            r0.f18535a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            int r0 = r0.f18535a
            switch(r0) {
                case 0: goto L29;
                default: goto L5;
            }
        L5:
            java.lang.String r1 = (java.lang.String) r1
            X2.s$b r2 = (X2.s.b) r2
            int r0 = r1.length()
            if (r0 != 0) goto L14
            java.lang.String r0 = r2.toString()
            goto L28
        L14:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
        L28:
            return r0
        L29:
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r0 = r1.intValue()
            ei.e$a r2 = (ei.e.a) r2
            int r0 = r0 + 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }
}
