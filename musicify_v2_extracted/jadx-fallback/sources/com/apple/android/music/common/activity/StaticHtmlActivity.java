package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class StaticHtmlActivity extends com.apple.android.music.commerce.activities.StoreBaseActivity {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final java.lang.String f41286o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public p212k.a f41287p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public android.webkit.WebView f41288q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public java.lang.String f41289r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public java.lang.Boolean f41290s0;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.webkit.WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.StaticHtmlActivity f41291a;

        public a(com.apple.android.music.common.activity.StaticHtmlActivity r1) {
                r0 = this;
                r0.f41291a = r1
                r0.<init>()
                return
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(android.webkit.WebView r1, java.lang.String r2) {
                r0 = this;
                super.onPageFinished(r1, r2)
                java.lang.Boolean r1 = java.lang.Boolean.TRUE
                com.apple.android.music.common.activity.StaticHtmlActivity r0 = r0.f41291a
                r0.f41290s0 = r1
                java.lang.String r1 = r0.f41289r0
                java.lang.String r2 = "detail_page_feedback"
                boolean r1 = r1.equals(r2)
                if (r1 == 0) goto L2a
                android.webkit.WebView r0 = r0.f41288q0
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "javascript:"
                r1.<init>(r2)
                java.lang.String r2 = com.apple.android.music.utils.C4156j0.a()
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.loadUrl(r1)
            L2a:
                return
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(android.webkit.WebView r1, java.lang.String r2) {
                r0 = this;
                r1.loadUrl(r2)
                r0 = 0
                return r0
        }
    }

    public StaticHtmlActivity() {
            r2 = this;
            r2.<init>()
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2132018528(0x7f140560, float:1.9675365E38)
            java.lang.String r0 = r0.getString(r1)
            r2.f41286o0 = r0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.f41290s0 = r0
            return
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            boolean r0 = com.apple.android.music.utils.f1.j(r1)
            if (r0 == 0) goto Ld
            r0 = 2132082715(0x7f15001b, float:1.9805552E38)
            r1.setTheme(r0)
            goto L13
        Ld:
            r0 = 2132082706(0x7f150012, float:1.9805534E38)
            r1.setTheme(r0)
        L13:
            super.onCreate(r2)
            r2 = 2131560225(0x7f0d0721, float:1.8745816E38)
            r1.setContentView(r2)
            r2 = 2131364293(0x7f0a09c5, float:1.8348419E38)
            android.view.View r2 = r1.findViewById(r2)
            android.webkit.WebView r2 = (android.webkit.WebView) r2
            r1.f41288q0 = r2
            android.webkit.WebSettings r2 = r2.getSettings()
            r0 = 1
            r2.setJavaScriptEnabled(r0)
            android.webkit.WebView r2 = r1.f41288q0
            android.webkit.WebSettings r2 = r2.getSettings()
            Oc.c.h()
            java.lang.String r0 = p243lb.a.j()
            r2.setUserAgentString(r0)
            android.webkit.WebView r2 = r1.f41288q0
            com.apple.android.music.common.activity.StaticHtmlActivity$a r0 = new com.apple.android.music.common.activity.StaticHtmlActivity$a
            r0.<init>(r1)
            r2.setWebViewClient(r0)
            android.content.Intent r2 = r1.getIntent()
            android.os.Bundle r2 = r2.getExtras()
            if (r2 == 0) goto L60
            r0 = 2132017154(0x7f140002, float:1.9672578E38)
            java.lang.String r0 = r1.getString(r0)
            java.lang.String r2 = r2.getString(r0)
            r1.f41289r0 = r2
        L60:
            return
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(android.view.Menu r3) {
            r2 = this;
            java.lang.String r0 = r2.f41289r0
            java.lang.String r1 = "detail_page_feedback"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L14
            android.view.MenuInflater r0 = r2.getMenuInflater()
            r1 = 2131689491(0x7f0f0013, float:1.9007999E38)
            r0.inflate(r1, r3)
        L14:
            boolean r2 = super.onCreateOptionsMenu(r3)
            return r2
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(android.view.MenuItem r3) {
            r2 = this;
            int r0 = r3.getItemId()
            r1 = 16908332(0x102002c, float:2.3877352E-38)
            if (r0 != r1) goto Ld
            r2.finish()
            goto L2b
        Ld:
            int r3 = r3.getItemId()
            r0 = 2131363952(0x7f0a0870, float:1.8347727E38)
            if (r3 != r0) goto L2b
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.VIEW"
            r3.<init>(r0)
            java.lang.String r0 = r2.f41286o0
            android.net.Uri r0 = android.net.Uri.parse(r0)
            r3.setData(r0)
            r2.startActivity(r3)
            r2 = 1
            return r2
        L2b:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStart() {
            r6 = this;
            r0 = 1
            super.onStart()
            r1 = 2131364595(0x7f0a0af3, float:1.8349032E38)
            android.view.View r1 = r6.findViewById(r1)
            androidx.appcompat.widget.Toolbar r1 = (androidx.appcompat.widget.Toolbar) r1
            k.f r2 = r6.O()
            k.h r2 = (p212k.h) r2
            java.lang.Object r3 = r2.f61600k
            boolean r4 = r3 instanceof android.app.Activity
            if (r4 != 0) goto L1a
            goto L54
        L1a:
            r2.G()
            k.a r4 = r2.f61580L
            boolean r5 = r4 instanceof p212k.y
            if (r5 != 0) goto L209
            r5 = 0
            r2.f61581M = r5
            if (r4 == 0) goto L2b
            r4.h()
        L2b:
            r2.f61580L = r5
            if (r1 == 0) goto L4d
            k.v r4 = new k.v
            if (r3 == 0) goto L3a
            android.app.Activity r3 = (android.app.Activity) r3
            java.lang.CharSequence r3 = r3.getTitle()
            goto L3c
        L3a:
            java.lang.CharSequence r3 = r2.f61582Q
        L3c:
            k.h$h r5 = r2.f61616y
            r4.<init>(r1, r3, r5)
            r2.f61580L = r4
            k.h$h r3 = r2.f61616y
            k.v$e r4 = r4.f61675c
            r3.f61625b = r4
            r1.setBackInvokedCallbackEnabled(r0)
            goto L51
        L4d:
            k.h$h r1 = r2.f61616y
            r1.f61625b = r5
        L51:
            r2.h()
        L54:
            k.a r1 = r6.P()
            r6.f41287p0 = r1
            r1.o(r0)
            k.a r1 = r6.f41287p0
            r1.m(r0)
            k.a r1 = r6.f41287p0
            r1.p()
            java.lang.Boolean r1 = r6.f41290s0
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L208
            java.lang.String r1 = r6.f41289r0
            r1.getClass()
            r2 = 2132018510(0x7f14054e, float:1.9675329E38)
            r3 = 2132019051(0x7f14076b, float:1.9676426E38)
            r4 = -1
            int r5 = r1.hashCode()
            switch(r5) {
                case -1923983402: goto Lcf;
                case -1689892090: goto Lc6;
                case -1512980089: goto Lbb;
                case -1451077878: goto Lb0;
                case -1153695622: goto La5;
                case 120959943: goto L9a;
                case 562426738: goto L8f;
                case 1023927609: goto L84;
                default: goto L82;
            }
        L82:
            r0 = r4
            goto Ld9
        L84:
            java.lang.String r0 = "detail_page_privacy_apple_id"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8d
            goto L82
        L8d:
            r0 = 7
            goto Ld9
        L8f:
            java.lang.String r0 = "cancel_sub_info"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L98
            goto L82
        L98:
            r0 = 6
            goto Ld9
        L9a:
            java.lang.String r0 = "detail_page_feedback"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto La3
            goto L82
        La3:
            r0 = 5
            goto Ld9
        La5:
            java.lang.String r0 = "familyLearnMoreURL"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lae
            goto L82
        Lae:
            r0 = 4
            goto Ld9
        Lb0:
            java.lang.String r0 = "detail_page_acknowledgments"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lb9
            goto L82
        Lb9:
            r0 = 3
            goto Ld9
        Lbb:
            java.lang.String r0 = "transferChildLearnMoreURL"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lc4
            goto L82
        Lc4:
            r0 = 2
            goto Ld9
        Lc6:
            java.lang.String r5 = "detail_page_privacy"
            boolean r1 = r1.equals(r5)
            if (r1 != 0) goto Ld9
            goto L82
        Lcf:
            java.lang.String r0 = "detail_page_tos"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Ld8
            goto L82
        Ld8:
            r0 = 0
        Ld9:
            switch(r0) {
                case 0: goto L159;
                case 1: goto L145;
                case 2: goto L12a;
                case 3: goto L118;
                case 4: goto L12a;
                case 5: goto L106;
                case 6: goto Lf2;
                case 7: goto Lde;
                default: goto Ldc;
            }
        Ldc:
            goto L208
        Lde:
            java.lang.String r0 = r6.getString(r3)
            r6.t0(r0)
            r0 = 2132019234(0x7f140822, float:1.9676797E38)
            java.lang.String r0 = r6.getString(r0)
            android.webkit.WebView r6 = r6.f41288q0
            r6.loadUrl(r0)
            return
        Lf2:
            java.lang.String r0 = r6.getString(r2)
            r6.t0(r0)
            android.webkit.WebView r0 = r6.f41288q0
            r1 = 2132017820(0x7f14029c, float:1.967393E38)
            java.lang.String r6 = r6.getString(r1)
            r0.loadUrl(r6)
            return
        L106:
            r0 = 2132018527(0x7f14055f, float:1.9675363E38)
            java.lang.String r0 = r6.getString(r0)
            r6.t0(r0)
            android.webkit.WebView r0 = r6.f41288q0
            java.lang.String r6 = r6.f41286o0
            r0.loadUrl(r6)
            return
        L118:
            r0 = 2132017503(0x7f14015f, float:1.9673286E38)
            java.lang.String r0 = r6.getString(r0)
            r6.t0(r0)
            android.webkit.WebView r6 = r6.f41288q0
            java.lang.String r0 = "file:///android_asset/acknowledgements.html"
            r6.loadUrl(r0)
            return
        L12a:
            java.lang.String r0 = r6.getString(r2)
            r6.t0(r0)
            android.content.Intent r0 = r6.getIntent()
            android.os.Bundle r0 = r0.getExtras()
            java.lang.String r1 = "key_webview_url"
            java.lang.String r0 = r0.getString(r1)
            android.webkit.WebView r6 = r6.f41288q0
            r6.loadUrl(r0)
            return
        L145:
            java.lang.String r0 = r6.getString(r3)
            r6.t0(r0)
            r0 = 2132019235(0x7f140823, float:1.96768E38)
            java.lang.String r0 = r6.getString(r0)
            android.webkit.WebView r6 = r6.f41288q0
            r6.loadUrl(r0)
            return
        L159:
            r0 = 2132019996(0x7f140b1c, float:1.9678343E38)
            java.lang.String r0 = r6.getString(r0)
            r6.t0(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "tcs_applemusic_"
            r0.<init>(r1)
            java.util.Locale r2 = java.util.Locale.getDefault()
            java.lang.String r2 = r2.getLanguage()
            r0.append(r2)
            java.lang.String r2 = "_"
            r0.append(r2)
            java.util.Locale r2 = java.util.Locale.getDefault()
            java.lang.String r2 = r2.getCountry()
            r0.append(r2)
            java.lang.String r2 = ".html"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r1)
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r1 = r1.getLanguage()
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = r3.toString()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "file:///android_asset/tcs_applemusic_"
            r3.<init>(r4)
            java.util.Locale r4 = java.util.Locale.ENGLISH
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            android.content.res.AssetManager r3 = r6.getAssets()     // Catch: java.io.IOException -> L1e0
            java.lang.String r4 = ""
            java.lang.String[] r3 = r3.list(r4)     // Catch: java.io.IOException -> L1e0
            java.util.List r3 = java.util.Arrays.asList(r3)     // Catch: java.io.IOException -> L1e0
            boolean r4 = r3.contains(r0)     // Catch: java.io.IOException -> L1e0
            java.lang.String r5 = "file:///android_asset/"
            if (r4 == 0) goto L1e2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L1e0
            r1.<init>(r5)     // Catch: java.io.IOException -> L1e0
            r1.append(r0)     // Catch: java.io.IOException -> L1e0
            java.lang.String r0 = r1.toString()     // Catch: java.io.IOException -> L1e0
            android.webkit.WebView r6 = r6.f41288q0     // Catch: java.lang.Exception -> L208
            r6.loadUrl(r0)     // Catch: java.lang.Exception -> L208
            goto L208
        L1e0:
            r0 = move-exception
            goto L200
        L1e2:
            boolean r0 = r3.contains(r1)     // Catch: java.io.IOException -> L1e0
            if (r0 == 0) goto L1fa
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L1e0
            r0.<init>(r5)     // Catch: java.io.IOException -> L1e0
            r0.append(r1)     // Catch: java.io.IOException -> L1e0
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L1e0
            android.webkit.WebView r6 = r6.f41288q0     // Catch: java.lang.Exception -> L208
            r6.loadUrl(r0)     // Catch: java.lang.Exception -> L208
            goto L208
        L1fa:
            android.webkit.WebView r6 = r6.f41288q0     // Catch: java.lang.Exception -> L208
            r6.loadUrl(r2)     // Catch: java.lang.Exception -> L208
            goto L208
        L200:
            android.webkit.WebView r6 = r6.f41288q0     // Catch: java.lang.Exception -> L205
            r6.loadUrl(r2)     // Catch: java.lang.Exception -> L205
        L205:
            r0.printStackTrace()
        L208:
            return
        L209:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead."
            r6.<init>(r0)
            throw r6
    }

    public final void t0(java.lang.String r3) {
            r2 = this;
            k.a r0 = r2.f41287p0
            r1 = 0
            r0.o(r1)
            k.a r0 = r2.f41287p0
            r0.v()
            r0 = 2131364595(0x7f0a0af3, float:1.8349032E38)
            android.view.View r2 = r2.findViewById(r0)
            androidx.appcompat.widget.Toolbar r2 = (androidx.appcompat.widget.Toolbar) r2
            r0 = 2131363657(0x7f0a0749, float:1.834713E38)
            android.view.View r2 = r2.findViewById(r0)
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r2.setText(r3)
            return
    }
}
