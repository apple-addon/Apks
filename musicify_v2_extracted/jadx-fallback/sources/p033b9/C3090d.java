package p033b9;

/* JADX INFO: renamed from: b9.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3090d implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35499c;

    public /* synthetic */ C3090d(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f35497a = r2
            r0.f35498b = r1
            r0.f35499c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r18 = this;
            r0 = r18
            java.lang.Object r1 = r0.f35498b
            java.lang.Object r2 = r0.f35499c
            int r0 = r0.f35497a
            switch(r0) {
                case 0: goto L31;
                case 1: goto L28;
                case 2: goto L1c;
                default: goto Lb;
            }
        Lb:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            r2.setValue(r0)
            la.d r1 = (p242la.C5328d) r1
            com.apple.android.music.profiles2.ArtistFragment$e r0 = r1.f63909s
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L1c:
            e0.d r1 = (p090e0.d) r1
            oi.l<e0.g, kotlin.Unit> r0 = r1.f57069d
            e0.g r2 = (p090e0.g) r2
            r0.invoke(r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L28:
            androidx.lifecycle.C r1 = (androidx.lifecycle.C) r1
            com.apple.android.music.listennow.ListenNowEpoxyController r2 = (com.apple.android.music.listennow.ListenNowEpoxyController) r2
            oi.l r0 = com.apple.android.music.listennow.ListenNowEpoxyController.b(r1, r2)
            return r0
        L31:
            int r0 = com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment.f43313f
            r4 = r1
            com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r4 = (com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment) r4
            android.os.Bundle r0 = r4.getArguments()
            r1 = 1
            r3 = 0
            if (r0 == 0) goto L47
            java.lang.String r5 = "intent_key_family_invitee_under18"
            boolean r0 = r0.containsKey(r5)
            if (r0 != r1) goto L47
            r3 = r1
        L47:
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            r0 = 3
            r9 = 0
            z0.C0 r5 = r4.f43314e
            java.lang.String r6 = "getViewLifecycleOwner(...)"
            if (r3 == 0) goto Le4
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r3 = r2.booleanValue()
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L69
            goto L11b
        L69:
            android.os.Bundle r5 = r4.getArguments()
            if (r5 != 0) goto L71
            goto L11b
        L71:
            java.lang.String r7 = "key_intent_invitee_emailid"
            java.lang.String r8 = r5.getString(r7)
            if (r8 != 0) goto L7b
            goto L11b
        L7b:
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r10 = r4.y1()
            if (r10 == 0) goto L84
            java.lang.String r10 = r10.securityToken
            goto L85
        L84:
            r10 = r9
        L85:
            java.lang.String r11 = "intent_key_family_invitee_username"
            java.lang.String r11 = r5.getString(r11)
            java.lang.String r12 = "intent_key_send_invitation_only"
            boolean r5 = r5.getBoolean(r12)
            if (r5 == 0) goto Lae
            r4.z1(r1)
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r1, r6)
            androidx.lifecycle.x r1 = E.a.g(r1)
            r6 = r3
            b9.e r3 = new b9.e
            r5 = r8
            r8 = 0
            r7 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            Nj.C1699g.c(r1, r9, r9, r3, r0)
            goto L11b
        Lae:
            r5 = r8
            r9 = r10
            O4.w r12 = E1.M.g(r4)
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r7, r5)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r3 = "key_intent_has_asktobuy_enabled"
            r1.<init>(r3, r2)
            java.lang.String r2 = com.apple.android.music.utils.G.f51106c
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r2, r9)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r1, r3}
            android.os.Bundle r14 = p352r2.c.a(r0)
            if (r11 == 0) goto Ld6
            java.lang.String r0 = "key_intent_contact_display_name"
            r14.putString(r0, r11)
        Ld6:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r15 = 0
            r16 = 0
            r13 = 2131362768(0x7f0a03d0, float:1.8345326E38)
            r17 = 12
            M9.p.p(r12, r13, r14, r15, r16, r17)
            goto L11b
        Le4:
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.lang.Object r3 = r5.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto Lfb
            goto L11b
        Lfb:
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r3 = r4.y1()
            if (r3 != 0) goto L102
            goto L11b
        L102:
            r3.setAskToBuy(r2)
            r4.z1(r1)
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r1, r6)
            androidx.lifecycle.x r1 = E.a.g(r1)
            b9.f r2 = new b9.f
            r2.<init>(r4, r3, r9)
            Nj.C1699g.c(r1, r9, r9, r2, r0)
        L11b:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
