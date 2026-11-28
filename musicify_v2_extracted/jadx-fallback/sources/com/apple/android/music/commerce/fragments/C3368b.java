package com.apple.android.music.commerce.fragments;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3368b extends androidx.fragment.app.DialogFragment {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f40215b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.content.DialogInterface.OnDismissListener f40216a;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.C3368b.d f40217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.C3368b f40218b;

        public a(com.apple.android.music.commerce.fragments.C3368b r1, com.apple.android.music.commerce.fragments.C3368b.d r2) {
                r0 = this;
                r0.<init>()
                r0.f40218b = r1
                r0.f40217a = r2
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r2) {
                r1 = this;
                com.apple.android.music.commerce.fragments.b$d r0 = r1.f40217a
                android.view.View$OnClickListener r0 = r0.f40230b
                if (r0 == 0) goto L9
                r0.onClick(r2)
            L9:
                com.apple.android.music.commerce.fragments.b r1 = r1.f40218b
                com.apple.android.music.utils.ExtensionsKt.w(r1)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewTreeObserverOnPreDrawListenerC0485b implements android.view.ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.widget.LinearLayout f40219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.widget.LinearLayout.LayoutParams f40220b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.widget.LinearLayout.LayoutParams f40221c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.C3368b f40222d;

        public ViewTreeObserverOnPreDrawListenerC0485b(com.apple.android.music.commerce.fragments.C3368b r1, android.widget.LinearLayout r2, android.widget.LinearLayout.LayoutParams r3, android.widget.LinearLayout.LayoutParams r4) {
                r0 = this;
                r0.<init>()
                r0.f40222d = r1
                r0.f40219a = r2
                r0.f40220b = r3
                r0.f40221c = r4
                return
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
                r6 = this;
                r0 = 1
                r1 = 0
                r2 = r1
            L3:
                android.widget.LinearLayout r3 = r6.f40219a
                int r4 = r3.getChildCount()
                if (r2 >= r4) goto L3f
                android.view.View r4 = r3.getChildAt(r2)
                com.apple.android.music.common.views.CustomTextButton r4 = (com.apple.android.music.common.views.CustomTextButton) r4
                int r4 = r4.getLineCount()
                if (r4 <= r0) goto L3d
                r3.setOrientation(r0)
                com.apple.android.music.commerce.fragments.b r2 = r6.f40222d
                android.widget.LinearLayout$LayoutParams r4 = r6.f40220b
                int r5 = r3.getOrientation()
                if (r5 != 0) goto L34
                android.content.res.Resources r1 = r2.getResources()
                r5 = 2131166629(0x7f0705a5, float:1.7947509E38)
                float r1 = r1.getDimension(r5)
                int r1 = (int) r1
                r4.setMarginStart(r1)
                goto L37
            L34:
                r4.setMargins(r1, r1, r1, r1)
            L37:
                android.widget.LinearLayout$LayoutParams r6 = r6.f40221c
                r2.d1(r3, r6)
                return r0
            L3d:
                int r2 = r2 + r0
                goto L3
            L3f:
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f40223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f40224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.util.ArrayList<com.apple.android.music.commerce.fragments.C3368b.d> f40225c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f40226d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public android.content.DialogInterface.OnDismissListener f40227e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public com.apple.android.music.commerce.fragments.C3368b.e f40228f;

        public c() {
                r1 = this;
                r1.<init>()
                r0 = 1
                r1.f40226d = r0
                com.apple.android.music.commerce.fragments.b$e r0 = com.apple.android.music.commerce.fragments.C3368b.e.HORIZONTAL
                r1.f40228f = r0
                return
        }

        public com.apple.android.music.commerce.fragments.C3368b a() {
                r0 = this;
                com.apple.android.music.commerce.fragments.b r0 = com.apple.android.music.commerce.fragments.C3368b.e1(r0)
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<com.apple.android.music.commerce.fragments.C3368b.d> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f40229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.view.View.OnClickListener f40230b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.Integer f40231c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f40232d;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.Creator<com.apple.android.music.commerce.fragments.C3368b.d> {
            @Override // android.os.Parcelable.Creator
            public final com.apple.android.music.commerce.fragments.C3368b.d createFromParcel(android.os.Parcel r3) {
                    r2 = this;
                    com.apple.android.music.commerce.fragments.b$d r2 = new com.apple.android.music.commerce.fragments.b$d
                    r2.<init>()
                    r0 = 0
                    r2.f40231c = r0
                    r0 = 1
                    r2.f40232d = r0
                    java.lang.String r1 = r3.readString()
                    r2.f40229a = r1
                    byte r1 = r3.readByte()
                    if (r1 != r0) goto L21
                    int r3 = r3.readInt()
                    java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                    r2.f40231c = r3
                L21:
                    return r2
            }

            @Override // android.os.Parcelable.Creator
            public final com.apple.android.music.commerce.fragments.C3368b.d[] newArray(int r1) {
                    r0 = this;
                    com.apple.android.music.commerce.fragments.b$d[] r0 = new com.apple.android.music.commerce.fragments.C3368b.d[r1]
                    return r0
            }
        }

        static {
                com.apple.android.music.commerce.fragments.b$d$a r0 = new com.apple.android.music.commerce.fragments.b$d$a
                r0.<init>()
                com.apple.android.music.commerce.fragments.C3368b.d.CREATOR = r0
                return
        }

        public d(java.lang.String r2, android.view.View.OnClickListener r3) {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f40231c = r0
                r0 = 1
                r1.f40232d = r0
                r1.f40229a = r2
                r1.f40230b = r3
                return
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                java.lang.String r2 = r0.f40229a
                r1.writeString(r2)
                java.lang.Integer r2 = r0.f40231c
                if (r2 == 0) goto L17
                r2 = 1
                r1.writeByte(r2)
                java.lang.Integer r0 = r0.f40231c
                int r0 = r0.intValue()
                r1.writeInt(r0)
                return
            L17:
                r0 = 0
                r1.writeByte(r0)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum e extends java.lang.Enum<com.apple.android.music.commerce.fragments.C3368b.e> {
        private static final /* synthetic */ com.apple.android.music.commerce.fragments.C3368b.e[] $VALUES = null;
        public static final com.apple.android.music.commerce.fragments.C3368b.e HORIZONTAL = null;
        public static final com.apple.android.music.commerce.fragments.C3368b.e VERTICAL = null;

        static {
                com.apple.android.music.commerce.fragments.b$e r0 = new com.apple.android.music.commerce.fragments.b$e
                java.lang.String r1 = "HORIZONTAL"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.commerce.fragments.C3368b.e.HORIZONTAL = r0
                com.apple.android.music.commerce.fragments.b$e r1 = new com.apple.android.music.commerce.fragments.b$e
                java.lang.String r2 = "VERTICAL"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.commerce.fragments.C3368b.e.VERTICAL = r1
                com.apple.android.music.commerce.fragments.b$e[] r0 = new com.apple.android.music.commerce.fragments.C3368b.e[]{r0, r1}
                com.apple.android.music.commerce.fragments.C3368b.e.$VALUES = r0
                return
        }

        public e() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.commerce.fragments.C3368b.e valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.commerce.fragments.b$e> r0 = com.apple.android.music.commerce.fragments.C3368b.e.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.commerce.fragments.b$e r1 = (com.apple.android.music.commerce.fragments.C3368b.e) r1
                return r1
        }

        public static com.apple.android.music.commerce.fragments.C3368b.e[] values() {
                com.apple.android.music.commerce.fragments.b$e[] r0 = com.apple.android.music.commerce.fragments.C3368b.e.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.commerce.fragments.b$e[] r0 = (com.apple.android.music.commerce.fragments.C3368b.e[]) r0
                return r0
        }
    }

    public C3368b() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.apple.android.music.commerce.fragments.C3368b e1(com.apple.android.music.commerce.fragments.C3368b.c r4) {
            com.apple.android.music.commerce.fragments.b r0 = new com.apple.android.music.commerce.fragments.b
            r0.<init>()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r2 = r4.f40223a
            java.lang.String r3 = "dialog_title"
            r1.putString(r3, r2)
            java.lang.String r2 = r4.f40224b
            java.lang.String r3 = "dialog_message"
            r1.putString(r3, r2)
            java.util.ArrayList<com.apple.android.music.commerce.fragments.b$d> r2 = r4.f40225c
            java.lang.String r3 = "dialog_buttons"
            r1.putParcelableArrayList(r3, r2)
            com.apple.android.music.commerce.fragments.b$e r2 = r4.f40228f
            int r2 = r2.ordinal()
            java.lang.String r3 = "dialog_display_position"
            r1.putInt(r3, r2)
            boolean r2 = r4.f40226d
            java.lang.String r3 = "dialog_cancelable"
            r1.putBoolean(r3, r2)
            java.lang.String r2 = "dialog_buttons_start_align"
            r3 = 0
            r1.putBoolean(r2, r3)
            r0.setArguments(r1)
            boolean r1 = r4.f40226d
            r0.setCancelable(r1)
            android.content.DialogInterface$OnDismissListener r4 = r4.f40227e
            r0.f40216a = r4
            return r0
    }

    public final void d1(android.widget.LinearLayout r2, android.widget.LinearLayout.LayoutParams r3) {
            r1 = this;
            int r2 = r2.getOrientation()
            r0 = 2131166629(0x7f0705a5, float:1.7947509E38)
            if (r2 != 0) goto L16
            android.content.res.Resources r1 = r1.getResources()
            float r1 = r1.getDimension(r0)
            int r1 = (int) r1
            r3.setMarginStart(r1)
            return
        L16:
            android.content.res.Resources r1 = r1.getResources()
            float r1 = r1.getDimension(r0)
            int r1 = (int) r1
            r2 = 0
            r3.setMargins(r2, r1, r2, r2)
            return
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(android.content.DialogInterface r1) {
            r0 = this;
            super.onCancel(r1)
            android.content.DialogInterface$OnDismissListener r0 = r0.f40216a
            if (r0 == 0) goto La
            r0.onDismiss(r1)
        La:
            return
    }

    @Override // androidx.fragment.app.DialogFragment
    public final android.app.Dialog onCreateDialog(android.os.Bundle r25) {
            r24 = this;
            r0 = r24
            android.os.Bundle r1 = r0.getArguments()
            android.app.Dialog r2 = new android.app.Dialog
            androidx.fragment.app.t r3 = r0.getActivity()
            r2.<init>(r3)
            android.view.Window r3 = r2.getWindow()
            r4 = 1
            r3.requestFeature(r4)
            r3 = 2131558895(0x7f0d01ef, float:1.8743119E38)
            r2.setContentView(r3)
            java.lang.String r3 = "dialog_cancelable"
            boolean r3 = r1.getBoolean(r3)
            r2.setCanceledOnTouchOutside(r3)
            r3 = 2131364567(0x7f0a0ad7, float:1.8348975E38)
            android.view.View r3 = r2.findViewById(r3)
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            java.lang.String r5 = "dialog_title"
            java.lang.String r5 = r1.getString(r5)
            r6 = 8
            if (r5 == 0) goto L43
            boolean r7 = r5.isEmpty()
            if (r7 != 0) goto L43
            r3.setText(r5)
            goto L46
        L43:
            r3.setVisibility(r6)
        L46:
            r3 = 2131363702(0x7f0a0776, float:1.834722E38)
            android.view.View r3 = r2.findViewById(r3)
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            android.text.method.ScrollingMovementMethod r5 = new android.text.method.ScrollingMovementMethod
            r5.<init>()
            r3.setMovementMethod(r5)
            java.lang.String r5 = "dialog_message"
            java.lang.String r7 = r1.getString(r5)
            if (r7 == 0) goto L69
            boolean r8 = r7.isEmpty()
            if (r8 != 0) goto L69
            r3.setText(r7)
            goto L6c
        L69:
            r3.setVisibility(r6)
        L6c:
            java.lang.String r5 = r1.getString(r5)
            r3.setText(r5)
            r3 = 2131362226(0x7f0a01b2, float:1.8344227E38)
            android.view.View r3 = r2.findViewById(r3)
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            java.lang.String r5 = "dialog_display_position"
            int r5 = r1.getInt(r5)
            com.apple.android.music.commerce.fragments.b$e r7 = com.apple.android.music.commerce.fragments.C3368b.e.HORIZONTAL
            int r7 = r7.ordinal()
            if (r5 != r7) goto L8c
            r5 = 0
            goto L8d
        L8c:
            r5 = r4
        L8d:
            r3.setOrientation(r5)
            java.lang.String r5 = "dialog_buttons_start_align"
            boolean r7 = r1.getBoolean(r5)
            if (r7 != r4) goto L9c
            r7 = 8388611(0x800003, float:1.1754948E-38)
            goto L9f
        L9c:
            r7 = 8388613(0x800005, float:1.175495E-38)
        L9f:
            r3.setGravity(r7)
            java.lang.String r7 = "dialog_buttons"
            java.util.ArrayList r7 = r1.getParcelableArrayList(r7)
            r11 = 0
            if (r7 != 0) goto Lbf
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r4)
            com.apple.android.music.commerce.fragments.b$d r12 = new com.apple.android.music.commerce.fragments.b$d
            r13 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r13 = r0.getString(r13)
            r12.<init>(r13, r11)
            r7.add(r12)
        Lbf:
            android.widget.LinearLayout$LayoutParams r12 = new android.widget.LinearLayout$LayoutParams
            r13 = -2
            r12.<init>(r13, r13)
            android.widget.LinearLayout$LayoutParams r14 = new android.widget.LinearLayout$LayoutParams
            r14.<init>(r13, r13)
            r13 = 1090519040(0x41000000, float:8.0)
            android.content.Context r15 = r0.getContext()
            float r13 = com.apple.android.music.utils.f1.b(r13, r15)
            int r13 = (int) r13
            r15 = 0
        Ld6:
            int r9 = r7.size()
            if (r15 >= r9) goto L18a
            java.lang.Object r9 = r7.get(r15)
            com.apple.android.music.commerce.fragments.b$d r9 = (com.apple.android.music.commerce.fragments.C3368b.d) r9
            com.apple.android.music.common.views.CustomTextButton r10 = new com.apple.android.music.common.views.CustomTextButton
            androidx.fragment.app.t r6 = r0.getActivity()
            r10.<init>(r6)
            boolean r6 = r9.f40232d
            if (r6 != 0) goto Lf6
            r6 = 2132083109(0x7f1501a5, float:1.9806351E38)
            r10.setTextAppearance(r6)
            goto Lfc
        Lf6:
            r6 = 2132083108(0x7f1501a4, float:1.980635E38)
            r10.setTextAppearance(r6)
        Lfc:
            boolean r6 = r9.f40232d
            java.lang.String r8 = r9.f40229a
            if (r6 == 0) goto L106
            java.lang.String r8 = r8.toUpperCase()
        L106:
            r10.setText(r8)
            java.lang.Integer r6 = r9.f40231c
            if (r6 == 0) goto L114
            int r6 = r6.intValue()
            r10.setTextColor(r6)
        L114:
            boolean r6 = r1.getBoolean(r5)
            if (r6 != r4) goto L11e
            r6 = 8388611(0x800003, float:1.1754948E-38)
            goto L121
        L11e:
            r6 = 8388613(0x800005, float:1.175495E-38)
        L121:
            r10.setGravity(r6)
            g8.a r16 = new g8.a
            float r6 = r10.getTextSize()
            android.content.Context r8 = r10.getContext()
            float r6 = com.apple.android.music.utils.f1.c(r6, r8)
            r23 = r5
            r4 = 4294967296(0x100000000, double:2.121995791E-314)
            long r17 = O1.q.p(r4, r6)
            r19 = 2131296287(0x7f09001f, float:1.8210486E38)
            r21 = 0
            r20 = 28
            r16.<init>(r17, r19, r20, r21)
            r4 = r16
            r5 = 8
            r6 = 0
            com.apple.android.music.utils.i1.q(r10, r11, r4, r6, r5)
            com.apple.android.music.commerce.fragments.b$a r4 = new com.apple.android.music.commerce.fragments.b$a
            r4.<init>(r0, r9)
            r10.setOnClickListener(r4)
            if (r15 != 0) goto L178
            int r4 = r3.getOrientation()
            if (r4 != 0) goto L170
            android.content.res.Resources r4 = r0.getResources()
            r6 = 2131166629(0x7f0705a5, float:1.7947509E38)
            float r4 = r4.getDimension(r6)
            int r4 = (int) r4
            r12.setMarginStart(r4)
            r6 = 0
            goto L174
        L170:
            r6 = 0
            r12.setMargins(r6, r6, r6, r6)
        L174:
            r3.addView(r10, r12)
            goto L17f
        L178:
            r6 = 0
            r0.d1(r3, r14)
            r3.addView(r10, r14)
        L17f:
            r10.setPadding(r13, r13, r13, r13)
            int r15 = r15 + 1
            r6 = r5
            r5 = r23
            r4 = 1
            goto Ld6
        L18a:
            android.view.Window r1 = r2.getWindow()
            android.view.View r1 = r1.getDecorView()
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            com.apple.android.music.commerce.fragments.b$b r4 = new com.apple.android.music.commerce.fragments.b$b
            r4.<init>(r0, r3, r12, r14)
            r1.addOnPreDrawListener(r4)
            android.view.Window r0 = r2.getWindow()
            android.view.View r0 = r0.getDecorView()
            r0.invalidate()
            return r2
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void show(androidx.fragment.app.G r3, java.lang.String r4) {
            r2 = this;
            r3.getClass()
            androidx.fragment.app.a r0 = new androidx.fragment.app.a
            r0.<init>(r3)
            r3 = 0
            r1 = 1
            r0.d(r3, r2, r4, r1)
            r0.h(r1)
            return
    }
}
