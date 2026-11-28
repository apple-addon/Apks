package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/common/actionsheet/T;", "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;", "<init>", "()V", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class T extends com.apple.android.music.common.actionsheet.ActionSheetDialogFragment {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final /* synthetic */ int f40876M = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40877H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public com.apple.android.music.common.actionsheet.T.b f40878L;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(com.apple.android.music.mediaapi.models.internals.Citation r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.apple.android.music.common.actionsheet.T.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.T f40879a;

        public b(com.apple.android.music.common.actionsheet.T r1) {
                r0 = this;
                r0.<init>()
                r0.f40879a = r1
                return
        }

        @Override // com.apple.android.music.common.actionsheet.T.a
        public final void a(com.apple.android.music.mediaapi.models.internals.Citation r3) {
                r2 = this;
                com.apple.android.music.common.actionsheet.T r2 = r2.f40879a
                android.content.Context r0 = r2.getContext()
                boolean r1 = r2.isRemoving()
                if (r1 != 0) goto L3e
                boolean r1 = r2.isDetached()
                if (r1 != 0) goto L3e
                boolean r1 = r2.isAdded()
                if (r1 == 0) goto L3e
                android.view.View r1 = r2.getView()
                if (r1 != 0) goto L1f
                goto L3e
            L1f:
                if (r0 == 0) goto L3e
                if (r3 == 0) goto L26
                r3.getUrl()
            L26:
                u.a$d r1 = new u.a$d
                r1.<init>()
                u.a r1 = r1.a()
                if (r3 == 0) goto L36
                java.lang.String r3 = r3.getUrl()
                goto L37
            L36:
                r3 = 0
            L37:
                android.net.Uri r3 = android.net.Uri.parse(r3)
                r1.a(r0, r3)
            L3e:
                com.apple.android.music.utils.ExtensionsKt.w(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.T f40880a;

        public c(com.apple.android.music.common.actionsheet.T r1) {
                r0 = this;
                r0.f40880a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.actionsheet.T r0 = r0.f40880a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.T f40881a;

        public d(com.apple.android.music.common.actionsheet.T r1) {
                r0 = this;
                r0.f40881a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.actionsheet.T r0 = r0.f40881a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    public T() {
            r4 = this;
            r4.<init>()
            Ua.N r0 = new Ua.N
            r1 = 3
            r0.<init>(r1)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.search.SearchViewModel> r2 = com.apple.android.music.search.SearchViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.common.actionsheet.T$c r2 = new com.apple.android.music.common.actionsheet.T$c
            r2.<init>(r4)
            com.apple.android.music.common.actionsheet.T$d r3 = new com.apple.android.music.common.actionsheet.T$d
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r1, r2, r3, r0)
            r4.f40877H = r0
            com.apple.android.music.common.actionsheet.T$b r0 = new com.apple.android.music.common.actionsheet.T$b
            r0.<init>(r4)
            r4.f40878L = r0
            return
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r5 = "inflater"
            kotlin.jvm.internal.l.g(r3, r5)
            q8.W2 r5 = androidx.databinding.g.f30585b
            r0 = 2131558434(0x7f0d0022, float:1.8742184E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r3, r0, r4, r1, r5)
            java.lang.String r4 = "inflate(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            q8.k r3 = (p338q8.AbstractC5967k) r3
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r4 = r3.f72759X
            java.lang.String r5 = "actionSheetList"
            kotlin.jvm.internal.l.f(r4, r5)
            androidx.lifecycle.d0 r5 = r2.f40877H
            java.lang.Object r0 = r5.getValue()
            com.apple.android.music.search.SearchViewModel r0 = (com.apple.android.music.search.SearchViewModel) r0
            com.apple.android.music.mediaapi.models.internals.Citation[] r0 = r0.citations
            com.apple.android.music.common.actionsheet.CitationsEpoxyViewController r0 = new com.apple.android.music.common.actionsheet.CitationsEpoxyViewController
            com.apple.android.music.common.actionsheet.T$b r2 = r2.f40878L
            r0.<init>(r2)
            r4.setController(r0)
            java.lang.Object r2 = r5.getValue()
            com.apple.android.music.search.SearchViewModel r2 = (com.apple.android.music.search.SearchViewModel) r2
            com.apple.android.music.mediaapi.models.internals.Citation[] r2 = r2.citations
            r0.setData(r2)
            android.view.View r2 = r3.f30564d
            java.lang.String r3 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r1 = this;
            super.onDestroyView()
            r0 = 0
            r1.f40878L = r0
            return
    }
}
