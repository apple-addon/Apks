package M9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f12366a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.os.Bundle f12367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.content.Intent f12368b;

        public a(android.os.Bundle r1) {
                r0 = this;
                r0.<init>()
                r0.f12367a = r1
                return
        }
    }

    public static boolean a(android.content.Context r14, M9.s.a r15) {
            r4 = 0
            if (r14 == 0) goto L1e5
            if (r15 != 0) goto L7
            goto L1e5
        L7:
            android.os.Bundle r0 = r15.f12367a
            r10 = 1
            r1 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            java.lang.String r2 = "intent_destination_id"
            if (r0 == 0) goto L6f
            com.apple.android.music.common.activity.BaseActivity r3 = D1.v.j(r14)
            boolean r5 = r3 instanceof com.apple.android.music.common.MainContentActivity
            if (r5 == 0) goto L6f
            java.lang.String r5 = "intent_key_ignore_downloadd_mode"
            boolean r5 = r0.getBoolean(r5, r4)
            if (r5 != 0) goto L6f
            int r5 = r0.getInt(r2, r1)
            com.apple.android.music.common.MainContentActivity r3 = (com.apple.android.music.common.MainContentActivity) r3
            r6 = 2131361905(0x7f0a0071, float:1.8343576E38)
            if (r5 != r6) goto L2e
        L2c:
            r3 = r10
            goto L6a
        L2e:
            com.apple.android.music.library2.LibraryViewModel r7 = r3.f41163o0
            com.apple.android.music.library.model.LibraryState r7 = r7.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryStateInterpretor$State r7 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r7)
            boolean r7 = r7.isDownloadMode()
            r8 = 2131363528(0x7f0a06c8, float:1.8346867E38)
            if (r5 != r8) goto L44
            if (r7 == 0) goto L44
            goto L2c
        L44:
            r9 = 2131361881(0x7f0a0059, float:1.8343527E38)
            if (r5 == r9) goto L51
            r9 = 2131361925(0x7f0a0085, float:1.8343616E38)
            if (r5 != r9) goto L4f
            goto L51
        L4f:
            r3 = r4
            goto L6a
        L51:
            androidx.navigation.fragment.NavHostFragment r3 = r3.b()     // Catch: java.lang.NullPointerException -> L4f
            O4.J r3 = r3.d1()     // Catch: java.lang.NullPointerException -> L4f
            R4.m r3 = r3.f14735b     // Catch: java.lang.NullPointerException -> L4f
            O4.G r3 = r3.f()     // Catch: java.lang.NullPointerException -> L4f
            R4.o r3 = r3.f14633b     // Catch: java.lang.NullPointerException -> L4f
            int r3 = r3.f16919e     // Catch: java.lang.NullPointerException -> L4f
            if (r3 == r6) goto L2c
            if (r3 != r8) goto L4f
            if (r7 == 0) goto L4f
            goto L2c
        L6a:
            java.lang.String r5 = "intent_key_show_offline_banner"
            r0.putBoolean(r5, r3)
        L6f:
            M9.o r0 = M9.o.b()
            r0.getClass()
            android.os.Bundle r15 = r15.f12367a
            if (r15 == 0) goto L7e
            int r1 = r15.getInt(r2, r1)
        L7e:
            r11 = r1
            switch(r11) {
                case 2131361918: goto L83;
                case 2131361929: goto L83;
                case 2131361943: goto L83;
                case 2131361948: goto L83;
                case 2131362547: goto L89;
                default: goto L82;
            }
        L82:
            goto L8c
        L83:
            boolean r0 = com.apple.android.music.room.BaseRoomViewModel.canLaunchFragment(r15)
            if (r0 != 0) goto L8c
        L89:
            r10 = 0
            goto L1e4
        L8c:
            com.apple.android.music.common.activity.BaseActivity r0 = D1.v.j(r14)
            if (r0 == 0) goto La5
            androidx.fragment.app.H r0 = r0.M()
            boolean r0 = r0.Q()
            if (r0 == 0) goto La5
            android.content.res.Resources r14 = r14.getResources()
            r14.getResourceName(r11)
            goto L1e4
        La5:
            androidx.navigation.fragment.NavHostFragment r12 = M9.p.g(r14)
            if (r12 != 0) goto Lad
            goto L1e4
        Lad:
            androidx.fragment.app.G r0 = r12.getChildFragmentManager()
            boolean r0 = r0.Q()
            if (r0 == 0) goto Lc0
            android.content.res.Resources r14 = r14.getResources()
            r14.getResourceName(r11)
            goto L1e4
        Lc0:
            java.lang.String r0 = "intentFlag"
            boolean r1 = r15.containsKey(r0)
            r2 = 0
            if (r1 == 0) goto Ld4
            int r0 = r15.getInt(r0)
            O4.b$b r1 = new O4.b$b
            r1.<init>(r0)
            r13 = r1
            goto Ld5
        Ld4:
            r13 = r2
        Ld5:
            O4.J r0 = r12.d1()
            R4.m r0 = r0.f14735b
            O4.G r0 = r0.f()
            if (r0 == 0) goto L134
            O4.J r0 = r12.d1()
            R4.m r0 = r0.f14735b
            O4.G r0 = r0.f()
            R4.o r0 = r0.f14633b
            int r3 = r0.f16919e
            java.lang.String r0 = "key_enter_anim"
            int r1 = r15.getInt(r0)
            r2 = -1
            if (r1 == 0) goto Lfe
            int r0 = r15.getInt(r0)
            r6 = r0
            goto Lff
        Lfe:
            r6 = r2
        Lff:
            java.lang.String r0 = "key_exit_anim"
            int r1 = r15.getInt(r0)
            if (r1 == 0) goto L10d
            int r0 = r15.getInt(r0)
            r7 = r0
            goto L10e
        L10d:
            r7 = r2
        L10e:
            java.lang.String r0 = "key_pop_enter_anim"
            int r1 = r15.getInt(r0)
            if (r1 == 0) goto L11c
            int r0 = r15.getInt(r0)
            r8 = r0
            goto L11d
        L11c:
            r8 = r2
        L11d:
            java.lang.String r0 = "key_pop_exit_anim"
            int r1 = r15.getInt(r0)
            if (r1 == 0) goto L129
            int r2 = r15.getInt(r0)
        L129:
            r9 = r2
            O4.L r0 = new O4.L
            r2 = 0
            r5 = 0
            r1 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r2 = r0
            goto L137
        L134:
            r12.toString()
        L137:
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r15)
            if (r0 == 0) goto L1dd
            java.lang.String r0 = "playActivityFeatureName"
            r15.getString(r0)
            O4.J r0 = r12.d1()
            R4.m r0 = r0.f14735b
            O4.H r0 = r0.g()
            O4.G r0 = r0.y(r11)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Unable to find navigation node for nav id: "
            r1.<init>(r3)
            android.content.res.Resources r3 = r14.getResources()
            java.lang.String r3 = r3.getResourceName(r11)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.util.Objects.requireNonNull(r0, r1)
            boolean r1 = r0 instanceof androidx.navigation.fragment.FragmentNavigator.a
            java.lang.String r3 = "No concrete class found: "
            if (r1 == 0) goto L18a
            androidx.navigation.fragment.FragmentNavigator$a r0 = (androidx.navigation.fragment.FragmentNavigator.a) r0
            java.lang.String r14 = r0.u()
            java.lang.Class r0 = java.lang.Class.forName(r14)     // Catch: java.lang.ClassNotFoundException -> L180
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.a(r15, r0)     // Catch: java.lang.ClassNotFoundException -> L180
            r11 = 2131361895(0x7f0a0067, float:1.8343555E38)
            goto L1dd
        L180:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            java.lang.String r14 = r3.concat(r14)
            r15.<init>(r14)
            throw r15
        L18a:
            boolean r1 = r0 instanceof androidx.navigation.fragment.b.a
            if (r1 == 0) goto L1dd
            java.lang.Class<com.apple.android.music.collection.fragment.DialogHostFragment> r1 = com.apple.android.music.collection.fragment.DialogHostFragment.class
            java.lang.String r1 = r1.getName()
            r4 = r0
            androidx.navigation.fragment.b$a r4 = (androidx.navigation.fragment.b.a) r4
            java.lang.String r5 = r4.u()
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L1d2
            java.lang.CharSequence r0 = r0.f14635d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "Unable to find class name label for nav id: "
            r1.<init>(r4)
            android.content.res.Resources r14 = r14.getResources()
            java.lang.String r14 = r14.getResourceName(r11)
            r1.append(r14)
            java.lang.String r14 = r1.toString()
            java.util.Objects.requireNonNull(r0, r14)
            java.lang.String r14 = r0.toString()
            java.lang.Class r0 = java.lang.Class.forName(r14)     // Catch: java.lang.ClassNotFoundException -> L1c8
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.a(r15, r0)     // Catch: java.lang.ClassNotFoundException -> L1c8
            goto L1dd
        L1c8:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            java.lang.String r14 = A.b.e(r3, r14)
            r15.<init>(r14)
            throw r15
        L1d2:
            r4.u()
            java.lang.Throwable r14 = new java.lang.Throwable
            r14.<init>()
            r14.fillInStackTrace()
        L1dd:
            O4.J r14 = r12.d1()
            r14.e(r11, r15, r2, r13)
        L1e4:
            return r10
        L1e5:
            return r4
    }
}
