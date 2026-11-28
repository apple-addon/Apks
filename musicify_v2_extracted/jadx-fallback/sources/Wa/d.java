package Wa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LWa/d;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d extends androidx.fragment.app.DialogFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f24836d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Wa.d.b f24837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f24838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p338q8.Bc f24839c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Wa.d f24840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.widget.ImageView f24841b;

        public a(Wa.d r1, android.widget.ImageView r2) {
                r0 = this;
                r0.<init>()
                r0.f24840a = r1
                r0.f24841b = r2
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                Wa.d r2 = r0.f24840a
                java.lang.String r3 = r2.f24838b
                r4 = 0
                java.lang.String r5 = "url"
                if (r3 == 0) goto L3d
                java.lang.String r6 = "Remore Party join url "
                java.lang.String r3 = r6.concat(r3)
                java.lang.String r6 = "d"
                com.google.android.exoplayer2.util.Log.w(r6, r3)
                java.lang.String r3 = r2.f24838b
                if (r3 == 0) goto L39
                int r3 = r3.length()
                if (r3 != 0) goto L22
                return
            L22:
                java.lang.String r2 = r2.f24838b
                if (r2 == 0) goto L35
                int r1 = r1.getMeasuredWidth()
                r3 = 0
                android.graphics.Bitmap r1 = com.apple.android.music.utils.i1.u(r1, r3, r2)
                android.widget.ImageView r0 = r0.f24841b
                r0.setImageBitmap(r1)
                return
            L35:
                kotlin.jvm.internal.l.m(r5)
                throw r4
            L39:
                kotlin.jvm.internal.l.m(r5)
                throw r4
            L3d:
                kotlin.jvm.internal.l.m(r5)
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Z9.a.InterfaceC0318a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.shareplay.SharePlaySessionManagerEpoxyController f24842a;

        public b(com.apple.android.music.shareplay.SharePlaySessionManagerEpoxyController r1) {
                r0 = this;
                r0.<init>()
                r0.f24842a = r1
                return
        }

        @Override // Z9.a.InterfaceC0318a
        public final void a() {
                r0 = this;
                return
        }

        @Override // Z9.a.InterfaceC0318a
        public final void b(p458wc.a[] r2, p458wc.a[] r3) {
                r1 = this;
                java.lang.String r0 = "localParticipants"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "remoteParticipants"
                kotlin.jvm.internal.l.g(r3, r2)
                com.apple.android.music.shareplay.SharePlaySessionManagerEpoxyController r1 = r1.f24842a
                r1.setData(r3)
                return
        }
    }

    public d() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
            r0 = this;
            r0 = 2132083057(0x7f150171, float:1.9806246E38)
            return r0
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
            r4 = this;
            java.lang.String r7 = "inflater"
            kotlin.jvm.internal.l.g(r5, r7)
            q8.W2 r7 = androidx.databinding.g.f30585b
            r0 = 2131560230(0x7f0d0726, float:1.8745826E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r5, r0, r6, r1, r7)
            q8.Bc r5 = (p338q8.Bc) r5
            r4.f24839c = r5
            r6 = 0
            java.lang.String r7 = "binding"
            if (r5 == 0) goto L84
            android.widget.ImageView r5 = r5.f69661a0
            java.lang.String r0 = "qrCode"
            kotlin.jvm.internal.l.f(r5, r0)
            com.apple.android.music.player.X r0 = com.apple.android.music.player.X.a()
            Z9.a r0 = r0.b()
            java.lang.String r0 = r0.e()
            r4.f24838b = r0
            boolean r0 = r5.isLaidOut()
            if (r0 == 0) goto L71
            boolean r0 = r5.isLayoutRequested()
            if (r0 != 0) goto L71
            java.lang.String r0 = r4.f24838b
            java.lang.String r2 = "url"
            if (r0 == 0) goto L6d
            java.lang.String r3 = "Remore Party join url "
            java.lang.String r0 = r3.concat(r0)
            java.lang.String r3 = "d"
            com.google.android.exoplayer2.util.Log.w(r3, r0)
            java.lang.String r0 = r4.f24838b
            if (r0 == 0) goto L69
            int r0 = r0.length()
            if (r0 != 0) goto L55
            goto L79
        L55:
            java.lang.String r0 = r4.f24838b
            if (r0 == 0) goto L65
            int r2 = r5.getMeasuredWidth()
            android.graphics.Bitmap r0 = com.apple.android.music.utils.i1.u(r2, r1, r0)
            r5.setImageBitmap(r0)
            goto L79
        L65:
            kotlin.jvm.internal.l.m(r2)
            throw r6
        L69:
            kotlin.jvm.internal.l.m(r2)
            throw r6
        L6d:
            kotlin.jvm.internal.l.m(r2)
            throw r6
        L71:
            Wa.d$a r0 = new Wa.d$a
            r0.<init>(r4, r5)
            r5.addOnLayoutChangeListener(r0)
        L79:
            q8.Bc r4 = r4.f24839c
            if (r4 == 0) goto L80
            android.view.View r4 = r4.f30564d
            return r4
        L80:
            kotlin.jvm.internal.l.m(r7)
            throw r6
        L84:
            kotlin.jvm.internal.l.m(r7)
            throw r6
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r2 = this;
            super.onDestroyView()
            com.apple.android.music.player.X r0 = com.apple.android.music.player.X.a()
            Z9.a r0 = r0.b()
            Wa.d$b r1 = r2.f24837a
            if (r1 == 0) goto L17
            if (r0 == 0) goto L14
            r0.f(r1)
        L14:
            r0 = 0
            r2.f24837a = r0
        L17:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r3 = this;
            super.onResume()
            android.app.Dialog r0 = r3.getDialog()
            if (r0 == 0) goto L34
            r1 = 0
            r0.setCanceledOnTouchOutside(r1)
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L34
            androidx.fragment.app.t r3 = r3.getActivity()
            boolean r3 = com.apple.android.music.utils.f1.j(r3)
            r2 = -1
            if (r3 == 0) goto L20
            r3 = -2
            goto L21
        L20:
            r3 = r2
        L21:
            r0.setLayout(r3, r2)
            r3 = 80
            r0.setGravity(r3)
            android.view.WindowManager$LayoutParams r3 = r0.getAttributes()
            r3.x = r1
            r3.y = r1
            r0.setAttributes(r3)
        L34:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r6, android.os.Bundle r7) {
            r5 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r6, r0)
            super.onViewCreated(r6, r7)
            q8.Bc r6 = r5.f24839c
            r7 = 0
            java.lang.String r0 = "binding"
            if (r6 == 0) goto L7a
            com.airbnb.epoxy.EpoxyRecyclerView r6 = r6.f69660Z
            java.lang.String r1 = "participantsRecyclerview"
            kotlin.jvm.internal.l.f(r6, r1)
            androidx.recyclerview.widget.LinearLayoutManager r1 = new androidx.recyclerview.widget.LinearLayoutManager
            r5.requireContext()
            r2 = 1
            r1.<init>(r2)
            r1.v1(r2)
            com.apple.android.music.shareplay.SharePlaySessionManagerEpoxyController r2 = new com.apple.android.music.shareplay.SharePlaySessionManagerEpoxyController
            android.content.Context r3 = r5.requireContext()
            java.lang.String r4 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            r2.<init>(r3)
            r6.setLayoutManager(r1)
            r6.setController(r2)
            com.apple.android.music.player.X r6 = com.apple.android.music.player.X.a()
            Z9.a r6 = r6.b()
            Wa.d$b r1 = r5.f24837a
            if (r1 != 0) goto L4c
            Wa.d$b r1 = new Wa.d$b
            r1.<init>(r2)
            r5.f24837a = r1
            r6.a(r1)
        L4c:
            wc.a[] r6 = r6.d()
            r2.setData(r6)
            q8.Bc r6 = r5.f24839c
            if (r6 == 0) goto L76
            Wa.b r1 = new Wa.b
            r2 = 0
            r1.<init>(r5, r2)
            android.widget.LinearLayout r6 = r6.f69662b0
            r6.setOnClickListener(r1)
            q8.Bc r6 = r5.f24839c
            if (r6 == 0) goto L72
            Wa.c r7 = new Wa.c
            r0 = 0
            r7.<init>(r5, r0)
            android.widget.ImageView r5 = r6.f69658X
            r5.setOnClickListener(r7)
            return
        L72:
            kotlin.jvm.internal.l.m(r0)
            throw r7
        L76:
            kotlin.jvm.internal.l.m(r0)
            throw r7
        L7a:
            kotlin.jvm.internal.l.m(r0)
            throw r7
    }
}
