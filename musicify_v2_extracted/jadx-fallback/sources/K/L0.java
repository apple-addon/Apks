package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9483b;

    public /* synthetic */ L0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f9482a = r2
            r0.f9483b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r4.f9483b
            int r4 = r4.f9482a
            switch(r4) {
                case 0: goto Le9;
                case 1: goto La9;
                case 2: goto L98;
                case 3: goto L84;
                case 4: goto L72;
                case 5: goto L45;
                case 6: goto L34;
                case 7: goto L29;
                case 8: goto L21;
                default: goto L9;
            }
        L9:
            o0.o r2 = (p290o0.o) r2
            r2.f66415g0 = r0
            o1.E r4 = p291o1.C5571k.g(r2)
            r4.Q()
            o1.E r4 = p291o1.C5571k.g(r2)
            r4.P()
            p291o1.C5583s.a(r2)
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L21:
            mc.v r2 = (p263mc.AbstractC5502v) r2
            r2.d1()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L29:
            m0.q r2 = (p251m0.q) r2
            z0.M r4 = r2.f64762y
            java.lang.Object r4 = r4.getValue()
            U0.d r4 = (U0.d) r4
            return r4
        L34:
            z0.D1 r2 = (p506z0.D1) r2
            java.lang.Object r4 = r2.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            return r4
        L45:
            int r4 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            com.apple.android.music.social.fragments.SocialProfileFragment r2 = (com.apple.android.music.social.fragments.SocialProfileFragment) r2
            Yb.f.dismissModalBottomSheet$default(r2, r0, r1, r0)
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r4 = r2.t1()
            java.lang.String r4 = r4.getProfileShareUrl()
            if (r4 != 0) goto L57
            goto L6f
        L57:
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r3 = "android.intent.action.SEND"
            r1.<init>(r3)
            java.lang.String r3 = "text/plain"
            r1.setType(r3)
            java.lang.String r3 = "android.intent.extra.TEXT"
            r1.putExtra(r3, r4)
            android.content.Intent r4 = android.content.Intent.createChooser(r1, r0)
            r2.startActivity(r4)
        L6f:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L72:
            int r4 = com.apple.android.music.profiles.GenericProfileFragment.f47608y
            ic.c r4 = new ic.c
            com.apple.android.music.profiles.GenericProfileFragment r2 = (com.apple.android.music.profiles.GenericProfileFragment) r2
            androidx.fragment.app.t r0 = r2.getActivity()
            android.os.Bundle r1 = r2.getArguments()
            r4.<init>(r0, r1)
            return r4
        L84:
            b0.J1 r2 = (p024b0.J1) r2
            z0.z0 r4 = r2.f34272a
            float r4 = r4.a()
            r0 = 0
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 <= 0) goto L92
            goto L93
        L92:
            r1 = 0
        L93:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            return r4
        L98:
            Z.i r2 = (Z.i) r2
            oi.l<? super java.lang.Boolean, kotlin.Unit> r4 = r2.f27487q0
            boolean r0 = r2.f27486p0
            r0 = r0 ^ r1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r4.invoke(r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        La9:
            O4.s r2 = (O4.C1808s) r2
            R4.c r4 = r2.f14727h
            boolean r0 = r4.f16857i
            if (r0 == 0) goto Le1
            androidx.lifecycle.D r0 = r4.f16858j
            androidx.lifecycle.u$b r0 = r0.f31431d
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            if (r0 == r1) goto Ld9
            ai.t r0 = r4.f16860m
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.e0$c r0 = (androidx.lifecycle.e0.c) r0
            O4.s r4 = r4.f16849a
            r1 = 4
            androidx.lifecycle.e0 r4 = androidx.lifecycle.e0.b.a(r4, r0, r1)
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<R4.c$a> r1 = R4.c.a.class
            vi.d r0 = r0.b(r1)
            androidx.lifecycle.b0 r4 = r4.b(r0)
            R4.c$a r4 = (R4.c.a) r4
            androidx.lifecycle.SavedStateHandle r4 = r4.f16861a
            return r4
        Ld9:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed."
            r4.<init>(r0)
            throw r4
        Le1:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state)."
            r4.<init>(r0)
            throw r4
        Le9:
            K.M0 r2 = (K.M0) r2
            long r0 = r2.f9500e0
            U0.c r4 = new U0.c
            r4.<init>(r0)
            return r4
    }
}
