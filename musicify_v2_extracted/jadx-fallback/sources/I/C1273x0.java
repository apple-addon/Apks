package I;

/* JADX INFO: renamed from: I.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1273x0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6937b;

    public /* synthetic */ C1273x0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6936a = r2
            r0.f6937b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            r0 = 2
            r1 = 1
            java.lang.Object r2 = r9.f6937b
            int r9 = r9.f6936a
            switch(r9) {
                case 0: goto L10a;
                case 1: goto Lfd;
                case 2: goto Ld6;
                case 3: goto Lc8;
                case 4: goto Lb6;
                case 5: goto L8d;
                case 6: goto L71;
                case 7: goto L63;
                case 8: goto L5c;
                case 9: goto L4b;
                case 10: goto L3a;
                default: goto L9;
            }
        L9:
            mc.s r2 = (p263mc.AbstractC5499s) r2
            com.apple.android.music.widget.WidgetConfigViewModel r9 = r2.i1()
            r9.saveAndFinish()
            android.content.Intent r9 = new android.content.Intent
            r9.<init>()
            java.lang.String r0 = "appWidgetId"
            int r1 = r2.f65416a
            android.content.Intent r9 = r9.putExtra(r0, r1)
            java.lang.String r0 = "putExtra(...)"
            kotlin.jvm.internal.l.f(r9, r0)
            androidx.fragment.app.t r0 = r2.getActivity()
            if (r0 == 0) goto L2e
            r1 = -1
            r0.setResult(r1, r9)
        L2e:
            androidx.fragment.app.t r9 = r2.getActivity()
            if (r9 == 0) goto L37
            r9.finish()
        L37:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L3a:
            z0.D1 r2 = (p506z0.D1) r2
            java.lang.Object r9 = r2.getValue()
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            return r9
        L4b:
            k5.e r2 = (p218k5.e) r2
            androidx.lifecycle.u r9 = r2.getLifecycle()
            k5.a r0 = new k5.a
            r0.<init>(r2)
            r9.a(r0)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L5c:
            kotlin.jvm.internal.B r2 = (kotlin.jvm.internal.B) r2
            r2.f62965a = r1
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L63:
            int r9 = com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment.f50059b
            com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment r2 = (com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment) r2
            com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r9 = r2.r1()
            r9.approveAll()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L71:
            int r9 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$f r9 = new com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$f
            r1 = 0
            r9.<init>(r0, r1)
            Fj.o r0 = new Fj.o
            r1 = 7
            r0.<init>(r1)
            r1 = 2132018105(0x7f1403b9, float:1.9674507E38)
            r3 = 2132018104(0x7f1403b8, float:1.9674505E38)
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r2 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r2
            r2.w1(r1, r3, r0, r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L8d:
            int r9 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r2 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r2
            O4.w r3 = E1.M.g(r2)
            java.lang.String r9 = r2.getMetricPageContext()
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "pageContext"
            r0.<init>(r1, r9)
            kotlin.Pair[] r9 = new kotlin.Pair[]{r0}
            android.os.Bundle r5 = p352r2.c.a(r9)
            O4.L r6 = r2.f49257b
            r7 = 0
            r4 = 2131364366(0x7f0a0a0e, float:1.8348567E38)
            r8 = 8
            M9.p.p(r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Lb6:
            int r9 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
            com.apple.android.music.common.views.b0 r9 = new com.apple.android.music.common.views.b0
            r0 = 2131364299(0x7f0a09cb, float:1.8348431E38)
            r9.<init>(r0)
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.AlbumFragment) r2
            r2.onOptionsItemSelected(r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Lc8:
            int r9 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.f43438f
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment r2 = (com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment) r2
            z0.C0 r0 = r2.f43439e
            r0.setValue(r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Ld6:
            int[] r9 = Ua.F.g.f22306a
            Ta.e r2 = (Ta.EnumC2380e) r2
            int r2 = r2.ordinal()
            r9 = r9[r2]
            if (r9 == r1) goto Lf5
            if (r9 == r0) goto Lf5
            r0 = 3
            if (r9 == r0) goto Lf1
            r0 = 4
            if (r9 != r0) goto Leb
            goto Lf1
        Leb:
            ai.n r9 = new ai.n
            r9.<init>()
            throw r9
        Lf1:
            r9 = 1050253722(0x3e99999a, float:0.3)
            goto Lf8
        Lf5:
            r9 = 1045220557(0x3e4ccccd, float:0.2)
        Lf8:
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            return r9
        Lfd:
            Pj.c r2 = (Pj.c) r2
            java.lang.Object r9 = r2.B()
            java.lang.Object r9 = Pj.l.b(r9)
            O.o0$a r9 = (O.C1767o0.a) r9
            return r9
        L10a:
            I.C0 r2 = (I.C0) r2
            z0.C0 r9 = r2.f6561d
            java.lang.Object r9 = r9.getValue()
            I.b0 r0 = r2.f6558a
            z0.C0 r0 = r0.f6712b
            java.lang.Object r0 = r0.getValue()
            boolean r9 = kotlin.jvm.internal.l.c(r9, r0)
            if (r9 == 0) goto L13d
            z0.B0 r9 = r2.f6564g
            long r3 = r9.m()
            r5 = -9223372036854775808
            int r9 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r9 == 0) goto L12d
            goto L13d
        L12d:
            z0.C0 r9 = r2.f6565h
            java.lang.Object r9 = r9.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L13c
            goto L13d
        L13c:
            r1 = 0
        L13d:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r1)
            return r9
    }
}
