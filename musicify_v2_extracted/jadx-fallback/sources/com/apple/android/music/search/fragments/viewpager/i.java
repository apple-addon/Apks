package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends android.text.style.ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment f49010a;

    public i(com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r1) {
            r0 = this;
            r0.f49010a = r1
            r0.<init>()
            return
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(android.view.View r12) {
            r11 = this;
            java.lang.String r0 = "widget"
            kotlin.jvm.internal.l.g(r12, r0)
            int r12 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.f48920u0
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r11 = r11.f49010a
            com.apple.android.music.search.SearchViewModel<java.lang.Object> r12 = r11.f2844c0
            if (r12 == 0) goto L5f
            com.apple.android.music.mediaapi.models.internals.QueryContextLink[] r12 = r12.links
            if (r12 == 0) goto L5f
            boolean r0 = r11.isFragmentFinishing()
            if (r0 != 0) goto L5f
            android.content.Context r0 = r11.getContext()
            if (r0 == 0) goto L5f
            android.content.Context r1 = r11.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.link
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.Object r0 = p042bi.n.S(r12)
            com.apple.android.music.mediaapi.models.internals.QueryContextLink r0 = (com.apple.android.music.mediaapi.models.internals.QueryContextLink) r0
            r10 = 0
            if (r0 == 0) goto L34
            java.lang.String r0 = r0.getUrl()
            r5 = r0
            goto L35
        L34:
            r5 = r10
        L35:
            r8 = 0
            java.lang.String r9 = "searchQueryContext"
            java.lang.String r4 = "Source"
            r6 = 0
            r7 = 0
            com.apple.android.music.metrics.b.u(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            u.a$d r0 = new u.a$d
            r0.<init>()
            u.a r0 = r0.a()
            android.content.Context r11 = r11.requireContext()
            java.lang.Object r12 = p042bi.n.S(r12)
            com.apple.android.music.mediaapi.models.internals.QueryContextLink r12 = (com.apple.android.music.mediaapi.models.internals.QueryContextLink) r12
            if (r12 == 0) goto L58
            java.lang.String r10 = r12.getUrl()
        L58:
            android.net.Uri r12 = android.net.Uri.parse(r10)
            r0.a(r11, r12)
        L5f:
            return
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(android.text.TextPaint r2) {
            r1 = this;
            java.lang.String r0 = "ds"
            kotlin.jvm.internal.l.g(r2, r0)
            super.updateDrawState(r2)
            r1 = 0
            r2.setUnderlineText(r1)
            return
    }
}
