package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/I;", "Landroidx/fragment/app/o;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class I extends androidx.fragment.app.ComponentCallbacksC2867o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f40467c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p338q8.S3 f40468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40469b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ N5.B f40470a;

        public a(N5.B r1) {
                r0 = this;
                r0.f40470a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                N5.B r0 = r0.f40470a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40471a;

        public b(p020ai.k r1) {
                r0 = this;
                r0.f40471a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f40471a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40472a;

        public c(p020ai.k r1) {
                r0 = this;
                r0.f40472a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f40472a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.I f40473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40474b;

        public d(com.apple.android.music.common.I r1, p020ai.k r2) {
                r0 = this;
                r0.f40473a = r1
                r0.f40474b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f40474b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.common.I r2 = r2.f40473a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public I() {
            r5 = this;
            r5.<init>()
            N5.B r0 = new N5.B
            r1 = 5
            r0.<init>(r5, r1)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.common.I$a r2 = new com.apple.android.music.common.I$a
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.actionsheet.ReactionsViewModel> r2 = com.apple.android.music.common.actionsheet.ReactionsViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.common.I$b r2 = new com.apple.android.music.common.I$b
            r2.<init>(r0)
            com.apple.android.music.common.I$c r3 = new com.apple.android.music.common.I$c
            r3.<init>(r0)
            com.apple.android.music.common.I$d r4 = new com.apple.android.music.common.I$d
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f40469b = r0
            return
    }

    public final com.apple.android.music.common.actionsheet.ReactionsViewModel d1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f40469b
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.actionsheet.ReactionsViewModel r0 = (com.apple.android.music.common.actionsheet.ReactionsViewModel) r0
            return r0
    }

    public final void e1(int r2, com.apple.android.music.common.actionsheet.CollabReactionsEpoxyController r3) {
            r1 = this;
            if (r2 != 0) goto Le
            com.apple.android.music.common.actionsheet.ReactionsViewModel r1 = r1.d1()
            java.util.List r1 = r1.getAllReactions()
            r3.setData(r1)
            return
        Le:
            com.apple.android.music.common.actionsheet.ReactionsViewModel r0 = r1.d1()
            java.util.List r0 = r0.getReactionList()
            int r2 = r2 + (-1)
            java.lang.Object r2 = p042bi.v.e0(r2, r0)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L3d
            com.apple.android.music.common.actionsheet.ReactionsViewModel r0 = r1.d1()
            java.util.Map r0 = r0.getReactionToListMap()
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto L3d
            com.apple.android.music.common.actionsheet.ReactionsViewModel r1 = r1.d1()
            java.util.Map r1 = r1.getReactionToListMap()
            java.lang.Object r1 = r1.get(r2)
            r3.setData(r1)
        L3d:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
            r4 = this;
            java.lang.String r7 = "inflater"
            kotlin.jvm.internal.l.g(r5, r7)
            int r7 = p338q8.S3.f71068Y
            q8.W2 r7 = androidx.databinding.g.f30585b
            r0 = 2131558942(0x7f0d021e, float:1.8743214E38)
            r1 = 1
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.ViewDataBinding.w(r5, r0, r6, r1, r7)
            q8.S3 r5 = (p338q8.S3) r5
            r4.f40468a = r5
            com.apple.android.music.common.actionsheet.CollabReactionsEpoxyController r5 = new com.apple.android.music.common.actionsheet.CollabReactionsEpoxyController
            androidx.fragment.app.t r6 = r4.requireActivity()
            java.lang.String r7 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            com.apple.android.music.common.actionsheet.ReactionsViewModel r7 = r4.d1()
            r5.<init>(r6, r7)
            q8.S3 r6 = r4.f40468a
            r7 = 0
            java.lang.String r0 = "binding"
            if (r6 == 0) goto L78
            com.airbnb.epoxy.EpoxyRecyclerView r6 = r6.f71069X
            r6.setController(r5)
            android.os.Bundle r6 = r4.getArguments()
            if (r6 == 0) goto L44
            java.lang.String r1 = "position"
            int r6 = r6.getInt(r1)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L45
        L44:
            r6 = r7
        L45:
            if (r6 == 0) goto L4e
            int r6 = r6.intValue()
            r4.e1(r6, r5)
        L4e:
            com.apple.android.music.common.actionsheet.ReactionsViewModel r6 = r4.d1()
            androidx.lifecycle.H r6 = r6.getCollabPageLiveData()
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            Y9.g r2 = new Y9.g
            r3 = 2
            r2.<init>(r4, r3, r5)
            com.apple.android.music.common.ReactionsFragment$sam$androidx_lifecycle_Observer$0 r5 = new com.apple.android.music.common.ReactionsFragment$sam$androidx_lifecycle_Observer$0
            r5.<init>(r2)
            r6.observe(r1, r5)
            q8.S3 r4 = r4.f40468a
            if (r4 == 0) goto L74
            android.view.View r4 = r4.f30564d
            java.lang.String r5 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
        L74:
            kotlin.jvm.internal.l.m(r0)
            throw r7
        L78:
            kotlin.jvm.internal.l.m(r0)
            throw r7
    }
}
