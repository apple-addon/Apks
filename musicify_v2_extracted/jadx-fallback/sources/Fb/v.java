package Fb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Fb.v f4339a = null;

    static {
            Fb.v r0 = new Fb.v
            r0.<init>()
            Fb.v.f4339a = r0
            return
    }

    public v() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.String p(java.util.Map r1) {
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            java.lang.String r1 = r0.toJson(r1)
            java.lang.String r0 = "toJson(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.Object a(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, p150gi.c r12) throws java.lang.Exception {
            r7 = this;
            boolean r0 = r12 instanceof Fb.a
            if (r0 == 0) goto L13
            r0 = r12
            Fb.a r0 = (Fb.a) r0
            int r1 = r0.f4213g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4213g = r1
            goto L18
        L13:
            Fb.a r0 = new Fb.a
            r0.<init>(r7, r12)
        L18:
            java.lang.Object r12 = r0.f4211e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f4213g
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4e
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r7 = r0.f4207a
            com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse$Companion r7 = (com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse.Companion) r7
            p020ai.r.b(r12)
            goto Lba
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse$Companion r7 = r0.f4210d
            java.lang.Object r8 = r0.f4209c
            java.util.Map r8 = (java.util.Map) r8
            java.lang.String r9 = r0.f4208b
            java.lang.Object r10 = r0.f4207a
            Fb.v r10 = (Fb.v) r10
            p020ai.r.b(r12)
            r6 = r10
            r10 = r7
            r7 = r6
            r6 = r9
            r9 = r8
            r8 = r6
            goto L88
        L4e:
            p020ai.r.b(r12)
            kotlin.Pair r12 = new kotlin.Pair
            java.lang.String r2 = "invitationCode"
            r12.<init>(r2, r9)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r2 = "appleIdForPurchases"
            r9.<init>(r2, r10)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r2 = "passwordToken"
            r10.<init>(r2, r11)
            kotlin.Pair[] r9 = new kotlin.Pair[]{r12, r9, r10}
            java.util.Map r9 = p042bi.H.s(r9)
            com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse$Companion r10 = com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse.Companion
            tb.c$a r11 = new tb.c$a
            r11.<init>()
            r0.f4207a = r7
            r0.f4208b = r8
            r0.f4209c = r9
            r0.f4210d = r10
            r0.f4213g = r5
            java.lang.String r12 = "acceptInvitation"
            java.lang.Object r12 = p438vb.e.a(r11, r12, r3, r0)
            if (r12 != r1) goto L88
            goto Lb8
        L88:
            tb.c$a r12 = (tb.c.a) r12
            com.apple.android.music.storeapi.modelprivate.Request$Method r11 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r12.e(r11)
            p438vb.e.d(r12, r8)
            java.lang.String r8 = "Content-Type"
            java.lang.String r11 = "application/json"
            r12.c(r8, r11)
            r7.getClass()
            java.lang.String r7 = p(r9)
            java.nio.charset.Charset r8 = Gj.C1150b.f5517b
            java.lang.String r9 = "getBytes(...)"
            tb.b r7 = G4.C1135c.d(r7, r8, r9, r12)
            r0.f4207a = r10
            r0.f4208b = r3
            r0.f4209c = r3
            r0.f4210d = r3
            r0.f4213g = r4
            java.lang.Object r12 = p400tb.c.a(r7, r0)
            if (r12 != r1) goto Lb9
        Lb8:
            return r1
        Lb9:
            r7 = r10
        Lba:
            tb.f r12 = (p400tb.f) r12
            H1.n.i(r12)
            com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse r7 = r7.toAcceptFamilyInvitationResponse(r12)
            return r7
    }

    public final java.lang.Object b(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.Boolean r14, p150gi.c r15) throws java.lang.Exception {
            r7 = this;
            boolean r0 = r15 instanceof Fb.b
            if (r0 == 0) goto L13
            r0 = r15
            Fb.b r0 = (Fb.b) r0
            int r1 = r0.f4220g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4220g = r1
            goto L18
        L13:
            Fb.b r0 = new Fb.b
            r0.<init>(r7, r15)
        L18:
            java.lang.Object r15 = r0.f4218e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f4220g
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4c
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r7 = r0.f4214a
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse$Companion r7 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse.Companion) r7
            p020ai.r.b(r15)
            goto Lc8
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse$Companion r7 = r0.f4217d
            java.util.LinkedHashMap r8 = r0.f4216c
            java.lang.String r9 = r0.f4215b
            java.lang.Object r10 = r0.f4214a
            Fb.v r10 = (Fb.v) r10
            p020ai.r.b(r15)
            r6 = r9
            r9 = r7
            r7 = r10
            r10 = r15
            r15 = r8
            r8 = r6
            goto L96
        L4c:
            p020ai.r.b(r15)
            java.util.LinkedHashMap r15 = new java.util.LinkedHashMap
            r15.<init>()
            java.lang.String r2 = "appleId"
            r15.put(r2, r9)
            java.lang.String r9 = "password"
            r15.put(r9, r10)
            java.lang.String r9 = "appleIdForPurchases"
            r15.put(r9, r11)
            java.lang.String r9 = "appleIdForPurchasesPassword"
            r15.put(r9, r12)
            java.lang.String r9 = "verificationToken"
            r15.put(r9, r13)
            if (r14 == 0) goto L7c
            boolean r9 = r14.booleanValue()
            java.lang.String r9 = java.lang.String.valueOf(r9)
            java.lang.String r10 = "hasAskToBuyEnabled"
            r15.put(r10, r9)
        L7c:
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse$Companion r9 = com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse.Companion
            tb.c$a r10 = new tb.c$a
            r10.<init>()
            r0.f4214a = r7
            r0.f4215b = r8
            r0.f4216c = r15
            r0.f4217d = r9
            r0.f4220g = r5
            java.lang.String r11 = "addFamilyMember"
            java.lang.Object r10 = p438vb.e.a(r10, r11, r3, r0)
            if (r10 != r1) goto L96
            goto Lc6
        L96:
            tb.c$a r10 = (tb.c.a) r10
            com.apple.android.music.storeapi.modelprivate.Request$Method r11 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r10.e(r11)
            p438vb.e.d(r10, r8)
            java.lang.String r8 = "Content-Type"
            java.lang.String r11 = "application/json"
            r10.c(r8, r11)
            r7.getClass()
            java.lang.String r7 = p(r15)
            java.nio.charset.Charset r8 = Gj.C1150b.f5517b
            java.lang.String r11 = "getBytes(...)"
            tb.b r7 = G4.C1135c.d(r7, r8, r11, r10)
            r0.f4214a = r9
            r0.f4215b = r3
            r0.f4216c = r3
            r0.f4217d = r3
            r0.f4220g = r4
            java.lang.Object r15 = p400tb.c.a(r7, r0)
            if (r15 != r1) goto Lc7
        Lc6:
            return r1
        Lc7:
            r7 = r9
        Lc8:
            tb.f r15 = (p400tb.f) r15
            H1.n.i(r15)
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r7 = r7.toFamilyMemberDetailsResponse(r15)
            return r7
    }

    public final java.lang.Object c(java.lang.String r9, java.lang.String r10, p150gi.c r11) throws java.lang.Exception {
            r8 = this;
            boolean r0 = r11 instanceof Fb.c
            if (r0 == 0) goto L13
            r0 = r11
            Fb.c r0 = (Fb.c) r0
            int r1 = r0.f4227g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4227g = r1
            goto L18
        L13:
            Fb.c r0 = new Fb.c
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.f4225e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f4227g
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4f
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r8 = r0.f4221a
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse$Companion r8 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse.Companion) r8
            p020ai.r.b(r11)
            goto Lae
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse$Companion r8 = r0.f4224d
            java.util.Map r9 = r0.f4223c
            java.util.Map r9 = (java.util.Map) r9
            java.lang.String r10 = r0.f4222b
            java.lang.Object r2 = r0.f4221a
            Fb.v r2 = (Fb.v) r2
            p020ai.r.b(r11)
            r7 = r11
            r11 = r8
            r8 = r2
            r2 = r7
            r7 = r10
            r10 = r9
            r9 = r7
            goto L7a
        L4f:
            p020ai.r.b(r11)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r2 = "email"
            r11.<init>(r2, r10)
            java.util.Map r10 = p042bi.G.o(r11)
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse$Companion r11 = com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            r0.f4221a = r8
            r0.f4222b = r9
            r6 = r10
            java.util.Map r6 = (java.util.Map) r6
            r0.f4223c = r6
            r0.f4224d = r11
            r0.f4227g = r5
            java.lang.String r5 = "cancelInvitation"
            java.lang.Object r2 = p438vb.e.a(r2, r5, r3, r0)
            if (r2 != r1) goto L7a
            goto Laa
        L7a:
            tb.c$a r2 = (tb.c.a) r2
            com.apple.android.music.storeapi.modelprivate.Request$Method r5 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r5)
            p438vb.e.d(r2, r9)
            java.lang.String r9 = "Content-Type"
            java.lang.String r5 = "application/json"
            r2.c(r9, r5)
            r8.getClass()
            java.lang.String r8 = p(r10)
            java.nio.charset.Charset r9 = Gj.C1150b.f5517b
            java.lang.String r10 = "getBytes(...)"
            tb.b r8 = G4.C1135c.d(r8, r9, r10, r2)
            r0.f4221a = r11
            r0.f4222b = r3
            r0.f4223c = r3
            r0.f4224d = r3
            r0.f4227g = r4
            java.lang.Object r8 = p400tb.c.a(r8, r0)
            if (r8 != r1) goto Lab
        Laa:
            return r1
        Lab:
            r7 = r11
            r11 = r8
            r8 = r7
        Lae:
            tb.f r11 = (p400tb.f) r11
            H1.n.i(r11)
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r8 = r8.toFamilyMemberDetailsResponse(r11)
            return r8
    }

    public final java.lang.Object d(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, p150gi.c r12) throws java.lang.Exception {
            r6 = this;
            boolean r0 = r12 instanceof Fb.d
            if (r0 == 0) goto L13
            r0 = r12
            Fb.d r0 = (Fb.d) r0
            int r1 = r0.f4233f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4233f = r1
            goto L18
        L13:
            Fb.d r0 = new Fb.d
            r0.<init>(r6, r12)
        L18:
            java.lang.Object r6 = r0.f4231d
            fi.a r12 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f4233f
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L46
            if (r1 == r3) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r7 = r0.f4228a
            com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse$Companion r7 = (com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse.Companion) r7
            p020ai.r.b(r6)
            goto Ld6
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse$Companion r7 = r0.f4230c
            java.lang.StringBuilder r8 = r0.f4229b
            java.lang.Object r9 = r0.f4228a
            java.lang.String r9 = (java.lang.String) r9
            p020ai.r.b(r6)
            r5 = r9
            r9 = r7
            r7 = r5
            goto La3
        L46:
            p020ai.r.b(r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r1 = "UTF-8"
            if (r8 == 0) goto L5e
            java.lang.String r4 = "appleId="
            r6.append(r4)
            java.lang.String r4 = java.net.URLEncoder.encode(r8, r1)
            r6.append(r4)
        L5e:
            if (r9 == 0) goto L6c
            java.lang.String r4 = "&firstName="
            r6.append(r4)
            java.lang.String r9 = java.net.URLEncoder.encode(r9, r1)
            r6.append(r9)
        L6c:
            if (r10 == 0) goto L7a
            java.lang.String r9 = "&lastName="
            r6.append(r9)
            java.lang.String r9 = java.net.URLEncoder.encode(r10, r1)
            r6.append(r9)
        L7a:
            if (r11 == 0) goto L88
            java.lang.String r9 = "&password="
            r6.append(r9)
            java.lang.String r9 = java.net.URLEncoder.encode(r11, r1)
            r6.append(r9)
        L88:
            com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse$Companion r9 = com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse.Companion
            tb.c$a r10 = new tb.c$a
            r10.<init>()
            r0.f4228a = r7
            r0.f4229b = r6
            r0.f4230c = r9
            r0.f4233f = r3
            java.lang.String r11 = "checkAppleIdAvailability"
            java.lang.Object r8 = p438vb.e.a(r10, r11, r8, r0)
            if (r8 != r12) goto La0
            goto Ld4
        La0:
            r5 = r8
            r8 = r6
            r6 = r5
        La3:
            tb.c$a r6 = (tb.c.a) r6
            com.apple.android.music.storeapi.modelprivate.Request$Method r10 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r6.e(r10)
            p438vb.e.d(r6, r7)
            java.lang.String r7 = "Content-Type"
            java.lang.String r10 = "application/x-www-form-urlencoded"
            r6.c(r7, r10)
            java.lang.String r7 = r8.toString()
            java.lang.String r8 = "toString(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            java.nio.charset.Charset r8 = Gj.C1150b.f5517b
            java.lang.String r10 = "getBytes(...)"
            tb.b r6 = G4.C1135c.d(r7, r8, r10, r6)
            r0.f4228a = r9
            r7 = 0
            r0.f4229b = r7
            r0.f4230c = r7
            r0.f4233f = r2
            java.lang.Object r6 = p400tb.c.a(r6, r0)
            if (r6 != r12) goto Ld5
        Ld4:
            return r12
        Ld5:
            r7 = r9
        Ld6:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse r6 = r7.toAppleIdAvailabilityResponse(r6)
            return r6
    }

    public final java.lang.Object e(java.lang.String r7, p150gi.c r8) throws java.lang.Exception {
            r6 = this;
            boolean r0 = r8 instanceof Fb.e
            if (r0 == 0) goto L13
            r0 = r8
            Fb.e r0 = (Fb.e) r0
            int r1 = r0.f4238e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4238e = r1
            goto L18
        L13:
            Fb.e r0 = new Fb.e
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r6 = r0.f4236c
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f4238e
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L44
            if (r1 == r4) goto L37
            if (r1 != r3) goto L2f
            java.lang.Object r7 = r0.f4234a
            com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse$Companion r7 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse.Companion) r7
            p020ai.r.b(r6)
            goto L7c
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse$Companion r7 = r0.f4235b
            java.lang.Object r1 = r0.f4234a
            java.lang.String r1 = (java.lang.String) r1
            p020ai.r.b(r6)
            r5 = r1
            r1 = r7
            r7 = r5
            goto L60
        L44:
            p020ai.r.b(r6)
            com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse$Companion r6 = com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse.Companion
            tb.c$a r1 = new tb.c$a
            r1.<init>()
            r0.f4234a = r7
            r0.f4235b = r6
            r0.f4238e = r4
            java.lang.String r4 = "checkEligibility"
            java.lang.Object r1 = p438vb.e.a(r1, r4, r2, r0)
            if (r1 != r8) goto L5d
            goto L7a
        L5d:
            r5 = r1
            r1 = r6
            r6 = r5
        L60:
            tb.c$a r6 = (tb.c.a) r6
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r6.e(r4)
            p438vb.e.d(r6, r7)
            tb.b r6 = r6.a()
            r0.f4234a = r1
            r0.f4235b = r2
            r0.f4238e = r3
            java.lang.Object r6 = p400tb.c.a(r6, r0)
            if (r6 != r8) goto L7b
        L7a:
            return r8
        L7b:
            r7 = r1
        L7c:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse r6 = r7.toFamilyEligibilityResponse(r6)
            return r6
    }

    public final java.lang.Object f(java.lang.String r7, java.lang.String r8, p150gi.c r9) throws java.lang.Exception {
            r6 = this;
            boolean r0 = r9 instanceof Fb.f
            if (r0 == 0) goto L13
            r0 = r9
            Fb.f r0 = (Fb.f) r0
            int r1 = r0.f4244f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4244f = r1
            goto L18
        L13:
            Fb.f r0 = new Fb.f
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r6 = r0.f4242d
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f4244f
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L47
            if (r1 == r4) goto L37
            if (r1 != r3) goto L2f
            java.lang.Object r7 = r0.f4239a
            com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse$Companion r7 = (com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse.Companion) r7
            p020ai.r.b(r6)
            goto L89
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse$Companion r7 = r0.f4241c
            java.lang.String r8 = r0.f4240b
            java.lang.Object r1 = r0.f4239a
            java.lang.String r1 = (java.lang.String) r1
            p020ai.r.b(r6)
            r5 = r8
            r8 = r7
            r7 = r1
        L45:
            r1 = r5
            goto L66
        L47:
            p020ai.r.b(r6)
            com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse$Companion r6 = com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse.Companion
            tb.c$a r1 = new tb.c$a
            r1.<init>()
            r0.f4239a = r7
            r0.f4240b = r8
            r0.f4241c = r6
            r0.f4244f = r4
            java.lang.String r4 = "checkiCloudMember"
            java.lang.Object r1 = p438vb.e.a(r1, r4, r2, r0)
            if (r1 != r9) goto L62
            goto L87
        L62:
            r5 = r8
            r8 = r6
            r6 = r1
            goto L45
        L66:
            tb.c$a r6 = (tb.c.a) r6
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r6.e(r4)
            p438vb.e.d(r6, r7)
            java.lang.String r7 = "email-address"
            r6.g(r7, r1)
            tb.b r6 = r6.a()
            r0.f4239a = r8
            r0.f4240b = r2
            r0.f4241c = r2
            r0.f4244f = r3
            java.lang.Object r6 = p400tb.c.a(r6, r0)
            if (r6 != r9) goto L88
        L87:
            return r9
        L88:
            r7 = r8
        L89:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse r6 = r7.toCheckICloudMemberResponse(r6)
            return r6
    }

    public final java.lang.Object g(java.lang.String r7, java.lang.String r8, p150gi.c r9) throws java.lang.Exception {
            r6 = this;
            boolean r0 = r9 instanceof Fb.g
            if (r0 == 0) goto L13
            r0 = r9
            Fb.g r0 = (Fb.g) r0
            int r1 = r0.f4250f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4250f = r1
            goto L18
        L13:
            Fb.g r0 = new Fb.g
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r6 = r0.f4248d
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f4250f
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L47
            if (r1 == r4) goto L37
            if (r1 != r3) goto L2f
            java.lang.Object r7 = r0.f4245a
            com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse$Companion r7 = (com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse.Companion) r7
            p020ai.r.b(r6)
            goto L8f
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse$Companion r7 = r0.f4247c
            java.lang.String r8 = r0.f4246b
            java.lang.Object r1 = r0.f4245a
            java.lang.String r1 = (java.lang.String) r1
            p020ai.r.b(r6)
            r5 = r8
            r8 = r7
            r7 = r1
        L45:
            r1 = r5
            goto L66
        L47:
            p020ai.r.b(r6)
            com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse$Companion r6 = com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse.Companion
            tb.c$a r1 = new tb.c$a
            r1.<init>()
            r0.f4245a = r7
            r0.f4246b = r8
            r0.f4247c = r6
            r0.f4250f = r4
            java.lang.String r4 = "createChildAccount"
            java.lang.Object r1 = p438vb.e.a(r1, r4, r2, r0)
            if (r1 != r9) goto L62
            goto L8d
        L62:
            r5 = r8
            r8 = r6
            r6 = r1
            goto L45
        L66:
            tb.c$a r6 = (tb.c.a) r6
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r6.e(r4)
            p438vb.e.d(r6, r7)
            java.lang.String r7 = "Content-Type"
            java.lang.String r4 = "application/json"
            r6.c(r7, r4)
            java.nio.charset.Charset r7 = Gj.C1150b.f5517b
            java.lang.String r4 = "getBytes(...)"
            tb.b r6 = G4.C1135c.d(r1, r7, r4, r6)
            r0.f4245a = r8
            r0.f4246b = r2
            r0.f4247c = r2
            r0.f4250f = r3
            java.lang.Object r6 = p400tb.c.a(r6, r0)
            if (r6 != r9) goto L8e
        L8d:
            return r9
        L8e:
            r7 = r8
        L8f:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse r6 = r7.toCreateChildAccountResponse(r6)
            return r6
    }

    public final java.lang.Object h(java.lang.String r7, p150gi.c r8) throws java.lang.Exception {
            r6 = this;
            boolean r0 = r8 instanceof Fb.h
            if (r0 == 0) goto L13
            r0 = r8
            Fb.h r0 = (Fb.h) r0
            int r1 = r0.f4255e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4255e = r1
            goto L18
        L13:
            Fb.h r0 = new Fb.h
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r6 = r0.f4253c
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f4255e
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L44
            if (r1 == r4) goto L37
            if (r1 != r3) goto L2f
            java.lang.Object r7 = r0.f4251a
            com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse$Companion r7 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse.Companion) r7
            p020ai.r.b(r6)
            goto L7c
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse$Companion r7 = r0.f4252b
            java.lang.Object r1 = r0.f4251a
            java.lang.String r1 = (java.lang.String) r1
            p020ai.r.b(r6)
            r5 = r1
            r1 = r7
            r7 = r5
            goto L60
        L44:
            p020ai.r.b(r6)
            com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse$Companion r6 = com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse.Companion
            tb.c$a r1 = new tb.c$a
            r1.<init>()
            r0.f4251a = r7
            r0.f4252b = r6
            r0.f4255e = r4
            java.lang.String r4 = "createFamilyIfEligible"
            java.lang.Object r1 = p438vb.e.a(r1, r4, r2, r0)
            if (r1 != r8) goto L5d
            goto L7a
        L5d:
            r5 = r1
            r1 = r6
            r6 = r5
        L60:
            tb.c$a r6 = (tb.c.a) r6
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r6.e(r4)
            p438vb.e.d(r6, r7)
            tb.b r6 = r6.a()
            r0.f4251a = r1
            r0.f4252b = r2
            r0.f4255e = r3
            java.lang.Object r6 = p400tb.c.a(r6, r0)
            if (r6 != r8) goto L7b
        L7a:
            return r8
        L7b:
            r7 = r1
        L7c:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse r6 = r7.toFamilyResponse(r6)
            return r6
    }

    public final java.lang.Object i(java.lang.String r9, java.lang.String r10, p150gi.c r11) throws java.lang.Exception {
            r8 = this;
            boolean r0 = r11 instanceof Fb.i
            if (r0 == 0) goto L13
            r0 = r11
            Fb.i r0 = (Fb.i) r0
            int r1 = r0.f4262g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4262g = r1
            goto L18
        L13:
            Fb.i r0 = new Fb.i
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.f4260e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f4262g
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4f
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r8 = r0.f4256a
            com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse$Companion r8 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse.Companion) r8
            p020ai.r.b(r11)
            goto Lae
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse$Companion r8 = r0.f4259d
            java.util.Map r9 = r0.f4258c
            java.util.Map r9 = (java.util.Map) r9
            java.lang.String r10 = r0.f4257b
            java.lang.Object r2 = r0.f4256a
            Fb.v r2 = (Fb.v) r2
            p020ai.r.b(r11)
            r7 = r11
            r11 = r8
            r8 = r2
            r2 = r7
            r7 = r10
            r10 = r9
            r9 = r7
            goto L7a
        L4f:
            p020ai.r.b(r11)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r2 = "invitationCode"
            r11.<init>(r2, r10)
            java.util.Map r10 = p042bi.G.o(r11)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse$Companion r11 = com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            r0.f4256a = r8
            r0.f4257b = r9
            r6 = r10
            java.util.Map r6 = (java.util.Map) r6
            r0.f4258c = r6
            r0.f4259d = r11
            r0.f4262g = r5
            java.lang.String r5 = "rejectInvitation"
            java.lang.Object r2 = p438vb.e.a(r2, r5, r3, r0)
            if (r2 != r1) goto L7a
            goto Laa
        L7a:
            tb.c$a r2 = (tb.c.a) r2
            com.apple.android.music.storeapi.modelprivate.Request$Method r5 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r5)
            p438vb.e.d(r2, r9)
            java.lang.String r9 = "Content-Type"
            java.lang.String r5 = "application/json"
            r2.c(r9, r5)
            r8.getClass()
            java.lang.String r8 = p(r10)
            java.nio.charset.Charset r9 = Gj.C1150b.f5517b
            java.lang.String r10 = "getBytes(...)"
            tb.b r8 = G4.C1135c.d(r8, r9, r10, r2)
            r0.f4256a = r11
            r0.f4257b = r3
            r0.f4258c = r3
            r0.f4259d = r3
            r0.f4262g = r4
            java.lang.Object r8 = p400tb.c.a(r8, r0)
            if (r8 != r1) goto Lab
        Laa:
            return r1
        Lab:
            r7 = r11
            r11 = r8
            r8 = r7
        Lae:
            tb.f r11 = (p400tb.f) r11
            H1.n.i(r11)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse r8 = r8.toICloudBaseResponse(r11)
            return r8
    }

    public final java.lang.Object j(java.lang.String r7, p150gi.c r8) throws java.lang.Exception {
            r6 = this;
            boolean r0 = r8 instanceof Fb.j
            if (r0 == 0) goto L13
            r0 = r8
            Fb.j r0 = (Fb.j) r0
            int r1 = r0.f4267e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4267e = r1
            goto L18
        L13:
            Fb.j r0 = new Fb.j
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r6 = r0.f4265c
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f4267e
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L44
            if (r1 == r4) goto L37
            if (r1 != r3) goto L2f
            java.lang.Object r7 = r0.f4263a
            com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse$Companion r7 = (com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse.Companion) r7
            p020ai.r.b(r6)
            goto L7c
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse$Companion r7 = r0.f4264b
            java.lang.Object r1 = r0.f4263a
            java.lang.String r1 = (java.lang.String) r1
            p020ai.r.b(r6)
            r5 = r1
            r1 = r7
            r7 = r5
            goto L60
        L44:
            p020ai.r.b(r6)
            com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse$Companion r6 = com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse.Companion
            tb.c$a r1 = new tb.c$a
            r1.<init>()
            r0.f4263a = r7
            r0.f4264b = r6
            r0.f4267e = r4
            java.lang.String r4 = "childSecurityQuestions"
            java.lang.Object r1 = p438vb.e.a(r1, r4, r2, r0)
            if (r1 != r8) goto L5d
            goto L7a
        L5d:
            r5 = r1
            r1 = r6
            r6 = r5
        L60:
            tb.c$a r6 = (tb.c.a) r6
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r6.e(r4)
            p438vb.e.d(r6, r7)
            tb.b r6 = r6.a()
            r0.f4263a = r1
            r0.f4264b = r2
            r0.f4267e = r3
            java.lang.Object r6 = p400tb.c.a(r6, r0)
            if (r6 != r8) goto L7b
        L7a:
            return r8
        L7b:
            r7 = r1
        L7c:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse r6 = r7.toSecurityQuestionsResponse(r6)
            return r6
    }

    public final java.lang.Object k(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.util.Map r9, p150gi.c r10) throws java.lang.Exception {
            r5 = this;
            boolean r0 = r10 instanceof Fb.k
            if (r0 == 0) goto L13
            r0 = r10
            Fb.k r0 = (Fb.k) r0
            int r1 = r0.f4274g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4274g = r1
            goto L18
        L13:
            Fb.k r0 = new Fb.k
            r0.<init>(r5, r10)
        L18:
            java.lang.Object r5 = r0.f4272e
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f4274g
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L49
            if (r1 == r4) goto L38
            if (r1 != r3) goto L30
            java.lang.Object r6 = r0.f4268a
            com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse$Companion r6 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse.Companion) r6
            p020ai.r.b(r5)
            goto Lce
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            java.util.Map r6 = r0.f4271d
            r9 = r6
            java.util.Map r9 = (java.util.Map) r9
            java.lang.String r8 = r0.f4270c
            java.lang.String r7 = r0.f4269b
            java.lang.Object r6 = r0.f4268a
            java.lang.String r6 = (java.lang.String) r6
            p020ai.r.b(r5)
            goto L63
        L49:
            tb.c$a r5 = G4.C1138f.b(r5)
            r0.f4268a = r6
            r0.f4269b = r7
            r0.f4270c = r8
            r1 = r9
            java.util.Map r1 = (java.util.Map) r1
            r0.f4271d = r1
            r0.f4274g = r4
            java.lang.String r1 = "getTermsAndConditions"
            java.lang.Object r5 = p438vb.e.a(r5, r1, r2, r0)
            if (r5 != r10) goto L63
            goto Lcd
        L63:
            tb.c$a r5 = (tb.c.a) r5
            p438vb.e.d(r5, r6)
            java.lang.String r6 = "Content-Type"
            java.lang.String r1 = "application/json"
            r5.c(r6, r1)
            java.lang.String r6 = "country"
            r5.g(r6, r7)
            if (r9 == 0) goto L9a
            java.util.Set r6 = r9.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L7e:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L9a
            java.lang.Object r7 = r6.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r1 = r7.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            r5.g(r1, r7)
            goto L7e
        L9a:
            if (r9 != 0) goto Lb2
            if (r8 == 0) goto Lb2
            com.apple.android.music.storeapi.modelprivate.Request$Method r6 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r5.e(r6)
            java.nio.charset.Charset r6 = Gj.C1150b.f5517b
            byte[] r6 = r8.getBytes(r6)
            java.lang.String r7 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            r5.b(r6)
            goto Lb7
        Lb2:
            com.apple.android.music.storeapi.modelprivate.Request$Method r6 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r5.e(r6)
        Lb7:
            com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse$Companion r6 = com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse.Companion
            tb.b r5 = r5.a()
            r0.f4268a = r6
            r0.f4269b = r2
            r0.f4270c = r2
            r0.f4271d = r2
            r0.f4274g = r3
            java.lang.Object r5 = p400tb.c.a(r5, r0)
            if (r5 != r10) goto Lce
        Lcd:
            return r10
        Lce:
            tb.f r5 = (p400tb.f) r5
            H1.n.i(r5)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse r5 = r6.toTermsConditionsResponse(r5)
            return r5
    }

    public final java.lang.Object l(java.lang.String r7, p150gi.c r8) throws java.lang.Exception {
            r6 = this;
            boolean r0 = r8 instanceof Fb.l
            if (r0 == 0) goto L13
            r0 = r8
            Fb.l r0 = (Fb.l) r0
            int r1 = r0.f4279e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4279e = r1
            goto L18
        L13:
            Fb.l r0 = new Fb.l
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r6 = r0.f4277c
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f4279e
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L44
            if (r1 == r4) goto L37
            if (r1 != r3) goto L2f
            java.lang.Object r7 = r0.f4275a
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse$Companion r7 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse.Companion) r7
            p020ai.r.b(r6)
            goto L7c
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse$Companion r7 = r0.f4276b
            java.lang.Object r1 = r0.f4275a
            java.lang.String r1 = (java.lang.String) r1
            p020ai.r.b(r6)
            r5 = r1
            r1 = r7
            r7 = r5
            goto L60
        L44:
            p020ai.r.b(r6)
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse$Companion r6 = com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse.Companion
            tb.c$a r1 = new tb.c$a
            r1.<init>()
            r0.f4275a = r7
            r0.f4276b = r6
            r0.f4279e = r4
            java.lang.String r4 = "getFamilyMemberDetails"
            java.lang.Object r1 = p438vb.e.a(r1, r4, r2, r0)
            if (r1 != r8) goto L5d
            goto L7a
        L5d:
            r5 = r1
            r1 = r6
            r6 = r5
        L60:
            tb.c$a r6 = (tb.c.a) r6
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r6.e(r4)
            p438vb.e.d(r6, r7)
            tb.b r6 = r6.a()
            r0.f4275a = r1
            r0.f4276b = r2
            r0.f4279e = r3
            java.lang.Object r6 = p400tb.c.a(r6, r0)
            if (r6 != r8) goto L7b
        L7a:
            return r8
        L7b:
            r7 = r1
        L7c:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r6 = r7.toFamilyMemberDetailsResponse(r6)
            return r6
    }

    public final java.lang.Object m(java.lang.String r7, java.lang.String r8, p150gi.c r9) throws java.lang.Exception {
            r6 = this;
            boolean r0 = r9 instanceof Fb.m
            if (r0 == 0) goto L13
            r0 = r9
            Fb.m r0 = (Fb.m) r0
            int r1 = r0.f4285f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4285f = r1
            goto L18
        L13:
            Fb.m r0 = new Fb.m
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r6 = r0.f4283d
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f4285f
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L47
            if (r1 == r4) goto L37
            if (r1 != r3) goto L2f
            java.lang.Object r7 = r0.f4280a
            com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse$Companion r7 = (com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse.Companion) r7
            p020ai.r.b(r6)
            goto L8f
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse$Companion r7 = r0.f4282c
            java.lang.String r8 = r0.f4281b
            java.lang.Object r1 = r0.f4280a
            java.lang.String r1 = (java.lang.String) r1
            p020ai.r.b(r6)
            r5 = r8
            r8 = r7
            r7 = r1
        L45:
            r1 = r5
            goto L66
        L47:
            p020ai.r.b(r6)
            com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse$Companion r6 = com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse.Companion
            tb.c$a r1 = new tb.c$a
            r1.<init>()
            r0.f4280a = r7
            r0.f4281b = r8
            r0.f4282c = r6
            r0.f4285f = r4
            java.lang.String r4 = "getParentalConsentTerms"
            java.lang.Object r1 = p438vb.e.a(r1, r4, r2, r0)
            if (r1 != r9) goto L62
            goto L8d
        L62:
            r5 = r8
            r8 = r6
            r6 = r1
            goto L45
        L66:
            tb.c$a r6 = (tb.c.a) r6
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r6.e(r4)
            p438vb.e.d(r6, r7)
            java.lang.String r7 = "Content-Type"
            java.lang.String r4 = "application/json"
            r6.c(r7, r4)
            java.nio.charset.Charset r7 = Gj.C1150b.f5517b
            java.lang.String r4 = "getBytes(...)"
            tb.b r6 = G4.C1135c.d(r1, r7, r4, r6)
            r0.f4280a = r8
            r0.f4281b = r2
            r0.f4282c = r2
            r0.f4285f = r3
            java.lang.Object r6 = p400tb.c.a(r6, r0)
            if (r6 != r9) goto L8e
        L8d:
            return r9
        L8e:
            r7 = r8
        L8f:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse r6 = r7.toParentConsentTermsConditionsResponse(r6)
            return r6
    }

    public final java.lang.Object n(java.lang.String r8, long r9, boolean r11, java.lang.String r12, p150gi.c r13) throws java.lang.Exception {
            r7 = this;
            boolean r0 = r13 instanceof Fb.n
            if (r0 == 0) goto L13
            r0 = r13
            Fb.n r0 = (Fb.n) r0
            int r1 = r0.f4292g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4292g = r1
            goto L18
        L13:
            Fb.n r0 = new Fb.n
            r0.<init>(r7, r13)
        L18:
            java.lang.Object r13 = r0.f4290e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f4292g
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4c
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r7 = r0.f4286a
            com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse$Companion r7 = (com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse.Companion) r7
            p020ai.r.b(r13)
            goto Lb9
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse$Companion r7 = r0.f4289d
            java.util.LinkedHashMap r8 = r0.f4288c
            java.lang.String r9 = r0.f4287b
            java.lang.Object r10 = r0.f4286a
            Fb.v r10 = (Fb.v) r10
            p020ai.r.b(r13)
            r6 = r9
            r9 = r7
            r7 = r10
            r10 = r13
            r13 = r8
            r8 = r6
            goto L87
        L4c:
            p020ai.r.b(r13)
            java.util.LinkedHashMap r13 = new java.util.LinkedHashMap
            r13.<init>()
            java.lang.String r2 = "organizerDSID"
            java.lang.String r9 = java.lang.String.valueOf(r9)
            r13.put(r2, r9)
            java.lang.String r9 = java.lang.String.valueOf(r11)
            java.lang.String r10 = "hasSharableMusicSub"
            r13.put(r10, r9)
            if (r12 == 0) goto L6d
            java.lang.String r9 = "userAction"
            r13.put(r9, r12)
        L6d:
            com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse$Companion r9 = com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse.Companion
            tb.c$a r10 = new tb.c$a
            r10.<init>()
            r0.f4286a = r7
            r0.f4287b = r8
            r0.f4288c = r13
            r0.f4289d = r9
            r0.f4292g = r5
            java.lang.String r11 = "getiTunesAccountPaymentInfo"
            java.lang.Object r10 = p438vb.e.a(r10, r11, r3, r0)
            if (r10 != r1) goto L87
            goto Lb7
        L87:
            tb.c$a r10 = (tb.c.a) r10
            com.apple.android.music.storeapi.modelprivate.Request$Method r11 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r10.e(r11)
            p438vb.e.d(r10, r8)
            java.lang.String r8 = "Content-Type"
            java.lang.String r11 = "application/json"
            r10.c(r8, r11)
            r7.getClass()
            java.lang.String r7 = p(r13)
            java.nio.charset.Charset r8 = Gj.C1150b.f5517b
            java.lang.String r11 = "getBytes(...)"
            tb.b r7 = G4.C1135c.d(r7, r8, r11, r10)
            r0.f4286a = r9
            r0.f4287b = r3
            r0.f4288c = r3
            r0.f4289d = r3
            r0.f4292g = r4
            java.lang.Object r13 = p400tb.c.a(r7, r0)
            if (r13 != r1) goto Lb8
        Lb7:
            return r1
        Lb8:
            r7 = r9
        Lb9:
            tb.f r13 = (p400tb.f) r13
            H1.n.i(r13)
            com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r7 = r7.toITunesAccountPaymentInfoResponse(r13)
            return r7
    }

    public final java.lang.Object o(java.lang.String r7, p150gi.c r8) throws java.lang.Exception {
            r6 = this;
            boolean r0 = r8 instanceof Fb.o
            if (r0 == 0) goto L13
            r0 = r8
            Fb.o r0 = (Fb.o) r0
            int r1 = r0.f4297e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4297e = r1
            goto L18
        L13:
            Fb.o r0 = new Fb.o
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r6 = r0.f4295c
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f4297e
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L44
            if (r1 == r4) goto L37
            if (r1 != r3) goto L2f
            java.lang.Object r7 = r0.f4293a
            com.apple.android.music.storeapi.model.responses.icloud.LeaveFamilyResponse$Companion r7 = (com.apple.android.music.storeapi.model.responses.icloud.LeaveFamilyResponse.Companion) r7
            p020ai.r.b(r6)
            goto L7c
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            com.apple.android.music.storeapi.model.responses.icloud.LeaveFamilyResponse$Companion r7 = r0.f4294b
            java.lang.Object r1 = r0.f4293a
            java.lang.String r1 = (java.lang.String) r1
            p020ai.r.b(r6)
            r5 = r1
            r1 = r7
            r7 = r5
            goto L60
        L44:
            p020ai.r.b(r6)
            com.apple.android.music.storeapi.model.responses.icloud.LeaveFamilyResponse$Companion r6 = com.apple.android.music.storeapi.model.responses.icloud.LeaveFamilyResponse.Companion
            tb.c$a r1 = new tb.c$a
            r1.<init>()
            r0.f4293a = r7
            r0.f4294b = r6
            r0.f4297e = r4
            java.lang.String r4 = "leaveFamily"
            java.lang.Object r1 = p438vb.e.a(r1, r4, r2, r0)
            if (r1 != r8) goto L5d
            goto L7a
        L5d:
            r5 = r1
            r1 = r6
            r6 = r5
        L60:
            tb.c$a r6 = (tb.c.a) r6
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r6.e(r4)
            p438vb.e.d(r6, r7)
            tb.b r6 = r6.a()
            r0.f4293a = r1
            r0.f4294b = r2
            r0.f4297e = r3
            java.lang.Object r6 = p400tb.c.a(r6, r0)
            if (r6 != r8) goto L7b
        L7a:
            return r8
        L7b:
            r7 = r1
        L7c:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            com.apple.android.music.storeapi.model.responses.icloud.LeaveFamilyResponse r6 = r7.toLeaveFamilyResponse(r6)
            return r6
    }

    public final java.lang.Object q(long r8, p150gi.c r10, java.lang.String r11) throws java.lang.Exception {
            r7 = this;
            boolean r0 = r10 instanceof Fb.p
            if (r0 == 0) goto L13
            r0 = r10
            Fb.p r0 = (Fb.p) r0
            int r1 = r0.f4304g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4304g = r1
            goto L18
        L13:
            Fb.p r0 = new Fb.p
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f4302e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f4304g
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r7 = r0.f4298a
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse$Companion r7 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse.Companion) r7
            p020ai.r.b(r10)
            goto La7
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse$Companion r7 = r0.f4301d
            java.util.Map r8 = r0.f4300c
            java.util.Map r8 = (java.util.Map) r8
            java.lang.String r11 = r0.f4299b
            java.lang.Object r9 = r0.f4298a
            Fb.v r9 = (Fb.v) r9
            p020ai.r.b(r10)
            r6 = r9
            r9 = r7
            r7 = r6
            goto L75
        L4b:
            p020ai.r.b(r10)
            java.lang.String r8 = java.lang.String.valueOf(r8)
            java.lang.String r9 = "dsid"
            java.util.Map r8 = F9.d.a(r9, r8)
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse$Companion r9 = com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse.Companion
            tb.c$a r10 = new tb.c$a
            r10.<init>()
            r0.f4298a = r7
            r0.f4299b = r11
            r2 = r8
            java.util.Map r2 = (java.util.Map) r2
            r0.f4300c = r2
            r0.f4301d = r9
            r0.f4304g = r5
            java.lang.String r2 = "removeFamilyMember"
            java.lang.Object r10 = p438vb.e.a(r10, r2, r3, r0)
            if (r10 != r1) goto L75
            goto La5
        L75:
            tb.c$a r10 = (tb.c.a) r10
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r10.e(r2)
            p438vb.e.d(r10, r11)
            java.lang.String r11 = "Content-Type"
            java.lang.String r2 = "application/json"
            r10.c(r11, r2)
            r7.getClass()
            java.lang.String r7 = p(r8)
            java.nio.charset.Charset r8 = Gj.C1150b.f5517b
            java.lang.String r11 = "getBytes(...)"
            tb.b r7 = G4.C1135c.d(r7, r8, r11, r10)
            r0.f4298a = r9
            r0.f4299b = r3
            r0.f4300c = r3
            r0.f4301d = r3
            r0.f4304g = r4
            java.lang.Object r10 = p400tb.c.a(r7, r0)
            if (r10 != r1) goto La6
        La5:
            return r1
        La6:
            r7 = r9
        La7:
            tb.f r10 = (p400tb.f) r10
            H1.n.i(r10)
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r7 = r7.toFamilyMemberDetailsResponse(r10)
            return r7
    }

    public final java.lang.Object r(java.lang.String r8, java.lang.String r9, java.lang.String r10, boolean r11, boolean r12, java.lang.String r13, p150gi.c r14) throws java.lang.Exception {
            r7 = this;
            boolean r0 = r14 instanceof Fb.q
            if (r0 == 0) goto L13
            r0 = r14
            Fb.q r0 = (Fb.q) r0
            int r1 = r0.f4311g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4311g = r1
            goto L18
        L13:
            Fb.q r0 = new Fb.q
            r0.<init>(r7, r14)
        L18:
            java.lang.Object r14 = r0.f4309e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f4311g
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4c
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r7 = r0.f4305a
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse$Companion r7 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse.Companion) r7
            p020ai.r.b(r14)
            goto Lc6
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse$Companion r7 = r0.f4308d
            java.util.LinkedHashMap r8 = r0.f4307c
            java.lang.String r9 = r0.f4306b
            java.lang.Object r10 = r0.f4305a
            Fb.v r10 = (Fb.v) r10
            p020ai.r.b(r14)
            r6 = r9
            r9 = r7
            r7 = r10
            r10 = r14
            r14 = r8
            r8 = r6
            goto L94
        L4c:
            p020ai.r.b(r14)
            java.util.LinkedHashMap r14 = new java.util.LinkedHashMap
            r14.<init>()
            java.lang.String r2 = "email"
            r14.put(r2, r9)
            if (r12 != 0) goto L63
            if (r10 == 0) goto L71
            java.lang.String r9 = "verificationToken"
            r14.put(r9, r10)
            goto L71
        L63:
            if (r13 == 0) goto L6a
            java.lang.String r9 = "membershipStatus"
            r14.put(r9, r13)
        L6a:
            java.lang.String r9 = "isResend"
            java.lang.String r10 = "true"
            r14.put(r9, r10)
        L71:
            java.lang.String r9 = java.lang.String.valueOf(r11)
            java.lang.String r10 = "hasAskToBuyEnabled"
            r14.put(r10, r9)
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse$Companion r9 = com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse.Companion
            tb.c$a r10 = new tb.c$a
            r10.<init>()
            r0.f4305a = r7
            r0.f4306b = r8
            r0.f4307c = r14
            r0.f4308d = r9
            r0.f4311g = r5
            java.lang.String r11 = "sendInvitation"
            java.lang.Object r10 = p438vb.e.a(r10, r11, r3, r0)
            if (r10 != r1) goto L94
            goto Lc4
        L94:
            tb.c$a r10 = (tb.c.a) r10
            com.apple.android.music.storeapi.modelprivate.Request$Method r11 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r10.e(r11)
            p438vb.e.d(r10, r8)
            java.lang.String r8 = "Content-Type"
            java.lang.String r11 = "application/json"
            r10.c(r8, r11)
            r7.getClass()
            java.lang.String r7 = p(r14)
            java.nio.charset.Charset r8 = Gj.C1150b.f5517b
            java.lang.String r11 = "getBytes(...)"
            tb.b r7 = G4.C1135c.d(r7, r8, r11, r10)
            r0.f4305a = r9
            r0.f4306b = r3
            r0.f4307c = r3
            r0.f4308d = r3
            r0.f4311g = r4
            java.lang.Object r14 = p400tb.c.a(r7, r0)
            if (r14 != r1) goto Lc5
        Lc4:
            return r1
        Lc5:
            r7 = r9
        Lc6:
            tb.f r14 = (p400tb.f) r14
            H1.n.i(r14)
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r7 = r7.toFamilyMemberDetailsResponse(r14)
            return r7
    }

    public final java.lang.Object s(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, p150gi.c r12) throws java.lang.Exception {
            r7 = this;
            boolean r0 = r12 instanceof Fb.r
            if (r0 == 0) goto L13
            r0 = r12
            Fb.r r0 = (Fb.r) r0
            int r1 = r0.f4318g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4318g = r1
            goto L18
        L13:
            Fb.r r0 = new Fb.r
            r0.<init>(r7, r12)
        L18:
            java.lang.Object r12 = r0.f4316e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f4318g
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4e
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r7 = r0.f4312a
            com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse$Companion r7 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse.Companion) r7
            p020ai.r.b(r12)
            goto Lba
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse$Companion r7 = r0.f4315d
            java.lang.Object r8 = r0.f4314c
            java.util.Map r8 = (java.util.Map) r8
            java.lang.String r9 = r0.f4313b
            java.lang.Object r10 = r0.f4312a
            Fb.v r10 = (Fb.v) r10
            p020ai.r.b(r12)
            r6 = r10
            r10 = r7
            r7 = r6
            r6 = r9
            r9 = r8
            r8 = r6
            goto L88
        L4e:
            p020ai.r.b(r12)
            kotlin.Pair r12 = new kotlin.Pair
            java.lang.String r2 = "tc-email"
            r12.<init>(r2, r9)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r2 = "tos-versions"
            r9.<init>(r2, r10)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r2 = "organizer-storefront"
            r10.<init>(r2, r11)
            kotlin.Pair[] r9 = new kotlin.Pair[]{r12, r9, r10}
            java.util.Map r9 = p042bi.H.s(r9)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse$Companion r10 = com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse.Companion
            tb.c$a r11 = new tb.c$a
            r11.<init>()
            r0.f4312a = r7
            r0.f4313b = r8
            r0.f4314c = r9
            r0.f4315d = r10
            r0.f4318g = r5
            java.lang.String r12 = "sendTOS"
            java.lang.Object r12 = p438vb.e.a(r11, r12, r3, r0)
            if (r12 != r1) goto L88
            goto Lb8
        L88:
            tb.c$a r12 = (tb.c.a) r12
            com.apple.android.music.storeapi.modelprivate.Request$Method r11 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r12.e(r11)
            p438vb.e.d(r12, r8)
            java.lang.String r8 = "Content-Type"
            java.lang.String r11 = "application/json"
            r12.c(r8, r11)
            r7.getClass()
            java.lang.String r7 = p(r9)
            java.nio.charset.Charset r8 = Gj.C1150b.f5517b
            java.lang.String r9 = "getBytes(...)"
            tb.b r7 = G4.C1135c.d(r7, r8, r9, r12)
            r0.f4312a = r10
            r0.f4313b = r3
            r0.f4314c = r3
            r0.f4315d = r3
            r0.f4318g = r4
            java.lang.Object r12 = p400tb.c.a(r7, r0)
            if (r12 != r1) goto Lb9
        Lb8:
            return r1
        Lb9:
            r7 = r10
        Lba:
            tb.f r12 = (p400tb.f) r12
            H1.n.i(r12)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse r7 = r7.toICloudBaseResponse(r12)
            return r7
    }

    public final java.lang.Object t(java.lang.String r7, java.lang.String r8, p150gi.c r9) throws java.lang.Exception {
            r6 = this;
            boolean r0 = r9 instanceof Fb.s
            if (r0 == 0) goto L13
            r0 = r9
            Fb.s r0 = (Fb.s) r0
            int r1 = r0.f4324f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4324f = r1
            goto L18
        L13:
            Fb.s r0 = new Fb.s
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r6 = r0.f4322d
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f4324f
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L47
            if (r1 == r4) goto L37
            if (r1 != r3) goto L2f
            java.lang.Object r7 = r0.f4319a
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse$Companion r7 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse.Companion) r7
            p020ai.r.b(r6)
            goto L8f
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse$Companion r7 = r0.f4321c
            java.lang.String r8 = r0.f4320b
            java.lang.Object r1 = r0.f4319a
            java.lang.String r1 = (java.lang.String) r1
            p020ai.r.b(r6)
            r5 = r8
            r8 = r7
            r7 = r1
        L45:
            r1 = r5
            goto L66
        L47:
            p020ai.r.b(r6)
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse$Companion r6 = com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse.Companion
            tb.c$a r1 = new tb.c$a
            r1.<init>()
            r0.f4319a = r7
            r0.f4320b = r8
            r0.f4321c = r6
            r0.f4324f = r4
            java.lang.String r4 = "updateFamilyMember"
            java.lang.Object r1 = p438vb.e.a(r1, r4, r2, r0)
            if (r1 != r9) goto L62
            goto L8d
        L62:
            r5 = r8
            r8 = r6
            r6 = r1
            goto L45
        L66:
            tb.c$a r6 = (tb.c.a) r6
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r6.e(r4)
            p438vb.e.d(r6, r7)
            java.lang.String r7 = "Content-Type"
            java.lang.String r4 = "application/json"
            r6.c(r7, r4)
            java.nio.charset.Charset r7 = Gj.C1150b.f5517b
            java.lang.String r4 = "getBytes(...)"
            tb.b r6 = G4.C1135c.d(r1, r7, r4, r6)
            r0.f4319a = r8
            r0.f4320b = r2
            r0.f4321c = r2
            r0.f4324f = r3
            java.lang.Object r6 = p400tb.c.a(r6, r0)
            if (r6 != r9) goto L8e
        L8d:
            return r9
        L8e:
            r7 = r8
        L8f:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r6 = r7.toFamilyMemberDetailsResponse(r6)
            return r6
    }

    public final java.lang.Object u(java.lang.String r8, java.lang.String r9, java.lang.String r10, p150gi.c r11) throws java.lang.Exception {
            r7 = this;
            boolean r0 = r11 instanceof Fb.t
            if (r0 == 0) goto L13
            r0 = r11
            Fb.t r0 = (Fb.t) r0
            int r1 = r0.f4331g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4331g = r1
            goto L18
        L13:
            Fb.t r0 = new Fb.t
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.f4329e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f4331g
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4e
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r7 = r0.f4325a
            com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse$Companion r7 = (com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse.Companion) r7
            p020ai.r.b(r11)
            goto Lb3
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse$Companion r7 = r0.f4328d
            java.lang.Object r8 = r0.f4327c
            java.util.Map r8 = (java.util.Map) r8
            java.lang.String r9 = r0.f4326b
            java.lang.Object r10 = r0.f4325a
            Fb.v r10 = (Fb.v) r10
            p020ai.r.b(r11)
            r6 = r10
            r10 = r7
            r7 = r6
            r6 = r9
            r9 = r8
            r8 = r6
            goto L81
        L4e:
            p020ai.r.b(r11)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r2 = "appleId"
            r11.<init>(r2, r9)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r2 = "password"
            r9.<init>(r2, r10)
            kotlin.Pair[] r9 = new kotlin.Pair[]{r11, r9}
            java.util.Map r9 = p042bi.H.s(r9)
            com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse$Companion r10 = com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse.Companion
            tb.c$a r11 = new tb.c$a
            r11.<init>()
            r0.f4325a = r7
            r0.f4326b = r8
            r0.f4327c = r9
            r0.f4328d = r10
            r0.f4331g = r5
            java.lang.String r2 = "validateAppleID"
            java.lang.Object r11 = p438vb.e.a(r11, r2, r3, r0)
            if (r11 != r1) goto L81
            goto Lb1
        L81:
            tb.c$a r11 = (tb.c.a) r11
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r11.e(r2)
            p438vb.e.d(r11, r8)
            java.lang.String r8 = "Content-Type"
            java.lang.String r2 = "application/json"
            r11.c(r8, r2)
            r7.getClass()
            java.lang.String r7 = p(r9)
            java.nio.charset.Charset r8 = Gj.C1150b.f5517b
            java.lang.String r9 = "getBytes(...)"
            tb.b r7 = G4.C1135c.d(r7, r8, r9, r11)
            r0.f4325a = r10
            r0.f4326b = r3
            r0.f4327c = r3
            r0.f4328d = r3
            r0.f4331g = r4
            java.lang.Object r11 = p400tb.c.a(r7, r0)
            if (r11 != r1) goto Lb2
        Lb1:
            return r1
        Lb2:
            r7 = r10
        Lb3:
            tb.f r11 = (p400tb.f) r11
            H1.n.i(r11)
            com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse r7 = r7.toAppleIdValidityResponse(r11)
            return r7
    }

    public final java.lang.Object v(java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, p150gi.c r25) throws java.lang.Exception {
            r16 = this;
            r0 = r16
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r23
            r7 = r24
            r8 = r25
            boolean r9 = r8 instanceof Fb.u
            if (r9 == 0) goto L25
            r9 = r8
            Fb.u r9 = (Fb.u) r9
            int r10 = r9.f4338g
            r11 = -2147483648(0xffffffff80000000, float:-0.0)
            r12 = r10 & r11
            if (r12 == 0) goto L25
            int r10 = r10 - r11
            r9.f4338g = r10
            goto L2a
        L25:
            Fb.u r9 = new Fb.u
            r9.<init>(r0, r8)
        L2a:
            java.lang.Object r8 = r9.f4336e
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            int r11 = r9.f4338g
            r12 = 0
            r13 = 2
            r14 = 1
            if (r11 == 0) goto L5d
            if (r11 == r14) goto L4a
            if (r11 != r13) goto L42
            java.lang.Object r0 = r9.f4332a
            com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse$Companion r0 = (com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse.Companion) r0
            p020ai.r.b(r8)
            goto Le7
        L42:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4a:
            com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse$Companion r0 = r9.f4335d
            java.util.LinkedHashMap r1 = r9.f4334c
            java.lang.String r2 = r9.f4333b
            java.lang.Object r3 = r9.f4332a
            Fb.v r3 = (Fb.v) r3
            p020ai.r.b(r8)
            r15 = r1
            r1 = r0
            r0 = r3
            r3 = r8
            r8 = r15
            goto Lb5
        L5d:
            p020ai.r.b(r8)
            java.util.LinkedHashMap r8 = new java.util.LinkedHashMap
            r8.<init>()
            if (r1 == 0) goto L6c
            java.lang.String r11 = "creditCardId"
            r8.put(r11, r1)
        L6c:
            if (r2 == 0) goto L73
            java.lang.String r1 = "creditCardLastFourDigits"
            r8.put(r1, r2)
        L73:
            if (r3 == 0) goto L7a
            java.lang.String r1 = "securityCode"
            r8.put(r1, r3)
        L7a:
            if (r4 == 0) goto L81
            java.lang.String r1 = "billingType"
            r8.put(r1, r4)
        L81:
            if (r5 == 0) goto L88
            java.lang.String r1 = "verificationType"
            r8.put(r1, r5)
        L88:
            if (r6 == 0) goto L8f
            java.lang.String r1 = "smsSessionID"
            r8.put(r1, r6)
        L8f:
            if (r7 == 0) goto L96
            java.lang.String r1 = "liteSMSSessionID"
            r8.put(r1, r7)
        L96:
            com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse$Companion r1 = com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            r9.f4332a = r0
            r3 = r17
            r9.f4333b = r3
            r9.f4334c = r8
            r9.f4335d = r1
            r9.f4338g = r14
            java.lang.String r4 = "verifyCVV"
            java.lang.Object r2 = p438vb.e.a(r2, r4, r12, r9)
            if (r2 != r10) goto Lb2
            goto Le5
        Lb2:
            r15 = r3
            r3 = r2
            r2 = r15
        Lb5:
            tb.c$a r3 = (tb.c.a) r3
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r3.e(r4)
            p438vb.e.d(r3, r2)
            java.lang.String r2 = "Content-Type"
            java.lang.String r4 = "application/json"
            r3.c(r2, r4)
            r0.getClass()
            java.lang.String r0 = p(r8)
            java.nio.charset.Charset r2 = Gj.C1150b.f5517b
            java.lang.String r4 = "getBytes(...)"
            tb.b r0 = G4.C1135c.d(r0, r2, r4, r3)
            r9.f4332a = r1
            r9.f4333b = r12
            r9.f4334c = r12
            r9.f4335d = r12
            r9.f4338g = r13
            java.lang.Object r8 = p400tb.c.a(r0, r9)
            if (r8 != r10) goto Le6
        Le5:
            return r10
        Le6:
            r0 = r1
        Le7:
            tb.f r8 = (p400tb.f) r8
            H1.n.i(r8)
            com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse r0 = r0.toVerifyCVVResponse(r8)
            return r0
    }
}
