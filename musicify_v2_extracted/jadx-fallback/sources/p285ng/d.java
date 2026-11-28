package p285ng;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Qe.a.InterfaceC0171a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p285ng.e f66061a;

    public d(p285ng.e r1) {
            r0 = this;
            r0.<init>()
            r0.f66061a = r1
            return
    }

    @Override // Re.H1
    public final void a(long r2, android.os.Bundle r4, java.lang.String r5, java.lang.String r6) {
            r1 = this;
            if (r5 == 0) goto L25
            Uf.L<java.lang.String> r5 = p285ng.a.f66054a
            boolean r5 = r5.contains(r6)
            if (r5 != 0) goto L25
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r0 = "name"
            r5.putString(r0, r6)
            java.lang.String r6 = "timestampInMillis"
            r5.putLong(r6, r2)
            java.lang.String r2 = "params"
            r5.putBundle(r2, r4)
            ng.e r1 = r1.f66061a
            B1.e r1 = r1.f66062a
            r1.e(r5)
        L25:
            return
    }
}
