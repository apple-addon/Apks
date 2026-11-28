package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/common/actionsheet/U;", "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;", "<init>", "()V", "b", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class U extends com.apple.android.music.common.actionsheet.ActionSheetDialogFragment {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f40882H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public com.apple.android.music.common.actionsheet.U.a f40883L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public android.support.v4.media.session.MediaControllerCompat f40884M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p338q8.AbstractC6142u5 f40885Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public com.apple.android.music.model.CollectionItemView f40886T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public java.lang.String f40887U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final java.util.List<java.lang.Integer> f40888V;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends android.support.v4.media.session.MediaControllerCompat.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final com.apple.android.music.common.actionsheet.U f40889d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final com.apple.android.music.model.CollectionItemView f40890e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f40891f;

        public a(com.apple.android.music.model.CollectionItemView r1, com.apple.android.music.common.actionsheet.U r2) {
                r0 = this;
                r0.<init>()
                r0.f40889d = r2
                r0.f40890e = r1
                r1 = -1
                r0.f40891f = r1
                return
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.a
        public final void a(android.support.v4.media.MediaMetadataCompat r10) {
                r9 = this;
                java.lang.String r0 = "metadata"
                kotlin.jvm.internal.l.g(r10, r0)
                android.os.Bundle r10 = r10.f29199a
                java.lang.String r0 = "com.apple.android.music.playback.metadata.PERSISTENT_ID"
                r1 = 0
                long r3 = r10.getLong(r0, r1)
                long r5 = r9.f40891f
                r10 = -1
                long r7 = (long) r10
                int r10 = kotlin.jvm.internal.l.i(r5, r7)
                if (r10 != 0) goto L1b
                r9.f40891f = r3
            L1b:
                com.apple.android.music.model.CollectionItemView r10 = r9.f40890e
                r10.getPersistentId()
                int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r0 == 0) goto L40
                long r5 = r10.getPersistentId()
                int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                if (r0 == 0) goto L40
                long r0 = r9.f40891f
                int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                if (r0 == 0) goto L40
                long r0 = r10.getPersistentId()
                int r10 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r10 != 0) goto L3b
                goto L40
            L3b:
                com.apple.android.music.common.actionsheet.U r9 = r9.f40889d
                com.apple.android.music.utils.ExtensionsKt.w(r9)
            L40:
                return
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.a
        public final void b(android.support.v4.media.session.PlaybackStateCompat r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.apple.android.music.common.r {

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public final com.apple.android.music.model.CollectionItemView f40892T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public final com.apple.android.music.common.actionsheet.U f40893U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public final java.lang.String f40894V;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Dh.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.actionsheet.U.b f40895a;

            public a(com.apple.android.music.common.actionsheet.U.b r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f40895a = r1
                    return
            }

            @Override // Dh.e
            public final void accept(java.lang.Object r3) {
                    r2 = this;
                    android.content.Intent r3 = (android.content.Intent) r3
                    java.lang.String r0 = "shareIntent"
                    kotlin.jvm.internal.l.g(r3, r0)
                    com.apple.android.music.common.actionsheet.U$b r2 = r2.f40895a
                    java.lang.String r0 = r2.f40894V
                    android.content.Intent r0 = android.content.Intent.createChooser(r3, r0)
                    r1 = 268435456(0x10000000, float:2.524355E-29)
                    r0.addFlags(r1)
                    com.apple.android.music.common.activity.BaseActivity r1 = r2.K()
                    android.content.pm.PackageManager r1 = r1.getPackageManager()
                    android.content.ComponentName r3 = r3.resolveActivity(r1)
                    if (r3 == 0) goto L30
                    com.apple.android.music.common.activity.BaseActivity r3 = r2.K()
                    com.apple.android.music.metrics.b.M(r3)
                    com.apple.android.music.common.activity.BaseActivity r2 = r2.K()
                    r2.startActivity(r0)
                L30:
                    return
            }
        }

        public b(com.apple.android.music.model.CollectionItemView r3, com.apple.android.music.common.actionsheet.U r4, java.lang.String r5) {
                r2 = this;
                android.content.Context r0 = r4.requireContext()
                r1 = 0
                r2.<init>(r0, r1)
                r2.f40892T = r3
                r2.f40893U = r4
                r2.f40894V = r5
                return
        }

        @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
        public final void z(int r4, android.view.View r5, com.apple.android.music.model.CollectionItemView r6) {
                r3 = this;
                java.lang.String r4 = "shareOptionItem"
                kotlin.jvm.internal.l.g(r6, r4)
                com.apple.android.music.model.CollectionItemView r4 = r3.f40892T
                java.lang.String r5 = r4.getUrl()
                if (r5 == 0) goto L14e
                int r5 = r5.length()
                if (r5 != 0) goto L15
                goto L14e
            L15:
                java.lang.String r5 = r4.getUrl()
                android.net.Uri r5 = android.net.Uri.parse(r5)
                java.util.Set r5 = r5.getQueryParameterNames()
                boolean r5 = r5.isEmpty()
                if (r5 == 0) goto L32
                java.lang.String r5 = r4.getUrl()
                java.lang.String r0 = "?ls"
                java.lang.String r5 = A.c.d(r5, r0)
                goto L3c
            L32:
                java.lang.String r5 = r4.getUrl()
                java.lang.String r0 = "&ls"
                java.lang.String r5 = A.c.d(r5, r0)
            L3c:
                java.lang.String r0 = r6.getId()
                java.lang.String r1 = "whatsapp"
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                com.apple.android.music.common.actionsheet.U r1 = r3.f40893U
                if (r0 == 0) goto L7e
                android.content.Intent r4 = new android.content.Intent
                java.lang.String r6 = "android.intent.action.SEND"
                r4.<init>(r6)
                java.lang.String r6 = "android.intent.extra.TEXT"
                r4.putExtra(r6, r5)
                java.lang.String r5 = "text/plain"
                r4.setType(r5)
                java.lang.String r5 = "com.whatsapp"
                r4.setPackage(r5)
                com.apple.android.music.common.activity.BaseActivity r5 = r3.K()
                android.content.pm.PackageManager r5 = r5.getPackageManager()
                android.content.ComponentName r5 = r4.resolveActivity(r5)
                if (r5 == 0) goto L14b
                com.apple.android.music.common.activity.BaseActivity r5 = r3.K()
                com.apple.android.music.metrics.b.M(r5)
                com.apple.android.music.common.activity.BaseActivity r3 = r3.K()
                r3.startActivity(r4)
                goto L14b
            L7e:
                java.lang.String r0 = r6.getId()
                java.lang.String r2 = "messages"
                boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
                if (r0 != 0) goto L11a
                java.lang.String r0 = r6.getId()
                java.lang.String r2 = "default.sms"
                boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
                if (r0 == 0) goto L98
                goto L11a
            L98:
                java.lang.String r0 = r6.getId()
                java.lang.String r2 = "copyLink"
                boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
                if (r0 == 0) goto Lde
                com.apple.android.music.common.activity.BaseActivity r4 = r3.K()
                com.apple.android.music.metrics.b.M(r4)
                com.apple.android.music.common.activity.BaseActivity r3 = r3.K()
                java.lang.String r4 = "getContext(...)"
                kotlin.jvm.internal.l.f(r3, r4)
                com.apple.android.music.utils.i r4 = com.apple.android.music.utils.C4153i.f51285a
                java.lang.String r4 = "clipboard"
                java.lang.Object r3 = r3.getSystemService(r4)
                java.lang.String r4 = "null cannot be cast to non-null type android.content.ClipboardManager"
                kotlin.jvm.internal.l.e(r3, r4)
                android.content.ClipboardManager r3 = (android.content.ClipboardManager) r3
                java.lang.String r4 = "COPY_URL"
                android.content.ClipData r4 = android.content.ClipData.newPlainText(r4, r5)
                r3.setPrimaryClip(r4)
                androidx.fragment.app.t r3 = r1.getActivity()
                boolean r4 = r3 instanceof com.apple.android.music.common.activity.BaseActivity
                if (r4 == 0) goto Ld7
                com.apple.android.music.common.activity.BaseActivity r3 = (com.apple.android.music.common.activity.BaseActivity) r3
                goto Ld8
            Ld7:
                r3 = 0
            Ld8:
                if (r3 == 0) goto L14b
                r3.O0()
                goto L14b
            Lde:
                java.lang.String r5 = r6.getId()
                java.lang.String r0 = "moreOptions"
                boolean r5 = kotlin.jvm.internal.l.c(r5, r0)
                if (r5 == 0) goto Lf9
                Kh.n r4 = com.apple.android.music.common.r.J(r4)
                com.apple.android.music.common.actionsheet.U$b$a r5 = new com.apple.android.music.common.actionsheet.U$b$a
                r5.<init>(r3)
                Fh.a$j r3 = Fh.a.f4432e
                r4.j(r5, r3)
                goto L14b
            Lf9:
                com.apple.android.music.common.actionsheet.S r3 = new com.apple.android.music.common.actionsheet.S
                r3.<init>()
                android.os.Bundle r5 = new android.os.Bundle
                r5.<init>()
                java.lang.String r0 = com.apple.android.music.common.actionsheet.S.f40853j
                r5.putSerializable(r0, r4)
                java.lang.String r4 = com.apple.android.music.common.actionsheet.S.f40854k
                r5.putSerializable(r4, r6)
                r3.setArguments(r5)
                androidx.fragment.app.G r4 = r1.getParentFragmentManager()
                java.lang.String r5 = "ShareProgressDialog"
                r3.show(r4, r5)
                goto L14b
            L11a:
                android.content.Intent r4 = new android.content.Intent
                java.lang.String r6 = "android.intent.action.VIEW"
                r4.<init>(r6)
                java.lang.String r6 = "smsto:"
                android.net.Uri r6 = android.net.Uri.parse(r6)
                r4.setData(r6)
                java.lang.String r6 = "sms_body"
                r4.putExtra(r6, r5)
                com.apple.android.music.common.activity.BaseActivity r5 = r3.K()
                android.content.pm.PackageManager r5 = r5.getPackageManager()
                android.content.ComponentName r5 = r4.resolveActivity(r5)
                if (r5 == 0) goto L14b
                com.apple.android.music.common.activity.BaseActivity r5 = r3.K()
                com.apple.android.music.metrics.b.M(r5)
                com.apple.android.music.common.activity.BaseActivity r3 = r3.K()
                r3.startActivity(r4)
            L14b:
                com.apple.android.music.utils.ExtensionsKt.w(r1)
            L14e:
                return
        }
    }

    public U() {
            r7 = this;
            r7.<init>()
            r0 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r0 = 27
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r0 = 30
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            r0 = 36
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            r0 = 33
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            java.lang.Integer[] r0 = new java.lang.Integer[]{r1, r2, r3, r4, r5, r6}
            java.util.List r0 = p042bi.o.t(r0)
            r7.f40888V = r0
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            android.os.Bundle r3 = r2.getArguments()
            r0 = 0
            if (r3 == 0) goto L11
            java.lang.String r1 = "BUNDLE_KEY_ITEM"
            java.io.Serializable r3 = r3.getSerializable(r1)
            goto L12
        L11:
            r3 = r0
        L12:
            boolean r1 = r3 instanceof com.apple.android.music.model.CollectionItemView
            if (r1 == 0) goto L19
            r0 = r3
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
        L19:
            if (r0 == 0) goto L46
            r2.f40886T = r0
            int r3 = r0.getContentType()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.util.List<java.lang.Integer> r0 = r2.f40888V
            boolean r3 = r0.contains(r3)
            r2.f40882H = r3
            android.os.Bundle r3 = r2.getArguments()
            if (r3 == 0) goto L3e
            java.lang.String r0 = "BUNDLE_KEY_TITLE"
            java.lang.String r3 = r3.getString(r0)
            if (r3 == 0) goto L3e
            r2.f40887U = r3
            return
        L3e:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "You must pass in a title for this fragment through the arguments Bundle!"
            r2.<init>(r3)
            throw r2
        L46:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "You must pass in a CollectionItemView to share through the arguments Bundle of this fragment!"
            r2.<init>(r3)
            throw r2
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r6, android.view.ViewGroup r7, android.os.Bundle r8) {
            r5 = this;
            java.lang.String r8 = "inflater"
            kotlin.jvm.internal.l.g(r6, r8)
            com.apple.android.music.common.actionsheet.V r8 = new com.apple.android.music.common.actionsheet.V
            android.content.Context r0 = r5.getContext()
            java.lang.String r1 = r5.f40887U
            java.lang.String r2 = "shareSheetTitle"
            r3 = 0
            if (r1 == 0) goto L95
            r8.<init>(r0, r1, r3)
            com.apple.android.music.common.actionsheet.U$b r0 = new com.apple.android.music.common.actionsheet.U$b
            com.apple.android.music.model.CollectionItemView r1 = r5.f40886T
            if (r1 == 0) goto L8f
            java.lang.String r4 = r5.f40887U
            if (r4 == 0) goto L8b
            r0.<init>(r1, r5, r4)
            com.apple.android.music.common.actionsheet.SharePlatformEpoxyController r1 = new com.apple.android.music.common.actionsheet.SharePlatformEpoxyController
            androidx.fragment.app.t r2 = r5.requireActivity()
            java.lang.String r4 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            r1.<init>(r2, r0)
            r1.setData(r8)
            q8.W2 r8 = androidx.databinding.g.f30585b
            r0 = 2131559005(0x7f0d025d, float:1.8743342E38)
            r2 = 0
            androidx.databinding.ViewDataBinding r6 = androidx.databinding.g.d(r6, r0, r7, r2, r8)
            q8.u5 r6 = (p338q8.AbstractC6142u5) r6
            r5.f40885Q = r6
            java.lang.String r7 = "binding"
            if (r6 == 0) goto L87
            androidx.recyclerview.widget.LinearLayoutManager r8 = new androidx.recyclerview.widget.LinearLayoutManager
            r5.getActivity()
            r0 = 1
            r8.<init>(r0)
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r6 = r6.f73612Y
            r6.setLayoutManager(r8)
            q8.u5 r6 = r5.f40885Q
            if (r6 == 0) goto L83
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r6 = r6.f73612Y
            r6.setController(r1)
            q8.u5 r6 = r5.f40885Q
            if (r6 == 0) goto L7f
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r6 = r6.f73612Y
            java.lang.String r8 = "actionSheetList"
            kotlin.jvm.internal.l.f(r6, r8)
            androidx.lifecycle.C r8 = r5.getViewLifecycleOwner()
            java.lang.String r0 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r8, r0)
            r0 = 4
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(r6, r8, r3, r2, r0)
            q8.u5 r5 = r5.f40885Q
            if (r5 == 0) goto L7b
            android.view.View r5 = r5.f30564d
            return r5
        L7b:
            kotlin.jvm.internal.l.m(r7)
            throw r3
        L7f:
            kotlin.jvm.internal.l.m(r7)
            throw r3
        L83:
            kotlin.jvm.internal.l.m(r7)
            throw r3
        L87:
            kotlin.jvm.internal.l.m(r7)
            throw r3
        L8b:
            kotlin.jvm.internal.l.m(r2)
            throw r3
        L8f:
            java.lang.String r5 = "itemToShare"
            kotlin.jvm.internal.l.m(r5)
            throw r3
        L95:
            kotlin.jvm.internal.l.m(r2)
            throw r3
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r0 = this;
            super.onDestroyView()
            q8.u5 r0 = r0.f40885Q
            if (r0 == 0) goto Ld
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r0.f73612Y
            r0.z0()
            return
        Ld:
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(android.content.DialogInterface r3) {
            r2 = this;
            java.lang.String r0 = "dialog"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r2.f40882H
            if (r0 == 0) goto L17
            com.apple.android.music.common.actionsheet.U$a r0 = r2.f40883L
            if (r0 == 0) goto L17
            android.support.v4.media.session.MediaControllerCompat r1 = r2.f40884M
            if (r1 == 0) goto L17
            kotlin.jvm.internal.l.d(r0)
            r1.e(r0)
        L17:
            super.onDismiss(r3)
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r3 = this;
            super.onStart()
            boolean r0 = r3.f40882H
            if (r0 == 0) goto L6b
            android.content.Context r0 = r3.getContext()
            java.lang.String r1 = "null cannot be cast to non-null type android.app.Activity"
            kotlin.jvm.internal.l.e(r0, r1)
            android.app.Activity r0 = (android.app.Activity) r0
            android.support.v4.media.session.MediaControllerCompat r0 = android.support.v4.media.session.MediaControllerCompat.a(r0)
            r3.f40884M = r0
            com.apple.android.music.common.actionsheet.U$a r0 = new com.apple.android.music.common.actionsheet.U$a
            com.apple.android.music.model.CollectionItemView r1 = r3.f40886T
            if (r1 == 0) goto L64
            r0.<init>(r1, r3)
            r3.f40883L = r0
            android.support.v4.media.session.MediaControllerCompat r0 = r3.f40884M
            if (r0 == 0) goto L6b
            android.support.v4.media.MediaMetadataCompat r0 = r0.b()
            if (r0 == 0) goto L6b
            com.apple.android.music.common.actionsheet.U$a r0 = r3.f40883L
            if (r0 == 0) goto L42
            android.support.v4.media.session.MediaControllerCompat r1 = r3.f40884M
            kotlin.jvm.internal.l.d(r1)
            android.support.v4.media.MediaMetadataCompat r1 = r1.b()
            java.lang.String r2 = "getMetadata(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.a(r1)
        L42:
            com.apple.android.music.common.actionsheet.U$a r0 = r3.f40883L
            if (r0 == 0) goto L4e
            android.support.v4.media.session.MediaControllerCompat r0 = r3.f40884M
            kotlin.jvm.internal.l.d(r0)
            r0.c()
        L4e:
            android.support.v4.media.session.MediaControllerCompat r0 = r3.f40884M
            if (r0 == 0) goto L6b
            com.apple.android.music.common.actionsheet.U$a r3 = r3.f40883L
            kotlin.jvm.internal.l.d(r3)
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r1.<init>(r2)
            r0.d(r3, r1)
            return
        L64:
            java.lang.String r3 = "itemToShare"
            kotlin.jvm.internal.l.m(r3)
            r3 = 0
            throw r3
        L6b:
            return
    }
}
