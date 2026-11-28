package com.apple.android.music.sdk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/sdk/ApproveAccessFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ApproveAccessFragment extends androidx.fragment.app.DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f48720a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p089e.t {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.sdk.ApproveAccessFragment f48721d;

        public a(com.apple.android.music.sdk.ApproveAccessFragment r1) {
                r0 = this;
                r0.f48721d = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p089e.t
        public final void b() {
                r1 = this;
                com.apple.android.music.sdk.ApproveAccessFragment r1 = r1.f48721d
                r0 = 0
                r1.d1(r0)
                return
        }
    }

    public ApproveAccessFragment() {
            r1 = this;
            r0 = 2131558440(0x7f0d0028, float:1.8742196E38)
            r1.<init>(r0)
            return
    }

    public final void d1(boolean r4) {
            r3 = this;
            boolean r0 = r3.f48720a
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r3.f48720a = r0
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "consent_granted"
            r1.<init>(r2, r4)
            kotlin.Pair[] r4 = new kotlin.Pair[]{r1}
            android.os.Bundle r4 = p352r2.c.a(r4)
            java.lang.String r1 = "sdk_approve_access_consent"
            p221k8.V.d(r4, r3, r1)
            O4.w r3 = E1.M.g(r3)
            R4.m r3 = r3.f14735b
            r4 = 2131364207(0x7f0a096f, float:1.8348245E38)
            r3.l(r4, r0)
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            r2 = 2132082719(0x7f15001f, float:1.980556E38)
            r0 = 0
            r1.setStyle(r0, r2)
            r1.setCancelable(r0)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r7, android.os.Bundle r8) {
            r6 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r7, r0)
            super.onViewCreated(r7, r8)
            android.os.Bundle r8 = r6.getArguments()
            java.lang.String r0 = "sdk_app_package"
            r1 = 0
            r2 = 1
            java.lang.String r3 = ""
            if (r8 == 0) goto L67
            java.lang.String r4 = "intent_key_bundle_extra"
            boolean r5 = r8.containsKey(r4)
            if (r5 != r2) goto L67
            java.io.Serializable r8 = r8.getSerializable(r4)
            boolean r4 = r8 instanceof java.util.HashMap
            if (r4 == 0) goto L27
            java.util.HashMap r8 = (java.util.HashMap) r8
            goto L28
        L27:
            r8 = r1
        L28:
            if (r8 == 0) goto L32
            java.lang.Object r8 = r8.get(r0)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 != 0) goto L33
        L32:
            r8 = r3
        L33:
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            android.content.Context r4 = r6.requireContext()
            android.content.Context r4 = r4.getApplicationContext()
            java.lang.String r5 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            r0.getClass()
            android.content.pm.PackageManager r0 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L62
            r5 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo(r8, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L62
            java.lang.String r5 = "getApplicationInfo(...)"
            kotlin.jvm.internal.l.f(r0, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L62
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L62
            java.lang.CharSequence r0 = r4.getApplicationLabel(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L62
            java.lang.String r4 = "getApplicationLabel(...)"
            kotlin.jvm.internal.l.f(r0, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L62
            r3 = r0
        L62:
            java.lang.String r0 = r3.toString()
            goto L7e
        L67:
            if (r8 == 0) goto L6f
            java.lang.String r0 = r8.getString(r0)
            if (r0 != 0) goto L70
        L6f:
            r0 = r3
        L70:
            if (r8 == 0) goto L7c
            java.lang.String r4 = "sdk_app_name"
            java.lang.String r8 = r8.getString(r4)
            if (r8 != 0) goto L7b
            goto L7c
        L7b:
            r3 = r8
        L7c:
            r8 = r0
            r0 = r3
        L7e:
            android.content.Context r3 = r6.requireContext()
            r4 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r3 = r3.getColor(r4)
            r4 = 16777215(0xffffff, float:2.3509886E-38)
            r3 = r3 & r4
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r3, r2)
            java.lang.String r3 = "#%06X"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            java.lang.String r0 = android.text.TextUtils.htmlEncode(r0)
            java.lang.String r3 = "<b><font color='"
            java.lang.String r4 = "'>"
            java.lang.String r5 = "</font></b>"
            java.lang.String r0 = J3.C1344j.e(r3, r2, r4, r0, r5)
            r2 = 2131361833(0x7f0a0029, float:1.834343E38)
            android.view.View r2 = r7.findViewById(r2)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r3 = 2132017635(0x7f1401e3, float:1.9673554E38)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r0 = r6.getString(r3, r0)
            android.text.Spanned r0 = android.text.Html.fromHtml(r0)
            r2.setText(r0)
            r0 = 2131362008(0x7f0a00d8, float:1.8343784E38)
            android.view.View r0 = r7.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            int r2 = r8.length()
            if (r2 != 0) goto Ld8
            goto Le4
        Ld8:
            android.content.Context r2 = r6.requireContext()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Le4
            android.content.pm.PackageManager r2 = r2.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Le4
            android.graphics.drawable.Drawable r1 = r2.getApplicationIcon(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Le4
        Le4:
            r0.setImageDrawable(r1)
            r8 = 2131362167(0x7f0a0177, float:1.8344107E38)
            android.view.View r8 = r7.findViewById(r8)
            android.widget.Button r8 = (android.widget.Button) r8
            Ca.a r0 = new Ca.a
            r1 = 0
            r0.<init>(r6, r1)
            r8.setOnClickListener(r0)
            r8 = 2131362404(0x7f0a0264, float:1.8344588E38)
            android.view.View r7 = r7.findViewById(r8)
            Ca.b r8 = new Ca.b
            r0 = 0
            r8.<init>(r6, r0)
            r7.setOnClickListener(r8)
            e.m r7 = r6.requireComponentDialog()
            e.y r7 = r7.f57035c
            androidx.lifecycle.C r8 = r6.getViewLifecycleOwner()
            java.lang.String r0 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r8, r0)
            com.apple.android.music.sdk.ApproveAccessFragment$a r0 = new com.apple.android.music.sdk.ApproveAccessFragment$a
            r0.<init>(r6)
            r7.a(r8, r0)
            return
    }
}
