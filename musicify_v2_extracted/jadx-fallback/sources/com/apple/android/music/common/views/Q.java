package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/views/Q;", "Landroidx/fragment/app/o;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Q extends androidx.fragment.app.ComponentCallbacksC2867o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f42451a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Ba.C0966i f42452a;

        public a(Ba.C0966i r1) {
                r0 = this;
                r0.f42452a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                Ba.i r0 = r0.f42452a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42453a;

        public b(p020ai.k r1) {
                r0 = this;
                r0.f42453a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f42453a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42454a;

        public c(p020ai.k r1) {
                r0 = this;
                r0.f42454a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f42454a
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
        public final /* synthetic */ com.apple.android.music.common.views.Q f42455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42456b;

        public d(com.apple.android.music.common.views.Q r1, p020ai.k r2) {
                r0 = this;
                r0.f42455a = r1
                r0.f42456b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f42456b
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
                com.apple.android.music.common.views.Q r2 = r2.f42455a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public Q() {
            r5 = this;
            r5.<init>()
            Ba.i r0 = new Ba.i
            r1 = 3
            r0.<init>(r5, r1)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.common.views.Q$a r2 = new com.apple.android.music.common.views.Q$a
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel> r2 = com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.common.views.Q$b r2 = new com.apple.android.music.common.views.Q$b
            r2.<init>(r0)
            com.apple.android.music.common.views.Q$c r3 = new com.apple.android.music.common.views.Q$c
            r3.<init>(r0)
            com.apple.android.music.common.views.Q$d r4 = new com.apple.android.music.common.views.Q$d
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f42451a = r0
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r7, android.view.ViewGroup r8, android.os.Bundle r9) {
            r6 = this;
            r9 = 3
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r7, r0)
            android.os.Bundle r0 = r6.getArguments()
            if (r0 == 0) goto L17
            java.lang.String r1 = "groupId"
            int r0 = r0.getInt(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L18
        L17:
            r0 = 0
        L18:
            androidx.lifecycle.d0 r1 = r6.f42451a
            java.lang.Object r2 = r1.getValue()
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r2 = (com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel) r2
            kotlin.jvm.internal.l.d(r0)
            int r3 = r0.intValue()
            r2.getEmojisByGroupId(r3)
            int r2 = p338q8.AbstractC6106s3.f73416Y
            q8.W2 r2 = androidx.databinding.g.f30585b
            r3 = 2131558927(0x7f0d020f, float:1.8743184E38)
            r4 = 1
            androidx.databinding.ViewDataBinding r7 = androidx.databinding.ViewDataBinding.w(r7, r3, r8, r4, r2)
            q8.s3 r7 = (p338q8.AbstractC6106s3) r7
            java.lang.String r8 = "inflate(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            android.view.View r8 = r7.f30564d
            r2 = 2131362638(0x7f0a034e, float:1.8345062E38)
            android.view.View r2 = r8.findViewById(r2)
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            int r0 = r0.intValue()
            if (r0 != 0) goto L55
            r0 = 2132019092(0x7f140794, float:1.967651E38)
            r2.setText(r0)
            goto L5b
        L55:
            r0 = 2132019082(0x7f14078a, float:1.9676489E38)
            r2.setText(r0)
        L5b:
            com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController r0 = new com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController
            android.content.Context r3 = r6.requireContext()
            java.lang.String r4 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            java.lang.Object r4 = r1.getValue()
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r4 = (com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel) r4
            r0.<init>(r3, r4)
            java.lang.Object r3 = r1.getValue()
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r3 = (com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel) r3
            androidx.lifecycle.H r3 = r3.getEmojiKeysLiveData()
            androidx.lifecycle.C r4 = r6.getViewLifecycleOwner()
            D1.h r5 = new D1.h
            r5.<init>(r2, r9, r0)
            com.apple.android.music.common.views.EmojiKeyboard$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.common.views.EmojiKeyboard$sam$androidx_lifecycle_Observer$0
            r2.<init>(r5)
            r3.observe(r4, r2)
            androidx.recyclerview.widget.GridLayoutManager r2 = new androidx.recyclerview.widget.GridLayoutManager
            r6.getContext()
            r3 = 8
            r2.<init>(r3)
            com.airbnb.epoxy.EpoxyRecyclerView r7 = r7.f73417X
            r7.setLayoutManager(r2)
            r7.setController(r0)
            java.lang.Object r7 = r1.getValue()
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r7 = (com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel) r7
            androidx.lifecycle.H r7 = r7.getOnEmojiKeyVariationSelectedLiveData()
            androidx.lifecycle.C r0 = r6.getViewLifecycleOwner()
            U5.G r1 = new U5.G
            r1.<init>(r6, r9)
            com.apple.android.music.common.views.EmojiKeyboard$sam$androidx_lifecycle_Observer$0 r6 = new com.apple.android.music.common.views.EmojiKeyboard$sam$androidx_lifecycle_Observer$0
            r6.<init>(r1)
            r7.observe(r0, r6)
            return r8
    }
}
