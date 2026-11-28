package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class L implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19217b;

    public /* synthetic */ L(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f19216a = r2
            r0.f19217b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            r0 = 1
            java.lang.Object r1 = r11.f19217b
            int r11 = r11.f19216a
            switch(r11) {
                case 0: goto L1a5;
                case 1: goto L194;
                case 2: goto L106;
                case 3: goto Lf3;
                case 4: goto Lea;
                case 5: goto Ldd;
                case 6: goto Lc5;
                case 7: goto La3;
                case 8: goto L94;
                default: goto L8;
            }
        L8:
            java.lang.Float r12 = (java.lang.Float) r12
            float r11 = r12.floatValue()
            w0.M4 r1 = (p446w0.M4) r1
            ui.b<java.lang.Float> r12 = r1.f78386c
            java.lang.Comparable r2 = r12.e()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            java.lang.Comparable r3 = r12.f()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            float r11 = p425ui.j.g(r11, r2, r3)
            r2 = 0
            int r3 = r1.f78384a
            if (r3 <= 0) goto L64
            int r3 = r3 + r0
            if (r3 < 0) goto L64
            r5 = r11
            r6 = r5
            r4 = r2
        L35:
            java.lang.Comparable r7 = r12.e()
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            java.lang.Comparable r8 = r12.f()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            float r9 = (float) r4
            float r10 = (float) r3
            float r9 = r9 / r10
            float r7 = O1.q.m(r7, r8, r9)
            float r8 = r7 - r11
            float r9 = java.lang.Math.abs(r8)
            int r9 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r9 > 0) goto L5f
            float r5 = java.lang.Math.abs(r8)
            r6 = r7
        L5f:
            if (r4 == r3) goto L63
            int r4 = r4 + r0
            goto L35
        L63:
            r11 = r6
        L64:
            z0.z0 r12 = r1.f78387d
            float r3 = r12.a()
            int r3 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r3 != 0) goto L70
            r0 = r2
            goto L8f
        L70:
            float r12 = r12.a()
            int r12 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            if (r12 != 0) goto L79
            goto L88
        L79:
            oi.l<? super java.lang.Float, kotlin.Unit> r12 = r1.f78388e
            if (r12 == 0) goto L85
            java.lang.Float r11 = java.lang.Float.valueOf(r11)
            r12.invoke(r11)
            goto L88
        L85:
            r1.d(r11)
        L88:
            oi.a<kotlin.Unit> r11 = r1.f78385b
            if (r11 == 0) goto L8f
            r11.invoke()
        L8f:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r0)
            return r11
        L94:
            X0.e r12 = (X0.e) r12
            java.lang.String r11 = "$this$record"
            kotlin.jvm.internal.l.g(r12, r11)
            X0.c r1 = (X0.c) r1
            r1.Z1()
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        La3:
            java.lang.String r12 = (java.lang.String) r12
            java.lang.String r11 = "id"
            kotlin.jvm.internal.l.g(r12, r11)
            int r11 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            com.apple.android.music.social.fragments.SocialProfileFragment r1 = (com.apple.android.music.social.fragments.SocialProfileFragment) r1
            java.lang.String r11 = "key_profile_id"
            android.os.Bundle r4 = F9.g.d(r11, r12)
            O4.w r2 = E1.M.g(r1)
            r5 = 0
            r6 = 0
            r3 = 2131361942(0x7f0a0096, float:1.834365E38)
            r7 = 12
            M9.p.p(r2, r3, r4, r5, r6, r7)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Lc5:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment r1 = (com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment) r1
            java.lang.String r11 = r1.f49126b
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            boolean r11 = kotlin.jvm.internal.l.c(r12, r11)
            if (r11 == 0) goto Lda
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r11 = r1.f49131g
            if (r11 == 0) goto Lda
            r11.loadSubscriptionData()
        Lda:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Ldd:
            com.apple.android.music.library3.LibraryComposeContentFragment r1 = (com.apple.android.music.library3.LibraryComposeContentFragment) r1
            android.view.MenuItem r12 = (android.view.MenuItem) r12
            boolean r11 = com.apple.android.music.library3.LibraryComposeContentFragment.t1(r1, r12)
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            return r11
        Lea:
            com.apple.android.music.common.BaseActivityFragment r1 = (com.apple.android.music.common.BaseActivityFragment) r1
            java.lang.Integer r12 = (java.lang.Integer) r12
            kotlin.Unit r11 = com.apple.android.music.common.BaseActivityFragment.l1(r1, r12)
            return r11
        Lf3:
            w1.L r12 = (p447w1.L) r12
            java.util.HashMap<java.lang.String, java.lang.String> r11 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            java.lang.String r11 = "$this$clearAndSetSemantics"
            kotlin.jvm.internal.l.g(r12, r11)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L103
            p447w1.H.h(r1, r12)
        L103:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L106:
            java.lang.Integer r12 = (java.lang.Integer) r12
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment) r1
            if (r12 != 0) goto L10d
            goto L11c
        L10d:
            int r11 = r12.intValue()
            if (r11 != r0) goto L11c
            com.apple.android.music.common.views.Loader r11 = r1.f38690c
            if (r11 == 0) goto L191
            r11.e(r0)
            goto L191
        L11c:
            java.lang.String r11 = "b"
            java.lang.String r0 = "requireContext(...)"
            if (r12 != 0) goto L123
            goto L149
        L123:
            int r2 = r12.intValue()
            r3 = 5
            if (r2 != r3) goto L149
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r4 = r1.d1()
            android.content.Context r5 = r1.requireContext()
            kotlin.jvm.internal.l.f(r5, r0)
            r8 = 6
            r9 = 0
            r6 = 0
            r7 = 0
            com.apple.android.music.commerce.fragments.b$c r12 = com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.getRemoveCollabDialogBuilder$default(r4, r5, r6, r7, r8, r9)
            com.apple.android.music.commerce.fragments.b r12 = r12.a()
            androidx.fragment.app.G r0 = r1.getChildFragmentManager()
            r12.show(r0, r11)
            goto L191
        L149:
            if (r12 != 0) goto L14c
            goto L17f
        L14c:
            int r2 = r12.intValue()
            r3 = 4
            if (r2 != r3) goto L17f
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r12 = r1.d1()
            android.content.Context r2 = r1.requireContext()
            kotlin.jvm.internal.l.f(r2, r0)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r1.d1()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getCollaboratorItem()
            r3 = 0
            if (r0 == 0) goto L16e
            java.lang.String r0 = r0.getId()
            goto L16f
        L16e:
            r0 = r3
        L16f:
            com.apple.android.music.commerce.fragments.b$c r12 = r12.getLeaveCollabDialogBuilder(r2, r0, r3)
            com.apple.android.music.commerce.fragments.b r12 = r12.a()
            androidx.fragment.app.G r0 = r1.getChildFragmentManager()
            r12.show(r0, r11)
            goto L191
        L17f:
            if (r12 != 0) goto L182
            goto L191
        L182:
            int r11 = r12.intValue()
            r12 = 8
            if (r11 != r12) goto L191
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r11 = r1.d1()
            r11.getCollaboratorsListReadOnly()
        L191:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L194:
            java.lang.String r12 = (java.lang.String) r12
            java.lang.String r11 = "it"
            kotlin.jvm.internal.l.g(r12, r11)
            int r11 = com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment.f43342f
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r1.setValue(r12)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L1a5:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r11 = r12.booleanValue()
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel r1 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel) r1
            kotlin.Unit r11 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.c(r1, r11)
            return r11
    }
}
