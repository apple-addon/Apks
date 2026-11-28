package p016ae;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends p016ae.o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.RevocationBoundService f29071f;

    public s(com.google.android.gms.auth.api.signin.RevocationBoundService r2) {
            r1 = this;
            java.lang.String r0 = "com.google.android.gms.auth.api.signin.internal.IRevocationService"
            r1.<init>(r0)
            r1.f29071f = r2
            return
    }

    public final void A() {
            r3 = this;
            com.google.android.gms.auth.api.signin.RevocationBoundService r3 = r3.f29071f
            int r0 = android.os.Binder.getCallingUid()
            boolean r3 = p384se.h.a(r3, r0)
            if (r3 == 0) goto Ld
            return
        Ld:
            java.lang.SecurityException r3 = new java.lang.SecurityException
            int r0 = android.os.Binder.getCallingUid()
            java.lang.String r1 = "Calling UID "
            java.lang.String r2 = " is not Google Play services."
            java.lang.String r0 = J3.C1358q.d(r0, r1, r2)
            r3.<init>(r0)
            throw r3
    }
}
