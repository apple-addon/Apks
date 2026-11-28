package p327ph;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p327ph.d implements p307oh.a {
    @Override // p327ph.d
    public final java.lang.Object a(java.lang.Object r2, java.lang.String r3) {
            r1 = this;
            boolean r0 = r2 instanceof java.util.Date
            if (r0 == 0) goto L23
            java.lang.String r0 = "exp"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L1c
            java.lang.String r0 = "iat"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L1c
            java.lang.String r0 = "nbf"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L23
        L1c:
            java.util.Date r2 = (java.util.Date) r2
            java.lang.Object r1 = r1.b(r3, r2)
            return r1
        L23:
            java.lang.Object r1 = super.a(r2, r3)
            return r1
    }

    @Override // p327ph.d, java.util.Map
    public final /* bridge */ /* synthetic */ java.lang.Object put(java.lang.String r1, java.lang.Object r2) {
            r0 = this;
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.a(r2, r1)
            return r0
    }
}
