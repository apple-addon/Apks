package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46724a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.widget.PopupWindow.OnDismissListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.Z f46725a;

        public a(com.apple.android.music.player.fragment.Z r1) {
                r0 = this;
                r0.<init>()
                r0.f46725a = r1
                return
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
                r1 = this;
                com.apple.android.music.player.fragment.Z r1 = r1.f46725a
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r1.f46724a
                r0.O1()
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r1.f46724a
                r0.a2()
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1 = r1.f46724a
                r0 = 0
                r1.f46567l1 = r0
                return
        }
    }

    public Z(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46724a = r1
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r14) {
            r13 = this;
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r13.f46724a
            r0.O1()
            android.content.Context r14 = r14.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r14)
            q8.W2 r2 = androidx.databinding.g.f30585b
            r3 = 2131559604(0x7f0d04b4, float:1.8744557E38)
            r4 = 0
            r5 = 0
            androidx.databinding.ViewDataBinding r1 = androidx.databinding.g.d(r1, r3, r4, r5, r2)
            q8.xb r1 = (p338q8.AbstractC6199xb) r1
            android.widget.PopupWindow r2 = new android.widget.PopupWindow
            android.widget.LinearLayout r3 = r1.f73855X
            r6 = -2
            r7 = 1
            r2.<init>(r3, r6, r6, r7)
            r0.f46567l1 = r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r6 = r0.f46560f1
            if (r6 == 0) goto L46
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r6 = r6.get()
            if (r6 == 0) goto L46
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r6 = r0.f46560f1
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r6 = r6.get()
            com.apple.android.mediaservices.javanative.common.StringVector$StringVectorNative r6 = r6.getPronunciationLanguages()
            java.lang.String r6 = com.apple.android.music.playback.util.LocaleUtil.matchToSystemLyricsScript(r6)
            if (r6 == 0) goto L46
            r6 = r7
            goto L47
        L46:
            r6 = r5
        L47:
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r8 = r0.f46569m1
            androidx.lifecycle.H r8 = r8.getPronunciationSelectedLiveResult()
            java.lang.Object r8 = r8.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            android.view.LayoutInflater r9 = android.view.LayoutInflater.from(r14)
            q8.W2 r10 = androidx.databinding.g.f30585b
            r11 = 2131559490(0x7f0d0442, float:1.8744326E38)
            androidx.databinding.ViewDataBinding r9 = androidx.databinding.g.d(r9, r11, r4, r5, r10)
            q8.T9 r9 = (p338q8.T9) r9
            com.apple.android.music.player.O r10 = p202ja.C5120i0.c()
            com.apple.android.music.player.O r12 = com.apple.android.music.player.O.LYRICS
            if (r10 != r12) goto L75
            r10 = 2132018773(0x7f140655, float:1.9675862E38)
            r12 = 2132018767(0x7f14064f, float:1.967585E38)
            goto L7b
        L75:
            r10 = 2132018772(0x7f140654, float:1.967586E38)
            r12 = 2132018766(0x7f14064e, float:1.9675848E38)
        L7b:
            if (r6 == 0) goto L85
            if (r8 != 0) goto L80
            goto L85
        L80:
            java.lang.String r10 = r14.getString(r12)
            goto L89
        L85:
            java.lang.String r10 = r14.getString(r10)
        L89:
            r9.setTitle(r10)
            if (r6 == 0) goto L99
            if (r8 != 0) goto L91
            goto L99
        L91:
            r8 = 2131232044(0x7f08052c, float:1.8080186E38)
            android.graphics.drawable.Drawable r8 = r14.getDrawable(r8)
            goto La0
        L99:
            r8 = 2131232305(0x7f080631, float:1.8080716E38)
            android.graphics.drawable.Drawable r8 = r14.getDrawable(r8)
        La0:
            r9.o0(r8)
            r9.p0(r7)
            r9.q0(r6)
            com.apple.android.music.player.fragment.b0 r6 = new com.apple.android.music.player.fragment.b0
            r6.<init>(r0, r2)
            r9.r0(r6)
            android.view.View r6 = r9.f30564d
            r3.add(r6)
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r6 = r0.f46560f1
            if (r6 == 0) goto Ld3
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r6 = r6.get()
            if (r6 == 0) goto Ld3
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r6 = r0.f46560f1
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r6 = r6.get()
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r8 = r0.f46569m1
            java.lang.String r8 = r8.getCurrentSystemLyricsLanguage()
            boolean r6 = r6.hasTranslation(r8)
            if (r6 == 0) goto Ld3
            goto Ld4
        Ld3:
            r7 = r5
        Ld4:
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r6 = r0.f46569m1
            androidx.lifecycle.H r6 = r6.getTranslationSelectedLiveResult()
            java.lang.Object r6 = r6.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            android.view.LayoutInflater r8 = android.view.LayoutInflater.from(r14)
            q8.W2 r9 = androidx.databinding.g.f30585b
            androidx.databinding.ViewDataBinding r4 = androidx.databinding.g.d(r8, r11, r4, r5, r9)
            q8.T9 r4 = (p338q8.T9) r4
            if (r7 == 0) goto Lfd
            if (r6 != 0) goto Lf5
            goto Lfd
        Lf5:
            r8 = 2132018768(0x7f140650, float:1.9675852E38)
            java.lang.String r8 = r14.getString(r8)
            goto L104
        Lfd:
            r8 = 2132018774(0x7f140656, float:1.9675864E38)
            java.lang.String r8 = r14.getString(r8)
        L104:
            r4.setTitle(r8)
            if (r7 == 0) goto L114
            if (r6 != 0) goto L10c
            goto L114
        L10c:
            r6 = 2131232045(0x7f08052d, float:1.8080188E38)
            android.graphics.drawable.Drawable r6 = r14.getDrawable(r6)
            goto L11b
        L114:
            r6 = 2131232323(0x7f080643, float:1.8080752E38)
            android.graphics.drawable.Drawable r6 = r14.getDrawable(r6)
        L11b:
            r4.o0(r6)
            r4.q0(r7)
            com.apple.android.music.navigation.deeplink.F r6 = new com.apple.android.music.navigation.deeplink.F
            r6.<init>(r0, r2)
            r4.r0(r6)
            android.view.View r2 = r4.f30564d
            r3.add(r2)
            java.util.Iterator r2 = r3.iterator()
        L132:
            boolean r3 = r2.hasNext()
            android.widget.LinearLayout r4 = r1.f73855X
            if (r3 == 0) goto L144
            java.lang.Object r3 = r2.next()
            android.view.View r3 = (android.view.View) r3
            r4.addView(r3)
            goto L132
        L144:
            J4.c r2 = new J4.c
            r3 = 3
            r2.<init>(r13, r3)
            android.widget.PopupWindow r3 = r0.f46567l1
            android.content.res.Resources r6 = r14.getResources()
            r7 = 2131165741(0x7f07022d, float:1.7945708E38)
            float r6 = r6.getDimension(r7)
            r3.setElevation(r6)
            android.content.res.Resources r3 = r14.getResources()
            r6 = 2131034134(0x7f050016, float:1.7678777E38)
            boolean r3 = r3.getBoolean(r6)
            android.content.res.Resources r14 = r14.getResources()
            r6 = 2131166490(0x7f07051a, float:1.7947227E38)
            int r14 = r14.getDimensionPixelSize(r6)
            if (r3 != 0) goto L179
            r2.run()
            r4.setVisibility(r5)
            goto L181
        L179:
            Ba.x r3 = new Ba.x
            r3.<init>(r13, r2, r1, r14)
            p468x2.N.a(r4, r3)
        L181:
            android.widget.PopupWindow r13 = r0.f46567l1
            q8.X4 r1 = r0.f46566l0
            android.widget.ImageView r1 = r1.f71515o0
            r13.showAsDropDown(r1, r14, r5)
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r13 = r0.f46560f1
            if (r13 == 0) goto L1a6
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r13 = r13.get()
            N8.e r1 = r0.r2(r13)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ACTION_SHEET
            r7 = 0
            r8 = 0
            java.lang.String r4 = "LyricsControls"
            r5 = 0
            r6 = 0
            java.lang.String r9 = "contextualAction"
            r10 = 0
            com.apple.android.music.metrics.c.g(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L1a6:
            return
    }
}
