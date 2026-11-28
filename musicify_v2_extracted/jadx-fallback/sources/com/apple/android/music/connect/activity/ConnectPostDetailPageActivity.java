package com.apple.android.music.connect.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ConnectPostDetailPageActivity extends com.apple.android.music.common.activity.BaseActivity {

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public static final /* synthetic */ int f42904W0 = 0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public java.lang.String f42905S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public com.apple.android.music.model.ConnectPost f42906T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public com.apple.android.music.common.views.Loader f42907U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public com.apple.android.music.connect.activity.ConnectPostDetailViewModel f42908V0;

    public ConnectPostDetailPageActivity() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final void I0() {
            r4 = this;
            mb.a r0 = p262mb.a.f()
            mb.b r0 = (p262mb.b) r0
            boolean r0 = r0.h(r4)
            if (r0 == 0) goto L10
            r4.J0()
            goto L13
        L10:
            r4.Q0()
        L13:
            if (r0 == 0) goto L53
            com.apple.android.music.common.views.Loader r0 = r4.f42907U0
            r1 = 1
            r0.e(r1)
            com.apple.android.music.connect.activity.ConnectPostDetailViewModel r0 = r4.f42908V0
            com.apple.android.music.model.ConnectPost r0 = r0.getConnectPost()
            if (r0 == 0) goto L2d
            com.apple.android.music.connect.activity.ConnectPostDetailViewModel r0 = r4.f42908V0
            com.apple.android.music.model.ConnectPost r0 = r0.getConnectPost()
            r4.Y0(r0)
            return
        L2d:
            java.lang.String r0 = r4.f42905S0
            java.lang.Class<com.apple.android.music.model.ConnectPostResponse> r1 = com.apple.android.music.model.ConnectPostResponse.class
            r2 = 0
            Mh.m r0 = p224kb.C5252f.a(r0, r2, r2, r1)
            G8.p r1 = new G8.p
            r2 = 5
            r1.<init>(r4, r2)
            J4.P0 r2 = new J4.P0
            r3 = 1
            r2.<init>(r4, r3)
            zh.l r3 = p502yh.a.a()
            Mh.m r0 = r0.i(r3)
            Hh.f r0 = r0.j(r1, r2)
            Ah.a r4 = r4.f41152G0
            r4.c(r0)
        L53:
            return
    }

    public final void Y0(com.apple.android.music.model.ConnectPost r11) {
            r10 = this;
            com.apple.android.music.connect.activity.ConnectPostDetailViewModel r0 = r10.f42908V0
            r0.setConnectPost(r11)
            com.apple.android.music.common.views.Loader r0 = r10.f42907U0
            r0.b()
            com.apple.android.music.model.CollectionItemView r0 = r11.getPostItem()
            Qb.a r1 = Qb.a.f15781a
            r1.getClass()
            boolean r1 = Qb.a.j()
            android.content.Intent r2 = new android.content.Intent
            java.lang.Class<com.apple.android.music.common.MainActivity> r3 = com.apple.android.music.common.MainActivity.class
            r2.<init>(r10, r3)
            r3 = 603979776(0x24000000, float:2.7755576E-17)
            r2.setFlags(r3)
            if (r0 == 0) goto L34
            if (r1 == 0) goto L34
            com.apple.android.music.common.r.h0(r0)
            com.apple.android.music.model.CollectionItemView r11 = r11.getPostItem()
            r0 = 0
            android.util.Pair[] r0 = new android.util.Pair[r0]
            com.apple.android.music.player.L0.u(r11, r10, r0)
        L34:
            r10.startActivity(r2)
            com.apple.android.music.navigation.deeplink.b r3 = new com.apple.android.music.navigation.deeplink.b
            if (r1 == 0) goto L3f
            com.apple.android.music.common.z r10 = com.apple.android.music.common.EnumC3570z.HOME
        L3d:
            r6 = r10
            goto L42
        L3f:
            com.apple.android.music.common.z r10 = com.apple.android.music.common.EnumC3570z.NEW
            goto L3d
        L42:
            r5 = 0
            r9 = 24
            r4 = 2131361928(0x7f0a0088, float:1.8343622E38)
            r7 = 0
            r8 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            Pj.c r10 = M9.p.f12363f
            r10.e(r3)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(android.os.Bundle r4) {
            r3 = this;
            r0 = 2132082706(0x7f150012, float:1.9805534E38)
            r3.setTheme(r0)
            super.onCreate(r4)
            androidx.lifecycle.f0 r4 = r3.getViewModelStore()
            androidx.lifecycle.e0$c r0 = r3.getDefaultViewModelProviderFactory()
            s3.a r1 = r3.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "factory"
            u3.d r4 = C3.C0993k.c(r0, r2, r4, r0, r1)
            java.lang.Class<com.apple.android.music.connect.activity.ConnectPostDetailViewModel> r0 = com.apple.android.music.connect.activity.ConnectPostDetailViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            if (r1 == 0) goto L67
            java.lang.String r2 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r1 = r2.concat(r1)
            androidx.lifecycle.b0 r4 = r4.a(r1, r0)
            com.apple.android.music.connect.activity.ConnectPostDetailViewModel r4 = (com.apple.android.music.connect.activity.ConnectPostDetailViewModel) r4
            r3.f42908V0 = r4
            android.content.Intent r4 = r3.getIntent()
            if (r4 == 0) goto L47
            android.content.Intent r4 = r3.getIntent()
            java.lang.String r0 = "url"
            java.lang.String r4 = r4.getStringExtra(r0)
            r3.f42905S0 = r4
        L47:
            java.lang.String r4 = r3.f42905S0
            if (r4 == 0) goto L66
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L52
            goto L66
        L52:
            r4 = 2131558875(0x7f0d01db, float:1.8743078E38)
            androidx.databinding.g.e(r3, r4)
            r4 = 2131362827(0x7f0a040b, float:1.8345446E38)
            android.view.View r4 = r3.findViewById(r4)
            com.apple.android.music.common.views.Loader r4 = (com.apple.android.music.common.views.Loader) r4
            r3.f42907U0 = r4
            r3.I0()
        L66:
            return
        L67:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Local and anonymous classes can not be ViewModels"
            r3.<init>(r4)
            throw r3
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final android.view.View y0() {
            r1 = this;
            r0 = 2131362481(0x7f0a02b1, float:1.8344744E38)
            android.view.View r1 = r1.findViewById(r0)
            return r1
    }
}
