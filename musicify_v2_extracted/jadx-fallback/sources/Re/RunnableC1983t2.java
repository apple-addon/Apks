package Re;

/* JADX INFO: renamed from: Re.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1983t2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f18125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.net.Uri f18126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f18127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f18128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Re.C1973r2 f18129e;

    public RunnableC1983t2(Re.C1973r2 r1, boolean r2, android.net.Uri r3, java.lang.String r4, java.lang.String r5) {
            r0 = this;
            r0.<init>()
            r0.f18125a = r2
            r0.f18126b = r3
            r0.f18127c = r4
            r0.f18128d = r5
            r0.f18129e = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r17 = this;
            r0 = r17
            android.net.Uri r1 = r0.f18126b
            java.lang.String r5 = r0.f18128d
            java.lang.String r2 = "gclid="
            java.lang.String r3 = "https://google.com/search?"
            Re.r2 r4 = r0.f18129e
            Re.I1 r6 = r4.f18088a
            Re.R0 r4 = r6.f18141a
            r6.g()
            Re.o4 r7 = r6.e()     // Catch: java.lang.RuntimeException -> L75
            boolean r8 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.RuntimeException -> L75
            java.lang.String r9 = "_cis"
            java.lang.String r10 = "Activity created with data 'referrer' without required params"
            java.lang.String r11 = "utm_medium"
            java.lang.String r12 = "utm_source"
            java.lang.String r13 = "utm_campaign"
            java.lang.String r15 = "gclid"
            if (r8 == 0) goto L2b
        L29:
            r3 = 0
            goto L8c
        L2b:
            boolean r8 = r5.contains(r15)     // Catch: java.lang.RuntimeException -> L75
            if (r8 != 0) goto L79
            java.lang.String r8 = "gbraid"
            boolean r8 = r5.contains(r8)     // Catch: java.lang.RuntimeException -> L75
            if (r8 != 0) goto L79
            boolean r8 = r5.contains(r13)     // Catch: java.lang.RuntimeException -> L75
            if (r8 != 0) goto L79
            boolean r8 = r5.contains(r12)     // Catch: java.lang.RuntimeException -> L75
            if (r8 != 0) goto L79
            boolean r8 = r5.contains(r11)     // Catch: java.lang.RuntimeException -> L75
            if (r8 != 0) goto L79
            java.lang.String r8 = "utm_id"
            boolean r8 = r5.contains(r8)     // Catch: java.lang.RuntimeException -> L75
            if (r8 != 0) goto L79
            java.lang.String r8 = "dclid"
            boolean r8 = r5.contains(r8)     // Catch: java.lang.RuntimeException -> L75
            if (r8 != 0) goto L79
            java.lang.String r8 = "srsltid"
            boolean r8 = r5.contains(r8)     // Catch: java.lang.RuntimeException -> L75
            if (r8 != 0) goto L79
            java.lang.String r8 = "sfmc_id"
            boolean r8 = r5.contains(r8)     // Catch: java.lang.RuntimeException -> L75
            if (r8 != 0) goto L79
            Re.m0 r3 = r7.j()     // Catch: java.lang.RuntimeException -> L75
            Re.o0 r3 = r3.f17997y     // Catch: java.lang.RuntimeException -> L75
            r3.b(r10)     // Catch: java.lang.RuntimeException -> L75
            goto L29
        L75:
            r0 = move-exception
            r2 = r6
            goto L16b
        L79:
            java.lang.String r3 = r3.concat(r5)     // Catch: java.lang.RuntimeException -> L75
            android.net.Uri r3 = android.net.Uri.parse(r3)     // Catch: java.lang.RuntimeException -> L75
            android.os.Bundle r3 = r7.s(r3)     // Catch: java.lang.RuntimeException -> L75
            if (r3 == 0) goto L8c
            java.lang.String r7 = "referrer"
            r3.putString(r9, r7)     // Catch: java.lang.RuntimeException -> L75
        L8c:
            java.lang.String r7 = r0.f18127c
            boolean r0 = r0.f18125a
            Re.t4 r8 = r6.f17419T
            java.lang.String r14 = "_cmp"
            if (r0 == 0) goto Ld4
            Re.o4 r0 = r6.e()     // Catch: java.lang.RuntimeException -> L75
            android.os.Bundle r0 = r0.s(r1)     // Catch: java.lang.RuntimeException -> L75
            if (r0 == 0) goto Ld4
            java.lang.String r1 = "intent"
            r0.putString(r9, r1)     // Catch: java.lang.RuntimeException -> L75
            boolean r1 = r0.containsKey(r15)     // Catch: java.lang.RuntimeException -> L75
            if (r1 != 0) goto Lcb
            if (r3 == 0) goto Lcb
            boolean r1 = r3.containsKey(r15)     // Catch: java.lang.RuntimeException -> L75
            if (r1 == 0) goto Lcb
            java.lang.String r1 = "_cer"
            java.lang.String r9 = r3.getString(r15)     // Catch: java.lang.RuntimeException -> L75
            r16 = r10
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.RuntimeException -> L75
            r10.<init>(r2)     // Catch: java.lang.RuntimeException -> L75
            r10.append(r9)     // Catch: java.lang.RuntimeException -> L75
            java.lang.String r2 = r10.toString()     // Catch: java.lang.RuntimeException -> L75
            r0.putString(r1, r2)     // Catch: java.lang.RuntimeException -> L75
            goto Lcd
        Lcb:
            r16 = r10
        Lcd:
            r6.K(r7, r14, r0)     // Catch: java.lang.RuntimeException -> L75
            r8.a(r7, r0)     // Catch: java.lang.RuntimeException -> L75
            goto Ld6
        Ld4:
            r16 = r10
        Ld6:
            boolean r0 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.RuntimeException -> L75
            if (r0 == 0) goto Lde
            goto L176
        Lde:
            Re.m0 r0 = r6.j()     // Catch: java.lang.RuntimeException -> L75
            Re.o0 r0 = r0.f17997y     // Catch: java.lang.RuntimeException -> L75
            java.lang.String r1 = "Activity created with referrer"
            r0.a(r5, r1)     // Catch: java.lang.RuntimeException -> L75
            Re.j r0 = r4.f17595g     // Catch: java.lang.RuntimeException -> L75
            Re.S<java.lang.Boolean> r1 = Re.I.f17305E0     // Catch: java.lang.RuntimeException -> L75
            r9 = 0
            boolean r0 = r0.r(r9, r1)     // Catch: java.lang.RuntimeException -> L75
            r10 = 1
            java.lang.String r1 = "_ldl"
            java.lang.String r2 = "auto"
            if (r0 == 0) goto L11c
            if (r3 == 0) goto L102
            r6.K(r7, r14, r3)     // Catch: java.lang.RuntimeException -> L75
            r8.a(r7, r3)     // Catch: java.lang.RuntimeException -> L75
            goto L10d
        L102:
            Re.m0 r0 = r6.j()     // Catch: java.lang.RuntimeException -> L75
            Re.o0 r0 = r0.f17997y     // Catch: java.lang.RuntimeException -> L75
            java.lang.String r3 = "Referrer does not contain valid parameters"
            r0.a(r5, r3)     // Catch: java.lang.RuntimeException -> L75
        L10d:
            se.a r0 = r4.f17572H     // Catch: java.lang.RuntimeException -> L75
            r0.getClass()     // Catch: java.lang.RuntimeException -> L75
            long r11 = java.lang.System.currentTimeMillis()     // Catch: java.lang.RuntimeException -> L75
            r8 = r1
            r7 = r2
            r6.B(r7, r8, r9, r10, r11)     // Catch: java.lang.RuntimeException -> L75
            return
        L11c:
            r8 = r1
            r3 = r2
            r2 = r6
            r6 = r10
            boolean r0 = r5.contains(r15)     // Catch: java.lang.RuntimeException -> L149
            if (r0 == 0) goto L15f
            boolean r0 = r5.contains(r13)     // Catch: java.lang.RuntimeException -> L149
            if (r0 != 0) goto L14b
            boolean r0 = r5.contains(r12)     // Catch: java.lang.RuntimeException -> L149
            if (r0 != 0) goto L14b
            boolean r0 = r5.contains(r11)     // Catch: java.lang.RuntimeException -> L149
            if (r0 != 0) goto L14b
            java.lang.String r0 = "utm_term"
            boolean r0 = r5.contains(r0)     // Catch: java.lang.RuntimeException -> L149
            if (r0 != 0) goto L14b
            java.lang.String r0 = "utm_content"
            boolean r0 = r5.contains(r0)     // Catch: java.lang.RuntimeException -> L149
            if (r0 == 0) goto L15f
            goto L14b
        L149:
            r0 = move-exception
            goto L16b
        L14b:
            boolean r0 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.RuntimeException -> L149
            if (r0 != 0) goto L176
            se.a r0 = r4.f17572H     // Catch: java.lang.RuntimeException -> L149
            r0.getClass()     // Catch: java.lang.RuntimeException -> L149
            r4 = r8
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.lang.RuntimeException -> L149
            r2.B(r3, r4, r5, r6, r7)     // Catch: java.lang.RuntimeException -> L149
            return
        L15f:
            Re.m0 r0 = r2.j()     // Catch: java.lang.RuntimeException -> L149
            Re.o0 r0 = r0.f17997y     // Catch: java.lang.RuntimeException -> L149
            r1 = r16
            r0.b(r1)     // Catch: java.lang.RuntimeException -> L149
            return
        L16b:
            Re.m0 r1 = r2.j()
            java.lang.String r2 = "Throwable caught in handleReferrerForOnActivityCreated"
            Re.o0 r1 = r1.f17991f
            r1.a(r0, r2)
        L176:
            return
    }
}
