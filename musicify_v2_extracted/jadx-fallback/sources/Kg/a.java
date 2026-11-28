package Kg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Ig.d {
    @Override // Ig.a
    public final void encode(java.lang.Object r2, Ig.e r3) {
            r1 = this;
            Ig.b r1 = new Ig.b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Couldn't find encoder for type "
            r3.<init>(r0)
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getCanonicalName()
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r1.<init>(r2)
            throw r1
    }
}
