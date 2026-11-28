package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class D extends androidx.fragment.app.DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Di.s f40061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f40062b;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.widget.EditText f40063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.D f40064b;

        public a(com.apple.android.music.commerce.fragments.D r1, android.widget.EditText r2) {
                r0 = this;
                r0.<init>()
                r0.f40064b = r1
                r0.f40063a = r2
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r3) {
                r2 = this;
                android.widget.EditText r3 = r2.f40063a
                android.text.Editable r3 = r3.getText()
                java.lang.String r3 = r3.toString()
                com.apple.android.music.commerce.fragments.D r2 = r2.f40064b
                r2.f40062b = r3
                if (r3 == 0) goto L58
                java.lang.String r3 = "^[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$"
                java.util.regex.Pattern r3 = java.util.regex.Pattern.compile(r3)
                java.lang.String r0 = r2.f40062b
                java.util.regex.Matcher r3 = r3.matcher(r0)
                boolean r3 = r3.matches()
                if (r3 == 0) goto L58
                Di.s r3 = r2.f40061a
                java.lang.String r2 = r2.f40062b
                r3.getClass()
                java.lang.String r0 = "email"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "javascript:Android.sendEmail('"
                r0.<init>(r1)
                r0.append(r2)
                java.lang.String r2 = "')"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                java.lang.Object r3 = r3.f2952b
                com.apple.android.music.commerce.fragments.StorePageFragment r3 = (com.apple.android.music.commerce.fragments.StorePageFragment) r3
                G7.e r0 = r3.f40137c
                if (r0 == 0) goto L4c
                r0.loadUrl(r2)
            L4c:
                com.apple.android.music.commerce.fragments.D r2 = r3.f40140f
                if (r2 == 0) goto L53
                r3 = 0
                r2.f40061a = r3
            L53:
                if (r2 == 0) goto L58
                com.apple.android.music.utils.ExtensionsKt.w(r2)
            L58:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.D f40065a;

        public b(com.apple.android.music.commerce.fragments.D r1) {
                r0 = this;
                r0.<init>()
                r0.f40065a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                com.apple.android.music.commerce.fragments.D r0 = r0.f40065a
                Di.s r0 = r0.f40061a
                java.lang.Object r0 = r0.f2952b
                com.apple.android.music.commerce.fragments.StorePageFragment r0 = (com.apple.android.music.commerce.fragments.StorePageFragment) r0
                com.apple.android.music.commerce.fragments.D r0 = r0.f40140f
                if (r0 == 0) goto Lf
                r1 = 0
                r0.f40061a = r1
            Lf:
                if (r0 == 0) goto L14
                com.apple.android.music.utils.ExtensionsKt.w(r0)
            L14:
                return
        }
    }

    public D() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r1, android.view.ViewGroup r2, android.os.Bundle r3) {
            r0 = this;
            android.app.Dialog r0 = r0.getDialog()
            android.view.Window r0 = r0.getWindow()
            r3 = 1
            r0.requestFeature(r3)
            r0 = 2131559004(0x7f0d025c, float:1.874334E38)
            android.view.View r0 = r1.inflate(r0, r2, r3)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            return r0
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            super.onViewCreated(r3, r4)
            java.lang.String r4 = ""
            r2.f40062b = r4
            r4 = 2131364274(0x7f0a09b2, float:1.834838E38)
            android.view.View r4 = r3.findViewById(r4)
            android.widget.EditText r4 = (android.widget.EditText) r4
            r0 = 2131364273(0x7f0a09b1, float:1.8348378E38)
            android.view.View r0 = r3.findViewById(r0)
            com.apple.android.music.common.views.CustomTextButton r0 = (com.apple.android.music.common.views.CustomTextButton) r0
            com.apple.android.music.commerce.fragments.D$a r1 = new com.apple.android.music.commerce.fragments.D$a
            r1.<init>(r2, r4)
            r0.setOnClickListener(r1)
            r4 = 2131362235(0x7f0a01bb, float:1.8344245E38)
            android.view.View r3 = r3.findViewById(r4)
            com.apple.android.music.common.views.CustomTextButton r3 = (com.apple.android.music.common.views.CustomTextButton) r3
            com.apple.android.music.commerce.fragments.D$b r4 = new com.apple.android.music.commerce.fragments.D$b
            r4.<init>(r2)
            r3.setOnClickListener(r4)
            return
    }
}
