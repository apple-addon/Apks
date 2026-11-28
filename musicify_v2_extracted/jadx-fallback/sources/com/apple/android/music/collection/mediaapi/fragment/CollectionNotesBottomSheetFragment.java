package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment;", "Lcom/google/android/material/bottomsheet/c;", "Lcom/apple/android/music/collection/mediaapi/fragment/F;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CollectionNotesBottomSheetFragment extends com.google.android.material.bottomsheet.c implements com.apple.android.music.collection.mediaapi.fragment.F {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f38708b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f38709a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment f38710a;

        public a(com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment r1) {
                r0 = this;
                r0.f38710a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment r0 = r0.f38710a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment f38711a;

        public b(com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment r1) {
                r0 = this;
                r0.f38711a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment r0 = r0.f38711a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment f38712a;

        public c(com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment r1) {
                r0 = this;
                r0.f38712a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment r1 = r1.f38712a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public CollectionNotesBottomSheetFragment() {
            r4 = this;
            r4.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.MainActivityViewModel> r1 = com.apple.android.music.common.MainActivityViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment$a r1 = new com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment$a
            r1.<init>(r4)
            com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment$b r2 = new com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment$b
            r2.<init>(r4)
            com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment$c r3 = new com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment$c
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.f38709a = r0
            return
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
            r0 = this;
            r0 = 2132083247(0x7f15022f, float:1.980663E38)
            return r0
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
            r4 = this;
            java.lang.String r7 = "inflater"
            kotlin.jvm.internal.l.g(r5, r7)
            q8.W2 r7 = androidx.databinding.g.f30585b
            r0 = 2131558769(0x7f0d0171, float:1.8742863E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r5, r0, r6, r1, r7)
            q8.O1 r5 = (p338q8.O1) r5
            androidx.fragment.app.G r6 = r4.getParentFragmentManager()
            java.lang.String r7 = "getParentFragmentManager(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            boolean r6 = r4.e(r4, r6)
            if (r6 == 0) goto L67
            com.apple.android.music.common.views.CustomTextView r6 = r5.f70704Z
            java.lang.String r7 = "notesText"
            kotlin.jvm.internal.l.f(r6, r7)
            android.os.Bundle r7 = r4.getArguments()
            r0 = 0
            com.apple.android.music.collection.mediaapi.fragment.F$a r1 = com.apple.android.music.collection.mediaapi.fragment.F.f38723s
            if (r7 == 0) goto L44
            r1.getClass()
            java.lang.String r2 = com.apple.android.music.collection.mediaapi.fragment.F.a.f38725b
            java.lang.String r7 = r7.getString(r2)
            if (r7 == 0) goto L44
            java.lang.String r2 = "\n"
            java.lang.String r3 = "<br />"
            java.lang.String r7 = Gj.w.B(r7, r2, r3)
            goto L45
        L44:
            r7 = r0
        L45:
            android.text.Spanned r7 = android.text.Html.fromHtml(r7)
            android.widget.TextView$BufferType r2 = android.widget.TextView.BufferType.SPANNABLE
            r6.setText(r7, r2)
            com.apple.android.music.common.views.CustomTextView r6 = r5.f70703Y
            java.lang.String r7 = "notesCollectionTitle"
            kotlin.jvm.internal.l.f(r6, r7)
            android.os.Bundle r4 = r4.getArguments()
            if (r4 == 0) goto L64
            r1.getClass()
            java.lang.String r7 = com.apple.android.music.collection.mediaapi.fragment.F.a.f38726c
            java.lang.String r0 = r4.getString(r7)
        L64:
            r6.setText(r0)
        L67:
            android.view.View r4 = r5.f30564d
            return r4
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onViewCreated(r3, r4)
            androidx.fragment.app.t r4 = r2.getActivity()
            boolean r4 = r4 instanceof com.apple.android.music.common.MainActivity
            if (r4 != 0) goto L11
            return
        L11:
            int r4 = r3.getPaddingBottom()
            androidx.lifecycle.d0 r0 = r2.f38709a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.MainActivityViewModel r0 = (com.apple.android.music.common.MainActivityViewModel) r0
            androidx.lifecycle.MutableLiveData r0 = r0.getLiveNavBarHeight()
            androidx.lifecycle.C r2 = r2.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.C r1 = new com.apple.android.music.collection.mediaapi.fragment.C
            r1.<init>(r3, r4)
            com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment$sam$androidx_lifecycle_Observer$0
            r3.<init>(r1)
            r0.observe(r2, r3)
            return
    }
}
