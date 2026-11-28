package G5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements G5.i, Re.InterfaceC1988u2, Re.n4, Dh.e, jk.InterfaceC5167f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f5051a;

    public /* synthetic */ m(java.lang.Object r1) {
            r0 = this;
            r0.f5051a = r1
            r0.<init>()
            return
    }

    @Override // Re.InterfaceC1988u2
    public void a(int r17, java.io.IOException r18, byte[] r19) {
            r16 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            java.lang.String r3 = "gad_source"
            java.lang.String r4 = "gbraid"
            java.lang.String r5 = "gclid"
            java.lang.String r6 = ""
            r7 = r16
            java.lang.Object r7 = r7.f5051a
            Re.R0 r7 = (Re.R0) r7
            r8 = 200(0xc8, float:2.8E-43)
            if (r0 == r8) goto L20
            r8 = 204(0xcc, float:2.86E-43)
            if (r0 == r8) goto L20
            r8 = 304(0x130, float:4.26E-43)
            if (r0 != r8) goto Lfa
        L20:
            if (r1 != 0) goto Lfa
            Re.x0 r0 = r7.f17597h
            Re.o4 r1 = r7.f17602x
            Re.R0.g(r0)
            Re.w0 r0 = r0.f18191W
            r8 = 1
            r0.a(r8)
            Re.m0 r8 = r7.f17600j
            if (r2 == 0) goto L36
            int r0 = r2.length
            if (r0 != 0) goto L39
        L36:
            r1 = r8
            goto Lef
        L39:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r2)
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L5a
            r2.<init>(r0)     // Catch: org.json.JSONException -> L5a
            java.lang.String r0 = "deeplink"
            java.lang.String r0 = r2.optString(r0, r6)     // Catch: org.json.JSONException -> L5a
            boolean r9 = android.text.TextUtils.isEmpty(r0)     // Catch: org.json.JSONException -> L5a
            if (r9 == 0) goto L5e
            Re.R0.h(r8)     // Catch: org.json.JSONException -> L5a
            Re.o0 r0 = r8.f17997y     // Catch: org.json.JSONException -> L5a
            java.lang.String r1 = "Deferred Deep Link is empty."
            r0.b(r1)     // Catch: org.json.JSONException -> L5a
            return
        L5a:
            r0 = move-exception
            r1 = r8
            goto Le4
        L5e:
            java.lang.String r9 = r2.optString(r5, r6)     // Catch: org.json.JSONException -> L5a
            java.lang.String r10 = r2.optString(r4, r6)     // Catch: org.json.JSONException -> L5a
            java.lang.String r6 = r2.optString(r3, r6)     // Catch: org.json.JSONException -> L5a
            java.lang.String r11 = "timestamp"
            r12 = 0
            double r11 = r2.optDouble(r11, r12)     // Catch: org.json.JSONException -> L5a
            android.os.Bundle r2 = new android.os.Bundle     // Catch: org.json.JSONException -> L5a
            r2.<init>()     // Catch: org.json.JSONException -> L5a
            Re.R0.g(r1)     // Catch: org.json.JSONException -> L5a
            boolean r13 = android.text.TextUtils.isEmpty(r0)     // Catch: org.json.JSONException -> L5a
            if (r13 != 0) goto Ld4
            Re.R0 r13 = r1.f18141a     // Catch: org.json.JSONException -> Ld0
            android.content.Context r13 = r13.f17583a     // Catch: org.json.JSONException -> Ld0
            android.content.pm.PackageManager r13 = r13.getPackageManager()     // Catch: org.json.JSONException -> Ld0
            android.content.Intent r14 = new android.content.Intent     // Catch: org.json.JSONException -> Ld0
            java.lang.String r15 = "android.intent.action.VIEW"
            r16 = r8
            android.net.Uri r8 = android.net.Uri.parse(r0)     // Catch: org.json.JSONException -> Lac
            r14.<init>(r15, r8)     // Catch: org.json.JSONException -> Lac
            r8 = 0
            java.util.List r8 = r13.queryIntentActivities(r14, r8)     // Catch: org.json.JSONException -> Lac
            if (r8 == 0) goto Ld6
            boolean r8 = r8.isEmpty()     // Catch: org.json.JSONException -> Lac
            if (r8 != 0) goto Ld6
            boolean r8 = android.text.TextUtils.isEmpty(r10)     // Catch: org.json.JSONException -> Lac
            if (r8 != 0) goto Lb0
            r2.putString(r4, r10)     // Catch: org.json.JSONException -> Lac
            goto Lb0
        Lac:
            r0 = move-exception
        Lad:
            r1 = r16
            goto Le4
        Lb0:
            boolean r4 = android.text.TextUtils.isEmpty(r6)     // Catch: org.json.JSONException -> Lac
            if (r4 != 0) goto Lb9
            r2.putString(r3, r6)     // Catch: org.json.JSONException -> Lac
        Lb9:
            r2.putString(r5, r9)     // Catch: org.json.JSONException -> Lac
            java.lang.String r3 = "_cis"
            java.lang.String r4 = "ddp"
            r2.putString(r3, r4)     // Catch: org.json.JSONException -> Lac
            Re.I1 r3 = r7.f17574M     // Catch: org.json.JSONException -> Lac
            java.lang.String r4 = "auto"
            java.lang.String r5 = "_cmp"
            r3.K(r4, r5, r2)     // Catch: org.json.JSONException -> Lac
            r1.L(r0, r11)     // Catch: org.json.JSONException -> Lac
            return
        Ld0:
            r0 = move-exception
            r16 = r8
            goto Lad
        Ld4:
            r16 = r8
        Ld6:
            Re.R0.h(r16)     // Catch: org.json.JSONException -> Lac
            r1 = r16
            Re.o0 r2 = r1.f17994j     // Catch: org.json.JSONException -> Le3
            java.lang.String r3 = "Deferred Deep Link validation failed. gclid, gbraid, deep link"
            r2.d(r3, r9, r10, r0)     // Catch: org.json.JSONException -> Le3
            return
        Le3:
            r0 = move-exception
        Le4:
            Re.R0.h(r1)
            java.lang.String r2 = "Failed to parse the Deferred Deep Link response. exception"
            Re.o0 r1 = r1.f17991f
            r1.a(r0, r2)
            return
        Lef:
            Re.R0.h(r1)
            java.lang.String r0 = "Deferred Deep Link response empty."
            Re.o0 r1 = r1.f17997y
            r1.b(r0)
            return
        Lfa:
            Re.m0 r2 = r7.f17600j
            Re.R0.h(r2)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            Re.o0 r2 = r2.f17994j
            java.lang.String r3 = "Network Request for Deferred Deep Link failed. response, exception"
            r2.c(r3, r0, r1)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r4) {
            r3 = this;
            org.json.JSONObject r4 = (org.json.JSONObject) r4
            java.lang.String r0 = "bagInfo"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Object r3 = r3.f5051a
            com.apple.android.music.player.m0 r3 = (com.apple.android.music.player.C3946m0) r3
            Uj.d r0 = r3.f47006x
            com.apple.android.music.player.s0 r1 = new com.apple.android.music.player.s0
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    @Override // jk.InterfaceC5167f
    public void onFailure(jk.InterfaceC5166e r2, java.io.IOException r3) {
            r1 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r2, r0)
            int r2 = p495y9.k.f85114c
            r3.getMessage()
            java.lang.Object r1 = r1.f5051a
            Nj.l r1 = (Nj.C1709l) r1
            r2 = 0
            r1.resumeWith(r2)
            return
    }

    @Override // jk.InterfaceC5167f
    public void onResponse(jk.InterfaceC5166e r2, jk.D r3) {
            r1 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r2 = r3.c()
            java.lang.Object r1 = r1.f5051a
            Nj.l r1 = (Nj.C1709l) r1
            if (r2 == 0) goto L13
            r1.resumeWith(r3)
            return
        L13:
            jk.F r2 = r3.f61299g
            if (r2 == 0) goto L1c
            java.lang.String r2 = r2.i()
            goto L1d
        L1c:
            r2 = 0
        L1d:
            int r0 = p495y9.k.f85114c
            C9.b r0 = new C9.b
            if (r2 != 0) goto L25
            java.lang.String r2 = r3.f61295c
        L25:
            int r3 = r3.f61296d
            r0.<init>(r3, r2)
            ai.q$a r2 = p020ai.r.a(r0)
            r1.resumeWith(r2)
            return
    }

    @Override // Re.n4
    public void p(java.lang.String r9, java.lang.String r10, android.os.Bundle r11) {
            r8 = this;
            boolean r9 = android.text.TextUtils.isEmpty(r9)
            java.lang.Object r8 = r8.f5051a
            r0 = r8
            Re.I1 r0 = (Re.I1) r0
            if (r9 == 0) goto L21
            Re.R0 r8 = r0.f18141a
            se.a r8 = r8.f17572H
            r8.getClass()
            long r6 = java.lang.System.currentTimeMillis()
            r4 = 1
            r5 = 1
            java.lang.String r1 = "auto"
            java.lang.String r2 = "_err"
            r3 = r11
            r0.A(r1, r2, r3, r4, r5, r6)
            return
        L21:
            Re.R0 r8 = r0.f18141a
            r8.getClass()
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Unexpected call on client side"
            r8.<init>(r9)
            throw r8
    }
}
