package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/common/actionsheet/M;", "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;", "<init>", "()V", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class M extends com.apple.android.music.common.actionsheet.ActionSheetDialogFragment {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final /* synthetic */ int f40820M = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public p338q8.AbstractC5967k f40821H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40822L;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.music.common.actionsheet.M.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.common.actionsheet.M.a[] $VALUES = null;
        public static final com.apple.android.music.common.actionsheet.M.a ALBUM = null;
        public static final com.apple.android.music.common.actionsheet.M.a ARTIST = null;
        public static final com.apple.android.music.common.actionsheet.M.a PLAYLIST_ORDER = null;
        public static final com.apple.android.music.common.actionsheet.M.a RELEASE_DATE = null;
        public static final com.apple.android.music.common.actionsheet.M.a TITLE = null;

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.M$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0494a extends com.apple.android.music.common.actionsheet.M.a {
            public C0494a() {
                    r2 = this;
                    java.lang.String r0 = "ALBUM"
                    r1 = 3
                    r2.<init>(r0, r1)
                    return
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int e() {
                    r0 = this;
                    r0 = 2
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int g() {
                    r0 = this;
                    r0 = 2132019205(0x7f140805, float:1.9676738E38)
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends com.apple.android.music.common.actionsheet.M.a {
            public b() {
                    r2 = this;
                    java.lang.String r0 = "ARTIST"
                    r1 = 2
                    r2.<init>(r0, r1)
                    return
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int e() {
                    r0 = this;
                    r0 = 3
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int g() {
                    r0 = this;
                    r0 = 2132019206(0x7f140806, float:1.967674E38)
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends com.apple.android.music.common.actionsheet.M.a {
            public c() {
                    r2 = this;
                    java.lang.String r0 = "PLAYLIST_ORDER"
                    r1 = 0
                    r2.<init>(r0, r1)
                    return
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int e() {
                    r0 = this;
                    r0 = 0
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int g() {
                    r0 = this;
                    r0 = 2132019208(0x7f140808, float:1.9676744E38)
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends com.apple.android.music.common.actionsheet.M.a {
            public d() {
                    r2 = this;
                    java.lang.String r0 = "RELEASE_DATE"
                    r1 = 4
                    r2.<init>(r0, r1)
                    return
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int e() {
                    r0 = this;
                    r0 = 5
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int g() {
                    r0 = this;
                    r0 = 2132019209(0x7f140809, float:1.9676746E38)
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class e extends com.apple.android.music.common.actionsheet.M.a {
            public e() {
                    r2 = this;
                    java.lang.String r0 = "TITLE"
                    r1 = 1
                    r2.<init>(r0, r1)
                    return
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int e() {
                    r0 = this;
                    r0 = 1
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.M.a
            public final int g() {
                    r0 = this;
                    r0 = 2132019210(0x7f14080a, float:1.9676748E38)
                    return r0
            }
        }

        static {
                com.apple.android.music.common.actionsheet.M$a$c r0 = new com.apple.android.music.common.actionsheet.M$a$c
                r0.<init>()
                com.apple.android.music.common.actionsheet.M.a.PLAYLIST_ORDER = r0
                com.apple.android.music.common.actionsheet.M$a$e r1 = new com.apple.android.music.common.actionsheet.M$a$e
                r1.<init>()
                com.apple.android.music.common.actionsheet.M.a.TITLE = r1
                com.apple.android.music.common.actionsheet.M$a$b r2 = new com.apple.android.music.common.actionsheet.M$a$b
                r2.<init>()
                com.apple.android.music.common.actionsheet.M.a.ARTIST = r2
                com.apple.android.music.common.actionsheet.M$a$a r3 = new com.apple.android.music.common.actionsheet.M$a$a
                r3.<init>()
                com.apple.android.music.common.actionsheet.M.a.ALBUM = r3
                com.apple.android.music.common.actionsheet.M$a$d r4 = new com.apple.android.music.common.actionsheet.M$a$d
                r4.<init>()
                com.apple.android.music.common.actionsheet.M.a.RELEASE_DATE = r4
                r5 = 5
                com.apple.android.music.common.actionsheet.M$a[] r5 = new com.apple.android.music.common.actionsheet.M.a[r5]
                r6 = 0
                r5[r6] = r0
                r0 = 1
                r5[r0] = r1
                r0 = 2
                r5[r0] = r2
                r0 = 3
                r5[r0] = r3
                r0 = 4
                r5[r0] = r4
                com.apple.android.music.common.actionsheet.M.a.$VALUES = r5
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r5)
                com.apple.android.music.common.actionsheet.M.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static p169hi.a<com.apple.android.music.common.actionsheet.M.a> a() {
                hi.a r0 = com.apple.android.music.common.actionsheet.M.a.$ENTRIES
                return r0
        }

        public static com.apple.android.music.common.actionsheet.M.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.common.actionsheet.M$a> r0 = com.apple.android.music.common.actionsheet.M.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.common.actionsheet.M$a r1 = (com.apple.android.music.common.actionsheet.M.a) r1
                return r1
        }

        public static com.apple.android.music.common.actionsheet.M.a[] values() {
                com.apple.android.music.common.actionsheet.M$a[] r0 = com.apple.android.music.common.actionsheet.M.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.common.actionsheet.M$a[] r0 = (com.apple.android.music.common.actionsheet.M.a[]) r0
                return r0
        }

        public abstract int e();

        public abstract int g();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.M f40823a;

        public b(com.apple.android.music.common.actionsheet.M r1) {
                r0 = this;
                r0.f40823a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.common.actionsheet.M r0 = r0.f40823a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.M.b f40824a;

        public c(com.apple.android.music.common.actionsheet.M.b r1) {
                r0 = this;
                r0.f40824a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.common.actionsheet.M$b r0 = r0.f40824a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40825a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f40825a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f40825a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40826a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f40826a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f40826a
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
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.M f40827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40828b;

        public f(com.apple.android.music.common.actionsheet.M r1, p020ai.k r2) {
                r0 = this;
                r0.f40827a = r1
                r0.f40828b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f40828b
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
                com.apple.android.music.common.actionsheet.M r2 = r2.f40827a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public M() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.common.actionsheet.M$b r0 = new com.apple.android.music.common.actionsheet.M$b
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.common.actionsheet.M$c r2 = new com.apple.android.music.common.actionsheet.M$c
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.actionsheet.PlaylistSortViewModel> r2 = com.apple.android.music.common.actionsheet.PlaylistSortViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.common.actionsheet.M$d r2 = new com.apple.android.music.common.actionsheet.M$d
            r2.<init>(r0)
            com.apple.android.music.common.actionsheet.M$e r3 = new com.apple.android.music.common.actionsheet.M$e
            r3.<init>(r0)
            com.apple.android.music.common.actionsheet.M$f r4 = new com.apple.android.music.common.actionsheet.M$f
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f40822L = r0
            return
    }

    public final com.apple.android.music.common.actionsheet.PlaylistSortViewModel e1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f40822L
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.actionsheet.PlaylistSortViewModel r0 = (com.apple.android.music.common.actionsheet.PlaylistSortViewModel) r0
            return r0
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r5 = "inflater"
            kotlin.jvm.internal.l.g(r3, r5)
            com.apple.android.music.common.actionsheet.PlaylistSortViewModel r5 = r2.e1()
            android.os.Bundle r0 = r2.getArguments()
            r5.parseArguments(r0)
            q8.W2 r5 = androidx.databinding.g.f30585b
            r0 = 2131558434(0x7f0d0022, float:1.8742184E38)
            r1 = 1
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r3, r0, r4, r1, r5)
            q8.k r3 = (p338q8.AbstractC5967k) r3
            com.apple.android.music.common.actionsheet.PlaylistSortViewController r4 = new com.apple.android.music.common.actionsheet.PlaylistSortViewController
            android.content.Context r5 = r2.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            com.apple.android.music.common.actionsheet.PlaylistSortViewModel r0 = r2.e1()
            r4.<init>(r5, r0)
            hi.a r5 = com.apple.android.music.common.actionsheet.M.a.a()
            r0 = 0
            com.apple.android.music.common.actionsheet.M$a[] r0 = new com.apple.android.music.common.actionsheet.M.a[r0]
            java.lang.Object[] r5 = r5.toArray(r0)
            com.apple.android.music.common.actionsheet.M$a[] r5 = (com.apple.android.music.common.actionsheet.M.a[]) r5
            r4.setData(r5)
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r5 = r3.f72759X
            r5.setController(r4)
            r2.f40821H = r3
            com.apple.android.music.common.actionsheet.PlaylistSortViewModel r3 = r2.e1()
            com.apple.android.music.viewmodel.SingleLiveEventObservable r3 = r3.getEventsLiveData()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.j r5 = new com.apple.android.music.collection.mediaapi.fragment.j
            r0 = 2
            r5.<init>(r2, r0)
            r3.observe(r4, r5)
            q8.k r2 = r2.f40821H
            if (r2 == 0) goto L61
            android.view.View r2 = r2.f30564d
            return r2
        L61:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r1 = this;
            super.onDestroyView()
            r0 = 0
            r1.f40821H = r0
            return
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            q8.k r2 = r1.f40821H
            r3 = 0
            if (r2 == 0) goto L10
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r2 = r2.f72759X
            goto L11
        L10:
            r2 = r3
        L11:
            if (r2 == 0) goto L20
            androidx.lifecycle.C r1 = r1.getViewLifecycleOwner()
            java.lang.String r0 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            r0 = 0
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.b(r2, r1, r3, r0, r0)
        L20:
            return
    }
}
