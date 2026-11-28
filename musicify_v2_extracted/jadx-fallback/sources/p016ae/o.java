package p016ae;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class o extends Ee.p {
    @Override // Ee.p
    public final boolean s(int r11, android.os.Parcel r12, android.os.Parcel r13) throws android.os.RemoteException {
            r10 = this;
            r12 = 9
            r13 = 0
            r0 = 1
            if (r11 == r0) goto L19
            r12 = 2
            if (r11 == r12) goto La
            return r13
        La:
            ae.s r10 = (p016ae.s) r10
            r10.A()
            com.google.android.gms.auth.api.signin.RevocationBoundService r10 = r10.f29071f
            ae.n r10 = p016ae.n.a(r10)
            r10.b()
            return r0
        L19:
            ae.s r10 = (p016ae.s) r10
            r10.A()
            com.google.android.gms.auth.api.signin.RevocationBoundService r11 = r10.f29071f
            ae.b r11 = p016ae.b.a(r11)
            com.google.android.gms.auth.api.signin.GoogleSignInAccount r1 = r11.b()
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r2 = com.google.android.gms.auth.api.signin.GoogleSignInOptions.l
            r3 = 0
            if (r1 == 0) goto L4d
            java.lang.String r2 = "defaultGoogleSignInAccount"
            java.lang.String r2 = r11.e(r2)
            boolean r4 = android.text.TextUtils.isEmpty(r2)
            if (r4 == 0) goto L3a
            goto L4c
        L3a:
            java.lang.String r4 = "googleSignInOptions"
            java.lang.String r2 = p016ae.b.f(r4, r2)
            java.lang.String r11 = r11.e(r2)
            if (r11 == 0) goto L4c
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r11 = com.google.android.gms.auth.api.signin.GoogleSignInOptions.a0(r11)     // Catch: org.json.JSONException -> L4c
            r2 = r11
            goto L4d
        L4c:
            r2 = r3
        L4d:
            r8 = r2
            Zd.a r4 = new Zd.a
            p283ne.C5538m.h(r8)
            ke.a<com.google.android.gms.auth.api.signin.GoogleSignInOptions> r7 = Wd.a.f24998a
            Ei.k0 r11 = new Ei.k0
            r11.<init>(r12)
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            ke.f$a r9 = new ke.f$a
            r9.<init>(r11, r2)
            r6 = 0
            com.google.android.gms.auth.api.signin.RevocationBoundService r5 = r10.f29071f
            r4.<init>(r5, r6, r7, r8, r9)
            r10 = 3
            le.D r11 = r4.f62875i
            android.content.Context r2 = r4.f62867a
            if (r1 == 0) goto Lde
            int r1 = r4.e()
            if (r1 != r10) goto L78
            r1 = r0
            goto L79
        L78:
            r1 = r13
        L79:
            java.lang.Object[] r13 = new java.lang.Object[r13]
            qe.a r4 = p016ae.m.f29068a
            int r5 = r4.f74294c
            if (r5 > r10) goto L86
            java.lang.String r10 = "Revoking access"
            r4.a(r10, r13)
        L86:
            ae.b r10 = p016ae.b.a(r2)
            java.lang.String r13 = "refreshToken"
            java.lang.String r10 = r10.e(r13)
            p016ae.m.a(r2)
            if (r1 == 0) goto Lc2
            if (r10 != 0) goto Lb2
            qe.a r10 = p016ae.e.f29060c
            com.google.android.gms.common.api.Status r10 = new com.google.android.gms.common.api.Status
            r11 = 4
            r10.<init>(r11, r3, r3, r3)
            boolean r11 = r10.a0()
            r11 = r11 ^ r0
            java.lang.String r13 = "Status code must not be SUCCESS"
            p283ne.C5538m.a(r13, r11)
            ke.n r11 = new ke.n
            r11.<init>(r10)
            r11.g(r10)
            goto Lcb
        Lb2:
            ae.e r11 = new ae.e
            r11.<init>(r10)
            java.lang.Thread r10 = new java.lang.Thread
            r10.<init>(r11)
            r10.start()
            le.o r11 = r11.f29062b
            goto Lcb
        Lc2:
            ae.k r10 = new ae.k
            r10.<init>(r11)
            r11.a(r10)
            r11 = r10
        Lcb:
            k8.V r10 = new k8.V
            r10.<init>(r12)
            Ve.l r12 = new Ve.l
            r12.<init>()
            ne.C r13 = new ne.C
            r13.<init>(r11, r12, r10)
            r11.b(r13)
            goto L123
        Lde:
            int r1 = r4.e()
            if (r1 != r10) goto Le6
            r1 = r0
            goto Le7
        Le6:
            r1 = r13
        Le7:
            java.lang.Object[] r13 = new java.lang.Object[r13]
            qe.a r3 = p016ae.m.f29068a
            int r4 = r3.f74294c
            if (r4 > r10) goto Lf4
            java.lang.String r10 = "Signing out"
            r3.a(r10, r13)
        Lf4:
            p016ae.m.a(r2)
            if (r1 == 0) goto L109
            com.google.android.gms.common.api.Status r10 = com.google.android.gms.common.api.Status.f52822e
            java.lang.String r13 = "Result must not be null"
            p283ne.C5538m.i(r10, r13)
            le.o r13 = new le.o
            r13.<init>(r11)
            r13.g(r10)
            goto L111
        L109:
            ae.i r13 = new ae.i
            r13.<init>(r11)
            r11.a(r13)
        L111:
            k8.V r10 = new k8.V
            r10.<init>(r12)
            Ve.l r11 = new Ve.l
            r11.<init>()
            ne.C r12 = new ne.C
            r12.<init>(r13, r11, r10)
            r13.b(r12)
        L123:
            return r0
    }
}
