package p016ae;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends p283ne.AbstractC5532g {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.GoogleSignInOptions f29065f0;

    public g(android.content.Context r16, android.os.Looper r17, p283ne.C5529d r18, com.google.android.gms.auth.api.signin.GoogleSignInOptions r19, p245le.C5419y r20, p245le.C5419y r21) {
            r15 = this;
            r0 = r19
            r4 = 91
            r1 = r15
            r2 = r16
            r3 = r17
            r5 = r18
            r6 = r20
            r7 = r21
            r1.<init>(r2, r3, r4, r5, r6, r7)
            if (r0 == 0) goto L55
            com.google.android.gms.auth.api.signin.GoogleSignInOptions$a r1 = new com.google.android.gms.auth.api.signin.GoogleSignInOptions$a
            r1.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            r1.f52721a = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r1.f52728h = r2
            java.util.HashSet r2 = new java.util.HashSet
            java.util.ArrayList r3 = r0.f52712b
            r2.<init>(r3)
            r1.f52721a = r2
            boolean r2 = r0.f52715e
            r1.f52722b = r2
            boolean r2 = r0.f52716f
            r1.f52723c = r2
            boolean r2 = r0.f52714d
            r1.f52724d = r2
            java.lang.String r2 = r0.f52717g
            r1.f52725e = r2
            android.accounts.Account r2 = r0.f52713c
            r1.f52726f = r2
            java.lang.String r2 = r0.f52718h
            r1.f52727g = r2
            java.util.ArrayList r2 = r0.f52719j
            java.util.HashMap r2 = com.google.android.gms.auth.api.signin.GoogleSignInOptions.b0(r2)
            r1.f52728h = r2
            java.lang.String r0 = r0.f52720k
            r1.f52729i = r0
            goto L68
        L55:
            com.google.android.gms.auth.api.signin.GoogleSignInOptions$a r1 = new com.google.android.gms.auth.api.signin.GoogleSignInOptions$a
            r1.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.f52721a = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f52728h = r0
        L68:
            java.lang.String r0 = Ee.o.a()
            r1.f52729i = r0
            r5 = r18
            java.util.Set r0 = r5.f65969c
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L98
            java.util.Iterator r0 = r0.iterator()
        L7c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L98
            java.lang.Object r2 = r0.next()
            com.google.android.gms.common.api.Scope r2 = (com.google.android.gms.common.api.Scope) r2
            r3 = 0
            com.google.android.gms.common.api.Scope[] r3 = new com.google.android.gms.common.api.Scope[r3]
            java.util.HashSet r4 = r1.f52721a
            r4.add(r2)
            java.util.List r2 = java.util.Arrays.asList(r3)
            r4.addAll(r2)
            goto L7c
        L98:
            com.google.android.gms.common.api.Scope r0 = com.google.android.gms.auth.api.signin.GoogleSignInOptions.f52707H
            java.util.HashSet r2 = r1.f52721a
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto Lad
            com.google.android.gms.common.api.Scope r0 = com.google.android.gms.auth.api.signin.GoogleSignInOptions.f52710y
            boolean r3 = r2.contains(r0)
            if (r3 == 0) goto Lad
            r2.remove(r0)
        Lad:
            boolean r0 = r1.f52724d
            if (r0 == 0) goto Lc2
            android.accounts.Account r0 = r1.f52726f
            if (r0 == 0) goto Lbb
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Lc2
        Lbb:
            java.util.HashSet r0 = r1.f52721a
            com.google.android.gms.common.api.Scope r3 = com.google.android.gms.auth.api.signin.GoogleSignInOptions.f52709x
            r0.add(r3)
        Lc2:
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r4 = new com.google.android.gms.auth.api.signin.GoogleSignInOptions
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r2)
            java.lang.String r14 = r1.f52729i
            android.accounts.Account r7 = r1.f52726f
            boolean r8 = r1.f52724d
            boolean r9 = r1.f52722b
            boolean r10 = r1.f52723c
            java.lang.String r11 = r1.f52725e
            java.lang.String r12 = r1.f52727g
            java.util.HashMap r13 = r1.f52728h
            r5 = 3
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r15.f29065f0 = r4
            return
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String A() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.auth.api.signin.internal.ISignInService"
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String B() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.auth.api.signin.service.START"
            return r0
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
            r0 = this;
            r0 = 12451000(0xbdfcb8, float:1.7447567E-38)
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final android.os.IInterface s(android.os.IBinder r3) {
            r2 = this;
            if (r3 != 0) goto L4
            r2 = 0
            return r2
        L4:
            java.lang.String r2 = "com.google.android.gms.auth.api.signin.internal.ISignInService"
            android.os.IInterface r0 = r3.queryLocalInterface(r2)
            boolean r1 = r0 instanceof p016ae.r
            if (r1 == 0) goto L11
            ae.r r0 = (p016ae.r) r0
            return r0
        L11:
            ae.r r0 = new ae.r
            r0.<init>(r3, r2)
            return r0
    }
}
