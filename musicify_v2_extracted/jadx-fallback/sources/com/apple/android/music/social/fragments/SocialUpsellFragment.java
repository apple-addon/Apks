package com.apple.android.music.social.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/social/fragments/SocialUpsellFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialUpsellFragment extends com.apple.android.music.common.BaseActivityFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f50088c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.model.CollectionItemView f50089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.C0 f50090b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.fragments.SocialUpsellFragment f50091a;

        public a(com.apple.android.music.social.fragments.SocialUpsellFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f50091a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r4 = r4 & 3
                r0 = 2
                if (r4 != r0) goto L18
                boolean r4 = r3.j()
                if (r4 != 0) goto L14
                goto L18
            L14:
                r3.I()
                goto L2d
            L18:
                com.apple.android.music.social.fragments.t r4 = new com.apple.android.music.social.fragments.t
                com.apple.android.music.social.fragments.SocialUpsellFragment r2 = r2.f50091a
                r4.<init>(r2)
                r2 = -367567171(0xffffffffea175ebd, float:-4.5748797E25)
                r0 = 1
                H0.h r2 = H0.i.c(r2, r0, r4, r3)
                r4 = 48
                r1 = 0
                p036bc.e.b(r1, r2, r3, r4, r0)
            L2d:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    public SocialUpsellFragment() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            z0.C0 r0 = C4.f.h(r0)
            r1.f50090b = r0
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            java.lang.String r0 = "SocialOnBoarding"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            android.os.Bundle r3 = r2.getArguments()
            r0 = 0
            if (r3 == 0) goto L11
            java.lang.String r1 = "SOCIAL_ITEM"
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
            r2.f50089a = r0
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onCreateView(r3, r4, r5)
            androidx.compose.ui.platform.ComposeView r3 = new androidx.compose.ui.platform.ComposeView
            android.content.Context r4 = r2.requireContext()
            java.lang.String r5 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            r5 = 0
            r0 = 0
            r1 = 6
            r3.<init>(r4, r5, r1, r0)
            p1.i1$c r4 = p1.i1.c.f67935a
            r3.setViewCompositionStrategy(r4)
            com.apple.android.music.social.fragments.SocialUpsellFragment$a r4 = new com.apple.android.music.social.fragments.SocialUpsellFragment$a
            r4.<init>(r2)
            H0.h r2 = new H0.h
            r5 = -755705813(0xffffffffd2f4d82b, float:-5.2579936E11)
            r0 = 1
            r2.<init>(r5, r4, r0)
            r3.setContent(r2)
            return r3
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            android.content.Context r2 = r1.requireContext()
            java.lang.String r3 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.String r2 = p057cb.l1.g(r2)
            z0.C0 r1 = r1.f50090b
            r1.setValue(r2)
            return
    }
}
